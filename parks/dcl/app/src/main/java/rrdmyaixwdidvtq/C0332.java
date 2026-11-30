package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννΰννν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "", "totalAcceleration", "", "isMoving", "(Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/String;", "getTotalAcceleration", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class C0332 {

    /* JADX INFO: renamed from: Э042D042DЭЭЭЭ, reason: contains not printable characters */
    public static int f2967042D042D = 0;

    /* JADX INFO: renamed from: Э042DЭ042DЭЭЭ, reason: contains not printable characters */
    public static int f2968042D042D = 2;

    /* JADX INFO: renamed from: ЭЭ042DЭЭЭЭ, reason: contains not printable characters */
    public static int f2969042D = 56;

    /* JADX INFO: renamed from: ЭЭЭ042DЭЭЭ, reason: contains not printable characters */
    public static int f2970042D = 1;

    /* JADX INFO: renamed from: о043E043E043Eо043Eо, reason: contains not printable characters */
    private final String f2971043E043E043E043E;

    /* JADX INFO: renamed from: оо043E043Eо043Eо, reason: contains not printable characters */
    private final String f2972043E043E043E;

    public C0332(String totalAcceleration, String isMoving) {
        Intrinsics.checkNotNullParameter(totalAcceleration, "totalAcceleration");
        Intrinsics.checkNotNullParameter(isMoving, "isMoving");
        this.f2972043E043E043E = totalAcceleration;
        this.f2971043E043E043E043E = isMoving;
    }

    /* JADX INFO: renamed from: Э042D042D042DЭЭЭ, reason: contains not printable characters */
    public static int m9453042D042D042D() {
        return 79;
    }

    /* JADX INFO: renamed from: Э042DЭЭ042DЭЭ, reason: contains not printable characters */
    public static int m9454042D042D() {
        return 0;
    }

    /* JADX INFO: renamed from: ЭЭ042D042DЭЭЭ, reason: contains not printable characters */
    public static int m9455042D042D() {
        return 2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0332)) {
            return false;
        }
        int i = f2969042D;
        if ((i * (f2970042D + i)) % f2968042D042D != 0) {
            f2969042D = m9453042D042D042D();
            f2967042D042D = m9453042D042D042D();
        }
        C0332 c0332 = (C0332) other;
        if (!Intrinsics.areEqual(this.f2972043E043E043E, c0332.f2972043E043E043E)) {
            return false;
        }
        String str = this.f2971043E043E043E043E;
        String str2 = c0332.f2971043E043E043E043E;
        int i2 = f2969042D;
        if ((i2 * (f2970042D + i2)) % f2968042D042D != 0) {
            f2969042D = m9453042D042D042D();
            f2967042D042D = 57;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public int hashCode() {
        int i = f2969042D;
        if (((f2970042D + i) * i) % m9455042D042D() != m9454042D042D()) {
            f2969042D = 57;
            f2967042D042D = m9453042D042D042D();
        }
        int iHashCode = this.f2972043E043E043E.hashCode() * 31;
        int i2 = f2969042D;
        if (((f2970042D + i2) * i2) % m9455042D042D() != f2967042D042D) {
            f2969042D = m9453042D042D042D();
            f2967042D042D = m9453042D042D042D();
        }
        return iHashCode + this.f2971043E043E043E043E.hashCode();
    }

    public String toString() {
        int i = f2969042D;
        if (((f2970042D + i) * i) % f2968042D042D != f2967042D042D) {
            f2969042D = 72;
            int iM9453042D042D042D = m9453042D042D042D();
            f2967042D042D = iM9453042D042D042D;
            int i2 = f2969042D;
            if (((f2970042D + i2) * i2) % f2968042D042D != iM9453042D042D042D) {
                f2969042D = 91;
                f2967042D042D = 84;
            }
        }
        return "AccelerometerModel(totalAcceleration=" + this.f2972043E043E043E + ", isMoving=" + this.f2971043E043E043E043E + ")";
    }

    /* JADX INFO: renamed from: л043B043B043Bлл043B, reason: contains not printable characters */
    public final String m9456043B043B043B043B() {
        int i = f2969042D;
        if (((f2970042D + i) * i) % f2968042D042D != f2967042D042D) {
            f2969042D = 10;
            f2967042D042D = 60;
        }
        return this.f2972043E043E043E;
    }

    /* JADX INFO: renamed from: лллл043Bл043B, reason: contains not printable characters */
    public final String m9457043B043B() {
        int i = f2969042D;
        if (((f2970042D + i) * i) % f2968042D042D != f2967042D042D) {
            f2969042D = m9453042D042D042D();
            f2967042D042D = m9453042D042D042D();
        }
        if (((i + f2970042D) * f2969042D) % m9455042D042D() != f2967042D042D) {
            f2969042D = 83;
            f2967042D042D = 30;
        }
        return this.f2971043E043E043E043E;
    }
}
