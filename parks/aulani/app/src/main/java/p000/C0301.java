package p000;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.slf4j.Logger;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϏκκϏϏκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0301 extends Lambda implements Function1<InterfaceC0309, Unit> {

    /* JADX INFO: renamed from: ѩѩ04690469ѩѩѩ, reason: contains not printable characters */
    public final /* synthetic */ C0318 f95304690469;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0301(C0318 c0318) {
        super(1);
        this.f95304690469 = c0318;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m1198047104710471((InterfaceC0309) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѱѱѱ0471ѱ04710471, reason: contains not printable characters */
    public final void m1198047104710471(InterfaceC0309 interfaceC0309) {
        Intrinsics.checkParameterIsNotNull(interfaceC0309, C0441.m1559040F040F040F("T", (char) (C0418.m1516046D046D046D() ^ 1672317477), (char) (C0420.m1522046D046D() ^ 831682823)));
        Map mutableMap = MapsKt.toMutableMap(interfaceC0309.mo120404550455());
        mutableMap.put(C0441.m1559040F040F040F("Rtlkeia\u0019l`cZ\u0014[", (char) (C0419.m1520046D046D046D() ^ 402053540), (char) (C0419.m1520046D046D046D() ^ 402053596)), Long.valueOf(TimeUnit.MILLISECONDS.toHours(this.f95304690469.f1047043B043B043B.mo22250445044504450445())));
        mutableMap.put(C0441.m1557040F040F040F040F("l\u0005\u0015\u0019\u0012\u0016\u0010E\b\u001e\n\u0013\u0017\r\u000f\u001a\u0014", (char) (C0420.m1522046D046D() ^ 831683011), (char) (C0419.m1520046D046D046D() ^ 402053506), (char) (C0419.m1520046D046D046D() ^ 402053595)), Boolean.valueOf(this.f95304690469.f1049043B043B043B.mo215004450445()));
        Logger unused = this.f95304690469.f1051043B043B;
        String str = C0441.m1557040F040F040F040F("\u001c>\u0019lb\u0006^i", (char) (C0421.m1523046D046D046D046D() ^ (-2116079763)), (char) (C0419.m1520046D046D046D() ^ 402053605), (char) (C0419.m1520046D046D046D() ^ 402053592)) + interfaceC0309.getF965042F042F() + C0441.m1559040F040F040F("5y\u000e{\u007f\u00053\u0007\r<l\b\u0012\t|\tjp", (char) (C0418.m1516046D046D046D() ^ 1672317534), (char) (C0420.m1522046D046D() ^ 831682816));
        this.f95304690469.f1048043B043B043B043B.trackMap(interfaceC0309.getF965042F042F().getF995042F(), mutableMap);
    }
}
