package com.disney.wdpro.payment.httpclient;

import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.RequestInterceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ConversationIdInterceptor implements RequestInterceptor {
    private static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-Id";
    private String conversationId;

    public ConversationIdInterceptor(String str) {
        this.conversationId = str;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request request) {
        request.putHeader(CONVERSATION_ID_HEADER_KEY, this.conversationId);
    }
}
