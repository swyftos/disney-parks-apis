package p000;

import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.SignalFilterCreator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκϐκϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0250 extends AbstractC0143<Reader> {

    /* JADX INFO: renamed from: ѹ0479ѹ0479ѹ04790479, reason: contains not printable characters */
    private final SignalFilterCreator f8350479047904790479;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0250(InterfaceC0349 interfaceC0349, InterfaceC0599 interfaceC0599, InterfaceC0139 interfaceC0139, InterfaceC0167 interfaceC0167, SignalFilterCreator signalFilterCreator) {
        super(interfaceC0349, interfaceC0599, interfaceC0139, interfaceC0167);
        Intrinsics.checkParameterIsNotNull(interfaceC0349, C0441.m1559040F040F040F("9}\bB5\u001dm[\b;AF\u0007&t\u001ap", (char) (C0421.m1523046D046D046D046D() ^ (-2116079776)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("\u0002zztbw~rcg", (char) (C0420.m1522046D046D() ^ 831682933), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        Intrinsics.checkParameterIsNotNull(interfaceC0139, C0441.m1559040F040F040F("\u0010`;\u001am7[i", (char) (C0418.m1516046D046D046D() ^ 1672317464), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        Intrinsics.checkParameterIsNotNull(interfaceC0167, C0441.m1559040F040F040F("K\b1WN&\u0014D~3P:latK\u0004", (char) (C0420.m1522046D046D() ^ 831682906), (char) (C0420.m1522046D046D() ^ 831682821)));
        Intrinsics.checkParameterIsNotNull(signalFilterCreator, C0441.m1559040F040F040F(":/,2$.\u0007)+2\".\u0001/'\u001b+\u001f$\"", (char) (C0421.m1523046D046D046D046D() ^ (-2116079751)), (char) (C0420.m1522046D046D() ^ 831682819)));
        this.f8350479047904790479 = signalFilterCreator;
    }

    @Override // p000.AbstractC0143
    /* JADX INFO: renamed from: ћ045B045B045Bћћћ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0354 mo796045B(String str, C0148 c0148) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("dferdqp", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        Intrinsics.checkParameterIsNotNull(c0148, C0441.m1559040F040F040F("BDUCOPDM>E<DI", (char) (C0421.m1523046D046D046D046D() ^ (-2116079621)), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        return new C0354(str, c0148.m804041A041A041A041A(), c0148, this.f8350479047904790479.createFilter(str));
    }

    @Override // p000.AbstractC0143
    /* JADX INFO: renamed from: ћ045Bћћ045Bћћ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Reader mo795045B045B(Reader reader) {
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1557040F040F040F040F("\u0006]I(x5", (char) (C0418.m1516046D046D046D() ^ 1672317456), (char) (C0420.m1522046D046D() ^ 831682818), (char) (C0420.m1522046D046D() ^ 831682819)));
        C0278 c0278M1302041D041D041D = ((C0354) reader).m1302041D041D041D();
        Intrinsics.checkExpressionValueIsNotNull(c0278M1302041D041D041D, C0441.m1559040F040F040F("8!Q\u000b,L3_G\u001eL\u0014fkl\bN]r\u001e6\u000fcn|g|Y,\u0018\tU- ,vi<H]\u000fy", (char) (C0420.m1522046D046D() ^ 831683062), (char) (C0420.m1522046D046D() ^ 831682824)));
        return c0278M1302041D041D041D;
    }
}
