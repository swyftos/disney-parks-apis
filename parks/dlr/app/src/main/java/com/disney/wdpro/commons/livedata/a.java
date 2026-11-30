package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.m0;
import com.disney.wdpro.commons.t;
import com.google.common.util.concurrent.n;
import com.google.common.util.concurrent.r;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class a<T> extends m0<t<T>> {

    /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.a$a, reason: collision with other inner class name */
    class C0014a implements com.google.common.util.concurrent.h<T> {

        /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.a$a$a, reason: collision with other inner class name */
        class C0015a extends t<T> {
            C0015a() {
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.a$a$b */
        class b extends t<T> {
            b() {
            }
        }

        C0014a() {
        }

        public void onFailure(Throwable th) {
            b bVar = new b();
            bVar.setException(th);
            a.this.postValue(bVar);
        }

        public void onSuccess(T t) {
            C0015a c0015a = new C0015a();
            c0015a.setResult(t);
            a.this.postValue(c0015a);
        }
    }

    public a(Future<T> future) {
        com.google.common.util.concurrent.i.a(n.a(future), new C0014a(), r.a());
    }
}
