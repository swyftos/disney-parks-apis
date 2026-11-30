package p000;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκϏϏκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0244 implements InterfaceC0275 {

    /* JADX INFO: renamed from: лл043B043B043B043Bл, reason: contains not printable characters */
    private final Logger f826043B043B043B043B;

    public C0244() {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0244.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f826043B043B043B043B = logger;
    }

    @Override // p000.InterfaceC0298
    /* JADX INFO: renamed from: ѱ04710471047104710471ѱ, reason: contains not printable characters */
    public List<InterfaceC0309> mo10990471047104710471(Iterable<? extends InterfaceC0309> iterable) {
        Intrinsics.checkParameterIsNotNull(iterable, C0441.m1559040F040F040F("\\n^hoo", (char) (C0418.m1516046D046D046D() ^ 1672317512), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        return InterfaceC0275.C0276.m116504550455(this, iterable);
    }

    @Override // p000.InterfaceC0275
    /* JADX INFO: renamed from: ѱ0471ѱ047104710471ѱ, reason: contains not printable characters */
    public InterfaceC0309 mo11060471047104710471(InterfaceC0309 interfaceC0309) {
        Intrinsics.checkParameterIsNotNull(interfaceC0309, C0441.m1559040F040F040F("\t\u0019\u0007\u000f\u0014", (char) (C0421.m1523046D046D046D046D() ^ (-2116079764)), (char) (C0420.m1522046D046D() ^ 831682820)));
        String str = C0441.m1559040F040F040F("K^h_eke9 ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079628)), (char) (C0420.m1522046D046D() ^ 831682825)) + interfaceC0309.getF965042F042F().getF995042F() + interfaceC0309.mo120404550455();
        return interfaceC0309;
    }

    /* JADX INFO: renamed from: ѱѱѱѱѱѱ0471, reason: contains not printable characters */
    public final Logger m11070471() {
        return this.f826043B043B043B043B;
    }
}
