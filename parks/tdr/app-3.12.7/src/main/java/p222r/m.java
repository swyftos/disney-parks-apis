package p222r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p261u.O;

/* JADX INFO: compiled from: OutputSizesCorrector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExtraSupportedOutputSizeQuirk f50919b = (ExtraSupportedOutputSizeQuirk) b.b(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f50920c;

    public m(String str) {
        this.f50918a = str;
        this.f50920c = new e(str);
    }

    private void a(List<Size> list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f50919b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrC = extraSupportedOutputSizeQuirk.c(i10);
        if (sizeArrC.length > 0) {
            list.addAll(Arrays.asList(sizeArrC));
        }
    }

    private void c(List<Size> list, int i10) {
        List<Size> listA = this.f50920c.a(i10);
        if (listA.isEmpty()) {
            return;
        }
        list.removeAll(listA);
    }

    public Size[] b(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        a(arrayList, i10);
        c(arrayList, i10);
        if (arrayList.isEmpty()) {
            O.l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
