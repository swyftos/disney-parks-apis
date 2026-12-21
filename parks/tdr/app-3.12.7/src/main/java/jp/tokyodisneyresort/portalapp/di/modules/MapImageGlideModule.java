package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: MapImageGlideModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/MapImageGlideModule;", "LK3/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/d;", "builder", "Lza/G;", "b", "(Landroid/content/Context;Lcom/bumptech/glide/d;)V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MapImageGlideModule extends K3.a {
    @Override // K3.a
    public void b(Context context, com.bumptech.glide.d builder) {
        C4448t.f(context, "context");
        C4448t.f(builder, "builder");
        builder.b(new A3.f(context, "map_tile_image", 314572800L));
    }
}
