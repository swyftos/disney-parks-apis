package p066n;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import com.google.common.util.concurrent.f;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: n.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface InterfaceC1220b1 {
    void a(List<i> list);

    boolean b();

    void c();

    void close();

    f<Void> d(boolean z4);

    List<i> e();

    w f();

    void g(w wVar);

    void h(Map<DeferrableSurface, Long> map);

    f<Void> i(w wVar, CameraDevice cameraDevice, H1.a aVar);
}
