package p019d2;

import androidx.work.b;
import java.util.List;

/* JADX INFO: compiled from: InputMerger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16904a = l.f("InputMerger");

    public static i a(String str) {
        try {
            return (i) Class.forName(str).newInstance();
        } catch (Exception e5) {
            l.c().b(f16904a, "Trouble instantiating + " + str, e5);
            return null;
        }
    }

    public abstract b b(List<b> list);
}
