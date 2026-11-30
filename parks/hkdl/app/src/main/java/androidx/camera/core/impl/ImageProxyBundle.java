package androidx.camera.core.impl;

import androidx.camera.core.ImageProxy;
import com.google.common.util.concurrent.p;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface ImageProxyBundle {
    List<Integer> getCaptureIds();

    p<ImageProxy> getImageProxy(int i6);
}
