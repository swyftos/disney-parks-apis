package com.snap.camerakit.internal;

import android.media.AudioRecord;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e12 implements dk0.t {
    public final ExecutorService a;
    public final hc b;

    public e12(ExecutorService executorService) {
        xg1 xg1Var = xg1.i;
        vc0.j(executorService, "executorService");
        this.a = executorService;
        this.b = xg1Var;
    }

    public static final void c(com.snap.camerakit.a.a.a aVar) {
    }

    public static final void d(Closeable closeable, Future future, AtomicBoolean atomicBoolean, AudioRecord audioRecord) throws IOException {
        vc0.j(closeable, "$inputAttachment");
        vc0.j(atomicBoolean, "$isClosed");
        vc0.j(audioRecord, "$audioRecord");
        closeable.close();
        future.cancel(true);
        if (atomicBoolean.compareAndSet(false, true)) {
            audioRecord.stop();
            audioRecord.release();
        }
    }

    public static final void e(AtomicBoolean atomicBoolean, AudioRecord audioRecord, ei4 ei4Var, af1 af1Var) {
        vc0.j(atomicBoolean, "$isClosed");
        vc0.j(audioRecord, "$audioRecord");
        vc0.j(ei4Var, "$audioFormat");
        vc0.j(af1Var, "$onFrameAvailableConsumer");
        if (atomicBoolean.get()) {
            throw new IllegalStateException("Closed already");
        }
        audioRecord.startRecording();
        int i = ei4Var.a;
        byte[] bArr = new byte[i];
        do {
            int i2 = audioRecord.read(bArr, 0, i);
            ((Consumer) af1Var.a).accept(dk0.a.a(bArr, i2 / 2));
            if (i2 <= 0) {
                return;
            }
        } while (!atomicBoolean.get());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Closeable a(com.snap.camerakit.a aVar) {
        vc0.j(aVar, "processor");
        y56 y56Var = (y56) this.b.a();
        final ei4 ei4Var = (ei4) y56Var.a;
        final AudioRecord audioRecord = (AudioRecord) y56Var.b;
        final af1 af1Var = new af1();
        af1Var.a = new Consumer() { // from class: com.snap.camerakit.internal.b12
            public final void accept(Object obj) {
                e12.c((com.snap.camerakit.a.a.a) obj);
            }
        };
        final Closeable closeableConnectInput = aVar.connectInput(new br1(ei4Var, af1Var));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Future<?> futureSubmit = this.a.submit(new Runnable() { // from class: com.snap.camerakit.internal.c12
            @Override // java.lang.Runnable
            public final void run() {
                e12.e(atomicBoolean, audioRecord, ei4Var, af1Var);
            }
        });
        return new Closeable() { // from class: com.snap.camerakit.internal.d12
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                e12.d(closeableConnectInput, futureSubmit, atomicBoolean, audioRecord);
            }
        };
    }
}
