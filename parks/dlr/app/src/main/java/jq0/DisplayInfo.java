package jq0;

import android.util.DisplayMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: jq0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ$\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "", "Landroid/util/DisplayMetrics;", "metrics", "", "rotation", "<init>", "(Landroid/util/DisplayMetrics;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "()Landroid/util/DisplayMetrics;", "component2", "copy", "(Landroid/util/DisplayMetrics;I)Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "Landroid/util/DisplayMetrics;", "getMetrics", "I", "getRotation", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DisplayInfo {
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;
    public static int f = 32;

    /* JADX INFO: renamed from: a, reason: from toString */
    @NotNull
    private final DisplayMetrics metrics;

    /* JADX INFO: renamed from: b, reason: from toString */
    private final int rotation;

    public DisplayInfo(@NotNull DisplayMetrics displayMetrics, int i) {
        Intrinsics.checkNotNullParameter(displayMetrics, "metrics");
        this.metrics = displayMetrics;
        this.rotation = i;
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 20;
    }

    public static int c() {
        return 2;
    }

    @NotNull
    public final DisplayMetrics d() {
        DisplayMetrics displayMetrics = this.metrics;
        int iB = (b() + d) * b();
        int i = e;
        if (iB % i != c) {
            int i2 = f;
            if ((i2 * (d + i2)) % i != 0) {
                f = 87;
                c = b();
            }
            c = 99;
        }
        return displayMetrics;
    }

    public final int e() {
        int i = f;
        if (((d + i) * i) % e != c) {
            if ((i * (a() + i)) % e != 0) {
                f = b();
                c = 89;
            }
            f = 44;
            c = b();
        }
        return this.rotation;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            int i = f;
            if ((i * (d + i)) % e != 0) {
                f = b();
                c = 38;
            }
            return true;
        }
        if (!(other instanceof DisplayInfo)) {
            return false;
        }
        DisplayInfo displayInfo = (DisplayInfo) other;
        if (!Intrinsics.areEqual(this.metrics, displayInfo.metrics)) {
            return false;
        }
        if (this.rotation == displayInfo.rotation) {
            return true;
        }
        int i2 = f;
        if ((i2 * (d + i2)) % e != 0) {
            f = 11;
            c = b();
        }
        return false;
    }

    public int hashCode() {
        int i = f;
        if ((i * (d + i)) % e != 0) {
            f = 23;
            c = 16;
        }
        int iHashCode = (this.metrics.hashCode() * 31) + Integer.hashCode(this.rotation);
        int i2 = f;
        if ((i2 * (d + i2)) % e != 0) {
            f = 37;
            c = 58;
        }
        return iHashCode;
    }

    @NotNull
    public String toString() {
        String str = "DisplayInfo(metrics=" + this.metrics + ", rotation=" + this.rotation + ")";
        int i = f;
        if (((d + i) * i) % c() != c) {
            f = b();
            c = b();
        }
        return str;
    }
}
