package com.twilio.twilsock.client;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.twilio.util.InternalUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TwilsockMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0003H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"TWILSOCK_PREFIX", "", "encode", "Lcom/twilio/twilsock/client/TwilsockMessage;", "encodeToByteArray", "", "parse", "Lcom/twilio/twilsock/client/TwilsockMessage$Companion;", "message", "twilsock_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsockMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockMessage.kt\ncom/twilio/twilsock/client/TwilsockMessageKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Json.kt\nkotlinx/serialization/json/JsonKt\n*L\n1#1,146:1\n1#2:147\n211#3:148\n222#3:149\n*S KotlinDebug\n*F\n+ 1 TwilsockMessage.kt\ncom/twilio/twilsock/client/TwilsockMessageKt\n*L\n107#1:148\n129#1:149\n*E\n"})
public final class TwilsockMessageKt {
    private static final String TWILSOCK_PREFIX = "TWILSOCK V3.0";

    /* JADX INFO: compiled from: TwilsockMessage.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TwilsockMessage.Method.values().length];
            try {
                iArr[TwilsockMessage.Method.REPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TwilsockMessage.Method.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TwilsockMessage.Method.CLIENT_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TwilsockMessage.Method.NOTIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TwilsockMessage.Method.PING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final byte[] encodeToByteArray(TwilsockMessage twilsockMessage) {
        Intrinsics.checkNotNullParameter(twilsockMessage, "<this>");
        byte[] rawMessage = twilsockMessage.getRawMessage();
        return rawMessage == null ? StringsKt.encodeToByteArray(encode(twilsockMessage)) : rawMessage;
    }

    public static final String encode(TwilsockMessage twilsockMessage) {
        Intrinsics.checkNotNullParameter(twilsockMessage, "<this>");
        TwilsockMessage.Method method = twilsockMessage.getMethod();
        String requestId = twilsockMessage.getRequestId();
        Integer numValueOf = Integer.valueOf(StringsKt.encodeToByteArray(twilsockMessage.getPayload()).length);
        if (twilsockMessage.getPayload().length() <= 0) {
            numValueOf = null;
        }
        TwilsockMessage.Headers headers = new TwilsockMessage.Headers(method, requestId, numValueOf, twilsockMessage.getPayload().length() > 0 ? twilsockMessage.getPayloadType() : null);
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        String string = new JsonObject(MapsKt.plus(JsonElementKt.getJsonObject(json.encodeToJsonElement(TwilsockMessage.Headers.INSTANCE.serializer(), headers)), twilsockMessage.getHeaders())).toString();
        return "TWILSOCK V3.0 " + StringsKt.encodeToByteArray(string).length + "\r\n" + string + "\r\n" + twilsockMessage.getPayload() + (twilsockMessage.getPayload().length() == 0 ? "" : "\r\n");
    }

    public static final TwilsockMessage parse(TwilsockMessage.Companion companion, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (!StringsKt.startsWith$default(str, TWILSOCK_PREFIX, false, 2, (Object) null)) {
            throw new IllegalArgumentException("Invalid twilsock prefix");
        }
        List listSplit$default = StringsKt.split$default(str, new String[]{"\r\n"}, false, 0, 6, (Object) null);
        String str2 = (String) listSplit$default.get(0);
        String str3 = (String) listSplit$default.get(1);
        String str4 = (String) listSplit$default.get(2);
        String str5 = (String) StringsKt.split$default(str2, new char[]{SafeJsonPrimitive.NULL_CHAR}, false, 0, 6, (Object) null).get(2);
        int length = StringsKt.encodeToByteArray(str3).length;
        if (length != Integer.parseInt(str5)) {
            throw new IllegalArgumentException(("Invalid header size: expected = " + str5 + "; actual = " + length).toString());
        }
        JsonObject jsonObject = JsonElementKt.getJsonObject(InternalUtilsKt.getJson().parseToJsonElement(str3));
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        TwilsockMessage.Headers headers = (TwilsockMessage.Headers) json.decodeFromJsonElement(TwilsockMessage.Headers.INSTANCE.serializer(), jsonObject);
        String payloadType = headers.getPayloadType();
        if (payloadType == null) {
            payloadType = "";
        }
        String str6 = payloadType;
        int i = WhenMappings.$EnumSwitchMapping$0[headers.getMethod().ordinal()];
        if (i == 1) {
            return new TwilsockReplyMessage(headers.getRequestId(), str3, jsonObject, str6, str4);
        }
        if (i == 2) {
            return new TwilsockCloseMessage(headers.getRequestId(), str3, jsonObject, str6, str4);
        }
        if (i == 3) {
            return new TwilsockClientUpdateMessage(headers.getRequestId(), str3, jsonObject, str6, str4);
        }
        if (i == 4) {
            return new TwilsockNotificationMessage(headers.getRequestId(), str3, jsonObject, str6, str4);
        }
        if (i == 5) {
            return new TwilsockPingMessage(headers.getRequestId(), str3, jsonObject, str6, str4);
        }
        return new TwilsockMessage(headers.getRequestId(), headers.getMethod(), str3, jsonObject, str6, str4, null, 64, null);
    }
}
