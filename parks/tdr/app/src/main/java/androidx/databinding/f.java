package androidx.databinding;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: DataBindingUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f8662a = new DataBinderMapperImpl();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f8663b = null;

    static <T extends ViewDataBinding> T a(e eVar, View view, int i5) {
        return (T) f8662a.b(eVar, view, i5);
    }

    static <T extends ViewDataBinding> T b(e eVar, View[] viewArr, int i5) {
        return (T) f8662a.c(eVar, viewArr, i5);
    }

    private static <T extends ViewDataBinding> T c(e eVar, ViewGroup viewGroup, int i5, int i6) {
        int childCount = viewGroup.getChildCount();
        int i7 = childCount - i5;
        if (i7 == 1) {
            return (T) a(eVar, viewGroup.getChildAt(childCount - 1), i6);
        }
        View[] viewArr = new View[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            viewArr[i8] = viewGroup.getChildAt(i8 + i5);
        }
        return (T) b(eVar, viewArr, i6);
    }

    public static e d() {
        return f8663b;
    }

    public static <T extends ViewDataBinding> T e(LayoutInflater layoutInflater, int i5, ViewGroup viewGroup, boolean z4) {
        return (T) f(layoutInflater, i5, viewGroup, z4, f8663b);
    }

    public static <T extends ViewDataBinding> T f(LayoutInflater layoutInflater, int i5, ViewGroup viewGroup, boolean z4, e eVar) {
        boolean z5 = viewGroup != null && z4;
        return z5 ? (T) c(eVar, viewGroup, z5 ? viewGroup.getChildCount() : 0, i5) : (T) a(eVar, layoutInflater.inflate(i5, viewGroup, z4), i5);
    }

    public static <T extends ViewDataBinding> T g(Activity activity, int i5) {
        return (T) h(activity, i5, f8663b);
    }

    public static <T extends ViewDataBinding> T h(Activity activity, int i5, e eVar) {
        activity.setContentView(i5);
        return (T) c(eVar, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i5);
    }
}
