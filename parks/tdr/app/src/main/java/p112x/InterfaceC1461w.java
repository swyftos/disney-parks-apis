package p112x;

import android.content.Context;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.AbstractC0799a;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.x;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: x.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface InterfaceC1461w {

    /* JADX INFO: renamed from: x.w$a */
    /* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
    public interface a {
        InterfaceC1461w a(Context context, Object obj, Set<String> set) throws InitializationException;
    }

    Pair<Map<D<?>, x>, Map<AbstractC0799a, x>> a(int i5, String str, List<AbstractC0799a> list, Map<D<?>, List<Size>> map, boolean z4, boolean z5);

    u0 b(int i5, String str, int i6, Size size);
}
