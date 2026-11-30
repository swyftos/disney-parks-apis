package hk0;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pp implements v {
    public final ByteBuffer a;

    public pp(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        this.a = byteBuffer;
    }

    @Override // hk0.v
    public final void a() {
        this.a.clear();
    }

    @Override // hk0.v
    public final ByteBuffer b() {
        return this.a;
    }
}
