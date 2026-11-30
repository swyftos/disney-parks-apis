package p000;

import android.content.Intent;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0046 implements InterfaceC0053 {

    /* JADX INFO: renamed from: Х042504250425ХХ0425, reason: contains not printable characters */
    private final String f2930425042504250425;

    /* JADX INFO: renamed from: Х0425Х0425ХХ0425, reason: contains not printable characters */
    private final Logger f294042504250425;

    /* JADX INFO: renamed from: Х0425ХХ0425Х0425, reason: contains not printable characters */
    private long f295042504250425;

    /* JADX INFO: renamed from: ХХ04250425ХХ0425, reason: contains not printable characters */
    private final String f296042504250425;

    /* JADX INFO: renamed from: ХХХХ0425Х0425, reason: contains not printable characters */
    private String f29704250425;

    public C0046() {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0046.class);
        Intrinsics.checkExpressionValueIsNotNull(logger, C0441.m1559040F040F040F("\u0001V>\u001dhP6g2\u0016\rs\u0010L\u0004%gO\u0018\u0016_\u00070_梅q\u0007@e\u000f\u001c\u000e3kW\u000e+\u001b\u001e7B\\<$\u001edD4j\u0010", (char) (C0421.m1523046D046D046D046D() ^ (-2116079855)), (char) (C0420.m1522046D046D() ^ 831682821)));
        this.f294042504250425 = logger;
        this.f296042504250425 = C0441.m1557040F040F040F040F("[YO]h`n0=2", (char) (C0419.m1520046D046D046D() ^ 402053437), (char) (C0418.m1516046D046D046D() ^ 1672317489), (char) (C0419.m1520046D046D046D() ^ 402053596));
        this.f2930425042504250425 = C0441.m1557040F040F040F040F("aR_^SXVFOI", (char) (C0421.m1523046D046D046D046D() ^ (-2116079823)), (char) (C0419.m1520046D046D046D() ^ 402053415), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)));
        this.f29704250425 = "";
    }

    /* JADX INFO: renamed from: Н041DН041D041DНН, reason: contains not printable characters */
    private final void m420041D041D041D(long j, String str, String str2) {
        InterfaceC0305 interfaceC0305Mo90804190419;
        C0002 c0002 = new C0002(str2, str, System.currentTimeMillis() - j);
        String str3 = C0441.m1559040F040F040F("(*7JX]QLO.^NaWBVbbfi[i\u0018l_i`\u001dcueov#xt&Tq\u0002zlzrz/", (char) (C0418.m1516046D046D046D() ^ 1672317652), (char) (C0420.m1522046D046D() ^ 831682818)) + c0002;
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("\u0005\u0011", (char) (C0418.m1516046D046D046D() ^ 1672317628), (char) (C0420.m1522046D046D() ^ 831682825)));
        if (mobileKeysApi.isInitialized()) {
            MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
            if (!(mobileKeys instanceof InterfaceC0180)) {
                mobileKeys = null;
            }
            InterfaceC0180 interfaceC0180 = (InterfaceC0180) mobileKeys;
            if (interfaceC0180 == null || (interfaceC0305Mo90804190419 = interfaceC0180.mo90804190419()) == null) {
                return;
            }
            interfaceC0305Mo90804190419.mo1160047104710471(c0002);
        }
    }

    @Override // p000.InterfaceC0053
    /* JADX INFO: renamed from: Н041D041DН041DНН, reason: contains not printable characters */
    public void mo421041D041D041D(String str, Intent intent) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("YCMUD", (char) (C0419.m1520046D046D046D() ^ 402053580), (char) (C0421.m1523046D046D046D046D() ^ (-2116079651)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(intent, C0441.m1559040F040F040F("~)cv\u001al", (char) (C0421.m1523046D046D046D046D() ^ (-2116079856)), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f295042504250425 = jCurrentTimeMillis;
        intent.putExtra(this.f296042504250425, jCurrentTimeMillis);
        String str2 = new SimpleDateFormat(C0441.m1557040F040F040F040F("wxyz0PQ3jk6QR9yz<\u0003\u0004?efghij", (char) (C0419.m1520046D046D046D() ^ 402053391), (char) (C0419.m1520046D046D046D() ^ 402053619), (char) (C0419.m1520046D046D046D() ^ 402053595))).format(new Date());
        Intrinsics.checkExpressionValueIsNotNull(str2, C0441.m1559040F040F040F("C\u001frW=shG\nhER\u0001\f\n\u0001Q;lf&{Lq쿫M'*:i\u007f#5#$l<kcvp\u001d{8\u001d>'7{^", (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)), (char) (402053587 ^ C0419.m1520046D046D046D())));
        this.f29704250425 = str2;
        intent.putExtra(this.f2930425042504250425, str2);
        m420041D041D041D(this.f295042504250425, str, this.f29704250425);
    }

    @Override // p000.InterfaceC0053
    /* JADX INFO: renamed from: Н041DНН041DНН, reason: contains not printable characters */
    public void mo422041D041D(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("8\",4#", (char) (C0418.m1516046D046D046D() ^ 1672317666), (char) (C0420.m1522046D046D() ^ 831682918), (char) (C0420.m1522046D046D() ^ 831682818)));
        m420041D041D041D(this.f295042504250425, str, this.f29704250425);
    }

    @Override // p000.InterfaceC0053
    /* JADX INFO: renamed from: НН041DН041DНН, reason: contains not printable characters */
    public void mo423041D041D(String str, Intent intent) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("ycmud", (char) (C0420.m1522046D046D() ^ 831682878), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        if (intent == null) {
            m420041D041D041D(this.f295042504250425, str, this.f29704250425);
            return;
        }
        String stringExtra = intent.getStringExtra(this.f2930425042504250425);
        if (stringExtra == null) {
            m420041D041D041D(intent.getLongExtra(this.f296042504250425, 0L), str, this.f29704250425);
            return;
        }
        long longExtra = intent.getLongExtra(this.f296042504250425, 0L);
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, C0441.m1559040F040F040F("\u001ba0'", (char) (C0421.m1523046D046D046D046D() ^ (-2116079744)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        m420041D041D041D(longExtra, str, stringExtra);
    }

    /* JADX INFO: renamed from: ННН041D041DНН, reason: contains not printable characters */
    public final Logger m424041D041D() {
        return this.f294042504250425;
    }
}
