package kb;

import ab.h0;
import ab.i0;
import kotlin.Metadata;
import okio.g0;
import p002wb.e0;
import rb.Options;
import rb.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkb/b;", "Lkb/c;", "Lab/h0;", "<init>", "()V", "data", "Lrb/q;", "options", "", "b", "(Lab/h0;Lrb/q;)Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements c<h0> {
    @Override // kb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(h0 data, Options options) {
        String strD;
        if (!e0.n(data) || !g.b(options) || (strD = i0.d(data)) == null) {
            return null;
        }
        Long lC = options.getFileSystem().metadata(g0.a.e(g0.b, strD, false, 1, (Object) null)).c();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(data);
        sb2.append('-');
        sb2.append(lC);
        return sb2.toString();
    }
}
