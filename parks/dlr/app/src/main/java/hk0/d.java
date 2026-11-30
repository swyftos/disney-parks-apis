package hk0;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d implements v {
    public final ByteBuffer a;
    public final /* synthetic */ zn b;

    public d(zn znVar, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        this.b = znVar;
        this.a = byteBuffer;
    }

    @Override // hk0.v
    public final void a() {
        try {
            this.a.clear();
            this.b.e.a(this);
        } catch (Exception throwable) {
            m3 m3Var = this.b.d;
            yo message = yo.l;
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Override // hk0.v
    public final ByteBuffer b() {
        return this.a;
    }
}
