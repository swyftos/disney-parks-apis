package j5;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.n;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f18710a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f18711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f18712c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f18712c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f18711b == null) {
            synchronized (f18710a) {
                try {
                    if (f18711b == null) {
                        f18711b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18711b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f18712c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
