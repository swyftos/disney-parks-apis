package p5;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.n;

/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f20435a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f20436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f20437c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f20437c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f20436b == null) {
            synchronized (f20435a) {
                try {
                    if (f20436b == null) {
                        f20436b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20436b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f20437c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
