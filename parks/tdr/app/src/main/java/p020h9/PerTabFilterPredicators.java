package p020h9;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.h;

/* JADX INFO: renamed from: h9.q, reason: from toString */
/* JADX INFO: compiled from: PerTabFilterPredicators.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001f"}, d2 = {"Lh9/q;", "", "Lh9/b;", "playFilterPredicator", "eatFilterPredicator", "buyFilterPredicator", "otherFilterPredicator", "<init>", "(Lh9/b;Lh9/b;Lh9/b;Lh9/b;)V", "Lta/h;", "tab", "c", "(Lta/h;)Lh9/b;", "facilityFilterPredicator", "Lza/G;", "d", "(Lta/h;Lh9/b;)V", "a", "(Lh9/b;Lh9/b;Lh9/b;Lh9/b;)Lh9/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lh9/b;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PerTabFilterPredicators {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private FacilityFilterPredicator playFilterPredicator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private FacilityFilterPredicator eatFilterPredicator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private FacilityFilterPredicator buyFilterPredicator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private FacilityFilterPredicator otherFilterPredicator;

    /* JADX INFO: renamed from: h9.q$a */
    /* JADX INFO: compiled from: PerTabFilterPredicators.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public PerTabFilterPredicators() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PerTabFilterPredicators b(PerTabFilterPredicators perTabFilterPredicators, FacilityFilterPredicator facilityFilterPredicator, FacilityFilterPredicator facilityFilterPredicator2, FacilityFilterPredicator facilityFilterPredicator3, FacilityFilterPredicator facilityFilterPredicator4, int i, Object obj) {
        if ((i & 1) != 0) {
            facilityFilterPredicator = perTabFilterPredicators.playFilterPredicator;
        }
        if ((i & 2) != 0) {
            facilityFilterPredicator2 = perTabFilterPredicators.eatFilterPredicator;
        }
        if ((i & 4) != 0) {
            facilityFilterPredicator3 = perTabFilterPredicators.buyFilterPredicator;
        }
        if ((i & 8) != 0) {
            facilityFilterPredicator4 = perTabFilterPredicators.otherFilterPredicator;
        }
        return perTabFilterPredicators.a(facilityFilterPredicator, facilityFilterPredicator2, facilityFilterPredicator3, facilityFilterPredicator4);
    }

    public final PerTabFilterPredicators a(FacilityFilterPredicator playFilterPredicator, FacilityFilterPredicator eatFilterPredicator, FacilityFilterPredicator buyFilterPredicator, FacilityFilterPredicator otherFilterPredicator) {
        C1346t.f(playFilterPredicator, "playFilterPredicator");
        C1346t.f(eatFilterPredicator, "eatFilterPredicator");
        C1346t.f(buyFilterPredicator, "buyFilterPredicator");
        C1346t.f(otherFilterPredicator, "otherFilterPredicator");
        return new PerTabFilterPredicators(playFilterPredicator, eatFilterPredicator, buyFilterPredicator, otherFilterPredicator);
    }

    public final FacilityFilterPredicator c(h tab) {
        C1346t.f(tab, "tab");
        int i = a.a[tab.ordinal()];
        if (i == 1 || i == 2) {
            return this.playFilterPredicator;
        }
        if (i == 3) {
            return this.eatFilterPredicator;
        }
        if (i == 4) {
            return this.buyFilterPredicator;
        }
        if (i == 5) {
            return this.otherFilterPredicator;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void d(h tab, FacilityFilterPredicator facilityFilterPredicator) {
        C1346t.f(tab, "tab");
        C1346t.f(facilityFilterPredicator, "facilityFilterPredicator");
        int i = a.a[tab.ordinal()];
        if (i == 1 || i == 2) {
            this.playFilterPredicator = facilityFilterPredicator;
            return;
        }
        if (i == 3) {
            this.eatFilterPredicator = facilityFilterPredicator;
        } else if (i == 4) {
            this.buyFilterPredicator = facilityFilterPredicator;
        } else {
            if (i != 5) {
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
        return C1346t.a(this.playFilterPredicator, perTabFilterPredicators.playFilterPredicator) && C1346t.a(this.eatFilterPredicator, perTabFilterPredicators.eatFilterPredicator) && C1346t.a(this.buyFilterPredicator, perTabFilterPredicators.buyFilterPredicator) && C1346t.a(this.otherFilterPredicator, perTabFilterPredicators.otherFilterPredicator);
    }

    public int hashCode() {
        return (((((this.playFilterPredicator.hashCode() * 31) + this.eatFilterPredicator.hashCode()) * 31) + this.buyFilterPredicator.hashCode()) * 31) + this.otherFilterPredicator.hashCode();
    }

    public String toString() {
        return "PerTabFilterPredicators(playFilterPredicator=" + this.playFilterPredicator + ", eatFilterPredicator=" + this.eatFilterPredicator + ", buyFilterPredicator=" + this.buyFilterPredicator + ", otherFilterPredicator=" + this.otherFilterPredicator + ")";
    }

    public PerTabFilterPredicators(FacilityFilterPredicator playFilterPredicator, FacilityFilterPredicator eatFilterPredicator, FacilityFilterPredicator buyFilterPredicator, FacilityFilterPredicator otherFilterPredicator) {
        C1346t.f(playFilterPredicator, "playFilterPredicator");
        C1346t.f(eatFilterPredicator, "eatFilterPredicator");
        C1346t.f(buyFilterPredicator, "buyFilterPredicator");
        C1346t.f(otherFilterPredicator, "otherFilterPredicator");
        this.playFilterPredicator = playFilterPredicator;
        this.eatFilterPredicator = eatFilterPredicator;
        this.buyFilterPredicator = buyFilterPredicator;
        this.otherFilterPredicator = otherFilterPredicator;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PerTabFilterPredicators(FacilityFilterPredicator facilityFilterPredicator, FacilityFilterPredicator facilityFilterPredicator2, FacilityFilterPredicator facilityFilterPredicator3, FacilityFilterPredicator facilityFilterPredicator4, int i, C1338k c1338k) {
        int i2 = 1;
        this((i & 1) != 0 ? new FacilityFilterPredicator(null, i2, 0 == true ? 1 : 0) : facilityFilterPredicator, (i & 2) != 0 ? new FacilityFilterPredicator(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0) : facilityFilterPredicator2, (i & 4) != 0 ? new FacilityFilterPredicator(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0) : facilityFilterPredicator3, (i & 8) != 0 ? new FacilityFilterPredicator(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0) : facilityFilterPredicator4);
    }
}
