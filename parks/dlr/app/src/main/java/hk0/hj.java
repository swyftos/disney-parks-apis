package hk0;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hj extends yi {
    public final jf v;
    public final boolean w;
    public final vn x;
    public final Lazy y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(jf mediaTransaction, go encoderConfiguration, Handler handler, boolean z) {
        super(mediaTransaction, encoderConfiguration, handler);
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        Intrinsics.checkNotNullParameter(encoderConfiguration, "encoderConfiguration");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.v = mediaTransaction;
        this.w = z;
        this.x = n.c.a("AsyncAudioEncoder");
        this.y = LazyKt.lazy(new ji(this));
    }

    @Override // hk0.zi
    public final String a() {
        return "AsyncAudioEncoder";
    }

    @Override // hk0.yi
    public final kg e() {
        return (kg) this.y.getValue();
    }
}
