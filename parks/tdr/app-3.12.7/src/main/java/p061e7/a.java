package p061e7;

import android.os.Looper;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: compiled from: AndroidCapabilities.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a implements io.realm.internal.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressFBWarnings({"MS_SHOULD_BE_FINAL", "MS_CANNOT_BE_FINAL"})
    public static boolean f33058c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f33059a = Looper.myLooper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33060b = e();

    private boolean d() {
        return this.f33059a != null;
    }

    private static boolean e() {
        String name = Thread.currentThread().getName();
        return name != null && name.startsWith("IntentService[");
    }

    @Override // io.realm.internal.a
    public boolean a() {
        Looper looper = this.f33059a;
        if (looper != null) {
            return f33058c || looper == Looper.getMainLooper();
        }
        return false;
    }

    @Override // io.realm.internal.a
    public void b(String str) {
        String str2 = "";
        if (!d()) {
            if (str != null) {
                str2 = str + " Realm cannot be automatically updated on a thread without a looper.";
            }
            throw new IllegalStateException(str2);
        }
        if (this.f33060b) {
            if (str != null) {
                str2 = str + " Realm cannot be automatically updated on an IntentService thread.";
            }
            throw new IllegalStateException(str2);
        }
    }

    @Override // io.realm.internal.a
    public boolean c() {
        return d() && !this.f33060b;
    }
}
