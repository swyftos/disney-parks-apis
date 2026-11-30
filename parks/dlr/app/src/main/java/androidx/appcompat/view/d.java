package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import i.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f1094f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f1096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f1097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f1098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f1099e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f1099e == null) {
            Configuration configuration = this.f1098d;
            if (configuration == null || e(configuration)) {
                this.f1099e = super.getResources();
            } else {
                this.f1099e = createConfigurationContext(this.f1098d).getResources();
            }
        }
        return this.f1099e;
    }

    private void d() {
        boolean z5 = this.f1096b == null;
        if (z5) {
            this.f1096b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1096b.setTo(theme);
            }
        }
        f(this.f1096b, this.f1095a, z5);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1094f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1094f = configuration2;
        }
        return configuration.equals(f1094f);
    }

    public void a(Configuration configuration) {
        if (this.f1099e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1098d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1098d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1095a;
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
        if (this.f1097c == null) {
            this.f1097c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1097c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1096b;
        if (theme != null) {
            return theme;
        }
        if (this.f1095a == 0) {
            this.f1095a = i.f12284g;
        }
        d();
        return this.f1096b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f1095a != i6) {
            this.f1095a = i6;
            d();
        }
    }

    public d(Context context, int i6) {
        super(context);
        this.f1095a = i6;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f1096b = theme;
    }
}
