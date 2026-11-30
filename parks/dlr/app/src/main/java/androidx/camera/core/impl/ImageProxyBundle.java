package androidx.camera.core.impl;

import androidx.camera.core.ImageProxy;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface ImageProxyBundle {
    List<Integer> getCaptureIds();

    com.google.common.util.concurrent.p<ImageProxy> getImageProxy(int i6);
}
