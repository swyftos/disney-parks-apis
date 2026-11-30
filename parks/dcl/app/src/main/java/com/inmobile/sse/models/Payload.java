package com.inmobile.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/inmobile/sse/models/Payload;", "", "encryptedBody", "", "header", "Lcom/inmobile/sse/models/PayloadHeader;", "integrity", "Lcom/inmobile/sse/models/PayloadIntegrity;", "(Ljava/lang/String;Lcom/inmobile/sse/models/PayloadHeader;Lcom/inmobile/sse/models/PayloadIntegrity;)V", "getEncryptedBody", "()Ljava/lang/String;", "setEncryptedBody", "(Ljava/lang/String;)V", "getHeader", "()Lcom/inmobile/sse/models/PayloadHeader;", "setHeader", "(Lcom/inmobile/sse/models/PayloadHeader;)V", "getIntegrity", "()Lcom/inmobile/sse/models/PayloadIntegrity;", "setIntegrity", "(Lcom/inmobile/sse/models/PayloadIntegrity;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Payload {

    /* JADX INFO: renamed from: ѳ047304730473ѳѳѳ, reason: contains not printable characters */
    public static int f800047304730473 = 1;

    /* JADX INFO: renamed from: ѳ04730473ѳѳѳѳ, reason: contains not printable characters */
    public static int f80104730473 = 0;

    /* JADX INFO: renamed from: ѳ0473ѳ0473ѳѳѳ, reason: contains not printable characters */
    public static int f80204730473 = 2;

    /* JADX INFO: renamed from: ѳѳ0473ѳѳѳѳ, reason: contains not printable characters */
    public static int f8030473 = 65;

    @SerializedName("encryptedBody")
    private String encryptedBody;

    @SerializedName("header")
    private PayloadHeader header;

    @SerializedName("integrity")
    private PayloadIntegrity integrity;

    public Payload(String encryptedBody, PayloadHeader header, PayloadIntegrity integrity) {
        Intrinsics.checkNotNullParameter(encryptedBody, "encryptedBody");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(integrity, "integrity");
        this.encryptedBody = encryptedBody;
        this.header = header;
        this.integrity = integrity;
    }

    public static /* synthetic */ Payload copy$default(Payload payload, String str, PayloadHeader payloadHeader, PayloadIntegrity payloadIntegrity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payload.encryptedBody;
            int i2 = f8030473;
            if ((i2 * (f800047304730473 + i2)) % m567304730473() != 0) {
                f8030473 = m567404730473();
                f80104730473 = 58;
            }
        }
        if ((i & 2) != 0) {
            payloadHeader = payload.header;
        }
        if ((i & 4) != 0) {
            payloadIntegrity = payload.integrity;
            int i3 = f8030473;
            if ((i3 * (f800047304730473 + i3)) % m567304730473() != 0) {
                f8030473 = m567404730473();
                f80104730473 = 57;
            }
        }
        return payload.copy(str, payloadHeader, payloadIntegrity);
    }

    /* JADX INFO: renamed from: ѳ0473ѳѳ0473ѳѳ, reason: contains not printable characters */
    public static int m567304730473() {
        return 2;
    }

    /* JADX INFO: renamed from: ѳѳ04730473ѳѳѳ, reason: contains not printable characters */
    public static int m567404730473() {
        return 35;
    }

    /* JADX INFO: renamed from: ѳѳѳ0473ѳѳѳ, reason: contains not printable characters */
    public static int m56750473() {
        return 1;
    }

    /* JADX INFO: renamed from: ѳѳѳѳ0473ѳѳ, reason: contains not printable characters */
    public static int m56760473() {
        return 0;
    }

    public final String component1() {
        int i = f8030473;
        int i2 = f800047304730473;
        int i3 = (i + i2) * i;
        int i4 = f80204730473;
        if ((i * (i2 + i)) % i4 != 0) {
            f8030473 = m567404730473();
            f80104730473 = m567404730473();
        }
        if (i3 % i4 != f80104730473) {
            f8030473 = 40;
            f80104730473 = m567404730473();
        }
        return this.encryptedBody;
    }

    public final PayloadHeader component2() {
        int i = f8030473;
        if ((i * (f800047304730473 + i)) % f80204730473 != 0) {
            f8030473 = m567404730473();
            f80104730473 = m567404730473();
        }
        PayloadHeader payloadHeader = this.header;
        int i2 = f8030473;
        if (((f800047304730473 + i2) * i2) % f80204730473 != f80104730473) {
            f8030473 = m567404730473();
            f80104730473 = 86;
        }
        return payloadHeader;
    }

    public final PayloadIntegrity component3() {
        PayloadIntegrity payloadIntegrity = this.integrity;
        int i = f8030473;
        if (((f800047304730473 + i) * i) % f80204730473 != f80104730473) {
            if ((i * (m56750473() + i)) % m567304730473() != 0) {
                f8030473 = m567404730473();
                f80104730473 = m567404730473();
            }
            f8030473 = m567404730473();
            f80104730473 = m567404730473();
        }
        return payloadIntegrity;
    }

    public final Payload copy(String encryptedBody, PayloadHeader header, PayloadIntegrity integrity) {
        Intrinsics.checkNotNullParameter(encryptedBody, "encryptedBody");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(integrity, "integrity");
        Payload payload = new Payload(encryptedBody, header, integrity);
        int i = f8030473;
        int i2 = f800047304730473;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f80204730473 != m56760473()) {
            f8030473 = 91;
            f80104730473 = m567404730473();
        }
        if (i3 % f80204730473 != f80104730473) {
            f8030473 = 13;
            f80104730473 = 81;
        }
        return payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Payload)) {
            return false;
        }
        Payload payload = (Payload) other;
        if (!Intrinsics.areEqual(this.encryptedBody, payload.encryptedBody) || !Intrinsics.areEqual(this.header, payload.header)) {
            return false;
        }
        if (Intrinsics.areEqual(this.integrity, payload.integrity)) {
            return true;
        }
        int i = f8030473;
        if (((f800047304730473 + i) * i) % f80204730473 != 0) {
            f8030473 = m567404730473();
            f80104730473 = m567404730473();
        }
        if ((i * (f800047304730473 + i)) % f80204730473 != 0) {
            f8030473 = 46;
            f80104730473 = 50;
        }
        return false;
    }

    public final String getEncryptedBody() {
        int iM56750473 = f8030473 + m56750473();
        int i = f8030473;
        int i2 = f80204730473;
        if ((iM56750473 * i) % i2 != f80104730473) {
            if ((i * (f800047304730473 + i)) % i2 != 0) {
                f8030473 = m567404730473();
                f80104730473 = m567404730473();
            }
            f8030473 = m567404730473();
            f80104730473 = 83;
        }
        return this.encryptedBody;
    }

    public final PayloadHeader getHeader() {
        int i = f8030473;
        int i2 = f800047304730473;
        int i3 = f80204730473;
        if (((i + i2) * i) % i3 != f80104730473) {
            if (((i2 + i) * i) % i3 != m56760473()) {
                f8030473 = 69;
                f80104730473 = m567404730473();
            }
            f8030473 = m567404730473();
            f80104730473 = 44;
        }
        return this.header;
    }

    public final PayloadIntegrity getIntegrity() {
        int i = f8030473;
        int iM567404730473 = m567404730473();
        int iM56750473 = iM567404730473 * (m56750473() + iM567404730473);
        int i2 = f80204730473;
        if (iM56750473 % i2 != 0) {
            f8030473 = 30;
            f80104730473 = 1;
        }
        if ((i * (f800047304730473 + i)) % i2 != 0) {
            f8030473 = m567404730473();
            f80104730473 = 69;
        }
        return this.integrity;
    }

    public int hashCode() {
        int iHashCode = (((this.encryptedBody.hashCode() * 31) + this.header.hashCode()) * 31) + this.integrity.hashCode();
        int i = f8030473;
        if ((i * (m56750473() + i)) % f80204730473 != 0) {
            f8030473 = 70;
            int iM567404730473 = m567404730473();
            int i2 = f8030473;
            if (((f800047304730473 + i2) * i2) % m567304730473() != f80104730473) {
                f8030473 = m567404730473();
                f80104730473 = 5;
            }
            f80104730473 = iM567404730473;
        }
        return iHashCode;
    }

    public final void setEncryptedBody(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f8030473;
        if ((i * (f800047304730473 + i)) % f80204730473 != 0) {
            f8030473 = m567404730473();
            f80104730473 = m567404730473();
        }
        this.encryptedBody = str;
    }

    public final void setHeader(PayloadHeader payloadHeader) {
        int i = f8030473;
        if ((i * (m56750473() + i)) % f80204730473 != 0) {
            f8030473 = m567404730473();
            f80104730473 = 7;
        }
        if (((f8030473 + m56750473()) * f8030473) % f80204730473 != m56760473()) {
            f8030473 = 84;
            f80104730473 = m567404730473();
        }
        Intrinsics.checkNotNullParameter(payloadHeader, "<set-?>");
        this.header = payloadHeader;
    }

    public final void setIntegrity(PayloadIntegrity payloadIntegrity) {
        Intrinsics.checkNotNullParameter(payloadIntegrity, "<set-?>");
        int iM567404730473 = (m567404730473() + f800047304730473) * m567404730473();
        int i = f80204730473;
        int i2 = iM567404730473 % i;
        int i3 = f80104730473;
        if (i2 != i3) {
            int i4 = f8030473;
            if (((f800047304730473 + i4) * i4) % i != i3) {
                f8030473 = m567404730473();
                f80104730473 = m567404730473();
            }
            f8030473 = m567404730473();
            f80104730473 = 99;
        }
        this.integrity = payloadIntegrity;
    }

    public String toString() {
        int i = f8030473;
        if ((i * (m56750473() + i)) % f80204730473 != 0) {
            f8030473 = m567404730473();
            f80104730473 = 82;
        }
        String str = this.encryptedBody;
        PayloadHeader payloadHeader = this.header;
        PayloadIntegrity payloadIntegrity = this.integrity;
        int i2 = f8030473;
        if ((i2 * (m56750473() + i2)) % f80204730473 != 0) {
            f8030473 = 22;
            f80104730473 = 68;
        }
        return "Payload(encryptedBody=" + str + ", header=" + payloadHeader + ", integrity=" + payloadIntegrity + ")";
    }
}
