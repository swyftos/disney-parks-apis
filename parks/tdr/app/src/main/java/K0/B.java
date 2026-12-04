package K0;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PreviewingVideoGraph.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface B extends K {

    /* JADX INFO: compiled from: PreviewingVideoGraph.java */
    public interface a {
        B a(Context context, C0401h c0401h, InterfaceC0404k interfaceC0404k, K.a aVar, Executor executor, List<n> list, long j5) throws VideoFrameProcessingException;
    }

    void d(long j5);
}
