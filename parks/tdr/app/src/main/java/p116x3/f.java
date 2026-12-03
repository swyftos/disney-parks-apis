package p116x3;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p126z3.c;

/* JADX INFO: compiled from: MultiTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f<T> implements l<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<? extends l<T>> f21386b;

    @SafeVarargs
    public f(l<T>... lVarArr) {
        if (lVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f21386b = Arrays.asList(lVarArr);
    }

    @Override // p116x3.l
    public c<T> a(Context context, c<T> cVar, int i5, int i6) {
        Iterator<? extends l<T>> it = this.f21386b.iterator();
        c<T> cVar2 = cVar;
        while (it.hasNext()) {
            c<T> cVarA = it.next().a(context, cVar2, i5, i6);
            if (cVar2 != null && !cVar2.equals(cVar) && !cVar2.equals(cVarA)) {
                cVar2.b();
            }
            cVar2 = cVarA;
        }
        return cVar2;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        Iterator<? extends l<T>> it = this.f21386b.iterator();
        while (it.hasNext()) {
            it.next().b(messageDigest);
        }
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f21386b.equals(((f) obj).f21386b);
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        return this.f21386b.hashCode();
    }
}
