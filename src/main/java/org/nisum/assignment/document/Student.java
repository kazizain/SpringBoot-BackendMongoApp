package org.nisum.assignment.document;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ser.std.ToStringSerializer;

@Data
@Document(collection = "students")
public class Student {
  @Id
  @JsonSerialize(using = ToStringSerializer.class)
  private ObjectId id;

  private String name;
  private String email;
  private String course;
  private Integer age;
}
