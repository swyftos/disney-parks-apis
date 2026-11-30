package dg0;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.microblink.blinkcard.hardware.camera.memory.BitmapCameraFrame;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class z3 implements i6 {
    public final u3 a;
    public final BitmapCameraFrame b;

    public z3(u3 u3Var) {
        this.a = u3Var;
        byte[] bArr = u3Var.a;
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray == null) {
            throw new RuntimeException("Failed to decode photo data!");
        }
        this.b = new BitmapCameraFrame(bitmapDecodeByteArray, u3Var.i, true);
    }

    @Override // dg0.i6
    public final long a() {
        return this.b.b;
    }

    @Override // dg0.i6
    public final void b() {
        this.b.b();
        this.a.b();
    }

    @Override // dg0.i6
    public final void c() {
    }

    @Override // dg0.i6
    public final long d() {
        return this.a.i;
    }

    @Override // dg0.i6
    public final double e() {
        this.b.getClass();
        return -1.0d;
    }

    @Override // dg0.i6
    public final void f(RectF rectF) {
        this.b.c = rectF;
        m2.c(rectF);
    }

    @Override // dg0.i6
    public final void g(mf0.a aVar) {
        this.b.f = aVar;
    }

    @Override // dg0.i6
    public final boolean h(long j) {
        return this.b.h(j);
    }
}
