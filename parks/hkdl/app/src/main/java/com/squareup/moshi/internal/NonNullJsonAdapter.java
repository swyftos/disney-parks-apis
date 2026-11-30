package com.squareup.moshi.internal;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class NonNullJsonAdapter<T> extends JsonAdapter<T> {
    private final JsonAdapter<T> delegate;

    public NonNullJsonAdapter(JsonAdapter<T> jsonAdapter) {
        this.delegate = jsonAdapter;
    }

    public JsonAdapter<T> delegate() {
        return this.delegate;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public T fromJson(i iVar) throws IOException {
        if (iVar.S() != i.b.NULL) {
            return this.delegate.fromJson(iVar);
        }
        throw new f("Unexpected null at " + iVar.getPath());
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, T t) throws IOException {
        if (t != null) {
            this.delegate.toJson(oVar, t);
            return;
        }
        throw new f("Unexpected null at " + oVar.getPath());
    }

    public String toString() {
        return this.delegate + ".nonNull()";
    }
}
