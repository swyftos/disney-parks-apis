package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννννΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "T", "", "name", "", "type", "Lkotlin/reflect/KType;", "(Ljava/lang/String;Lkotlin/reflect/KType;)V", "getName", "()Ljava/lang/String;", "getType", "()Lkotlin/reflect/KType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class C0347<T> {

    /* JADX INFO: renamed from: ы044B044Bы044B044Bы, reason: contains not printable characters */
    public static int f3021044B044B044B044B = 0;

    /* JADX INFO: renamed from: ы044Bы044B044B044Bы, reason: contains not printable characters */
    public static int f3022044B044B044B044B = 2;

    /* JADX INFO: renamed from: ыы044Bы044B044Bы, reason: contains not printable characters */
    public static int f3023044B044B044B = 44;

    /* JADX INFO: renamed from: ыыы044B044B044Bы, reason: contains not printable characters */
    public static int f3024044B044B044B = 1;

    /* JADX INFO: renamed from: ѓ04530453ѓѓ04530453, reason: contains not printable characters */
    private final String f30250453045304530453;

    /* JADX INFO: renamed from: ѓѓѓ0453ѓ04530453, reason: contains not printable characters */
    private final KType f3026045304530453;

    public C0347(String name, KType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f30250453045304530453 = name;
        this.f3026045304530453 = type;
    }

    /* JADX INFO: renamed from: ы044B044B044B044B044Bы, reason: contains not printable characters */
    public static int m9500044B044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: ыы044B044B044B044Bы, reason: contains not printable characters */
    public static int m9501044B044B044B044B() {
        return 73;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0347)) {
            int i = f3023044B044B044B;
            if ((i * (f3024044B044B044B + i)) % f3022044B044B044B044B != 0) {
                f3023044B044B044B = 67;
                f3021044B044B044B044B = m9501044B044B044B044B();
            }
            return false;
        }
        C0347 c0347 = (C0347) other;
        if (!Intrinsics.areEqual(this.f30250453045304530453, c0347.f30250453045304530453) || !Intrinsics.areEqual(this.f3026045304530453, c0347.f3026045304530453)) {
            return false;
        }
        int i2 = f3023044B044B044B;
        if (((f3024044B044B044B + i2) * i2) % m9500044B044B044B044B044B() != f3021044B044B044B044B) {
            f3023044B044B044B = m9501044B044B044B044B();
            f3021044B044B044B044B = m9501044B044B044B044B();
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (this.f30250453045304530453.hashCode() * 31) + this.f3026045304530453.hashCode();
        int i = f3023044B044B044B;
        int i2 = f3024044B044B044B;
        int i3 = (i + i2) * i;
        int i4 = f3022044B044B044B044B;
        if (i3 % i4 != f3021044B044B044B044B) {
            f3023044B044B044B = 7;
            f3021044B044B044B044B = 74;
            if (((i2 + 7) * 7) % i4 != 74) {
                f3023044B044B044B = 26;
                f3021044B044B044B044B = 12;
            }
        }
        return iHashCode;
    }

    public String toString() {
        int i = f3023044B044B044B;
        if (((f3024044B044B044B + i) * i) % f3022044B044B044B044B != 0) {
            f3023044B044B044B = m9501044B044B044B044B();
            f3021044B044B044B044B = m9501044B044B044B044B();
        }
        if (((i + f3024044B044B044B) * f3023044B044B044B) % f3022044B044B044B044B != f3021044B044B044B044B) {
            f3023044B044B044B = 99;
            f3021044B044B044B044B = 25;
        }
        return "DataIdentifier(\"" + this.f30250453045304530453 + "\")";
    }

    /* JADX INFO: renamed from: є0454є045404540454є, reason: contains not printable characters */
    public final KType m95020454045404540454() {
        int i = f3023044B044B044B;
        if (((f3024044B044B044B + i) * i) % f3022044B044B044B044B != f3021044B044B044B044B) {
            f3023044B044B044B = m9501044B044B044B044B();
            f3021044B044B044B044B = 95;
        }
        return this.f3026045304530453;
    }
}
