package p311xa;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ResourcesIdExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Landroid/content/Context;", "context", "c", "(ILandroid/content/Context;)I", "a", "Landroid/graphics/drawable/Drawable;", "b", "(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;", "", "d", "(ILandroid/content/Context;)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class R0 {
    public static final int a(int i10, Context context) {
        C4448t.f(context, "context");
        return a.c(context, i10);
    }

    public static final Drawable b(int i10, Context context) {
        C4448t.f(context, "context");
        Drawable drawableE = a.e(context, i10);
        if (drawableE != null) {
            return p028c0.a.l(drawableE);
        }
        return null;
    }

    public static final int c(int i10, Context context) {
        C4448t.f(context, "context");
        return context.getResources().getDimensionPixelSize(i10);
    }

    public static final String d(int i10, Context context) {
        C4448t.f(context, "context");
        return "android.resource://" + context.getPackageName() + "/" + i10;
    }
}
