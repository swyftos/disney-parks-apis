package p000;

import android.nfc.cardemulation.HostApduService;
import android.os.Bundle;
import android.os.Handler;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.seos.access.apdu.StatusWord;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχϖχϖχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0560 extends HostApduService implements InterfaceC0181 {

    /* JADX INFO: renamed from: п043Fп043Fп043Fп, reason: contains not printable characters */
    private static final long f2606043F043F043F = 750;

    /* JADX INFO: renamed from: ппп043Fп043Fп, reason: contains not printable characters */
    private static int f2608043F043F;

    /* JADX INFO: renamed from: п043F043Fп043F043Fп, reason: contains not printable characters */
    private C0226 f2609043F043F043F043F;

    /* JADX INFO: renamed from: п043Fпп043F043Fп, reason: contains not printable characters */
    private final Logger f2610043F043F043F;

    /* JADX INFO: renamed from: пп043Fп043F043Fп, reason: contains not printable characters */
    private final Handler f2611043F043F043F;

    /* JADX INFO: renamed from: пппп043F043Fп, reason: contains not printable characters */
    private int f2612043F043F = -1;

    /* JADX INFO: renamed from: п043F043F043Fп043Fп, reason: contains not printable characters */
    public static final C0561 f2605043F043F043F043F = new C0561(null);

    /* JADX INFO: renamed from: пп043F043Fп043Fп, reason: contains not printable characters */
    private static final Lazy f2607043F043F043F = LazyKt.lazy(C0572.f2652043F043F043F);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχϖχϖχ$ϖϖϖχχϖχ, reason: contains not printable characters */
    public static final class C0561 {
        private C0561() {
        }

        public /* synthetic */ C0561(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ЊЊЊ040A040A040AЊ, reason: contains not printable characters */
        public final Handler m2171040A040A040A() {
            Lazy lazy = C0560.f2607043F043F043F;
            C0561 c0561 = C0560.f2605043F043F043F043F;
            return (Handler) lazy.getValue();
        }
    }

    public C0560() {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0560.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2610043F043F043F = logger;
        this.f2611043F043F043F = new Handler();
    }

    /* JADX INFO: renamed from: Њ040A040A040AЊЊ040A, reason: contains not printable characters */
    private final int m2153040A040A040A040A() {
        return m2168040A040A040A().numberOfNfcTransactionsNeeded();
    }

    /* JADX INFO: renamed from: Њ040A040AЊ040AЊ040A, reason: contains not printable characters */
    private final boolean m2154040A040A040A040A() {
        try {
            EndpointInfo endpointInfo = m2167040A040A040A().getEndpointInfo();
            Intrinsics.checkExpressionValueIsNotNull(endpointInfo, C0441.m1559040F040F040F("qthptnUp\u0006\u0001<t~u\u0003\u0003}\u0004\u000b`\u0007\u007f\n", (char) (C0421.m1523046D046D046D046D() ^ (-2116079708)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
            if (!endpointInfo.isPersonalized()) {
                return false;
            }
            List listListMobileKeys = m2167040A040A040A().listMobileKeys();
            Intrinsics.checkExpressionValueIsNotNull(listListMobileKeys, C0441.m1559040F040F040F("\r?0\u0014\u0007*8rC\u001ebv$,=p=:\np&TTd+?\u001f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079685)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            return !listListMobileKeys.isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: Њ040A040AЊЊЊ040A, reason: contains not printable characters */
    private final C0209 m2155040A040A040A() throws TypeCastException {
        MobileKeys mobileKeysM2167040A040A040A = m2167040A040A040A();
        if (mobileKeysM2167040A040A040A == null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("(0()]\"!/028d(,g,+>@lB>o?AA\u0001CKCDxNTLB}BON\u0010DWXGHJUYd\u001aZ]QY]W^Yni%Yic)ekrdroco2RuiquoVq\u0007\u0002X}\u0002~", (char) (C0419.m1520046D046D046D() ^ 402053608), (char) (C0418.m1516046D046D046D() ^ 1672317490), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        }
        C0209 c0209M9070419041904190419 = ((C0172) mobileKeysM2167040A040A040A).m9070419041904190419();
        Intrinsics.checkExpressionValueIsNotNull(c0209M9070419041904190419, C0441.m1557040F040F040F040F("F\r\u0010\u0004\f\u0010\np\f!\u001cI\f\u001fLz\u001e\u0012\u001a\u001e\u0018~\u001a/⃛$ag\u001e++,$#5+22\u0018;7-;@4?<@vx", (char) (C0418.m1516046D046D046D() ^ 1672317588), (char) (C0419.m1520046D046D046D() ^ 402053592), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        return c0209M9070419041904190419;
    }

    /* JADX INFO: renamed from: Њ040AЊЊ040AЊ040A, reason: contains not printable characters */
    private final long m2157040A040A040A() {
        if (f2608043F043F < m2153040A040A040A040A()) {
            return 0L;
        }
        return m2161040A040A040A();
    }

    /* JADX INFO: renamed from: Њ040AЊЊЊЊ040A, reason: contains not printable characters */
    private final boolean m2158040A040A() {
        return m2168040A040A040A().attemptNfcPredicate().attemptNfc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ЊЊ040A040A040AЊ040A, reason: contains not printable characters */
    public final void m2160040A040A040A040A() {
        m2163040A040A().m549042A042A042A();
        mo94704570457().m2272040A040A040A(C0569.m2195040A040A040A(this.f2612043F043F));
        f2608043F043F = 0;
        if (m2161040A040A040A() <= f2606043F043F043F || !m2155040A040A040A().m102404190419(this)) {
            return;
        }
        m2155040A040A040A().m10210419041904190419(this, m2161040A040A040A() - f2606043F043F043F);
    }

    /* JADX INFO: renamed from: ЊЊ040AЊ040AЊ040A, reason: contains not printable characters */
    private final long m2161040A040A040A() {
        return m2168040A040A040A().transactionBackOff();
    }

    /* JADX INFO: renamed from: ЊЊ040AЊЊЊ040A, reason: contains not printable characters */
    private final boolean m2162040A040A() {
        return m2168040A040A040A().attemptNfcWithScreenOff();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ЊЊЊ040AЊЊ040A, reason: contains not printable characters */
    private final C0060 m2163040A040A() throws TypeCastException {
        InterfaceC0180 interfaceC0180M2167040A040A040A = m2167040A040A040A();
        if (interfaceC0180M2167040A040A040A == null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("WO)\"\u0003SD\u00017v\u000e<)\u0017)&oc0X\u000bRq#Y4\u0017QOY:j6<\t\u001c %=\n*%%>\u001ef]Q\bM\u0004K\u0013_$ <| \u0016n+*lB#4\u0004\u0013d\u000fa[SV?\u001bL\rNQ\u0014 \u000eXK?#,Y=\t\u007f[", (char) (C0418.m1516046D046D046D() ^ 1672317694), (char) (C0419.m1520046D046D046D() ^ 402053433), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        }
        InterfaceC0305 interfaceC0305Mo90804190419 = interfaceC0180M2167040A040A040A.mo90804190419();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0305Mo90804190419, C0441.m1557040F040F040F040F("9_}yp%&\\\u0012[+\u0019sJO>Q>GXu\nd5:\\\u001d5R[:\u000bZ\u0016[\u007fe'kb9Qa\u0015I#ci[,", (char) (C0420.m1522046D046D() ^ 831682833), (char) (C0419.m1520046D046D046D() ^ 402053491), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        return new C0060(interfaceC0305Mo90804190419);
    }

    /* JADX INFO: renamed from: ЊЊЊЊ040AЊ040A, reason: contains not printable characters */
    private final long m2164040A040A() {
        Integer numValueOf = Integer.valueOf(m2168040A040A040A().timeout());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ЊЊЊЊЊЊ040A, reason: contains not printable characters */
    public final void m2165040A() {
        if (m2155040A040A040A().m10210419041904190419(this, m2157040A040A040A())) {
            this.f2611043F043F043F.removeCallbacksAndMessages(null);
            C0226 c0226 = this.f2609043F043F043F043F;
            if (c0226 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("sfuvmtt", (char) (C0418.m1516046D046D046D() ^ 1672317515), (char) (C0420.m1522046D046D() ^ 831682816)));
            }
            c0226.close();
            if (f2608043F043F == m2153040A040A040A040A()) {
                f2608043F043F = 0;
            } else {
                f2605043F043F043F043F.m2171040A040A040A().postDelayed(new RunnableC0556(new C0584(this)), f2606043F043F043F);
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.nfc.cardemulation.HostApduService
    public void onDeactivated(int i) {
        this.f2612043F043F = i;
        m2165040A();
    }

    @Override // android.nfc.cardemulation.HostApduService
    public byte[] processCommandApdu(byte[] bArr, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("guhx", (char) (C0419.m1520046D046D046D() ^ 402053417), (char) (C0420.m1522046D046D() ^ 831683064), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        if (!m2166040A040A040A040A()) {
            return null;
        }
        if (!m2155040A040A040A().m1022041904190419(this)) {
            if (!m2155040A040A040A().m102404190419(this)) {
                return null;
            }
            f2608043F043F++;
            f2605043F043F043F043F.m2171040A040A040A().removeCallbacksAndMessages(null);
            this.f2609043F043F043F043F = m2169040A040A040A();
        }
        this.f2611043F043F043F.removeCallbacksAndMessages(null);
        C0226 c0226 = this.f2609043F043F043F043F;
        if (c0226 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("hYfeZ_]", (char) (C0420.m1522046D046D() ^ 831683005), (char) (C0420.m1522046D046D() ^ 831682867), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        }
        byte[] bytes = c0226.m1068041904190419(bArr).toBytes();
        this.f2611043F043F043F.postDelayed(new RunnableC0556(new C0603(this)), m2164040A040A());
        return bytes;
    }

    /* JADX INFO: renamed from: Њ040AЊ040A040AЊ040A, reason: contains not printable characters */
    public boolean m2166040A040A040A040A() {
        if (m2154040A040A040A040A() && m2158040A040A()) {
            return C0076.m592047C047C047C(getApplicationContext()) || m2162040A040A();
        }
        return false;
    }

    /* JADX INFO: renamed from: Њ040AЊ040AЊЊ040A, reason: contains not printable characters */
    public MobileKeys m2167040A040A040A() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("\u00178.4:2\u001b4;4\u00053/r/,N\"JNR>NB7x|", (char) (C0420.m1522046D046D() ^ 831682870), (char) (C0420.m1522046D046D() ^ 831682816)));
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeys, C0441.m1559040F040F040F("\\\u007fs{\u007fy`{\u0011\fZ\u000b\u0005J\u0005\u0004\u0014i\u0010\u0016\u0018\u0006\u0014\n\rPRX\u0019\u001c\u0010\u0018\u001c\u0016|\u0018-(", (char) (C0420.m1522046D046D() ^ 831682887), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        return mobileKeys;
    }

    /* JADX INFO: renamed from: ЊЊ040A040AЊЊ040A, reason: contains not printable characters */
    public NfcParameters m2168040A040A040A() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("\u0018;/7;5\u001c7LG\u0016F@\u0006@?O%KQSAOEH\f\u000e", (char) (C0421.m1523046D046D046D046D() ^ (-2116079622)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079667)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionController, C0441.m1557040F040F040F040F("N\u00182d\u000f/@\u0002=bW.R>\u001fH~zKw 8l\t⣥]\u0001/W\f\b[\u0006-Kt-Iz!\u001dt\u001bHq\u0016:e\u0006:", (char) (C0419.m1520046D046D046D() ^ 402053412), (char) (C0419.m1520046D046D046D() ^ 402053507), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        NfcParameters nfcParameters = readerConnectionController.getNfcParameters();
        Intrinsics.checkExpressionValueIsNotNull(nfcParameters, C0441.m1559040F040F040F("h\f\u007f\b\f\u0006l\b\u001d\u0018f\u0017\u0011V\u0011\u0010 u\u001c\"$\u0012 \u0016⇖#x&&-,*()#1m/(&\u0014&8(5.>0>@", (char) (C0418.m1516046D046D046D() ^ 1672317628), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        return nfcParameters;
    }

    /* JADX INFO: renamed from: ЊЊЊ040A040AЊ040A, reason: contains not printable characters */
    public C0226 m2169040A040A040A() {
        return C0216.m104704570457(m2167040A040A040A(), this, EnumC0189.f675045A045A045A045A);
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: ї045704570457ї0457ї */
    public Object mo9420457045704570457() {
        if (f2608043F043F == m2153040A040A040A040A()) {
            return C0569.m2195040A040A040A(this.f2612043F043F);
        }
        return null;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: ї0457ї0457ї0457ї */
    public Logger mo943045704570457() {
        return this.f2610043F043F043F;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: ї0457її04570457ї */
    public Object mo944045704570457() {
        if (f2608043F043F == 1) {
            return C0569.m2194040A040A040A040A();
        }
        return null;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: її04570457ї0457ї */
    public String mo945045704570457() {
        return C0441.m1559040F040F040F("WQR", (char) (C0418.m1516046D046D046D() ^ 1672317508), (char) (C0418.m1516046D046D046D() ^ 1672317492));
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: її0457ї04570457ї */
    public void mo946045704570457(C0060 c0060) {
        Intrinsics.checkParameterIsNotNull(c0060, C0441.m1559040F040F040F("$\u0018$$(+\u001d+", (char) (C0420.m1522046D046D() ^ 831683044), (char) (C0420.m1522046D046D() ^ 831682825)));
        if (f2608043F043F == m2153040A040A040A040A()) {
            c0060.m549042A042A042A();
        }
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: їїї0457ї0457ї */
    public C0591 mo94704570457() {
        C0591 c0591M2270040A040A = C0591.m2270040A040A(this);
        Intrinsics.checkExpressionValueIsNotNull(c0591M2270040A040A, C0441.m1557040F040F040F040F("\u0017G5=B\u000f>:+-+(99)5o(%3\u0007+//\u001b'\u001b\u001c])\u001c\u001c%Y", (char) (C0419.m1520046D046D046D() ^ 402053475), (char) (C0421.m1523046D046D046D046D() ^ (-2116079826)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        return c0591M2270040A040A;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: їїїї04570457ї */
    public Object mo94804570457(StatusWord statusWord) {
        Intrinsics.checkParameterIsNotNull(statusWord, C0441.m1557040F040F040F040F("\u000e\u000ey\f\f\tk\u0003\u0005u", (char) (C0420.m1522046D046D() ^ 831683019), (char) (C0419.m1520046D046D046D() ^ 402053565), (char) (C0420.m1522046D046D() ^ 831682817)));
        ReaderConnectionInfoType readerConnectionInfoTypeFromStatusWord = ReaderConnectionInfoType.fromStatusWord(statusWord);
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionInfoTypeFromStatusWord, C0441.m1557040F040F040F040F("0Om\b6Y\u0003ofN\tf\n\u0011E|9\u001d*\u0015$\u000eX1뵫k\u0005x|IK\t\u0016PA[.\u000b\u0006{?NU9*\u001fo\u000e@q", (char) (C0419.m1520046D046D046D() ^ 402053451), (char) (C0419.m1520046D046D046D() ^ 402053472), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        return C0569.m2196040A040A040A(readerConnectionInfoTypeFromStatusWord);
    }
}
