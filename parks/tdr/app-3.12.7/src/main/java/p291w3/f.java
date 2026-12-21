package p291w3;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p317y3.c;

/* JADX INFO: compiled from: MultiTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f<T> implements l<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<? extends l<T>> f57962b;

    @SafeVarargs
    public f(l<T>... lVarArr) {
        if (lVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f57962b = Arrays.asList(lVarArr);
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        Iterator<? extends l<T>> it = this.f57962b.iterator();
        while (it.hasNext()) {
            it.next().a(messageDigest);
        }
    }

    @Override // p291w3.l
    public c<T> b(Context context, c<T> cVar, int i10, int i11) {
        Iterator<? extends l<T>> it = this.f57962b.iterator();
        c<T> cVar2 = cVar;
        while (it.hasNext()) {
            c<T> cVarB = it.next().b(context, cVar2, i10, i11);
            if (cVar2 != null && !cVar2.equals(cVar) && !cVar2.equals(cVarB)) {
                cVar2.b();
            }
            cVar2 = cVarB;
        }
        return cVar2;
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f57962b.equals(((f) obj).f57962b);
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        return this.f57962b.hashCode();
    }
}
