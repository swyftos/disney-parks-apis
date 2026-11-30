package org.chromium.net.impl;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class g0 extends org.chromium.net.m {
    private static final Pattern p = Pattern.compile("^[0-9\\.]*$");
    static int q = y1.b();
    protected final t0 a;
    private final Context b;
    private final List<c> c = new ArrayList();
    private final List<b> d = new ArrayList();
    private boolean e;
    private String f;
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;
    private a k;
    private long l;
    private String m;
    protected long n;
    private boolean o;

    enum a {
        DISABLED(0, false),
        DISK(1, true),
        DISK_NO_HTTP(1, false),
        MEMORY(2, true);

        private final boolean mContentCacheEnabled;
        private final int mType;

        a(int i, boolean z) {
            this.mContentCacheEnabled = z;
            this.mType = i;
        }

        static a fromPublicBuilderCacheMode(int i) {
            if (i == 0) {
                return DISABLED;
            }
            if (i == 1) {
                return MEMORY;
            }
            if (i == 2) {
                return DISK_NO_HTTP;
            }
            if (i == 3) {
                return DISK;
            }
            throw new IllegalArgumentException("Unknown public builder cache mode");
        }

        int getType() {
            return this.mType;
        }

        boolean isContentCacheEnabled() {
            return this.mContentCacheEnabled;
        }

        int toPublicBuilderCacheMode() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return 0;
            }
            if (iOrdinal == 1) {
                return 3;
            }
            if (iOrdinal == 2) {
                return 2;
            }
            if (iOrdinal == 3) {
                return 1;
            }
            throw new IllegalArgumentException("Unknown internal builder cache mode");
        }
    }

    public static class b {
        final String a;
        final byte[][] b;
        final boolean c;
        final Date d;
    }

    public static class c {
        final String a;
        final int b;
        final int c;
    }

    public g0(Context context, t0.d dVar) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = u0.a(applicationContext, dVar);
        boolean z = true;
        boolean z2 = false;
        boolean z3 = false;
        int i = 0;
        boolean z4 = false;
        try {
            e(z);
            c(z);
            b(z4);
            d(i, 0L);
            m(z3);
            n(z);
        } finally {
            z(jUptimeMillis, z2, dVar);
        }
    }

    private void z(long j, boolean z, t0.d dVar) {
        if (q >= 30) {
            return;
        }
        t0.b bVar = new t0.b();
        bVar.e = Boolean.FALSE;
        try {
            bVar.b = t0.b.a.IMPL;
            bVar.h = Process.myUid();
            bVar.g = new t0.f(ImplVersion.getCronetVersion());
            bVar.d = dVar;
            bVar.f = new t0.f(y1.a());
            bVar.a = f();
            bVar.e = Boolean.valueOf(z);
        } finally {
            bVar.c = (int) (SystemClock.uptimeMillis() - j);
            this.a.b(bVar);
        }
    }

    long A() {
        return this.n;
    }

    boolean B() {
        return this.o;
    }

    int C() {
        return this.k.toPublicBuilderCacheMode();
    }

    boolean D() {
        return this.e;
    }

    List<b> E() {
        return this.d;
    }

    boolean F() {
        return this.h;
    }

    List<c> G() {
        return this.c;
    }

    @Override // org.chromium.net.m
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public g0 g(String str) {
        this.m = str;
        return this;
    }

    public g0 I(String str) {
        this.f = str;
        return this;
    }

    String J() {
        return this.g;
    }

    t0.a K() {
        return new t0.a(D(), u(), J(), F(), v(), h(), C(), p(), B(), 0, f());
    }

    @Override // org.chromium.net.m
    protected long f() {
        return 0L;
    }

    boolean h() {
        return this.j;
    }

    boolean i() {
        return !this.k.isContentCacheEnabled();
    }

    @Override // org.chromium.net.m
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g0 b(boolean z) {
        this.j = z;
        return this;
    }

    @Override // org.chromium.net.m
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public g0 c(boolean z) {
        this.i = z;
        return this;
    }

    @Override // org.chromium.net.m
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public g0 d(int i, long j) {
        a aVarFromPublicBuilderCacheMode = a.fromPublicBuilderCacheMode(i);
        if (aVarFromPublicBuilderCacheMode.getType() == 1 && J() == null) {
            throw new IllegalArgumentException("Storage path must be set");
        }
        this.k = aVarFromPublicBuilderCacheMode;
        this.l = j;
        return this;
    }

    public g0 m(boolean z) {
        this.o = z;
        return this;
    }

    public g0 n(boolean z) {
        this.e = z;
        return this;
    }

    @Override // org.chromium.net.m
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g0 e(boolean z) {
        this.h = z;
        return this;
    }

    public String p() {
        return this.m;
    }

    Context q() {
        return this.b;
    }

    String r() {
        return this.h ? x1.c(this.b) : "";
    }

    public String s() {
        return x1.b(this.b);
    }

    h2 t() {
        return null;
    }

    String u() {
        return this.f;
    }

    boolean v() {
        return this.i;
    }

    long w() {
        return this.l;
    }

    int x() {
        return this.k.getType();
    }

    a2 y() {
        return null;
    }
}
