package U7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ResourcesIdExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Landroid/content/Context;", "context", "c", "(ILandroid/content/Context;)I", "a", "Landroid/graphics/drawable/Drawable;", "b", "(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;", "", "d", "(ILandroid/content/Context;)Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class P0 {
    public static final int a(int i, Context context) {
        C1346t.f(context, "context");
        return a.c(context, i);
    }

    public static final Drawable b(int i, Context context) {
        C1346t.f(context, "context");
        Drawable drawableE = a.e(context, i);
        if (drawableE != null) {
            return d0.a.l(drawableE);
        }
        return null;
    }

    public static final int c(int i, Context context) {
        C1346t.f(context, "context");
        return context.getResources().getDimensionPixelSize(i);
    }

    public static final String d(int i, Context context) {
        C1346t.f(context, "context");
        return "android.resource://" + context.getPackageName() + "/" + i;
    }
}
