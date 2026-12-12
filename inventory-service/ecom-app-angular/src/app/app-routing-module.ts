import { Routes } from '@angular/router';

import { Products } from './ui/products/products';
import { Customers } from './ui/customers/customers';
import { canActivateAuthRole } from './guards/auth-guard';

export const routes: Routes = [
  { path: 'products', component: Products },
  { path: 'customers', component: Customers},
  { path: '', redirectTo: 'products', pathMatch: 'full' }
];
