package p222r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.Comparator;
import p313y.d;

/* JADX INFO: compiled from: SupportedRepeatingSurfaceSize.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Size f50935b = new Size(320, 240);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<Size> f50936c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RepeatingStreamConstraintForVideoRecordingQuirk f50937a = (RepeatingStreamConstraintForVideoRecordingQuirk) b.b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    public Size[] a(Size[] sizeArr) {
        if (this.f50937a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.c()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f50936c.compare(size, f50935b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
