package H3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableDecoderCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f1255a = true;

    public static Drawable a(Context context, int i5, Resources.Theme theme) {
        return c(context, context, i5, theme);
    }

    public static Drawable b(Context context, Context context2, int i5) {
        return c(context, context2, i5, null);
    }

    private static Drawable c(Context context, Context context2, int i5, Resources.Theme theme) {
        try {
            if (f1255a) {
                return e(context2, i5, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e5) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e5;
            }
            return androidx.core.content.a.e(context2, i5);
        } catch (NoClassDefFoundError unused2) {
            f1255a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return d(context2, i5, theme);
    }

    private static Drawable d(Context context, int i5, Resources.Theme theme) {
        return p007b0.f.f(context.getResources(), i5, theme);
    }

    private static Drawable e(Context context, int i5, Resources.Theme theme) {
        if (theme != null) {
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, theme);
            dVar.a(theme.getResources().getConfiguration());
            context = dVar;
        }
        return p021e.a.b(context, i5);
    }
}
