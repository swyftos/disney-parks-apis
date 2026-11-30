package com.coroutines.sse.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/SignatureList;", "", "type", "", "data", "Lcom/inmobile/sse/models/SignatureData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/SignatureData;)V", "getData", "()Lcom/inmobile/sse/models/SignatureData;", "setData", "(Lcom/inmobile/sse/models/SignatureData;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SignatureList {

    /* JADX INFO: renamed from: Є04040404ЄЄ0404Є, reason: contains not printable characters */
    public static int f872040404040404 = 1;

    /* JADX INFO: renamed from: Є0404ЄЄЄ0404Є, reason: contains not printable characters */
    public static int f87304040404 = 43;

    /* JADX INFO: renamed from: ЄЄ04040404Є0404Є, reason: contains not printable characters */
    public static int f874040404040404 = 2;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄ0404Є, reason: contains not printable characters */
    public static int f87504040404;

    @NotNull
    private SignatureData data;

    @NotNull
    private String type;

    public SignatureList(@NotNull String str, @NotNull SignatureData signatureData) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(signatureData, "data");
        this.type = str;
        this.data = signatureData;
    }

    public static /* synthetic */ SignatureList copy$default(SignatureList signatureList, String str, SignatureData signatureData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signatureList.type;
        }
        if ((i & 2) != 0) {
            signatureData = signatureList.data;
            int i2 = f87304040404;
            if (((f872040404040404 + i2) * i2) % f874040404040404 != f87504040404) {
                f87304040404 = 73;
                f87504040404 = 34;
            }
        }
        return signatureList.copy(str, signatureData);
    }

    /* JADX INFO: renamed from: Є040404040404Є0404Є, reason: contains not printable characters */
    public static int m13450404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: Є0404Є0404Є0404Є, reason: contains not printable characters */
    public static int m1346040404040404() {
        return 78;
    }

    /* JADX INFO: renamed from: ЄЄЄ0404Є0404Є, reason: contains not printable characters */
    public static int m134704040404() {
        return 2;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ04040404Є, reason: contains not printable characters */
    public static int m134804040404() {
        return 1;
    }

    @NotNull
    public final String component1() {
        if (((m1346040404040404() + f872040404040404) * m1346040404040404()) % f874040404040404 != f87504040404) {
            f87304040404 = 36;
            f87504040404 = m1346040404040404();
        }
        String str = this.type;
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % f874040404040404 != f87504040404) {
            f87304040404 = 37;
            f87504040404 = 0;
        }
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SignatureData getData() {
        return this.data;
    }

    @NotNull
    public final SignatureList copy(@NotNull String type, @NotNull SignatureData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % f874040404040404 != f87504040404) {
            int iM1346040404040404 = m1346040404040404();
            f87304040404 = iM1346040404040404;
            f87504040404 = 43;
            if ((iM1346040404040404 * (f872040404040404 + iM1346040404040404)) % f874040404040404 != 0) {
                f87304040404 = 55;
                f87504040404 = m1346040404040404();
            }
        }
        Intrinsics.checkNotNullParameter(data, "data");
        return new SignatureList(type, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof SignatureList) {
            SignatureList signatureList = (SignatureList) other;
            return Intrinsics.areEqual(this.type, signatureList.type) && Intrinsics.areEqual(this.data, signatureList.data);
        }
        int i = f87304040404;
        int i2 = f872040404040404;
        if (((i + i2) * i) % f874040404040404 != f87504040404) {
            if ((i * (i2 + i)) % m134704040404() != 0) {
                f87304040404 = 69;
                f87504040404 = 66;
            }
            f87304040404 = 3;
            f87504040404 = 28;
        }
        return false;
    }

    @NotNull
    public final SignatureData getData() {
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % f874040404040404 != f87504040404) {
            f87304040404 = m1346040404040404();
            f87504040404 = m1346040404040404();
        }
        return this.data;
    }

    @NotNull
    public final String getType() {
        String str = this.type;
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % m134704040404() != f87504040404) {
            f87304040404 = 79;
            f87504040404 = m1346040404040404();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode();
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % f874040404040404 != f87504040404) {
            f87304040404 = 70;
            f87504040404 = m1346040404040404();
        }
        return (iHashCode * 31) + this.data.hashCode();
    }

    public final void setData(@NotNull SignatureData signatureData) {
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % f874040404040404 != f87504040404) {
            f87304040404 = m1346040404040404();
            f87504040404 = m1346040404040404();
        }
        Intrinsics.checkNotNullParameter(signatureData, "<set-?>");
        int i2 = f87304040404;
        if ((i2 * (f872040404040404 + i2)) % f874040404040404 != 0) {
            f87304040404 = 55;
            f87504040404 = m1346040404040404();
        }
        this.data = signatureData;
    }

    public final void setType(@NotNull String str) {
        int i = f87304040404;
        if (((f872040404040404 + i) * i) % f874040404040404 != f87504040404) {
            f87304040404 = 9;
            f87504040404 = 43;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i2 = f87304040404;
        if (((f872040404040404 + i2) * i2) % f874040404040404 != f87504040404) {
            f87304040404 = 99;
            f87504040404 = m1346040404040404();
        }
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "SignatureList(type=" + this.type + ", data=" + this.data + ")";
    }
}
