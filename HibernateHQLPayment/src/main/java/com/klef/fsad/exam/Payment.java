package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="payment")
public class Payment
{
 @Id
 int id;

 String name;
 String date;
 String status;

 public Payment() {}

 public Payment(int id,String name,String date,String status)
 {
  this.id=id;
  this.name=name;
  this.date=date;
  this.status=status;
 }

}