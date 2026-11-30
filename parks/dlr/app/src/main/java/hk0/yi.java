package hk0;

import android.media.MediaFormat;
import android.os.Handler;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class yi implements wk, zi {
    public final jf a;
    public final go b;
    public final Handler c;
    public final Function2 d;
    public final Lazy e;
    public final Lazy f;
    public bn g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;
    public boolean l;
    public final ArrayList m;
    public MediaFormat n;
    public final k5 o;
    public long p;
    public long q;
    public final AtomicBoolean r;
    public int s;
    public int t;
    public int u;

    public /* synthetic */ yi(jf jfVar, go goVar, Handler handler) {
        this(jfVar, goVar, handler, gk.l);
    }

    public static final boolean c(yi yiVar, int i) {
        yiVar.getClass();
        return (i & 2) != 0;
    }

    public static final boolean d(yi yiVar, int i) {
        yiVar.getClass();
        return (i & 1) != 0;
    }

    public final void a(final boolean z) throws in {
        kg kgVarE = e();
        kgVarE.a.getClass();
        m3.b("touching codec at signalEndOfInputStream", new Object[0]);
        try {
            kgVarE.s.c.set(true);
            kgVarE.c.e();
            this.c.postDelayed(new Runnable() { // from class: hk0.xi
                @Override // java.lang.Runnable
                public final void run() {
                    yi.b(z, this);
                }
            }, 5000L);
        } catch (Exception e) {
            throw kgVarE.e(il.CODEC_OTHER_OPERATIONS, e.getMessage(), e);
        }
    }

    public abstract kg e();

    public final m3 f() {
        return (m3) this.e.getValue();
    }

    @Override // hk0.wk
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final vp b() {
        return (vp) this.i.getValue();
    }

    public final void h() throws Exception {
        yh.a.d("AsyncEncoder#release");
        Function0[] actions = {new v9(this), new ta(this), new sb(this), new rc(this), new xd(this)};
        Intrinsics.checkNotNullParameter(actions, "actions");
        Exception exc = null;
        for (int i = 0; i < 5; i++) {
            try {
                actions[i].invoke();
            } catch (Exception e) {
                Object[] args = new Object[0];
                Intrinsics.checkNotNullParameter(args, "args");
                if (exc == null) {
                    exc = e;
                }
            }
        }
        if (exc != null) {
            throw exc;
        }
    }

    public yi(jf mediaTransaction, go encoderConfiguration, Handler handler, Function2 outputTimestampModifier) {
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        Intrinsics.checkNotNullParameter(encoderConfiguration, "encoderConfiguration");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(outputTimestampModifier, "outputTimestampModifier");
        this.a = mediaTransaction;
        this.b = encoderConfiguration;
        this.c = handler;
        this.d = outputTimestampModifier;
        this.e = LazyKt.lazy(new f5(this));
        this.f = LazyKt.lazy(e4.l);
        this.h = LazyKt.lazy(d6.l);
        this.i = LazyKt.lazy(v7.l);
        this.j = LazyKt.lazy(v8.l);
        this.l = true;
        this.m = new ArrayList();
        this.o = new k5(5);
        this.q = -1L;
        this.r = new AtomicBoolean(false);
    }

    public static final void b(boolean z, yi this$0) {
        int size;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            vp vpVarB = this$0.b();
            if (vpVarB.f && vpVarB.g == null) {
                return;
            }
            vp vpVarB2 = this$0.b();
            StringBuilder sb = new StringBuilder("Encoder is not completed after receiving EOS signal! lastKeyFrameTimeUs=");
            sb.append(this$0.p);
            sb.append(", recent ");
            k5 k5Var = this$0.o;
            synchronized (k5Var) {
                size = k5Var.b.size();
            }
            sb.append(size);
            sb.append(" outputs=");
            sb.append(this$0.o);
            vpVarB2.onError(new wj(sb.toString()));
            this$0.b().onComplete();
        }
    }
}
