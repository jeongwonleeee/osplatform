package com.scproject.osplatform.dto.sim;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginReq {
    private String loginId;
    private String password;
}