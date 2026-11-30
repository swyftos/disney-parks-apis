package p5;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f21090a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f21091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f21092c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f21092c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f21091b == null) {
            synchronized (f21090a) {
                try {
                    if (f21091b == null) {
                        f21091b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f21091b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f21092c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
