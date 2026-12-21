package p099h6;

import W5.d;
import com.google.firebase.messaging.O;

/* JADX INFO: compiled from: MessagingClientEventExtension.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f34033b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p099h6.a f34034a;

    /* JADX INFO: compiled from: MessagingClientEventExtension.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p099h6.a f34035a = null;

        a() {
        }

        public b a() {
            return new b(this.f34035a);
        }

        public a b(p099h6.a aVar) {
            this.f34035a = aVar;
            return this;
        }
    }

    b(p099h6.a aVar) {
        this.f34034a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public p099h6.a a() {
        return this.f34034a;
    }

    public byte[] c() {
        return O.a(this);
    }
}
