package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/inmobile/sse/models/Payload;", MMEConstants.EMPTY, "encryptedBody", MMEConstants.EMPTY, "header", "Lcom/inmobile/sse/models/PayloadHeader;", "integrity", "Lcom/inmobile/sse/models/PayloadIntegrity;", "(Ljava/lang/String;Lcom/inmobile/sse/models/PayloadHeader;Lcom/inmobile/sse/models/PayloadIntegrity;)V", "getEncryptedBody", "()Ljava/lang/String;", "setEncryptedBody", "(Ljava/lang/String;)V", "getHeader", "()Lcom/inmobile/sse/models/PayloadHeader;", "setHeader", "(Lcom/inmobile/sse/models/PayloadHeader;)V", "getIntegrity", "()Lcom/inmobile/sse/models/PayloadIntegrity;", "setIntegrity", "(Lcom/inmobile/sse/models/PayloadIntegrity;)V", "component1", "component2", "component3", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class Payload {

    /* JADX INFO: renamed from: ѳ047304730473ѳѳѳ, reason: contains not printable characters */
    public static int f759047304730473 = 1;

    /* JADX INFO: renamed from: ѳ04730473ѳѳѳѳ, reason: contains not printable characters */
    public static int f76004730473 = 0;

    /* JADX INFO: renamed from: ѳ0473ѳ0473ѳѳѳ, reason: contains not printable characters */
    public static int f76104730473 = 2;

    /* JADX INFO: renamed from: ѳѳ0473ѳѳѳѳ, reason: contains not printable characters */
    public static int f7620473 = 65;

    @SerializedName("encryptedBody")
    private String encryptedBody;

    @SerializedName("header")
    private PayloadHeader header;

    @SerializedName("integrity")
    private PayloadIntegrity integrity;

    public Payload(String str, PayloadHeader payloadHeader, PayloadIntegrity payloadIntegrity) {
        Intrinsics.checkNotNullParameter(str, "encryptedBody");
        Intrinsics.checkNotNullParameter(payloadHeader, "header");
        Intrinsics.checkNotNullParameter(payloadIntegrity, "integrity");
        this.encryptedBody = str;
        this.header = payloadHeader;
        this.integrity = payloadIntegrity;
    }

    public static /* synthetic */ Payload copy$default(Payload payload, String str, PayloadHeader payloadHeader, PayloadIntegrity payloadIntegrity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payload.encryptedBody;
            int i2 = f7620473;
            if ((i2 * (f759047304730473 + i2)) % m83904730473() != 0) {
                f7620473 = m84004730473();
                f76004730473 = 58;
            }
        }
        if ((i & 2) != 0) {
            payloadHeader = payload.header;
        }
        if ((i & 4) != 0) {
            payloadIntegrity = payload.integrity;
            int i3 = f7620473;
            if ((i3 * (f759047304730473 + i3)) % m83904730473() != 0) {
                f7620473 = m84004730473();
                f76004730473 = 57;
            }
        }
        return payload.copy(str, payloadHeader, payloadIntegrity);
    }

    /* JADX INFO: renamed from: ѳ0473ѳѳ0473ѳѳ, reason: contains not printable characters */
    public static int m83904730473() {
        return 2;
    }

    /* JADX INFO: renamed from: ѳѳ04730473ѳѳѳ, reason: contains not printable characters */
    public static int m84004730473() {
        return 35;
    }

    /* JADX INFO: renamed from: ѳѳѳ0473ѳѳѳ, reason: contains not printable characters */
    public static int m8410473() {
        return 1;
    }

    /* JADX INFO: renamed from: ѳѳѳѳ0473ѳѳ, reason: contains not printable characters */
    public static int m8420473() {
        return 0;
    }

    public final String component1() {
        int i = f7620473;
        int i2 = f759047304730473;
        int i3 = (i + i2) * i;
        int i4 = f76104730473;
        if ((i * (i2 + i)) % i4 != 0) {
            f7620473 = m84004730473();
            f76004730473 = m84004730473();
        }
        if (i3 % i4 != f76004730473) {
            f7620473 = 40;
            f76004730473 = m84004730473();
        }
        return this.encryptedBody;
    }

    public final PayloadHeader component2() {
        int i = f7620473;
        if ((i * (f759047304730473 + i)) % f76104730473 != 0) {
            f7620473 = m84004730473();
            f76004730473 = m84004730473();
        }
        PayloadHeader payloadHeader = this.header;
        int i2 = f7620473;
        if (((f759047304730473 + i2) * i2) % f76104730473 != f76004730473) {
            f7620473 = m84004730473();
            f76004730473 = 86;
        }
        return payloadHeader;
    }

    public final PayloadIntegrity component3() {
        PayloadIntegrity payloadIntegrity = this.integrity;
        int i = f7620473;
        if (((f759047304730473 + i) * i) % f76104730473 != f76004730473) {
            if ((i * (m8410473() + i)) % m83904730473() != 0) {
                f7620473 = m84004730473();
                f76004730473 = m84004730473();
            }
            f7620473 = m84004730473();
            f76004730473 = m84004730473();
        }
        return payloadIntegrity;
    }

    public final Payload copy(String encryptedBody, PayloadHeader header, PayloadIntegrity integrity) {
        Intrinsics.checkNotNullParameter(encryptedBody, "encryptedBody");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(integrity, "integrity");
        Payload payload = new Payload(encryptedBody, header, integrity);
        int i = f7620473;
        int i2 = f759047304730473;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f76104730473 != m8420473()) {
            f7620473 = 91;
            f76004730473 = m84004730473();
        }
        if (i3 % f76104730473 != f76004730473) {
            f7620473 = 13;
            f76004730473 = 81;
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
        int i = f7620473;
        if (((f759047304730473 + i) * i) % f76104730473 != 0) {
            f7620473 = m84004730473();
            f76004730473 = m84004730473();
        }
        if ((i * (f759047304730473 + i)) % f76104730473 != 0) {
            f7620473 = 46;
            f76004730473 = 50;
        }
        return false;
    }

    public final String getEncryptedBody() {
        int iM8410473 = f7620473 + m8410473();
        int i = f7620473;
        int i2 = f76104730473;
        if ((iM8410473 * i) % i2 != f76004730473) {
            if ((i * (f759047304730473 + i)) % i2 != 0) {
                f7620473 = m84004730473();
                f76004730473 = m84004730473();
            }
            f7620473 = m84004730473();
            f76004730473 = 83;
        }
        return this.encryptedBody;
    }

    public final PayloadHeader getHeader() {
        int i = f7620473;
        int i2 = f759047304730473;
        int i3 = f76104730473;
        if (((i + i2) * i) % i3 != f76004730473) {
            if (((i2 + i) * i) % i3 != m8420473()) {
                f7620473 = 69;
                f76004730473 = m84004730473();
            }
            f7620473 = m84004730473();
            f76004730473 = 44;
        }
        return this.header;
    }

    public final PayloadIntegrity getIntegrity() {
        int i = f7620473;
        int iM84004730473 = m84004730473();
        int iM8410473 = iM84004730473 * (m8410473() + iM84004730473);
        int i2 = f76104730473;
        if (iM8410473 % i2 != 0) {
            f7620473 = 30;
            f76004730473 = 1;
        }
        if ((i * (f759047304730473 + i)) % i2 != 0) {
            f7620473 = m84004730473();
            f76004730473 = 69;
        }
        return this.integrity;
    }

    public int hashCode() {
        int iHashCode = (((this.encryptedBody.hashCode() * 31) + this.header.hashCode()) * 31) + this.integrity.hashCode();
        int i = f7620473;
        if ((i * (m8410473() + i)) % f76104730473 != 0) {
            f7620473 = 70;
            int iM84004730473 = m84004730473();
            int i2 = f7620473;
            if (((f759047304730473 + i2) * i2) % m83904730473() != f76004730473) {
                f7620473 = m84004730473();
                f76004730473 = 5;
            }
            f76004730473 = iM84004730473;
        }
        return iHashCode;
    }

    public final void setEncryptedBody(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f7620473;
        if ((i * (f759047304730473 + i)) % f76104730473 != 0) {
            f7620473 = m84004730473();
            f76004730473 = m84004730473();
        }
        this.encryptedBody = str;
    }

    public final void setHeader(PayloadHeader payloadHeader) {
        int i = f7620473;
        if ((i * (m8410473() + i)) % f76104730473 != 0) {
            f7620473 = m84004730473();
            f76004730473 = 7;
        }
        if (((f7620473 + m8410473()) * f7620473) % f76104730473 != m8420473()) {
            f7620473 = 84;
            f76004730473 = m84004730473();
        }
        Intrinsics.checkNotNullParameter(payloadHeader, "<set-?>");
        this.header = payloadHeader;
    }

    public final void setIntegrity(PayloadIntegrity payloadIntegrity) {
        Intrinsics.checkNotNullParameter(payloadIntegrity, "<set-?>");
        int iM84004730473 = (m84004730473() + f759047304730473) * m84004730473();
        int i = f76104730473;
        int i2 = iM84004730473 % i;
        int i3 = f76004730473;
        if (i2 != i3) {
            int i4 = f7620473;
            if (((f759047304730473 + i4) * i4) % i != i3) {
                f7620473 = m84004730473();
                f76004730473 = m84004730473();
            }
            f7620473 = m84004730473();
            f76004730473 = 99;
        }
        this.integrity = payloadIntegrity;
    }

    public String toString() {
        int i = f7620473;
        if ((i * (m8410473() + i)) % f76104730473 != 0) {
            f7620473 = m84004730473();
            f76004730473 = 82;
        }
        String str = this.encryptedBody;
        PayloadHeader payloadHeader = this.header;
        PayloadIntegrity payloadIntegrity = this.integrity;
        int i2 = f7620473;
        if ((i2 * (m8410473() + i2)) % f76104730473 != 0) {
            f7620473 = 22;
            f76004730473 = 68;
        }
        return "Payload(encryptedBody=" + str + ", header=" + payloadHeader + ", integrity=" + payloadIntegrity + ")";
    }
}
