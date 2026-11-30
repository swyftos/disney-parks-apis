package ak;

import android.util.SparseArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class n0 {

    @NotNull
    public final fj.e a;

    @NotNull
    public SparseArray<s> b;

    public n0(@NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = eVar;
        this.b = new SparseArray<>();
    }

    @NotNull
    public final ArrayList a(@NotNull MotionEvent motionEvent, long j) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        if (motionEvent.getPointerCount() > 1) {
            motionEvent.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 0; i < pointerCount; i++) {
                b(motionEvent.getPointerId(i), j, (int) motionEvent.getX(i), (int) motionEvent.getY(i));
            }
        } else {
            b(motionEvent.getPointerId(0), j, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        ArrayList arrayList = new ArrayList();
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return arrayList;
        }
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(this.b.valueAt(i2));
        }
        this.b = new SparseArray<>();
        return arrayList;
    }

    public final void b(int i, long j, int i2, int i3) {
        s sVar = this.b.get(i);
        if (sVar == null) {
            sVar = new s();
        }
        int iT = this.a.t(i2);
        int iT2 = this.a.t(i3);
        sVar.b.add(Long.valueOf(j));
        sVar.c.add(Integer.valueOf(iT));
        sVar.d.add(Integer.valueOf(iT2));
        this.b.put(i, sVar);
    }
}
