package com.example.cityServe;

import com.example.cityServe.Entity.Fields;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin
@Repository
public interface cityRepo extends JpaRepository<Fields,Long> {

}
