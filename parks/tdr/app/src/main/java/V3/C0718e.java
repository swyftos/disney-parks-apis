package V3;

import android.content.Context;
import com.disney.id.android.C1136p;
import com.disney.id.android.C1138s;
import com.disney.id.android.C1144y;
import com.disney.id.android.EnvironmentConfiguration;
import com.disney.id.android.InterfaceC1117b;
import com.disney.id.android.InterfaceC1121f;
import com.disney.id.android.InterfaceC1123h;
import com.disney.id.android.InterfaceC1126k;
import com.disney.id.android.InterfaceC1127l;
import com.disney.id.android.InterfaceC1133m;
import com.disney.id.android.InterfaceC1134n;
import com.disney.id.android.J;
import com.disney.id.android.L;
import com.disney.id.android.M;
import com.disney.id.android.OneIDSession;
import com.disney.id.android.V;
import com.disney.id.android.W;
import com.disney.id.android.X;
import com.disney.id.android.Y;
import com.disney.id.android.Z;
import com.disney.id.android.a0;
import com.disney.id.android.c0;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.services.GCService;
import com.disney.id.android.services.LogGoService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: renamed from: V3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0017¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b1\u00102J3\u00107\u001a\u0002062\b\b\u0001\u00103\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\n2\b\b\u0001\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\rH\u0017¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010:\u001a\u000209H\u0017¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020@2\b\b\u0001\u00103\u001a\u00020-H\u0017¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bC\u0010/J\u0017\u0010E\u001a\u00020D2\u0006\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\bE\u0010FJ#\u0010I\u001a\u00020H2\b\b\u0001\u00103\u001a\u00020-2\b\b\u0001\u0010G\u001a\u00020DH\u0017¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020K2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020N2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0017¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u00020VH\u0017¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0017¢\u0006\u0004\bZ\u0010[J\u000f\u0010]\u001a\u00020\\H\u0017¢\u0006\u0004\b]\u0010^J\u000f\u0010`\u001a\u00020_H\u0017¢\u0006\u0004\b`\u0010a¨\u0006b"}, d2 = {"LV3/e;", "", "<init>", "()V", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "Lcom/disney/id/android/h;", "f", "()Lcom/disney/id/android/h;", "Lcom/disney/id/android/f;", "e", "()Lcom/disney/id/android/f;", "LY3/a;", "s", "()LY3/a;", "Lcom/disney/id/android/Z;", "A", "()Lcom/disney/id/android/Z;", "Lcom/disney/id/android/k;", "l", "()Lcom/disney/id/android/k;", "appContext", "Lb4/n;", "D", "(Landroid/content/Context;)Lb4/n;", "configHandler", "Lb4/d;", "h", "(Landroid/content/Context;Lcom/disney/id/android/f;)Lb4/d;", "Lb4/m;", "B", "()Lb4/m;", "Lcom/disney/id/android/c0;", "C", "()Lcom/disney/id/android/c0;", "Lcom/disney/id/android/Y;", "z", "()Lcom/disney/id/android/Y;", "Lcom/disney/id/android/X;", "y", "()Lcom/disney/id/android/X;", "Lcom/disney/id/android/V;", "w", "()Lcom/disney/id/android/V;", "Lqb/z;", "i", "(Landroid/content/Context;)Lqb/z;", "", "k", "(Lcom/disney/id/android/f;)Ljava/lang/String;", "okHttpClient", "baseUrl", "logger", "Lcom/disney/id/android/services/GCService;", "j", "(Lqb/z;Lcom/disney/id/android/f;Ljava/lang/String;LY3/a;)Lcom/disney/id/android/services/GCService;", "LX3/c;", "exposedStorage", "c", "(Landroid/content/Context;LX3/c;)Lqb/z;", "LT3/a;", "b", "()LT3/a;", "Lcom/disney/id/android/services/BundlerService;", "d", "(Lqb/z;)Lcom/disney/id/android/services/BundlerService;", "p", "Lqb/v;", "r", "(Lcom/disney/id/android/f;)Lqb/v;", "httpUrl", "Lcom/disney/id/android/services/LogGoService;", "q", "(Lqb/z;Lqb/v;)Lcom/disney/id/android/services/LogGoService;", "Lcom/disney/id/android/lightbox/r;", "v", "(Landroid/content/Context;)Lcom/disney/id/android/lightbox/r;", "LX3/d;", "o", "(Landroid/content/Context;)LX3/d;", "u", "(Landroid/content/Context;)LX3/c;", "Lcom/disney/id/android/n;", "t", "()Lcom/disney/id/android/n;", "Lcom/disney/id/android/W;", "x", "()Lcom/disney/id/android/W;", "Lcom/disney/id/android/b;", "a", "()Lcom/disney/id/android/b;", "Lcom/disney/id/android/m;", "n", "()Lcom/disney/id/android/m;", "Lcom/disney/id/android/l;", "m", "()Lcom/disney/id/android/l;", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public class C0718e {
    public Z A() {
        return new a0();
    }

    public b4.m B() {
        return new b4.e();
    }

    public c0 C() {
        return new OneIDSession();
    }

    public b4.n D(Context appContext) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        return new b4.j(appContext);
    }

    public InterfaceC1117b a() {
        return new C1138s();
    }

    public Xa.a b() {
        return new Xa.c();
    }

    public qb.z c(Context appContext, X3.c exposedStorage) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        kotlin.jvm.internal.t.f(exposedStorage, "exposedStorage");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.d(5L, timeUnit).I(30L, timeUnit).a(new a4.k()).a(new a4.i());
        Db.a aVar2 = new Db.a();
        aVar2.e(Db.a.a.a);
        qb.z zVarC = aVar.a(aVar2).c();
        kotlin.jvm.internal.t.e(zVarC, "builder.addInterceptor(logInterceptor).build()");
        return zVarC;
    }

    public BundlerService d(qb.z okHttpClient) {
        kotlin.jvm.internal.t.f(okHttpClient, "okHttpClient");
        Object objCreate = new Retrofit.Builder().baseUrl("http://127.0.0.1").client(okHttpClient).addConverterFactory(GsonConverterFactory.create()).build().create(BundlerService.class);
        kotlin.jvm.internal.t.e(objCreate, "Builder()\n            .b…ndlerService::class.java)");
        return (BundlerService) objCreate;
    }

    public InterfaceC1121f e() {
        return C1136p.INSTANCE.c();
    }

    public InterfaceC1123h f() {
        return new C1144y();
    }

    public Context g() {
        return C1136p.INSTANCE.a();
    }

    public b4.d h(Context appContext, InterfaceC1121f configHandler) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        kotlin.jvm.internal.t.f(configHandler, "configHandler");
        return new b4.h(appContext);
    }

    public qb.z i(Context appContext) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qb.z.a aVarA = aVar.d(5L, timeUnit).I(30L, timeUnit).a(new a4.a(appContext)).a(new a4.g()).a(new a4.i()).a(new a4.k());
        Db.a aVar2 = new Db.a();
        aVar2.e(Db.a.a.a);
        qb.z zVarC = aVarA.a(aVar2).c();
        kotlin.jvm.internal.t.e(zVarC, "builder.addInterceptor(logInterceptor).build()");
        return zVarC;
    }

    public GCService j(qb.z okHttpClient, InterfaceC1121f configHandler, String baseUrl, Y3.a logger) {
        kotlin.jvm.internal.t.f(okHttpClient, "okHttpClient");
        kotlin.jvm.internal.t.f(configHandler, "configHandler");
        kotlin.jvm.internal.t.f(baseUrl, "baseUrl");
        kotlin.jvm.internal.t.f(logger, "logger");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new a4.f(logger)).addConverterFactory(GsonConverterFactory.create(c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null))).build().create(GCService.class);
        kotlin.jvm.internal.t.e(objCreate, "Builder()\n            .b…te(GCService::class.java)");
        return (GCService) objCreate;
    }

    public String k(InterfaceC1121f configHandler) {
        kotlin.jvm.internal.t.f(configHandler, "configHandler");
        EnvironmentConfiguration environmentConfigurationA = EnvironmentConfiguration.INSTANCE.a(configHandler.get().getEnvironment());
        return environmentConfigurationA.getGuestControllerURL() + configHandler.get().getClientId() + "-" + environmentConfigurationA.getClientIDEnvKey() + "/";
    }

    public InterfaceC1126k l() {
        return new com.disney.id.android.A();
    }

    public InterfaceC1127l m() {
        return new com.disney.id.android.C();
    }

    public InterfaceC1133m n() {
        return new com.disney.id.android.D();
    }

    public X3.d o(Context appContext) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        return new X3.f(appContext);
    }

    public qb.z p(Context appContext) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qb.z.a aVarA = aVar.d(5L, timeUnit).I(30L, timeUnit).a(new a4.k());
        Db.a aVar2 = new Db.a();
        aVar2.e(Db.a.a.a);
        qb.z zVarC = aVarA.a(aVar2).c();
        kotlin.jvm.internal.t.e(zVarC, "builder.addInterceptor(logInterceptor).build()");
        return zVarC;
    }

    public LogGoService q(qb.z okHttpClient, qb.v httpUrl) {
        kotlin.jvm.internal.t.f(okHttpClient, "okHttpClient");
        kotlin.jvm.internal.t.f(httpUrl, "httpUrl");
        Object objCreate = new Retrofit.Builder().baseUrl(httpUrl).client(okHttpClient).build().create(LogGoService.class);
        kotlin.jvm.internal.t.e(objCreate, "Builder()\n            .b…LogGoService::class.java)");
        return (LogGoService) objCreate;
    }

    public qb.v r(InterfaceC1121f configHandler) {
        kotlin.jvm.internal.t.f(configHandler, "configHandler");
        qb.v vVarH = qb.v.h(EnvironmentConfiguration.INSTANCE.a(configHandler.get().getEnvironment()).getLogGoURL());
        kotlin.jvm.internal.t.e(vVarH, "get(env.logGoURL)");
        return vVarH;
    }

    public Y3.a s() {
        return new Y3.b();
    }

    public InterfaceC1134n t() {
        return new com.disney.id.android.F();
    }

    public X3.c u(Context appContext) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        return new X3.e(appContext);
    }

    public com.disney.id.android.lightbox.r v(Context appContext) {
        kotlin.jvm.internal.t.f(appContext, "appContext");
        return new com.disney.id.android.lightbox.r(appContext);
    }

    public V w() {
        return new com.disney.id.android.H();
    }

    public W x() {
        return new J();
    }

    public X y() {
        return new L();
    }

    public Y z() {
        return new M();
    }
}
