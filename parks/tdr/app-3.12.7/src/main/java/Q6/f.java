package Q6;

import Ka.l;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.WindowInsets;
import com.mikepenz.aboutlibraries.R$attr;
import com.mikepenz.aboutlibraries.R$color;
import com.mikepenz.aboutlibraries.R$style;
import com.mikepenz.aboutlibraries.R$styleable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: UIUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\f\u001a\u00020\t*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\f\u0010\u000b\u001a!\u0010\r\u001a\u00020\t*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u000f\u001a\u00020\t*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\t*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u001d\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0012\u0010\u0004\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0018\u001a\u00020\t*\u00020\u00062\n\u0010\u0017\u001a\u00020\u0016\"\u00020\u0001H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\t*\u00020\u0006H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aK\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c*\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020\u00012\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000 H\u0000¢\u0006\u0004\b#\u0010$\u001a'\u0010&\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010%\u001a\u00020\u0001H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroid/content/Context;", "", "attr", "k", "(Landroid/content/Context;I)I", "Landroid/app/Activity;", "Landroid/view/View;", "view", "additionalFlags", "Lza/G;", "g", "(Landroid/app/Activity;Landroid/view/View;I)V", "c", "f", "(Landroid/app/Activity;Landroid/view/View;)V", "b", "d", "res", "j", "LQ6/c;", "m", "(Landroid/view/View;)LQ6/c;", "", "gravities", "h", "(Landroid/view/View;[I)V", "n", "(Landroid/view/View;)V", "T", "attrs", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/content/res/TypedArray;", "resolver", "o", "(Landroid/content/Context;[IIILKa/l;)Ljava/lang/Object;", "def", "l", "(Landroid/content/Context;II)I", "aboutlibraries"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class f {

    /* JADX INFO: compiled from: UIUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Q6/f$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lza/G;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            C4448t.f(v10, "v");
            v10.removeOnAttachStateChangeListener(this);
            v10.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            C4448t.f(v10, "v");
        }
    }

    public static final void b(Activity activity, View view) {
        if (activity == null) {
            return;
        }
        c(activity, view, 1792);
        activity.getWindow().setStatusBarColor(j(activity, R$color.dark_immersive_bars));
        activity.getWindow().setNavigationBarColor(j(activity, R$color.dark_nav_bar));
        activity.getWindow().setNavigationBarDividerColor(j(activity, R$color.dark_nav_bar));
    }

    public static final void c(Activity activity, View view, int i10) {
        if (activity == null) {
            return;
        }
        Integer numValueOf = view == null ? null : Integer.valueOf(view.getSystemUiVisibility());
        int systemUiVisibility = i10 | (numValueOf == null ? activity.getWindow().getDecorView().getSystemUiVisibility() : numValueOf.intValue());
        if (view != null) {
            view.setSystemUiVisibility(systemUiVisibility);
        }
        if (view == null) {
            activity.getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(activity, R$style.Theme_MaterialComponents);
        activity.getWindow().setStatusBarColor(k(contextThemeWrapper, R$attr.colorSurface));
        activity.getWindow().setNavigationBarColor(k(contextThemeWrapper, R.attr.colorBackground));
        activity.getWindow().setNavigationBarDividerColor(k(contextThemeWrapper, R.attr.colorControlHighlight));
    }

    public static final void d(Activity activity, View view) {
        if (activity == null) {
            return;
        }
        if ((activity.getResources().getConfiguration().uiMode & 48) == 32) {
            b(activity, view);
        } else {
            f(activity, view);
        }
    }

    public static /* synthetic */ void e(Activity activity, View view, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = null;
        }
        d(activity, view);
    }

    public static final void f(Activity activity, View view) {
        if (activity == null) {
            return;
        }
        g(activity, view, 1792);
        activity.getWindow().setStatusBarColor(j(activity, R$color.immersive_bars));
        activity.getWindow().setNavigationBarColor(j(activity, R$color.nav_bar));
        activity.getWindow().setNavigationBarDividerColor(j(activity, R$color.nav_bar));
    }

    public static final void g(Activity activity, View view, int i10) {
        if (activity == null) {
            return;
        }
        Integer numValueOf = view == null ? null : Integer.valueOf(view.getSystemUiVisibility());
        int systemUiVisibility = i10 | (numValueOf == null ? activity.getWindow().getDecorView().getSystemUiVisibility() : numValueOf.intValue());
        if (view != null) {
            view.setSystemUiVisibility(systemUiVisibility);
        }
        if (view == null) {
            activity.getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(activity, R$style.Theme_MaterialComponents_Light);
        activity.getWindow().setStatusBarColor(k(contextThemeWrapper, R$attr.colorSurface));
        activity.getWindow().setNavigationBarColor(k(contextThemeWrapper, R.attr.colorBackground));
        activity.getWindow().setNavigationBarDividerColor(k(contextThemeWrapper, R.attr.colorControlHighlight));
    }

    public static final void h(View view, final int... gravities) {
        C4448t.f(view, "<this>");
        C4448t.f(gravities, "gravities");
        final c cVarM = m(view);
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: Q6.e
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return f.i(gravities, cVarM, view2, windowInsets);
            }
        });
        n(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    public static final WindowInsets i(int[] gravities, c initialPadding, View v10, WindowInsets windowInsets) {
        C4448t.f(gravities, "$gravities");
        C4448t.f(initialPadding, "$initialPadding");
        for (int i10 : gravities) {
            if (i10 == 3) {
                C4448t.e(v10, "v");
                v10.setPadding(initialPadding.getLeft() + windowInsets.getSystemWindowInsetLeft(), v10.getPaddingTop(), v10.getPaddingRight(), v10.getPaddingBottom());
            } else if (i10 == 5) {
                C4448t.e(v10, "v");
                v10.setPadding(v10.getPaddingLeft(), v10.getPaddingTop(), initialPadding.getRight() + windowInsets.getSystemWindowInsetRight(), v10.getPaddingBottom());
            } else if (i10 == 48) {
                C4448t.e(v10, "v");
                v10.setPadding(v10.getPaddingLeft(), initialPadding.getTop() + windowInsets.getSystemWindowInsetTop(), v10.getPaddingRight(), v10.getPaddingBottom());
            } else if (i10 == 80) {
                C4448t.e(v10, "v");
                v10.setPadding(v10.getPaddingLeft(), v10.getPaddingTop(), v10.getPaddingRight(), initialPadding.getBottom() + windowInsets.getSystemWindowInsetBottom());
            } else if (i10 == 8388611) {
                C4448t.e(v10, "v");
                v10.setPadding(initialPadding.getLeft() + windowInsets.getSystemWindowInsetLeft(), v10.getPaddingTop(), v10.getPaddingRight(), v10.getPaddingBottom());
            } else if (i10 == 8388613) {
                C4448t.e(v10, "v");
                v10.setPadding(v10.getPaddingLeft(), v10.getPaddingTop(), initialPadding.getRight() + windowInsets.getSystemWindowInsetRight(), v10.getPaddingBottom());
            }
        }
        return windowInsets;
    }

    public static final int j(Context context, int i10) {
        C4448t.f(context, "<this>");
        return androidx.core.content.a.c(context, i10);
    }

    public static final int k(Context context, int i10) {
        C4448t.f(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return 0;
        }
        int i11 = typedValue.resourceId;
        return i11 != 0 ? androidx.core.content.a.c(context, i11) : typedValue.data;
    }

    public static final int l(Context context, int i10, int i11) {
        C4448t.f(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.resourceId != 0 ? p001a0.f.d(context.getResources(), typedValue.resourceId, context.getTheme()) : typedValue.data;
        }
        return i11;
    }

    private static final c m(View view) {
        return new c(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static final void n(View view) {
        C4448t.f(view, "<this>");
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new a());
        }
    }

    public static final <T> T o(Context context, int[] attrs, int i10, int i11, l<? super TypedArray, ? extends T> resolver) {
        C4448t.f(context, "<this>");
        C4448t.f(attrs, "attrs");
        C4448t.f(resolver, "resolver");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, attrs, i10, i11);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(n…efStyleAttr, defStyleRes)");
        T tInvoke = resolver.invoke(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return tInvoke;
    }

    public static /* synthetic */ Object p(Context context, int[] AboutLibraries, int i10, int i11, l lVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            AboutLibraries = R$styleable.AboutLibraries;
            C4448t.e(AboutLibraries, "AboutLibraries");
        }
        if ((i12 & 2) != 0) {
            i10 = R$attr.aboutLibrariesStyle;
        }
        if ((i12 & 4) != 0) {
            i11 = R$style.AboutLibrariesStyle;
        }
        return o(context, AboutLibraries, i10, i11, lVar);
    }
}
