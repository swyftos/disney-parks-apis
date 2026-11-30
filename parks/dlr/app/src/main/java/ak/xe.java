package ak;

import android.view.View;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class xe {

    @NotNull
    public final ah a;

    @Nullable
    public final mk b;

    @NotNull
    public final di.g c;

    @NotNull
    public final cj.c d;

    public xe(ah ahVar, mk mkVar) {
        di.g gVar = di.g.a;
        Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(gVar, "xpfMasker");
        this.a = ahVar;
        this.b = mkVar;
        this.c = gVar;
        this.d = new cj.c("ForceMaskingResolver");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:60:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:32:0x007a->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:1: B:21:0x0054->B:65:?, LOOP_END, SYNTHETIC] */
    @NotNull
    public final lf a(@NotNull View view) {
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
                                        if (gj.y.a((String) it2.next(), strI)) {
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        } else if (gj.y.a((String) it.next(), strD)) {
                        }
                        z2 = true;
                    }
                } else {
                    listC = fullMasking.c();
                    if (listC instanceof Collection) {
                        it2 = listC.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (gj.y.a((String) it2.next(), strI)) {
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        it2 = listC.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (gj.y.a((String) it2.next(), strI)) {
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
                                            if (gj.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = listC.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (gj.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                ahVar.d = new ah.a(iHashCode, z2);
                                z = z2;
                            } else if (gj.y.a((String) it.next(), strD)) {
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
                                            if (gj.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = listC.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (gj.y.a((String) it2.next(), strI)) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                ahVar.d = new ah.a(iHashCode, z2);
                                z = z2;
                            } else if (gj.y.a((String) it.next(), strD)) {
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
            tj.a.a.d("remote_force_masking", Boolean.TRUE);
        }
        return lfVar;
    }
}
