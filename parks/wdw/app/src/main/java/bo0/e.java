package bo0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class e extends AtomicReference<yn0.b> implements yn0.b {
    private static final long serialVersionUID = -754898800686245608L;

    public boolean a(yn0.b bVar) {
        return b.replace(this, bVar);
    }

    @Override // yn0.b
    public void dispose() {
        b.dispose(this);
    }
}
