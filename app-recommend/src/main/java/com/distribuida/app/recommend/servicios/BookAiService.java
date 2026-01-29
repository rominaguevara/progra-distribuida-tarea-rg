package com.distribuida.app.recommend.servicios;

import com.distribuida.app.recommend.dtos.BookRecDto;

import java.util.List;

public interface BookAiService {
    List<BookRecDto> recomendar (String title);
}
