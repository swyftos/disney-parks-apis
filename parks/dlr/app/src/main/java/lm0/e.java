package lm0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e extends AtomicReference<im0.b> implements im0.b {
    private static final long serialVersionUID = -754898800686245608L;

    public boolean a(im0.b bVar) {
        return b.replace(this, bVar);
    }

    @Override // im0.b
    public void dispose() {
        b.dispose(this);
    }
}
