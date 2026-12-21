package com.twilio.twilsock.util;

import com.twilio.voice.EventKeys;
import com.twilio.voice.VoiceURLConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: http.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/twilio/twilsock/util/HttpMethod;", "", EventKeys.VALUE_KEY, "", "(Ljava/lang/String;II)V", "getValue", "()I", VoiceURLConnection.METHOD_TYPE_POST, "GET", "PUT", VoiceURLConnection.METHOD_TYPE_DELETE, "Companion", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nhttp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 http.kt\ncom/twilio/twilsock/util/HttpMethod\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,41:1\n8541#2,2:42\n8801#2,4:44\n*S KotlinDebug\n*F\n+ 1 http.kt\ncom/twilio/twilsock/util/HttpMethod\n*L\n36#1:42,2\n36#1:44,4\n*E\n"})
public enum HttpMethod {
    POST(0),
    GET(1),
    PUT(2),
    DELETE(3);

    private static final Map<Integer, HttpMethod> map;
    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<HttpMethod> getEntries() {
        return $ENTRIES;
    }

    HttpMethod(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        HttpMethod[] httpMethodArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(httpMethodArrValues.length), 16));
        for (HttpMethod httpMethod : httpMethodArrValues) {
            linkedHashMap.put(Integer.valueOf(httpMethod.value), httpMethod);
        }
        map = linkedHashMap;
    }

    /* JADX INFO: compiled from: http.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/twilio/twilsock/util/HttpMethod$Companion;", "", "()V", "map", "", "", "Lcom/twilio/twilsock/util/HttpMethod;", "fromInt", EventKeys.VALUE_KEY, "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HttpMethod fromInt(int value) {
            HttpMethod httpMethod = (HttpMethod) HttpMethod.map.get(Integer.valueOf(value));
            if (httpMethod != null) {
                return httpMethod;
            }
            throw new IllegalStateException(("Unknown HttpMethod value: " + value).toString());
        }
    }
}
