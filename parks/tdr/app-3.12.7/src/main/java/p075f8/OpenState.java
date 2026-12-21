package p075f8;

import L7.N;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: f8.a, reason: from toString */
/* JADX INFO: compiled from: OpenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0011\u0010!\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010 ¨\u0006\""}, d2 = {"Lf8/a;", "", "", "isTdlOpen", "isTdsOpen", "isTdlAllNightDay", "isOutsideParkOpen", "isTdsAllNightDay", "isTdlEarlyEntry", "isTdsEarlyEntry", "<init>", "(ZZZZZZZ)V", "LL7/N;", "parkType", "d", "(LL7/N;)Z", "a", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "e", "f", "g", "()Z", "isEitherParkOpen", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTdlOpen;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTdsOpen;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTdlAllNightDay;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isOutsideParkOpen;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTdsAllNightDay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTdlEarlyEntry;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isTdsEarlyEntry;

    /* JADX INFO: renamed from: f8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OpenState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0332a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33378a;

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
            f33378a = iArr;
        }
    }

    public OpenState() {
        this(false, false, false, false, false, false, false, 127, null);
    }

    public final boolean a(N parkType) {
        C4448t.f(parkType, "parkType");
        int i10 = C0332a.f33378a[parkType.ordinal()];
        if (i10 == 1) {
            return this.isTdlAllNightDay;
        }
        if (i10 == 2) {
            return this.isTdsAllNightDay;
        }
        if (i10 == 3) {
            return this.isTdlAllNightDay || this.isTdsAllNightDay;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean b(N parkType) {
        C4448t.f(parkType, "parkType");
        int i10 = C0332a.f33378a[parkType.ordinal()];
        if (i10 == 1) {
            return this.isTdlEarlyEntry;
        }
        if (i10 == 2) {
            return this.isTdsEarlyEntry;
        }
        if (i10 == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean c() {
        return this.isTdlOpen || this.isTdsOpen;
    }

    public final boolean d(N parkType) {
        C4448t.f(parkType, "parkType");
        int i10 = C0332a.f33378a[parkType.ordinal()];
        if (i10 == 1) {
            return this.isTdlOpen;
        }
        if (i10 == 2) {
            return this.isTdsOpen;
        }
        if (i10 == 3) {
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

    public OpenState(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.isTdlOpen = z10;
        this.isTdsOpen = z11;
        this.isTdlAllNightDay = z12;
        this.isOutsideParkOpen = z13;
        this.isTdsAllNightDay = z14;
        this.isTdlEarlyEntry = z15;
        this.isTdsEarlyEntry = z16;
    }

    public /* synthetic */ OpenState(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? true : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? false : z15, (i10 & 64) != 0 ? false : z16);
    }
}
