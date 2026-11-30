package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/AdvertisingIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "stateManager", "Lcom/inmobile/sse/core/InMobileStateManager;", "(Lcom/inmobile/sse/core/InMobileStateManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0539 extends AbstractC0306<String> {

    /* JADX INFO: renamed from: Ъ042A042AЪ042A042AЪ, reason: contains not printable characters */
    public static int f3872042A042A042A042A = 1;

    /* JADX INFO: renamed from: Ъ042AЪЪ042A042AЪ, reason: contains not printable characters */
    public static int f3873042A042A042A = 38;

    /* JADX INFO: renamed from: ЪЪ042AЪ042A042AЪ, reason: contains not printable characters */
    public static int f3874042A042A042A = 0;

    /* JADX INFO: renamed from: ЪЪЪ042A042A042AЪ, reason: contains not printable characters */
    public static int f3875042A042A042A = 2;

    /* JADX INFO: renamed from: ЫЫ042B042B042B042B042B, reason: contains not printable characters */
    private final C0562 f3876042B042B042B042B042B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0539(C0562 stateManager) {
        super(C0291.C0293.f2743046304630463.m92780454045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.f3876042B042B042B042B042B = stateManager;
    }

    /* JADX INFO: renamed from: Ъ042AЪ042A042A042AЪ, reason: contains not printable characters */
    public static int m10419042A042A042A042A() {
        return 68;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0306
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super String> continuation) {
        C0562 c0562 = this.f3876042B042B042B042B042B;
        int i = f3873042A042A042A;
        int i2 = f3872042A042A042A042A;
        int i3 = f3875042A042A042A;
        int i4 = ((i + i2) * i) % i3;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f3874042A042A042A) {
                f3873042A042A042A = 10;
                f3874042A042A042A = 37;
            }
            f3873042A042A042A = m10419042A042A042A042A();
            f3874042A042A042A = m10419042A042A042A042A();
        }
        if (i4 != f3874042A042A042A) {
            f3873042A042A042A = m10419042A042A042A042A();
            f3874042A042A042A = 32;
        }
        return c0562.m105110407040704070407().m10547040704070407();
    }
}
