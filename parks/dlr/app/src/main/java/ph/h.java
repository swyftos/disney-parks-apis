package ph;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h<Z> extends c<Z> {
    private static final Handler b = new Handler(Looper.getMainLooper(), new a());
    private final com.bumptech.glide.k a;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((h) message.obj).a();
            return true;
        }
    }

    private h(com.bumptech.glide.k kVar, int i, int i2) {
        super(i, i2);
        this.a = kVar;
    }

    public static <Z> h<Z> b(com.bumptech.glide.k kVar, int i, int i2) {
        return new h<>(kVar, i, i2);
    }

    void a() {
        this.a.f(this);
    }

    @Override // ph.j
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // ph.j
    public void onResourceReady(Z z, qh.b<? super Z> bVar) {
        com.bumptech.glide.request.e request = getRequest();
        if (request == null || !request.a()) {
            return;
        }
        b.obtainMessage(1, this).sendToTarget();
    }
}
