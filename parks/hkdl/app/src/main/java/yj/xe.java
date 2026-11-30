package yj;

import android.view.View;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class xe {
    public final ah a;
    public final mk b;
    public final bi.g c;
    public final aj.c d;

    public xe(ah ahVar, mk mkVar) {
        bi.g gVar = bi.g.a;
        Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(gVar, "xpfMasker");
        this.a = ahVar;
        this.b = mkVar;
        this.c = gVar;
        this.d = new aj.c("ForceMaskingResolver");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:60:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:32:0x0079->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:1: B:21:0x0053->B:65:?, LOOP_END, SYNTHETIC] */
    public final lf a(View view) {
        boolean z;
        lf lfVar;
        JsonConfig.SessionReplay sessionReplay;
        List<String> listB;
        Iterator<T> it;
        boolean z2;
        List<String> listC;
        Iterator<T> it2;
        Intrinsics.checkNotNullParameter(view, "view");
        ah ahVar = this.a;
        JsonConfig.ProjectConfiguration projectConfigurationB = ahVar.b.b();
        boolean z3 = false;
        if (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) {
            z = false;
        } else {
            JsonConfig.MaskingRulesFullMasking fullMasking = sessionReplay.getMaskingRules().getFullMasking();
            String strD = ahVar.c.d();
            String strI = ahVar.c.i();
            int iHashCode = fullMasking.hashCode();
            ah.a aVar = ahVar.d;
            if (aVar == null) {
                listB = fullMasking.b();
                if ((listB instanceof Collection) || !listB.isEmpty()) {
                    it = listB.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            listC = fullMasking.c();
                            if ((listC instanceof Collection) || !listC.isEmpty()) {
                                it2 = listC.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (ej.y.a((String) it2.next(), strI)) {
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        } else if (ej.y.a((String) it.next(), strD)) {
                        }
                        z2 = true;
                    }
                } else {
                    listC = fullMasking.c();
                    if (listC instanceof Collection) {
                        it2 = listC.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (ej.y.a((String) it2.next(), strI)) {
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        it2 = listC.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (ej.y.a((String) it2.next(), strI)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    z2 = false;
                }
                ahVar.d = new ah.a(iHashCode, z2);
                z = z2;
            } else {
                if (aVar.b != iHashCode) {
                    aVar = null;
                }
                if (aVar != null) {
                    z = aVar.a;
                } else {
                    listB = fullMasking.b();
                    if (listB instanceof Collection) {
                        it = listB.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                listC = fullMasking.c();
                                if (listC instanceof Collection) {
                                    it2 = listC.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (ej.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = listC.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (ej.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                ahVar.d = new ah.a(iHashCode, z2);
                                z = z2;
                            } else if (ej.y.a((String) it.next(), strD)) {
                            }
                        }
                    } else {
                        it = listB.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                listC = fullMasking.c();
                                if (listC instanceof Collection) {
                                    it2 = listC.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (ej.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = listC.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (ej.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                ahVar.d = new ah.a(iHashCode, z2);
                                z = z2;
                            } else if (ej.y.a((String) it.next(), strD)) {
                            }
                        }
                    }
                    z2 = true;
                    ahVar.d = new ah.a(iHashCode, z2);
                    z = z2;
                }
            }
        }
        if (z) {
            lfVar = lf.e;
        } else if (this.c.a()) {
            lfVar = lf.d;
        } else {
            mk mkVar = this.b;
            if (mkVar != null && mkVar.b(view)) {
                z3 = true;
            }
            lfVar = z3 ? lf.c : lf.b;
        }
        if (lfVar != lf.b) {
            this.d.j("Force Masking is enabled. Reason: " + lfVar.a);
        }
        if (lfVar == lf.e) {
            rj.a.a.d("remote_force_masking", Boolean.TRUE);
        }
        return lfVar;
    }
}
