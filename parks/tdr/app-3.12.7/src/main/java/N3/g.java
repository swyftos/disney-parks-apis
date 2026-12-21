package N3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.k;

/* JADX INFO: compiled from: PreloadTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g<Z> extends c<Z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f9232e = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f9233d;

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

    private g(k kVar, int i10, int i11) {
        super(i10, i11);
        this.f9233d = kVar;
    }

    public static <Z> g<Z> d(k kVar, int i10, int i11) {
        return new g<>(kVar, i10, i11);
    }

    void b() {
        this.f9233d.l(this);
    }

    @Override // N3.i
    public void c(Z z10, O3.d<? super Z> dVar) {
        M3.e eVarF = f();
        if (eVarF == null || !eVarF.h()) {
            return;
        }
        f9232e.obtainMessage(1, this).sendToTarget();
    }

    @Override // N3.i
    public void g(Drawable drawable) {
    }
}
