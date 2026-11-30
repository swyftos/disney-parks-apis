package h5;

import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i extends e<i> {
    private j B;
    private float C;
    private boolean D;

    public i(g gVar) {
        super(gVar);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
    }

    private void x() {
        j jVar = this.B;
        if (jVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dB = jVar.b();
        if (dB > this.f16739g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dB < this.f16740h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // h5.e
    void p(float f6) {
    }

    @Override // h5.e
    public void q() {
        x();
        this.B.i(g());
        super.q();
    }

    @Override // h5.e
    boolean s(long j6) {
        if (this.D) {
            float f6 = this.C;
            if (f6 != Float.MAX_VALUE) {
                this.B.g(f6);
                this.C = Float.MAX_VALUE;
            }
            this.f16734b = this.B.b();
            this.f16733a = 0.0f;
            this.D = false;
            return true;
        }
        if (this.C != Float.MAX_VALUE) {
            long j7 = j6 / 2;
            e.p pVarJ = this.B.j(this.f16734b, this.f16733a, j7);
            this.B.g(this.C);
            this.C = Float.MAX_VALUE;
            e.p pVarJ2 = this.B.j(pVarJ.f16748a, pVarJ.f16749b, j7);
            this.f16734b = pVarJ2.f16748a;
            this.f16733a = pVarJ2.f16749b;
        } else {
            e.p pVarJ3 = this.B.j(this.f16734b, this.f16733a, j6);
            this.f16734b = pVarJ3.f16748a;
            this.f16733a = pVarJ3.f16749b;
        }
        float fMax = Math.max(this.f16734b, this.f16740h);
        this.f16734b = fMax;
        float fMin = Math.min(fMax, this.f16739g);
        this.f16734b = fMin;
        if (!w(fMin, this.f16733a)) {
            return false;
        }
        this.f16734b = this.B.b();
        this.f16733a = 0.0f;
        return true;
    }

    public void t(float f6) {
        if (h()) {
            this.C = f6;
            return;
        }
        if (this.B == null) {
            this.B = new j(f6);
        }
        this.B.g(f6);
        q();
    }

    public boolean u() {
        return this.B.f16753b > 0.0d;
    }

    public j v() {
        return this.B;
    }

    boolean w(float f6, float f7) {
        return this.B.e(f6, f7);
    }

    public i y(j jVar) {
        this.B = jVar;
        return this;
    }

    public void z() {
        if (!u()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!e().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f16738f) {
            this.D = true;
        }
    }

    public <K> i(K k6, f<K> fVar) {
        super(k6, fVar);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
    }

    public <K> i(K k6, f<K> fVar, float f6) {
        super(k6, fVar);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
        this.B = new j(f6);
    }
}
