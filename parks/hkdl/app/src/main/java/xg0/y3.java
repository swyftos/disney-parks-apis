package xg0;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.microblink.blinkcard.hardware.camera.memory.BitmapCameraFrame;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public final class y3 implements h6 {
    public final t3 a;
    public final BitmapCameraFrame b;

    public y3(t3 t3Var) {
        this.a = t3Var;
        byte[] bArr = t3Var.a;
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray == null) {
            throw new RuntimeException("Failed to decode photo data!");
        }
        this.b = new BitmapCameraFrame(bitmapDecodeByteArray, t3Var.i, true);
    }

    @Override // xg0.h6
    public final long a() {
        return this.b.b;
    }

    @Override // xg0.h6
    public final void b() {
        this.b.b();
        this.a.b();
    }

    @Override // xg0.h6
    public final void c() {
    }

    @Override // xg0.h6
    public final long d() {
        return this.a.i;
    }

    @Override // xg0.h6
    public final double e() {
        this.b.getClass();
        return -1.0d;
    }

    @Override // xg0.h6
    public final void f(gg0.a aVar) {
        this.b.f = aVar;
    }

    @Override // xg0.h6
    public final void g(RectF rectF) {
        this.b.c = rectF;
        l2.c(rectF);
    }

    @Override // xg0.h6
    public final boolean h(long j) {
        return this.b.h(j);
    }
}
