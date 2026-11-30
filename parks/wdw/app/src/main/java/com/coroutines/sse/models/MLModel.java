package com.coroutines.sse.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\""}, d2 = {"Lcom/inmobile/sse/models/MLModel;", "", "model_id", "", "name", "", "enabled", "", "model_data", "model_version", "io", "Lcom/inmobile/sse/models/Io;", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/inmobile/sse/models/Io;)V", "getEnabled", "()Z", "getIo", "()Lcom/inmobile/sse/models/Io;", "getModel_data", "()Ljava/lang/String;", "getModel_id", "()I", "getModel_version", "getName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MLModel {

    /* JADX INFO: renamed from: ѝ045D045D045Dѝѝѝ, reason: contains not printable characters */
    public static int f772045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝѝѝ, reason: contains not printable characters */
    public static int f773045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045D045Dѝѝѝ, reason: contains not printable characters */
    public static int f774045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝ045Dѝѝ, reason: contains not printable characters */
    public static int f775045D = 37;
    private final boolean enabled;

    @NotNull
    private final Io io;

    @Nullable
    private final String model_data;
    private final int model_id;

    @NotNull
    private final String model_version;

    @NotNull
    private final String name;

    public MLModel(int i, @NotNull String str, boolean z, @Nullable String str2, @NotNull String str3, @NotNull Io io2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str3, "model_version");
        Intrinsics.checkNotNullParameter(io2, "io");
        this.model_id = i;
        this.name = str;
        this.enabled = z;
        this.model_data = str2;
        this.model_version = str3;
        this.io = io2;
    }

    public static /* synthetic */ MLModel copy$default(MLModel mLModel, int i, String str, boolean z, String str2, String str3, Io io2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mLModel.model_id;
        }
        if ((i2 & 2) != 0) {
            str = mLModel.name;
        }
        if ((i2 & 4) != 0) {
            z = mLModel.enabled;
        }
        if ((i2 & 8) != 0) {
            str2 = mLModel.model_data;
        }
        int i3 = f775045D;
        if (((f774045D045D + i3) * i3) % f772045D045D045D != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        if ((i2 & 16) != 0) {
            str3 = mLModel.model_version;
            int i4 = f775045D;
            if (((f774045D045D + i4) * i4) % f772045D045D045D != f773045D045D) {
                f775045D = m1248045D();
                f773045D045D = 67;
            }
        }
        if ((i2 & 32) != 0) {
            io2 = mLModel.io;
        }
        String str4 = str3;
        Io io3 = io2;
        return mLModel.copy(i, str, z, str2, str4, io3);
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝ045Dѝѝ, reason: contains not printable characters */
    public static int m1245045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝ045Dѝѝ045Dѝѝ, reason: contains not printable characters */
    public static int m1246045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝ045Dѝ045Dѝѝ, reason: contains not printable characters */
    public static int m1247045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝѝѝ, reason: contains not printable characters */
    public static int m1248045D() {
        return 48;
    }

    public final int component1() {
        int i = f775045D;
        int i2 = f774045D045D;
        int i3 = (i + i2) * i;
        int i4 = f772045D045D045D;
        if (i3 % i4 != f773045D045D) {
            f775045D = 78;
            f773045D045D = 23;
        }
        int i5 = f775045D;
        if (((i2 + i5) * i5) % i4 != f773045D045D) {
            f775045D = 91;
            f773045D045D = m1248045D();
        }
        return this.model_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final boolean component3() {
        int i = f775045D;
        if (((f774045D045D + i) * i) % f772045D045D045D != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = 5;
        }
        int i2 = f775045D;
        if ((i2 * (f774045D045D + i2)) % f772045D045D045D != 0) {
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        return this.enabled;
    }

    @Nullable
    public final String component4() {
        int i = f775045D;
        if (((f774045D045D + i) * i) % f772045D045D045D != f773045D045D) {
            int iM1248045D = m1248045D();
            f775045D = iM1248045D;
            f773045D045D = 1;
            if (((f774045D045D + iM1248045D) * iM1248045D) % f772045D045D045D != 1) {
                f775045D = 34;
                f773045D045D = 70;
            }
        }
        return this.model_data;
    }

    @NotNull
    public final String component5() {
        int i = f775045D;
        if ((i * (f774045D045D + i)) % f772045D045D045D != 0) {
            f775045D = 39;
            f773045D045D = 66;
        }
        return this.model_version;
    }

    @NotNull
    public final Io component6() {
        int i = f775045D;
        if (((f774045D045D + i) * i) % f772045D045D045D != m1246045D045D()) {
            f775045D = m1248045D();
            f773045D045D = 50;
        }
        return this.io;
    }

    @NotNull
    public final MLModel copy(int model_id, @NotNull String name, boolean enabled, @Nullable String model_data, @NotNull String model_version, @NotNull Io io2) {
        int i = f775045D;
        if (((f774045D045D + i) * i) % f772045D045D045D != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = 41;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(model_version, "model_version");
        int i2 = f775045D;
        if (((f774045D045D + i2) * i2) % m1247045D045D() != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = 22;
        }
        Intrinsics.checkNotNullParameter(io2, "io");
        return new MLModel(model_id, name, enabled, model_data, model_version, io2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MLModel)) {
            return false;
        }
        MLModel mLModel = (MLModel) other;
        int i = f775045D;
        if ((i * (f774045D045D + i)) % f772045D045D045D != 0) {
            f775045D = m1248045D();
            f773045D045D = 50;
        }
        if (this.model_id != mLModel.model_id || !Intrinsics.areEqual(this.name, mLModel.name) || this.enabled != mLModel.enabled) {
            return false;
        }
        if (Intrinsics.areEqual(this.model_data, mLModel.model_data)) {
            return Intrinsics.areEqual(this.model_version, mLModel.model_version) && Intrinsics.areEqual(this.io, mLModel.io);
        }
        int i2 = f775045D;
        if (((f774045D045D + i2) * i2) % f772045D045D045D != m1246045D045D()) {
            f775045D = m1248045D();
            f773045D045D = 61;
        }
        return false;
    }

    public final boolean getEnabled() {
        boolean z = this.enabled;
        int i = f775045D;
        if (((f774045D045D + i) * i) % f772045D045D045D != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        return z;
    }

    @NotNull
    public final Io getIo() {
        int i = f775045D;
        int i2 = f774045D045D;
        int i3 = f772045D045D045D;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f773045D045D;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f775045D = m1248045D();
                f773045D045D = m1248045D();
            }
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        return this.io;
    }

    @Nullable
    public final String getModel_data() {
        int iM1248045D = m1248045D();
        if ((iM1248045D * (f774045D045D + iM1248045D)) % f772045D045D045D != 0) {
            int iM1248045D2 = m1248045D();
            if ((iM1248045D2 * (m1245045D045D045D() + iM1248045D2)) % f772045D045D045D != 0) {
                f775045D = m1248045D();
                f773045D045D = m1248045D();
            }
            f775045D = m1248045D();
            f773045D045D = 69;
        }
        return this.model_data;
    }

    public final int getModel_id() {
        int iM1248045D = (m1248045D() + f774045D045D) * m1248045D();
        int i = f772045D045D045D;
        int i2 = f775045D;
        if (((f774045D045D + i2) * i2) % m1247045D045D() != m1246045D045D()) {
            f775045D = m1248045D();
            f773045D045D = 97;
        }
        if (iM1248045D % i != f773045D045D) {
            f773045D045D = m1248045D();
        }
        return this.model_id;
    }

    @NotNull
    public final String getModel_version() {
        String str = this.model_version;
        int i = f775045D;
        int i2 = f774045D045D;
        if (((i + i2) * i) % f772045D045D045D != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = 34;
        }
        if (((i + i2) * f775045D) % f772045D045D045D != f773045D045D) {
            f775045D = 56;
            f773045D045D = 91;
        }
        return str;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.model_id) * 31) + this.name.hashCode()) * 31;
        boolean z = this.enabled;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        int i2 = f775045D;
        if (((f774045D045D + i2) * i2) % f772045D045D045D != f773045D045D) {
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        String str = this.model_data;
        int iHashCode2 = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.model_version.hashCode()) * 31;
        Io io2 = this.io;
        int i3 = f775045D;
        if ((i3 * (f774045D045D + i3)) % m1247045D045D() != 0) {
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        return iHashCode2 + io2.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.model_id;
        String str = this.name;
        boolean z = this.enabled;
        String str2 = this.model_data;
        int iM1248045D = m1248045D();
        if ((iM1248045D * (f774045D045D + iM1248045D)) % f772045D045D045D != 0) {
            f775045D = m1248045D();
            f773045D045D = m1248045D();
        }
        int iM1248045D2 = m1248045D();
        if ((iM1248045D2 * (f774045D045D + iM1248045D2)) % f772045D045D045D != 0) {
            f775045D = 73;
            f773045D045D = m1248045D();
        }
        return "MLModel(model_id=" + i + ", name=" + str + ", enabled=" + z + ", model_data=" + str2 + ", model_version=" + this.model_version + ", io=" + this.io + ")";
    }
}
