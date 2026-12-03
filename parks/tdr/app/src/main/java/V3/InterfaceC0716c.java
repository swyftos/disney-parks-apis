package V3;

import com.disney.id.android.C1119d;
import com.disney.id.android.C1136p;
import com.disney.id.android.C1138s;
import com.disney.id.android.C1144y;
import com.disney.id.android.InterfaceC1121f;
import com.disney.id.android.J;
import com.disney.id.android.M;
import com.disney.id.android.OneIDSession;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.PeriodicSCALPBundlerWorker;
import com.disney.id.android.a0;
import com.disney.id.android.lightbox.C1130c;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.lightbox.LightboxConfig;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.lightbox.WebViewBridgeV4;
import kotlin.Metadata;

/* JADX INFO: renamed from: V3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\ba\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H&¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203H&¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u000207H&¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;H&¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?H&¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00042\u0006\u0010@\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00042\u0006\u0010@\u001a\u00020FH&¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020IH&¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010M\u001a\u00020LH&¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020PH&¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020TH&¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020XH&¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\\H&¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020\u00042\u0006\u0010a\u001a\u00020`H&¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\u00042\u0006\u0010e\u001a\u00020dH&¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\u00042\u0006\u0010i\u001a\u00020hH&¢\u0006\u0004\bj\u0010kJ\u0017\u0010n\u001a\u00020\u00042\u0006\u0010m\u001a\u00020lH&¢\u0006\u0004\bn\u0010oJ\u0017\u0010r\u001a\u00020\u00042\u0006\u0010q\u001a\u00020pH&¢\u0006\u0004\br\u0010sJ\u0017\u0010v\u001a\u00020\u00042\u0006\u0010u\u001a\u00020tH&¢\u0006\u0004\bv\u0010wJ\u0017\u0010z\u001a\u00020\u00042\u0006\u0010y\u001a\u00020xH&¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\u00042\u0006\u0010}\u001a\u00020|H&¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0082\u0001\u001a\u00020\u00042\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H&¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0086\u0001\u001a\u00020\u00042\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u0088\u0001"}, d2 = {"LV3/c;", "", "Lcom/disney/id/android/y;", "conn", "Lza/G;", "A", "(Lcom/disney/id/android/y;)V", "Lcom/disney/id/android/d;", "config", "l", "(Lcom/disney/id/android/d;)V", "Lcom/disney/id/android/f;", "configHandler", "D", "(Lcom/disney/id/android/f;)V", "Lcom/disney/id/android/p;", "oneID", "p", "(Lcom/disney/id/android/p;)V", "Lcom/disney/id/android/OneIDSession;", "session", "o", "(Lcom/disney/id/android/OneIDSession;)V", "Lb4/j;", "tracker", "n", "(Lb4/j;)V", "Lcom/disney/id/android/M;", "scalpController", "z", "(Lcom/disney/id/android/M;)V", "Lcom/disney/id/android/OptionalConfigs;", "oc", "t", "(Lcom/disney/id/android/OptionalConfigs;)V", "Lb4/h;", "eventQueue", "G", "(Lb4/h;)V", "Lb4/a;", "cetq", "a", "(Lb4/a;)V", "Lb4/e;", "logGo", "F", "(Lb4/e;)V", "Lcom/disney/id/android/lightbox/p;", "wv", "s", "(Lcom/disney/id/android/lightbox/p;)V", "Lcom/disney/id/android/lightbox/r;", "wvf", "j", "(Lcom/disney/id/android/lightbox/r;)V", "LX3/f;", "ols", "b", "(LX3/f;)V", "LX3/e;", "osp", "H", "(LX3/e;)V", "Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "bridge", "i", "(Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;)V", "Lcom/disney/id/android/lightbox/C;", "h", "(Lcom/disney/id/android/lightbox/C;)V", "Lcom/disney/id/android/lightbox/WebViewBridgeV4;", "u", "(Lcom/disney/id/android/lightbox/WebViewBridgeV4;)V", "Lcom/disney/id/android/lightbox/LightboxConfig;", "g", "(Lcom/disney/id/android/lightbox/LightboxConfig;)V", "Lcom/disney/id/android/lightbox/LightboxActivity;", "lba", "w", "(Lcom/disney/id/android/lightbox/LightboxActivity;)V", "Lcom/disney/id/android/lightbox/c;", "bpd", "k", "(Lcom/disney/id/android/lightbox/c;)V", "LT3/c;", "bundler", "E", "(LT3/c;)V", "LU3/b;", "basicCrypto", "e", "(LU3/b;)V", "LX3/a;", "encryptedSharedPreferences", "f", "(LX3/a;)V", "Lcom/disney/id/android/PeriodicSCALPBundlerWorker;", "periodicWorker", "r", "(Lcom/disney/id/android/PeriodicSCALPBundlerWorker;)V", "La4/a;", "ai", "B", "(La4/a;)V", "La4/i;", "ri", "d", "(La4/i;)V", "Lcom/disney/id/android/a0;", "swidController", "v", "(Lcom/disney/id/android/a0;)V", "Lcom/disney/id/android/F;", "migrationHandler", "y", "(Lcom/disney/id/android/F;)V", "Lcom/disney/id/android/H;", "recoveryContext", "m", "(Lcom/disney/id/android/H;)V", "La4/g;", "guestControllerResponseInterceptor", "C", "(La4/g;)V", "Lcom/disney/id/android/s;", "biometricSupport", "q", "(Lcom/disney/id/android/s;)V", "Lcom/disney/id/android/J;", "scalpBundle", "x", "(Lcom/disney/id/android/J;)V", "LZ3/a;", "siteConfigAndL10nProvider", "c", "(LZ3/a;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface InterfaceC0716c {
    void A(C1144y conn);

    void B(a4.a ai);

    void C(a4.g guestControllerResponseInterceptor);

    void D(InterfaceC1121f configHandler);

    void E(Xa.c bundler);

    void F(b4.e logGo);

    void G(b4.h eventQueue);

    void H(X3.e osp);

    void a(b4.a cetq);

    void b(X3.f ols);

    void c(Z3.a siteConfigAndL10nProvider);

    void d(a4.i ri);

    void e(U3.b basicCrypto);

    void f(X3.a encryptedSharedPreferences);

    void g(LightboxConfig config);

    void h(com.disney.id.android.lightbox.C bridge);

    void i(WebToNativeBridgeBase bridge);

    void j(com.disney.id.android.lightbox.r wvf);

    void k(C1130c bpd);

    void l(C1119d config);

    void m(com.disney.id.android.H recoveryContext);

    void n(b4.j tracker);

    void o(OneIDSession session);

    void p(C1136p oneID);

    void q(C1138s biometricSupport);

    void r(PeriodicSCALPBundlerWorker periodicWorker);

    void s(com.disney.id.android.lightbox.p wv);

    void t(OptionalConfigs oc);

    void u(WebViewBridgeV4 bridge);

    void v(a0 swidController);

    void w(LightboxActivity lba);

    void x(J scalpBundle);

    void y(com.disney.id.android.F migrationHandler);

    void z(M scalpController);
}
