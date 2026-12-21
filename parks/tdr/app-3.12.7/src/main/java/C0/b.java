package C0;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.n;

/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f795a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f797c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f797c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f796b == null) {
            synchronized (f795a) {
                try {
                    if (f796b == null) {
                        f796b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f796b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f797c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
