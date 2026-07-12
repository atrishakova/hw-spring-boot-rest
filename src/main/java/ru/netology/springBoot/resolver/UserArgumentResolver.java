package ru.netology.springBoot.resolver;

import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import ru.netology.springBoot.annotation.UserParam;
import ru.netology.springBoot.model.User;

@Component
public class UserArgumentResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        // Проверяем, что параметр имеет аннотацию @UserParam и тип User
        return parameter.hasParameterAnnotation(UserParam.class)
                && parameter.getParameterType().equals(User.class);
    }

    @Override
    public Object resolveArgument(
            MethodParameter parameter,
            ModelAndViewContainer mavContainer,
            NativeWebRequest webRequest,
            WebDataBinderFactory binderFactory) throws Exception {

        // Извлекаем параметры из запроса
        String user = webRequest.getParameter("user");
        String password = webRequest.getParameter("password");

        // Создаем объект User
        return new User(user, password);
    }
}
