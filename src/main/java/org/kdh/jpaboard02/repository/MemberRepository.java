package org.kdh.jpaboard02.repository;

import org.kdh.jpaboard02.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member,Long> {

}
