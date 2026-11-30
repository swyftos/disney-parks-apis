package androidx.media3.exoplayer.offline;

import android.util.SparseArray;
import com.google.common.base.p;
import java.util.concurrent.Executor;
import s6.l;
import x5.r;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements l {
    private final d6.c.c a;
    private final Executor b;
    private final SparseArray<k> c = new SparseArray<>();

    public b(d6.c.c cVar, Executor executor) {
        this.a = (d6.c.c) p.s(cVar);
        this.b = (Executor) p.s(executor);
    }

    private h b(DownloadRequest downloadRequest, int i) {
        k kVarD = d(i, this.a);
        r rVarA = new r.c().i(downloadRequest.b).f(downloadRequest.d).b(downloadRequest.f).a();
        DownloadRequest.TimeRange timeRange = downloadRequest.i;
        if (timeRange != null) {
            kVarD.b(timeRange.a).c(downloadRequest.i.b);
        }
        return kVarD.d(this.b).a(rVarA);
    }

    private static k c(Class<? extends k> cls, d6.c.c cVar) {
        try {
            return cls.getConstructor(d6.c.c.class).newInstance(cVar);
        } catch (Exception e) {
            throw new IllegalStateException("Downloader factory missing", e);
        }
    }

    private k d(int i, d6.c.c cVar) {
        if (t0.q(this.c, i)) {
            return this.c.get(i);
        }
        try {
            return e(i, cVar);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Module missing for content type " + i, e);
        }
    }

    private k e(int i, d6.c.c cVar) throws ClassNotFoundException {
        k kVarC;
        if (i == 0) {
            kVarC = c(k6.b.C0200b.class.asSubclass(k.class), cVar);
        } else if (i == 1) {
            kVarC = c(y6.a.b.class.asSubclass(k.class), cVar);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unsupported type: " + i);
            }
            kVarC = c(n6.a.b.class.asSubclass(k.class), cVar);
        }
        this.c.put(i, kVarC);
        return kVarC;
    }

    @Override // s6.l
    public h a(DownloadRequest downloadRequest) {
        int iD0 = t0.D0(downloadRequest.b, downloadRequest.c);
        if (iD0 == 0 || iD0 == 1 || iD0 == 2) {
            return b(downloadRequest, iD0);
        }
        if (iD0 == 4) {
            DownloadRequest.ByteRange byteRange = downloadRequest.h;
            return new i(new r.c().i(downloadRequest.b).b(downloadRequest.f).a(), this.a, this.b, byteRange != null ? byteRange.a : 0L, byteRange != null ? byteRange.b : -1L);
        }
        throw new IllegalArgumentException("Unsupported type: " + iD0);
    }
}
