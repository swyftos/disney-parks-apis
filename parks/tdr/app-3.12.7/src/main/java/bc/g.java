package bc;

import java.util.Queue;
import rx.internal.util.unsafe.s;

/* JADX INFO: compiled from: RxRingBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class g implements Tb.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Yb.b<Object> f22930a = Yb.b.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f22931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d<Queue<Object>> f22933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d<Queue<Object>> f22934e;

    /* JADX INFO: compiled from: RxRingBuffer.java */
    static class a extends d<Queue<Object>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // bc.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public s<Object> a() {
            return new s<>(g.f22932c);
        }
    }

    /* JADX INFO: compiled from: RxRingBuffer.java */
    static class b extends d<Queue<Object>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // bc.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public rx.internal.util.unsafe.k<Object> a() {
            return new rx.internal.util.unsafe.k<>(g.f22932c);
        }
    }

    static {
        f22931b = 128;
        if (e.c()) {
            f22931b = 16;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                f22931b = Integer.parseInt(property);
            } catch (Exception e10) {
                System.err.println("Failed to set 'rx.buffer.size' with value " + property + " => " + e10.getMessage());
            }
        }
        f22932c = f22931b;
        f22933d = new a();
        f22934e = new b();
    }
}
