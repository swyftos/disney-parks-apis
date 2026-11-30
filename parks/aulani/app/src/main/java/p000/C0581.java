package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχχϖϖϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0581 implements InterfaceC0195 {

    /* JADX INFO: renamed from: ЖЖ04160416ЖЖЖ, reason: contains not printable characters */
    private final List<InterfaceC0195> f266704160416;

    public C0581(List<InterfaceC0195> list) {
        if (list.isEmpty()) {
            throw new IllegalStateException(C0441.m1557040F040F040F040F("Ali]cg][\u0016iUf]\u0011Rdaa\fSK_M\u0007GY\u0004OGBSS}LJ@yLM9\u0003I5F=", (char) (C0421.m1523046D046D046D046D() ^ (-2116079650)), (char) (C0420.m1522046D046D() ^ 831682821), (char) (C0420.m1522046D046D() ^ 831682818)));
        }
        this.f266704160416 = list;
    }

    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457 */
    public InterfaceC0208 mo562045704570457() {
        Iterator<InterfaceC0195> it = this.f266704160416.iterator();
        InterfaceC0208 interfaceC0208Mo562045704570457 = null;
        while (it.hasNext()) {
            interfaceC0208Mo562045704570457 = it.next().mo562045704570457();
            if (!interfaceC0208Mo562045704570457.mo101804570457()) {
                break;
            }
        }
        return interfaceC0208Mo562045704570457;
    }
}
