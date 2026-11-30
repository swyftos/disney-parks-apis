package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.httpclient.f0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DineResponse;", "T", "", "Lcom/disney/wdpro/httpclient/f0;", "response", "<init>", "(Lcom/disney/wdpro/httpclient/f0;)V", "Lcom/disney/wdpro/httpclient/f0;", "getResponse", "()Lcom/disney/wdpro/httpclient/f0;", "model", "Ljava/lang/Object;", "getModel", "()Ljava/lang/Object;", "setModel", "(Ljava/lang/Object;)V", "", "conversationId", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "correlationId", "getCorrelationId", "setCorrelationId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineResponse<T> {
    public static final int $stable = 8;

    @Nullable
    private String conversationId;

    @Nullable
    private String correlationId;

    @Nullable
    private T model;

    @Nullable
    private final f0<T> response;

    public DineResponse(@Nullable f0<T> f0Var) {
        this.response = f0Var;
        this.conversationId = "";
        this.correlationId = "";
        if (f0Var != null) {
            this.model = (T) f0Var.c();
            Map mapB = f0Var.b();
            if (mapB != null) {
                List list = (List) mapB.get("X-Conversation-Id");
                this.conversationId = list != null ? (String) CollectionsKt.single(list) : null;
                List list2 = (List) mapB.get("X-Correlation-ID");
                this.correlationId = list2 != null ? (String) CollectionsKt.single(list2) : null;
            }
        }
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final String getCorrelationId() {
        return this.correlationId;
    }

    @Nullable
    public final T getModel() {
        return this.model;
    }

    @Nullable
    public final f0<T> getResponse() {
        return this.response;
    }

    public final void setConversationId(@Nullable String str) {
        this.conversationId = str;
    }

    public final void setCorrelationId(@Nullable String str) {
        this.correlationId = str;
    }

    public final void setModel(@Nullable T t) {
        this.model = t;
    }
}
