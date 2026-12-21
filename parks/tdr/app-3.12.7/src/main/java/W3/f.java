package W3;

import U3.C1869d;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDLocalStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00138\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001e"}, d2 = {"LW3/f;", "LW3/d;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "key", "get", "(Ljava/lang/String;)Ljava/lang/String;", "value", "Lza/G;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "remove", "(Ljava/lang/String;)V", "", "getAll", "()Ljava/util/Map;", "LX3/a;", "LX3/a;", "b", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPrefs", "c", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12653d = f.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SharedPreferences sharedPrefs;

    public f(Context appContext) {
        C4448t.f(appContext, "appContext");
        C1869d.a().c(this);
        this.sharedPrefs = a.INSTANCE.a(appContext, "oneid_storage");
        X3.a aVarB = b();
        String TAG = f12653d;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarB, TAG, "Local storage initialized", null, 4, null);
    }

    @Override // W3.d
    public void a(String key, String value) {
        C4448t.f(key, "key");
        X3.a aVarB = b();
        String TAG = f12653d;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarB, TAG, "Store value // " + key, null, 4, null);
        this.sharedPrefs.edit().putString(key, value).apply();
    }

    public final X3.a b() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    @Override // W3.d
    public String get(String key) {
        C4448t.f(key, "key");
        X3.a aVarB = b();
        String TAG = f12653d;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarB, TAG, "Retrieve value // " + key, null, 4, null);
        return this.sharedPrefs.getString(key, null);
    }

    @Override // W3.d
    public Map<String, ?> getAll() {
        Map<String, ?> all = this.sharedPrefs.getAll();
        C4448t.e(all, "sharedPrefs.all");
        return all;
    }

    @Override // W3.d
    public void remove(String key) {
        C4448t.f(key, "key");
        X3.a aVarB = b();
        String TAG = f12653d;
        C4448t.e(TAG, "TAG");
        X3.a.C0149a.a(aVarB, TAG, "Remove value // " + key, null, 4, null);
        this.sharedPrefs.edit().remove(key).apply();
    }
}
