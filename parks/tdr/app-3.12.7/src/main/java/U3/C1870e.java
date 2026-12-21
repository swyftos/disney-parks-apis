package U3;

import android.content.Context;
import com.disney.id.android.C2552p;
import com.disney.id.android.C2554s;
import com.disney.id.android.C2560y;
import com.disney.id.android.EnvironmentConfiguration;
import com.disney.id.android.InterfaceC2533b;
import com.disney.id.android.InterfaceC2537f;
import com.disney.id.android.InterfaceC2539h;
import com.disney.id.android.InterfaceC2542k;
import com.disney.id.android.InterfaceC2543l;
import com.disney.id.android.InterfaceC2549m;
import com.disney.id.android.InterfaceC2550n;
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
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: renamed from: U3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0017¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b1\u00102J3\u00107\u001a\u0002062\b\b\u0001\u00103\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\n2\b\b\u0001\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\rH\u0017¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010:\u001a\u000209H\u0017¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020@2\b\b\u0001\u00103\u001a\u00020-H\u0017¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bC\u0010/J\u0017\u0010E\u001a\u00020D2\u0006\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\bE\u0010FJ#\u0010I\u001a\u00020H2\b\b\u0001\u00103\u001a\u00020-2\b\b\u0001\u0010G\u001a\u00020DH\u0017¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020K2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020N2\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u0004H\u0017¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0017¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u00020VH\u0017¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0017¢\u0006\u0004\bZ\u0010[J\u000f\u0010]\u001a\u00020\\H\u0017¢\u0006\u0004\b]\u0010^J\u000f\u0010`\u001a\u00020_H\u0017¢\u0006\u0004\b`\u0010a¨\u0006b"}, d2 = {"LU3/e;", "", "<init>", "()V", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "Lcom/disney/id/android/h;", "f", "()Lcom/disney/id/android/h;", "Lcom/disney/id/android/f;", "e", "()Lcom/disney/id/android/f;", "LX3/a;", "s", "()LX3/a;", "Lcom/disney/id/android/Z;", "A", "()Lcom/disney/id/android/Z;", "Lcom/disney/id/android/k;", "l", "()Lcom/disney/id/android/k;", "appContext", "La4/n;", "D", "(Landroid/content/Context;)La4/n;", "configHandler", "La4/d;", "h", "(Landroid/content/Context;Lcom/disney/id/android/f;)La4/d;", "La4/m;", "B", "()La4/m;", "Lcom/disney/id/android/c0;", "C", "()Lcom/disney/id/android/c0;", "Lcom/disney/id/android/Y;", "z", "()Lcom/disney/id/android/Y;", "Lcom/disney/id/android/X;", "y", "()Lcom/disney/id/android/X;", "Lcom/disney/id/android/V;", "w", "()Lcom/disney/id/android/V;", "Lqb/z;", "i", "(Landroid/content/Context;)Lqb/z;", "", "k", "(Lcom/disney/id/android/f;)Ljava/lang/String;", "okHttpClient", "baseUrl", "logger", "Lcom/disney/id/android/services/GCService;", "j", "(Lqb/z;Lcom/disney/id/android/f;Ljava/lang/String;LX3/a;)Lcom/disney/id/android/services/GCService;", "LW3/c;", "exposedStorage", "c", "(Landroid/content/Context;LW3/c;)Lqb/z;", "LS3/a;", "b", "()LS3/a;", "Lcom/disney/id/android/services/BundlerService;", "d", "(Lqb/z;)Lcom/disney/id/android/services/BundlerService;", "p", "Lqb/v;", "r", "(Lcom/disney/id/android/f;)Lqb/v;", "httpUrl", "Lcom/disney/id/android/services/LogGoService;", "q", "(Lqb/z;Lqb/v;)Lcom/disney/id/android/services/LogGoService;", "Lcom/disney/id/android/lightbox/r;", "v", "(Landroid/content/Context;)Lcom/disney/id/android/lightbox/r;", "LW3/d;", "o", "(Landroid/content/Context;)LW3/d;", "u", "(Landroid/content/Context;)LW3/c;", "Lcom/disney/id/android/n;", "t", "()Lcom/disney/id/android/n;", "Lcom/disney/id/android/W;", "x", "()Lcom/disney/id/android/W;", "Lcom/disney/id/android/b;", "a", "()Lcom/disney/id/android/b;", "Lcom/disney/id/android/m;", "n", "()Lcom/disney/id/android/m;", "Lcom/disney/id/android/l;", "m", "()Lcom/disney/id/android/l;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public class C1870e {
    public Z A() {
        return new a0();
    }

    public p005a4.m B() {
        return new p005a4.e();
    }

    public c0 C() {
        return new OneIDSession();
    }

    public p005a4.n D(Context appContext) {
        C4448t.f(appContext, "appContext");
        return new p005a4.j(appContext);
    }

    public InterfaceC2533b a() {
        return new C2554s();
    }

    public S3.a b() {
        return new S3.c();
    }

    public p221qb.z c(Context appContext, W3.c exposedStorage) {
        C4448t.f(appContext, "appContext");
        C4448t.f(exposedStorage, "exposedStorage");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.d(5L, timeUnit).I(30L, timeUnit).a(new Z3.k()).a(new Z3.i());
        Db.a aVar2 = new Db.a();
        aVar2.e(Db.a.EnumC0028a.NONE);
        p221qb.z zVarC = aVar.a(aVar2).c();
        C4448t.e(zVarC, "builder.addInterceptor(logInterceptor).build()");
        return zVarC;
    }

    public BundlerService d(p221qb.z okHttpClient) {
        C4448t.f(okHttpClient, "okHttpClient");
        Object objCreate = new Retrofit.Builder().baseUrl("http://127.0.0.1").client(okHttpClient).addConverterFactory(GsonConverterFactory.create()).build().create(BundlerService.class);
        C4448t.e(objCreate, "Builder()\n            .b…ndlerService::class.java)");
        return (BundlerService) objCreate;
    }

    public InterfaceC2537f e() {
        return C2552p.INSTANCE.c();
    }

    public InterfaceC2539h f() {
        return new C2560y();
    }

    public Context g() {
        return C2552p.INSTANCE.a();
    }

    public p005a4.d h(Context appContext, InterfaceC2537f configHandler) {
        C4448t.f(appContext, "appContext");
        C4448t.f(configHandler, "configHandler");
        return new p005a4.h(appContext);
    }

    public p221qb.z i(Context appContext) {
        C4448t.f(appContext, "appContext");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qb.z.a aVarA = aVar.d(5L, timeUnit).I(30L, timeUnit).a(new Z3.a(appContext)).a(new Z3.g()).a(new Z3.i()).a(new Z3.k());
        Db.a aVar2 = new Db.a();
        aVar2.e(Db.a.EnumC0028a.NONE);
        p221qb.z zVarC = aVarA.a(aVar2).c();
        C4448t.e(zVarC, "builder.addInterceptor(logInterceptor).build()");
        return zVarC;
    }

    public GCService j(p221qb.z okHttpClient, InterfaceC2537f configHandler, String baseUrl, X3.a logger) {
        C4448t.f(okHttpClient, "okHttpClient");
        C4448t.f(configHandler, "configHandler");
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(logger, "logger");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClient).addCallAdapterFactory(new Z3.f(logger)).addConverterFactory(GsonConverterFactory.create(p019b4.b.Companion.b(p019b4.b.INSTANCE, false, false, 3, null))).build().create(GCService.class);
        C4448t.e(objCreate, "Builder()\n            .b…te(GCService::class.java)");
        return (GCService) objCreate;
    }

    public String k(InterfaceC2537f configHandler) {
        C4448t.f(configHandler, "configHandler");
        EnvironmentConfiguration environmentConfigurationA = EnvironmentConfiguration.INSTANCE.a(configHandler.get().getEnvironment());
        return environmentConfigurationA.getGuestControllerURL() + configHandler.get().getClientId() + "-" + environmentConfigurationA.getClientIDEnvKey() + "/";
    }

    public InterfaceC2542k l() {
        return new com.disney.id.android.A();
    }

    public InterfaceC2543l m() {
        return new com.disney.id.android.C();
    }

    public InterfaceC2549m n() {
        return new com.disney.id.android.D();
    }

    public W3.d o(Context appContext) {
        C4448t.f(appContext, "appContext");
        return new W3.f(appContext);
    }

    public p221qb.z p(Context appContext) {
        C4448t.f(appContext, "appContext");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qb.z.a aVarA = aVar.d(5L, timeUnit).I(30L, timeUnit).a(new Z3.k());
        Db.a aVar2 = new Db.a();
        aVar2.e(Db.a.EnumC0028a.NONE);
        p221qb.z zVarC = aVarA.a(aVar2).c();
        C4448t.e(zVarC, "builder.addInterceptor(logInterceptor).build()");
        return zVarC;
    }

    public LogGoService q(p221qb.z okHttpClient, p221qb.v httpUrl) {
        C4448t.f(okHttpClient, "okHttpClient");
        C4448t.f(httpUrl, "httpUrl");
        Object objCreate = new Retrofit.Builder().baseUrl(httpUrl).client(okHttpClient).build().create(LogGoService.class);
        C4448t.e(objCreate, "Builder()\n            .b…LogGoService::class.java)");
        return (LogGoService) objCreate;
    }

    public p221qb.v r(InterfaceC2537f configHandler) {
        C4448t.f(configHandler, "configHandler");
        p221qb.v vVarH = p221qb.v.h(EnvironmentConfiguration.INSTANCE.a(configHandler.get().getEnvironment()).getLogGoURL());
        C4448t.e(vVarH, "get(env.logGoURL)");
        return vVarH;
    }

    public X3.a s() {
        return new X3.b();
    }

    public InterfaceC2550n t() {
        return new com.disney.id.android.F();
    }

    public W3.c u(Context appContext) {
        C4448t.f(appContext, "appContext");
        return new W3.e(appContext);
    }

    public com.disney.id.android.lightbox.r v(Context appContext) {
        C4448t.f(appContext, "appContext");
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
