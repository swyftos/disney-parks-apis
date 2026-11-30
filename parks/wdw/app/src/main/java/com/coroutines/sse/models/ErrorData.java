package com.coroutines.sse.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/models/ErrorData;", "", "type", "", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ErrorData {

    /* JADX INFO: renamed from: Ѡ04600460046004600460Ѡ, reason: contains not printable characters */
    public static int f75204600460046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ04600460Ѡ04600460Ѡ, reason: contains not printable characters */
    public static int f7530460046004600460 = 28;

    /* JADX INFO: renamed from: Ѡ0460Ѡ046004600460Ѡ, reason: contains not printable characters */
    public static int f7540460046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠѠ046004600460Ѡ, reason: contains not printable characters */
    public static int f755046004600460 = 1;

    @NotNull
    private String type;

    public ErrorData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
    }

    public static /* synthetic */ ErrorData copy$default(ErrorData errorData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorData.type;
            int i2 = f7530460046004600460;
            if ((i2 * (f755046004600460 + i2)) % f7540460046004600460 != 0) {
                f7530460046004600460 = 43;
                f75204600460046004600460 = m12270460046004600460();
                int i3 = f7530460046004600460;
                if ((i3 * (f755046004600460 + i3)) % f7540460046004600460 != 0) {
                    f7530460046004600460 = m12270460046004600460();
                    f75204600460046004600460 = m12270460046004600460();
                }
            }
        }
        return errorData.copy(str);
    }

    /* JADX INFO: renamed from: Ѡ0460ѠѠѠѠ0460, reason: contains not printable characters */
    public static int m122604600460() {
        return 0;
    }

    /* JADX INFO: renamed from: ѠѠ0460046004600460Ѡ, reason: contains not printable characters */
    public static int m12270460046004600460() {
        return 81;
    }

    /* JADX INFO: renamed from: ѠѠѠѠѠѠ0460, reason: contains not printable characters */
    public static int m12280460() {
        return 1;
    }

    @NotNull
    public final String component1() {
        if (((m12270460046004600460() + f755046004600460) * m12270460046004600460()) % f7540460046004600460 != f75204600460046004600460) {
            f7530460046004600460 = 82;
            f75204600460046004600460 = m12270460046004600460();
        }
        return this.type;
    }

    @NotNull
    public final ErrorData copy(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (((f7530460046004600460 + m12280460()) * f7530460046004600460) % f7540460046004600460 != f75204600460046004600460) {
            int iM12270460046004600460 = m12270460046004600460();
            if ((iM12270460046004600460 * (f755046004600460 + iM12270460046004600460)) % f7540460046004600460 != 0) {
                f7530460046004600460 = m12270460046004600460();
                f75204600460046004600460 = m12270460046004600460();
            }
            f7530460046004600460 = m12270460046004600460();
            f75204600460046004600460 = 56;
        }
        return new ErrorData(type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorData)) {
            return false;
        }
        ErrorData errorData = (ErrorData) other;
        int i = f7530460046004600460;
        if (((f755046004600460 + i) * i) % f7540460046004600460 != m122604600460()) {
            f7530460046004600460 = 26;
            f75204600460046004600460 = m12270460046004600460();
        }
        String str = this.type;
        int i2 = f7530460046004600460;
        if ((i2 * (f755046004600460 + i2)) % f7540460046004600460 != 0) {
            f7530460046004600460 = m12270460046004600460();
            f75204600460046004600460 = 57;
        }
        return Intrinsics.areEqual(str, errorData.type);
    }

    @NotNull
    public final String getType() {
        int i = f7530460046004600460;
        int i2 = f755046004600460;
        int i3 = (i + i2) * i;
        int i4 = f7540460046004600460;
        if (i3 % i4 != f75204600460046004600460) {
            f7530460046004600460 = 75;
            f75204600460046004600460 = 82;
        }
        int i5 = f7530460046004600460;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f7530460046004600460 = m12270460046004600460();
            f755046004600460 = 0;
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode();
        int i = f7530460046004600460;
        int i2 = f755046004600460;
        int i3 = f7540460046004600460;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f75204600460046004600460;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f7530460046004600460 = m12270460046004600460();
                f75204600460046004600460 = m12270460046004600460();
            }
            f7530460046004600460 = 55;
            f75204600460046004600460 = 83;
        }
        return iHashCode;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f7530460046004600460;
        if (((f755046004600460 + i) * i) % f7540460046004600460 != f75204600460046004600460) {
            f7530460046004600460 = 5;
            f75204600460046004600460 = m12270460046004600460();
        }
        this.type = str;
    }

    @NotNull
    public String toString() {
        int i = f7530460046004600460;
        if (((f755046004600460 + i) * i) % f7540460046004600460 != f75204600460046004600460) {
            f7530460046004600460 = 83;
            int iM12270460046004600460 = m12270460046004600460();
            f75204600460046004600460 = iM12270460046004600460;
            int i2 = f7530460046004600460;
            if (((f755046004600460 + i2) * i2) % f7540460046004600460 != iM12270460046004600460) {
                f7530460046004600460 = 30;
                f75204600460046004600460 = m12270460046004600460();
            }
        }
        return "ErrorData(type=" + this.type + ")";
    }
}
