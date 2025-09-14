package com.eventostech.api.domain.coupon;

import com.eventostech.api.domain.event.Event;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Date;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "coupon")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {

  @Id
  @GeneratedValue
//  @Column(name="uuid DEFAULT uuid_generate_v4()")
  private UUID id;
  private Integer discount;
  private String code;
  private Date valid;
  @ManyToOne
  @JoinColumn(name = "event_id")
  private Event event;
}
