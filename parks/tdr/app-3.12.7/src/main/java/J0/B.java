package J0;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PreviewingVideoGraph.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface B extends K {

    /* JADX INFO: compiled from: PreviewingVideoGraph.java */
    public interface a {
        B a(Context context, C0889h c0889h, InterfaceC0892k interfaceC0892k, K.a aVar, Executor executor, List<n> list, long j10) throws VideoFrameProcessingException;
    }

    void d(long j10);
}
