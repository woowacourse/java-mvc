package com.techcourse.controller;

import com.interface21.context.stereotype.Controller;
import com.interface21.web.bind.annotation.RequestMapping;
import com.interface21.web.bind.annotation.RequestMethod;
import com.interface21.webmvc.servlet.ModelAndView;
import com.interface21.webmvc.servlet.view.JsonView;
import com.techcourse.domain.User;
import com.techcourse.repository.InMemoryUserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Map;

@Controller
public class UserController {

    @RequestMapping(value = "/api/user", method = RequestMethod.GET)
    public ModelAndView show(HttpServletRequest request, HttpServletResponse response) {
        String account = request.getParameter("account");
        if (account == null || account.isBlank()) {
            return jsonError(response, HttpServletResponse.SC_BAD_REQUEST, "계정을 입력해 주세요.");
        }

        User user = InMemoryUserRepository.findByAccount(account).orElse(null);
        if (user == null) {
            return jsonError(response, HttpServletResponse.SC_NOT_FOUND, "해당 계정의 사용자를 찾을 수 없습니다.");
        }

        return new ModelAndView(new JsonView()).addObject("user", user);
    }

    private ModelAndView jsonError(HttpServletResponse response, int status, String message) {
        response.setStatus(status);
        return new ModelAndView(new JsonView())
                .addObject("error", Map.of("message", message));
    }
}
