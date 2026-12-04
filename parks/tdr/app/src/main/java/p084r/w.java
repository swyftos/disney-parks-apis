package p084r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.Comparator;
import p117y.d;

/* JADX INFO: compiled from: SupportedRepeatingSurfaceSize.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Size f19657b = new Size(320, 240);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<Size> f19658c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RepeatingStreamConstraintForVideoRecordingQuirk f19659a = (RepeatingStreamConstraintForVideoRecordingQuirk) b.b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    public Size[] a(Size[] sizeArr) {
        if (this.f19659a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.c()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f19658c.compare(size, f19657b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
