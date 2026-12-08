import { Routes } from '@angular/router';

import { Products } from './ui/products/products';
import { Customers } from './ui/customers/customers';

export const routes: Routes = [
  { path: 'products', component: Products },
  { path: 'customers', component: Customers },
  { path: '', redirectTo: 'products', pathMatch: 'full' }
];
