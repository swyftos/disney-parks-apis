package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import i.i;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f1091f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f1093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f1094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f1095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f1096e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f1096e == null) {
            Configuration configuration = this.f1095d;
            if (configuration == null || e(configuration)) {
                this.f1096e = super.getResources();
            } else {
                this.f1096e = createConfigurationContext(this.f1095d).getResources();
            }
        }
        return this.f1096e;
    }

    private void d() {
        boolean z5 = this.f1093b == null;
        if (z5) {
            this.f1093b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1093b.setTo(theme);
            }
        }
        f(this.f1093b, this.f1092a, z5);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1091f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1091f = configuration2;
        }
        return configuration.equals(f1091f);
    }

    public void a(Configuration configuration) {
        if (this.f1096e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1095d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1095d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1092a;
    }

    protected void f(Resources.Theme theme, int i6, boolean z5) {
        theme.applyStyle(i6, true);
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
        if (this.f1094c == null) {
            this.f1094c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1094c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1093b;
        if (theme != null) {
            return theme;
        }
        if (this.f1092a == 0) {
            this.f1092a = i.Theme_AppCompat_Light;
        }
        d();
        return this.f1093b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f1092a != i6) {
            this.f1092a = i6;
            d();
        }
    }

    public d(Context context, int i6) {
        super(context);
        this.f1092a = i6;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f1093b = theme;
    }
}
