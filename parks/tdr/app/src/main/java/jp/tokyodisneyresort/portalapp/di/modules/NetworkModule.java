package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import io.realm.AbstractC1490c0;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.domain.apis.typeadapters.DateSerializer;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmInt;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmLong;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: NetworkModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\nJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\nJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\nJ'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u0016J\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\nJ'\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\"\u0010\u000fJ'\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010\u000f¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/NetworkModule;", "", "<init>", "()V", "Lq6/e;", "gson", "Landroid/content/Context;", "context", "Lretrofit2/Retrofit;", "p", "(Lq6/e;Landroid/content/Context;)Lretrofit2/Retrofit;", "o", "LZ7/e;", "loginLogic", "h", "(Lq6/e;LZ7/e;Landroid/content/Context;)Lretrofit2/Retrofit;", "f", "g", "m", "i", "a", "n", "(Landroid/content/Context;)Lretrofit2/Retrofit;", "t", "l", "()Lq6/e;", "q", "s", "j", "(Landroid/content/Context;Lq6/e;LZ7/e;)Lretrofit2/Retrofit;", "r", "k", "(Landroid/content/Context;Lq6/e;)Lretrofit2/Retrofit;", "d", "e", "c", "(Lq6/e;Landroid/content/Context;LZ7/e;)Lretrofit2/Retrofit;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkModule {
    public static final NetworkModule a = new NetworkModule();

    /* JADX INFO: compiled from: NetworkModule.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/di/modules/NetworkModule$a", "Lq6/a;", "Lq6/b;", "f", "", "a", "(Lq6/b;)Z", "Ljava/lang/Class;", "clazz", "b", "(Ljava/lang/Class;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements p047q6.a {
        a() {
        }

        @Override // p047q6.a
        public boolean a(p047q6.b f) {
            kotlin.jvm.internal.t.f(f, "f");
            return kotlin.jvm.internal.t.a(f.b(), AbstractC1490c0.class);
        }

        @Override // p047q6.a
        public boolean b(Class<?> clazz) {
            kotlin.jvm.internal.t.f(clazz, "clazz");
            return false;
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;"}, k = 3, mv = {2, 1, 0})
    public static final class b implements qb.w {
        public final qb.D a(qb.w.a aVar) {
            kotlin.jvm.internal.t.f(aVar, "chain");
            return aVar.b(aVar.request().h().a("Cookie", p065v7.f.a.V()).b());
        }
    }

    /* JADX INFO: compiled from: NetworkModule.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/di/modules/NetworkModule$c", "Lq6/a;", "Lq6/b;", "f", "", "a", "(Lq6/b;)Z", "Ljava/lang/Class;", "clazz", "b", "(Ljava/lang/Class;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements p047q6.a {
        c() {
        }

        @Override // p047q6.a
        public boolean a(p047q6.b f) {
            kotlin.jvm.internal.t.f(f, "f");
            return kotlin.jvm.internal.t.a(f.b(), AbstractC1490c0.class);
        }

        @Override // p047q6.a
        public boolean b(Class<?> clazz) {
            kotlin.jvm.internal.t.f(clazz, "clazz");
            return false;
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;"}, k = 3, mv = {2, 1, 0})
    public static final class d implements qb.w {
        public final qb.D a(qb.w.a aVar) {
            kotlin.jvm.internal.t.f(aVar, "chain");
            return aVar.b(aVar.request().h().a("Accept", "application/json").a("Content-Type", "application/json; charset=utf-8").b());
        }
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;"}, k = 3, mv = {2, 1, 0})
    public static final class e implements qb.w {
        public final qb.D a(qb.w.a aVar) {
            kotlin.jvm.internal.t.f(aVar, "chain");
            return aVar.b(aVar.request().h().a("Cookie", p065v7.f.a.V()).b());
        }
    }

    private NetworkModule() {
    }

    public final Retrofit a(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.p(context)).a(new E7.f(context)).a(new E7.a()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit b(p047q6.e gson, Z7.e loginLogic, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        kotlin.jvm.internal.t.f(context, "context");
        String str = null;
        Db.a aVar = new Db.a(new E7.o(str, 1, str));
        qb.z.a aVar2 = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qb.z zVarC = aVar2.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.b()).a(new E7.g(context)).a(new E7.d()).a(aVar).c();
        aVar.c(Db.a.a.a);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(zVarC).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new H7.b()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit c(p047q6.e gson, Context context, Z7.e loginLogic) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.l()).a(new E7.p(context)).a(new E7.e(context)).a(new E7.b()).a(new E7.g(context)).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit d(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.a()).a(new E7.g(context)).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit e(p047q6.e gson, Z7.e loginLogic, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.b()).a(new E7.g(context)).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new H7.b()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit f(p047q6.e gson, Z7.e loginLogic, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.b()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new H7.b()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit g(p047q6.e gson, Z7.e loginLogic, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.c(loginLogic)).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit h(p047q6.e gson, Z7.e loginLogic, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.b()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).addConverterFactory(new H7.b()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit i(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.p(context)).a(new E7.h(context)).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit j(Context context, p047q6.e gson, Z7.e loginLogic) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).b(new Za.a(loginLogic)).a(new E7.m(context)).a(new E7.j()).a(new E7.p(context)).a(new E7.e(context)).a(new E7.b()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit k(Context context, p047q6.e gson) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(gson, "gson");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.j()).a(new E7.p(context)).a(new E7.e(context)).a(new E7.a()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final p047q6.e l() {
        p047q6.e eVarB = new p047q6.f().g(new a()).d(new TypeToken<io.realm.W<RealmInt>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideGson$2
        }.getType(), new H7.c()).d(Date.class, new DateSerializer(null, 1, null)).d(new TypeToken<io.realm.W<RealmString>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideGson$3
        }.getType(), new H7.e()).d(new TypeToken<io.realm.W<RealmLong>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideGson$4
        }.getType(), new H7.d()).b();
        kotlin.jvm.internal.t.e(eVarB, "create(...)");
        return eVarB;
    }

    public final Retrofit m(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.l()).a(new E7.p(context)).a(new E7.e(context)).a(new E7.a()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit n(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new E7.m(context)).a(new E7.p(context)).a(new b());
        Db.a aVar = new Db.a((Db.a.b) null, 1, (kotlin.jvm.internal.k) null);
        aVar.c(Db.a.a.a);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://contents-portal.tokyodisneyresort.jp/").client(aVarA.a(aVar).c()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit o(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit p(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVar = new qb.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVar.d(60L, timeUnit).I(60L, timeUnit).N(60L, timeUnit).a(new E7.m(context)).a(new E7.p(context)).a(new E7.e(context)).a(new E7.a()).a(new E7.d()).a(C1805s3.b()).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final p047q6.e q() {
        p047q6.e eVarB = new p047q6.f().g(new c()).d(new TypeToken<io.realm.W<RealmInt>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideSerializeDateToTimeGson$2
        }.getType(), new H7.c()).d(Date.class, new DateSerializer(DateSerializer.INSTANCE.a())).d(new TypeToken<io.realm.W<RealmString>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideSerializeDateToTimeGson$3
        }.getType(), new H7.e()).d(new TypeToken<io.realm.W<RealmLong>>() { // from class: jp.tokyodisneyresort.portalapp.di.modules.NetworkModule$provideSerializeDateToTimeGson$4
        }.getType(), new H7.d()).b();
        kotlin.jvm.internal.t.e(eVarB, "create(...)");
        return eVarB;
    }

    public final Retrofit r(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new E7.m(context)).a(new E7.p(context)).a(new E7.d());
        Db.a aVar = new Db.a((Db.a.b) null, 1, (kotlin.jvm.internal.k) null);
        aVar.c(Db.a.a.a);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api-portal.tokyodisneyresort.jp/").client(aVarA.a(aVar).c()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit s(p047q6.e gson, Context context) {
        kotlin.jvm.internal.t.f(gson, "gson");
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new E7.m(context)).a(new E7.p(context)).a(new E7.d()).a(new I7.c()).a(new d());
        Db.a aVar = new Db.a((Db.a.b) null, 1, (kotlin.jvm.internal.k) null);
        aVar.c(Db.a.a.a);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://api3.veritrans.co.jp/").client(aVarA.a(aVar).c()).addConverterFactory(GsonConverterFactory.create(gson)).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    public final Retrofit t(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        qb.z.a aVarA = new qb.z.a().a(new E7.m(context)).a(new E7.l()).a(new E7.p(context)).a(new E7.d()).a(new e());
        Db.a aVar = new Db.a((Db.a.b) null, 1, (kotlin.jvm.internal.k) null);
        aVar.c(Db.a.a.a);
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://contents-portal.tokyodisneyresort.jp/").client(aVarA.a(aVar).c()).build();
        kotlin.jvm.internal.t.e(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
