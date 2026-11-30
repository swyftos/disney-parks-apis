package ug;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g<T> implements m<T> {
    private final Collection<? extends m<T>> b;

    @SafeVarargs
    public g(m<T>... mVarArr) {
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.b = Arrays.asList(mVarArr);
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        Iterator<? extends m<T>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(messageDigest);
        }
    }

    @Override // ug.m
    public v<T> b(Context context, v<T> vVar, int i, int i2) {
        Iterator<? extends m<T>> it = this.b.iterator();
        v<T> vVar2 = vVar;
        while (it.hasNext()) {
            v<T> vVarB = it.next().b(context, vVar2, i, i2);
            if (vVar2 != null && !vVar2.equals(vVar) && !vVar2.equals(vVarB)) {
                vVar2.a();
            }
            vVar2 = vVarB;
        }
        return vVar2;
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.b.equals(((g) obj).b);
        }
        return false;
    }

    @Override // ug.f
    public int hashCode() {
        return this.b.hashCode();
    }
}
