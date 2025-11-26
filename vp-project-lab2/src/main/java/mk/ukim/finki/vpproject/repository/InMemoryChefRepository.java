package mk.ukim.finki.vpproject.repository;
import java.util.*;

import mk.ukim.finki.vpproject.bootstrap.DataHolder;
import mk.ukim.finki.vpproject.model.Chef;
import org.springframework.stereotype.Repository;


@Repository
public class InMemoryChefRepository implements ChefRepository {
    @Override
    public List<Chef> findAll(){
        return DataHolder.chefs;
    }

    @Override
    public Optional<Chef> findById(Long id) {
        return DataHolder.chefs.stream().filter(c -> Objects.equals(c.getId(), id)).findFirst();
    }

    @Override
    public Chef save(Chef chef) {
        DataHolder.chefs.removeIf(c -> Objects.equals(c.getId(), chef.getId()));
        DataHolder.chefs.add(chef);
        return chef;
    }

}
