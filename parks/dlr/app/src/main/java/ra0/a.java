package ra0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class a {
    public static final c a = new C0029a(false);

    /* JADX INFO: renamed from: ra0.a$a, reason: collision with other inner class name */
    private static class C0029a implements c {
        private final AtomicBoolean a;

        C0029a(boolean z) {
            this.a = new AtomicBoolean(z);
        }

        @Override // ra0.c
        public boolean getValue() {
            return this.a.get();
        }
    }
}
