package com.disney.wdpro.ticket_sales_base_lib.business.httpclient;

import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.d0;

/* JADX INFO: loaded from: classes20.dex */
public class ConversationIdInterceptor implements d0 {
    private static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-Id";
    private String conversationId;

    public ConversationIdInterceptor(String str) {
        this.conversationId = str;
    }

    public void intercept(c0<?> c0Var) {
        c0Var.k(CONVERSATION_ID_HEADER_KEY, this.conversationId);
    }
}
