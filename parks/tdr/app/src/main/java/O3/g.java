package O3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.k;

/* JADX INFO: compiled from: PreloadTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g<Z> extends c<Z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f3594e = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f3595d;

    /* JADX INFO: compiled from: PreloadTarget.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((g) message.obj).b();
            return true;
        }
    }

    private g(k kVar, int i5, int i6) {
        super(i5, i6);
        this.f3595d = kVar;
    }

    public static <Z> g<Z> f(k kVar, int i5, int i6) {
        return new g<>(kVar, i5, i6);
    }

    void b() {
        this.f3595d.l(this);
    }

    @Override // O3.i
    public void d(Z z4, P3.d<? super Z> dVar) {
        N3.e eVarH = h();
        if (eVarH == null || !eVarH.g()) {
            return;
        }
        f3594e.obtainMessage(1, this).sendToTarget();
    }

    @Override // O3.i
    public void i(Drawable drawable) {
    }
}
