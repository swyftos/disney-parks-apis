package com.coroutines.sse.models;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/models/Models;", MMEConstants.EMPTY, "models", MMEConstants.EMPTY, "Lcom/inmobile/sse/models/MLModel;", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class Models {

    /* JADX INFO: renamed from: ѝ045D045Dѝ045Dѝ045D, reason: contains not printable characters */
    public static int f747045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝѝ045Dѝ045D, reason: contains not printable characters */
    public static int f748045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045Dѝ045Dѝ045D, reason: contains not printable characters */
    public static int f749045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝ045Dѝ045D, reason: contains not printable characters */
    public static int f750045D045D = 52;
    private final List<MLModel> models;

    public Models(List<MLModel> list) {
        Intrinsics.checkNotNullParameter(list, "models");
        this.models = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Models copy$default(Models models, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = models.models;
            int i2 = f750045D045D;
            if ((i2 * (f749045D045D045D + i2)) % f747045D045D045D045D != 0) {
                f750045D045D = 46;
                f748045D045D045D = m830045D045D045D();
            }
        }
        int i3 = f750045D045D;
        if (((f749045D045D045D + i3) * i3) % f747045D045D045D045D != f748045D045D045D) {
            f750045D045D = 53;
            f748045D045D045D = 65;
        }
        return models.copy(list);
    }

    /* JADX INFO: renamed from: ѝ045D045D045D045Dѝ045D, reason: contains not printable characters */
    public static int m827045D045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045D045Dѝ045D, reason: contains not printable characters */
    public static int m828045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝ045D045D045Dѝ045D, reason: contains not printable characters */
    public static int m829045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝ045D045Dѝ045D, reason: contains not printable characters */
    public static int m830045D045D045D() {
        return 53;
    }

    public final List<MLModel> component1() {
        List<MLModel> list = this.models;
        int i = f750045D045D;
        if (((f749045D045D045D + i) * i) % f747045D045D045D045D != f748045D045D045D) {
            int iM830045D045D045D = m830045D045D045D();
            f750045D045D = iM830045D045D045D;
            f748045D045D045D = 75;
            if ((iM830045D045D045D * (f749045D045D045D + iM830045D045D045D)) % f747045D045D045D045D != 0) {
                f750045D045D = m830045D045D045D();
                f748045D045D045D = m830045D045D045D();
            }
        }
        return list;
    }

    public final Models copy(List<MLModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        Models models2 = new Models(models);
        int i = f750045D045D;
        if ((i * (f749045D045D045D + i)) % f747045D045D045D045D != 0) {
            f750045D045D = 68;
            f748045D045D045D = 45;
            if (((m830045D045D045D() + f749045D045D045D) * m830045D045D045D()) % f747045D045D045D045D != f748045D045D045D) {
                f750045D045D = 88;
                f748045D045D045D = 77;
            }
        }
        return models2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Models)) {
            return false;
        }
        List<MLModel> list = this.models;
        List<MLModel> list2 = ((Models) other).models;
        int i = f750045D045D;
        if (((f749045D045D045D + i) * i) % f747045D045D045D045D != m829045D045D045D045D()) {
            f750045D045D = 91;
            f748045D045D045D = m830045D045D045D();
        }
        if (!Intrinsics.areEqual(list, list2)) {
            return false;
        }
        int i2 = f750045D045D;
        if ((i2 * (m828045D045D045D045D() + i2)) % f747045D045D045D045D != 0) {
            f750045D045D = 42;
            f748045D045D045D = m830045D045D045D();
        }
        return true;
    }

    public final List<MLModel> getModels() {
        int i = f750045D045D;
        if (((f749045D045D045D + i) * i) % f747045D045D045D045D != f748045D045D045D) {
            f750045D045D = m830045D045D045D();
            f748045D045D045D = m830045D045D045D();
        }
        return this.models;
    }

    public int hashCode() {
        int i = f750045D045D;
        if (((f749045D045D045D + i) * i) % m827045D045D045D045D045D() != m829045D045D045D045D()) {
            int i2 = f750045D045D;
            if ((i2 * (f749045D045D045D + i2)) % f747045D045D045D045D != 0) {
                f750045D045D = m830045D045D045D();
                f748045D045D045D = 66;
            }
            f750045D045D = 11;
            f748045D045D045D = m830045D045D045D();
        }
        return this.models.hashCode();
    }

    public String toString() {
        int i = f750045D045D;
        if ((i * (m828045D045D045D045D() + i)) % f747045D045D045D045D != 0) {
            int iM830045D045D045D = m830045D045D045D();
            f750045D045D = iM830045D045D045D;
            if (((f749045D045D045D + iM830045D045D045D) * iM830045D045D045D) % f747045D045D045D045D != f748045D045D045D) {
                f750045D045D = m830045D045D045D();
                f748045D045D045D = m830045D045D045D();
            }
            f748045D045D045D = 18;
        }
        return "Models(models=" + this.models + ")";
    }
}
