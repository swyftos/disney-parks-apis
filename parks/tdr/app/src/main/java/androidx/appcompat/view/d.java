package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;

/* JADX INFO: compiled from: ContextThemeWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f6193f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f6195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f6196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f6197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f6198e;

    /* JADX INFO: compiled from: ContextThemeWrapper.java */
    static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f6198e == null) {
            Configuration configuration = this.f6197d;
            if (configuration == null || e(configuration)) {
                this.f6198e = super.getResources();
            } else {
                this.f6198e = a.a(this, this.f6197d).getResources();
            }
        }
        return this.f6198e;
    }

    private void d() {
        boolean z4 = this.f6195b == null;
        if (z4) {
            this.f6195b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f6195b.setTo(theme);
            }
        }
        f(this.f6195b, this.f6194a, z4);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f6193f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f6193f = configuration2;
        }
        return configuration.equals(f6193f);
    }

    public void a(Configuration configuration) {
        if (this.f6198e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f6197d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f6197d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f6194a;
    }

    protected void f(Resources.Theme theme, int i5, boolean z4) {
        theme.applyStyle(i5, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f6196c == null) {
            this.f6196c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f6196c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f6195b;
        if (theme != null) {
            return theme;
        }
        if (this.f6194a == 0) {
            this.f6194a = R$style.Theme_AppCompat_Light;
        }
        d();
        return this.f6195b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i5) {
        if (this.f6194a != i5) {
            this.f6194a = i5;
            d();
        }
    }

    public d(Context context, int i5) {
        super(context);
        this.f6194a = i5;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f6195b = theme;
    }
}
