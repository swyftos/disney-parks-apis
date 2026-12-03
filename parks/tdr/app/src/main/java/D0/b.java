package D0;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.n;

/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f576a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f578c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f578c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f577b == null) {
            synchronized (f576a) {
                try {
                    if (f577b == null) {
                        f577b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f577b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f578c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
