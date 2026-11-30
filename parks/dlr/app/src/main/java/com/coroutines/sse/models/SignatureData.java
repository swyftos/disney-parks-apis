package com.coroutines.sse.models;

import com.google.gson.JsonElement;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/inmobile/sse/models/SignatureData;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "version", "entry", "", "Lcom/google/gson/JsonElement;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEntry", "()Ljava/util/List;", "setEntry", "(Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getVersion", "setVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SignatureData {

    /* JADX INFO: renamed from: Є04040404Є0404ЄЄ, reason: contains not printable characters */
    public static int f837040404040404 = 2;

    /* JADX INFO: renamed from: Є0404Є04040404ЄЄ, reason: contains not printable characters */
    public static int f838040404040404 = 0;

    /* JADX INFO: renamed from: Є0404ЄЄ0404ЄЄ, reason: contains not printable characters */
    public static int f83904040404 = 56;

    /* JADX INFO: renamed from: ЄЄ0404Є0404ЄЄ, reason: contains not printable characters */
    public static int f84004040404 = 1;

    @NotNull
    private List<? extends JsonElement> entry;

    @NotNull
    private String type;

    @NotNull
    private String version;

    public SignatureData(@NotNull String str, @NotNull String str2, @NotNull List<? extends JsonElement> list) {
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
        if (((m124104040404() + m12390404040404040404()) * m124104040404()) % m1240040404040404() != f838040404040404) {
            f83904040404 = 10;
            f838040404040404 = 44;
        }
        if ((i & 4) != 0) {
            list = signatureData.entry;
        }
        int i2 = f83904040404;
        if (((f84004040404 + i2) * i2) % m1240040404040404() != f838040404040404) {
            f83904040404 = 76;
            f838040404040404 = 22;
        }
        return signatureData.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: Є0404040404040404ЄЄ, reason: contains not printable characters */
    public static int m12390404040404040404() {
        return 1;
    }

    /* JADX INFO: renamed from: ЄЄ040404040404ЄЄ, reason: contains not printable characters */
    public static int m1240040404040404() {
        return 2;
    }

    /* JADX INFO: renamed from: ЄЄЄ04040404ЄЄ, reason: contains not printable characters */
    public static int m124104040404() {
        return 11;
    }

    /* JADX INFO: renamed from: ЄЄЄЄЄ0404Є, reason: contains not printable characters */
    public static int m12420404() {
        return 0;
    }

    @NotNull
    public final String component1() {
        int i = f83904040404;
        if (((f84004040404 + i) * i) % f837040404040404 != f838040404040404) {
            f83904040404 = 14;
            f838040404040404 = m124104040404();
            int i2 = f83904040404;
            if ((i2 * (f84004040404 + i2)) % f837040404040404 != 0) {
                f83904040404 = m124104040404();
                f838040404040404 = 64;
            }
        }
        return this.type;
    }

    @NotNull
    public final String component2() {
        int i = f83904040404;
        if ((i * (f84004040404 + i)) % f837040404040404 != 0) {
            int iM124104040404 = m124104040404();
            f83904040404 = iM124104040404;
            f838040404040404 = 88;
            if (((f84004040404 + iM124104040404) * iM124104040404) % f837040404040404 != m12420404()) {
                f83904040404 = 96;
                f838040404040404 = m124104040404();
            }
        }
        return this.version;
    }

    @NotNull
    public final List<JsonElement> component3() {
        int i = f83904040404;
        if (((f84004040404 + i) * i) % f837040404040404 != f838040404040404) {
            if (((m124104040404() + f84004040404) * m124104040404()) % m1240040404040404() != f838040404040404) {
                f83904040404 = m124104040404();
                f838040404040404 = 59;
            }
            f83904040404 = 14;
            f838040404040404 = m124104040404();
        }
        return this.entry;
    }

    @NotNull
    public final SignatureData copy(@NotNull String type, @NotNull String version, @NotNull List<? extends JsonElement> entry) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(entry, "entry");
        SignatureData signatureData = new SignatureData(type, version, entry);
        int i = f83904040404;
        int i2 = f84004040404;
        int i3 = (i + i2) * i;
        int i4 = f837040404040404;
        int i5 = i3 % i4;
        int i6 = f838040404040404;
        if (i5 != i6) {
            f83904040404 = 90;
            if (((i2 + 90) * 90) % i4 != i6) {
                f83904040404 = 4;
                f838040404040404 = m124104040404();
            }
            f838040404040404 = 87;
        }
        return signatureData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignatureData)) {
            return false;
        }
        SignatureData signatureData = (SignatureData) other;
        String str = this.type;
        String str2 = signatureData.type;
        int i = f83904040404;
        if (((f84004040404 + i) * i) % m1240040404040404() != f838040404040404) {
            f83904040404 = 69;
            f838040404040404 = 36;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            return false;
        }
        if (Intrinsics.areEqual(this.version, signatureData.version)) {
            return Intrinsics.areEqual(this.entry, signatureData.entry);
        }
        int i2 = f83904040404;
        if (((f84004040404 + i2) * i2) % f837040404040404 != f838040404040404) {
            f83904040404 = 80;
            f838040404040404 = m124104040404();
        }
        return false;
    }

    @NotNull
    public final List<JsonElement> getEntry() {
        List<? extends JsonElement> list = this.entry;
        int i = f83904040404;
        int i2 = f84004040404;
        int i3 = (i + i2) * i;
        int i4 = f837040404040404;
        if (i3 % i4 != f838040404040404) {
            f83904040404 = 23;
            f838040404040404 = 30;
            if (((i2 + 23) * 23) % i4 != 30) {
                f83904040404 = m124104040404();
                f838040404040404 = 42;
            }
        }
        return list;
    }

    @NotNull
    public final String getType() {
        String str = this.type;
        int iM124104040404 = m124104040404();
        if ((iM124104040404 * (f84004040404 + iM124104040404)) % f837040404040404 != 0) {
            f83904040404 = m124104040404();
            f84004040404 = m124104040404();
        }
        int i = f83904040404;
        if ((i * (f84004040404 + i)) % f837040404040404 != 0) {
            f83904040404 = m124104040404();
            f84004040404 = 38;
        }
        return str;
    }

    @NotNull
    public final String getVersion() {
        int i = f83904040404;
        if (((f84004040404 + i) * i) % f837040404040404 != f838040404040404) {
            f83904040404 = m124104040404();
            f838040404040404 = m124104040404();
        }
        String str = this.version;
        int i2 = f83904040404;
        if (((f84004040404 + i2) * i2) % m1240040404040404() != f838040404040404) {
            f83904040404 = m124104040404();
            f838040404040404 = m124104040404();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        int iHashCode2 = this.version.hashCode();
        int iM124104040404 = m124104040404();
        if ((iM124104040404 * (f84004040404 + iM124104040404)) % f837040404040404 != 0) {
            f83904040404 = m124104040404();
            f838040404040404 = m124104040404();
            if (((f83904040404 + m12390404040404040404()) * f83904040404) % f837040404040404 != f838040404040404) {
                f83904040404 = 8;
                f838040404040404 = 44;
            }
        }
        return ((iHashCode + iHashCode2) * 31) + this.entry.hashCode();
    }

    public final void setEntry(@NotNull List<? extends JsonElement> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        int i = f83904040404;
        if ((i * (f84004040404 + i)) % f837040404040404 != 0) {
            f83904040404 = m124104040404();
            f838040404040404 = m124104040404();
        }
        int i2 = f83904040404;
        if (((f84004040404 + i2) * i2) % f837040404040404 != f838040404040404) {
            f83904040404 = 2;
            f838040404040404 = 97;
        }
        this.entry = list;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f83904040404;
        int i2 = f84004040404;
        int i3 = f837040404040404;
        if (((i + i2) * i) % i3 != f838040404040404) {
            if ((i * (i2 + i)) % i3 != 0) {
                f83904040404 = m124104040404();
                f838040404040404 = m124104040404();
            }
            f83904040404 = 36;
            f838040404040404 = m124104040404();
        }
        this.type = str;
    }

    public final void setVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        if (((f83904040404 + m12390404040404040404()) * f83904040404) % f837040404040404 != f838040404040404) {
            f83904040404 = 92;
            f838040404040404 = m124104040404();
        }
        this.version = str;
        int i = f83904040404;
        if (((f84004040404 + i) * i) % f837040404040404 != f838040404040404) {
            f83904040404 = 49;
            f838040404040404 = 61;
        }
    }

    @NotNull
    public String toString() {
        int i = f83904040404;
        if ((i * (f84004040404 + i)) % f837040404040404 != 0) {
            f83904040404 = m124104040404();
            f838040404040404 = m124104040404();
        }
        String str = "SignatureData(type=" + this.type + ", version=" + this.version + ", entry=" + this.entry + ")";
        int i2 = f83904040404;
        if ((i2 * (f84004040404 + i2)) % f837040404040404 != 0) {
            f83904040404 = m124104040404();
            f838040404040404 = m124104040404();
        }
        return str;
    }
}
