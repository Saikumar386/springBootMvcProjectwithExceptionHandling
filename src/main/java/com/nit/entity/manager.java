package com.nit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name="tcs_manager")
@AllArgsConstructor
@NoArgsConstructor
public class manager 
{
	@Id
	@SequenceGenerator(name="gen1",sequenceName="SEQ_Mang",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
  private Integer id;
  private String name;
  private Double sal;
  private String address;
  private Integer phno;
}
