package s50;

import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ls50/e;", "", "<init>", "()V", "Lp50/a;", "authProvider", "Lokhttp3/OkHttpClient;", "a", "(Lp50/a;)Lokhttp3/OkHttpClient;", "httpClient", "Lp50/d;", "env", "Lretrofit2/Retrofit;", "d", "(Lokhttp3/OkHttpClient;Lp50/d;)Lretrofit2/Retrofit;", "retrofit", "Lcom/disney/wdpro/qr_core/display/rest/b;", "c", "(Lretrofit2/Retrofit;)Lcom/disney/wdpro/qr_core/display/rest/b;", "Lu50/a;", "b", "(Lretrofit2/Retrofit;)Lu50/a;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    @Singleton
    @Named("QRCodeOkHttp")
    @NotNull
    public final OkHttpClient a(@NotNull p50.a authProvider) {
        Intrinsics.checkNotNullParameter(authProvider, "authProvider");
        return com.disney.wdpro.qr_core.display.rest.a.c(com.disney.wdpro.qr_core.display.rest.a.b(com.disney.wdpro.qr_core.display.rest.a.a(new OkHttpClient.Builder(), authProvider))).build();
    }

    @Singleton
    @NotNull
    public final u50.a b(@Named("QRCodeRetrofit") @NotNull Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(u50.a.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (u50.a) objCreate;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.qr_core.display.rest.b c(@Named("QRCodeRetrofit") @NotNull Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(com.disney.wdpro.qr_core.display.rest.b.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (com.disney.wdpro.qr_core.display.rest.b) objCreate;
    }

    @Singleton
    @Named("QRCodeRetrofit")
    @NotNull
    public final Retrofit d(@Named("QRCodeOkHttp") @NotNull OkHttpClient httpClient, @NotNull p50.d env) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(env, "env");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(env.C()).client(httpClient).addConverterFactory(GsonConverterFactory.create()).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
