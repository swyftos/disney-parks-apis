package bp;

import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c {
    public static boolean a(androidx.appcompat.app.d dVar) {
        FragmentManager supportFragmentManager = dVar.getSupportFragmentManager();
        boolean zOnBackPressed = false;
        if (supportFragmentManager.E0() != null) {
            for (vo.a aVar : supportFragmentManager.E0()) {
                if ((aVar instanceof vo.a) && aVar.isResumed()) {
                    zOnBackPressed = aVar.onBackPressed();
                }
            }
        }
        return zOnBackPressed;
    }
}
