package com.twilio.twilsock.client;

import com.twilio.util.InternalUtilsKt;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TwilsockMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/twilio/twilsock/client/TwilsockClientUpdateMessage;", "Lcom/twilio/twilsock/client/TwilsockMessage;", "requestId", "", "rawHeaders", "headers", "Lkotlinx/serialization/json/JsonObject;", "payloadType", EventKeys.PAYLOAD, "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;)V", "clientUpdateType", "getClientUpdateType", "()Ljava/lang/String;", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsockMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockMessage.kt\ncom/twilio/twilsock/client/TwilsockClientUpdateMessage\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,146:1\n222#2:147\n*S KotlinDebug\n*F\n+ 1 TwilsockMessage.kt\ncom/twilio/twilsock/client/TwilsockClientUpdateMessage\n*L\n83#1:147\n*E\n"})
public final class TwilsockClientUpdateMessage extends TwilsockMessage {
    private final String clientUpdateType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwilsockClientUpdateMessage(String str, String str2, JsonObject jsonObject, String str3, String str4) {
        super(str, TwilsockMessage.Method.CLIENT_UPDATE, str2, jsonObject, str3, str4, null, 64, null);
        Intrinsics.checkNotNullParameter(str, "requestId");
        Intrinsics.checkNotNullParameter(str2, "rawHeaders");
        Intrinsics.checkNotNullParameter(jsonObject, "headers");
        Intrinsics.checkNotNullParameter(str3, "payloadType");
        Intrinsics.checkNotNullParameter(str4, EventKeys.PAYLOAD);
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        this.clientUpdateType = ((ClientUpdateMessageHeaders) json.decodeFromJsonElement(ClientUpdateMessageHeaders.INSTANCE.serializer(), jsonObject)).getClientUpdateType();
    }

    public final String getClientUpdateType() {
        return this.clientUpdateType;
    }
}
