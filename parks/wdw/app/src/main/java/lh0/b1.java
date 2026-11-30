package lh0;

import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 extends e3 {
    public HashMap e;
    public final /* synthetic */ f2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(f2 f2Var, j5 j5Var, int i) {
        super(j5Var, i);
        this.f = f2Var;
        this.e = null;
        this.e = new HashMap(i);
    }

    @Override // lh0.e3
    public final synchronized i6 a() {
        Camera1Frame camera1Frame;
        camera1Frame = (Camera1Frame) super.a();
        this.e.put(camera1Frame.a, camera1Frame);
        com.microblink.blinkcard.util.b.a(this.f, "Creating new camera preview frame", new Object[0]);
        return camera1Frame;
    }

    public final void finalize() throws Throwable {
        HashMap map = this.e;
        if (map != null) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                ((Camera1Frame) this.e.get((byte[]) it.next())).i();
            }
            this.e.clear();
        }
        this.e = null;
        super.finalize();
    }
}
