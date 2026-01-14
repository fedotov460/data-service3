package ru.rksp.data_service3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.rksp.data_service3.entity.UserEvent;

public interface UserEventRepository extends JpaRepository<UserEvent, Long> {
}