package W3;

import U3.C1869d;
import android.content.Context;
import android.content.SharedPreferences;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDExposedStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001d"}, d2 = {"LW3/e;", "LW3/c;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "key", "", "contains", "(Ljava/lang/String;)Z", "defValue", "getBoolean", "(Ljava/lang/String;Z)Z", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "Lza/G;", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "", "a", "(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;", "putLong", "(Ljava/lang/String;J)V", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPrefs", "b", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SharedPreferences sharedPrefs;

    public e(Context appContext) {
        C4448t.f(appContext, "appContext");
        C1869d.a().E(this);
        SharedPreferences sharedPreferences = appContext.getSharedPreferences("oneid_shared_prefs", 0);
        C4448t.e(sharedPreferences, "appContext.getSharedPref…ME, Context.MODE_PRIVATE)");
        this.sharedPrefs = sharedPreferences;
    }

    @Override // W3.c
    public Long a(String key, Long defValue) {
        C4448t.f(key, "key");
        return this.sharedPrefs.contains(key) ? Long.valueOf(this.sharedPrefs.getLong(key, 0L)) : defValue;
    }

    @Override // W3.c
    public boolean contains(String key) {
        C4448t.f(key, "key");
        return this.sharedPrefs.contains(key);
    }

    @Override // W3.c
    public boolean getBoolean(String key, boolean defValue) {
        C4448t.f(key, "key");
        return this.sharedPrefs.getBoolean(key, defValue);
    }

    @Override // W3.c
    public String getString(String key, String defValue) {
        C4448t.f(key, "key");
        return this.sharedPrefs.getString(key, defValue);
    }

    @Override // W3.c
    public void putLong(String key, long value) {
        C4448t.f(key, "key");
        this.sharedPrefs.edit().putLong(key, value).apply();
    }

    @Override // W3.c
    public void putString(String key, String value) {
        C4448t.f(key, "key");
        C4448t.f(value, "value");
        this.sharedPrefs.edit().putString(key, value).apply();
    }
}
