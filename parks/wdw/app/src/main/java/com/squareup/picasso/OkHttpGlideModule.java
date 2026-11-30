package com.squareup.picasso;

import android.content.Context;
import com.bumptech.glide.b;
import com.bumptech.glide.i;
import com.disney.wdpro.park.monitor.j;
import com.disney.wdpro.park.o0;
import com.snap.camerakit.internal.n36;
import dh.g;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nh.a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/squareup/picasso/OkHttpGlideModule;", "Lnh/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/b;", "glide", "Lcom/bumptech/glide/i;", "registry", "", "registerComponents", "(Landroid/content/Context;Lcom/bumptech/glide/b;Lcom/bumptech/glide/i;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class OkHttpGlideModule extends a {
    public static final int $stable = 8;

    public void registerComponents(@NotNull Context context, @NotNull b glide, @NotNull i registry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glide, "glide");
        Intrinsics.checkNotNullParameter(registry, "registry");
        o0 applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkApplication");
        j jVarD = applicationContext.h().d();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Intrinsics.checkNotNull(jVarD);
        registry.r(g.class, InputStream.class, new com.bumptech.glide.integration.okhttp3.a.a(builder.eventListener(PicassoDownloaderKt.eventListener(jVarD)).build()));
    }
}
