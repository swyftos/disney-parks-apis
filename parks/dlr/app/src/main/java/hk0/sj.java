package hk0;

import android.media.MediaFormat;
import android.view.Surface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sj extends en {
    public final m3 t;
    public Surface u;

    public sj(jf jfVar, go goVar) {
        super(jfVar.a("RecordVideo"), goVar, q1.g(goVar.a()) != 1, true);
        this.t = new m3("RecordingVideoEncoder", jfVar);
    }

    public static /* synthetic */ String i(String str) {
        return str;
    }

    @Override // hk0.uk
    public final String a() {
        return this.t.a;
    }

    @Override // hk0.en, hk0.uk
    public final void d() {
        this.t.getClass();
        m3.b("release", new Object[0]);
        super.d();
        try {
            Surface surface = this.u;
            if (surface != null) {
                surface.release();
                this.u = null;
            }
        } catch (Exception unused) {
            this.t.getClass();
            m3.c("error while release", new Object[0]);
        }
    }

    @Override // hk0.en
    public final q6 e(MediaFormat mediaFormat) {
        MediaFormat mediaFormat2;
        if (!((w3) this.e).w()) {
            return ((w3) this.e).f(mediaFormat);
        }
        w3 w3Var = (w3) this.e;
        synchronized (w3Var) {
            w3Var.w();
            mediaFormat2 = w3Var.j;
        }
        if (!q1.b(mediaFormat, mediaFormat2)) {
            String str = String.format("addOrRetrieveMuxerTrack with different formats: %s, %s", mediaFormat, ((w3) this.e).u());
            this.t.getClass();
            m3.b(str, new Object[0]);
        }
        return q6.VIDEO;
    }

    public final void j() {
        this.d.getClass();
        m3.b("config encoder", new Object[0]);
        this.f.h();
        l();
    }

    public final void k() {
        this.d.getClass();
        m3.b("config encoder", new Object[0]);
        this.f.h();
    }

    public final void l() throws in {
        if (this.u != null) {
            m3 m3Var = this.t;
            final String str = "input surface is created already";
            Function0 message = new Function0() { // from class: hk0.rj
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return sj.i(str);
                }
            };
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return;
        }
        kg kgVar = this.f;
        kgVar.a.getClass();
        m3.b("touching codec at createInputSurface", new Object[0]);
        try {
            this.u = kgVar.c.d();
        } catch (Exception e) {
            throw kgVar.e(il.CODEC_OTHER_OPERATIONS, e.getMessage(), e);
        }
    }
}
