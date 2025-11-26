package org.example.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class User {
    private Long id;
    @Builder.Default
    private List<TypeNotification> allowedTypeNotification = new ArrayList<>();
    //Todo можно использовать Set
    @Builder.Default
    private List<Long> blockedUserId = new ArrayList<>();
}
