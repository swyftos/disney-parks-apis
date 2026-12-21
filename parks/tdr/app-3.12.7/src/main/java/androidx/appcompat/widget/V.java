package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class V extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f16327c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<V>> f16328d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f16329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f16330b;

    private V(Context context) {
        super(context);
        if (!e0.c()) {
            this.f16329a = new X(this, context.getResources());
            this.f16330b = null;
            return;
        }
        e0 e0Var = new e0(this, context.getResources());
        this.f16329a = e0Var;
        Resources.Theme themeNewTheme = e0Var.newTheme();
        this.f16330b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof V) || (context.getResources() instanceof X) || (context.getResources() instanceof e0) || !e0.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f16327c) {
            try {
                ArrayList<WeakReference<V>> arrayList = f16328d;
                if (arrayList == null) {
                    f16328d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<V> weakReference = f16328d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f16328d.remove(size);
                        }
                    }
                    for (int size2 = f16328d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<V> weakReference2 = f16328d.get(size2);
                        V v10 = weakReference2 != null ? weakReference2.get() : null;
                        if (v10 != null && v10.getBaseContext() == context) {
                            return v10;
                        }
                    }
                }
                V v11 = new V(context);
                f16328d.add(new WeakReference<>(v11));
                return v11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f16329a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f16329a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f16330b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f16330b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
