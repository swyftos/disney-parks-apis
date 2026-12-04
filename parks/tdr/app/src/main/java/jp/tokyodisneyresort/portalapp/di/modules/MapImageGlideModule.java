package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapImageGlideModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/MapImageGlideModule;", "LL3/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/d;", "builder", "Lza/G;", "b", "(Landroid/content/Context;Lcom/bumptech/glide/d;)V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MapImageGlideModule extends L3.a {
    public void b(Context context, com.bumptech.glide.d builder) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(builder, "builder");
        builder.b(new B3.f(context, "map_tile_image", 314572800L));
    }
}
