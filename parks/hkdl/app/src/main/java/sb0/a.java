package sb0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    public static final c a = new C0046a(false);

    /* JADX INFO: renamed from: sb0.a$a, reason: collision with other inner class name */
    private static class C0046a implements c {
        private final AtomicBoolean a;

        C0046a(boolean z) {
            this.a = new AtomicBoolean(z);
        }

        @Override // sb0.c
        public boolean getValue() {
            return this.a.get();
        }
    }
}
