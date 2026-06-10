package org.sang.bean;

import lombok.Data;

/**
 * Created by sang on 2018/1/29.
 */
@Data
public class ChatResp {
    private String msg;
    private String from;

    public ChatResp() {
    }

    public ChatResp(String msg, String from) {
        this.msg = msg;
        this.from = from;
    }
}
