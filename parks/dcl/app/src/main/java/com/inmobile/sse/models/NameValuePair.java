package com.inmobile.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/NameValuePair;", "", "name", "", "value", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getValue", "setValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class NameValuePair {

    /* JADX INFO: renamed from: ѝ045D045Dѝѝ045D045D, reason: contains not printable characters */
    public static int f792045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝѝѝ045D045D, reason: contains not printable characters */
    public static int f793045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝ045D045D, reason: contains not printable characters */
    public static int f794045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝѝ045D045D, reason: contains not printable characters */
    public static int f795045D045D = 59;

    @SerializedName("name")
    private String name;

    @SerializedName("value")
    private String value;

    public NameValuePair(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = str;
    }

    public /* synthetic */ NameValuePair(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ NameValuePair copy$default(NameValuePair nameValuePair, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nameValuePair.name;
        }
        int i2 = i & 2;
        int i3 = f795045D045D;
        if ((i3 * (f794045D045D045D + i3)) % f792045D045D045D045D != 0) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = 56;
        }
        if (i2 != 0) {
            str2 = nameValuePair.value;
        }
        NameValuePair nameValuePairCopy = nameValuePair.copy(str, str2);
        if (((f795045D045D + m5667045D045D045D045D()) * f795045D045D) % f792045D045D045D045D != f793045D045D045D) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = m5668045D045D045D();
        }
        return nameValuePairCopy;
    }

    /* JADX INFO: renamed from: ѝ045D045D045Dѝ045D045D, reason: contains not printable characters */
    public static int m5665045D045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝ045D045D, reason: contains not printable characters */
    public static int m5666045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝ045D045Dѝ045D045D, reason: contains not printable characters */
    public static int m5667045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝ045D045D, reason: contains not printable characters */
    public static int m5668045D045D045D() {
        return 83;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final String component2() {
        String str = this.value;
        int i = f795045D045D;
        if (((f794045D045D045D + i) * i) % f792045D045D045D045D != f793045D045D045D) {
            f795045D045D = 0;
            f793045D045D045D = 73;
            int iM5668045D045D045D = m5668045D045D045D();
            if ((iM5668045D045D045D * (f794045D045D045D + iM5668045D045D045D)) % f792045D045D045D045D != 0) {
                f795045D045D = 7;
                f793045D045D045D = 34;
            }
        }
        return str;
    }

    public final NameValuePair copy(String name, String value) {
        int i = f795045D045D;
        if (((f794045D045D045D + i) * i) % f792045D045D045D045D != f793045D045D045D) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = m5668045D045D045D();
        }
        Intrinsics.checkNotNullParameter(name, "name");
        return new NameValuePair(name, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NameValuePair)) {
            return false;
        }
        NameValuePair nameValuePair = (NameValuePair) other;
        String str = this.name;
        int i = f795045D045D;
        if (((f794045D045D045D + i) * i) % f792045D045D045D045D != 0) {
            if ((i * (m5667045D045D045D045D() + i)) % f792045D045D045D045D != 0) {
                f795045D045D = m5668045D045D045D();
                f793045D045D045D = m5668045D045D045D();
            }
            f795045D045D = 58;
            f793045D045D045D = m5668045D045D045D();
        }
        return Intrinsics.areEqual(str, nameValuePair.name) && Intrinsics.areEqual(this.value, nameValuePair.value);
    }

    public final String getName() {
        String str = this.name;
        int i = f795045D045D;
        int i2 = f794045D045D045D;
        int i3 = f792045D045D045D045D;
        if (((i + i2) * i) % i3 != f793045D045D045D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f795045D045D = m5668045D045D045D();
                f793045D045D045D = m5668045D045D045D();
            }
            f795045D045D = 23;
            f793045D045D045D = m5668045D045D045D();
        }
        return str;
    }

    public final String getValue() {
        int i = f795045D045D;
        int i2 = f794045D045D045D;
        int i3 = (i + i2) * i;
        int i4 = f792045D045D045D045D;
        if (i3 % i4 != f793045D045D045D) {
            f795045D045D = 31;
            f793045D045D045D = 92;
        }
        String str = this.value;
        int i5 = f795045D045D;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = 22;
        }
        return str;
    }

    public int hashCode() {
        int i = f795045D045D;
        int i2 = f794045D045D045D;
        int i3 = f792045D045D045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f795045D045D = m5668045D045D045D();
                f793045D045D045D = 55;
            }
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = 55;
        }
        int iHashCode = this.name.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setName(String str) {
        int i = f795045D045D;
        int i2 = (f794045D045D045D + i) * i;
        int i3 = f792045D045D045D045D;
        if (((m5668045D045D045D() + f794045D045D045D) * m5668045D045D045D()) % f792045D045D045D045D != f793045D045D045D) {
            f795045D045D = 91;
            f793045D045D045D = 94;
        }
        if (i2 % i3 != m5666045D045D045D045D()) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = 47;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setValue(String str) {
        int i = f795045D045D;
        if ((i * (m5667045D045D045D045D() + i)) % f792045D045D045D045D != 0) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = m5668045D045D045D();
            int i2 = f795045D045D;
            if ((i2 * (f794045D045D045D + i2)) % f792045D045D045D045D != 0) {
                f795045D045D = m5668045D045D045D();
                f793045D045D045D = 47;
            }
        }
        this.value = str;
    }

    public String toString() {
        String str = this.name;
        int i = f795045D045D;
        if (((f794045D045D045D + i) * i) % f792045D045D045D045D != f793045D045D045D) {
            f795045D045D = m5668045D045D045D();
            f793045D045D045D = m5668045D045D045D();
        }
        return "NameValuePair(name=" + str + ", value=" + this.value + ")";
    }
}
