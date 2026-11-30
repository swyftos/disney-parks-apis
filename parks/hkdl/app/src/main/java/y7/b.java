package y7;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.collect.j0;
import e7.f0;
import e7.g0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import z5.d0;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    private static final byte[] a = t0.x0("OpusHead");

    private static final class a {
        private final long a;
        private final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        static /* synthetic */ long a(a aVar) {
            return aVar.b;
        }

        static /* synthetic */ long b(a aVar) {
            return aVar.a;
        }
    }

    /* JADX INFO: renamed from: y7.b$b, reason: collision with other inner class name */
    private static final class C0309b {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final e0 f;
        private final e0 g;
        private int h;
        private int i;

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public C0309b(e0 e0Var, e0 e0Var2, boolean z) throws x5.w {
            this.g = e0Var;
            this.f = e0Var2;
            this.e = z;
            e0Var2.f0(12);
            this.a = e0Var2.U();
            e0Var.f0(12);
            this.i = e0Var.U();
            e7.t.a(e0Var.z() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.X() : this.f.S();
            if (this.b == this.h) {
                this.c = this.g.U();
                this.g.g0(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.U() - 1 : -1;
            }
            return true;
        }
    }

    private static final class c {
        private final String a;
        private final byte[] b;
        private final long c;
        private final long d;

        public c(String str, byte[] bArr, long j, long j2) {
            this.a = str;
            this.b = bArr;
            this.c = j;
            this.d = j2;
        }

        static /* synthetic */ String a(c cVar) {
            return cVar.a;
        }

        static /* synthetic */ long b(c cVar) {
            return cVar.d;
        }

        static /* synthetic */ long c(c cVar) {
            return cVar.c;
        }

        static /* synthetic */ byte[] d(c cVar) {
            return cVar.b;
        }
    }

    private static final class d {
        private final g a;

        public d(g gVar) {
            this.a = gVar;
        }
    }

    private static final class e {
        private final long a;
        private final long b;
        private final String c;

        public e(long j, long j2, String str) {
            this.a = j;
            this.b = j2;
            this.c = str;
        }
    }

    private interface f {
        int a();

        int b();

        int c();
    }

    private static final class g {
        private final boolean a;
        private final boolean b;
        private final boolean c;

        public g(boolean z, boolean z2, boolean z3) {
            this.a = z;
            this.b = z2;
            this.c = z3;
        }
    }

    private static final class h {
        public final x[] a;
        public androidx.media3.common.a b;
        public int c;
        public int d = 0;

        public h(int i) {
            this.a = new x[i];
        }
    }

    static final class i implements f {
        private final int a;
        private final int b;
        private final e0 c;

        public i(a6.d.c cVar, androidx.media3.common.a aVar) {
            e0 e0Var = cVar.b;
            this.c = e0Var;
            e0Var.f0(12);
            int iU = e0Var.U();
            if ("audio/raw".equals(aVar.o)) {
                int iN0 = t0.n0(aVar.I, aVar.G);
                if (iU % iN0 != 0) {
                    z5.v.h("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iN0 + ", stsz sample size: " + iU);
                    iU = iN0;
                }
            }
            this.a = iU == 0 ? -1 : iU;
            this.b = e0Var.U();
        }

        @Override // y7.b.f
        public int a() {
            int i = this.a;
            return i == -1 ? this.c.U() : i;
        }

        @Override // y7.b.f
        public int b() {
            return this.b;
        }

        @Override // y7.b.f
        public int c() {
            return this.a;
        }
    }

    static final class j implements f {
        private final e0 a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        public j(a6.d.c cVar) {
            e0 e0Var = cVar.b;
            this.a = e0Var;
            e0Var.f0(12);
            this.c = e0Var.U() & 255;
            this.b = e0Var.U();
        }

        @Override // y7.b.f
        public int a() {
            int i = this.c;
            if (i == 8) {
                return this.a.Q();
            }
            if (i == 16) {
                return this.a.Y();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            int iQ = this.a.Q();
            this.e = iQ;
            return (iQ & 240) >> 4;
        }

        @Override // y7.b.f
        public int b() {
            return this.b;
        }

        @Override // y7.b.f
        public int c() {
            return -1;
        }
    }

    private static final class k {
        private final int a;
        private final long b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;

        public k(int i, long j, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.b = j;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
        }
    }

    static final class l {
        private final d a;

        public l(d dVar) {
            this.a = dVar;
        }

        public boolean b() {
            d dVar = this.a;
            return dVar != null && dVar.a.a && this.a.a.b;
        }
    }

    private static x A(e0 e0Var, int i2, int i3, String str) {
        int i4;
        int i5;
        int i10 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i10 - i2 >= i3) {
                return null;
            }
            e0Var.f0(i10);
            int iZ = e0Var.z();
            if (e0Var.z() == 1952804451) {
                int iQ = q(e0Var.z());
                e0Var.g0(1);
                if (iQ == 0) {
                    e0Var.g0(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int iQ2 = e0Var.Q();
                    i4 = iQ2 & 15;
                    i5 = (iQ2 & 240) >> 4;
                }
                boolean z = e0Var.Q() == 1;
                int iQ3 = e0Var.Q();
                byte[] bArr2 = new byte[16];
                e0Var.u(bArr2, 0, 16);
                if (z && iQ3 == 0) {
                    int iQ4 = e0Var.Q();
                    bArr = new byte[iQ4];
                    e0Var.u(bArr, 0, iQ4);
                }
                return new x(z, str, iQ3, bArr2, i5, i4, bArr);
            }
            i10 += iZ;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r26v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v7 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r27v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v11 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r27v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v7 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r27v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v9 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: y7.b$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: y7.b$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: y7.b$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v7 ??, new type: y7.b$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v6 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v11 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v12 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v13 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v30 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v32 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v8 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v9 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v18 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v3 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static y7.z B(y7.w r43, a6.d.b r44, e7.f0 r45, boolean r46) throws x5.w {
        /*
            Method dump skipped, instruction units count: 1657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.b.B(y7.w, a6.d$b, e7.f0, boolean):y7.z");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static d C(e0 e0Var, int i2, int i3) throws x5.w {
        e0Var.f0(i2 + 8);
        int iG = e0Var.g();
        while (iG - i2 < i3) {
            e0Var.f0(iG);
            int iZ = e0Var.z();
            e7.t.a(iZ > 0, "childAtomSize must be positive");
            if (e0Var.z() == 1937011305) {
                e0Var.g0(4);
                int iQ = e0Var.Q();
                return new d(new g((iQ & 1) == 1, (iQ & 2) == 2, (iQ & 8) == 8));
            }
            iG += iZ;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static h D(e0 e0Var, k kVar, String str, DrmInitData drmInitData, boolean z) throws x5.w {
        e0Var.f0(12);
        int iZ = e0Var.z();
        h hVar = new h(iZ);
        for (int i2 = 0; i2 < iZ; i2++) {
            int iG = e0Var.g();
            int iZ2 = e0Var.z();
            e7.t.a(iZ2 > 0, "childAtomSize must be positive");
            int iZ3 = e0Var.z();
            if (iZ3 == 1635148593 || iZ3 == 1635148595 || iZ3 == 1701733238 || iZ3 == 1831958048 || iZ3 == 1836070006 || iZ3 == 1752589105 || iZ3 == 1751479857 || iZ3 == 1932670515 || iZ3 == 1211250227 || iZ3 == 1748121139 || iZ3 == 1987063864 || iZ3 == 1987063865 || iZ3 == 1635135537 || iZ3 == 1685479798 || iZ3 == 1685479729 || iZ3 == 1685481573 || iZ3 == 1685481521 || iZ3 == 1634760241) {
                L(e0Var, iZ3, iG, iZ2, kVar.a, str, kVar.d, drmInitData, hVar, i2);
            } else if (iZ3 == 1836069985 || iZ3 == 1701733217 || iZ3 == 1633889587 || iZ3 == 1700998451 || iZ3 == 1633889588 || iZ3 == 1835823201 || iZ3 == 1685353315 || iZ3 == 1685353317 || iZ3 == 1685353320 || iZ3 == 1685353324 || iZ3 == 1685353336 || iZ3 == 1935764850 || iZ3 == 1935767394 || iZ3 == 1819304813 || iZ3 == 1936684916 || iZ3 == 1953984371 || iZ3 == 778924082 || iZ3 == 778924083 || iZ3 == 1835557169 || iZ3 == 1835560241 || iZ3 == 1634492771 || iZ3 == 1634492791 || iZ3 == 1970037111 || iZ3 == 1332770163 || iZ3 == 1716281667 || iZ3 == 1767992678 || iZ3 == 1768973165 || iZ3 == 1718641517) {
                i(e0Var, iZ3, iG, iZ2, kVar.a, str, z, drmInitData, hVar, i2);
            } else if (iZ3 == 1414810956 || iZ3 == 1954034535 || iZ3 == 2004251764 || iZ3 == 1937010800 || iZ3 == 1664495672 || iZ3 == 1836070003) {
                h hVar2 = hVar;
                E(e0Var, iZ3, iG, iZ2, kVar, str, hVar2);
                hVar = hVar2;
            } else if (iZ3 == 1835365492) {
                v(e0Var, iZ3, iG, kVar.a, hVar);
            } else if (iZ3 == 1667329389) {
                hVar.b = new androidx.media3.common.a.b().i0(kVar.a).y0("application/x-camera-motion").P();
            }
            e0Var.f0(iG + iZ2);
        }
        return hVar;
    }

    private static void E(e0 e0Var, int i2, int i3, int i4, k kVar, String str, h hVar) {
        e0Var.f0(i3 + 16);
        String str2 = "application/ttml+xml";
        j0 j0VarX = null;
        long j2 = Long.MAX_VALUE;
        if (i2 != 1414810956) {
            if (i2 == 1954034535) {
                int i5 = i4 - 16;
                byte[] bArr = new byte[i5];
                e0Var.u(bArr, 0, i5);
                j0VarX = j0.x(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i2 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i2 == 1937010800) {
                j2 = 0;
            } else if (i2 == 1664495672) {
                hVar.d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                if (i2 != 1836070003) {
                    throw new IllegalStateException();
                }
                int iG = e0Var.g();
                e0Var.g0(4);
                if (e0Var.z() == 1702061171) {
                    c cVarN = n(e0Var, iG);
                    if (cVarN.b == null || cVarN.b.length != 64) {
                        return;
                    }
                    j0VarX = j0.x(t0.x0(d(cVarN.b, kVar.e, kVar.f)));
                    str2 = "application/vobsub";
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            hVar.b = new androidx.media3.common.a.b().i0(kVar.a).y0(str2).n0(str).C0(j2).k0(j0VarX).P();
        }
    }

    private static k F(e0 e0Var) {
        long j2;
        e0Var.f0(8);
        int iQ = q(e0Var.z());
        e0Var.g0(iQ == 0 ? 8 : 16);
        int iZ = e0Var.z();
        e0Var.g0(4);
        int iG = e0Var.g();
        int i2 = iQ == 0 ? 4 : 8;
        int i3 = 0;
        while (true) {
            j2 = -9223372036854775807L;
            if (i3 >= i2) {
                e0Var.g0(i2);
                break;
            }
            if (e0Var.f()[iG + i3] != -1) {
                long jS = iQ == 0 ? e0Var.S() : e0Var.X();
                if (jS == 0) {
                    break;
                }
                j2 = jS;
                break;
            }
            i3++;
        }
        e0Var.g0(10);
        int i4 = 0;
        long j3 = j2;
        int iY = e0Var.Y();
        e0Var.g0(4);
        int iZ2 = e0Var.z();
        int iZ3 = e0Var.z();
        e0Var.g0(4);
        int iZ4 = e0Var.z();
        int iZ5 = e0Var.z();
        if (iZ2 == 0 && iZ3 == 65536 && ((iZ4 == -65536 || iZ4 == 65536) && iZ5 == 0)) {
            i4 = 90;
        } else if (iZ2 == 0 && iZ3 == -65536 && ((iZ4 == 65536 || iZ4 == -65536) && iZ5 == 0)) {
            i4 = 270;
        } else if ((iZ2 == -65536 || iZ2 == 65536) && iZ3 == 0 && iZ4 == 0 && iZ5 == -65536) {
            i4 = 180;
        }
        int i5 = i4;
        e0Var.g0(16);
        short sM = e0Var.M();
        e0Var.g0(2);
        return new k(iZ, j3, iY, i5, sM, e0Var.M());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static w G(a6.d.b bVar, a6.d.c cVar, long j2, DrmInitData drmInitData, boolean z, boolean z2) throws x5.w {
        long[] jArr;
        long[] jArr2;
        androidx.media3.common.a aVarP;
        a6.d.b bVarD;
        Pair<long[], long[]> pairM;
        a6.d.b bVar2 = (a6.d.b) com.google.common.base.p.s(bVar.d(1835297121));
        int iF = f(r(((a6.d.c) com.google.common.base.p.s(bVar2.e(1751411826))).b));
        if (iF == -1) {
            return null;
        }
        k kVarF = F(((a6.d.c) com.google.common.base.p.s(bVar.e(1953196132))).b);
        long j3 = j2 == -9223372036854775807L ? kVarF.b : j2;
        long j4 = w(cVar.b).c;
        long jK1 = j3 != -9223372036854775807L ? t0.k1(j3, 1000000L, j4) : -9223372036854775807L;
        a6.d.b bVar3 = (a6.d.b) com.google.common.base.p.s(((a6.d.b) com.google.common.base.p.s(bVar2.d(1835626086))).d(1937007212));
        e eVarT = t(((a6.d.c) com.google.common.base.p.s(bVar2.e(1835296868))).b);
        a6.d.c cVarE = bVar3.e(1937011556);
        if (cVarE == null) {
            z5.v.h("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
            return null;
        }
        h hVarD = D(cVarE.b, kVarF, eVarT.c, drmInitData, z2);
        if (z || (bVarD = bVar.d(1701082227)) == null || (pairM = m(bVarD)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM.first;
            jArr2 = (long[]) pairM.second;
            jArr = jArr3;
        }
        if (hVarD.b == null) {
            return null;
        }
        if (kVarF.c != 0) {
            x5.u.a cVar2 = new a6.c(kVarF.c);
            androidx.media3.common.a.b bVarB = hVarD.b.b();
            x5.u uVar = hVarD.b.l;
            aVarP = bVarB.r0(uVar != null ? uVar.a(new x5.u.a[]{cVar2}) : new x5.u(new x5.u.a[]{cVar2})).P();
        } else {
            aVarP = hVarD.b;
        }
        return new w(kVarF.a, iF, eVarT.a, j4, jK1, eVarT.b, aVarP, hVarD.d, hVarD.a, hVarD.c, jArr, jArr2);
    }

    public static List<z> H(a6.d.b bVar, f0 f0Var, long j2, DrmInitData drmInitData, boolean z, boolean z2, com.google.common.base.h<w, w> hVar, boolean z3) throws x5.w {
        w wVar;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < bVar.d.size(); i2++) {
            a6.d.b bVar2 = (a6.d.b) bVar.d.get(i2);
            if (((a6.d) bVar2).a == 1953653099 && (wVar = (w) hVar.apply(G(bVar2, (a6.d.c) com.google.common.base.p.s(bVar.e(1836476516)), j2, drmInitData, z, z2))) != null) {
                arrayList.add(B(wVar, (a6.d.b) com.google.common.base.p.s(((a6.d.b) com.google.common.base.p.s(((a6.d.b) com.google.common.base.p.s(bVar2.d(1835297121))).d(1835626086))).d(1937007212)), f0Var, z3));
            }
        }
        return arrayList;
    }

    public static x5.u I(a6.d.c cVar) {
        e0 e0Var = cVar.b;
        e0Var.f0(8);
        x5.u uVar = new x5.u(new x5.u.a[0]);
        while (e0Var.a() >= 8) {
            int iG = e0Var.g();
            int iZ = e0Var.z();
            int iZ2 = e0Var.z();
            if (iZ2 == 1835365473) {
                e0Var.f0(iG);
                uVar = uVar.b(J(e0Var, iG + iZ));
            } else if (iZ2 == 1936553057) {
                e0Var.f0(iG);
                uVar = uVar.b(u.b(e0Var, iG + iZ));
            } else if (iZ2 == -1451722374) {
                uVar = uVar.b(M(e0Var));
            }
            e0Var.f0(iG + iZ);
        }
        return uVar;
    }

    private static x5.u J(e0 e0Var, int i2) {
        e0Var.g0(8);
        g(e0Var);
        while (e0Var.g() < i2) {
            int iG = e0Var.g();
            int iZ = e0Var.z();
            if (e0Var.z() == 1768715124) {
                e0Var.f0(iG);
                return s(e0Var, iG + iZ);
            }
            e0Var.f0(iG + iZ);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    static l K(e0 e0Var, int i2, int i3) throws x5.w {
        e0Var.f0(i2 + 8);
        int iG = e0Var.g();
        d dVarC = null;
        while (iG - i2 < i3) {
            e0Var.f0(iG);
            int iZ = e0Var.z();
            e7.t.a(iZ > 0, "childAtomSize must be positive");
            if (e0Var.z() == 1702454643) {
                dVarC = C(e0Var, iG, iZ);
            }
            iG += iZ;
        }
        if (dVarC == null) {
            return null;
        }
        return new l(dVarC);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:211:0x04fe  */
    private static void L(e0 e0Var, int i2, int i3, int i4, int i5, String str, int i10, DrmInitData drmInitData, h hVar, int i11) throws x5.w {
        String str2;
        byte[] bArr;
        String str3;
        String str4;
        DrmInitData drmInitData2;
        byte[] bArrArray;
        int i12;
        String str5;
        int iJ;
        int i13;
        List<byte[]> list;
        String str6;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i3;
        int i20 = i4;
        DrmInitData drmInitDataC = drmInitData;
        h hVar2 = hVar;
        e0Var.f0(i19 + 16);
        e0Var.g0(16);
        int iY = e0Var.Y();
        int iY2 = e0Var.Y();
        e0Var.g0(50);
        int iG = e0Var.g();
        int iIntValue = i2;
        if (iIntValue == 1701733238) {
            Pair<Integer, x> pairZ = z(e0Var, i19, i20);
            if (pairZ != null) {
                iIntValue = ((Integer) pairZ.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((x) pairZ.second).b);
                hVar2.a[i11] = (x) pairZ.second;
            }
            e0Var.f0(iG);
        }
        String str7 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str2 = "video/mpeg";
        } else {
            str2 = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fX = 1.0f;
        int i21 = 8;
        int i22 = 8;
        ByteBuffer byteBufferA = null;
        a6.a aVarA = null;
        List<byte[]> listX = null;
        String strF = null;
        byte[] bArrY = null;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        int i26 = -1;
        int i27 = -1;
        int i28 = -1;
        int i29 = -1;
        int iK = -1;
        a aVarK = null;
        c cVarN = null;
        a6.g.k kVar = null;
        boolean z = false;
        while (true) {
            if (iG - i19 >= i20) {
                bArr = null;
                break;
            }
            e0Var.f0(iG);
            int iG2 = e0Var.g();
            int iZ = e0Var.z();
            if (iZ == 0 && e0Var.g() - i3 == i20) {
                bArr = null;
                break;
            }
            e7.t.a(iZ > 0, "childAtomSize must be positive");
            int iZ2 = e0Var.z();
            if (iZ2 == 1635148611) {
                e7.t.a(str2 == null, null);
                e0Var.f0(iG2 + 8);
                e7.d dVarB = e7.d.b(e0Var);
                List<byte[]> list2 = dVarB.a;
                hVar2.c = dVarB.b;
                if (!z) {
                    fX = dVarB.k;
                }
                String str8 = dVarB.l;
                int i30 = dVarB.j;
                int i31 = dVarB.g;
                int i32 = dVarB.h;
                listX = list2;
                int i33 = dVarB.i;
                int i34 = dVarB.e;
                i12 = iG;
                str5 = str7;
                iJ = i31;
                i13 = i32;
                iK = i33;
                str6 = "video/avc";
                i22 = dVarB.f;
                i21 = i34;
                strF = str8;
                i24 = i30;
            } else {
                i12 = iG;
                if (iZ2 == 1752589123) {
                    e7.t.a(str2 == null, null);
                    e0Var.f0(iG2 + 8);
                    g0 g0VarA = g0.a(e0Var);
                    List<byte[]> list3 = g0VarA.a;
                    hVar2.c = g0VarA.b;
                    if (!z) {
                        fX = g0VarA.n;
                    }
                    int i35 = g0VarA.o;
                    int i36 = g0VarA.c;
                    String str9 = g0VarA.p;
                    int i37 = g0VarA.m;
                    listX = list3;
                    if (i37 != -1) {
                        i23 = i37;
                    }
                    int i38 = g0VarA.f;
                    int i39 = g0VarA.g;
                    int i40 = g0VarA.j;
                    int i41 = g0VarA.k;
                    int i42 = g0VarA.l;
                    int i43 = g0VarA.h;
                    int i44 = g0VarA.i;
                    i27 = i39;
                    i21 = i43;
                    kVar = g0VarA.q;
                    drmInitDataC = drmInitDataC;
                    str6 = "video/hevc";
                    iIntValue = iIntValue;
                    str5 = str7;
                    iJ = i40;
                    i13 = i41;
                    iK = i42;
                    i24 = i35;
                    i25 = i36;
                    i26 = i38;
                    strF = str9;
                    i22 = i44;
                } else {
                    str5 = str7;
                    if (iZ2 == 1818785347) {
                        e7.t.a("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                        a6.g.k kVar2 = kVar;
                        e7.t.a(kVar2 != null && kVar2.b.size() >= 2, "must have at least two layers");
                        e0Var.f0(iG2 + 8);
                        g0 g0VarC = g0.c(e0Var, (a6.g.k) com.google.common.base.p.s(kVar2));
                        e7.t.a(hVar2.c == g0VarC.b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i45 = g0VarC.j;
                        int i46 = i28;
                        if (i45 != -1) {
                            e7.t.a(i46 == i45, "colorSpace must be the same for both views");
                        }
                        int i47 = g0VarC.k;
                        int i48 = i29;
                        if (i47 != -1) {
                            e7.t.a(i48 == i47, "colorRange must be the same for both views");
                        }
                        int i49 = g0VarC.l;
                        if (i49 != -1) {
                            int i50 = iK;
                            i18 = i50;
                            e7.t.a(i50 == i49, "colorTransfer must be the same for both views");
                        } else {
                            i18 = iK;
                        }
                        e7.t.a(i21 == g0VarC.h, "bitdepthLuma must be the same for both views");
                        e7.t.a(i22 == g0VarC.i, "bitdepthChroma must be the same for both views");
                        List<byte[]> listM = listX;
                        if (listM != null) {
                            listM = j0.m().k(listM).k(g0VarC.a).m();
                        } else {
                            e7.t.a(false, "initializationData must be already set from hvcC atom");
                        }
                        kVar = kVar2;
                        drmInitDataC = drmInitDataC;
                        str6 = "video/mv-hevc";
                        iIntValue = iIntValue;
                        i13 = i48;
                        iJ = i46;
                        iK = i18;
                        strF = g0VarC.p;
                        listX = listM;
                    } else {
                        List<byte[]> listL = listX;
                        iJ = i28;
                        i13 = i29;
                        iK = iK;
                        a6.g.k kVar3 = kVar;
                        if (iZ2 == 1986361461) {
                            l lVarK = K(e0Var, iG2, iZ);
                            if (lVarK == null || lVarK.a == null) {
                                i17 = i23;
                                i23 = i17;
                            } else if (kVar3 == null || kVar3.b.size() < 2) {
                                i17 = i23;
                                if (i17 == -1) {
                                    i23 = lVarK.a.a.c ? 5 : 4;
                                } else {
                                    i23 = i17;
                                }
                            } else {
                                e7.t.a(lVarK.b(), "both eye views must be marked as available");
                                e7.t.a(!lVarK.a.a.c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i17 = i23;
                                i23 = i17;
                            }
                            kVar = kVar3;
                            listX = listL;
                            str6 = str2;
                            iK = iK;
                        } else {
                            int i51 = i23;
                            kVar = kVar3;
                            if (iZ2 == 1685480259 || iZ2 == 1685485123 || iZ2 == 1685485379) {
                                drmInitDataC = drmInitDataC;
                                list = listL;
                                str6 = str2;
                                iIntValue = iIntValue;
                                i22 = i22;
                                i21 = i21;
                                i14 = iJ;
                                i15 = iK;
                                aVarA = a6.a.a(e0Var);
                            } else {
                                if (iZ2 == 1987076931) {
                                    e7.t.a(str2 == null, null);
                                    String str10 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    e0Var.f0(iG2 + 12);
                                    byte bQ = (byte) e0Var.Q();
                                    byte bQ2 = (byte) e0Var.Q();
                                    int iQ = e0Var.Q();
                                    i21 = iQ >> 4;
                                    iIntValue = iIntValue;
                                    byte b = (byte) ((iQ >> 1) & 7);
                                    if (str10.equals("video/x-vnd.on2.vp9")) {
                                        listL = z5.j.l(bQ, bQ2, (byte) i21, b);
                                    }
                                    boolean z2 = (iQ & 1) != 0;
                                    int iQ2 = e0Var.Q();
                                    int iQ3 = e0Var.Q();
                                    int iJ2 = x5.g.j(iQ2);
                                    int i52 = z2 ? 1 : 2;
                                    iK = x5.g.k(iQ3);
                                    drmInitDataC = drmInitDataC;
                                    i22 = i21;
                                    i13 = i52;
                                    kVar = kVar;
                                    iJ = iJ2;
                                    str6 = str10;
                                    listX = listL;
                                } else {
                                    iIntValue = iIntValue;
                                    if (iZ2 == 1635135811) {
                                        int i53 = iZ - 8;
                                        byte[] bArr2 = new byte[i53];
                                        e0Var.u(bArr2, 0, i53);
                                        listX = j0.x(bArr2);
                                        e0Var.f0(iG2 + 8);
                                        x5.g gVarJ = j(e0Var);
                                        int i54 = gVarJ.e;
                                        int i55 = gVarJ.f;
                                        int i56 = gVarJ.a;
                                        int i57 = gVarJ.b;
                                        iK = gVarJ.c;
                                        i21 = i54;
                                        i22 = i55;
                                        iJ = i56;
                                        i13 = i57;
                                        str6 = "video/av01";
                                    } else if (iZ2 == 1668050025) {
                                        if (byteBufferA == null) {
                                            byteBufferA = a();
                                        }
                                        ByteBuffer byteBuffer = byteBufferA;
                                        byteBuffer.position(21);
                                        byteBuffer.putShort(e0Var.M());
                                        byteBuffer.putShort(e0Var.M());
                                        byteBufferA = byteBuffer;
                                        listX = listL;
                                        str6 = str2;
                                        iK = iK;
                                    } else {
                                        if (iZ2 == 1835295606) {
                                            if (byteBufferA == null) {
                                                byteBufferA = a();
                                            }
                                            ByteBuffer byteBuffer2 = byteBufferA;
                                            short sM = e0Var.M();
                                            short sM2 = e0Var.M();
                                            short sM3 = e0Var.M();
                                            str6 = str2;
                                            short sM4 = e0Var.M();
                                            short sM5 = e0Var.M();
                                            int i58 = i22;
                                            short sM6 = e0Var.M();
                                            int i59 = i21;
                                            short sM7 = e0Var.M();
                                            drmInitDataC = drmInitDataC;
                                            short sM8 = e0Var.M();
                                            long jS = e0Var.S();
                                            long jS2 = e0Var.S();
                                            byteBuffer2.position(1);
                                            byteBuffer2.putShort(sM5);
                                            byteBuffer2.putShort(sM6);
                                            byteBuffer2.putShort(sM);
                                            byteBuffer2.putShort(sM2);
                                            byteBuffer2.putShort(sM3);
                                            byteBuffer2.putShort(sM4);
                                            byteBuffer2.putShort(sM7);
                                            byteBuffer2.putShort(sM8);
                                            byteBuffer2.putShort((short) (jS / 10000));
                                            byteBuffer2.putShort((short) (jS2 / 10000));
                                            byteBufferA = byteBuffer2;
                                            i22 = i58;
                                            i21 = i59;
                                            listX = listL;
                                        } else {
                                            drmInitDataC = drmInitDataC;
                                            list = listL;
                                            str6 = str2;
                                            i22 = i22;
                                            i21 = i21;
                                            if (iZ2 == 1681012275) {
                                                e7.t.a(str6 == null, null);
                                                str6 = str5;
                                            } else if (iZ2 == 1702061171) {
                                                e7.t.a(str6 == null, null);
                                                cVarN = n(e0Var, iG2);
                                                String str11 = cVarN.a;
                                                byte[] bArr3 = cVarN.b;
                                                listX = bArr3 != null ? j0.x(bArr3) : list;
                                                str6 = str11;
                                                i22 = i22;
                                                i21 = i21;
                                            } else if (iZ2 == 1651798644) {
                                                aVarK = k(e0Var, iG2);
                                            } else {
                                                if (iZ2 == 1885434736) {
                                                    fX = x(e0Var, iG2);
                                                    i22 = i22;
                                                    i21 = i21;
                                                    iK = iK;
                                                    listX = list;
                                                    z = true;
                                                } else if (iZ2 == 1937126244) {
                                                    bArrY = y(e0Var, iG2, iZ);
                                                } else if (iZ2 == 1936995172) {
                                                    int iQ4 = e0Var.Q();
                                                    e0Var.g0(3);
                                                    if (iQ4 != 0) {
                                                        i16 = i51;
                                                    } else {
                                                        int iQ5 = e0Var.Q();
                                                        if (iQ5 != 0) {
                                                            i16 = 1;
                                                            if (iQ5 != 1) {
                                                                if (iQ5 == 2) {
                                                                    i16 = 2;
                                                                } else if (iQ5 != 3) {
                                                                    i16 = i51;
                                                                } else {
                                                                    i16 = 3;
                                                                }
                                                            }
                                                        } else {
                                                            i16 = 0;
                                                        }
                                                    }
                                                    i22 = i22;
                                                    i21 = i21;
                                                    iK = iK;
                                                    listX = list;
                                                    kVar = kVar;
                                                    i23 = i16;
                                                } else {
                                                    if (iZ2 == 1634760259) {
                                                        int i60 = iZ - 12;
                                                        byte[] bArr4 = new byte[i60];
                                                        e0Var.f0(iG2 + 12);
                                                        e0Var.u(bArr4, 0, i60);
                                                        strF = z5.j.f(bArr4);
                                                        listX = j0.x(bArr4);
                                                        x5.g gVarH = h(new e0(bArr4));
                                                        int i61 = gVarH.e;
                                                        int i62 = gVarH.f;
                                                        int i63 = gVarH.a;
                                                        int i64 = gVarH.b;
                                                        iK = gVarH.c;
                                                        i21 = i61;
                                                        i22 = i62;
                                                        iJ = i63;
                                                        i13 = i64;
                                                        str6 = "video/apv";
                                                        kVar = kVar;
                                                    } else {
                                                        i14 = iJ;
                                                        if (iZ2 == 1668246642) {
                                                            i15 = iK;
                                                            if (i14 == -1 && i15 == -1) {
                                                                int iZ3 = e0Var.z();
                                                                if (iZ3 == 1852009592 || iZ3 == 1852009571) {
                                                                    int iY3 = e0Var.Y();
                                                                    int iY4 = e0Var.Y();
                                                                    e0Var.g0(2);
                                                                    boolean z3 = iZ == 19 && (e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
                                                                    iJ = x5.g.j(iY3);
                                                                    i13 = z3 ? 1 : 2;
                                                                    i22 = i22;
                                                                    i21 = i21;
                                                                    listX = list;
                                                                    iK = x5.g.k(iY4);
                                                                } else {
                                                                    z5.v.h("BoxParsers", "Unsupported color type: " + a6.d.a(iZ3));
                                                                }
                                                            }
                                                        } else {
                                                            i15 = iK;
                                                        }
                                                    }
                                                }
                                                kVar = kVar;
                                            }
                                            listX = list;
                                        }
                                        kVar = kVar;
                                    }
                                }
                                i23 = i51;
                            }
                            iJ = i14;
                            i22 = i22;
                            i21 = i21;
                            listX = list;
                            iK = i15;
                            kVar = kVar;
                            i23 = i51;
                        }
                    }
                }
                iG = i12 + iZ;
                i19 = i3;
                i20 = i4;
                hVar2 = hVar;
                str2 = str6;
                iIntValue = iIntValue;
                str7 = str5;
                i28 = iJ;
                i29 = i13;
                drmInitDataC = drmInitDataC;
            }
            iG = i12 + iZ;
            i19 = i3;
            i20 = i4;
            hVar2 = hVar;
            str2 = str6;
            iIntValue = iIntValue;
            str7 = str5;
            i28 = iJ;
            i29 = i13;
            drmInitDataC = drmInitDataC;
        }
        if (aVarA != 0) {
            str3 = aVarA.c;
            str4 = "video/dolby-vision";
        } else {
            str3 = strF;
        }
        if (str4 == null) {
            str4 = str2;
            return;
        }
        str4 = str2;
        androidx.media3.common.a.b bVarN0 = new androidx.media3.common.a.b().i0(i5).y0(str4).U(str3).F0(iY).h0(iY2).b0(i26).a0(i27).u0(fX).x0(i10).v0(bArrY).B0(i23).k0(listX).p0(i24).q0(i25).c0(drmInitData2).n0(str);
        x5.g.b bVarE = new x5.g.b().d(i28).c(i29).e(iK);
        if (byteBufferA != null) {
            drmInitData2 = drmInitDataC;
            bArrArray = byteBufferA.array();
        } else {
            drmInitData2 = drmInitDataC;
            bArrArray = bArr;
        }
        androidx.media3.common.a.b bVarV = bVarN0.V(bVarE.f(bArrArray).g(i21).b(i22).a());
        if (aVarK != null) {
            bVarV.S(com.google.common.primitives.g.o(aVarK.a)).t0(com.google.common.primitives.g.o(aVarK.b));
        } else if (cVarN != null) {
            bVarV.S(com.google.common.primitives.g.o(cVarN.c)).t0(com.google.common.primitives.g.o(cVarN.d));
        }
        hVar.b = bVarV.P();
    }

    private static x5.u M(e0 e0Var) {
        short sM = e0Var.M();
        e0Var.g0(2);
        String strN = e0Var.N(sM);
        int iMax = Math.max(strN.lastIndexOf(43), strN.lastIndexOf(45));
        try {
            return new x5.u(new x5.u.a[]{new a6.e(Float.parseFloat(strN.substring(0, iMax)), Float.parseFloat(strN.substring(iMax, strN.length() - 1)))});
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int N(int i2) {
        int i3 = (i2 >> 16) & 255;
        int i4 = ((i2 >> 8) & 255) - 128;
        int i5 = ((i4 * 14075) / androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS) + i3;
        int i10 = (i2 & 255) - 128;
        int i11 = (i3 - ((i10 * 3455) / androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS)) - ((i4 * 7169) / androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS);
        return t0.o(i3 + ((i10 * 17790) / androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS), 0, 255) | (t0.o(i5, 0, 255) << 16) | (t0.o(i11, 0, 255) << 8);
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j2, long j3, long j4) {
        int length = jArr.length - 1;
        return jArr[0] <= j3 && j3 < jArr[t0.o(4, 0, length)] && jArr[t0.o(jArr.length - 4, 0, length)] < j4 && j4 <= j2 + 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static int c(e0 e0Var, int i2, int i3, int i4) throws x5.w {
        int iG = e0Var.g();
        e7.t.a(iG >= i3, null);
        while (iG - i3 < i4) {
            e0Var.f0(iG);
            int iZ = e0Var.z();
            e7.t.a(iZ > 0, "childAtomSize must be positive");
            if (e0Var.z() == i2) {
                return iG;
            }
            iG += iZ;
        }
        return -1;
    }

    private static String d(byte[] bArr, int i2, int i3) {
        com.google.common.base.p.y(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i4 = 0; i4 < bArr.length - 3; i4 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(N(com.google.common.primitives.g.j(bArr[i4], bArr[i4 + 1], bArr[i4 + 2], bArr[i4 + 3])))));
        }
        return "size: " + i2 + "x" + i3 + "\npalette: " + com.google.common.base.i.i(", ").e(arrayList) + "\n";
    }

    private static String e(int i2) {
        char[] cArr = {(char) (((i2 >> 10) & 31) + 96), (char) (((i2 >> 5) & 31) + 96), (char) ((i2 & 31) + 96)};
        for (int i3 = 0; i3 < 3; i3++) {
            char c2 = cArr[i3];
            if (c2 < 'a' || c2 > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static int f(int i2) {
        if (i2 == 1936684398) {
            return 1;
        }
        if (i2 == 1986618469) {
            return 2;
        }
        if (i2 == 1952807028 || i2 == 1935832172 || i2 == 1937072756 || i2 == 1668047728 || i2 == 1937072752) {
            return 3;
        }
        return i2 == 1835365473 ? 5 : -1;
    }

    public static void g(e0 e0Var) {
        int iG = e0Var.g();
        e0Var.g0(4);
        if (e0Var.z() != 1751411826) {
            iG += 4;
        }
        e0Var.f0(iG);
    }

    private static x5.g h(e0 e0Var) {
        x5.g.b bVar = new x5.g.b();
        d0 d0Var = new d0(e0Var.f());
        d0Var.p(e0Var.g() * 8);
        d0Var.s(1);
        int iH = d0Var.h(8);
        for (int i2 = 0; i2 < iH; i2++) {
            d0Var.s(1);
            int iH2 = d0Var.h(8);
            for (int i3 = 0; i3 < iH2; i3++) {
                d0Var.r(6);
                boolean zG = d0Var.g();
                d0Var.q();
                d0Var.s(11);
                d0Var.r(4);
                int iH3 = d0Var.h(4) + 8;
                bVar.g(iH3);
                bVar.b(iH3);
                d0Var.s(1);
                if (zG) {
                    int iH4 = d0Var.h(8);
                    int iH5 = d0Var.h(8);
                    d0Var.s(1);
                    bVar.d(x5.g.j(iH4)).c(d0Var.g() ? 1 : 2).e(x5.g.k(iH5));
                }
            }
        }
        return bVar.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Failed to calculate best type for var: r12v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v51 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v25 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v27 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v31 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: byte
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private static void i(z5.e0 r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, androidx.media3.common.DrmInitData r33, y7.b.h r34, int r35) throws x5.w {
        /*
            Method dump skipped, instruction units count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.b.i(z5.e0, int, int, int, int, java.lang.String, boolean, androidx.media3.common.DrmInitData, y7.b$h, int):void");
    }

    private static x5.g j(e0 e0Var) {
        x5.g.b bVar = new x5.g.b();
        d0 d0Var = new d0(e0Var.f());
        d0Var.p(e0Var.g() * 8);
        d0Var.s(1);
        int iH = d0Var.h(3);
        d0Var.r(6);
        boolean zG = d0Var.g();
        boolean zG2 = d0Var.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        d0Var.r(13);
        d0Var.q();
        int iH2 = d0Var.h(4);
        if (iH2 != 1) {
            z5.v.f("BoxParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (d0Var.g()) {
            z5.v.f("BoxParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = d0Var.g();
        d0Var.q();
        if (zG3 && d0Var.h(8) > 127) {
            z5.v.f("BoxParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = d0Var.h(3);
        d0Var.q();
        if (d0Var.g()) {
            z5.v.f("BoxParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (d0Var.g()) {
            z5.v.f("BoxParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (d0Var.g()) {
            z5.v.f("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = d0Var.h(5);
        boolean z = false;
        for (int i2 = 0; i2 <= iH4; i2++) {
            d0Var.r(12);
            if (d0Var.h(5) > 7) {
                d0Var.q();
            }
        }
        int iH5 = d0Var.h(4);
        int iH6 = d0Var.h(4);
        d0Var.r(iH5 + 1);
        d0Var.r(iH6 + 1);
        if (d0Var.g()) {
            d0Var.r(7);
        }
        d0Var.r(7);
        boolean zG4 = d0Var.g();
        if (zG4) {
            d0Var.r(2);
        }
        if ((d0Var.g() ? 2 : d0Var.h(1)) > 0 && !d0Var.g()) {
            d0Var.r(1);
        }
        if (zG4) {
            d0Var.r(3);
        }
        d0Var.r(3);
        boolean zG5 = d0Var.g();
        if (iH3 == 2 && zG5) {
            d0Var.q();
        }
        if (iH3 != 1 && d0Var.g()) {
            z = true;
        }
        if (d0Var.g()) {
            int iH7 = d0Var.h(8);
            int iH8 = d0Var.h(8);
            bVar.d(x5.g.j(iH7)).c(((z || iH7 != 1 || iH8 != 13 || d0Var.h(8) != 0) ? d0Var.h(1) : 1) != 1 ? 2 : 1).e(x5.g.k(iH8));
        }
        return bVar.a();
    }

    private static a k(e0 e0Var, int i2) {
        e0Var.f0(i2 + 8);
        e0Var.g0(4);
        return new a(e0Var.S(), e0Var.S());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    static Pair<Integer, x> l(e0 e0Var, int i2, int i3) throws x5.w {
        int i4 = i2 + 8;
        int i5 = -1;
        int i10 = 0;
        String strN = null;
        Integer numValueOf = null;
        while (i4 - i2 < i3) {
            e0Var.f0(i4);
            int iZ = e0Var.z();
            int iZ2 = e0Var.z();
            if (iZ2 == 1718775137) {
                numValueOf = Integer.valueOf(e0Var.z());
            } else if (iZ2 == 1935894637) {
                e0Var.g0(4);
                strN = e0Var.N(4);
            } else if (iZ2 == 1935894633) {
                i5 = i4;
                i10 = iZ;
            }
            i4 += iZ;
        }
        if (!"cenc".equals(strN) && !"cbc1".equals(strN) && !"cens".equals(strN) && !"cbcs".equals(strN)) {
            return null;
        }
        e7.t.a(numValueOf != null, "frma atom is mandatory");
        e7.t.a(i5 != -1, "schi atom is mandatory");
        x xVarA = A(e0Var, i5, i10, strN);
        e7.t.a(xVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (x) t0.i(xVarA));
    }

    private static Pair<long[], long[]> m(a6.d.b bVar) {
        a6.d.c cVarE = bVar.e(1701606260);
        if (cVarE == null) {
            return null;
        }
        e0 e0Var = cVarE.b;
        e0Var.f0(8);
        int iQ = q(e0Var.z());
        int iU = e0Var.U();
        long[] jArr = new long[iU];
        long[] jArr2 = new long[iU];
        for (int i2 = 0; i2 < iU; i2++) {
            jArr[i2] = iQ == 1 ? e0Var.X() : e0Var.S();
            jArr2[i2] = iQ == 1 ? e0Var.J() : e0Var.z();
            if (e0Var.M() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            e0Var.g0(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static c n(e0 e0Var, int i2) {
        e0Var.f0(i2 + 12);
        e0Var.g0(1);
        o(e0Var);
        e0Var.g0(2);
        int iQ = e0Var.Q();
        if ((iQ & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
            e0Var.g0(2);
        }
        if ((iQ & 64) != 0) {
            e0Var.g0(e0Var.Q());
        }
        if ((iQ & 32) != 0) {
            e0Var.g0(2);
        }
        e0Var.g0(1);
        o(e0Var);
        String strH = x5.v.h(e0Var.Q());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new c(strH, null, -1L, -1L);
        }
        e0Var.g0(4);
        long jS = e0Var.S();
        long jS2 = e0Var.S();
        e0Var.g0(1);
        int iO = o(e0Var);
        long j2 = jS2;
        byte[] bArr = new byte[iO];
        e0Var.u(bArr, 0, iO);
        if (j2 <= 0) {
            j2 = -1;
        }
        return new c(strH, bArr, j2, jS > 0 ? jS : -1L);
    }

    private static int o(e0 e0Var) {
        int iQ = e0Var.Q();
        int i2 = iQ & 127;
        while ((iQ & BmTrackAnimation.TRACK_MOVE_FORWARD) == 128) {
            iQ = e0Var.Q();
            i2 = (i2 << 7) | (iQ & 127);
        }
        return i2;
    }

    public static int p(int i2) {
        return i2 & 16777215;
    }

    public static int q(int i2) {
        return (i2 >> 24) & 255;
    }

    private static int r(e0 e0Var) {
        e0Var.f0(16);
        return e0Var.z();
    }

    private static x5.u s(e0 e0Var, int i2) {
        e0Var.g0(8);
        ArrayList arrayList = new ArrayList();
        while (e0Var.g() < i2) {
            x5.u.a aVarC = y7.j.c(e0Var);
            if (aVarC != null) {
                arrayList.add(aVarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new x5.u(arrayList);
    }

    private static e t(e0 e0Var) {
        long j2;
        e0Var.f0(8);
        int iQ = q(e0Var.z());
        e0Var.g0(iQ == 0 ? 8 : 16);
        long jS = e0Var.S();
        int iG = e0Var.g();
        int i2 = iQ == 0 ? 4 : 8;
        int i3 = 0;
        while (true) {
            j2 = -9223372036854775807L;
            if (i3 >= i2) {
                e0Var.g0(i2);
                break;
            }
            if (e0Var.f()[iG + i3] != -1) {
                long jS2 = iQ == 0 ? e0Var.S() : e0Var.X();
                if (jS2 == 0) {
                    break;
                }
                long jK1 = t0.k1(jS2, 1000000L, jS);
                jS = jS;
                j2 = jK1;
                break;
            }
            i3++;
        }
        return new e(jS, j2, e(e0Var.Y()));
    }

    public static x5.u u(a6.d.b bVar) {
        a6.d.c cVarE = bVar.e(1751411826);
        a6.d.c cVarE2 = bVar.e(1801812339);
        a6.d.c cVarE3 = bVar.e(1768715124);
        if (cVarE == null || cVarE2 == null || cVarE3 == null || r(cVarE.b) != 1835299937) {
            return null;
        }
        e0 e0Var = cVarE2.b;
        e0Var.f0(12);
        int iZ = e0Var.z();
        String[] strArr = new String[iZ];
        for (int i2 = 0; i2 < iZ; i2++) {
            int iZ2 = e0Var.z();
            e0Var.g0(4);
            strArr[i2] = e0Var.N(iZ2 - 8);
        }
        e0 e0Var2 = cVarE3.b;
        e0Var2.f0(8);
        ArrayList arrayList = new ArrayList();
        while (e0Var2.a() > 8) {
            int iG = e0Var2.g();
            int iZ3 = e0Var2.z();
            int iZ4 = e0Var2.z() - 1;
            if (iZ4 < 0 || iZ4 >= iZ) {
                z5.v.h("BoxParsers", "Skipped metadata with unknown key index: " + iZ4);
            } else {
                a6.b bVarH = y7.j.h(e0Var2, iG + iZ3, strArr[iZ4]);
                if (bVarH != null) {
                    arrayList.add(bVarH);
                }
            }
            e0Var2.f0(iG + iZ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new x5.u(arrayList);
    }

    private static void v(e0 e0Var, int i2, int i3, int i4, h hVar) {
        e0Var.f0(i3 + 16);
        if (i2 == 1835365492) {
            e0Var.K();
            String strK = e0Var.K();
            if (strK != null) {
                hVar.b = new androidx.media3.common.a.b().i0(i4).y0(strK).P();
            }
        }
    }

    public static a6.f w(e0 e0Var) {
        long J;
        long J2;
        e0Var.f0(8);
        if (q(e0Var.z()) == 0) {
            J = e0Var.S();
            J2 = e0Var.S();
        } else {
            J = e0Var.J();
            J2 = e0Var.J();
        }
        return new a6.f(J, J2, e0Var.S());
    }

    private static float x(e0 e0Var, int i2) {
        e0Var.f0(i2 + 8);
        return e0Var.U() / e0Var.U();
    }

    private static byte[] y(e0 e0Var, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            e0Var.f0(i4);
            int iZ = e0Var.z();
            if (e0Var.z() == 1886547818) {
                return Arrays.copyOfRange(e0Var.f(), i4, iZ + i4);
            }
            i4 += iZ;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static Pair<Integer, x> z(e0 e0Var, int i2, int i3) throws x5.w {
        Pair<Integer, x> pairL;
        int iG = e0Var.g();
        while (iG - i2 < i3) {
            e0Var.f0(iG);
            int iZ = e0Var.z();
            e7.t.a(iZ > 0, "childAtomSize must be positive");
            if (e0Var.z() == 1936289382 && (pairL = l(e0Var, iG, iZ)) != null) {
                return pairL;
            }
            iG += iZ;
        }
        return null;
    }
}
