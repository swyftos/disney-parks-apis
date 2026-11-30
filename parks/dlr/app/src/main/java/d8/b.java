package d8;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.collect.v0;
import h6.b0;
import h6.c0;
import h6.q0;
import j7.f0;
import j7.g0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] a = q0.x0("OpusHead");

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

    /* JADX INFO: renamed from: d8.b$b, reason: collision with other inner class name */
    private static final class C0141b {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final c0 f;
        private final c0 g;
        private int h;
        private int i;

        public C0141b(c0 c0Var, c0 c0Var2, boolean z) throws e6.w {
            this.g = c0Var;
            this.f = c0Var2;
            this.e = z;
            c0Var2.f0(12);
            this.a = c0Var2.U();
            c0Var.f0(12);
            this.i = c0Var.U();
            j7.t.a(c0Var.z() == 1, "first_chunk must be 1");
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
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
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
        private final c0 c;

        public i(i6.d.c cVar, androidx.media3.common.a aVar) {
            c0 c0Var = cVar.b;
            this.c = c0Var;
            c0Var.f0(12);
            int iU = c0Var.U();
            if ("audio/raw".equals(aVar.o)) {
                int iN0 = q0.n0(aVar.I, aVar.G);
                if (iU % iN0 != 0) {
                    h6.t.h("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iN0 + ", stsz sample size: " + iU);
                    iU = iN0;
                }
            }
            this.a = iU == 0 ? -1 : iU;
            this.b = c0Var.U();
        }

        @Override // d8.b.f
        public int getFixedSampleSize() {
            return this.a;
        }

        @Override // d8.b.f
        public int getSampleCount() {
            return this.b;
        }

        @Override // d8.b.f
        public int readNextSampleSize() {
            int i = this.a;
            return i == -1 ? this.c.U() : i;
        }
    }

    static final class j implements f {
        private final c0 a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        public j(i6.d.c cVar) {
            c0 c0Var = cVar.b;
            this.a = c0Var;
            c0Var.f0(12);
            this.c = c0Var.U() & ApduCommand.APDU_DATA_MAX_LENGTH;
            this.b = c0Var.U();
        }

        @Override // d8.b.f
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // d8.b.f
        public int getSampleCount() {
            return this.b;
        }

        @Override // d8.b.f
        public int readNextSampleSize() {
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

    private static x A(c0 c0Var, int i2, int i3, String str) {
        int i4;
        int i5;
        int i10 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i10 - i2 >= i3) {
                return null;
            }
            c0Var.f0(i10);
            int iZ = c0Var.z();
            if (c0Var.z() == 1952804451) {
                int iQ = q(c0Var.z());
                c0Var.g0(1);
                if (iQ == 0) {
                    c0Var.g0(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int iQ2 = c0Var.Q();
                    i4 = iQ2 & 15;
                    i5 = (iQ2 & 240) >> 4;
                }
                boolean z = c0Var.Q() == 1;
                int iQ3 = c0Var.Q();
                byte[] bArr2 = new byte[16];
                c0Var.u(bArr2, 0, 16);
                if (z && iQ3 == 0) {
                    int iQ4 = c0Var.Q();
                    bArr = new byte[iQ4];
                    c0Var.u(bArr, 0, iQ4);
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
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: d8.b$b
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
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: d8.b$b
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
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: d8.b$b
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
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v7 ??, new type: d8.b$b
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
    public static d8.z B(d8.w r43, i6.d.b r44, j7.f0 r45, boolean r46) throws e6.w {
        /*
            Method dump skipped, instruction units count: 1657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.b.B(d8.w, i6.d$b, j7.f0, boolean):d8.z");
    }

    private static d C(c0 c0Var, int i2, int i3) throws e6.w {
        c0Var.f0(i2 + 8);
        int iG = c0Var.g();
        while (iG - i2 < i3) {
            c0Var.f0(iG);
            int iZ = c0Var.z();
            j7.t.a(iZ > 0, "childAtomSize must be positive");
            if (c0Var.z() == 1937011305) {
                c0Var.g0(4);
                int iQ = c0Var.Q();
                return new d(new g((iQ & 1) == 1, (iQ & 2) == 2, (iQ & 8) == 8));
            }
            iG += iZ;
        }
        return null;
    }

    private static h D(c0 c0Var, k kVar, String str, DrmInitData drmInitData, boolean z) throws e6.w {
        c0Var.f0(12);
        int iZ = c0Var.z();
        h hVar = new h(iZ);
        for (int i2 = 0; i2 < iZ; i2++) {
            int iG = c0Var.g();
            int iZ2 = c0Var.z();
            j7.t.a(iZ2 > 0, "childAtomSize must be positive");
            int iZ3 = c0Var.z();
            if (iZ3 == 1635148593 || iZ3 == 1635148595 || iZ3 == 1701733238 || iZ3 == 1831958048 || iZ3 == 1836070006 || iZ3 == 1752589105 || iZ3 == 1751479857 || iZ3 == 1932670515 || iZ3 == 1211250227 || iZ3 == 1748121139 || iZ3 == 1987063864 || iZ3 == 1987063865 || iZ3 == 1635135537 || iZ3 == 1685479798 || iZ3 == 1685479729 || iZ3 == 1685481573 || iZ3 == 1685481521 || iZ3 == 1634760241) {
                L(c0Var, iZ3, iG, iZ2, kVar.a, str, kVar.d, drmInitData, hVar, i2);
            } else if (iZ3 == 1836069985 || iZ3 == 1701733217 || iZ3 == 1633889587 || iZ3 == 1700998451 || iZ3 == 1633889588 || iZ3 == 1835823201 || iZ3 == 1685353315 || iZ3 == 1685353317 || iZ3 == 1685353320 || iZ3 == 1685353324 || iZ3 == 1685353336 || iZ3 == 1935764850 || iZ3 == 1935767394 || iZ3 == 1819304813 || iZ3 == 1936684916 || iZ3 == 1953984371 || iZ3 == 778924082 || iZ3 == 778924083 || iZ3 == 1835557169 || iZ3 == 1835560241 || iZ3 == 1634492771 || iZ3 == 1634492791 || iZ3 == 1970037111 || iZ3 == 1332770163 || iZ3 == 1716281667 || iZ3 == 1767992678 || iZ3 == 1768973165 || iZ3 == 1718641517) {
                i(c0Var, iZ3, iG, iZ2, kVar.a, str, z, drmInitData, hVar, i2);
            } else if (iZ3 == 1414810956 || iZ3 == 1954034535 || iZ3 == 2004251764 || iZ3 == 1937010800 || iZ3 == 1664495672 || iZ3 == 1836070003) {
                h hVar2 = hVar;
                E(c0Var, iZ3, iG, iZ2, kVar, str, hVar2);
                hVar = hVar2;
            } else if (iZ3 == 1835365492) {
                v(c0Var, iZ3, iG, kVar.a, hVar);
            } else if (iZ3 == 1667329389) {
                hVar.b = new androidx.media3.common.a.b().i0(kVar.a).y0("application/x-camera-motion").P();
            }
            c0Var.f0(iG + iZ2);
        }
        return hVar;
    }

    private static void E(c0 c0Var, int i2, int i3, int i4, k kVar, String str, h hVar) {
        c0Var.f0(i3 + 16);
        String str2 = "application/ttml+xml";
        v0 v0VarZ = null;
        long j2 = Long.MAX_VALUE;
        if (i2 != 1414810956) {
            if (i2 == 1954034535) {
                int i5 = i4 - 16;
                byte[] bArr = new byte[i5];
                c0Var.u(bArr, 0, i5);
                v0VarZ = v0.z(bArr);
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
                int iG = c0Var.g();
                c0Var.g0(4);
                if (c0Var.z() == 1702061171) {
                    c cVarN = n(c0Var, iG);
                    if (cVarN.b == null || cVarN.b.length != 64) {
                        return;
                    }
                    v0VarZ = v0.z(q0.x0(d(cVarN.b, kVar.e, kVar.f)));
                    str2 = "application/vobsub";
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            hVar.b = new androidx.media3.common.a.b().i0(kVar.a).y0(str2).n0(str).C0(j2).k0(v0VarZ).P();
        }
    }

    private static k F(c0 c0Var) {
        long j2;
        c0Var.f0(8);
        int iQ = q(c0Var.z());
        c0Var.g0(iQ == 0 ? 8 : 16);
        int iZ = c0Var.z();
        c0Var.g0(4);
        int iG = c0Var.g();
        int i2 = iQ == 0 ? 4 : 8;
        int i3 = 0;
        while (true) {
            j2 = -9223372036854775807L;
            if (i3 >= i2) {
                c0Var.g0(i2);
                break;
            }
            if (c0Var.f()[iG + i3] != -1) {
                long jS = iQ == 0 ? c0Var.S() : c0Var.X();
                if (jS == 0) {
                    break;
                }
                j2 = jS;
                break;
            }
            i3++;
        }
        c0Var.g0(10);
        int i4 = 0;
        long j3 = j2;
        int iY = c0Var.Y();
        c0Var.g0(4);
        int iZ2 = c0Var.z();
        int iZ3 = c0Var.z();
        c0Var.g0(4);
        int iZ4 = c0Var.z();
        int iZ5 = c0Var.z();
        if (iZ2 == 0 && iZ3 == 65536 && ((iZ4 == -65536 || iZ4 == 65536) && iZ5 == 0)) {
            i4 = 90;
        } else if (iZ2 == 0 && iZ3 == -65536 && ((iZ4 == 65536 || iZ4 == -65536) && iZ5 == 0)) {
            i4 = 270;
        } else if ((iZ2 == -65536 || iZ2 == 65536) && iZ3 == 0 && iZ4 == 0 && iZ5 == -65536) {
            i4 = 180;
        }
        int i5 = i4;
        c0Var.g0(16);
        short sM = c0Var.M();
        c0Var.g0(2);
        return new k(iZ, j3, iY, i5, sM, c0Var.M());
    }

    public static w G(i6.d.b bVar, i6.d.c cVar, long j2, DrmInitData drmInitData, boolean z, boolean z2) throws e6.w {
        long[] jArr;
        long[] jArr2;
        androidx.media3.common.a aVarP;
        i6.d.b bVarD;
        Pair<long[], long[]> pairM;
        i6.d.b bVar2 = (i6.d.b) com.google.common.base.s.s(bVar.d(1835297121));
        int iF = f(r(((i6.d.c) com.google.common.base.s.s(bVar2.e(1751411826))).b));
        if (iF == -1) {
            return null;
        }
        k kVarF = F(((i6.d.c) com.google.common.base.s.s(bVar.e(1953196132))).b);
        long j3 = j2 == -9223372036854775807L ? kVarF.b : j2;
        long j4 = w(cVar.b).c;
        long jJ1 = j3 != -9223372036854775807L ? q0.j1(j3, 1000000L, j4) : -9223372036854775807L;
        i6.d.b bVar3 = (i6.d.b) com.google.common.base.s.s(((i6.d.b) com.google.common.base.s.s(bVar2.d(1835626086))).d(1937007212));
        e eVarT = t(((i6.d.c) com.google.common.base.s.s(bVar2.e(1835296868))).b);
        i6.d.c cVarE = bVar3.e(1937011556);
        if (cVarE == null) {
            h6.t.h("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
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
            i6.c cVar2 = new i6.c(kVarF.c);
            androidx.media3.common.a.b bVarB = hVarD.b.b();
            e6.u uVar = hVarD.b.l;
            aVarP = bVarB.r0(uVar != null ? uVar.a(cVar2) : new e6.u(cVar2)).P();
        } else {
            aVarP = hVarD.b;
        }
        return new w(kVarF.a, iF, eVarT.a, j4, jJ1, eVarT.b, aVarP, hVarD.d, hVarD.a, hVarD.c, jArr, jArr2);
    }

    public static List<z> H(i6.d.b bVar, f0 f0Var, long j2, DrmInitData drmInitData, boolean z, boolean z2, com.google.common.base.k<w, w> kVar, boolean z3) throws e6.w {
        w wVar;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < bVar.d.size(); i2++) {
            i6.d.b bVar2 = bVar.d.get(i2);
            if (bVar2.a == 1953653099 && (wVar = (w) kVar.apply(G(bVar2, (i6.d.c) com.google.common.base.s.s(bVar.e(1836476516)), j2, drmInitData, z, z2))) != null) {
                arrayList.add(B(wVar, (i6.d.b) com.google.common.base.s.s(((i6.d.b) com.google.common.base.s.s(((i6.d.b) com.google.common.base.s.s(bVar2.d(1835297121))).d(1835626086))).d(1937007212)), f0Var, z3));
            }
        }
        return arrayList;
    }

    public static e6.u I(i6.d.c cVar) {
        c0 c0Var = cVar.b;
        c0Var.f0(8);
        e6.u uVar = new e6.u(new e6.u.a[0]);
        while (c0Var.a() >= 8) {
            int iG = c0Var.g();
            int iZ = c0Var.z();
            int iZ2 = c0Var.z();
            if (iZ2 == 1835365473) {
                c0Var.f0(iG);
                uVar = uVar.b(J(c0Var, iG + iZ));
            } else if (iZ2 == 1936553057) {
                c0Var.f0(iG);
                uVar = uVar.b(u.b(c0Var, iG + iZ));
            } else if (iZ2 == -1451722374) {
                uVar = uVar.b(M(c0Var));
            }
            c0Var.f0(iG + iZ);
        }
        return uVar;
    }

    private static e6.u J(c0 c0Var, int i2) {
        c0Var.g0(8);
        g(c0Var);
        while (c0Var.g() < i2) {
            int iG = c0Var.g();
            int iZ = c0Var.z();
            if (c0Var.z() == 1768715124) {
                c0Var.f0(iG);
                return s(c0Var, iG + iZ);
            }
            c0Var.f0(iG + iZ);
        }
        return null;
    }

    static l K(c0 c0Var, int i2, int i3) throws e6.w {
        c0Var.f0(i2 + 8);
        int iG = c0Var.g();
        d dVarC = null;
        while (iG - i2 < i3) {
            c0Var.f0(iG);
            int iZ = c0Var.z();
            j7.t.a(iZ > 0, "childAtomSize must be positive");
            if (c0Var.z() == 1702454643) {
                dVarC = C(c0Var, iG, iZ);
            }
            iG += iZ;
        }
        if (dVarC == null) {
            return null;
        }
        return new l(dVarC);
    }

    /* JADX WARN: Code duplicated, block: B:211:0x0506  */
    private static void L(c0 c0Var, int i2, int i3, int i4, int i5, String str, int i10, DrmInitData drmInitData, h hVar, int i11) throws e6.w {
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
        c0Var.f0(i19 + 16);
        c0Var.g0(16);
        int iY = c0Var.Y();
        int iY2 = c0Var.Y();
        c0Var.g0(50);
        int iG = c0Var.g();
        int iIntValue = i2;
        if (iIntValue == 1701733238) {
            Pair<Integer, x> pairZ = z(c0Var, i19, i20);
            if (pairZ != null) {
                iIntValue = ((Integer) pairZ.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((x) pairZ.second).b);
                hVar2.a[i11] = (x) pairZ.second;
            }
            c0Var.f0(iG);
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
        i6.a aVarA = null;
        List<byte[]> listZ = null;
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
        i6.g.k kVar = null;
        boolean z = false;
        while (true) {
            if (iG - i19 >= i20) {
                bArr = null;
                break;
            }
            c0Var.f0(iG);
            int iG2 = c0Var.g();
            int iZ = c0Var.z();
            if (iZ == 0 && c0Var.g() - i3 == i20) {
                bArr = null;
                break;
            }
            j7.t.a(iZ > 0, "childAtomSize must be positive");
            int iZ2 = c0Var.z();
            if (iZ2 == 1635148611) {
                j7.t.a(str2 == null, null);
                c0Var.f0(iG2 + 8);
                j7.d dVarB = j7.d.b(c0Var);
                List<byte[]> list2 = dVarB.a;
                hVar2.c = dVarB.b;
                if (!z) {
                    fX = dVarB.k;
                }
                String str8 = dVarB.l;
                int i30 = dVarB.j;
                int i31 = dVarB.g;
                int i32 = dVarB.h;
                listZ = list2;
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
                    j7.t.a(str2 == null, null);
                    c0Var.f0(iG2 + 8);
                    g0 g0VarA = g0.a(c0Var);
                    List<byte[]> list3 = g0VarA.a;
                    hVar2.c = g0VarA.b;
                    if (!z) {
                        fX = g0VarA.n;
                    }
                    int i35 = g0VarA.o;
                    int i36 = g0VarA.c;
                    String str9 = g0VarA.p;
                    int i37 = g0VarA.m;
                    listZ = list3;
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
                        j7.t.a("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                        i6.g.k kVar2 = kVar;
                        j7.t.a(kVar2 != null && kVar2.b.size() >= 2, "must have at least two layers");
                        c0Var.f0(iG2 + 8);
                        g0 g0VarC = g0.c(c0Var, (i6.g.k) com.google.common.base.s.s(kVar2));
                        j7.t.a(hVar2.c == g0VarC.b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i45 = g0VarC.j;
                        int i46 = i28;
                        if (i45 != -1) {
                            j7.t.a(i46 == i45, "colorSpace must be the same for both views");
                        }
                        int i47 = g0VarC.k;
                        int i48 = i29;
                        if (i47 != -1) {
                            j7.t.a(i48 == i47, "colorRange must be the same for both views");
                        }
                        int i49 = g0VarC.l;
                        if (i49 != -1) {
                            int i50 = iK;
                            i18 = i50;
                            j7.t.a(i50 == i49, "colorTransfer must be the same for both views");
                        } else {
                            i18 = iK;
                        }
                        j7.t.a(i21 == g0VarC.h, "bitdepthLuma must be the same for both views");
                        j7.t.a(i22 == g0VarC.i, "bitdepthChroma must be the same for both views");
                        List<byte[]> listM = listZ;
                        if (listM != null) {
                            listM = v0.m().k(listM).k(g0VarC.a).m();
                        } else {
                            j7.t.a(false, "initializationData must be already set from hvcC atom");
                        }
                        kVar = kVar2;
                        drmInitDataC = drmInitDataC;
                        str6 = "video/mv-hevc";
                        iIntValue = iIntValue;
                        i13 = i48;
                        iJ = i46;
                        iK = i18;
                        strF = g0VarC.p;
                        listZ = listM;
                    } else {
                        List<byte[]> listL = listZ;
                        iJ = i28;
                        i13 = i29;
                        iK = iK;
                        i6.g.k kVar3 = kVar;
                        if (iZ2 == 1986361461) {
                            l lVarK = K(c0Var, iG2, iZ);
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
                                j7.t.a(lVarK.b(), "both eye views must be marked as available");
                                j7.t.a(!lVarK.a.a.c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i17 = i23;
                                i23 = i17;
                            }
                            kVar = kVar3;
                            listZ = listL;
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
                                aVarA = i6.a.a(c0Var);
                            } else {
                                if (iZ2 == 1987076931) {
                                    j7.t.a(str2 == null, null);
                                    String str10 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    c0Var.f0(iG2 + 12);
                                    byte bQ = (byte) c0Var.Q();
                                    byte bQ2 = (byte) c0Var.Q();
                                    int iQ = c0Var.Q();
                                    i21 = iQ >> 4;
                                    iIntValue = iIntValue;
                                    byte b = (byte) ((iQ >> 1) & 7);
                                    if (str10.equals("video/x-vnd.on2.vp9")) {
                                        listL = h6.h.l(bQ, bQ2, (byte) i21, b);
                                    }
                                    boolean z2 = (iQ & 1) != 0;
                                    int iQ2 = c0Var.Q();
                                    int iQ3 = c0Var.Q();
                                    int iJ2 = e6.g.j(iQ2);
                                    int i52 = z2 ? 1 : 2;
                                    iK = e6.g.k(iQ3);
                                    drmInitDataC = drmInitDataC;
                                    i22 = i21;
                                    i13 = i52;
                                    kVar = kVar;
                                    iJ = iJ2;
                                    str6 = str10;
                                    listZ = listL;
                                } else {
                                    iIntValue = iIntValue;
                                    if (iZ2 == 1635135811) {
                                        int i53 = iZ - 8;
                                        byte[] bArr2 = new byte[i53];
                                        c0Var.u(bArr2, 0, i53);
                                        listZ = v0.z(bArr2);
                                        c0Var.f0(iG2 + 8);
                                        e6.g gVarJ = j(c0Var);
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
                                        byteBuffer.putShort(c0Var.M());
                                        byteBuffer.putShort(c0Var.M());
                                        byteBufferA = byteBuffer;
                                        listZ = listL;
                                        str6 = str2;
                                        iK = iK;
                                    } else {
                                        if (iZ2 == 1835295606) {
                                            if (byteBufferA == null) {
                                                byteBufferA = a();
                                            }
                                            ByteBuffer byteBuffer2 = byteBufferA;
                                            short sM = c0Var.M();
                                            short sM2 = c0Var.M();
                                            short sM3 = c0Var.M();
                                            str6 = str2;
                                            short sM4 = c0Var.M();
                                            short sM5 = c0Var.M();
                                            int i58 = i22;
                                            short sM6 = c0Var.M();
                                            int i59 = i21;
                                            short sM7 = c0Var.M();
                                            drmInitDataC = drmInitDataC;
                                            short sM8 = c0Var.M();
                                            long jS = c0Var.S();
                                            long jS2 = c0Var.S();
                                            byteBuffer2.position(1);
                                            byteBuffer2.putShort(sM5);
                                            byteBuffer2.putShort(sM6);
                                            byteBuffer2.putShort(sM);
                                            byteBuffer2.putShort(sM2);
                                            byteBuffer2.putShort(sM3);
                                            byteBuffer2.putShort(sM4);
                                            byteBuffer2.putShort(sM7);
                                            byteBuffer2.putShort(sM8);
                                            byteBuffer2.putShort((short) (jS / ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT));
                                            byteBuffer2.putShort((short) (jS2 / ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT));
                                            byteBufferA = byteBuffer2;
                                            i22 = i58;
                                            i21 = i59;
                                            listZ = listL;
                                        } else {
                                            drmInitDataC = drmInitDataC;
                                            list = listL;
                                            str6 = str2;
                                            i22 = i22;
                                            i21 = i21;
                                            if (iZ2 == 1681012275) {
                                                j7.t.a(str6 == null, null);
                                                str6 = str5;
                                            } else if (iZ2 == 1702061171) {
                                                j7.t.a(str6 == null, null);
                                                cVarN = n(c0Var, iG2);
                                                String str11 = cVarN.a;
                                                byte[] bArr3 = cVarN.b;
                                                listZ = bArr3 != null ? v0.z(bArr3) : list;
                                                str6 = str11;
                                                i22 = i22;
                                                i21 = i21;
                                            } else if (iZ2 == 1651798644) {
                                                aVarK = k(c0Var, iG2);
                                            } else {
                                                if (iZ2 == 1885434736) {
                                                    fX = x(c0Var, iG2);
                                                    i22 = i22;
                                                    i21 = i21;
                                                    iK = iK;
                                                    listZ = list;
                                                    z = true;
                                                } else if (iZ2 == 1937126244) {
                                                    bArrY = y(c0Var, iG2, iZ);
                                                } else if (iZ2 == 1936995172) {
                                                    int iQ4 = c0Var.Q();
                                                    c0Var.g0(3);
                                                    if (iQ4 != 0) {
                                                        i16 = i51;
                                                    } else {
                                                        int iQ5 = c0Var.Q();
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
                                                    listZ = list;
                                                    kVar = kVar;
                                                    i23 = i16;
                                                } else {
                                                    if (iZ2 == 1634760259) {
                                                        int i60 = iZ - 12;
                                                        byte[] bArr4 = new byte[i60];
                                                        c0Var.f0(iG2 + 12);
                                                        c0Var.u(bArr4, 0, i60);
                                                        strF = h6.h.f(bArr4);
                                                        listZ = v0.z(bArr4);
                                                        e6.g gVarH = h(new c0(bArr4));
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
                                                                int iZ3 = c0Var.z();
                                                                if (iZ3 == 1852009592 || iZ3 == 1852009571) {
                                                                    int iY3 = c0Var.Y();
                                                                    int iY4 = c0Var.Y();
                                                                    c0Var.g0(2);
                                                                    boolean z3 = iZ == 19 && (c0Var.Q() & 128) != 0;
                                                                    iJ = e6.g.j(iY3);
                                                                    i13 = z3 ? 1 : 2;
                                                                    i22 = i22;
                                                                    i21 = i21;
                                                                    listZ = list;
                                                                    iK = e6.g.k(iY4);
                                                                } else {
                                                                    h6.t.h("BoxParsers", "Unsupported color type: " + i6.d.a(iZ3));
                                                                }
                                                            }
                                                        } else {
                                                            i15 = iK;
                                                        }
                                                    }
                                                }
                                                kVar = kVar;
                                            }
                                            listZ = list;
                                        }
                                        kVar = kVar;
                                    }
                                }
                                i23 = i51;
                            }
                            iJ = i14;
                            i22 = i22;
                            i21 = i21;
                            listZ = list;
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
        androidx.media3.common.a.b bVarN0 = new androidx.media3.common.a.b().i0(i5).y0(str4).U(str3).F0(iY).h0(iY2).b0(i26).a0(i27).u0(fX).x0(i10).v0(bArrY).B0(i23).k0(listZ).p0(i24).q0(i25).c0(drmInitData2).n0(str);
        e6.g.b bVarE = new e6.g.b().d(i28).c(i29).e(iK);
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

    private static e6.u M(c0 c0Var) {
        short sM = c0Var.M();
        c0Var.g0(2);
        String strN = c0Var.N(sM);
        int iMax = Math.max(strN.lastIndexOf(43), strN.lastIndexOf(45));
        try {
            return new e6.u(new i6.e(Float.parseFloat(strN.substring(0, iMax)), Float.parseFloat(strN.substring(iMax, strN.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int N(int i2) {
        int i3 = (i2 >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH;
        int i4 = ((i2 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH) - 128;
        int i5 = (i2 & ApduCommand.APDU_DATA_MAX_LENGTH) - 128;
        return q0.o(i3 + ((i5 * 17790) / 10000), 0, ApduCommand.APDU_DATA_MAX_LENGTH) | (q0.o(((i4 * 14075) / 10000) + i3, 0, ApduCommand.APDU_DATA_MAX_LENGTH) << 16) | (q0.o((i3 - ((i5 * 3455) / 10000)) - ((i4 * 7169) / 10000), 0, ApduCommand.APDU_DATA_MAX_LENGTH) << 8);
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j2, long j3, long j4) {
        int length = jArr.length - 1;
        return jArr[0] <= j3 && j3 < jArr[q0.o(4, 0, length)] && jArr[q0.o(jArr.length - 4, 0, length)] < j4 && j4 <= j2 + 2;
    }

    private static int c(c0 c0Var, int i2, int i3, int i4) throws e6.w {
        int iG = c0Var.g();
        j7.t.a(iG >= i3, null);
        while (iG - i3 < i4) {
            c0Var.f0(iG);
            int iZ = c0Var.z();
            j7.t.a(iZ > 0, "childAtomSize must be positive");
            if (c0Var.z() == i2) {
                return iG;
            }
            iG += iZ;
        }
        return -1;
    }

    private static String d(byte[] bArr, int i2, int i3) {
        com.google.common.base.s.y(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i4 = 0; i4 < bArr.length - 3; i4 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(N(com.google.common.primitives.g.j(bArr[i4], bArr[i4 + 1], bArr[i4 + 2], bArr[i4 + 3])))));
        }
        return "size: " + i2 + "x" + i3 + "\npalette: " + com.google.common.base.l.k(", ").f(arrayList) + "\n";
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

    public static void g(c0 c0Var) {
        int iG = c0Var.g();
        c0Var.g0(4);
        if (c0Var.z() != 1751411826) {
            iG += 4;
        }
        c0Var.f0(iG);
    }

    private static e6.g h(c0 c0Var) {
        e6.g.b bVar = new e6.g.b();
        b0 b0Var = new b0(c0Var.f());
        b0Var.p(c0Var.g() * 8);
        b0Var.s(1);
        int iH = b0Var.h(8);
        for (int i2 = 0; i2 < iH; i2++) {
            b0Var.s(1);
            int iH2 = b0Var.h(8);
            for (int i3 = 0; i3 < iH2; i3++) {
                b0Var.r(6);
                boolean zG = b0Var.g();
                b0Var.q();
                b0Var.s(11);
                b0Var.r(4);
                int iH3 = b0Var.h(4) + 8;
                bVar.g(iH3);
                bVar.b(iH3);
                b0Var.s(1);
                if (zG) {
                    int iH4 = b0Var.h(8);
                    int iH5 = b0Var.h(8);
                    b0Var.s(1);
                    bVar.d(e6.g.j(iH4)).c(b0Var.g() ? 1 : 2).e(e6.g.k(iH5));
                }
            }
        }
        return bVar.a();
    }

    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: androidx.media3.common.a$b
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
    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: androidx.media3.common.a$b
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
    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: androidx.media3.common.a$b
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
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: androidx.media3.common.a$b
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
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: androidx.media3.common.a$b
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
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: androidx.media3.common.a$b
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
    private static void i(h6.c0 r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, androidx.media3.common.DrmInitData r33, d8.b.h r34, int r35) throws e6.w {
        /*
            Method dump skipped, instruction units count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.b.i(h6.c0, int, int, int, int, java.lang.String, boolean, androidx.media3.common.DrmInitData, d8.b$h, int):void");
    }

    private static e6.g j(c0 c0Var) {
        e6.g.b bVar = new e6.g.b();
        b0 b0Var = new b0(c0Var.f());
        b0Var.p(c0Var.g() * 8);
        b0Var.s(1);
        int iH = b0Var.h(3);
        b0Var.r(6);
        boolean zG = b0Var.g();
        boolean zG2 = b0Var.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        b0Var.r(13);
        b0Var.q();
        int iH2 = b0Var.h(4);
        if (iH2 != 1) {
            h6.t.f("BoxParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (b0Var.g()) {
            h6.t.f("BoxParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = b0Var.g();
        b0Var.q();
        if (zG3 && b0Var.h(8) > 127) {
            h6.t.f("BoxParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = b0Var.h(3);
        b0Var.q();
        if (b0Var.g()) {
            h6.t.f("BoxParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (b0Var.g()) {
            h6.t.f("BoxParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (b0Var.g()) {
            h6.t.f("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = b0Var.h(5);
        boolean z = false;
        for (int i2 = 0; i2 <= iH4; i2++) {
            b0Var.r(12);
            if (b0Var.h(5) > 7) {
                b0Var.q();
            }
        }
        int iH5 = b0Var.h(4);
        int iH6 = b0Var.h(4);
        b0Var.r(iH5 + 1);
        b0Var.r(iH6 + 1);
        if (b0Var.g()) {
            b0Var.r(7);
        }
        b0Var.r(7);
        boolean zG4 = b0Var.g();
        if (zG4) {
            b0Var.r(2);
        }
        if ((b0Var.g() ? 2 : b0Var.h(1)) > 0 && !b0Var.g()) {
            b0Var.r(1);
        }
        if (zG4) {
            b0Var.r(3);
        }
        b0Var.r(3);
        boolean zG5 = b0Var.g();
        if (iH3 == 2 && zG5) {
            b0Var.q();
        }
        if (iH3 != 1 && b0Var.g()) {
            z = true;
        }
        if (b0Var.g()) {
            int iH7 = b0Var.h(8);
            int iH8 = b0Var.h(8);
            bVar.d(e6.g.j(iH7)).c(((z || iH7 != 1 || iH8 != 13 || b0Var.h(8) != 0) ? b0Var.h(1) : 1) != 1 ? 2 : 1).e(e6.g.k(iH8));
        }
        return bVar.a();
    }

    private static a k(c0 c0Var, int i2) {
        c0Var.f0(i2 + 8);
        c0Var.g0(4);
        return new a(c0Var.S(), c0Var.S());
    }

    static Pair<Integer, x> l(c0 c0Var, int i2, int i3) throws e6.w {
        int i4 = i2 + 8;
        int i5 = -1;
        int i10 = 0;
        String strN = null;
        Integer numValueOf = null;
        while (i4 - i2 < i3) {
            c0Var.f0(i4);
            int iZ = c0Var.z();
            int iZ2 = c0Var.z();
            if (iZ2 == 1718775137) {
                numValueOf = Integer.valueOf(c0Var.z());
            } else if (iZ2 == 1935894637) {
                c0Var.g0(4);
                strN = c0Var.N(4);
            } else if (iZ2 == 1935894633) {
                i5 = i4;
                i10 = iZ;
            }
            i4 += iZ;
        }
        if (!"cenc".equals(strN) && !"cbc1".equals(strN) && !"cens".equals(strN) && !"cbcs".equals(strN)) {
            return null;
        }
        j7.t.a(numValueOf != null, "frma atom is mandatory");
        j7.t.a(i5 != -1, "schi atom is mandatory");
        x xVarA = A(c0Var, i5, i10, strN);
        j7.t.a(xVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (x) q0.i(xVarA));
    }

    private static Pair<long[], long[]> m(i6.d.b bVar) {
        i6.d.c cVarE = bVar.e(1701606260);
        if (cVarE == null) {
            return null;
        }
        c0 c0Var = cVarE.b;
        c0Var.f0(8);
        int iQ = q(c0Var.z());
        int iU = c0Var.U();
        long[] jArr = new long[iU];
        long[] jArr2 = new long[iU];
        for (int i2 = 0; i2 < iU; i2++) {
            jArr[i2] = iQ == 1 ? c0Var.X() : c0Var.S();
            jArr2[i2] = iQ == 1 ? c0Var.J() : c0Var.z();
            if (c0Var.M() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c0Var.g0(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static c n(c0 c0Var, int i2) {
        c0Var.f0(i2 + 12);
        c0Var.g0(1);
        o(c0Var);
        c0Var.g0(2);
        int iQ = c0Var.Q();
        if ((iQ & 128) != 0) {
            c0Var.g0(2);
        }
        if ((iQ & 64) != 0) {
            c0Var.g0(c0Var.Q());
        }
        if ((iQ & 32) != 0) {
            c0Var.g0(2);
        }
        c0Var.g0(1);
        o(c0Var);
        String strH = e6.v.h(c0Var.Q());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new c(strH, null, -1L, -1L);
        }
        c0Var.g0(4);
        long jS = c0Var.S();
        long jS2 = c0Var.S();
        c0Var.g0(1);
        int iO = o(c0Var);
        long j2 = jS2;
        byte[] bArr = new byte[iO];
        c0Var.u(bArr, 0, iO);
        if (j2 <= 0) {
            j2 = -1;
        }
        return new c(strH, bArr, j2, jS > 0 ? jS : -1L);
    }

    private static int o(c0 c0Var) {
        int iQ = c0Var.Q();
        int i2 = iQ & SignalFilter.MAX_RSSI;
        while ((iQ & 128) == 128) {
            iQ = c0Var.Q();
            i2 = (i2 << 7) | (iQ & SignalFilter.MAX_RSSI);
        }
        return i2;
    }

    public static int p(int i2) {
        return i2 & 16777215;
    }

    public static int q(int i2) {
        return (i2 >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH;
    }

    private static int r(c0 c0Var) {
        c0Var.f0(16);
        return c0Var.z();
    }

    private static e6.u s(c0 c0Var, int i2) {
        c0Var.g0(8);
        ArrayList arrayList = new ArrayList();
        while (c0Var.g() < i2) {
            e6.u.a aVarC = d8.j.c(c0Var);
            if (aVarC != null) {
                arrayList.add(aVarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new e6.u(arrayList);
    }

    private static e t(c0 c0Var) {
        long j2;
        c0Var.f0(8);
        int iQ = q(c0Var.z());
        c0Var.g0(iQ == 0 ? 8 : 16);
        long jS = c0Var.S();
        int iG = c0Var.g();
        int i2 = iQ == 0 ? 4 : 8;
        int i3 = 0;
        while (true) {
            j2 = -9223372036854775807L;
            if (i3 >= i2) {
                c0Var.g0(i2);
                break;
            }
            if (c0Var.f()[iG + i3] != -1) {
                long jS2 = iQ == 0 ? c0Var.S() : c0Var.X();
                if (jS2 == 0) {
                    break;
                }
                long jJ1 = q0.j1(jS2, 1000000L, jS);
                jS = jS;
                j2 = jJ1;
                break;
            }
            i3++;
        }
        return new e(jS, j2, e(c0Var.Y()));
    }

    public static e6.u u(i6.d.b bVar) {
        i6.d.c cVarE = bVar.e(1751411826);
        i6.d.c cVarE2 = bVar.e(1801812339);
        i6.d.c cVarE3 = bVar.e(1768715124);
        if (cVarE == null || cVarE2 == null || cVarE3 == null || r(cVarE.b) != 1835299937) {
            return null;
        }
        c0 c0Var = cVarE2.b;
        c0Var.f0(12);
        int iZ = c0Var.z();
        String[] strArr = new String[iZ];
        for (int i2 = 0; i2 < iZ; i2++) {
            int iZ2 = c0Var.z();
            c0Var.g0(4);
            strArr[i2] = c0Var.N(iZ2 - 8);
        }
        c0 c0Var2 = cVarE3.b;
        c0Var2.f0(8);
        ArrayList arrayList = new ArrayList();
        while (c0Var2.a() > 8) {
            int iG = c0Var2.g();
            int iZ3 = c0Var2.z();
            int iZ4 = c0Var2.z() - 1;
            if (iZ4 < 0 || iZ4 >= iZ) {
                h6.t.h("BoxParsers", "Skipped metadata with unknown key index: " + iZ4);
            } else {
                i6.b bVarH = d8.j.h(c0Var2, iG + iZ3, strArr[iZ4]);
                if (bVarH != null) {
                    arrayList.add(bVarH);
                }
            }
            c0Var2.f0(iG + iZ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new e6.u(arrayList);
    }

    private static void v(c0 c0Var, int i2, int i3, int i4, h hVar) {
        c0Var.f0(i3 + 16);
        if (i2 == 1835365492) {
            c0Var.K();
            String strK = c0Var.K();
            if (strK != null) {
                hVar.b = new androidx.media3.common.a.b().i0(i4).y0(strK).P();
            }
        }
    }

    public static i6.f w(c0 c0Var) {
        long J;
        long J2;
        c0Var.f0(8);
        if (q(c0Var.z()) == 0) {
            J = c0Var.S();
            J2 = c0Var.S();
        } else {
            J = c0Var.J();
            J2 = c0Var.J();
        }
        return new i6.f(J, J2, c0Var.S());
    }

    private static float x(c0 c0Var, int i2) {
        c0Var.f0(i2 + 8);
        return c0Var.U() / c0Var.U();
    }

    private static byte[] y(c0 c0Var, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            c0Var.f0(i4);
            int iZ = c0Var.z();
            if (c0Var.z() == 1886547818) {
                return Arrays.copyOfRange(c0Var.f(), i4, iZ + i4);
            }
            i4 += iZ;
        }
        return null;
    }

    private static Pair<Integer, x> z(c0 c0Var, int i2, int i3) throws e6.w {
        Pair<Integer, x> pairL;
        int iG = c0Var.g();
        while (iG - i2 < i3) {
            c0Var.f0(iG);
            int iZ = c0Var.z();
            j7.t.a(iZ > 0, "childAtomSize must be positive");
            if (c0Var.z() == 1936289382 && (pairL = l(c0Var, iG, iZ)) != null) {
                return pairL;
            }
            iG += iZ;
        }
        return null;
    }
}
