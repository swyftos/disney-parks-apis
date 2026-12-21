package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννννΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "T", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "type", "Lkotlin/reflect/KType;", "(Ljava/lang/String;Lkotlin/reflect/KType;)V", "getName", "()Ljava/lang/String;", "getType", "()Lkotlin/reflect/KType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class C0114<T> {

    /* JADX INFO: renamed from: ы044B044Bы044B044Bы, reason: contains not printable characters */
    public static int f358044B044B044B044B = 0;

    /* JADX INFO: renamed from: ы044Bы044B044B044Bы, reason: contains not printable characters */
    public static int f359044B044B044B044B = 2;

    /* JADX INFO: renamed from: ыы044Bы044B044Bы, reason: contains not printable characters */
    public static int f360044B044B044B = 44;

    /* JADX INFO: renamed from: ыыы044B044B044Bы, reason: contains not printable characters */
    public static int f361044B044B044B = 1;

    /* JADX INFO: renamed from: ѓ04530453ѓѓ04530453, reason: contains not printable characters */
    private final String f3620453045304530453;

    /* JADX INFO: renamed from: ѓѓѓ0453ѓ04530453, reason: contains not printable characters */
    private final KType f363045304530453;

    public C0114(String str, KType kType) {
        Intrinsics.checkNotNullParameter(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Intrinsics.checkNotNullParameter(kType, "type");
        this.f3620453045304530453 = str;
        this.f363045304530453 = kType;
    }

    /* JADX INFO: renamed from: ы044B044B044B044B044Bы, reason: contains not printable characters */
    public static int m2170044B044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: ыы044B044B044B044Bы, reason: contains not printable characters */
    public static int m2171044B044B044B044B() {
        return 73;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0114)) {
            int i = f360044B044B044B;
            if ((i * (f361044B044B044B + i)) % f359044B044B044B044B != 0) {
                f360044B044B044B = 67;
                f358044B044B044B044B = m2171044B044B044B044B();
            }
            return false;
        }
        C0114 c0114 = (C0114) other;
        if (!Intrinsics.areEqual(this.f3620453045304530453, c0114.f3620453045304530453) || !Intrinsics.areEqual(this.f363045304530453, c0114.f363045304530453)) {
            return false;
        }
        int i2 = f360044B044B044B;
        if (((f361044B044B044B + i2) * i2) % m2170044B044B044B044B044B() != f358044B044B044B044B) {
            f360044B044B044B = m2171044B044B044B044B();
            f358044B044B044B044B = m2171044B044B044B044B();
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (this.f3620453045304530453.hashCode() * 31) + this.f363045304530453.hashCode();
        int i = f360044B044B044B;
        int i2 = f361044B044B044B;
        int i3 = (i + i2) * i;
        int i4 = f359044B044B044B044B;
        if (i3 % i4 != f358044B044B044B044B) {
            f360044B044B044B = 7;
            f358044B044B044B044B = 74;
            if (((i2 + 7) * 7) % i4 != 74) {
                f360044B044B044B = 26;
                f358044B044B044B044B = 12;
            }
        }
        return iHashCode;
    }

    public String toString() {
        int i = f360044B044B044B;
        if (((f361044B044B044B + i) * i) % f359044B044B044B044B != 0) {
            f360044B044B044B = m2171044B044B044B044B();
            f358044B044B044B044B = m2171044B044B044B044B();
        }
        if (((i + f361044B044B044B) * f360044B044B044B) % f359044B044B044B044B != f358044B044B044B044B) {
            f360044B044B044B = 99;
            f358044B044B044B044B = 25;
        }
        return "DataIdentifier(\"" + this.f3620453045304530453 + "\")";
    }

    /* JADX INFO: renamed from: є0454є045404540454є, reason: contains not printable characters */
    public final KType m21720454045404540454() {
        int i = f360044B044B044B;
        if (((f361044B044B044B + i) * i) % f359044B044B044B044B != f358044B044B044B044B) {
            f360044B044B044B = m2171044B044B044B044B();
            f358044B044B044B044B = 95;
        }
        return this.f363045304530453;
    }
}
