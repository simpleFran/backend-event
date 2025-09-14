package com.eventostech.api.domain.event;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;
import org.springframework.context.annotation.Primary;

@Table(name = "event")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Event {

  @Id
  @GeneratedValue
//  @Column(columnDefinition = "uuid_default uuid_generate_v4()")
  private UUID id;

  public String title;

  private String description;

  private String imgUrl;

  private String eventUrl;

  private Boolean remote;

  private Date data;

}
