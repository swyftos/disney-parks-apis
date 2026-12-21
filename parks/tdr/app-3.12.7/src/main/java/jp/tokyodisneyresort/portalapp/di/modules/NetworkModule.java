package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import io.realm.AbstractC3465c0;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.domain.apis.typeadapters.DateSerializer;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: NetworkModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\nJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\nJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\nJ'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u0016J\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\nJ'\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\"\u0010\u000fJ'\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010\u000f¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/NetworkModule;", "", "<init>", "()V", "Lm6/e;", "gson", "Landroid/content/Context;", "context", "Lretrofit2/Retrofit;", "p", "(Lm6/e;Landroid/content/Context;)Lretrofit2/Retrofit;", "o", "LY7/e;", "loginLogic", "h", "(Lm6/e;LY7/e;Landroid/content/Context;)Lretrofit2/Retrofit;", "f", "g", "m", "i", "a", "n", "(Landroid/content/Context;)Lretrofit2/Retrofit;", "t", "l", "()Lm6/e;", "q", "s", "j", "(Landroid/content/Context;Lm6/e;LY7/e;)Lretrofit2/Retrofit;", "r", "k", "(Landroid/content/Context;Lm6/e;)Lretrofit2/Retrofit;", "d", "e", "c", "(Lm6/e;Landroid/content/Context;LY7/e;)Lretrofit2/Retrofit;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NetworkModule f37943a = new NetworkModule();

    /* JADX INFO: compiled from: NetworkModule.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/di/modules/NetworkModule$a", "Lm6/a;", "Lm6/b;", "f", "", "a", "(Lm6/b;)Z", "Ljava/lang/Class;", "clazz", "b", "(Ljava/lang/Class;)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements p165m6.a {
        a() {
        }

        @Override // p165m6.a
        public boolean a(p165m6.b f10) {
            C4448t.f(f10, "f");
            return C4448t.a(f10.b(), AbstractC3465c0.class);
        }

        @Override // p165m6.a
        public boolean b(Class<?> clazz) {
            C4448t.f(clazz, "clazz");
            return false;
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;"}, k = 3, mv = {2, 1, 0})
    public static final class b implements p221qb.w {
        @Override // p221qb.w
        public final p221qb.D a(qb.w.a chain) {
            C4448t.f(chain, "chain");
            return chain.b(chain.request().h().a("Cookie", p230r7.g.f51057a.V()).b());
        }
    }

    /* JADX INFO: compiled from: NetworkModule.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/di/modules/NetworkModule$c", "Lm6/a;", "Lm6/b;", "f", "", "a", "(Lm6/b;)Z", "Ljava/lang/Class;", "clazz", "b", "(Ljava/lang/Class;)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements p165m6.a {
        c() {
        }

        @Override // p165m6.a
        public boolean a(p165m6.b f10) {
            C4448t.f(f10, "f");
            return C4448t.a(f10.b(), AbstractC3465c0.class);
        }

        @Override // p165m6.a
        public boolean b(Class<?> clazz) {
            C4448t.f(clazz, "clazz");
            return false;
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;"}, k = 3, mv = {2, 1, 0})
    public static final class d implements p221qb.w {
        @Override // p221qb.w
        public final p221qb.D a(qb.w.a chain) {
            C4448t.f(chain, "chain");
            return chain.b(chain.request().h().a("Accept", "application/json").a("Content-Type", "application/json; charset=utf-8").b());
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;"}, k = 3, mv = {2, 1, 0})
    public static final class e implements p221qb.w {
        @Override // p221qb.w
        public final p221qb.D a(qb.w.a chain) {
            C4448t.f(chain, "chain");
            return chain.b(chain.request().h().a("Cookie", p230r7.g.f51057a.V()).b());
        }
    }

    private NetworkModule() {
    }

    public final Retrofit a(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.p(context)).a(new B7.f(context)).a(new B7.a()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Retrofit b(p165m6.e gson, Y7.e loginLogic, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(context, "context");
        Db.a aVar = new Db.a(new B7.o(null, 1, 0 == true ? 1 : 0));
        qb.z.a aVar2 = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        p221qb.z zVarC = aVar2.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.b()).a(new B7.g(context)).a(new B7.d()).a(aVar).c();
        aVar.c(Db.a.EnumC0028a.NONE);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(zVarC).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new E7.b()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit c(p165m6.e gson, Context context, Y7.e loginLogic) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        C4448t.f(loginLogic, "loginLogic");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.l()).a(new B7.p(context)).a(new B7.e(context)).a(new B7.b()).a(new B7.g(context)).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit d(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.a()).a(new B7.g(context)).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit e(p165m6.e gson, Y7.e loginLogic, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.b()).a(new B7.g(context)).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new E7.b()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit f(p165m6.e gson, Y7.e loginLogic, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.b()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new E7.b()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit g(p165m6.e gson, Y7.e loginLogic, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.c(loginLogic)).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit h(p165m6.e gson, Y7.e loginLogic, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.b()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new E7.b()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit i(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.p(context)).a(new B7.h(context)).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit j(Context context, p165m6.e gson, Y7.e loginLogic) {
        C4448t.f(context, "context");
        C4448t.f(gson, "gson");
        C4448t.f(loginLogic, "loginLogic");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).b(new p321y7.a(loginLogic)).a(new B7.m(context)).a(new B7.j()).a(new B7.p(context)).a(new B7.e(context)).a(new B7.b()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit k(Context context, p165m6.e gson) {
        C4448t.f(context, "context");
        C4448t.f(gson, "gson");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.j()).a(new B7.p(context)).a(new B7.e(context)).a(new B7.a()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final p165m6.e l() {
        p165m6.e eVarB = new p165m6.f().g(new a()).d(new TypeToken<io.realm.W<RealmInt>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideGson$2
        }.getType(), new E7.c()).d(Date.class, new DateSerializer(null, 1, null)).d(new TypeToken<io.realm.W<RealmString>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideGson$3
        }.getType(), new E7.e()).d(new TypeToken<io.realm.W<RealmLong>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideGson$4
        }.getType(), new E7.d()).b();
        C4448t.e(eVarB, "create(...)");
        return eVarB;
    }

    public final Retrofit m(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.l()).a(new B7.p(context)).a(new B7.e(context)).a(new B7.a()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit n(Context context) {
        C4448t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new B7.m(context)).a(new B7.p(context)).a(new b());
        Db.a aVar = new Db.a(null, 1, null);
        aVar.c(Db.a.EnumC0028a.NONE);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://contents-portal.tokyodisneyresort.jp/").client(aVarA.a(aVar).c()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit o(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit p(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).J(60L, timeUnit).a(new B7.m(context)).a(new B7.p(context)).a(new B7.e(context)).a(new B7.a()).a(new B7.d()).a(C3847u3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final p165m6.e q() {
        p165m6.e eVarB = new p165m6.f().g(new c()).d(new TypeToken<io.realm.W<RealmInt>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideSerializeDateToTimeGson$2
        }.getType(), new E7.c()).d(Date.class, new DateSerializer(DateSerializer.INSTANCE.a())).d(new TypeToken<io.realm.W<RealmString>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideSerializeDateToTimeGson$3
        }.getType(), new E7.e()).d(new TypeToken<io.realm.W<RealmLong>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideSerializeDateToTimeGson$4
        }.getType(), new E7.d()).b();
        C4448t.e(eVarB, "create(...)");
        return eVarB;
    }

    public final Retrofit r(Context context) {
        C4448t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new B7.m(context)).a(new B7.p(context)).a(new B7.d());
        Db.a aVar = new Db.a(null, 1, null);
        aVar.c(Db.a.EnumC0028a.NONE);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVarA.a(aVar).c()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit s(p165m6.e gson, Context context) {
        C4448t.f(gson, "gson");
        C4448t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new B7.m(context)).a(new B7.p(context)).a(new B7.d()).a(new F7.c()).a(new d());
        Db.a aVar = new Db.a(null, 1, null);
        aVar.c(Db.a.EnumC0028a.NONE);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api3.veritrans.co.jp/").client(aVarA.a(aVar).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit t(Context context) {
        C4448t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new B7.m(context)).a(new B7.l()).a(new B7.p(context)).a(new B7.d()).a(new e());
        Db.a aVar = new Db.a(null, 1, null);
        aVar.c(Db.a.EnumC0028a.NONE);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://contents-portal.tokyodisneyresort.jp/").client(aVarA.a(aVar).c()).build();
        C4448t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
