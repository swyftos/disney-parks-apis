package cn0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {
    public static final Throwable a = new C0013a();

    /* JADX INFO: renamed from: cn0.a$a, reason: collision with other inner class name */
    static final class C0013a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        C0013a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    public static RuntimeException a(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
