package com.coroutines.sse.models.appobjects;

import com.coroutines.sse.models.AndroidMessageDigestContainer;
import com.coroutines.sse.models.IApplicationObject;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjects/AmdApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/sse/models/AndroidMessageDigestContainer;", "(Ljava/lang/String;Lcom/inmobile/sse/models/AndroidMessageDigestContainer;)V", "getData", "()Lcom/inmobile/sse/models/AndroidMessageDigestContainer;", "setData", "(Lcom/inmobile/sse/models/AndroidMessageDigestContainer;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AmdApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё04510451ёёёё, reason: contains not printable characters */
    public static int f89704510451 = 2;

    /* JADX INFO: renamed from: ё0451ё0451ёёё, reason: contains not printable characters */
    public static int f89804510451 = 1;

    /* JADX INFO: renamed from: ё0451ёёёёё, reason: contains not printable characters */
    public static int f8990451 = 0;

    /* JADX INFO: renamed from: ѰѰ04700470047004700470, reason: contains not printable characters */
    public static int f90004700470047004700470 = 22;

    @SerializedName("data")
    @NotNull
    private AndroidMessageDigestContainer data;

    @NotNull
    private String type;

    public AmdApplicationObject(@NotNull String str, @NotNull AndroidMessageDigestContainer androidMessageDigestContainer) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(androidMessageDigestContainer, "data");
        this.type = str;
        this.data = androidMessageDigestContainer;
    }

    public static /* synthetic */ AmdApplicationObject copy$default(AmdApplicationObject amdApplicationObject, String str, AndroidMessageDigestContainer androidMessageDigestContainer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = amdApplicationObject.getType();
        }
        int iM12970451 = (m12970451() + f89804510451) * m12970451();
        int i2 = f89704510451;
        if (iM12970451 % i2 != f8990451) {
            f90004700470047004700470 = 58;
            f8990451 = 6;
        }
        if ((i & 2) != 0) {
            int i3 = f90004700470047004700470;
            if (((f89804510451 + i3) * i3) % i2 != f8990451) {
                f90004700470047004700470 = 43;
                f8990451 = 79;
            }
            androidMessageDigestContainer = amdApplicationObject.data;
        }
        return amdApplicationObject.copy(str, androidMessageDigestContainer);
    }

    /* JADX INFO: renamed from: ё045104510451ёёё, reason: contains not printable characters */
    public static int m1294045104510451() {
        return 0;
    }

    /* JADX INFO: renamed from: ёё04510451ёёё, reason: contains not printable characters */
    public static int m129504510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёё0451ёёёё, reason: contains not printable characters */
    public static int m12960451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёёё0451ёёё, reason: contains not printable characters */
    public static int m12970451() {
        return 44;
    }

    @NotNull
    public final String component1() {
        String type = getType();
        int iM12960451 = f90004700470047004700470 + m12960451();
        int i = f90004700470047004700470;
        int iM12970451 = m12970451();
        if ((iM12970451 * (f89804510451 + iM12970451)) % m129504510451() != 0) {
            f90004700470047004700470 = 46;
            f8990451 = 94;
        }
        if ((iM12960451 * i) % m129504510451() != f8990451) {
            f90004700470047004700470 = 46;
            f8990451 = m12970451();
        }
        return type;
    }

    @NotNull
    public final AndroidMessageDigestContainer component2() {
        int i = f90004700470047004700470;
        if ((i * (m12960451() + i)) % f89704510451 != 0) {
            f90004700470047004700470 = m12970451();
            f8990451 = m12970451();
            int i2 = f90004700470047004700470;
            if ((i2 * (m12960451() + i2)) % f89704510451 != 0) {
                f90004700470047004700470 = 23;
                f8990451 = m12970451();
            }
        }
        return this.data;
    }

    @NotNull
    public final AmdApplicationObject copy(@NotNull String type, @NotNull AndroidMessageDigestContainer data) {
        int iM12970451 = m12970451();
        if ((iM12970451 * (f89804510451 + iM12970451)) % f89704510451 != 0) {
            f90004700470047004700470 = m12970451();
            f8990451 = m12970451();
        }
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, "data");
        return new AmdApplicationObject(type, data);
    }

    public boolean equals(@Nullable Object other) {
        int i = f90004700470047004700470;
        if (((f89804510451 + i) * i) % f89704510451 != m1294045104510451()) {
            f90004700470047004700470 = m12970451();
            f8990451 = m12970451();
            int i2 = f90004700470047004700470;
            if ((i2 * (f89804510451 + i2)) % f89704510451 != 0) {
                f90004700470047004700470 = m12970451();
                f8990451 = m12970451();
            }
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmdApplicationObject)) {
            return false;
        }
        AmdApplicationObject amdApplicationObject = (AmdApplicationObject) other;
        return Intrinsics.areEqual(getType(), amdApplicationObject.getType()) && Intrinsics.areEqual(this.data, amdApplicationObject.data);
    }

    @NotNull
    public final AndroidMessageDigestContainer getData() {
        int i = f90004700470047004700470;
        if ((i * (f89804510451 + i)) % f89704510451 != 0) {
            f90004700470047004700470 = 33;
            f8990451 = 53;
        }
        int i2 = f90004700470047004700470;
        if ((i2 * (m12960451() + i2)) % f89704510451 != 0) {
            f90004700470047004700470 = m12970451();
            f8990451 = 4;
        }
        return this.data;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    @NotNull
    public String getType() {
        int iM12960451 = f90004700470047004700470 + m12960451();
        int i = f90004700470047004700470;
        int i2 = f89704510451;
        int i3 = (iM12960451 * i) % i2;
        if (((f89804510451 + i) * i) % i2 != f8990451) {
            f90004700470047004700470 = m12970451();
            f8990451 = m12970451();
        }
        if (i3 != f8990451) {
            f90004700470047004700470 = m12970451();
            f8990451 = 8;
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = getType().hashCode() * 31;
        int iM12970451 = m12970451();
        if ((iM12970451 * (f89804510451 + iM12970451)) % m129504510451() != 0) {
            f90004700470047004700470 = m12970451();
            f8990451 = m12970451();
        }
        int iHashCode2 = iHashCode + this.data.hashCode();
        int i = f90004700470047004700470;
        if ((i * (f89804510451 + i)) % f89704510451 != 0) {
            f90004700470047004700470 = 20;
            f8990451 = 17;
        }
        return iHashCode2;
    }

    public final void setData(@NotNull AndroidMessageDigestContainer androidMessageDigestContainer) {
        int i = f90004700470047004700470;
        if (((f89804510451 + i) * i) % m129504510451() != m1294045104510451()) {
            f90004700470047004700470 = m12970451();
            int iM12970451 = m12970451();
            f8990451 = iM12970451;
            int i2 = f90004700470047004700470;
            if (((f89804510451 + i2) * i2) % f89704510451 != iM12970451) {
                f90004700470047004700470 = 88;
                f8990451 = m12970451();
            }
        }
        Intrinsics.checkNotNullParameter(androidMessageDigestContainer, "<set-?>");
        this.data = androidMessageDigestContainer;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f90004700470047004700470;
        if (((f89804510451 + i) * i) % m129504510451() != f8990451) {
            f90004700470047004700470 = 17;
            f8990451 = 4;
        }
        this.type = str;
        int iM12970451 = m12970451();
        if ((iM12970451 * (f89804510451 + iM12970451)) % f89704510451 != 0) {
            f90004700470047004700470 = m12970451();
            f8990451 = m12970451();
        }
    }

    @NotNull
    public String toString() {
        if (((f90004700470047004700470 + m12960451()) * f90004700470047004700470) % f89704510451 != f8990451) {
            f90004700470047004700470 = 93;
            f8990451 = 62;
        }
        return "AmdApplicationObject(type=" + getType() + ", data=" + this.data + ")";
    }
}
