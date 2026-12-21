package p311xa;

import L7.C0;
import R7.FastPassStandardInfoV2;
import R7.c;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FastPassStandExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "LM7/a;", "facility", "LR7/c;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;LM7/a;)LR7/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C {

    /* JADX INFO: compiled from: FastPassStandExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60529a;

        static {
            int[] iArr = new int[C0.values().length];
            try {
                iArr[C0.PRIORITY_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f60529a = iArr;
        }
    }

    public static final c a(FastPassStandardV2 fastPassStandardV2, M7.a aVar) {
        C4448t.f(fastPassStandardV2, "<this>");
        C0 c0Kn = fastPassStandardV2.Kn();
        if ((c0Kn == null ? -1 : a.f60529a[c0Kn.ordinal()]) == 1) {
            return p101h8.c.INSTANCE.a(fastPassStandardV2, aVar);
        }
        FastPassAvailableFacility fastPassAvailableFacilityFn = fastPassStandardV2.Fn();
        if (fastPassAvailableFacilityFn == null || fastPassAvailableFacilityFn.a6() == null) {
            return null;
        }
        return FastPassStandardInfoV2.INSTANCE.a(fastPassStandardV2, aVar);
    }
}
