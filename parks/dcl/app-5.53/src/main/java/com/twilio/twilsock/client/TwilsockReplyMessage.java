package com.twilio.twilsock.client;

import com.twilio.util.InternalUtilsKt;
import com.twilio.voice.EventKeys;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TwilsockMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockReplyMessage;", "Lcom/twilio/twilsock/client/TwilsockMessage;", "requestId", "", "rawHeaders", "headers", "Lkotlinx/serialization/json/JsonObject;", "payloadType", EventKeys.PAYLOAD, "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;)V", "replyHeaders", "Lcom/twilio/twilsock/client/ServerReplyHeaders;", "getReplyHeaders", "()Lcom/twilio/twilsock/client/ServerReplyHeaders;", "replyPayload", "Lcom/twilio/twilsock/client/ServerReplyPayload;", "getReplyPayload", "()Lcom/twilio/twilsock/client/ServerReplyPayload;", "replyPayload$delegate", "Lkotlin/Lazy;", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsockMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockMessage.kt\ncom/twilio/twilsock/client/TwilsockReplyMessage\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,146:1\n222#2:147\n*S KotlinDebug\n*F\n+ 1 TwilsockMessage.kt\ncom/twilio/twilsock/client/TwilsockReplyMessage\n*L\n65#1:147\n*E\n"})
public final class TwilsockReplyMessage extends TwilsockMessage {
    private final ServerReplyHeaders replyHeaders;

    /* JADX INFO: renamed from: replyPayload$delegate, reason: from kotlin metadata */
    private final Lazy replyPayload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwilsockReplyMessage(String str, String str2, JsonObject jsonObject, String str3, final String str4) {
        super(str, TwilsockMessage.Method.REPLY, str2, jsonObject, str3, str4, null, 64, null);
        Intrinsics.checkNotNullParameter(str, "requestId");
        Intrinsics.checkNotNullParameter(str2, "rawHeaders");
        Intrinsics.checkNotNullParameter(jsonObject, "headers");
        Intrinsics.checkNotNullParameter(str3, "payloadType");
        Intrinsics.checkNotNullParameter(str4, EventKeys.PAYLOAD);
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        this.replyHeaders = (ServerReplyHeaders) json.decodeFromJsonElement(ServerReplyHeaders.INSTANCE.serializer(), jsonObject);
        this.replyPayload = LazyKt.lazy(new Function0<ServerReplyPayload>() { // from class: com.twilio.twilsock.client.TwilsockReplyMessage$replyPayload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ServerReplyPayload m2320invoke() {
                Object serverReplyPayload;
                String str5 = str4;
                try {
                    Result.Companion companion = Result.Companion;
                    Json json2 = InternalUtilsKt.getJson();
                    json2.getSerializersModule();
                    serverReplyPayload = Result.constructor-impl((ServerReplyPayload) json2.decodeFromString(ServerReplyPayload.INSTANCE.serializer(), str5));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    serverReplyPayload = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.exceptionOrNull-impl(serverReplyPayload) != null) {
                    serverReplyPayload = new ServerReplyPayload((BackoffPolicy) null, 1, (DefaultConstructorMarker) null);
                }
                return (ServerReplyPayload) serverReplyPayload;
            }
        });
    }

    public final ServerReplyHeaders getReplyHeaders() {
        return this.replyHeaders;
    }

    public final ServerReplyPayload getReplyPayload() {
        return (ServerReplyPayload) this.replyPayload.getValue();
    }
}
