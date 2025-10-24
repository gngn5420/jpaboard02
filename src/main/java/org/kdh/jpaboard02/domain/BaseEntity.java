package org.kdh.jpaboard02.domain;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@MappedSuperclass // 객체를 만들지 않는 슈퍼 클래스
@EntityListeners(value={AuditingEntityListener.class})
@Getter
public abstract class BaseEntity {
    @CreationTimestamp
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Column(name="regdate", nullable = false) //테이블컬럼에 언더바가 생기지 않도록 이름 지정
    private LocalDateTime regDate;

    @UpdateTimestamp
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name="updatedate")
    private LocalDateTime UpdateDate;
}
