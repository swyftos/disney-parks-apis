package mk0;

import com.squareup.moshi.h;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b<T> extends h<T> {
    private final h<T> a;

    public b(h<T> hVar) {
        this.a = hVar;
    }

    @Override // com.squareup.moshi.h
    public T fromJson(m mVar) throws IOException {
        return mVar.b0() == m.b.NULL ? (T) mVar.V() : this.a.fromJson(mVar);
    }

    @Override // com.squareup.moshi.h
    public void toJson(s sVar, T t) throws IOException {
        if (t == null) {
            sVar.V();
        } else {
            this.a.toJson(sVar, t);
        }
    }

    public String toString() {
        return this.a + ".nullSafe()";
    }
}
