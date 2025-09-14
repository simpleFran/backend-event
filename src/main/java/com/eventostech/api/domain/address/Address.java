package com.eventostech.api.domain.address;


import com.eventostech.api.domain.event.Event;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name="address")
public class Address {

  @Id
  @GeneratedValue
//  @Column(columnDefinition = "uuid_default uuid_generate_v4()")
  private UUID id;

  private String city;
  private String uf;

  @ManyToOne
  @JoinColumn(name = "event_id")
  private Event event;



}
