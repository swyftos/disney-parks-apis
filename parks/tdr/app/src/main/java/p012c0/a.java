package p012c0;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;

/* JADX INFO: compiled from: BlendModeColorFilterCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BlendModeColorFilterCompat.java */
    static class C0147a {
        static ColorFilter a(int i5, Object obj) {
            return new BlendModeColorFilter(i5, (BlendMode) obj);
        }
    }

    public static ColorFilter a(int i5, b bVar) {
        Object objA = d.a(bVar);
        if (objA != null) {
            return C0147a.a(i5, objA);
        }
        return null;
    }
}
