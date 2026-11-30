package com.snap.camerakit.internal;

import android.os.Looper;
import android.util.SparseArray;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class m63 implements ad3 {
    public th4 A;
    public boolean B;
    public boolean C;
    public final gc2 a;
    public final ya6 d;
    public final h75 e;
    public final Looper f;
    public a84 g;
    public th4 h;
    public dg3 i;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean x;
    public final lm2 b = new lm2();
    public int j = 1000;
    public int[] k = new int[1000];
    public long[] l = new long[1000];
    public long[] o = new long[1000];
    public int[] n = new int[1000];
    public int[] m = new int[1000];
    public z23[] p = new z23[1000];
    public final cc5 c = new cc5(new uy2() { // from class: com.snap.camerakit.internal.l63
        @Override // com.snap.camerakit.internal.uy2
        public final void accept(Object obj) {
            ((qw2) obj).b.release();
        }
    });
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean z = true;
    public boolean y = true;

    public m63(si3 si3Var, Looper looper, ya6 ya6Var, h75 h75Var) {
        this.f = looper;
        this.d = ya6Var;
        this.e = h75Var;
        this.a = new gc2(si3Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x010d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0113  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0121  */
    @Override // com.snap.camerakit.internal.ad3
    public final void a(th4 th4Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        char c;
        cb2 cb2VarA;
        int i;
        synchronized (this) {
            z = false;
            try {
                this.z = false;
                if (!up3.p(th4Var, this.A)) {
                    if (this.c.b.size() != 0) {
                        SparseArray sparseArray = this.c.b;
                        if (((qw2) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(th4Var)) {
                            SparseArray sparseArray2 = this.c.b;
                            this.A = ((qw2) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        }
                        th4 th4Var2 = this.A;
                        str = th4Var2.l;
                        str2 = th4Var2.i;
                        ArrayList arrayList = el2.a;
                        if (str == null) {
                            c = '\n';
                            switch (str) {
                                case "audio/eac3-joc":
                                case "audio/mpeg-L1":
                                case "audio/mpeg-L2":
                                case "audio/ac3":
                                case "audio/raw":
                                case "audio/eac3":
                                case "audio/flac":
                                case "audio/mpeg":
                                case "audio/g711-alaw":
                                case "audio/g711-mlaw":
                                    z2 = true;
                                    break;
                                case "audio/mp4a-latm":
                                    if (str2 != null && (cb2VarA = el2.a(str2)) != null) {
                                        i = cb2VarA.b;
                                        if (i != 2) {
                                            if (i != 5) {
                                                c = 11;
                                            } else if (i != 29) {
                                                c = '\f';
                                            } else if (i != 42) {
                                                c = 16;
                                            } else if (i != 22) {
                                                c = CharCompanionObject.MIN_VALUE;
                                            } else if (i != 23) {
                                                c = 0;
                                            } else {
                                                c = 15;
                                            }
                                        }
                                        if (c == 0 && c != 16) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                    z2 = false;
                                    break;
                                default:
                                    z2 = false;
                                    break;
                            }
                        } else {
                            z2 = false;
                        }
                        this.B = z2;
                        this.C = false;
                        z = true;
                    }
                    this.A = th4Var;
                    th4 th4Var3 = this.A;
                    str = th4Var3.l;
                    str2 = th4Var3.i;
                    ArrayList arrayList2 = el2.a;
                    if (str == null) {
                        c = '\n';
                        switch (str) {
                            case -2123537834:
                                if (str.equals("audio/eac3-joc")) {
                                }
                                break;
                            case -432837260:
                                if (str.equals("audio/mpeg-L1")) {
                                }
                                break;
                            case -432837259:
                                if (str.equals("audio/mpeg-L2")) {
                                }
                                break;
                            case -53558318:
                                if (str.equals("audio/mp4a-latm")) {
                                }
                                break;
                            case 187078296:
                                if (str.equals("audio/ac3")) {
                                }
                                break;
                            case 187094639:
                                if (str.equals("audio/raw")) {
                                }
                                break;
                            case 1504578661:
                                if (str.equals("audio/eac3")) {
                                }
                                break;
                            case 1504619009:
                                if (str.equals("audio/flac")) {
                                }
                                break;
                            case 1504831518:
                                if (str.equals("audio/mpeg")) {
                                }
                                break;
                            case 1903231877:
                                if (str.equals("audio/g711-alaw")) {
                                }
                                break;
                            case 1903589369:
                                if (str.equals("audio/g711-mlaw")) {
                                }
                                break;
                        }
                        /*  JADX ERROR: Method code generation error
                            java.lang.NullPointerException: Switch insn not found in header
                            	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeSynchronizedRegion(RegionGen.java:240)
                            	at jadx.core.dex.regions.SynchronizedRegion.generate(SynchronizedRegion.java:44)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            */
                        /*
                            Method dump skipped, instruction units count: 384
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.snap.camerakit.internal.m63.a(com.snap.camerakit.internal.th4):void");
                    }

                    @Override // com.snap.camerakit.internal.ad3
                    public final int b(fj5 fj5Var, int i, boolean z) throws EOFException, InterruptedIOException {
                        gc2 gc2Var = this.a;
                        int iA = gc2Var.a(i);
                        i22 i22Var = gc2Var.e;
                        p73 p73Var = i22Var.d;
                        int iA2 = ((h23) fj5Var).a(p73Var.a, ((int) (gc2Var.f - i22Var.a)) + p73Var.b, iA);
                        if (iA2 == -1) {
                            if (z) {
                                return -1;
                            }
                            throw new EOFException();
                        }
                        long j = gc2Var.f + ((long) iA2);
                        gc2Var.f = j;
                        i22 i22Var2 = gc2Var.e;
                        if (j == i22Var2.b) {
                            gc2Var.e = i22Var2.e;
                        }
                        return iA2;
                    }

                    /* JADX WARN: Code duplicated, block: B:63:0x0126 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #0 {all -> 0x0063, blocks: (B:23:0x0045, B:25:0x0049, B:28:0x005d, B:29:0x0062, B:32:0x0066, B:36:0x006e, B:41:0x00ba, B:43:0x00be, B:45:0x00c3, B:47:0x00d9, B:49:0x00e1, B:50:0x00e4, B:51:0x00e9, B:52:0x00ea, B:54:0x00f2, B:57:0x0101, B:58:0x0112, B:59:0x0117, B:60:0x0118, B:61:0x011d, B:63:0x0126, B:44:0x00c1, B:39:0x00a1), top: B:68:0x0045 }] */
                    @Override // com.snap.camerakit.internal.ad3
                    public final void c(long j, int i, int i2, int i3, z23 z23Var) {
                        int i4;
                        int i5;
                        int i6 = i & 1;
                        boolean z = i6 != 0;
                        if (this.y) {
                            if (!z) {
                                return;
                            } else {
                                this.y = false;
                            }
                        }
                        if (this.B) {
                            if (j < this.u) {
                                return;
                            }
                            if (i6 == 0) {
                                if (!this.C) {
                                    LogInstrumentation.w("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.A);
                                    this.C = true;
                                }
                                i |= 1;
                            }
                        }
                        long j2 = (this.a.f - ((long) i2)) - ((long) i3);
                        synchronized (this) {
                            try {
                                int i7 = this.q;
                                if (i7 > 0) {
                                    int iL = l(i7 - 1);
                                    if (this.l[iL] + ((long) this.m[iL]) > j2) {
                                        throw new IllegalArgumentException();
                                    }
                                }
                                this.x = (536870912 & i) != 0;
                                this.w = Math.max(this.w, j);
                                int iL2 = l(this.q);
                                this.o[iL2] = j;
                                this.l[iL2] = j2;
                                this.m[iL2] = i2;
                                this.n[iL2] = i;
                                this.p[iL2] = z23Var;
                                this.k[iL2] = 0;
                                if (this.c.b.size() != 0) {
                                    SparseArray sparseArray = this.c.b;
                                    if (!((qw2) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(this.A)) {
                                    }
                                    i4 = this.q + 1;
                                    this.q = i4;
                                    i5 = this.j;
                                    if (i4 == i5) {
                                        int i8 = i5 + 1000;
                                        int[] iArr = new int[i8];
                                        long[] jArr = new long[i8];
                                        long[] jArr2 = new long[i8];
                                        int[] iArr2 = new int[i8];
                                        int[] iArr3 = new int[i8];
                                        z23[] z23VarArr = new z23[i8];
                                        int i9 = this.s;
                                        int i10 = i5 - i9;
                                        System.arraycopy(this.l, i9, jArr, 0, i10);
                                        System.arraycopy(this.o, this.s, jArr2, 0, i10);
                                        System.arraycopy(this.n, this.s, iArr2, 0, i10);
                                        System.arraycopy(this.m, this.s, iArr3, 0, i10);
                                        System.arraycopy(this.p, this.s, z23VarArr, 0, i10);
                                        System.arraycopy(this.k, this.s, iArr, 0, i10);
                                        int i11 = this.s;
                                        System.arraycopy(this.l, 0, jArr, i10, i11);
                                        System.arraycopy(this.o, 0, jArr2, i10, i11);
                                        System.arraycopy(this.n, 0, iArr2, i10, i11);
                                        System.arraycopy(this.m, 0, iArr3, i10, i11);
                                        System.arraycopy(this.p, 0, z23VarArr, i10, i11);
                                        System.arraycopy(this.k, 0, iArr, i10, i11);
                                        this.l = jArr;
                                        this.o = jArr2;
                                        this.n = iArr2;
                                        this.m = iArr3;
                                        this.p = z23VarArr;
                                        this.k = iArr;
                                        this.s = 0;
                                        this.j = i8;
                                    }
                                }
                                g16 g16Var = this.d != null ? g16.a : g16.a;
                                cc5 cc5Var = this.c;
                                int i12 = this.r + this.q;
                                th4 th4Var = this.A;
                                th4Var.getClass();
                                qw2 qw2Var = new qw2(th4Var, g16Var);
                                if (cc5Var.a == -1) {
                                    if (cc5Var.b.size() != 0) {
                                        throw new IllegalStateException();
                                    }
                                    cc5Var.a = 0;
                                }
                                if (cc5Var.b.size() > 0) {
                                    SparseArray sparseArray2 = cc5Var.b;
                                    int iKeyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
                                    if (i12 < iKeyAt) {
                                        throw new IllegalArgumentException();
                                    }
                                    if (iKeyAt == i12) {
                                        uy2 uy2Var = cc5Var.c;
                                        SparseArray sparseArray3 = cc5Var.b;
                                        uy2Var.accept(sparseArray3.valueAt(sparseArray3.size() - 1));
                                    }
                                }
                                cc5Var.b.append(i12, qw2Var);
                                i4 = this.q + 1;
                                this.q = i4;
                                i5 = this.j;
                                if (i4 == i5) {
                                    int i13 = i5 + 1000;
                                    int[] iArr4 = new int[i13];
                                    long[] jArr3 = new long[i13];
                                    long[] jArr4 = new long[i13];
                                    int[] iArr5 = new int[i13];
                                    int[] iArr6 = new int[i13];
                                    z23[] z23VarArr2 = new z23[i13];
                                    int i14 = this.s;
                                    int i15 = i5 - i14;
                                    System.arraycopy(this.l, i14, jArr3, 0, i15);
                                    System.arraycopy(this.o, this.s, jArr4, 0, i15);
                                    System.arraycopy(this.n, this.s, iArr5, 0, i15);
                                    System.arraycopy(this.m, this.s, iArr6, 0, i15);
                                    System.arraycopy(this.p, this.s, z23VarArr2, 0, i15);
                                    System.arraycopy(this.k, this.s, iArr4, 0, i15);
                                    int i16 = this.s;
                                    System.arraycopy(this.l, 0, jArr3, i15, i16);
                                    System.arraycopy(this.o, 0, jArr4, i15, i16);
                                    System.arraycopy(this.n, 0, iArr5, i15, i16);
                                    System.arraycopy(this.m, 0, iArr6, i15, i16);
                                    System.arraycopy(this.p, 0, z23VarArr2, i15, i16);
                                    System.arraycopy(this.k, 0, iArr4, i15, i16);
                                    this.l = jArr3;
                                    this.o = jArr4;
                                    this.n = iArr5;
                                    this.m = iArr6;
                                    this.p = z23VarArr2;
                                    this.k = iArr4;
                                    this.s = 0;
                                    this.j = i13;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    public final int d(long j, boolean z, int i, int i2) {
                        int i3 = -1;
                        for (int i4 = 0; i4 < i2; i4++) {
                            long j2 = this.o[i];
                            if (j2 > j) {
                                break;
                            }
                            if (!z || (this.n[i] & 1) != 0) {
                                if (j2 == j) {
                                    return i4;
                                }
                                i3 = i4;
                            }
                            i++;
                            if (i == this.j) {
                                i = 0;
                            }
                        }
                        return i3;
                    }

                    public final long e(int i) {
                        long j = this.v;
                        long jMax = Long.MIN_VALUE;
                        if (i != 0) {
                            int iL = l(i - 1);
                            for (int i2 = 0; i2 < i; i2++) {
                                jMax = Math.max(jMax, this.o[iL]);
                                if ((this.n[iL] & 1) != 0) {
                                    break;
                                }
                                iL--;
                                if (iL == -1) {
                                    iL = this.j - 1;
                                }
                            }
                        }
                        this.v = Math.max(j, jMax);
                        this.q -= i;
                        int i3 = this.r + i;
                        this.r = i3;
                        int i4 = this.s + i;
                        this.s = i4;
                        int i5 = this.j;
                        if (i4 >= i5) {
                            this.s = i4 - i5;
                        }
                        int i6 = this.t - i;
                        this.t = i6;
                        if (i6 < 0) {
                            this.t = 0;
                        }
                        this.c.a(i3);
                        if (this.q != 0) {
                            return this.l[this.s];
                        }
                        int i7 = this.s;
                        if (i7 == 0) {
                            i7 = this.j;
                        }
                        int i8 = i7 - 1;
                        return this.l[i8] + ((long) this.m[i8]);
                    }

                    public final void f() {
                        long jE;
                        gc2 gc2Var = this.a;
                        synchronized (this) {
                            int i = this.q;
                            jE = i == 0 ? -1L : e(i);
                        }
                        gc2Var.e(jE);
                    }

                    public final void g(int i, t70 t70Var) {
                        gc2 gc2Var = this.a;
                        while (i > 0) {
                            int iA = gc2Var.a(i);
                            i22 i22Var = gc2Var.e;
                            p73 p73Var = i22Var.d;
                            t70Var.d(p73Var.a, ((int) (gc2Var.f - i22Var.a)) + p73Var.b, iA);
                            i -= iA;
                            long j = gc2Var.f + ((long) iA);
                            gc2Var.f = j;
                            i22 i22Var2 = gc2Var.e;
                            if (j == i22Var2.b) {
                                gc2Var.e = i22Var2.e;
                            }
                        }
                        gc2Var.getClass();
                    }

                    public final void i(th4 th4Var, sr4 sr4Var) {
                        th4 th4Var2;
                        th4 th4Var3 = this.h;
                        boolean z = th4Var3 == null;
                        sv1 sv1Var = z ? null : th4Var3.o;
                        this.h = th4Var;
                        sv1 sv1Var2 = th4Var.o;
                        ya6 ya6Var = this.d;
                        if (ya6Var != null) {
                            int iA = ya6Var.a(th4Var);
                            s54 s54Var = new s54(th4Var);
                            s54Var.D = iA;
                            th4Var2 = new th4(s54Var);
                        } else {
                            th4Var2 = th4Var;
                        }
                        sr4Var.b = th4Var2;
                        sr4Var.a = this.i;
                        if (this.d == null) {
                            return;
                        }
                        if (z || !up3.p(sv1Var, sv1Var2)) {
                            dg3 dg3Var = this.i;
                            dg3 dg3VarB = this.d.b(this.f, this.e, th4Var);
                            this.i = dg3VarB;
                            sr4Var.a = dg3VarB;
                            if (dg3Var != null) {
                                dg3Var.d(this.e);
                            }
                        }
                    }

                    public final synchronized boolean j(long j, boolean z) throws Throwable {
                        try {
                            try {
                                q();
                                int iL = l(this.t);
                                int i = this.t;
                                int i2 = this.q;
                                if (i == i2 || j < this.o[iL] || (j > this.w && !z)) {
                                    return false;
                                }
                                int iD = d(j, true, iL, i2 - i);
                                if (iD == -1) {
                                    return false;
                                }
                                this.u = j;
                                this.t += iD;
                                return true;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }

                    public final synchronized boolean k(boolean z) {
                        th4 th4Var;
                        int i = this.t;
                        boolean z2 = false;
                        if (i == this.q) {
                            if (z || this.x || ((th4Var = this.A) != null && th4Var != this.h)) {
                                z2 = true;
                            }
                            return z2;
                        }
                        if (((qw2) this.c.b(this.r + i)).a != this.h) {
                            return true;
                        }
                        int iL = l(this.t);
                        dg3 dg3Var = this.i;
                        if (dg3Var == null || dg3Var.e() == 4 || ((this.n[iL] & 1073741824) == 0 && this.i.f())) {
                            z2 = true;
                        }
                        return z2;
                    }

                    public final int l(int i) {
                        int i2 = this.s + i;
                        int i3 = this.j;
                        return i2 < i3 ? i2 : i2 - i3;
                    }

                    public final synchronized long m() {
                        return this.w;
                    }

                    public final void n(boolean z) {
                        gc2 gc2Var = this.a;
                        i22 i22Var = gc2Var.c;
                        if (i22Var.c) {
                            i22 i22Var2 = gc2Var.e;
                            int i = (((int) (i22Var2.a - i22Var.a)) / 65536) + (i22Var2.c ? 1 : 0);
                            p73[] p73VarArr = new p73[i];
                            int i2 = 0;
                            while (i2 < i) {
                                p73VarArr[i2] = i22Var.d;
                                i22Var.d = null;
                                i22 i22Var3 = i22Var.e;
                                i22Var.e = null;
                                i2++;
                                i22Var = i22Var3;
                            }
                            ((pa3) gc2Var.a).c(p73VarArr);
                        }
                        i22 i22Var4 = new i22(0L);
                        gc2Var.c = i22Var4;
                        gc2Var.d = i22Var4;
                        gc2Var.e = i22Var4;
                        gc2Var.f = 0L;
                        ((pa3) gc2Var.a).a();
                        this.q = 0;
                        this.r = 0;
                        this.s = 0;
                        this.t = 0;
                        this.y = true;
                        this.u = Long.MIN_VALUE;
                        this.v = Long.MIN_VALUE;
                        this.w = Long.MIN_VALUE;
                        this.x = false;
                        cc5 cc5Var = this.c;
                        for (int i3 = 0; i3 < cc5Var.b.size(); i3++) {
                            cc5Var.c.accept(cc5Var.b.valueAt(i3));
                        }
                        cc5Var.a = -1;
                        cc5Var.b.clear();
                        if (z) {
                            this.A = null;
                            this.z = true;
                        }
                    }

                    public final synchronized th4 o() {
                        return this.z ? null : this.A;
                    }

                    public final synchronized void p(int i) {
                        if (i >= 0) {
                            int i2 = this.t + i;
                            if (i2 <= this.q) {
                                this.t = i2;
                            }
                        }
                        throw new IllegalArgumentException();
                    }

                    public final synchronized void q() {
                        this.t = 0;
                        gc2 gc2Var = this.a;
                        gc2Var.d = gc2Var.c;
                    }
                }
