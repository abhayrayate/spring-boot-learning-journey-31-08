package in.abhayit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.abhayit.Entity.Kids;

public interface KidRepository extends JpaRepository<Kids, Integer> {

}
