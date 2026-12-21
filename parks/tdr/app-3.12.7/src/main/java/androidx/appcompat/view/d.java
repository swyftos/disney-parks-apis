package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;

/* JADX INFO: compiled from: ContextThemeWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f15545f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f15547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f15548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f15549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f15550e;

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
        if (this.f15550e == null) {
            Configuration configuration = this.f15549d;
            if (configuration == null || e(configuration)) {
                this.f15550e = super.getResources();
            } else {
                this.f15550e = a.a(this, this.f15549d).getResources();
            }
        }
        return this.f15550e;
    }

    private void d() {
        boolean z10 = this.f15547b == null;
        if (z10) {
            this.f15547b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f15547b.setTo(theme);
            }
        }
        f(this.f15547b, this.f15546a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f15545f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f15545f = configuration2;
        }
        return configuration.equals(f15545f);
    }

    public void a(Configuration configuration) {
        if (this.f15550e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f15549d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f15549d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f15546a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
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
        if (this.f15548c == null) {
            this.f15548c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f15548c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f15547b;
        if (theme != null) {
            return theme;
        }
        if (this.f15546a == 0) {
            this.f15546a = R$style.Theme_AppCompat_Light;
        }
        d();
        return this.f15547b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f15546a != i10) {
            this.f15546a = i10;
            d();
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f15546a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f15547b = theme;
    }
}
