package com.squareup.moshi.internal;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class NullSafeJsonAdapter<T> extends JsonAdapter<T> {
    private final JsonAdapter<T> delegate;

    public NullSafeJsonAdapter(JsonAdapter<T> jsonAdapter) {
        this.delegate = jsonAdapter;
    }

    public JsonAdapter<T> delegate() {
        return this.delegate;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public T fromJson(i iVar) throws IOException {
        return iVar.S() == i.b.NULL ? (T) iVar.F() : this.delegate.fromJson(iVar);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, T t) throws IOException {
        if (t == null) {
            oVar.F();
        } else {
            this.delegate.toJson(oVar, t);
        }
    }

    public String toString() {
        return this.delegate + ".nullSafe()";
    }
}
