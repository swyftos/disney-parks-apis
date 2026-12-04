package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class V extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6975c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<V>> f6976d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f6977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f6978b;

    private V(Context context) {
        super(context);
        if (!e0.c()) {
            this.f6977a = new X(this, context.getResources());
            this.f6978b = null;
            return;
        }
        e0 e0Var = new e0(this, context.getResources());
        this.f6977a = e0Var;
        Resources.Theme themeNewTheme = e0Var.newTheme();
        this.f6978b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof V) || (context.getResources() instanceof X) || (context.getResources() instanceof e0) || !e0.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f6975c) {
            try {
                ArrayList<WeakReference<V>> arrayList = f6976d;
                if (arrayList == null) {
                    f6976d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<V> weakReference = f6976d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f6976d.remove(size);
                        }
                    }
                    for (int size2 = f6976d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<V> weakReference2 = f6976d.get(size2);
                        V v4 = weakReference2 != null ? weakReference2.get() : null;
                        if (v4 != null && v4.getBaseContext() == context) {
                            return v4;
                        }
                    }
                }
                V v5 = new V(context);
                f6976d.add(new WeakReference<>(v5));
                return v5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f6977a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f6977a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f6978b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i5) {
        Resources.Theme theme = this.f6978b;
        if (theme == null) {
            super.setTheme(i5);
        } else {
            theme.applyStyle(i5, true);
        }
    }
}
