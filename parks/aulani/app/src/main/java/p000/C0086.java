package p000;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήήήςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0019\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\u0001*\u0002H\b¢\u0006\u0002\u0010\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/assaabloy/mobilekeys/common/internal/util/Resources;", "Ljava/io/Closeable;", "()V", "resources", "", "close", "", "use", "T", "(Ljava/io/Closeable;)Ljava/io/Closeable;", "common-utils"}, k = 1, mv = {1, 1, 16})
public final class C0086 implements Closeable {

    /* JADX INFO: renamed from: ч04470447ччч0447, reason: contains not printable characters */
    private List<Closeable> f417044704470447 = new ArrayList();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        List<Closeable> list = this.f417044704470447;
        Throwable th = null;
        if (!list.isEmpty()) {
            ListIterator<Closeable> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                try {
                    listIterator.previous().close();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ѼѼѼ047C047CѼѼ, reason: contains not printable characters */
    public final <T extends Closeable> T m635047C047C(T t) {
        Intrinsics.checkParameterIsNotNull(t, C0441.m1557040F040F040F040F("B\u0012\u0005\u0005\u000e=\u000e\u000b{", (char) (C0418.m1516046D046D046D() ^ 1672317529), (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0420.m1522046D046D() ^ 831682818)));
        this.f417044704470447.add(t);
        return t;
    }
}
