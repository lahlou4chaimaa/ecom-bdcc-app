import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import Keycloak from 'keycloak-js';

@Component({
  selector: 'app-products',
  imports: [],
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class Products implements OnInit {

  public products = signal<any[]>([]);

  private http = inject(HttpClient);
  private keycloak = inject(Keycloak);

  ngOnInit() {
    console.log('Rôles : ' + JSON.stringify(this.keycloak.tokenParsed?.['realm_access']));

    this.http.get<any[]>('http://localhost:8087/api/products')
      .subscribe({
        next: (data) => {
          console.log('Produits reçus :', data);
          this.products.set(data);
        },
        error: (err) => {
          console.error('Erreur HTTP :', err);
        }
      });
  }
}
