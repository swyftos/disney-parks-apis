package com.snap.camerakit;

import android.graphics.Rect;
import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/f;", "Ldk0/k;", "Lcom/snap/camerakit/f$a;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/f$a;)Ljava/io/Closeable;", "a", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface f extends k {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/f$a;", "", "Lcom/snap/camerakit/common/Consumer;", "Landroid/graphics/Rect;", "onSafeRenderAreaAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        Closeable a(Consumer<Rect> onSafeRenderAreaAvailable);
    }

    Closeable connectInput(a input);
}
