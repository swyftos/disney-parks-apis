package rg;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sg.Size;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0005*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\u0002*\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/bumptech/glide/n;", "", "Lsg/i;", "c", "(Lcom/bumptech/glide/n;)Lsg/i;", "", "b", "(Lcom/bumptech/glide/n;)Z", "Lu3/b;", "a", "(J)Lsg/i;", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class f {
    public static final Size a(long j) {
        boolean zH = u3.b.h(j);
        int iK = LinearLayoutManager.INVALID_OFFSET;
        int iL = zH ? u3.b.l(j) : Integer.MIN_VALUE;
        if (u3.b.g(j)) {
            iK = u3.b.k(j);
        }
        if (sg.c.c(iL) && sg.c.c(iK)) {
            return new Size(iL, iK);
        }
        return null;
    }

    public static final boolean b(n<? extends Object> nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return sg.c.c(nVar.v()) && sg.c.c(nVar.u());
    }

    public static final Size c(n<? extends Object> nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (b(nVar)) {
            return new Size(nVar.v(), nVar.u());
        }
        return null;
    }
}
