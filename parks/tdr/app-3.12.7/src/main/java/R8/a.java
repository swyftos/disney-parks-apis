package R8;

import L7.M;
import L7.N;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: DebugLocationState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014j\u0002\b\u0013j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"LR8/a;", "", "", "state", "<init>", "(Ljava/lang/String;II)V", "a", "I", "i", "()I", "", "j", "()Z", "isNormal", "LL7/N;", "g", "()LL7/N;", "parkType", "LL7/M;", "b", "()LL7/M;", "parkAreaCoordinateType", "c", "d", "e", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum a {
    NORMAL(0),
    TDL(1),
    TDS(2),
    TDR(3),
    OUT(4);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f10712h = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int state;

    /* JADX INFO: renamed from: R8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DebugLocationState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0113a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10714a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.TDL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.TDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.TDR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10714a = iArr;
        }
    }

    a(int i10) {
        this.state = i10;
    }

    public final M b() {
        int i10 = C0113a.f10714a[ordinal()];
        if (i10 == 2) {
            return M.TDL_ENTRANCE;
        }
        if (i10 == 3) {
            return M.TDS_ENTRANCE;
        }
        if (i10 != 4) {
            return null;
        }
        return M.PARK;
    }

    public final N g() {
        int i10 = C0113a.f10714a[ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            return N.TDL;
        }
        if (i10 == 3) {
            return N.TDS;
        }
        if (i10 == 4) {
            return N.TDR;
        }
        if (i10 == 5) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final boolean j() {
        return this == NORMAL;
    }
}
