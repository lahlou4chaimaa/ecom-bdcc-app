import { ActivatedRouteSnapshot, CanActivateFn, Router, RouterStateSnapshot, UrlTree } from '@angular/router';
import { inject } from '@angular/core';
import { AuthGuardData, createAuthGuard } from 'keycloak-angular';

const isAccessAllowed = async (
  route: ActivatedRouteSnapshot,
  state: RouterStateSnapshot,
  authData: AuthGuardData
): Promise<boolean | UrlTree> => {
  const router = inject(Router);
  const { authenticated, grantedRoles, keycloak } = authData;

  if (!authenticated) {
    await keycloak.login({ redirectUri: window.location.origin + state.url });
    return false;
  }

  const role = route.data['role'];
  const hasRole =
    grantedRoles.realmRoles.includes(role) ||
    Object.values(grantedRoles.resourceRoles).some((roles) => roles.includes(role));

  return hasRole ? true : router.parseUrl('/products');
};

export const canActivateAuthRole = createAuthGuard<CanActivateFn>(isAccessAllowed);
