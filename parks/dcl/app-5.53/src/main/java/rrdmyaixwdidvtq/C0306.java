package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλππ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/AdvertisingIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "stateManager", "Lcom/inmobile/sse/core/InMobileStateManager;", "(Lcom/inmobile/sse/core/InMobileStateManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0306 extends AbstractC0073<String> {

    /* JADX INFO: renamed from: Ъ042A042AЪ042A042AЪ, reason: contains not printable characters */
    public static int f1209042A042A042A042A = 1;

    /* JADX INFO: renamed from: Ъ042AЪЪ042A042AЪ, reason: contains not printable characters */
    public static int f1210042A042A042A = 38;

    /* JADX INFO: renamed from: ЪЪ042AЪ042A042AЪ, reason: contains not printable characters */
    public static int f1211042A042A042A = 0;

    /* JADX INFO: renamed from: ЪЪЪ042A042A042AЪ, reason: contains not printable characters */
    public static int f1212042A042A042A = 2;

    /* JADX INFO: renamed from: ЫЫ042B042B042B042B042B, reason: contains not printable characters */
    private final C0329 f1213042B042B042B042B042B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0306(C0329 c0329) {
        super(C0058.C0060.f80046304630463.m19480454045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(c0329, "stateManager");
        this.f1213042B042B042B042B042B = c0329;
    }

    /* JADX INFO: renamed from: Ъ042AЪ042A042A042AЪ, reason: contains not printable characters */
    public static int m3089042A042A042A042A() {
        return 68;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super String> continuation) {
        C0329 c0329 = this.f1213042B042B042B042B042B;
        int i = f1210042A042A042A;
        int i2 = f1209042A042A042A042A;
        int i3 = f1212042A042A042A;
        int i4 = ((i + i2) * i) % i3;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f1211042A042A042A) {
                f1210042A042A042A = 10;
                f1211042A042A042A = 37;
            }
            f1210042A042A042A = m3089042A042A042A042A();
            f1211042A042A042A = m3089042A042A042A042A();
        }
        if (i4 != f1211042A042A042A) {
            f1210042A042A042A = m3089042A042A042A042A();
            f1211042A042A042A = 32;
        }
        return c0329.m31810407040704070407().m3217040704070407();
    }
}
