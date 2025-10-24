package org.kdh.jpaboard02.repository.search;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.JPQLQuery;

import org.kdh.jpaboard02.domain.Board;
import org.kdh.jpaboard02.domain.QBoard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.QuerydslRepositorySupport;

import java.util.List;

public class BoardSearchImpl extends QuerydslRepositorySupport implements BoardSearch {
    public BoardSearchImpl() { // QuerydslRepositorySupport에는 기본 생성자가 없기 때문에 같은 모양으로 만들어 준다.
        super(Board.class);
    }

    @Override // 추상메소드 // 테스트 용으로 사용
    public Page<Board> search1(Pageable pageable) {
        QBoard qboard = QBoard.board; //q보드안에 보드를 가져옴.
        JPQLQuery<Board> query=from(qboard);
        BooleanBuilder builder=new BooleanBuilder(); //where절 적어줌.
        builder.or(qboard.title.containsIgnoreCase("제목")); //containsIgnoreCase 영문일 때 대소문자 구분X
        // or title like '%1%'
        builder.or(qboard.content.containsIgnoreCase("내용"));
        // or content like '%1%'
        //builder.or(qboard.author.containsIgnoreCase("abc"));
        query.where(builder); // build값을 넣어서 where절을 만들라는 뜻
        // where (title like '%=%' or content like '%=%' of author like '%=%') and bno>0 limit 0,5
        query.where(qboard.bno.gt(0)); // greater than 0 : bno가 0보다 큰 것. index에서 먼저 찾기 때문에 시간을 줄여줌.
        this.getQuerydsl().applyPagination(pageable, query);
        List<Board> list=query.fetch(); // fetch() -> query로부터 검색한 데이터 전부를 가져온다.
        long count = query.fetchCount(); // fetchCount() 전체 레코드 수
        return new PageImpl<Board>(list,pageable,count); //PageImpl 객체를 만들어서 리턴함.

    }

    @Override
    public Page<Board> searchAll(String[] types, String keyword, Pageable pageable) {
        QBoard qboard = QBoard.board; // board객체
        JPQLQuery<Board> query=from(qboard); // 쿼리객체
        if(types!=null&&types.length>0 && keyword!=null){ //타입스와 키워드가 있으면,
            BooleanBuilder builder=new BooleanBuilder(); // builder -> 여러 조건문을 담아둠.
            for (String type : types) { //types 갯수만큼 for문을 돌면서
                switch (type){
                    case "t" :
                        builder.or(qboard.title.containsIgnoreCase(keyword));
                        break;
                    case "c" :
                        builder.or(qboard.content.containsIgnoreCase(keyword));
                        break;
//                    case "w" :
//                        builder.or(qboard.author.containsIgnoreCase(keyword));
//                        break;
                }
            }
            query.where(builder);
        } // keyword가 없는 상태일 때 여기서부터 쿼리를 만들기 시작함.
        query.where(qboard.bno.gt(0));
        this.getQuerydsl().applyPagination(pageable, query);
        List<Board> list=query.fetch();
        long count = query.fetchCount();
        return new PageImpl<>(list,pageable,count);

    }
}
