package p222r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.List;
import p300x.u0;

/* JADX INFO: compiled from: ResolutionCorrector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f50932a;

    public t() {
        this((ExtraCroppingQuirk) b.b(ExtraCroppingQuirk.class));
    }

    public List<Size> a(u0.b bVar, List<Size> list) {
        Size sizeC;
        ExtraCroppingQuirk extraCroppingQuirk = this.f50932a;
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
        this.f50932a = extraCroppingQuirk;
    }
}
