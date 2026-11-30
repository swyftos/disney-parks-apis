package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/models/NameValuePair;", MMEConstants.EMPTY, "name", MMEConstants.EMPTY, "value", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getValue", "setValue", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class NameValuePair {

    /* JADX INFO: renamed from: ѝ045D045Dѝѝ045D045D, reason: contains not printable characters */
    public static int f751045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝѝѝ045D045D, reason: contains not printable characters */
    public static int f752045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝ045D045D, reason: contains not printable characters */
    public static int f753045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝѝ045D045D, reason: contains not printable characters */
    public static int f754045D045D = 59;

    @SerializedName("name")
    private String name;

    @SerializedName("value")
    private String value;

    public NameValuePair(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.value = str2;
    }

    public static /* synthetic */ NameValuePair copy$default(NameValuePair nameValuePair, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nameValuePair.name;
        }
        int i2 = i & 2;
        int i3 = f754045D045D;
        if ((i3 * (f753045D045D045D + i3)) % f751045D045D045D045D != 0) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = 56;
        }
        if (i2 != 0) {
            str2 = nameValuePair.value;
        }
        NameValuePair nameValuePairCopy = nameValuePair.copy(str, str2);
        if (((f754045D045D + m833045D045D045D045D()) * f754045D045D) % f751045D045D045D045D != f752045D045D045D) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = m834045D045D045D();
        }
        return nameValuePairCopy;
    }

    /* JADX INFO: renamed from: ѝ045D045D045Dѝ045D045D, reason: contains not printable characters */
    public static int m831045D045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝ045D045D, reason: contains not printable characters */
    public static int m832045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝ045D045Dѝ045D045D, reason: contains not printable characters */
    public static int m833045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝ045D045D, reason: contains not printable characters */
    public static int m834045D045D045D() {
        return 83;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final String component2() {
        String str = this.value;
        int i = f754045D045D;
        if (((f753045D045D045D + i) * i) % f751045D045D045D045D != f752045D045D045D) {
            f754045D045D = 0;
            f752045D045D045D = 73;
            int iM834045D045D045D = m834045D045D045D();
            if ((iM834045D045D045D * (f753045D045D045D + iM834045D045D045D)) % f751045D045D045D045D != 0) {
                f754045D045D = 7;
                f752045D045D045D = 34;
            }
        }
        return str;
    }

    public final NameValuePair copy(String name, String value) {
        int i = f754045D045D;
        if (((f753045D045D045D + i) * i) % f751045D045D045D045D != f752045D045D045D) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = m834045D045D045D();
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
        int i = f754045D045D;
        if (((f753045D045D045D + i) * i) % f751045D045D045D045D != 0) {
            if ((i * (m833045D045D045D045D() + i)) % f751045D045D045D045D != 0) {
                f754045D045D = m834045D045D045D();
                f752045D045D045D = m834045D045D045D();
            }
            f754045D045D = 58;
            f752045D045D045D = m834045D045D045D();
        }
        return Intrinsics.areEqual(str, nameValuePair.name) && Intrinsics.areEqual(this.value, nameValuePair.value);
    }

    public final String getName() {
        String str = this.name;
        int i = f754045D045D;
        int i2 = f753045D045D045D;
        int i3 = f751045D045D045D045D;
        if (((i + i2) * i) % i3 != f752045D045D045D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f754045D045D = m834045D045D045D();
                f752045D045D045D = m834045D045D045D();
            }
            f754045D045D = 23;
            f752045D045D045D = m834045D045D045D();
        }
        return str;
    }

    public final String getValue() {
        int i = f754045D045D;
        int i2 = f753045D045D045D;
        int i3 = (i + i2) * i;
        int i4 = f751045D045D045D045D;
        if (i3 % i4 != f752045D045D045D) {
            f754045D045D = 31;
            f752045D045D045D = 92;
        }
        String str = this.value;
        int i5 = f754045D045D;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = 22;
        }
        return str;
    }

    public int hashCode() {
        int i = f754045D045D;
        int i2 = f753045D045D045D;
        int i3 = f751045D045D045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f754045D045D = m834045D045D045D();
                f752045D045D045D = 55;
            }
            f754045D045D = m834045D045D045D();
            f752045D045D045D = 55;
        }
        int iHashCode = this.name.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setName(String str) {
        int i = f754045D045D;
        int i2 = (f753045D045D045D + i) * i;
        int i3 = f751045D045D045D045D;
        if (((m834045D045D045D() + f753045D045D045D) * m834045D045D045D()) % f751045D045D045D045D != f752045D045D045D) {
            f754045D045D = 91;
            f752045D045D045D = 94;
        }
        if (i2 % i3 != m832045D045D045D045D()) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = 47;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setValue(String str) {
        int i = f754045D045D;
        if ((i * (m833045D045D045D045D() + i)) % f751045D045D045D045D != 0) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = m834045D045D045D();
            int i2 = f754045D045D;
            if ((i2 * (f753045D045D045D + i2)) % f751045D045D045D045D != 0) {
                f754045D045D = m834045D045D045D();
                f752045D045D045D = 47;
            }
        }
        this.value = str;
    }

    public String toString() {
        String str = this.name;
        int i = f754045D045D;
        if (((f753045D045D045D + i) * i) % f751045D045D045D045D != f752045D045D045D) {
            f754045D045D = m834045D045D045D();
            f752045D045D045D = m834045D045D045D();
        }
        return "NameValuePair(name=" + str + ", value=" + this.value + ")";
    }

    public /* synthetic */ NameValuePair(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
