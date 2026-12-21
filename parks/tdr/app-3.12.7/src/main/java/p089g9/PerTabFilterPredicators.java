package p089g9;

import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p246sa.h;

/* JADX INFO: renamed from: g9.q, reason: from toString */
/* JADX INFO: compiled from: PerTabFilterPredicators.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001f"}, d2 = {"Lg9/q;", "", "Lg9/b;", "playFilterPredicator", "eatFilterPredicator", "buyFilterPredicator", "otherFilterPredicator", "<init>", "(Lg9/b;Lg9/b;Lg9/b;Lg9/b;)V", "Lsa/h;", "tab", "c", "(Lsa/h;)Lg9/b;", "facilityFilterPredicator", "Lza/G;", "d", "(Lsa/h;Lg9/b;)V", "a", "(Lg9/b;Lg9/b;Lg9/b;Lg9/b;)Lg9/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lg9/b;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PerTabFilterPredicators {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private FacilityFilterPredicator playFilterPredicator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private FacilityFilterPredicator eatFilterPredicator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private FacilityFilterPredicator buyFilterPredicator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private FacilityFilterPredicator otherFilterPredicator;

    /* JADX INFO: renamed from: g9.q$a */
    /* JADX INFO: compiled from: PerTabFilterPredicators.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33788a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.f51666c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.f51667d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.f51668e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.f51669f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.f51670g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f33788a = iArr;
        }
    }

    public PerTabFilterPredicators() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PerTabFilterPredicators b(PerTabFilterPredicators perTabFilterPredicators, FacilityFilterPredicator facilityFilterPredicator, FacilityFilterPredicator facilityFilterPredicator2, FacilityFilterPredicator facilityFilterPredicator3, FacilityFilterPredicator facilityFilterPredicator4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            facilityFilterPredicator = perTabFilterPredicators.playFilterPredicator;
        }
        if ((i10 & 2) != 0) {
            facilityFilterPredicator2 = perTabFilterPredicators.eatFilterPredicator;
        }
        if ((i10 & 4) != 0) {
            facilityFilterPredicator3 = perTabFilterPredicators.buyFilterPredicator;
        }
        if ((i10 & 8) != 0) {
            facilityFilterPredicator4 = perTabFilterPredicators.otherFilterPredicator;
        }
        return perTabFilterPredicators.a(facilityFilterPredicator, facilityFilterPredicator2, facilityFilterPredicator3, facilityFilterPredicator4);
    }

    public final PerTabFilterPredicators a(FacilityFilterPredicator playFilterPredicator, FacilityFilterPredicator eatFilterPredicator, FacilityFilterPredicator buyFilterPredicator, FacilityFilterPredicator otherFilterPredicator) {
        C4448t.f(playFilterPredicator, "playFilterPredicator");
        C4448t.f(eatFilterPredicator, "eatFilterPredicator");
        C4448t.f(buyFilterPredicator, "buyFilterPredicator");
        C4448t.f(otherFilterPredicator, "otherFilterPredicator");
        return new PerTabFilterPredicators(playFilterPredicator, eatFilterPredicator, buyFilterPredicator, otherFilterPredicator);
    }

    public final FacilityFilterPredicator c(h tab) {
        C4448t.f(tab, "tab");
        int i10 = a.f33788a[tab.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return this.playFilterPredicator;
        }
        if (i10 == 3) {
            return this.eatFilterPredicator;
        }
        if (i10 == 4) {
            return this.buyFilterPredicator;
        }
        if (i10 == 5) {
            return this.otherFilterPredicator;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void d(h tab, FacilityFilterPredicator facilityFilterPredicator) {
        C4448t.f(tab, "tab");
        C4448t.f(facilityFilterPredicator, "facilityFilterPredicator");
        int i10 = a.f33788a[tab.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.playFilterPredicator = facilityFilterPredicator;
            return;
        }
        if (i10 == 3) {
            this.eatFilterPredicator = facilityFilterPredicator;
        } else if (i10 == 4) {
            this.buyFilterPredicator = facilityFilterPredicator;
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            this.otherFilterPredicator = facilityFilterPredicator;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerTabFilterPredicators)) {
            return false;
        }
        PerTabFilterPredicators perTabFilterPredicators = (PerTabFilterPredicators) other;
        return C4448t.a(this.playFilterPredicator, perTabFilterPredicators.playFilterPredicator) && C4448t.a(this.eatFilterPredicator, perTabFilterPredicators.eatFilterPredicator) && C4448t.a(this.buyFilterPredicator, perTabFilterPredicators.buyFilterPredicator) && C4448t.a(this.otherFilterPredicator, perTabFilterPredicators.otherFilterPredicator);
    }

    public int hashCode() {
        return (((((this.playFilterPredicator.hashCode() * 31) + this.eatFilterPredicator.hashCode()) * 31) + this.buyFilterPredicator.hashCode()) * 31) + this.otherFilterPredicator.hashCode();
    }

    public String toString() {
        return "PerTabFilterPredicators(playFilterPredicator=" + this.playFilterPredicator + ", eatFilterPredicator=" + this.eatFilterPredicator + ", buyFilterPredicator=" + this.buyFilterPredicator + ", otherFilterPredicator=" + this.otherFilterPredicator + ")";
    }

    public PerTabFilterPredicators(FacilityFilterPredicator playFilterPredicator, FacilityFilterPredicator eatFilterPredicator, FacilityFilterPredicator buyFilterPredicator, FacilityFilterPredicator otherFilterPredicator) {
        C4448t.f(playFilterPredicator, "playFilterPredicator");
        C4448t.f(eatFilterPredicator, "eatFilterPredicator");
        C4448t.f(buyFilterPredicator, "buyFilterPredicator");
        C4448t.f(otherFilterPredicator, "otherFilterPredicator");
        this.playFilterPredicator = playFilterPredicator;
        this.eatFilterPredicator = eatFilterPredicator;
        this.buyFilterPredicator = buyFilterPredicator;
        this.otherFilterPredicator = otherFilterPredicator;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PerTabFilterPredicators(FacilityFilterPredicator facilityFilterPredicator, FacilityFilterPredicator facilityFilterPredicator2, FacilityFilterPredicator facilityFilterPredicator3, FacilityFilterPredicator facilityFilterPredicator4, int i10, C4440k c4440k) {
        int i11 = 1;
        this((i10 & 1) != 0 ? new FacilityFilterPredicator(null, i11, 0 == true ? 1 : 0) : facilityFilterPredicator, (i10 & 2) != 0 ? new FacilityFilterPredicator(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : facilityFilterPredicator2, (i10 & 4) != 0 ? new FacilityFilterPredicator(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : facilityFilterPredicator3, (i10 & 8) != 0 ? new FacilityFilterPredicator(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0) : facilityFilterPredicator4);
    }
}
