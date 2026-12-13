import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { DatePipe, DecimalPipe } from '@angular/common';

@Component({
  selector: 'app-order-details',
  templateUrl: './order-details.html',
  imports: [DatePipe, DecimalPipe],
  styleUrl: './order-details.css',
})
export class OrderDetails implements OnInit {
  orderId: string;
  orderDetails : any ;

  constructor(private route: ActivatedRoute, private http: HttpClient, private cdr: ChangeDetectorRef) {
    this.orderId = this.route.snapshot.params['id'];
  }

  ngOnInit() {
    this.http.get("http://localhost:8088/api/orders/"+this.orderId).subscribe({
      next : order => {
        this.orderDetails = order;
        this.cdr.markForCheck();
      },
      error : err => {
        console.log(err);
      }
    });
  }

  getTotal(orderDetails: any) {
    let total : number =0 ;
    orderDetails.productItems.forEach((pi: any) =>
    {
      total = total + pi.price * pi.quantity;
    });
    return total;
  }
}
