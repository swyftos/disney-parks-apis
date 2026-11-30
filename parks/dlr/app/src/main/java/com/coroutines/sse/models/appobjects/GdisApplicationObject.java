package com.coroutines.sse.models.appobjects;

import com.coroutines.sse.models.IApplicationObject;
import com.coroutines.sse.models.appobjectdata.GdisAppObjData;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjects/GdisApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/sse/models/appobjectdata/GdisAppObjData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/appobjectdata/GdisAppObjData;)V", "getData", "()Lcom/inmobile/sse/models/appobjectdata/GdisAppObjData;", "setData", "(Lcom/inmobile/sse/models/appobjectdata/GdisAppObjData;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class GdisApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё045104510451ё0451ё, reason: contains not printable characters */
    public static int f9090451045104510451 = 85;

    /* JADX INFO: renamed from: ё0451ё045104510451ё, reason: contains not printable characters */
    public static int f9100451045104510451 = 1;

    /* JADX INFO: renamed from: ёё0451ё04510451ё, reason: contains not printable characters */
    public static int f911045104510451 = 2;

    /* JADX INFO: renamed from: ёёёё04510451ё, reason: contains not printable characters */
    public static int f91204510451;

    @SerializedName("data")
    @Nullable
    private GdisAppObjData data;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    @NotNull
    private String type;

    public GdisApplicationObject(@NotNull String str, @Nullable GdisAppObjData gdisAppObjData) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.type = str;
        this.data = gdisAppObjData;
    }

    public static /* synthetic */ GdisApplicationObject copy$default(GdisApplicationObject gdisApplicationObject, String str, GdisAppObjData gdisAppObjData, int i, Object obj) {
        int i2 = f9090451045104510451;
        if ((i2 * (f9100451045104510451 + i2)) % m13070451045104510451() != 0) {
            f9090451045104510451 = m13050451045104510451();
            f91204510451 = m13050451045104510451();
        }
        int i3 = f9090451045104510451;
        if (((f9100451045104510451 + i3) * i3) % f911045104510451 != f91204510451) {
            f9090451045104510451 = 0;
            f91204510451 = m13050451045104510451();
        }
        if ((i & 1) != 0) {
            str = gdisApplicationObject.getType();
        }
        if ((i & 2) != 0) {
            gdisAppObjData = gdisApplicationObject.data;
        }
        return gdisApplicationObject.copy(str, gdisAppObjData);
    }

    /* JADX INFO: renamed from: ё04510451ё04510451ё, reason: contains not printable characters */
    public static int m13050451045104510451() {
        return 30;
    }

    /* JADX INFO: renamed from: ё0451ёё04510451ё, reason: contains not printable characters */
    public static int m1306045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёё0451045104510451ё, reason: contains not printable characters */
    public static int m13070451045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёёё045104510451ё, reason: contains not printable characters */
    public static int m1308045104510451() {
        return 0;
    }

    @NotNull
    public final String component1() {
        String type = getType();
        if (((m13050451045104510451() + f9100451045104510451) * m13050451045104510451()) % f911045104510451 != f91204510451) {
            int iM13050451045104510451 = m13050451045104510451();
            int i = f9090451045104510451;
            if ((i * (f9100451045104510451 + i)) % f911045104510451 != 0) {
                f9090451045104510451 = 58;
                f91204510451 = m13050451045104510451();
            }
            f9090451045104510451 = iM13050451045104510451;
            f91204510451 = 18;
        }
        return type;
    }

    @Nullable
    public final GdisAppObjData component2() {
        GdisAppObjData gdisAppObjData = this.data;
        int i = f9090451045104510451;
        if (((f9100451045104510451 + i) * i) % f911045104510451 != m1308045104510451()) {
            f9090451045104510451 = 44;
            f91204510451 = 30;
        }
        int i2 = f9090451045104510451;
        if ((i2 * (f9100451045104510451 + i2)) % f911045104510451 != 0) {
            f9090451045104510451 = m13050451045104510451();
            f91204510451 = 61;
        }
        return gdisAppObjData;
    }

    @NotNull
    public final GdisApplicationObject copy(@NotNull String type, @Nullable GdisAppObjData data) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        int i = f9090451045104510451;
        if (((f9100451045104510451 + i) * i) % f911045104510451 != f91204510451) {
            f9090451045104510451 = 91;
            f91204510451 = 14;
        }
        return new GdisApplicationObject(type, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof GdisApplicationObject) {
            GdisApplicationObject gdisApplicationObject = (GdisApplicationObject) other;
            return Intrinsics.areEqual(getType(), gdisApplicationObject.getType()) && Intrinsics.areEqual(this.data, gdisApplicationObject.data);
        }
        int i = f9090451045104510451;
        if (((f9100451045104510451 + i) * i) % f911045104510451 != m1308045104510451()) {
            int i2 = f9090451045104510451;
            if ((i2 * (f9100451045104510451 + i2)) % f911045104510451 != 0) {
                f9090451045104510451 = 26;
                f91204510451 = m13050451045104510451();
            }
            f9090451045104510451 = m13050451045104510451();
            f91204510451 = m13050451045104510451();
        }
        return false;
    }

    @Nullable
    public final GdisAppObjData getData() {
        if (((f9090451045104510451 + m1306045104510451()) * f9090451045104510451) % f911045104510451 != f91204510451) {
            int iM13050451045104510451 = m13050451045104510451();
            f9090451045104510451 = iM13050451045104510451;
            f91204510451 = 15;
            if (((f9100451045104510451 + iM13050451045104510451) * iM13050451045104510451) % f911045104510451 != 15) {
                f9090451045104510451 = m13050451045104510451();
                f91204510451 = 60;
            }
        }
        return this.data;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = getType().hashCode();
        int i = f9090451045104510451;
        if ((i * (f9100451045104510451 + i)) % f911045104510451 != 0) {
            f9090451045104510451 = 38;
            f91204510451 = 31;
        }
        int i2 = iHashCode * 31;
        GdisAppObjData gdisAppObjData = this.data;
        int i3 = f9090451045104510451;
        if ((i3 * (m1306045104510451() + i3)) % f911045104510451 != 0) {
            f9090451045104510451 = m13050451045104510451();
            f91204510451 = 28;
        }
        return i2 + (gdisAppObjData == null ? 0 : this.data.hashCode());
    }

    public final void setData(@Nullable GdisAppObjData gdisAppObjData) {
        int i = f9090451045104510451;
        if (((f9100451045104510451 + i) * i) % f911045104510451 != f91204510451) {
            f9090451045104510451 = m13050451045104510451();
            f91204510451 = 61;
        }
        int i2 = f9090451045104510451;
        if (((f9100451045104510451 + i2) * i2) % f911045104510451 != f91204510451) {
            f9090451045104510451 = 0;
            f91204510451 = m13050451045104510451();
        }
        this.data = gdisAppObjData;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
        int i = f9090451045104510451;
        int i2 = f9100451045104510451;
        int i3 = (i + i2) * i;
        int i4 = f911045104510451;
        if (((i2 + i) * i) % i4 != f91204510451) {
            f9090451045104510451 = 49;
            f91204510451 = 96;
        }
        if (i3 % i4 != m1308045104510451()) {
            f9090451045104510451 = 78;
            f91204510451 = m13050451045104510451();
        }
    }

    @NotNull
    public String toString() {
        String type = getType();
        int i = f9090451045104510451;
        if ((i * (f9100451045104510451 + i)) % f911045104510451 != 0) {
            f9090451045104510451 = 92;
            f91204510451 = m13050451045104510451();
        }
        return "GdisApplicationObject(type=" + type + ", data=" + this.data + ")";
    }

    public /* synthetic */ GdisApplicationObject(String str, GdisAppObjData gdisAppObjData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : gdisAppObjData);
    }
}
