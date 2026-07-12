package ru.netology.springBoot.annotation;

import java.lang.annotation.*;

@Target(ElementType.PARAMETER)  // Можно использовать только для параметров методов
@Retention(RetentionPolicy.RUNTIME)  // Доступна во время выполнения
@Documented
public @interface UserParam {
    // Можно добавить параметры, если нужно
    String value() default "";
}
