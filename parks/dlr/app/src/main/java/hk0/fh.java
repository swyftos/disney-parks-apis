package hk0;

import android.media.AudioRecord;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fh implements Runnable {
    public final /* synthetic */ yk a;

    public fh(yk ykVar) {
        this.a = ykVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread.currentThread().setName("AudioRecordWrapperRunnable");
        AudioRecord audioRecord = this.a.f;
        if (audioRecord != null) {
            audioRecord.startRecording();
        }
        while (!this.a.d) {
            yk ykVar = this.a;
            AudioRecord audioRecord2 = ykVar.f;
            if (audioRecord2 != null) {
                int i = ykVar.a;
                byte[] bArr = new byte[i];
                int i2 = audioRecord2.read(bArr, 0, i);
                this.a.c.getClass();
                h5 h5Var = new h5(bArr, i2);
                Iterator it = this.a.b.entrySet().iterator();
                while (it.hasNext()) {
                    ((BlockingQueue) ((Map.Entry) it.next()).getValue()).add(h5Var);
                }
            }
        }
        AudioRecord audioRecord3 = this.a.f;
        if (audioRecord3 != null) {
            audioRecord3.stop();
        }
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
    }
}
