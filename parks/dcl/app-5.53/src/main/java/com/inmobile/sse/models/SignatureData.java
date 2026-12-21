package com.inmobile.sse.models;

import com.google.gson.JsonElement;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/inmobile/sse/models/SignatureData;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "version", "entry", "", "Lcom/google/gson/JsonElement;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEntry", "()Ljava/util/List;", "setEntry", "(Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getVersion", "setVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SignatureData {

    /* JADX INFO: renamed from: Є04040404Є0404ЄЄ, reason: contains not printable characters */
    public static int f827040404040404 = 2;

    /* JADX INFO: renamed from: Є0404Є04040404ЄЄ, reason: contains not printable characters */
    public static int f828040404040404 = 0;

    /* JADX INFO: renamed from: Є0404ЄЄ0404ЄЄ, reason: contains not printable characters */
    public static int f82904040404 = 56;

    /* JADX INFO: renamed from: ЄЄ0404Є0404ЄЄ, reason: contains not printable characters */
    public static int f83004040404 = 1;
    private List<? extends JsonElement> entry;
    private String type;
    private String version;

    public SignatureData(String str, String str2, List<? extends JsonElement> list) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "version");
        Intrinsics.checkNotNullParameter(list, "entry");
        this.type = str;
        this.version = str2;
        this.entry = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignatureData copy$default(SignatureData signatureData, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signatureData.type;
        }
        if ((i & 2) != 0) {
            str2 = signatureData.version;
        }
        if (((m93204040404() + m9300404040404040404()) * m93204040404()) % m931040404040404() != f828040404040404) {
            f82904040404 = 10;
            f828040404040404 = 44;
        }
        if ((i & 4) != 0) {
            list = signatureData.entry;
        }
        int i2 = f82904040404;
        if (((f83004040404 + i2) * i2) % m931040404040404() != f828040404040404) {
            f82904040404 = 76;
            f828040404040404 = 22;
        }
        return signatureData.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: Є0404040404040404ЄЄ, reason: contains not printable characters */
    public static int m9300404040404040404() {
        return 1;
    }

    /* JADX INFO: renamed from: ЄЄ040404040404ЄЄ, reason: contains not printable characters */
    public static int m931040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: ЄЄЄ04040404ЄЄ, reason: contains not printable characters */
    public static int m93204040404() {
        return 11;
    }

    /* JADX INFO: renamed from: ЄЄЄЄЄ0404Є, reason: contains not printable characters */
    public static int m9330404() {
        return 0;
    }

    public final String component1() {
        int i = f82904040404;
        if (((f83004040404 + i) * i) % f827040404040404 != f828040404040404) {
            f82904040404 = 14;
            f828040404040404 = m93204040404();
            int i2 = f82904040404;
            if ((i2 * (f83004040404 + i2)) % f827040404040404 != 0) {
                f82904040404 = m93204040404();
                f828040404040404 = 64;
            }
        }
        return this.type;
    }

    public final String component2() {
        int i = f82904040404;
        if ((i * (f83004040404 + i)) % f827040404040404 != 0) {
            int iM93204040404 = m93204040404();
            f82904040404 = iM93204040404;
            f828040404040404 = 88;
            if (((f83004040404 + iM93204040404) * iM93204040404) % f827040404040404 != m9330404()) {
                f82904040404 = 96;
                f828040404040404 = m93204040404();
            }
        }
        return this.version;
    }

    public final List<JsonElement> component3() {
        int i = f82904040404;
        if (((f83004040404 + i) * i) % f827040404040404 != f828040404040404) {
            if (((m93204040404() + f83004040404) * m93204040404()) % m931040404040404() != f828040404040404) {
                f82904040404 = m93204040404();
                f828040404040404 = 59;
            }
            f82904040404 = 14;
            f828040404040404 = m93204040404();
        }
        return this.entry;
    }

    public final SignatureData copy(String type, String version, List<? extends JsonElement> entry) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(entry, "entry");
        SignatureData signatureData = new SignatureData(type, version, entry);
        int i = f82904040404;
        int i2 = f83004040404;
        int i3 = (i + i2) * i;
        int i4 = f827040404040404;
        int i5 = i3 % i4;
        int i6 = f828040404040404;
        if (i5 != i6) {
            f82904040404 = 90;
            if (((i2 + 90) * 90) % i4 != i6) {
                f82904040404 = 4;
                f828040404040404 = m93204040404();
            }
            f828040404040404 = 87;
        }
        return signatureData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignatureData)) {
            return false;
        }
        SignatureData signatureData = (SignatureData) other;
        String str = this.type;
        String str2 = signatureData.type;
        int i = f82904040404;
        if (((f83004040404 + i) * i) % m931040404040404() != f828040404040404) {
            f82904040404 = 69;
            f828040404040404 = 36;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            return false;
        }
        if (Intrinsics.areEqual(this.version, signatureData.version)) {
            return Intrinsics.areEqual(this.entry, signatureData.entry);
        }
        int i2 = f82904040404;
        if (((f83004040404 + i2) * i2) % f827040404040404 != f828040404040404) {
            f82904040404 = 80;
            f828040404040404 = m93204040404();
        }
        return false;
    }

    public final List<JsonElement> getEntry() {
        List list = this.entry;
        int i = f82904040404;
        int i2 = f83004040404;
        int i3 = (i + i2) * i;
        int i4 = f827040404040404;
        if (i3 % i4 != f828040404040404) {
            f82904040404 = 23;
            f828040404040404 = 30;
            if (((i2 + 23) * 23) % i4 != 30) {
                f82904040404 = m93204040404();
                f828040404040404 = 42;
            }
        }
        return list;
    }

    public final String getType() {
        String str = this.type;
        int iM93204040404 = m93204040404();
        if ((iM93204040404 * (f83004040404 + iM93204040404)) % f827040404040404 != 0) {
            f82904040404 = m93204040404();
            f83004040404 = m93204040404();
        }
        int i = f82904040404;
        if ((i * (f83004040404 + i)) % f827040404040404 != 0) {
            f82904040404 = m93204040404();
            f83004040404 = 38;
        }
        return str;
    }

    public final String getVersion() {
        int i = f82904040404;
        if (((f83004040404 + i) * i) % f827040404040404 != f828040404040404) {
            f82904040404 = m93204040404();
            f828040404040404 = m93204040404();
        }
        String str = this.version;
        int i2 = f82904040404;
        if (((f83004040404 + i2) * i2) % m931040404040404() != f828040404040404) {
            f82904040404 = m93204040404();
            f828040404040404 = m93204040404();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        int iHashCode2 = this.version.hashCode();
        int iM93204040404 = m93204040404();
        if ((iM93204040404 * (f83004040404 + iM93204040404)) % f827040404040404 != 0) {
            f82904040404 = m93204040404();
            f828040404040404 = m93204040404();
            if (((f82904040404 + m9300404040404040404()) * f82904040404) % f827040404040404 != f828040404040404) {
                f82904040404 = 8;
                f828040404040404 = 44;
            }
        }
        return ((iHashCode + iHashCode2) * 31) + this.entry.hashCode();
    }

    public final void setEntry(List<? extends JsonElement> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        int i = f82904040404;
        if ((i * (f83004040404 + i)) % f827040404040404 != 0) {
            f82904040404 = m93204040404();
            f828040404040404 = m93204040404();
        }
        int i2 = f82904040404;
        if (((f83004040404 + i2) * i2) % f827040404040404 != f828040404040404) {
            f82904040404 = 2;
            f828040404040404 = 97;
        }
        this.entry = list;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f82904040404;
        int i2 = f83004040404;
        int i3 = f827040404040404;
        if (((i + i2) * i) % i3 != f828040404040404) {
            if ((i * (i2 + i)) % i3 != 0) {
                f82904040404 = m93204040404();
                f828040404040404 = m93204040404();
            }
            f82904040404 = 36;
            f828040404040404 = m93204040404();
        }
        this.type = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        if (((f82904040404 + m9300404040404040404()) * f82904040404) % f827040404040404 != f828040404040404) {
            f82904040404 = 92;
            f828040404040404 = m93204040404();
        }
        this.version = str;
        int i = f82904040404;
        if (((f83004040404 + i) * i) % f827040404040404 != f828040404040404) {
            f82904040404 = 49;
            f828040404040404 = 61;
        }
    }

    public String toString() {
        int i = f82904040404;
        if ((i * (f83004040404 + i)) % f827040404040404 != 0) {
            f82904040404 = m93204040404();
            f828040404040404 = m93204040404();
        }
        String str = "SignatureData(type=" + this.type + ", version=" + this.version + ", entry=" + this.entry + ")";
        int i2 = f82904040404;
        if ((i2 * (f83004040404 + i2)) % f827040404040404 != 0) {
            f82904040404 = m93204040404();
            f828040404040404 = m93204040404();
        }
        return str;
    }
}
