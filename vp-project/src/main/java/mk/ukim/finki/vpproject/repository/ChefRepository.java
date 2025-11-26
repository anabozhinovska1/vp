package mk.ukim.finki.vpproject.repository;
import mk.ukim.finki.vpproject.model.Chef;
import java.util.*;

public interface ChefRepository {
    List<Chef> findAll();
    Optional<Chef> findById(long id);
    Chef save(Chef chef);
}
