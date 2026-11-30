package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.m0;
import com.disney.wdpro.commons.t;
import com.google.common.util.concurrent.n;
import com.google.common.util.concurrent.r;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes35.dex */
public class a<T> extends m0<t<T>> {

    /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.a$a, reason: collision with other inner class name */
    class C0006a implements com.google.common.util.concurrent.h<T> {

        /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.a$a$a, reason: collision with other inner class name */
        class C0007a extends t<T> {
            C0007a() {
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.a$a$b */
        class b extends t<T> {
            b() {
            }
        }

        C0006a() {
        }

        public void onFailure(Throwable th) {
            b bVar = new b();
            bVar.setException(th);
            a.this.postValue(bVar);
        }

        public void onSuccess(T t) {
            C0007a c0007a = new C0007a();
            c0007a.setResult(t);
            a.this.postValue(c0007a);
        }
    }

    public a(Future<T> future) {
        com.google.common.util.concurrent.i.a(n.a(future), new C0006a(), r.a());
    }
}
