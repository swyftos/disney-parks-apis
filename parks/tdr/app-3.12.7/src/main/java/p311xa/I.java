package p311xa;

import L7.W;
import L7.r;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: GenderEnumExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LL7/r;", "LL7/W;", "a", "(LL7/r;)LL7/W;", "toPhotoGenderEnum", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class I {

    /* JADX INFO: compiled from: GenderEnumExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60566a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r._0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r._1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r._2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[r._9.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f60566a = iArr;
        }
    }

    public static final W a(r rVar) {
        C4448t.f(rVar, "<this>");
        int i10 = a.f60566a[rVar.ordinal()];
        if (i10 == 1) {
            return W.UNKNOWN;
        }
        if (i10 == 2) {
            return W.MALE;
        }
        if (i10 == 3) {
            return W.FEMALE;
        }
        if (i10 == 4) {
            return W.NOT_APPLICABLE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
