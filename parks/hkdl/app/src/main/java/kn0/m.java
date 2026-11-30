package kn0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import androidx.core.view.k1;
import com.baidu.mapsdkplatform.comapi.d;
import ea.a;
import ea.c;
import ea.e;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import x9.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R*\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\r0(j\b\u0012\u0004\u0012\u00020\r`)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Laa/m;", "Laa/l;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "bounds", "", "l", "(Landroid/app/Activity;Landroid/graphics/Rect;)V", "Landroid/content/Context;", "context", "", "j", "(Landroid/content/Context;)I", "Landroid/view/Display;", "display", "Landroid/view/DisplayCutout;", "i", "(Landroid/view/Display;)Landroid/view/DisplayCutout;", "Laa/k;", d.a, "(Landroid/content/Context;)Laa/k;", "c", "(Landroid/app/Activity;)Laa/k;", "b", "e", "g", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "f", "Landroid/graphics/Point;", "k", "(Landroid/view/Display;)Landroid/graphics/Point;", "Landroidx/core/view/k1;", "h", "(Landroid/content/Context;)Landroidx/core/view/k1;", "", "Ljava/lang/String;", "TAG", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getInsetsTypeMasks$window_release", "()Ljava/util/ArrayList;", "insetsTypeMasks", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m implements l {
    public static final m b = new m();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final String TAG;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ArrayList<Integer> insetsTypeMasks;

    static {
        String simpleName = m.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        TAG = simpleName;
        insetsTypeMasks = CollectionsKt.arrayListOf(new Integer[]{Integer.valueOf(k1.r.h()), Integer.valueOf(k1.r.g()), Integer.valueOf(k1.r.b()), Integer.valueOf(k1.r.d()), Integer.valueOf(k1.r.j()), Integer.valueOf(k1.r.f()), Integer.valueOf(k1.r.k()), Integer.valueOf(k1.r.c())});
    }

    private m() {
    }

    @SuppressLint({"BanUncheckedReflection"})
    private final DisplayCutout i(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (obj instanceof DisplayCutout) {
                return (DisplayCutout) obj;
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return null;
    }

    private final int j(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void l(Activity activity, Rect bounds) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(bounds);
    }

    @Override // kn0.l
    public WindowMetrics b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return e(activity);
    }

    public WindowMetrics c(Activity activity) throws Exception {
        k1 k1VarA;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = Build.VERSION.SDK_INT;
        Rect rectA = i >= 30 ? c.a.a(activity) : g(activity);
        if (i >= 30) {
            k1VarA = h(activity);
        } else {
            k1VarA = new k1.a().a();
            Intrinsics.checkNotNullExpressionValue(k1VarA, "{\n            WindowInse…ilder().build()\n        }");
        }
        return new WindowMetrics(new b(rectA), k1VarA);
    }

    public WindowMetrics d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            return c.a.c(context);
        }
        Context contextA = ea.b.a.a(context);
        if (contextA instanceof Activity) {
            return c((Activity) context);
        }
        if (!(contextA instanceof InputMethodService)) {
            throw new IllegalArgumentException(context + " is not a UiContext");
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "wm.defaultDisplay");
        Point pointK = k(defaultDisplay);
        return new WindowMetrics(new Rect(0, 0, pointK.x, pointK.y), null, 2, null);
    }

    public WindowMetrics e(Context context) throws Exception {
        Rect rect;
        k1 k1VarA;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            rect = c.a.d(context);
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Intrinsics.checkNotNullExpressionValue(defaultDisplay, "display");
            Point pointK = k(defaultDisplay);
            rect = new Rect(0, 0, pointK.x, pointK.y);
        }
        if (i >= 30) {
            k1VarA = h(context);
        } else {
            k1VarA = new k1.a().a();
            Intrinsics.checkNotNullExpressionValue(k1VarA, "{\n            WindowInse…ilder().build()\n        }");
        }
        return new WindowMetrics(new b(rect), k1VarA);
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    public final Rect f(Activity activity) {
        DisplayCutout displayCutoutI;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (a.a.a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException unused) {
            l(activity, rect);
        } catch (NoSuchFieldException unused2) {
            l(activity, rect);
        } catch (NoSuchMethodException unused3) {
            l(activity, rect);
        } catch (InvocationTargetException unused4) {
            l(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        ea.d dVar = ea.d.a;
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "currentDisplay");
        dVar.a(defaultDisplay, point);
        a aVar = a.a;
        if (!aVar.a(activity)) {
            int iJ = j(activity);
            int i = rect.bottom;
            if (i + iJ == point.y) {
                rect.bottom = i + iJ;
            } else {
                int i2 = rect.right;
                if (i2 + iJ == point.x) {
                    rect.right = i2 + iJ;
                } else if (rect.left == iJ) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !aVar.a(activity) && (displayCutoutI = i(defaultDisplay)) != null) {
            int i3 = rect.left;
            e eVar = e.a;
            if (i3 == eVar.b(displayCutoutI)) {
                rect.left = 0;
            }
            if (point.x - rect.right == eVar.c(displayCutoutI)) {
                rect.right += eVar.c(displayCutoutI);
            }
            if (rect.top == eVar.d(displayCutoutI)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == eVar.a(displayCutoutI)) {
                rect.bottom += eVar.a(displayCutoutI);
            }
        }
        return rect;
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    public final Rect g(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
            return new Rect((Rect) objInvoke);
        } catch (IllegalAccessException unused) {
            return f(activity);
        } catch (NoSuchFieldException unused2) {
            return f(activity);
        } catch (NoSuchMethodException unused3) {
            return f(activity);
        } catch (InvocationTargetException unused4) {
            return f(activity);
        }
    }

    public final k1 h(Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            return c.a.b(context);
        }
        throw new Exception("Incompatible SDK version");
    }

    public final Point k(Display display) {
        Intrinsics.checkNotNullParameter(display, "display");
        Point point = new Point();
        ea.d.a.a(display, point);
        return point;
    }
}
