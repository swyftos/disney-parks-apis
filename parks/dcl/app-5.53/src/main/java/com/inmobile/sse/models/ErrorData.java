package com.inmobile.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/models/ErrorData;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ErrorData {

    /* JADX INFO: renamed from: Ѡ04600460046004600460Ѡ, reason: contains not printable characters */
    public static int f71104600460046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ04600460Ѡ04600460Ѡ, reason: contains not printable characters */
    public static int f7120460046004600460 = 28;

    /* JADX INFO: renamed from: Ѡ0460Ѡ046004600460Ѡ, reason: contains not printable characters */
    public static int f7130460046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠѠ046004600460Ѡ, reason: contains not printable characters */
    public static int f714046004600460 = 1;
    private String type;

    public ErrorData(String str) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.type = str;
    }

    public static /* synthetic */ ErrorData copy$default(ErrorData errorData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorData.type;
            int i2 = f7120460046004600460;
            if ((i2 * (f714046004600460 + i2)) % f7130460046004600460 != 0) {
                f7120460046004600460 = 43;
                f71104600460046004600460 = m8160460046004600460();
                int i3 = f7120460046004600460;
                if ((i3 * (f714046004600460 + i3)) % f7130460046004600460 != 0) {
                    f7120460046004600460 = m8160460046004600460();
                    f71104600460046004600460 = m8160460046004600460();
                }
            }
        }
        return errorData.copy(str);
    }

    /* JADX INFO: renamed from: Ѡ0460ѠѠѠѠ0460, reason: contains not printable characters */
    public static int m81504600460() {
        return 0;
    }

    /* JADX INFO: renamed from: ѠѠ0460046004600460Ѡ, reason: contains not printable characters */
    public static int m8160460046004600460() {
        return 81;
    }

    /* JADX INFO: renamed from: ѠѠѠѠѠѠ0460, reason: contains not printable characters */
    public static int m8170460() {
        return 1;
    }

    public final String component1() {
        if (((m8160460046004600460() + f714046004600460) * m8160460046004600460()) % f7130460046004600460 != f71104600460046004600460) {
            f7120460046004600460 = 82;
            f71104600460046004600460 = m8160460046004600460();
        }
        return this.type;
    }

    public final ErrorData copy(String type) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        if (((f7120460046004600460 + m8170460()) * f7120460046004600460) % f7130460046004600460 != f71104600460046004600460) {
            int iM8160460046004600460 = m8160460046004600460();
            if ((iM8160460046004600460 * (f714046004600460 + iM8160460046004600460)) % f7130460046004600460 != 0) {
                f7120460046004600460 = m8160460046004600460();
                f71104600460046004600460 = m8160460046004600460();
            }
            f7120460046004600460 = m8160460046004600460();
            f71104600460046004600460 = 56;
        }
        return new ErrorData(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorData)) {
            return false;
        }
        ErrorData errorData = (ErrorData) other;
        int i = f7120460046004600460;
        if (((f714046004600460 + i) * i) % f7130460046004600460 != m81504600460()) {
            f7120460046004600460 = 26;
            f71104600460046004600460 = m8160460046004600460();
        }
        String str = this.type;
        int i2 = f7120460046004600460;
        if ((i2 * (f714046004600460 + i2)) % f7130460046004600460 != 0) {
            f7120460046004600460 = m8160460046004600460();
            f71104600460046004600460 = 57;
        }
        return Intrinsics.areEqual(str, errorData.type);
    }

    public final String getType() {
        int i = f7120460046004600460;
        int i2 = f714046004600460;
        int i3 = (i + i2) * i;
        int i4 = f7130460046004600460;
        if (i3 % i4 != f71104600460046004600460) {
            f7120460046004600460 = 75;
            f71104600460046004600460 = 82;
        }
        int i5 = f7120460046004600460;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f7120460046004600460 = m8160460046004600460();
            f714046004600460 = 0;
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode();
        int i = f7120460046004600460;
        int i2 = f714046004600460;
        int i3 = f7130460046004600460;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f71104600460046004600460;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f7120460046004600460 = m8160460046004600460();
                f71104600460046004600460 = m8160460046004600460();
            }
            f7120460046004600460 = 55;
            f71104600460046004600460 = 83;
        }
        return iHashCode;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f7120460046004600460;
        if (((f714046004600460 + i) * i) % f7130460046004600460 != f71104600460046004600460) {
            f7120460046004600460 = 5;
            f71104600460046004600460 = m8160460046004600460();
        }
        this.type = str;
    }

    public String toString() {
        int i = f7120460046004600460;
        if (((f714046004600460 + i) * i) % f7130460046004600460 != f71104600460046004600460) {
            f7120460046004600460 = 83;
            int iM8160460046004600460 = m8160460046004600460();
            f71104600460046004600460 = iM8160460046004600460;
            int i2 = f7120460046004600460;
            if (((f714046004600460 + i2) * i2) % f7130460046004600460 != iM8160460046004600460) {
                f7120460046004600460 = 30;
                f71104600460046004600460 = m8160460046004600460();
            }
        }
        return "ErrorData(type=" + this.type + ")";
    }
}
