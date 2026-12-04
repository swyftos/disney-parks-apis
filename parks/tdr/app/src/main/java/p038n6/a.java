package p038n6;

import android.content.ContentProvider;
import com.google.firebase.k;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FirebaseInitProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends ContentProvider {
    private static k a = k.e();
    private static AtomicBoolean b = new AtomicBoolean(false);

    public static k a() {
        return a;
    }

    public static boolean b() {
        return b.get();
    }
}
