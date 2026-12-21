package com.inmobile.sse.models;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.twilio.voice.EventKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/models/UbaData;", "", EventKeys.PAYLOAD, "Lcom/google/gson/JsonElement;", "(Lcom/google/gson/JsonElement;)V", "getPayload", "()Lcom/google/gson/JsonElement;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UbaData {

    /* JADX INFO: renamed from: Є04040404Є04040404Є, reason: contains not printable characters */
    public static int f8350404040404040404 = 1;

    /* JADX INFO: renamed from: Є0404Є040404040404Є, reason: contains not printable characters */
    public static int f8360404040404040404 = 79;

    /* JADX INFO: renamed from: ЄЄ0404Є04040404Є, reason: contains not printable characters */
    public static int f837040404040404 = 0;

    /* JADX INFO: renamed from: ЄЄЄ040404040404Є, reason: contains not printable characters */
    public static int f838040404040404 = 2;

    @SerializedName("b_payload")
    private final JsonElement payload;

    public UbaData(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, EventKeys.PAYLOAD);
        this.payload = jsonElement;
    }

    public static /* synthetic */ UbaData copy$default(UbaData ubaData, JsonElement jsonElement, int i, Object obj) {
        if ((i & 1) != 0) {
            int iM939040404040404 = m939040404040404();
            if ((iM939040404040404 * (f8350404040404040404 + iM939040404040404)) % f838040404040404 != 0) {
                f8360404040404040404 = 7;
                int iM939040404040405 = m939040404040404();
                int i2 = f8360404040404040404;
                if (((f8350404040404040404 + i2) * i2) % f838040404040404 != f837040404040404) {
                    f8360404040404040404 = 91;
                    f837040404040404 = m939040404040404();
                }
                f837040404040404 = iM939040404040405;
            }
            jsonElement = ubaData.payload;
        }
        return ubaData.copy(jsonElement);
    }

    /* JADX INFO: renamed from: Є04040404040404040404Є, reason: contains not printable characters */
    public static int m93804040404040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: Є0404ЄЄ04040404Є, reason: contains not printable characters */
    public static int m939040404040404() {
        return 76;
    }

    /* JADX INFO: renamed from: ЄЄ0404040404040404Є, reason: contains not printable characters */
    public static int m9400404040404040404() {
        return 1;
    }

    /* JADX INFO: renamed from: ЄЄЄЄЄЄ0404, reason: contains not printable characters */
    public static int m9410404() {
        return 0;
    }

    public final JsonElement component1() {
        JsonElement jsonElement = this.payload;
        int i = f8360404040404040404;
        int i2 = ((f8350404040404040404 + i) * i) % f838040404040404;
        if (((m939040404040404() + f8350404040404040404) * m939040404040404()) % f838040404040404 != f837040404040404) {
            f8360404040404040404 = m939040404040404();
            f837040404040404 = m939040404040404();
        }
        if (i2 != f837040404040404) {
            f8360404040404040404 = 77;
            f837040404040404 = m939040404040404();
        }
        return jsonElement;
    }

    public final UbaData copy(JsonElement payload) {
        Intrinsics.checkNotNullParameter(payload, EventKeys.PAYLOAD);
        UbaData ubaData = new UbaData(payload);
        if (((f8360404040404040404 + m9400404040404040404()) * f8360404040404040404) % f838040404040404 != f837040404040404) {
            f8360404040404040404 = m939040404040404();
            int iM939040404040404 = m939040404040404();
            f837040404040404 = iM939040404040404;
            int i = f8360404040404040404;
            if (((f8350404040404040404 + i) * i) % f838040404040404 != iM939040404040404) {
                f8360404040404040404 = 42;
                f837040404040404 = 72;
            }
        }
        return ubaData;
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof UbaData) && Intrinsics.areEqual(this.payload, ((UbaData) other).payload);
        }
        int i = f8360404040404040404;
        if (((f8350404040404040404 + i) * i) % f838040404040404 != f837040404040404) {
            f8360404040404040404 = 24;
            int iM939040404040404 = m939040404040404();
            f837040404040404 = iM939040404040404;
            int i2 = f8360404040404040404;
            if (((f8350404040404040404 + i2) * i2) % f838040404040404 != iM939040404040404) {
                f8360404040404040404 = m939040404040404();
                f837040404040404 = m939040404040404();
            }
        }
        return true;
    }

    public final JsonElement getPayload() {
        if (((m939040404040404() + f8350404040404040404) * m939040404040404()) % f838040404040404 != f837040404040404) {
            f837040404040404 = 13;
        }
        return this.payload;
    }

    public int hashCode() {
        JsonElement jsonElement = this.payload;
        int i = f8360404040404040404;
        if (((f8350404040404040404 + i) * i) % f838040404040404 != m9410404()) {
            f8360404040404040404 = 86;
            f837040404040404 = 87;
            if ((86 * (f8350404040404040404 + 86)) % f838040404040404 != 0) {
                f8360404040404040404 = 54;
                f837040404040404 = m939040404040404();
            }
        }
        return jsonElement.hashCode();
    }

    public String toString() {
        String str = "UbaData(payload=" + this.payload + ")";
        int i = f8360404040404040404;
        if (((f8350404040404040404 + i) * i) % m93804040404040404040404() != f837040404040404) {
            f8360404040404040404 = 24;
            f837040404040404 = 43;
            if (((f8350404040404040404 + 24) * 24) % f838040404040404 != 43) {
                f8360404040404040404 = 15;
                f837040404040404 = 47;
            }
        }
        return str;
    }
}
