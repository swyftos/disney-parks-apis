package zb0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes34.dex */
public final class a {
    public static final c a = new C0037a(false);

    /* JADX INFO: renamed from: zb0.a$a, reason: collision with other inner class name */
    private static class C0037a implements c {
        private final AtomicBoolean a;

        C0037a(boolean z) {
            this.a = new AtomicBoolean(z);
        }

        @Override // zb0.c
        public boolean getValue() {
            return this.a.get();
        }
    }
}
