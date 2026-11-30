package com.newrelic.com.google.gson;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x<T> {

    class a extends x<T> {
        a() {
        }

        @Override // com.newrelic.com.google.gson.x
        public T b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return (T) x.this.b(aVar);
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        public void d(ii0.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.b0();
            } else {
                x.this.d(cVar, t);
            }
        }
    }

    public final x<T> a() {
        return new a();
    }

    public abstract T b(ii0.a aVar) throws IOException;

    public final k c(T t) {
        try {
            ei0.g gVar = new ei0.g();
            d(gVar, t);
            return gVar.g1();
        } catch (IOException e) {
            throw new l(e);
        }
    }

    public abstract void d(ii0.c cVar, T t) throws IOException;
}
