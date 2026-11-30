package com.snap.camerakit;

import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/a;", "Ldk0/k;", "Lcom/snap/camerakit/a$a;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/a$a;)Ljava/io/Closeable;", "a", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a extends k {

    /* JADX INFO: renamed from: com.snap.camerakit.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/snap/camerakit/a$a;", "", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/a$a$a;", "onFrameAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "", "d", "()I", "sampleRate", "e", "channels", "f", "bufferSize", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface InterfaceC0015a {

        /* JADX INFO: renamed from: com.snap.camerakit.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/a$a$a;", "", "", "c", "()V", "", "getBuffer", "()[B", "buffer", "", "a", "()I", "samplesCount", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public interface InterfaceC0016a {
            int a();

            void c();

            byte[] getBuffer();
        }

        Closeable a(Consumer<InterfaceC0016a> onFrameAvailable);

        int d();

        int e();

        int f();
    }

    Closeable connectInput(InterfaceC0015a input);
}
