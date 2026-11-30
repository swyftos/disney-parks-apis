package p000;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδδδδαδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0226 implements ReaderSession {

    /* JADX INFO: renamed from: Ѷ047604760476ѶѶѶ, reason: contains not printable characters */
    private final Lazy f781047604760476;

    /* JADX INFO: renamed from: Ѷ0476ѶѶ0476ѶѶ, reason: contains not printable characters */
    private final InterfaceC0181 f78204760476;

    /* JADX INFO: renamed from: ѶѶ0476Ѷ0476ѶѶ, reason: contains not printable characters */
    private final EnumC0189 f78304760476;

    /* JADX INFO: renamed from: ѶѶѶѶ0476ѶѶ, reason: contains not printable characters */
    private final C0060 f7840476;

    public C0226(MobileKeys mobileKeys, InterfaceC0181 interfaceC0181, EnumC0189 enumC0189) {
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1559040F040F040F("psgosmTo\u0005\u007f", (char) (C0419.m1520046D046D046D() ^ 402053592), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        Intrinsics.checkParameterIsNotNull(interfaceC0181, C0441.m1557040F040F040F040F("xkv{\\o~\u007fv}}Y\u007fx\u0003", (char) (C0420.m1522046D046D() ^ 831682966), (char) (C0420.m1522046D046D() ^ 831682961), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Intrinsics.checkParameterIsNotNull(enumC0189, C0441.m1557040F040F040F040F("\u0016#\"#,&\"\u001d\u001c0&--\u0003)#12*2\u001bA9/", (char) (C0419.m1520046D046D046D() ^ 402053436), (char) (C0419.m1520046D046D046D() ^ 402053486), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        this.f78204760476 = interfaceC0181;
        this.f78304760476 = enumC0189;
        this.f781047604760476 = LazyKt.lazy(new C0185(this, mobileKeys));
        InterfaceC0305 interfaceC0305Mo90804190419 = ((InterfaceC0180) mobileKeys).mo90804190419();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0305Mo90804190419, C0441.m1557040F040F040F040F("\u0014Z]QY]W>Yni\u0017Yl\u001a@rblsMbpdkjxMil~z~\u00077=u\bw\u0002\tbw\u0006y\u0001\u007f\u000eDF", (char) (C0418.m1516046D046D046D() ^ 1672317578), (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        C0060 c0060 = new C0060(interfaceC0305Mo90804190419);
        this.f7840476 = c0060;
        Object objMo944045704570457 = interfaceC0181.mo944045704570457();
        if (objMo944045704570457 != null) {
            c0060.m551042A042A();
            interfaceC0181.mo94704570457().m2272040A040A040A(objMo944045704570457);
        }
    }

    /* JADX INFO: renamed from: Й0419ЙЙЙ04190419, reason: contains not printable characters */
    private final C0538 m1066041904190419() {
        return (C0538) this.f781047604760476.getValue();
    }

    public void close() {
        this.f78204760476.mo943045704570457();
        m1066041904190419().close();
        Object objMo9420457045704570457 = this.f78204760476.mo9420457045704570457();
        if (objMo9420457045704570457 != null) {
            this.f78204760476.mo946045704570457(this.f7840476);
            this.f78204760476.mo94704570457().m2272040A040A040A(objMo9420457045704570457);
        }
    }

    public boolean isSessionOpen() {
        return m1066041904190419().mo100404260426042604260426();
    }

    public ApduResult process(ApduCommand apduCommand) {
        Intrinsics.checkParameterIsNotNull(apduCommand, C0441.m1559040F040F040F("'7,>\r:9:/=4", (char) (C0421.m1523046D046D046D046D() ^ (-2116079801)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        byte[] bytes = apduCommand.toBytes();
        Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1559040F040F040F("y\bz\u000bW\u0003\u007f~q}r;\u0001zL\u0003|ly--", (char) (C0421.m1523046D046D046D046D() ^ (-2116079806)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        return m1068041904190419(bytes);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ЙЙ0419ЙЙ04190419, reason: contains not printable characters */
    public final ApduResult m1068041904190419(byte[] bArr) throws MobileKeysException, TypeCastException {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("{\u000fp\r7 c\\D4S:l", (char) (C0421.m1523046D046D046D046D() ^ (-2116079660)), (char) (C0418.m1516046D046D046D() ^ 1672317671), (char) (C0420.m1522046D046D() ^ 831682821)));
        C0218 c0218 = new C0218(this);
        try {
            C0538.C0539 c0539M209304680468 = m1066041904190419().m209304680468(bArr);
            StatusWord statusWordM2098046C046C046C046C046C = c0539M209304680468.m2098046C046C046C046C046C();
            if (!Intrinsics.areEqual(statusWordM2098046C046C046C046C046C, StatusWord.NO_ERROR)) {
                Intrinsics.checkExpressionValueIsNotNull(statusWordM2098046C046C046C046C046C, C0441.m1557040F040F040F040F("\u0010\u0006", (char) (C0419.m1520046D046D046D() ^ 402053629), (char) (C0418.m1516046D046D046D() ^ 1672317443), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
                c0218.invoke(statusWordM2098046C046C046C046C046C);
            }
            return new ApduResult(c0539M209304680468.m2097046C046C046C046C046C());
        } catch (Exception e) {
            e = e;
            if (!(e instanceof C0504)) {
                e = null;
            }
            C0504 c0504 = (C0504) e;
            StatusWord statusWordM1920046C046C046C046C = c0504 != null ? c0504.m1920046C046C046C046C() : null;
            byte[] bytes = (statusWordM1920046C046C046C046C != null ? statusWordM1920046C046C046C046C : StatusWord.FILE_NOT_FOUND).toBytes();
            this.f78204760476.mo943045704570457();
            if (statusWordM1920046C046C046C046C == null) {
                statusWordM1920046C046C046C046C = StatusWord.UNKNOWN;
                Intrinsics.checkExpressionValueIsNotNull(statusWordM1920046C046C046C046C, C0441.m1559040F040F040F("m\u0010}\u0012\u0014\u0013w\u0011\u0015\bRztrvx\u0002y", (char) (C0420.m1522046D046D() ^ 831682969), (char) (C0420.m1522046D046D() ^ 831682818)));
            }
            c0218.invoke(statusWordM1920046C046C046C046C);
            return new ApduResult(bytes);
        }
    }
}
