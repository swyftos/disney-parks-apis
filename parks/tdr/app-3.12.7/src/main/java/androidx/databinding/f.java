package androidx.databinding;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: DataBindingUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f18014a = new DataBinderMapperImpl();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f18015b = null;

    static <T extends ViewDataBinding> T a(e eVar, View view, int i10) {
        return (T) f18014a.b(eVar, view, i10);
    }

    static <T extends ViewDataBinding> T b(e eVar, View[] viewArr, int i10) {
        return (T) f18014a.c(eVar, viewArr, i10);
    }

    private static <T extends ViewDataBinding> T c(e eVar, ViewGroup viewGroup, int i10, int i11) {
        int childCount = viewGroup.getChildCount();
        int i12 = childCount - i10;
        if (i12 == 1) {
            return (T) a(eVar, viewGroup.getChildAt(childCount - 1), i11);
        }
        View[] viewArr = new View[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            viewArr[i13] = viewGroup.getChildAt(i13 + i10);
        }
        return (T) b(eVar, viewArr, i11);
    }

    public static e d() {
        return f18015b;
    }

    public static <T extends ViewDataBinding> T e(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10) {
        return (T) f(layoutInflater, i10, viewGroup, z10, f18015b);
    }

    public static <T extends ViewDataBinding> T f(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, e eVar) {
        boolean z11 = viewGroup != null && z10;
        return z11 ? (T) c(eVar, viewGroup, z11 ? viewGroup.getChildCount() : 0, i10) : (T) a(eVar, layoutInflater.inflate(i10, viewGroup, z10), i10);
    }

    public static <T extends ViewDataBinding> T g(Activity activity, int i10) {
        return (T) h(activity, i10, f18015b);
    }

    public static <T extends ViewDataBinding> T h(Activity activity, int i10, e eVar) {
        activity.setContentView(i10);
        return (T) c(eVar, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i10);
    }
}
