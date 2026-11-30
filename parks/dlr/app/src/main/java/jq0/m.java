package jq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\bJ$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0004\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "", "", "totalAcceleration", "isMoving", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "Ljava/lang/String;", "getTotalAcceleration", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class m {
    public static int c = 56;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public m(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "totalAcceleration");
        Intrinsics.checkNotNullParameter(str2, "isMoving");
        this.a = str;
        this.b = str2;
    }

    public static int a() {
        return 79;
    }

    public static int b() {
        return 0;
    }

    public static int c() {
        return 2;
    }

    @NotNull
    public final String d() {
        int i = c;
        if (((e + i) * i) % f != d) {
            c = 10;
            d = 60;
        }
        return this.a;
    }

    @NotNull
    public final String e() {
        int i = c;
        if (((e + i) * i) % f != d) {
            c = a();
            d = a();
        }
        if (((i + e) * c) % c() != d) {
            c = 83;
            d = 30;
        }
        return this.b;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof m)) {
            return false;
        }
        int i = c;
        if ((i * (e + i)) % f != 0) {
            c = a();
            d = a();
        }
        m mVar = (m) other;
        if (!Intrinsics.areEqual(this.a, mVar.a)) {
            return false;
        }
        String str = this.b;
        String str2 = mVar.b;
        int i2 = c;
        if ((i2 * (e + i2)) % f != 0) {
            c = a();
            d = 57;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public int hashCode() {
        int i = c;
        if (((e + i) * i) % c() != b()) {
            c = 57;
            d = a();
        }
        int iHashCode = this.a.hashCode() * 31;
        int i2 = c;
        if (((e + i2) * i2) % c() != d) {
            c = a();
            d = a();
        }
        return iHashCode + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        int i = c;
        if (((e + i) * i) % f != d) {
            c = 72;
            int iA = a();
            d = iA;
            int i2 = c;
            if (((e + i2) * i2) % f != iA) {
                c = 91;
                d = 84;
            }
        }
        return "AccelerometerModel(totalAcceleration=" + this.a + ", isMoving=" + this.b + ")";
    }
}
