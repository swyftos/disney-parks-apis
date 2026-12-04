package androidx.media3.exoplayer.source;

import K0.InterfaceC0402i;
import S0.u1;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface w {

    /* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
    public interface a {
        w a(u1 u1Var);
    }

    void a();

    void b(long j5, long j6);

    void c();

    void d(InterfaceC0402i interfaceC0402i, Uri uri, Map<String, List<String>> map, long j5, long j6, p023e1.r rVar) throws IOException;

    int e(p023e1.I i5) throws IOException;

    long f();
}
