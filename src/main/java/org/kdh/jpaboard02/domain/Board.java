package org.kdh.jpaboard02.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;


@Entity
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="tblboard")
public class Board extends BaseEntity { // BaseEntity로부터 상속받음
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // primarykey는 같은 값이 있으면 안되서 identitiy-> autoincrement와 같다.
    private Long bno; //@Id를 붙인 필드값은 primarykey가 된다.
    @Column(nullable = false)
    private String title;
    @Column(nullable = false, length = 3000)
    private String content;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mno")
    private Member member;

    //@Column(nullable = false)
    //private String author;

    @ColumnDefault(value="0")
    private int readCount;

    public void updateReadCount() {
        this.readCount = readCount+1;
    }

    public void change(String title, String contnet){
        this.title = title;
        this.content = contnet;
    }
}
