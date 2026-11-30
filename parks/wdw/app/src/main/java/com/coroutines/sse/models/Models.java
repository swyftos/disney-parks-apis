package com.coroutines.sse.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/models/Models;", "", "models", "", "Lcom/inmobile/sse/models/MLModel;", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Models {

    /* JADX INFO: renamed from: ѝ045D045Dѝ045Dѝ045D, reason: contains not printable characters */
    public static int f788045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝѝ045Dѝ045D, reason: contains not printable characters */
    public static int f789045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝ045Dѝ045D, reason: contains not printable characters */
    public static int f790045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝ045Dѝ045D, reason: contains not printable characters */
    public static int f791045D045D = 52;

    @NotNull
    private final List<MLModel> models;

    public Models(@NotNull List<MLModel> list) {
        Intrinsics.checkNotNullParameter(list, "models");
        this.models = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Models copy$default(Models models, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = models.models;
            int i2 = f791045D045D;
            if ((i2 * (f790045D045D045D + i2)) % f788045D045D045D045D != 0) {
                f791045D045D = 46;
                f789045D045D045D = m1268045D045D045D();
            }
        }
        int i3 = f791045D045D;
        if (((f790045D045D045D + i3) * i3) % f788045D045D045D045D != f789045D045D045D) {
            f791045D045D = 53;
            f789045D045D045D = 65;
        }
        return models.copy(list);
    }

    /* JADX INFO: renamed from: ѝ045D045D045D045Dѝ045D, reason: contains not printable characters */
    public static int m1265045D045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045D045Dѝ045D, reason: contains not printable characters */
    public static int m1266045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝ045D045D045Dѝ045D, reason: contains not printable characters */
    public static int m1267045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝ045D045Dѝ045D, reason: contains not printable characters */
    public static int m1268045D045D045D() {
        return 53;
    }

    @NotNull
    public final List<MLModel> component1() {
        List<MLModel> list = this.models;
        int i = f791045D045D;
        if (((f790045D045D045D + i) * i) % f788045D045D045D045D != f789045D045D045D) {
            int iM1268045D045D045D = m1268045D045D045D();
            f791045D045D = iM1268045D045D045D;
            f789045D045D045D = 75;
            if ((iM1268045D045D045D * (f790045D045D045D + iM1268045D045D045D)) % f788045D045D045D045D != 0) {
                f791045D045D = m1268045D045D045D();
                f789045D045D045D = m1268045D045D045D();
            }
        }
        return list;
    }

    @NotNull
    public final Models copy(@NotNull List<MLModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        Models models2 = new Models(models);
        int i = f791045D045D;
        if ((i * (f790045D045D045D + i)) % f788045D045D045D045D != 0) {
            f791045D045D = 68;
            f789045D045D045D = 45;
            if (((m1268045D045D045D() + f790045D045D045D) * m1268045D045D045D()) % f788045D045D045D045D != f789045D045D045D) {
                f791045D045D = 88;
                f789045D045D045D = 77;
            }
        }
        return models2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Models)) {
            return false;
        }
        List<MLModel> list = this.models;
        List<MLModel> list2 = ((Models) other).models;
        int i = f791045D045D;
        if (((f790045D045D045D + i) * i) % f788045D045D045D045D != m1267045D045D045D045D()) {
            f791045D045D = 91;
            f789045D045D045D = m1268045D045D045D();
        }
        if (!Intrinsics.areEqual(list, list2)) {
            return false;
        }
        int i2 = f791045D045D;
        if ((i2 * (m1266045D045D045D045D() + i2)) % f788045D045D045D045D != 0) {
            f791045D045D = 42;
            f789045D045D045D = m1268045D045D045D();
        }
        return true;
    }

    @NotNull
    public final List<MLModel> getModels() {
        int i = f791045D045D;
        if (((f790045D045D045D + i) * i) % f788045D045D045D045D != f789045D045D045D) {
            f791045D045D = m1268045D045D045D();
            f789045D045D045D = m1268045D045D045D();
        }
        return this.models;
    }

    public int hashCode() {
        int i = f791045D045D;
        if (((f790045D045D045D + i) * i) % m1265045D045D045D045D045D() != m1267045D045D045D045D()) {
            int i2 = f791045D045D;
            if ((i2 * (f790045D045D045D + i2)) % f788045D045D045D045D != 0) {
                f791045D045D = m1268045D045D045D();
                f789045D045D045D = 66;
            }
            f791045D045D = 11;
            f789045D045D045D = m1268045D045D045D();
        }
        return this.models.hashCode();
    }

    @NotNull
    public String toString() {
        int i = f791045D045D;
        if ((i * (m1266045D045D045D045D() + i)) % f788045D045D045D045D != 0) {
            int iM1268045D045D045D = m1268045D045D045D();
            f791045D045D = iM1268045D045D045D;
            if (((f790045D045D045D + iM1268045D045D045D) * iM1268045D045D045D) % f788045D045D045D045D != f789045D045D045D) {
                f791045D045D = m1268045D045D045D();
                f789045D045D045D = m1268045D045D045D();
            }
            f789045D045D045D = 18;
        }
        return "Models(models=" + this.models + ")";
    }
}
