package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import i.i;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f1174f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f1176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f1177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f1178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f1179e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f1179e == null) {
            Configuration configuration = this.f1178d;
            if (configuration == null || e(configuration)) {
                this.f1179e = super.getResources();
            } else {
                this.f1179e = createConfigurationContext(this.f1178d).getResources();
            }
        }
        return this.f1179e;
    }

    private void d() {
        boolean z6 = this.f1176b == null;
        if (z6) {
            this.f1176b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1176b.setTo(theme);
            }
        }
        f(this.f1176b, this.f1175a, z6);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1174f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1174f = configuration2;
        }
        return configuration.equals(f1174f);
    }

    public void a(Configuration configuration) {
        if (this.f1179e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1178d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1178d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1175a;
    }

    protected void f(Resources.Theme theme, int i6, boolean z6) {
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
        if (this.f1177c == null) {
            this.f1177c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1177c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1176b;
        if (theme != null) {
            return theme;
        }
        if (this.f1175a == 0) {
            this.f1175a = i.f16899g;
        }
        d();
        return this.f1176b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f1175a != i6) {
            this.f1175a = i6;
            d();
        }
    }

    public d(Context context, int i6) {
        super(context);
        this.f1175a = i6;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f1176b = theme;
    }
}
