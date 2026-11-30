package com.coroutines.sse.models.appobjects;

import com.coroutines.sse.models.IApplicationObject;
import com.coroutines.sse.models.UbaData;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjects/UbaApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/sse/models/UbaData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/UbaData;)V", "getData", "()Lcom/inmobile/sse/models/UbaData;", "setData", "(Lcom/inmobile/sse/models/UbaData;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UbaApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё045104510451ёё0451, reason: contains not printable characters */
    public static int f9170451045104510451 = 22;

    /* JADX INFO: renamed from: ё04510451ё0451ё0451, reason: contains not printable characters */
    public static int f9180451045104510451 = 0;

    /* JADX INFO: renamed from: ё0451ёё0451ё0451, reason: contains not printable characters */
    public static int f919045104510451 = 2;

    /* JADX INFO: renamed from: ёёёё0451ё0451, reason: contains not printable characters */
    public static int f92004510451 = 1;

    @SerializedName("data")
    @Nullable
    private UbaData data;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    @NotNull
    private String type;

    public UbaApplicationObject(@NotNull String str, @Nullable UbaData ubaData) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.type = str;
        this.data = ubaData;
    }

    public static /* synthetic */ UbaApplicationObject copy$default(UbaApplicationObject ubaApplicationObject, String str, UbaData ubaData, int i, Object obj) {
        int i2 = f9170451045104510451;
        if (((f92004510451 + i2) * i2) % f919045104510451 != f9180451045104510451) {
            f9170451045104510451 = 45;
            f9180451045104510451 = m1315045104510451();
        }
        if ((i & 1) != 0) {
            str = ubaApplicationObject.getType();
        }
        int i3 = f9170451045104510451;
        if ((i3 * (m13140451045104510451() + i3)) % f919045104510451 != 0) {
            f9170451045104510451 = 6;
            f9180451045104510451 = m1315045104510451();
        }
        if ((i & 2) != 0) {
            ubaData = ubaApplicationObject.data;
        }
        return ubaApplicationObject.copy(str, ubaData);
    }

    /* JADX INFO: renamed from: ё0451ё04510451ё0451, reason: contains not printable characters */
    public static int m13130451045104510451() {
        return 0;
    }

    /* JADX INFO: renamed from: ёё045104510451ё0451, reason: contains not printable characters */
    public static int m13140451045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёё0451ё0451ё0451, reason: contains not printable characters */
    public static int m1315045104510451() {
        return 20;
    }

    /* JADX INFO: renamed from: ёёё04510451ё0451, reason: contains not printable characters */
    public static int m1316045104510451() {
        return 2;
    }

    @NotNull
    public final String component1() {
        if (((m1315045104510451() + f92004510451) * m1315045104510451()) % f919045104510451 != m13130451045104510451()) {
            int iM1315045104510451 = m1315045104510451();
            int i = f9170451045104510451;
            if ((i * (f92004510451 + i)) % f919045104510451 != 0) {
                f9170451045104510451 = 98;
                f9180451045104510451 = m1315045104510451();
            }
            f9170451045104510451 = iM1315045104510451;
            f9180451045104510451 = m1315045104510451();
        }
        return getType();
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UbaData getData() {
        return this.data;
    }

    @NotNull
    public final UbaApplicationObject copy(@NotNull String type, @Nullable UbaData data) {
        int i = f9170451045104510451;
        int i2 = f92004510451;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % m1316045104510451() != f9180451045104510451) {
            f9170451045104510451 = m1315045104510451();
            f9180451045104510451 = 88;
        }
        if (i3 % f919045104510451 != f9180451045104510451) {
            f9170451045104510451 = m1315045104510451();
            f9180451045104510451 = 53;
        }
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        return new UbaApplicationObject(type, data);
    }

    public boolean equals(@Nullable Object other) {
        int i = f9170451045104510451;
        if ((i * (m13140451045104510451() + i)) % f919045104510451 != 0) {
            f9170451045104510451 = 30;
            f9180451045104510451 = m1315045104510451();
        }
        if (this == other) {
            return true;
        }
        if (other instanceof UbaApplicationObject) {
            UbaApplicationObject ubaApplicationObject = (UbaApplicationObject) other;
            return Intrinsics.areEqual(getType(), ubaApplicationObject.getType()) && Intrinsics.areEqual(this.data, ubaApplicationObject.data);
        }
        int i2 = f9170451045104510451;
        if (((f92004510451 + i2) * i2) % f919045104510451 != f9180451045104510451) {
            f9170451045104510451 = 9;
            f9180451045104510451 = 28;
        }
        return false;
    }

    @Nullable
    public final UbaData getData() {
        return this.data;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    @NotNull
    public String getType() {
        int i = f9170451045104510451;
        if (((f92004510451 + i) * i) % f919045104510451 != f9180451045104510451) {
            f9170451045104510451 = 6;
            f9180451045104510451 = m1315045104510451();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = getType().hashCode() * 31;
        UbaData ubaData = this.data;
        int i = f9170451045104510451;
        if (((f92004510451 + i) * i) % f919045104510451 != f9180451045104510451) {
            f9170451045104510451 = 36;
            f9180451045104510451 = m1315045104510451();
            int i2 = f9170451045104510451;
            if ((i2 * (m13140451045104510451() + i2)) % f919045104510451 != 0) {
                f9170451045104510451 = 14;
                f9180451045104510451 = 49;
            }
        }
        return iHashCode + (ubaData == null ? 0 : this.data.hashCode());
    }

    public final void setData(@Nullable UbaData ubaData) {
        if (((m1315045104510451() + f92004510451) * m1315045104510451()) % f919045104510451 != f9180451045104510451) {
            int iM1315045104510451 = m1315045104510451();
            f9170451045104510451 = iM1315045104510451;
            if ((iM1315045104510451 * (f92004510451 + iM1315045104510451)) % f919045104510451 != 0) {
                f9170451045104510451 = m1315045104510451();
                f9180451045104510451 = m1315045104510451();
            }
            f9180451045104510451 = 7;
        }
        this.data = ubaData;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(@NotNull String str) {
        int i = f9170451045104510451;
        if ((i * (f92004510451 + i)) % m1316045104510451() != 0) {
            f9170451045104510451 = m1315045104510451();
            f9180451045104510451 = m1315045104510451();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public String toString() {
        String type = getType();
        int i = f9170451045104510451;
        if ((i * (f92004510451 + i)) % f919045104510451 != 0) {
            f9170451045104510451 = 66;
            f9180451045104510451 = 16;
        }
        return "UbaApplicationObject(type=" + type + ", data=" + this.data + ")";
    }

    public /* synthetic */ UbaApplicationObject(String str, UbaData ubaData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : ubaData);
    }
}
