package az.itbrains.shop.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Table(name="categories")

public class Category {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;


  @Column(length=100,nullable = false)
  String name;

}

