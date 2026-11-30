package am0;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes31.dex */
public final class pp implements v {
    public final ByteBuffer a;

    public pp(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        this.a = byteBuffer;
    }

    @Override // am0.v
    public final void a() {
        this.a.clear();
    }

    @Override // am0.v
    public final ByteBuffer b() {
        return this.a;
    }
}
