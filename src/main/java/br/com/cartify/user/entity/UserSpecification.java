package br.com.cartify.user.entity;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class UserSpecification implements Specification<User>{

    private final String fullName;
    private final String email;
    private final String address;
    private final String phoneNumber;

    public UserSpecification(String fullName, String email, String address, String phoneNumber){
        this.fullName = fullName;
        this.email = email;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public Predicate toPredicate(Root<User> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder){
        List<Predicate> predicates = new ArrayList<>();
        if (StringUtils.isNotEmpty(this.fullName)) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("fullName")), "%"+this.fullName.toLowerCase()));
        }
        if (StringUtils.isNotEmpty(this.email)) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), "%"+this.email.toLowerCase()));
        }
        if (StringUtils.isNotEmpty(this.address)) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("address")), "%"+this.address.toLowerCase()));
        }
        if (StringUtils.isNotEmpty(this.phoneNumber)) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("phoneNumber")), "%"+this.phoneNumber.toLowerCase()));
        }
        return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
    }

}
