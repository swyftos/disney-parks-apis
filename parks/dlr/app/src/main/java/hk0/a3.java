package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a3 extends wg {
    public final /* synthetic */ yi a;

    public a3(yi yiVar) {
        this.a = yiVar;
    }

    @Override // hk0.wg
    public final void a(MediaCodec codec, int i) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        yi yiVar = this.a;
        if (yiVar.s == 0) {
            m3 m3VarF = yiVar.f();
            gn message = gn.l;
            m3VarF.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
        }
        yi yiVar2 = this.a;
        yiVar2.s++;
        ((vp) yiVar2.h.getValue()).onNext(new yd(new bk(this.a.e(), i)));
    }

    @Override // hk0.wg
    public final void b(MediaCodec codec, int i, MediaCodec.BufferInfo info) {
        int size;
        MediaFormat mediaFormat;
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(info, "info");
        yi yiVar = this.a;
        yiVar.getClass();
        ((r8) yiVar.j.getValue()).onNext(Unit.INSTANCE);
        if (info.flags != 0) {
            m3 m3VarF = this.a.f();
            io message = new io(info, this.a);
            m3VarF.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
        }
        long j = info.presentationTimeUs;
        Exception exc = null;
        if (info.size > 0 && !yi.c(this.a, info.flags)) {
            yi yiVar2 = this.a;
            int i2 = yiVar2.u;
            int i3 = yiVar2.b.d;
            if (i2 < i3 || !(i3 == 0 || yiVar2.t != 0 || yi.d(yiVar2, info.flags))) {
                m3 m3VarF2 = this.a.f();
                gp message2 = new gp(info, this.a);
                m3VarF2.getClass();
                Intrinsics.checkNotNullParameter(message2, "message");
                yi yiVar3 = this.a;
                yiVar3.u++;
                Function0[] actions = {new c2(yiVar3, i)};
                Intrinsics.checkNotNullParameter(actions, "actions");
                try {
                    actions[0].invoke();
                } catch (Exception e) {
                    exc = e;
                    Object[] args = new Object[0];
                    Intrinsics.checkNotNullParameter(args, "args");
                }
                if (exc != null) {
                    this.a.b().onError(exc);
                }
                yi yiVar4 = this.a;
                if (yiVar4.u == yiVar4.b.d) {
                    m3 m3VarF3 = yiVar4.f();
                    zf message3 = new zf(yiVar4);
                    m3VarF3.getClass();
                    Intrinsics.checkNotNullParameter(message3, "message");
                    Bundle bundle = new Bundle();
                    bundle.putInt("request-sync", 0);
                    yiVar4.e().j(bundle);
                    return;
                }
                return;
            }
            yi yiVar5 = this.a;
            if (yiVar5.q == -1) {
                yiVar5.q = info.presentationTimeUs;
            }
            yiVar5.b.getClass();
            info.presentationTimeUs = ((Number) this.a.d.invoke(Long.valueOf(info.presentationTimeUs), Long.valueOf(j))).longValue();
        }
        yi yiVar6 = this.a;
        int i4 = yiVar6.b.d;
        if (i4 != 0 && !yiVar6.k && yiVar6.u >= i4 && (mediaFormat = yiVar6.n) != null) {
            e(mediaFormat);
        }
        el elVar = new el(this.a.e(), i, info, j, this.a.q);
        this.a.o.e(elVar);
        int i5 = info.flags;
        if ((i5 & 4) != 0) {
            m3 m3VarF4 = this.a.f();
            a message4 = new a(this.a);
            m3VarF4.getClass();
            Intrinsics.checkNotNullParameter(message4, "message");
            Function0[] actions2 = {new c2(this.a, i)};
            Intrinsics.checkNotNullParameter(actions2, "actions");
            try {
                actions2[0].invoke();
            } catch (Exception e2) {
                exc = e2;
                Object[] args2 = new Object[0];
                Intrinsics.checkNotNullParameter(args2, "args");
            }
            if (exc != null) {
                this.a.b().onError(exc);
            }
            if (this.a.r.getAndSet(false)) {
                return;
            }
            this.a.b().onComplete();
            ((vp) this.a.h.getValue()).onComplete();
            return;
        }
        if (yi.c(this.a, i5)) {
            yi yiVar7 = this.a;
            if (!yiVar7.l) {
                MediaFormat mediaFormat2 = yiVar7.b.b;
                String[] strArr = q1.a;
                Intrinsics.checkNotNullParameter(mediaFormat2, "<this>");
                Intrinsics.checkNotNullParameter(mediaFormat2, "<this>");
                Intrinsics.checkNotNullParameter(mediaFormat2, "<this>");
                String string = mediaFormat2.getString("mime");
                if ((string != null ? StringsKt.startsWith$default(string, "video/", false, 2, (Object) null) : false) && mediaFormat2.containsKey("width") && mediaFormat2.containsKey("height")) {
                    this.a.b.getClass();
                }
            }
            Function0[] actions3 = {new c2(this.a, i)};
            Intrinsics.checkNotNullParameter(actions3, "actions");
            try {
                actions3[0].invoke();
            } catch (Exception e3) {
                exc = e3;
                Object[] args3 = new Object[0];
                Intrinsics.checkNotNullParameter(args3, "args");
            }
            if (exc != null) {
                this.a.b().onError(exc);
            }
        } else {
            yi yiVar8 = this.a;
            if (yiVar8.b.g <= 0 || yiVar8.k) {
                yiVar8.t++;
                yiVar8.b().onNext(new yd(elVar));
            } else {
                yiVar8.m.add(elVar);
                int size2 = this.a.m.size();
                yi yiVar9 = this.a;
                if (size2 > yiVar9.b.g) {
                    vp vpVarG = yiVar9.b();
                    StringBuilder sb = new StringBuilder("Encoder is cached too much output data before format changed, cache size:");
                    sb.append(this.a.m.size());
                    sb.append("lastKeyFrameTimeUs=");
                    sb.append(this.a.p);
                    sb.append(", recent ");
                    k5 k5Var = this.a.o;
                    synchronized (k5Var) {
                        size = k5Var.b.size();
                    }
                    sb.append(size);
                    sb.append(" outputs=");
                    sb.append(this.a.o);
                    vpVarG.onError(new wj(sb.toString()));
                    this.a.b().onComplete();
                }
            }
        }
        if (yi.d(this.a, info.flags)) {
            this.a.p = info.presentationTimeUs;
            return;
        }
        yi yiVar10 = this.a;
        long j2 = yiVar10.b.f;
        if (j2 == -1 || info.presentationTimeUs - yiVar10.p < j2 * 1000) {
            return;
        }
        m3 m3VarF5 = yiVar10.f();
        zf message5 = new zf(yiVar10);
        m3VarF5.getClass();
        Intrinsics.checkNotNullParameter(message5, "message");
        Bundle bundle2 = new Bundle();
        bundle2.putInt("request-sync", 0);
        yiVar10.e().j(bundle2);
    }

    @Override // hk0.wg
    public final void c(MediaCodec codec, MediaFormat format) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(format, "format");
        m3 m3VarF = this.a.f();
        a0 message = new a0(format);
        m3VarF.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        yi yiVar = this.a;
        if (yiVar.b.d == 0) {
            e(format);
            return;
        }
        m3 m3VarF2 = yiVar.f();
        d1 message2 = d1.l;
        m3VarF2.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
        this.a.n = format;
    }

    @Override // hk0.wg
    public final void d(MediaCodec codec, Exception throwable) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(throwable, "e");
        m3 m3VarF = this.a.f();
        im message = im.l;
        m3VarF.getClass();
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(message, "message");
        this.a.b().onError(throwable);
        this.a.b().onComplete();
        ((vp) this.a.h.getValue()).onError(throwable);
        ((vp) this.a.h.getValue()).onComplete();
    }

    public final void e(MediaFormat mediaFormat) {
        m3 m3VarF = this.a.f();
        gl message = new gl(mediaFormat);
        m3VarF.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        this.a.l = mediaFormat.containsKey("csd-0");
        this.a.b().onNext(new ue(mediaFormat));
        yi yiVar = this.a;
        yiVar.k = true;
        if (yiVar.b.g <= 0 || yiVar.m.isEmpty() || this.a.m.isEmpty()) {
            return;
        }
        yi yiVar2 = this.a;
        for (el elVar : yiVar2.m) {
            yiVar2.t++;
            yiVar2.b().onNext(new yd(elVar));
        }
        this.a.m.clear();
    }
}
