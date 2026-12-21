package p271u9;

import L7.N;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p180n9.Z1;
import p283v8.v;

/* JADX INFO: compiled from: PlayTabScreenDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lu9/q;", "Ln9/Z1;", "LL7/N;", "parkType", "Lf8/a;", "openState", "Lv8/v;", "displayType", "Lza/G;", "c", "(LL7/N;Lf8/a;Lv8/v;)V", "f", "(LL7/N;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface q extends Z1 {

    /* JADX INFO: compiled from: PlayTabScreenDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(q qVar, N n10, OpenState openState, v vVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchLoadSortedFacilities");
            }
            if ((i10 & 1) != 0) {
                n10 = null;
            }
            if ((i10 & 2) != 0) {
                openState = null;
            }
            if ((i10 & 4) != 0) {
                vVar = v.NONE;
            }
            qVar.c(n10, openState, vVar);
        }
    }

    void c(N parkType, OpenState openState, v displayType);

    void f(N parkType);
}
