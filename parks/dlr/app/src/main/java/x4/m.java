package x4;

import android.annotation.SuppressLint;
import androidx.view.m0;
import androidx.view.p0;
import androidx.view.s0;
import wa.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class m {

    /* JADX INFO: Add missing generic type declarations: [In] */
    class a<In> implements s0<In> {
        Out a = null;
        final /* synthetic */ b b;
        final /* synthetic */ Object c;
        final /* synthetic */ q.a d;
        final /* synthetic */ p0 e;

        /* JADX INFO: renamed from: va.m$a$a, reason: collision with other inner class name */
        class RunnableC0323a implements Runnable {
            final /* synthetic */ Object a;

            RunnableC0323a(Object obj) {
                this.a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [Out, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.c) {
                    try {
                        ?? Apply = a.this.d.apply(this.a);
                        a aVar = a.this;
                        Out out = aVar.a;
                        if (out == 0 && Apply != 0) {
                            aVar.a = Apply;
                            aVar.e.postValue(Apply);
                        } else if (out != 0 && !out.equals(Apply)) {
                            a aVar2 = a.this;
                            aVar2.a = Apply;
                            aVar2.e.postValue(Apply);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        a(b bVar, Object obj, q.a aVar, p0 p0Var) {
            this.b = bVar;
            this.c = obj;
            this.d = aVar;
            this.e = p0Var;
        }

        @Override // androidx.view.s0
        public void onChanged(In in) {
            this.b.b(new RunnableC0323a(in));
        }
    }

    @SuppressLint({"LambdaLast"})
    public static <In, Out> m0<Out> a(m0<In> m0Var, q.a<In, Out> aVar, b bVar) {
        Object obj = new Object();
        p0 p0Var = new p0();
        p0Var.addSource(m0Var, new a(bVar, obj, aVar, p0Var));
        return p0Var;
    }
}
