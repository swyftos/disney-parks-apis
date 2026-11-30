package com.disney.ix.sdk.api.core;

import com.disney.ix.sdk.api.core.ApiRequestPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.commands.packet.AdHocCommandData;

/* JADX INFO: compiled from: ApiRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/ix/sdk/api/core/ApiRequest;", "T", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "", "requestId", "", "eventCommand", AdHocCommandData.ELEMENT, "payload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/ix/sdk/api/core/ApiRequestPayload;)V", "getCommand", "()Ljava/lang/String;", "getEventCommand", "getPayload", "()Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "getRequestId", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApiRequest<T extends ApiRequestPayload> {
    private final String command;
    private final String eventCommand;
    private final T payload;
    private final String requestId;

    public ApiRequest(String requestId, String str, String command, T payload) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.requestId = requestId;
        this.eventCommand = str;
        this.command = command;
        this.payload = payload;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getEventCommand() {
        return this.eventCommand;
    }

    public final String getCommand() {
        return this.command;
    }

    public final T getPayload() {
        return this.payload;
    }
}
