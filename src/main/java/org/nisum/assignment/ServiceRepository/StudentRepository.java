package org.nisum.assignment.ServiceRepository;

import org.bson.types.ObjectId;
import org.nisum.assignment.document.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<Student, ObjectId> {
}
