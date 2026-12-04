package p084r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.List;
import p112x.u0;

/* JADX INFO: compiled from: ResolutionCorrector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f19654a;

    public t() {
        this((ExtraCroppingQuirk) b.b(ExtraCroppingQuirk.class));
    }

    public List<Size> a(u0.b bVar, List<Size> list) {
        Size sizeC;
        ExtraCroppingQuirk extraCroppingQuirk = this.f19654a;
        if (extraCroppingQuirk == null || (sizeC = extraCroppingQuirk.c(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeC);
        for (Size size : list) {
            if (!size.equals(sizeC)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    t(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f19654a = extraCroppingQuirk;
    }
}
