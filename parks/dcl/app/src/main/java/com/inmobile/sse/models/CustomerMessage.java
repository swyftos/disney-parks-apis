package com.inmobile.sse.models;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/CustomerMessage;", "Ljava/io/Serializable;", "type", "", "data", "Lcom/inmobile/sse/models/CustomerMessageData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/CustomerMessageData;)V", "getData", "()Lcom/inmobile/sse/models/CustomerMessageData;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CustomerMessage implements Serializable {
    private final CustomerMessageData data;
    private final String type;

    public CustomerMessage(String type, CustomerMessageData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.type = type;
        this.data = data;
    }

    public static /* synthetic */ CustomerMessage copy$default(CustomerMessage customerMessage, String str, CustomerMessageData customerMessageData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customerMessage.type;
            int iM5591044F044F = ((m5591044F044F() + m5592044F044F()) * m5591044F044F()) % m5590044F044F044F();
            m5593044F044F();
        }
        int i2 = i & 2;
        int iM5591044F044F2 = m5591044F044F();
        int iM5592044F044F = (iM5591044F044F2 * (m5592044F044F() + iM5591044F044F2)) % m5590044F044F044F();
        if (i2 != 0) {
            customerMessageData = customerMessage.data;
        }
        return customerMessage.copy(str, customerMessageData);
    }

    /* JADX INFO: renamed from: я044F044Fяяя044F, reason: contains not printable characters */
    public static int m5590044F044F044F() {
        return 2;
    }

    /* JADX INFO: renamed from: я044Fяяяя044F, reason: contains not printable characters */
    public static int m5591044F044F() {
        return 23;
    }

    /* JADX INFO: renamed from: яя044Fяяя044F, reason: contains not printable characters */
    public static int m5592044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: яяя044Fяя044F, reason: contains not printable characters */
    public static int m5593044F044F() {
        return 0;
    }

    public final String component1() {
        String str = this.type;
        int iM5591044F044F = m5591044F044F();
        int iM5591044F044F2 = ((m5591044F044F() + m5592044F044F()) * m5591044F044F()) % m5590044F044F044F();
        m5593044F044F();
        int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        return str;
    }

    public final CustomerMessageData component2() {
        if (((m5591044F044F() + m5592044F044F()) * m5591044F044F()) % m5590044F044F044F() != m5593044F044F()) {
            int iM5591044F044F = m5591044F044F();
            int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        }
        return this.data;
    }

    public final CustomerMessage copy(String type, CustomerMessageData data) {
        int iM5591044F044F = m5591044F044F();
        int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        int iM5591044F044F2 = m5591044F044F();
        int iM5592044F044F2 = (iM5591044F044F2 * (m5592044F044F() + iM5591044F044F2)) % m5590044F044F044F();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        return new CustomerMessage(type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerMessage)) {
            return false;
        }
        CustomerMessage customerMessage = (CustomerMessage) other;
        if (!Intrinsics.areEqual(this.type, customerMessage.type)) {
            return false;
        }
        int iM5591044F044F = m5591044F044F();
        int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        if (!Intrinsics.areEqual(this.data, customerMessage.data)) {
            return false;
        }
        int iM5591044F044F2 = ((m5591044F044F() + m5592044F044F()) * m5591044F044F()) % m5590044F044F044F();
        m5593044F044F();
        return true;
    }

    public final CustomerMessageData getData() {
        int iM5591044F044F = m5591044F044F();
        int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        return this.data;
    }

    public final String getType() {
        int iM5591044F044F = m5591044F044F();
        int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        String str = this.type;
        int iM5591044F044F2 = m5591044F044F();
        int iM5592044F044F2 = (iM5591044F044F2 * (m5592044F044F() + iM5591044F044F2)) % m5590044F044F044F();
        return str;
    }

    public int hashCode() {
        int iM5591044F044F = ((m5591044F044F() + m5592044F044F()) * m5591044F044F()) % m5590044F044F044F();
        m5593044F044F();
        String str = this.type;
        int iM5591044F044F2 = m5591044F044F();
        int iM5592044F044F = (iM5591044F044F2 * (m5592044F044F() + iM5591044F044F2)) % m5590044F044F044F();
        return (str.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        String str = "CustomerMessage(type=" + this.type + ", data=" + this.data + ")";
        if (((m5591044F044F() + m5592044F044F()) * m5591044F044F()) % m5590044F044F044F() != m5593044F044F()) {
            int iM5591044F044F = m5591044F044F();
            int iM5592044F044F = (iM5591044F044F * (m5592044F044F() + iM5591044F044F)) % m5590044F044F044F();
        }
        return str;
    }
}
