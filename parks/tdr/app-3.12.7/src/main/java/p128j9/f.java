package p128j9;

import L7.N;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: FacilityIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lj9/f;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f {

    /* JADX INFO: compiled from: FacilityIcon.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static int a(f fVar, N n10) {
            int i10 = n10 == null ? -1 : b.f37617a[n10.ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? R$drawable.image_outside_outofpark : R$drawable.image_outside_tds;
            }
            return R$drawable.image_outside_tdl;
        }

        public static int b(f fVar, N n10) {
            int i10 = n10 == null ? -1 : b.f37617a[n10.ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? R$drawable.image_inside_outofpark : R$drawable.image_inside_tds;
            }
            return R$drawable.image_inside_tdl;
        }
    }

    /* JADX INFO: compiled from: FacilityIcon.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37617a;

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
            f37617a = iArr;
        }
    }
}
