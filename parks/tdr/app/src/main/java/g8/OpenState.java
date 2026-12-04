package g8;

import O7.N;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: g8.a, reason: from toString */
/* JADX INFO: compiled from: OpenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0011\u0010!\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010 ¨\u0006\""}, d2 = {"Lg8/a;", "", "", "isTdlOpen", "isTdsOpen", "isTdlAllNightDay", "isOutsideParkOpen", "isTdsAllNightDay", "isTdlEarlyEntry", "isTdsEarlyEntry", "<init>", "(ZZZZZZZ)V", "LO7/N;", "parkType", "d", "(LO7/N;)Z", "a", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "e", "f", "g", "()Z", "isEitherParkOpen", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isTdlOpen;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isTdsOpen;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean isTdlAllNightDay;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isOutsideParkOpen;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean isTdsAllNightDay;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final boolean isTdlEarlyEntry;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final boolean isTdsEarlyEntry;

    /* JADX INFO: renamed from: g8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OpenState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0084a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N.TDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public OpenState() {
        this(false, false, false, false, false, false, false, 127, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(N parkType) throws NoWhenBranchMatchedException {
        t.f(parkType, "parkType");
        int i = C0084a.a[parkType.ordinal()];
        if (i == 1) {
            return this.isTdlAllNightDay;
        }
        if (i == 2) {
            return this.isTdsAllNightDay;
        }
        if (i == 3) {
            return this.isTdlAllNightDay || this.isTdsAllNightDay;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean b(N parkType) throws NoWhenBranchMatchedException {
        t.f(parkType, "parkType");
        int i = C0084a.a[parkType.ordinal()];
        if (i == 1) {
            return this.isTdlEarlyEntry;
        }
        if (i == 2) {
            return this.isTdsEarlyEntry;
        }
        if (i == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean c() {
        return this.isTdlOpen || this.isTdsOpen;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean d(N parkType) throws NoWhenBranchMatchedException {
        t.f(parkType, "parkType");
        int i = C0084a.a[parkType.ordinal()];
        if (i == 1) {
            return this.isTdlOpen;
        }
        if (i == 2) {
            return this.isTdsOpen;
        }
        if (i == 3) {
            return this.isOutsideParkOpen;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenState)) {
            return false;
        }
        OpenState openState = (OpenState) other;
        return this.isTdlOpen == openState.isTdlOpen && this.isTdsOpen == openState.isTdsOpen && this.isTdlAllNightDay == openState.isTdlAllNightDay && this.isOutsideParkOpen == openState.isOutsideParkOpen && this.isTdsAllNightDay == openState.isTdsAllNightDay && this.isTdlEarlyEntry == openState.isTdlEarlyEntry && this.isTdsEarlyEntry == openState.isTdsEarlyEntry;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isTdlOpen) * 31) + Boolean.hashCode(this.isTdsOpen)) * 31) + Boolean.hashCode(this.isTdlAllNightDay)) * 31) + Boolean.hashCode(this.isOutsideParkOpen)) * 31) + Boolean.hashCode(this.isTdsAllNightDay)) * 31) + Boolean.hashCode(this.isTdlEarlyEntry)) * 31) + Boolean.hashCode(this.isTdsEarlyEntry);
    }

    public String toString() {
        return "OpenState(isTdlOpen=" + this.isTdlOpen + ", isTdsOpen=" + this.isTdsOpen + ", isTdlAllNightDay=" + this.isTdlAllNightDay + ", isOutsideParkOpen=" + this.isOutsideParkOpen + ", isTdsAllNightDay=" + this.isTdsAllNightDay + ", isTdlEarlyEntry=" + this.isTdlEarlyEntry + ", isTdsEarlyEntry=" + this.isTdsEarlyEntry + ")";
    }

    public OpenState(boolean z, boolean z2, boolean z3, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.isTdlOpen = z;
        this.isTdsOpen = z2;
        this.isTdlAllNightDay = z3;
        this.isOutsideParkOpen = z8;
        this.isTdsAllNightDay = z9;
        this.isTdlEarlyEntry = z10;
        this.isTdsEarlyEntry = z11;
    }

    public /* synthetic */ OpenState(boolean z, boolean z2, boolean z3, boolean z8, boolean z9, boolean z10, boolean z11, int i, k kVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? true : z8, (i & 16) != 0 ? false : z9, (i & 32) != 0 ? false : z10, (i & 64) != 0 ? false : z11);
    }
}
