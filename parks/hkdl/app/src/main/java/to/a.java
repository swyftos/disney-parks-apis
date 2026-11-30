package to;

import androidx.lifecycle.m0;
import com.disney.wdpro.commons.t;
import com.google.common.util.concurrent.n;
import com.google.common.util.concurrent.r;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a<T> extends m0<t<T>> {

    /* JADX INFO: renamed from: to.a$a, reason: collision with other inner class name */
    class C0132a implements com.google.common.util.concurrent.h<T> {

        /* JADX INFO: renamed from: to.a$a$a, reason: collision with other inner class name */
        class C0133a extends t<T> {
            C0133a() {
            }
        }

        /* JADX INFO: renamed from: to.a$a$b */
        class b extends t<T> {
            b() {
            }
        }

        C0132a() {
        }

        public void onFailure(Throwable th) {
            b bVar = new b();
            bVar.setException(th);
            a.this.postValue(bVar);
        }

        public void onSuccess(T t) {
            C0133a c0133a = new C0133a();
            c0133a.setResult(t);
            a.this.postValue(c0133a);
        }
    }

    public a(Future<T> future) {
        com.google.common.util.concurrent.i.a(n.a(future), new C0132a(), r.a());
    }
}
