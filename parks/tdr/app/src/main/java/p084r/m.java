package p084r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p098u.O;

/* JADX INFO: compiled from: OutputSizesCorrector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExtraSupportedOutputSizeQuirk f19641b = (ExtraSupportedOutputSizeQuirk) b.b(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f19642c;

    public m(String str) {
        this.f19640a = str;
        this.f19642c = new e(str);
    }

    private void a(List<Size> list, int i5) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f19641b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrC = extraSupportedOutputSizeQuirk.c(i5);
        if (sizeArrC.length > 0) {
            list.addAll(Arrays.asList(sizeArrC));
        }
    }

    private void c(List<Size> list, int i5) {
        List<Size> listA = this.f19642c.a(i5);
        if (listA.isEmpty()) {
            return;
        }
        list.removeAll(listA);
    }

    public Size[] b(Size[] sizeArr, int i5) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        a(arrayList, i5);
        c(arrayList, i5);
        if (arrayList.isEmpty()) {
            O.l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
