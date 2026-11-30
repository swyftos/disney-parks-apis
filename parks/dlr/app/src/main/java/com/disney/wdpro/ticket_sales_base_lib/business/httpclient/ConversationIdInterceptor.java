package com.disney.wdpro.ticket_sales_base_lib.business.httpclient;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ConversationIdInterceptor implements e0 {
    private static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-Id";
    private String conversationId;

    public ConversationIdInterceptor(String str) {
        this.conversationId = str;
    }

    public void intercept(d0<?> d0Var) {
        d0Var.k("X-Conversation-Id", this.conversationId);
    }
}
