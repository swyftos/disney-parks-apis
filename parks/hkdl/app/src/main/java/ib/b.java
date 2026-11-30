package ib;

import kotlin.Metadata;
import okio.a0;
import okio.g0;
import okio.h;
import okio.s;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Leb/s;", "source", "", "enforceMinimumFrameDelay", "a", "(Leb/s;Z)Leb/s;", "coil-gif_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final s a(s sVar, boolean z) {
        return (z && hb.d.c(h.a, sVar.source())) ? g0.c(a0.c(new a(sVar.source())), sVar.getFileSystem(), null, 4, null) : sVar;
    }
}
