package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/inmobile/sse/models/OpaqueObject;", "", "version", "", "objs", "", "Lcom/inmobile/sse/models/IApplicationObject;", "metadata", "Lcom/inmobile/sse/models/Metadata;", "(Ljava/lang/String;Ljava/util/List;Lcom/inmobile/sse/models/Metadata;)V", "getMetadata", "()Lcom/inmobile/sse/models/Metadata;", "setMetadata", "(Lcom/inmobile/sse/models/Metadata;)V", "getObjs", "()Ljava/util/List;", "setObjs", "(Ljava/util/List;)V", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class OpaqueObject {

    /* JADX INFO: renamed from: ѝ045D045Dѝ045D045D045D, reason: contains not printable characters */
    public static int f765045D045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝѝ045D045D045D, reason: contains not printable characters */
    public static int f766045D045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝ045D045D045D, reason: contains not printable characters */
    public static int f767045D045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝ045D045D045D, reason: contains not printable characters */
    public static int f768045D045D045D = 81;

    @SerializedName("metadata")
    @NotNull
    private Metadata metadata;

    @SerializedName("objs")
    @NotNull
    private List<? extends IApplicationObject> objs;

    @SerializedName("version")
    @NotNull
    private String version;

    public OpaqueObject(@NotNull String str, @NotNull List<? extends IApplicationObject> list, @NotNull Metadata metadata) {
        Intrinsics.checkNotNullParameter(str, "version");
        Intrinsics.checkNotNullParameter(list, "objs");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.version = str;
        this.objs = list;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpaqueObject copy$default(OpaqueObject opaqueObject, String str, List list, Metadata metadata, int i, Object obj) {
        if ((i & 1) != 0) {
            str = opaqueObject.version;
            int i2 = f768045D045D045D;
            int i3 = ((f767045D045D045D045D + i2) * i2) % f765045D045D045D045D045D;
            int i4 = f766045D045D045D045D;
            int iM1171045D045D045D045D045D = m1171045D045D045D045D045D();
            if ((iM1171045D045D045D045D045D * (f767045D045D045D045D + iM1171045D045D045D045D045D)) % m1173045D045D045D045D() != 0) {
                f768045D045D045D = m1171045D045D045D045D045D();
                f766045D045D045D045D = m1171045D045D045D045D045D();
            }
            if (i3 != i4) {
                f768045D045D045D = 1;
                f766045D045D045D045D = m1171045D045D045D045D045D();
            }
        }
        if ((i & 2) != 0) {
            list = opaqueObject.objs;
        }
        if ((i & 4) != 0) {
            metadata = opaqueObject.metadata;
        }
        return opaqueObject.copy(str, list, metadata);
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045D045D045D045D, reason: contains not printable characters */
    public static int m1171045D045D045D045D045D() {
        return 74;
    }

    /* JADX INFO: renamed from: ѝѝ045D045D045D045D045D, reason: contains not printable characters */
    public static int m1172045D045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝѝ045D045D045D045D, reason: contains not printable characters */
    public static int m1173045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѳ0473ѳѳѳѳѳ, reason: contains not printable characters */
    public static int m11740473() {
        return 0;
    }

    @NotNull
    public final String component1() {
        int i = f768045D045D045D;
        if ((i * (f767045D045D045D045D + i)) % f765045D045D045D045D045D != 0) {
            f768045D045D045D = 25;
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        return this.version;
    }

    @NotNull
    public final List<IApplicationObject> component2() {
        int i = f768045D045D045D;
        if ((i * (m1172045D045D045D045D045D() + i)) % f765045D045D045D045D045D != 0) {
            f768045D045D045D = 12;
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        return this.objs;
    }

    @NotNull
    public final Metadata component3() {
        Metadata metadata = this.metadata;
        int i = f768045D045D045D;
        if (((f767045D045D045D045D + i) * i) % f765045D045D045D045D045D != m11740473()) {
            f768045D045D045D = 43;
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        return metadata;
    }

    @NotNull
    public final OpaqueObject copy(@NotNull String version, @NotNull List<? extends IApplicationObject> objs, @NotNull Metadata metadata) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(objs, "objs");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        OpaqueObject opaqueObject = new OpaqueObject(version, objs, metadata);
        if (((f768045D045D045D + m1172045D045D045D045D045D()) * f768045D045D045D) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = 52;
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        return opaqueObject;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpaqueObject)) {
            return false;
        }
        OpaqueObject opaqueObject = (OpaqueObject) other;
        if (!Intrinsics.areEqual(this.version, opaqueObject.version)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.objs, opaqueObject.objs);
        int i = f768045D045D045D;
        int i2 = f767045D045D045D045D;
        int i3 = f765045D045D045D045D045D;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f766045D045D045D045D;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f768045D045D045D = m1171045D045D045D045D045D();
                f766045D045D045D045D = m1171045D045D045D045D045D();
            }
            f768045D045D045D = 97;
            f766045D045D045D045D = 19;
        }
        return zAreEqual && Intrinsics.areEqual(this.metadata, opaqueObject.metadata);
    }

    @NotNull
    public final Metadata getMetadata() {
        if (((f768045D045D045D + m1172045D045D045D045D045D()) * f768045D045D045D) % m1173045D045D045D045D() != f766045D045D045D045D) {
            f768045D045D045D = 62;
            f766045D045D045D045D = 80;
        }
        if (((f768045D045D045D + m1172045D045D045D045D045D()) * f768045D045D045D) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = 6;
            f766045D045D045D045D = 13;
        }
        return this.metadata;
    }

    @NotNull
    public final List<IApplicationObject> getObjs() {
        int i = f768045D045D045D;
        if (((f767045D045D045D045D + i) * i) % m1173045D045D045D045D() != f766045D045D045D045D) {
            f768045D045D045D = m1171045D045D045D045D045D();
            f766045D045D045D045D = 85;
        }
        int i2 = f768045D045D045D;
        if (((f767045D045D045D045D + i2) * i2) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = 77;
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        return this.objs;
    }

    @NotNull
    public final String getVersion() {
        int i = f768045D045D045D;
        if ((i * (f767045D045D045D045D + i)) % m1173045D045D045D045D() != 0) {
            f768045D045D045D = m1171045D045D045D045D045D();
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        String str = this.version;
        int i2 = f768045D045D045D;
        if (((f767045D045D045D045D + i2) * i2) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = 72;
            f766045D045D045D045D = 21;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = this.version.hashCode();
        int i = f768045D045D045D;
        if (((f767045D045D045D045D + i) * i) % f765045D045D045D045D045D != m11740473()) {
            f768045D045D045D = m1171045D045D045D045D045D();
            f766045D045D045D045D = 78;
            int iM1171045D045D045D045D045D = m1171045D045D045D045D045D();
            if ((iM1171045D045D045D045D045D * (f767045D045D045D045D + iM1171045D045D045D045D045D)) % f765045D045D045D045D045D != 0) {
                f768045D045D045D = 28;
                f766045D045D045D045D = 58;
            }
        }
        return (((iHashCode * 31) + this.objs.hashCode()) * 31) + this.metadata.hashCode();
    }

    public final void setMetadata(@NotNull Metadata metadata) {
        Intrinsics.checkNotNullParameter(metadata, "<set-?>");
        this.metadata = metadata;
        if (((m1171045D045D045D045D045D() + f767045D045D045D045D) * m1171045D045D045D045D045D()) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = 71;
            int iM1171045D045D045D045D045D = m1171045D045D045D045D045D();
            f766045D045D045D045D = iM1171045D045D045D045D045D;
            int i = f768045D045D045D;
            if (((f767045D045D045D045D + i) * i) % f765045D045D045D045D045D != iM1171045D045D045D045D045D) {
                f768045D045D045D = m1171045D045D045D045D045D();
                f766045D045D045D045D = m1171045D045D045D045D045D();
            }
        }
    }

    public final void setObjs(@NotNull List<? extends IApplicationObject> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        int i = f768045D045D045D;
        int i2 = f767045D045D045D045D;
        int i3 = f765045D045D045D045D045D;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f768045D045D045D = m1171045D045D045D045D045D();
                f766045D045D045D045D = 78;
            }
            f768045D045D045D = 66;
            f766045D045D045D045D = 5;
        }
        this.objs = list;
    }

    public final void setVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f768045D045D045D;
        if (((f767045D045D045D045D + i) * i) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = m1171045D045D045D045D045D();
            f766045D045D045D045D = 87;
        }
        this.version = str;
    }

    @NotNull
    public String toString() {
        String str = this.version;
        List<? extends IApplicationObject> list = this.objs;
        if (((f768045D045D045D + m1172045D045D045D045D045D()) * f768045D045D045D) % f765045D045D045D045D045D != f766045D045D045D045D) {
            f768045D045D045D = 90;
            f766045D045D045D045D = m1171045D045D045D045D045D();
        }
        return "OpaqueObject(version=" + str + ", objs=" + list + ", metadata=" + this.metadata + ")";
    }

    public /* synthetic */ OpaqueObject(String str, List list, Metadata metadata, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "1.1" : str, list, metadata);
    }
}
