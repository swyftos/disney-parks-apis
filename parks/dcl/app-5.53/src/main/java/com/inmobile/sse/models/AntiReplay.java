package com.inmobile.sse.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/models/AntiReplay;", "", "messageId", "", "messageTs", "", "(Ljava/lang/String;J)V", "getMessageId", "()Ljava/lang/String;", "getMessageTs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AntiReplay {

    /* JADX INFO: renamed from: я044F044F044Fя044Fя, reason: contains not printable characters */
    public static int f683044F044F044F044F = 1;

    /* JADX INFO: renamed from: я044F044Fя044F044Fя, reason: contains not printable characters */
    public static int f684044F044F044F044F = 2;

    /* JADX INFO: renamed from: яя044F044Fя044Fя, reason: contains not printable characters */
    public static int f685044F044F044F = 23;

    /* JADX INFO: renamed from: яя044Fя044F044Fя, reason: contains not printable characters */
    public static int f686044F044F044F;
    private final String messageId;
    private final long messageTs;

    public AntiReplay(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "messageId");
        this.messageId = str;
        this.messageTs = j;
    }

    public static /* synthetic */ AntiReplay copy$default(AntiReplay antiReplay, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = antiReplay.messageId;
        }
        if ((i & 2) != 0) {
            j = antiReplay.messageTs;
        }
        return antiReplay.copy(str, j);
    }

    /* JADX INFO: renamed from: я044Fяя044F044Fя, reason: contains not printable characters */
    public static int m776044F044F044F() {
        return 93;
    }

    /* JADX INFO: renamed from: яяя044F044F044Fя, reason: contains not printable characters */
    public static int m777044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: яяяя044F044Fя, reason: contains not printable characters */
    public static int m778044F044F() {
        return 2;
    }

    public final String component1() {
        String str = this.messageId;
        int i = f685044F044F044F;
        int i2 = f683044F044F044F044F;
        if (((i + i2) * i) % f684044F044F044F044F != 0) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = m776044F044F044F();
        }
        if (((i + i2) * f685044F044F044F) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = 5;
        }
        return str;
    }

    public final long component2() {
        if (((f685044F044F044F + m777044F044F044F()) * f685044F044F044F) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = 86;
            f686044F044F044F = m776044F044F044F();
        }
        long j = this.messageTs;
        int i = f685044F044F044F;
        if (((f683044F044F044F044F + i) * i) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = 73;
        }
        return j;
    }

    public final AntiReplay copy(String messageId, long messageTs) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        AntiReplay antiReplay = new AntiReplay(messageId, messageTs);
        int i = f685044F044F044F;
        if (((f683044F044F044F044F + i) * i) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = 87;
        }
        return antiReplay;
    }

    public boolean equals(Object other) {
        int i = f685044F044F044F;
        if (((f683044F044F044F044F + i) * i) % f684044F044F044F044F != f686044F044F044F) {
            if (((i + m777044F044F044F()) * f685044F044F044F) % f684044F044F044F044F != f686044F044F044F) {
                f685044F044F044F = m776044F044F044F();
                f686044F044F044F = 95;
            }
            f685044F044F044F = 26;
            f686044F044F044F = m776044F044F044F();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntiReplay)) {
            return false;
        }
        AntiReplay antiReplay = (AntiReplay) other;
        return Intrinsics.areEqual(this.messageId, antiReplay.messageId) && this.messageTs == antiReplay.messageTs;
    }

    public final String getMessageId() {
        int i = f685044F044F044F;
        if (((f683044F044F044F044F + i) * i) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = 10;
        }
        String str = this.messageId;
        int i2 = f685044F044F044F;
        if ((i2 * (f683044F044F044F044F + i2)) % m778044F044F() != 0) {
            f685044F044F044F = 33;
            f683044F044F044F044F = m776044F044F044F();
        }
        return str;
    }

    public final long getMessageTs() {
        return this.messageTs;
    }

    public int hashCode() {
        int i = f685044F044F044F;
        if (((f683044F044F044F044F + i) * i) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = m776044F044F044F();
            if (((f685044F044F044F + m777044F044F044F()) * f685044F044F044F) % f684044F044F044F044F != f686044F044F044F) {
                f685044F044F044F = 57;
                f686044F044F044F = 81;
            }
        }
        return (this.messageId.hashCode() * 31) + Long.hashCode(this.messageTs);
    }

    public String toString() {
        String str = this.messageId;
        int i = f685044F044F044F;
        if ((i * (f683044F044F044F044F + i)) % f684044F044F044F044F != 0) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = 82;
        }
        String str2 = "AntiReplay(messageId=" + str + ", messageTs=" + this.messageTs + ")";
        int i2 = f685044F044F044F;
        if (((f683044F044F044F044F + i2) * i2) % f684044F044F044F044F != f686044F044F044F) {
            f685044F044F044F = m776044F044F044F();
            f686044F044F044F = 98;
        }
        return str2;
    }
}
