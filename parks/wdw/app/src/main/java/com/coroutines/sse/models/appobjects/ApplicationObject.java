package com.coroutines.sse.models.appobjects;

import com.coroutines.sse.models.IAppObjectData;
import com.coroutines.sse.models.IApplicationObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjects/ApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", "type", "", "data", "Lcom/inmobile/sse/models/IAppObjectData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/IAppObjectData;)V", "getData", "()Lcom/inmobile/sse/models/IAppObjectData;", "setData", "(Lcom/inmobile/sse/models/IAppObjectData;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё04510451ё0451ёё, reason: contains not printable characters */
    public static int f932045104510451 = 2;

    /* JADX INFO: renamed from: ё0451ёё0451ёё, reason: contains not printable characters */
    public static int f93304510451 = 0;

    /* JADX INFO: renamed from: ёё0451ё0451ёё, reason: contains not printable characters */
    public static int f93404510451 = 1;

    /* JADX INFO: renamed from: ёёёё0451ёё, reason: contains not printable characters */
    public static int f9350451 = 33;

    @SerializedName("data")
    @Nullable
    private IAppObjectData data;

    @SerializedName("type")
    @NotNull
    private String type;

    public ApplicationObject(@NotNull String str, @Nullable IAppObjectData iAppObjectData) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
        this.data = iAppObjectData;
    }

    public static /* synthetic */ ApplicationObject copy$default(ApplicationObject applicationObject, String str, IAppObjectData iAppObjectData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applicationObject.getType();
        }
        if ((i & 2) != 0) {
            iAppObjectData = applicationObject.data;
        }
        int i2 = f9350451;
        if (((f93404510451 + i2) * i2) % m1400045104510451() != f93304510451) {
            f9350451 = 39;
            f93304510451 = 97;
        }
        int i3 = f9350451;
        if ((i3 * (f93404510451 + i3)) % m1400045104510451() != 0) {
            f9350451 = m140204510451();
            f93304510451 = 5;
        }
        return applicationObject.copy(str, iAppObjectData);
    }

    /* JADX INFO: renamed from: ё0451ё04510451ёё, reason: contains not printable characters */
    public static int m1400045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёё045104510451ёё, reason: contains not printable characters */
    public static int m1401045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёёё04510451ёё, reason: contains not printable characters */
    public static int m140204510451() {
        return 40;
    }

    @NotNull
    public final String component1() {
        int iM140204510451 = m140204510451();
        if ((iM140204510451 * (f93404510451 + iM140204510451)) % f932045104510451 != 0) {
            f9350451 = m140204510451();
            f93304510451 = 57;
        }
        String type = getType();
        int i = f9350451;
        if ((i * (f93404510451 + i)) % f932045104510451 != 0) {
            f9350451 = m140204510451();
            f93304510451 = m140204510451();
        }
        return type;
    }

    @Nullable
    public final IAppObjectData component2() {
        int i = f9350451;
        if ((i * (f93404510451 + i)) % f932045104510451 != 0) {
            f9350451 = 74;
            f93304510451 = 38;
        }
        return this.data;
    }

    @NotNull
    public final ApplicationObject copy(@NotNull String type, @Nullable IAppObjectData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ApplicationObject(type, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationObject)) {
            return false;
        }
        ApplicationObject applicationObject = (ApplicationObject) other;
        int i = f9350451;
        if (((f93404510451 + i) * i) % f932045104510451 != f93304510451) {
            f9350451 = 97;
            f93304510451 = m140204510451();
        }
        String type = getType();
        if (((f9350451 + m1401045104510451()) * f9350451) % f932045104510451 != f93304510451) {
            f9350451 = 26;
            f93304510451 = 81;
        }
        return Intrinsics.areEqual(type, applicationObject.getType()) && Intrinsics.areEqual(this.data, applicationObject.data);
    }

    @Nullable
    public final IAppObjectData getData() {
        int i = f9350451;
        if ((i * (f93404510451 + i)) % f932045104510451 != 0) {
            f9350451 = 8;
            f93304510451 = m140204510451();
        }
        return this.data;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    @NotNull
    public String getType() {
        int i = f9350451;
        int i2 = f93404510451;
        if (((i + i2) * i) % f932045104510451 != f93304510451) {
            if (((i2 + i) * i) % m1400045104510451() != f93304510451) {
                f9350451 = 27;
                f93304510451 = 63;
            }
            f9350451 = m140204510451();
            f93304510451 = m140204510451();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int i = f9350451;
        if (((f93404510451 + i) * i) % f932045104510451 != f93304510451) {
            f9350451 = m140204510451();
            f93304510451 = m140204510451();
        }
        int iHashCode2 = getType().hashCode() * 31;
        IAppObjectData iAppObjectData = this.data;
        if (iAppObjectData == null) {
            iHashCode = 0;
        } else {
            iHashCode = iAppObjectData.hashCode();
            int i2 = f9350451;
            if ((i2 * (f93404510451 + i2)) % f932045104510451 != 0) {
                f9350451 = 65;
                f93304510451 = m140204510451();
            }
        }
        return iHashCode2 + iHashCode;
    }

    public final void setData(@Nullable IAppObjectData iAppObjectData) {
        int i = f9350451;
        if ((i * (f93404510451 + i)) % f932045104510451 != 0) {
            f9350451 = m140204510451();
            f93304510451 = m140204510451();
            int i2 = f9350451;
            if ((i2 * (f93404510451 + i2)) % f932045104510451 != 0) {
                f9350451 = m140204510451();
                f93304510451 = m140204510451();
            }
        }
        this.data = iAppObjectData;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(@NotNull String str) {
        int i = f9350451;
        if (((f93404510451 + i) * i) % f932045104510451 != f93304510451) {
            f9350451 = m140204510451();
            f93304510451 = m140204510451();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i2 = f9350451;
        if (((f93404510451 + i2) * i2) % m1400045104510451() != f93304510451) {
            f9350451 = 22;
            f93304510451 = m140204510451();
        }
        this.type = str;
    }

    @NotNull
    public String toString() {
        String type = getType();
        int i = f9350451;
        if ((i * (m1401045104510451() + i)) % f932045104510451 != 0) {
            f9350451 = m140204510451();
            f93304510451 = 0;
        }
        return "ApplicationObject(type=" + type + ", data=" + this.data + ")";
    }

    public /* synthetic */ ApplicationObject(String str, IAppObjectData iAppObjectData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : iAppObjectData);
    }
}
