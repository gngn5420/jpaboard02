package org.kdh.jpaboard02.repository.search;

import org.kdh.jpaboard02.domain.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BoardSearch {
    Page<Board> search1(Pageable pageable);
    Page<Board> searchAll(String[] types, String keyword, Pageable pageable);
    // 타입스, 키워드, 페이지 받아서 검색
}
