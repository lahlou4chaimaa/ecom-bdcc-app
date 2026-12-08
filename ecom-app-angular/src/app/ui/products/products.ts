
import { Component, OnInit, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-products',
  standalone: true,
  imports: [],
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class Products implements OnInit {

  public products = signal<any[]>([]);

  constructor(private http: HttpClient) {}

  ngOnInit() {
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
