package p300x;

import android.content.Context;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.AbstractC2272a;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.x;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: x.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface InterfaceC5674w {

    /* JADX INFO: renamed from: x.w$a */
    /* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
    public interface a {
        InterfaceC5674w a(Context context, Object obj, Set<String> set) throws InitializationException;
    }

    Pair<Map<D<?>, x>, Map<AbstractC2272a, x>> a(int i10, String str, List<AbstractC2272a> list, Map<D<?>, List<Size>> map, boolean z10, boolean z11);

    u0 b(int i10, String str, int i11, Size size);
}
