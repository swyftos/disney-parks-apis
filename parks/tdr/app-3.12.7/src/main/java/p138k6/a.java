package p138k6;

import android.content.ContentProvider;
import com.google.firebase.k;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FirebaseInitProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f47160a = k.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AtomicBoolean f47161b = new AtomicBoolean(false);

    public static k a() {
        return f47160a;
    }

    public static boolean b() {
        return f47161b.get();
    }
}
