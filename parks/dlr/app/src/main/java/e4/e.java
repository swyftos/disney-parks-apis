package e4;

import androidx.core.app.NotificationCompat;
import f4.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static float U0 = 0.5f;
    int A0;
    int B0;
    boolean C0;
    boolean D0;
    boolean E0;
    public boolean F;
    boolean F0;
    public boolean G;
    boolean G0;
    boolean H0;
    boolean I0;
    int J0;
    int K0;
    boolean L0;
    private boolean M;
    boolean M0;
    public float[] N0;
    protected e[] O0;
    protected e[] P0;
    e Q0;
    e R0;
    public int S0;
    public int T0;
    public d X;
    public d[] Y;
    protected ArrayList<d> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean[] f11203a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public b[] f11205b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f4.c f11206c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public e f11207c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f4.c f11208d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    int f11209d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    int f11211e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f11213f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected int f11215g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected int f11217h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected int f11219i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    int f11221j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    int f11223k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected int f11225l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected int f11227m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f11229n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f11230o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected int f11231o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f11233p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    float f11235q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    float f11237r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Object f11239s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f11241t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f11243u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f11245v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private String f11247w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private String f11249x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    int f11251y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    int f11253z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11202a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p[] f11204b = new p[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f4.l f11210e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f4.n f11212f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f11214g = {true, true};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f11216h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11218i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11220j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11222k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11224l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11226m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d4.a f11228n = new d4.a(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11232p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11234q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11236r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11238s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11240t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11242u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11244v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11246w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11248x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f11250y = new int[2];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11252z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int H = -1;
    float I = 1.0f;
    private int[] J = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float K = 0.0f;
    private boolean L = false;
    private boolean N = false;
    private int O = 0;
    private int P = 0;
    public d Q = new d(this, d.b.LEFT);
    public d R = new d(this, d.b.TOP);
    public d S = new d(this, d.b.RIGHT);
    public d T = new d(this, d.b.BOTTOM);
    public d U = new d(this, d.b.BASELINE);
    d V = new d(this, d.b.CENTER_X);
    d W = new d(this, d.b.CENTER_Y);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f11255b;

        static {
            int[] iArr = new int[b.values().length];
            f11255b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11255b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11255b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11255b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f11254a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11254a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11254a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11254a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11254a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11254a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11254a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11254a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11254a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.X = dVar;
        this.Y = new d[]{this.Q, this.S, this.R, this.T, this.U, dVar};
        this.Z = new ArrayList<>();
        this.f11203a0 = new boolean[2];
        b bVar = b.FIXED;
        this.f11205b0 = new b[]{bVar, bVar};
        this.f11207c0 = null;
        this.f11209d0 = 0;
        this.f11211e0 = 0;
        this.f11213f0 = 0.0f;
        this.f11215g0 = -1;
        this.f11217h0 = 0;
        this.f11219i0 = 0;
        this.f11221j0 = 0;
        this.f11223k0 = 0;
        this.f11225l0 = 0;
        this.f11227m0 = 0;
        this.f11229n0 = 0;
        float f6 = U0;
        this.f11235q0 = f6;
        this.f11237r0 = f6;
        this.f11241t0 = 0;
        this.f11243u0 = 0;
        this.f11245v0 = false;
        this.f11247w0 = null;
        this.f11249x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new e[]{null, null};
        this.P0 = new e[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
    }

    private void A0(StringBuilder sb, String str, float f6, float f7) {
        if (f6 == f7) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f6);
        sb.append(",\n");
    }

    private void B0(StringBuilder sb, String str, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i6);
        sb.append(",\n");
    }

    private void C0(StringBuilder sb, String str, float f6, int i6) {
        if (f6 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f6);
        sb.append(",");
        sb.append(i6);
        sb.append("");
        sb.append("],\n");
    }

    private void R(StringBuilder sb, String str, int i6, int i7, int i8, int i9, int i10, int i11, float f6, float f7) {
        sb.append(str);
        sb.append(" :  {\n");
        B0(sb, "      size", i6, 0);
        B0(sb, "      min", i7, 0);
        B0(sb, "      max", i8, Integer.MAX_VALUE);
        B0(sb, "      matchMin", i10, 0);
        B0(sb, "      matchDef", i11, 0);
        A0(sb, "      matchPercent", f6, 1.0f);
        sb.append("    },\n");
    }

    private void S(StringBuilder sb, String str, d dVar) {
        if (dVar.f11197f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(dVar.f11197f);
        sb.append("'");
        if (dVar.f11199h != Integer.MIN_VALUE || dVar.f11198g != 0) {
            sb.append(",");
            sb.append(dVar.f11198g);
            if (dVar.f11199h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(dVar.f11199h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    private void d() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    private boolean h0(int i6) {
        d dVar;
        d dVar2;
        int i7 = i6 * 2;
        d[] dVarArr = this.Y;
        d dVar3 = dVarArr[i7];
        d dVar4 = dVar3.f11197f;
        return (dVar4 == null || dVar4.f11197f == dVar3 || (dVar2 = (dVar = dVarArr[i7 + 1]).f11197f) == null || dVar2.f11197f != dVar) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0184  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x022c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:324:0x051f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:345:0x054e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:366:0x058e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:373:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:81:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code duplicated, block: B:87:0x0129  */
    /* JADX WARN: Code duplicated, block: B:90:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0134  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x0159  */
    private void i(b4.d dVar, boolean z5, boolean z6, boolean z7, boolean z8, b4.i iVar, b4.i iVar2, b bVar, boolean z9, d dVar2, d dVar3, int i6, int i7, int i8, int i9, float f6, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, int i12, int i13, float f7, boolean z15) {
        int i14;
        boolean z16;
        int i15;
        int i16;
        int i17;
        int iMin;
        int i18;
        int i19;
        int i20;
        boolean z17;
        d.b bVarK;
        d.b bVar2;
        b4.i iVarQ;
        b4.i iVarQ2;
        int i21;
        char c6;
        char c7;
        d dVar4;
        boolean z18;
        b4.i iVar3;
        boolean z19;
        boolean z20;
        int i22;
        int i23;
        boolean z21;
        boolean z22;
        b4.i iVar4;
        e eVar;
        int i24;
        boolean z23;
        int iMin2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        e eVar2;
        int i32;
        e eVar3;
        dVar = dVar;
        int i33 = i13;
        b4.i iVarQ3 = dVar.q(dVar2);
        b4.i iVarQ4 = dVar.q(dVar3);
        b4.i iVarQ5 = dVar.q(dVar2.j());
        b4.i iVarQ6 = dVar.q(dVar3.j());
        b4.d.x();
        boolean zO = dVar2.o();
        boolean zO2 = dVar3.o();
        boolean zO3 = this.X.o();
        int i34 = zO2 ? (zO ? 1 : 0) + 1 : zO ? 1 : 0;
        if (zO3) {
            i34++;
        }
        int i35 = z10 ? 3 : i10;
        int i36 = a.f11255b[bVar.ordinal()];
        if (i36 != 1 && i36 != 2 && i36 != 3 && i36 == 4) {
            i14 = i35;
            z16 = i14 != 4;
            i15 = this.f11224l;
            if (i15 != -1 && z5) {
                this.f11224l = -1;
                i7 = i15;
                z16 = false;
            }
            i16 = this.f11226m;
            if (i16 != -1 || z5) {
                i16 = i7;
            } else {
                this.f11226m = -1;
                z16 = false;
            }
            i17 = i16;
            if (this.f11243u0 == 8) {
                iMin = 0;
                z16 = false;
            } else {
                iMin = i17;
            }
            if (!z15) {
                if (zO && !zO2 && !zO3) {
                    dVar.f(iVarQ3, i6);
                } else if (zO && !zO2) {
                    i18 = 8;
                    dVar.e(iVarQ3, iVarQ5, dVar2.f(), 8);
                }
                i18 = 8;
            } else {
                i18 = 8;
            }
            if (!z16) {
                if (i34 == 2 && !z10 && (i14 == 1 || i14 == 0)) {
                    int iMax = Math.max(i12, iMin);
                    if (i33 > 0) {
                        iMax = Math.min(i33, iMax);
                    }
                    dVar.e(iVarQ4, iVarQ3, iMax, 8);
                    z17 = false;
                } else {
                    if (i12 == -2) {
                        i19 = iMin;
                    } else {
                        i19 = i12;
                    }
                    if (i33 == -2) {
                        i20 = iMin;
                    } else {
                        i20 = i33;
                    }
                    if (iMin > 0 && i14 != 1) {
                        iMin = 0;
                    }
                    if (i19 > 0) {
                        dVar.h(iVarQ4, iVarQ3, i19, 8);
                        iMin = Math.max(iMin, i19);
                    }
                    if (i20 > 0) {
                        if (z6 || i14 != 1) {
                            dVar.j(iVarQ4, iVarQ3, i20, 8);
                        }
                        iMin = Math.min(iMin, i20);
                    }
                    if (i14 == 1) {
                        if (z6) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 8);
                        } else if (z12) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, 8);
                        } else {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, 8);
                        }
                        iVarQ4 = iVarQ4;
                        z17 = z16;
                        iVarQ6 = iVarQ6;
                        z8 = z8;
                        i19 = i19;
                        i33 = i20;
                        i34 = i34 == true ? 1 : 0;
                    } else {
                        if (i14 == 2) {
                            bVarK = dVar2.k();
                            bVar2 = d.b.TOP;
                            if (bVarK != bVar2 || dVar2.k() == d.b.BOTTOM) {
                                iVarQ = dVar.q(this.f11207c0.q(bVar2));
                                iVarQ2 = dVar.q(this.f11207c0.q(d.b.BOTTOM));
                            } else {
                                iVarQ = dVar.q(this.f11207c0.q(d.b.LEFT));
                                iVarQ2 = dVar.q(this.f11207c0.q(d.b.RIGHT));
                            }
                            b4.i iVar5 = iVarQ2;
                            iVarQ4 = iVarQ4;
                            dVar.d(dVar.r().k(iVarQ4, iVarQ3, iVar5, iVarQ, f7));
                            if (z6) {
                                z16 = false;
                            }
                            z17 = z16;
                            z8 = z8;
                        } else {
                            iVarQ4 = iVarQ4;
                            z17 = z16;
                            z8 = true;
                        }
                        i33 = i20;
                    }
                }
                if (z15) {
                    i21 = 8;
                    c6 = 1;
                    c7 = 2;
                } else {
                    if (z12) {
                        if (zO && !zO2 && !zO3) {
                            i26 = 5;
                            z23 = z6;
                            i32 = i26;
                        } else if (zO || zO2) {
                            if (zO && zO2) {
                                dVar.e(iVarQ4, iVarQ6, -dVar3.f(), 8);
                                if (z6) {
                                    if (this.f11220j && iVarQ3.f8529g && (eVar2 = this.f11207c0) != null) {
                                        f fVar = (f) eVar2;
                                        if (z5) {
                                            fVar.D1(dVar2);
                                        } else {
                                            fVar.I1(dVar2);
                                        }
                                    } else {
                                        i26 = 5;
                                        dVar.h(iVarQ3, iVar, 0, 5);
                                    }
                                }
                                z23 = z6;
                                i32 = i26;
                            } else {
                                if (!zO && zO2) {
                                    e eVar4 = dVar2.f11197f.f11195d;
                                    e eVar5 = dVar3.f11197f.f11195d;
                                    e eVarM = M();
                                    int i37 = 6;
                                    if (!z17) {
                                        z18 = true;
                                        if (iVarQ5.f8529g && iVarQ6.f8529g) {
                                            b4.i iVar6 = iVarQ6;
                                            dVar.c(iVarQ3, iVarQ5, dVar2.f(), f6, iVar6, iVarQ4, dVar3.f(), 8);
                                            if (z6 && z8) {
                                                int iF = dVar3.f11197f != null ? dVar3.f() : 0;
                                                if (iVar6 != iVar2) {
                                                    dVar.h(iVar2, iVarQ4, iF, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        b4.i iVar7 = iVarQ6;
                                        iVarQ3 = iVarQ3;
                                        iVar3 = iVar7;
                                        dVar = dVar;
                                        iVarQ5 = iVarQ5;
                                        z19 = true;
                                        z20 = true;
                                        i37 = 6;
                                        i22 = 5;
                                        i23 = 4;
                                        z21 = false;
                                    } else if (i14 == 0) {
                                        if (i33 != 0 || i19 != 0) {
                                            i30 = 5;
                                            i31 = 5;
                                            z20 = true;
                                            z21 = false;
                                            z19 = true;
                                        } else if (iVarQ5.f8529g && iVarQ6.f8529g) {
                                            dVar.e(iVarQ3, iVarQ5, dVar2.f(), 8);
                                            dVar.e(iVarQ4, iVarQ6, -dVar3.f(), 8);
                                            return;
                                        } else {
                                            i30 = 8;
                                            i31 = 8;
                                            z20 = false;
                                            z21 = true;
                                            z19 = false;
                                        }
                                        if ((eVar4 instanceof e4.a) || (eVar5 instanceof e4.a)) {
                                            iVar3 = iVarQ6;
                                            z18 = true;
                                            i23 = 4;
                                        } else {
                                            iVar3 = iVarQ6;
                                            i23 = i31;
                                            z18 = true;
                                        }
                                        i22 = i30;
                                        iVarQ5 = iVarQ5;
                                        i37 = 6;
                                    } else {
                                        if (i14 == 2) {
                                            if ((eVar4 instanceof e4.a) || (eVar5 instanceof e4.a)) {
                                                iVar3 = iVarQ6;
                                                z18 = true;
                                                i23 = 4;
                                            } else {
                                                iVar3 = iVarQ6;
                                                z18 = true;
                                                i23 = 5;
                                            }
                                            i22 = 5;
                                        } else if (i14 == 1) {
                                            b4.i iVar8 = iVarQ6;
                                            iVarQ3 = iVarQ3;
                                            iVar3 = iVar8;
                                            iVarQ5 = iVarQ5;
                                            i37 = 6;
                                            z18 = true;
                                            i23 = 4;
                                            i22 = 8;
                                        } else if (i14 != 3) {
                                            z18 = true;
                                            b4.i iVar9 = iVarQ6;
                                            iVarQ3 = iVarQ3;
                                            iVar3 = iVar9;
                                            dVar = dVar;
                                            iVarQ5 = iVarQ5;
                                            i37 = 6;
                                            i23 = 4;
                                            i22 = 5;
                                            z19 = false;
                                            z20 = false;
                                            z21 = false;
                                        } else if (this.H == -1) {
                                            if (z13) {
                                                b4.i iVar10 = iVarQ6;
                                                iVarQ3 = iVarQ3;
                                                iVar3 = iVar10;
                                                dVar = dVar;
                                                iVarQ5 = iVarQ5;
                                                z18 = true;
                                                i37 = z6 ? 5 : 4;
                                            } else {
                                                b4.i iVar11 = iVarQ6;
                                                iVarQ3 = iVarQ3;
                                                iVar3 = iVar11;
                                                dVar = dVar;
                                                iVarQ5 = iVarQ5;
                                                z18 = true;
                                                i37 = 8;
                                            }
                                            i23 = 5;
                                            i22 = 8;
                                            z19 = true;
                                            z20 = true;
                                            z21 = true;
                                        } else {
                                            if (z10) {
                                                if (i11 != 2) {
                                                    z18 = true;
                                                    if (i11 != 1) {
                                                        i28 = 8;
                                                        i29 = 5;
                                                    }
                                                    iVar3 = iVarQ6;
                                                    i22 = i28;
                                                    i23 = i29;
                                                    z19 = z18;
                                                    z20 = z19;
                                                    z21 = z20;
                                                } else {
                                                    z18 = true;
                                                }
                                                i28 = 5;
                                                i29 = 4;
                                                iVar3 = iVarQ6;
                                                i22 = i28;
                                                i23 = i29;
                                                z19 = z18;
                                                z20 = z19;
                                                z21 = z20;
                                            } else {
                                                z18 = true;
                                                if (i33 > 0) {
                                                    iVar3 = iVarQ6;
                                                    z19 = true;
                                                    z20 = true;
                                                    z21 = true;
                                                    i23 = 5;
                                                } else if (i33 != 0 || i19 != 0) {
                                                    iVar3 = iVarQ6;
                                                    z19 = true;
                                                    z20 = true;
                                                    z21 = true;
                                                    i23 = 4;
                                                } else if (z13) {
                                                    iVar3 = iVarQ6;
                                                    i22 = (eVar4 == eVarM || eVar5 == eVarM) ? 5 : 4;
                                                    z19 = true;
                                                    z20 = true;
                                                    z21 = true;
                                                    i23 = 4;
                                                } else {
                                                    iVar3 = iVarQ6;
                                                    z19 = true;
                                                    z20 = true;
                                                    z21 = true;
                                                    i23 = 8;
                                                }
                                                i22 = 5;
                                            }
                                            dVar = dVar;
                                        }
                                        z19 = true;
                                        z20 = true;
                                        z21 = false;
                                    }
                                    if (z19 && iVarQ5 == iVar3 && eVar4 != eVarM) {
                                        z19 = false;
                                        z22 = false;
                                    } else {
                                        z22 = z18;
                                    }
                                    if (z20) {
                                        if (z17 || z11 || z13 || iVarQ5 != iVar || iVar3 != iVar2) {
                                            i27 = i37;
                                            z23 = z6;
                                        } else {
                                            i27 = 8;
                                            z23 = false;
                                            i22 = 8;
                                            z22 = false;
                                        }
                                        b4.i iVar12 = iVarQ3;
                                        eVar = eVarM;
                                        i24 = 8;
                                        b4.i iVar13 = iVarQ4;
                                        dVar.c(iVar12, iVarQ5, dVar2.f(), f6, iVar3, iVar13, dVar3.f(), i27);
                                        b4.i iVar14 = iVar3;
                                        iVar4 = iVar12;
                                        iVarQ6 = iVar14;
                                        iVarQ4 = iVar13;
                                    } else {
                                        iVarQ6 = iVar3;
                                        iVar4 = iVarQ3;
                                        eVar = eVarM;
                                        z18 = z18;
                                        i24 = 8;
                                        z23 = z6;
                                    }
                                    if (this.f11243u0 == i24 && !dVar3.m()) {
                                        return;
                                    }
                                    if (z19) {
                                        int i38 = (!z23 || iVarQ5 == iVarQ6 || z17 || !((eVar4 instanceof e4.a) || (eVar5 instanceof e4.a))) ? i22 : 6;
                                        dVar.h(iVar4, iVarQ5, dVar2.f(), i38);
                                        dVar.j(iVarQ4, iVarQ6, -dVar3.f(), i38);
                                        i22 = i38;
                                    }
                                    if (!z23 || !z14 || (eVar4 instanceof e4.a) || (eVar5 instanceof e4.a) || eVar5 == eVar) {
                                        iMin2 = i23;
                                        i25 = i22;
                                        z18 = z22;
                                    } else {
                                        iMin2 = 6;
                                        i25 = 6;
                                    }
                                    if (z18) {
                                        if (z21 && (!z13 || z7)) {
                                            if (eVar4 != eVar && eVar5 != eVar) {
                                                i37 = iMin2;
                                            }
                                            if ((eVar4 instanceof h) || (eVar5 instanceof h)) {
                                                i37 = 5;
                                            }
                                            if ((eVar4 instanceof e4.a) || (eVar5 instanceof e4.a)) {
                                                i37 = 5;
                                            }
                                            iMin2 = Math.max(z13 ? 5 : i37, iMin2);
                                        }
                                        if (z23) {
                                            iMin2 = Math.min(i25, iMin2);
                                            if (z10 && !z13 && (eVar4 == eVar || eVar5 == eVar)) {
                                                iMin2 = 4;
                                            }
                                        }
                                        dVar.e(iVar4, iVarQ5, dVar2.f(), iMin2);
                                        dVar.e(iVarQ4, iVarQ6, -dVar3.f(), iMin2);
                                    }
                                    if (z23) {
                                        int iF2 = iVar == iVarQ5 ? dVar2.f() : 0;
                                        if (iVarQ5 != iVar) {
                                            dVar.h(iVar4, iVar, iF2, 5);
                                        }
                                    }
                                    if (!z23 || !z17 || i8 != 0 || i19 != 0) {
                                        i26 = 5;
                                    } else if (z17 && i14 == 3) {
                                        dVar.h(iVarQ4, iVar4, 0, i24);
                                        i26 = 5;
                                    } else {
                                        i26 = 5;
                                        dVar.h(iVarQ4, iVar4, 0, 5);
                                    }
                                }
                                i32 = i26;
                            }
                            i26 = 5;
                            z23 = z6;
                            i32 = i26;
                        } else {
                            i32 = (z6 && (dVar2.f11197f.f11195d instanceof e4.a)) ? 8 : 5;
                            z23 = z6;
                            iVarQ6 = iVarQ6;
                        }
                        if (z23 || !z8) {
                            return;
                        }
                        int iF3 = dVar3.f11197f != null ? dVar3.f() : 0;
                        if (iVarQ6 != iVar2) {
                            if (!this.f11220j || !iVarQ4.f8529g || (eVar3 = this.f11207c0) == null) {
                                dVar.h(iVar2, iVarQ4, iF3, i32);
                                return;
                            }
                            f fVar2 = (f) eVar3;
                            if (z5) {
                                fVar2.C1(dVar3);
                                return;
                            } else {
                                fVar2.H1(dVar3);
                                return;
                            }
                        }
                        return;
                    }
                    c7 = 2;
                    i21 = 8;
                    c6 = 1;
                }
                if (i34 >= c7 && z6 && z8) {
                    dVar.h(iVarQ3, iVar, 0, i21);
                    char c8 = (z5 || this.U.f11197f == null) ? c6 : (char) 0;
                    if (!z5 && (dVar4 = this.U.f11197f) != null) {
                        e eVar6 = dVar4.f11195d;
                        if (eVar6.f11213f0 != 0.0f) {
                            b[] bVarArr = eVar6.f11205b0;
                            b bVar3 = bVarArr[0];
                            b bVar4 = b.MATCH_CONSTRAINT;
                            if (bVar3 == bVar4 && bVarArr[c6] == bVar4) {
                                c8 = c6;
                            } else {
                                c8 = 0;
                            }
                        } else {
                            c8 = 0;
                        }
                    }
                    if (c8 != 0) {
                        dVar.h(iVar2, iVarQ4, 0, i21);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z9) {
                dVar.e(iVarQ4, iVarQ3, 0, 3);
                if (i8 > 0) {
                    dVar.h(iVarQ4, iVarQ3, i8, 8);
                }
                if (i9 < Integer.MAX_VALUE) {
                    dVar.j(iVarQ4, iVarQ3, i9, 8);
                }
            } else {
                dVar.e(iVarQ4, iVarQ3, iMin, i18);
            }
            z17 = z16;
            i19 = i12;
            if (z15) {
                i21 = 8;
                c6 = 1;
                c7 = 2;
            } else {
                if (z12) {
                    if (zO) {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        } else {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        }
                        i32 = i26;
                    } else {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        } else {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        }
                        i32 = i26;
                    }
                    if (z23) {
                        return;
                    } else {
                        return;
                    }
                }
                c7 = 2;
                i21 = 8;
                c6 = 1;
            }
            if (i34 >= c7) {
            }
        }
        i14 = i35;
        i15 = this.f11224l;
        if (i15 != -1) {
            this.f11224l = -1;
            i7 = i15;
            z16 = false;
        }
        i16 = this.f11226m;
        if (i16 != -1) {
            i16 = i7;
        } else {
            i16 = i7;
        }
        i17 = i16;
        if (this.f11243u0 == 8) {
            iMin = 0;
            z16 = false;
        } else {
            iMin = i17;
        }
        if (!z15) {
            i18 = 8;
        } else if (zO) {
            if (zO) {
                i18 = 8;
            } else {
                i18 = 8;
            }
        } else if (zO) {
            i18 = 8;
        } else {
            i18 = 8;
        }
        if (!z16) {
            if (i34 == 2) {
            }
            if (i12 == -2) {
                i19 = iMin;
            } else {
                i19 = i12;
            }
            if (i33 == -2) {
                i20 = iMin;
            } else {
                i20 = i33;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i19 > 0) {
                dVar.h(iVarQ4, iVarQ3, i19, 8);
                iMin = Math.max(iMin, i19);
            }
            if (i20 > 0) {
                if (z6) {
                    dVar.j(iVarQ4, iVarQ3, i20, 8);
                } else {
                    dVar.j(iVarQ4, iVarQ3, i20, 8);
                }
                iMin = Math.min(iMin, i20);
            }
            if (i14 == 1) {
                if (z6) {
                    dVar.e(iVarQ4, iVarQ3, iMin, 8);
                } else if (z12) {
                    dVar.e(iVarQ4, iVarQ3, iMin, 5);
                    dVar.j(iVarQ4, iVarQ3, iMin, 8);
                } else {
                    dVar.e(iVarQ4, iVarQ3, iMin, 5);
                    dVar.j(iVarQ4, iVarQ3, iMin, 8);
                }
                iVarQ4 = iVarQ4;
                z17 = z16;
                iVarQ6 = iVarQ6;
                z8 = z8;
                i19 = i19;
                i33 = i20;
                i34 = i34 == true ? 1 : 0;
            } else {
                if (i14 == 2) {
                    bVarK = dVar2.k();
                    bVar2 = d.b.TOP;
                    if (bVarK != bVar2) {
                        iVarQ = dVar.q(this.f11207c0.q(bVar2));
                        iVarQ2 = dVar.q(this.f11207c0.q(d.b.BOTTOM));
                    } else {
                        iVarQ = dVar.q(this.f11207c0.q(bVar2));
                        iVarQ2 = dVar.q(this.f11207c0.q(d.b.BOTTOM));
                    }
                    b4.i iVar15 = iVarQ2;
                    iVarQ4 = iVarQ4;
                    dVar.d(dVar.r().k(iVarQ4, iVarQ3, iVar15, iVarQ, f7));
                    if (z6) {
                        z16 = false;
                    }
                    z17 = z16;
                    z8 = z8;
                } else {
                    iVarQ4 = iVarQ4;
                    z17 = z16;
                    z8 = true;
                }
                i33 = i20;
            }
            if (z15) {
                i21 = 8;
                c6 = 1;
                c7 = 2;
            } else {
                if (z12) {
                    if (zO) {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        } else {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        }
                        i32 = i26;
                    } else {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        } else {
                            if (!zO) {
                            }
                            i26 = 5;
                            z23 = z6;
                        }
                        i32 = i26;
                    }
                    if (z23) {
                        return;
                    } else {
                        return;
                    }
                }
                c7 = 2;
                i21 = 8;
                c6 = 1;
            }
            if (i34 >= c7) {
            }
        }
        if (z9) {
            dVar.e(iVarQ4, iVarQ3, 0, 3);
            if (i8 > 0) {
                dVar.h(iVarQ4, iVarQ3, i8, 8);
            }
            if (i9 < Integer.MAX_VALUE) {
                dVar.j(iVarQ4, iVarQ3, i9, 8);
            }
        } else {
            dVar.e(iVarQ4, iVarQ3, iMin, i18);
        }
        z17 = z16;
        i19 = i12;
        if (z15) {
            i21 = 8;
            c6 = 1;
            c7 = 2;
        } else {
            if (z12) {
                if (zO) {
                    if (zO) {
                    }
                    if (zO) {
                        if (!zO) {
                        }
                        i26 = 5;
                        z23 = z6;
                    } else {
                        if (!zO) {
                        }
                        i26 = 5;
                        z23 = z6;
                    }
                    i32 = i26;
                } else {
                    if (zO) {
                    }
                    if (zO) {
                        if (!zO) {
                        }
                        i26 = 5;
                        z23 = z6;
                    } else {
                        if (!zO) {
                        }
                        i26 = 5;
                        z23 = z6;
                    }
                    i32 = i26;
                }
                if (z23) {
                    return;
                } else {
                    return;
                }
            }
            c7 = 2;
            i21 = 8;
            c6 = 1;
        }
        if (i34 >= c7) {
        }
    }

    public float A() {
        return this.f11235q0;
    }

    public int B() {
        return this.J0;
    }

    public b C() {
        return this.f11205b0[0];
    }

    public int D() {
        d dVar = this.Q;
        int i6 = dVar != null ? dVar.f11198g : 0;
        d dVar2 = this.S;
        return dVar2 != null ? i6 + dVar2.f11198g : i6;
    }

    public void D0(boolean z5) {
        this.f11245v0 = z5;
    }

    public int E() {
        return this.O;
    }

    public void E0(int i6) {
        this.f11229n0 = i6;
        this.L = i6 > 0;
    }

    public int F() {
        return this.P;
    }

    public void F0(Object obj) {
        this.f11239s0 = obj;
    }

    public int G(int i6) {
        if (i6 == 0) {
            return Y();
        }
        if (i6 == 1) {
            return z();
        }
        return 0;
    }

    public void G0(String str) {
        this.f11247w0 = str;
    }

    public int H() {
        return this.J[1];
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void H0(String str) {
        float fAbs;
        int i6 = 0;
        if (str == null || str.length() == 0) {
            this.f11213f0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i7 = 0;
        int i8 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i7 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i8 = i7;
            i7 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i7);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i6;
                }
            } else {
                String strSubstring3 = str.substring(i7, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i6;
                } else {
                    float f6 = Float.parseFloat(strSubstring3);
                    float f7 = Float.parseFloat(strSubstring4);
                    if (f6 <= 0.0f || f7 <= 0.0f) {
                        fAbs = i6;
                    } else {
                        fAbs = i8 == 1 ? Math.abs(f7 / f6) : Math.abs(f6 / f7);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i6 = (fAbs > i6 ? 1 : (fAbs == i6 ? 0 : -1));
        if (i6 > 0) {
            this.f11213f0 = fAbs;
            this.f11215g0 = i8;
        }
    }

    public int I() {
        return this.J[0];
    }

    public void I0(int i6) {
        if (this.L) {
            int i7 = i6 - this.f11229n0;
            int i8 = this.f11211e0 + i7;
            this.f11219i0 = i7;
            this.R.t(i7);
            this.T.t(i8);
            this.U.t(i6);
            this.f11234q = true;
        }
    }

    public int J() {
        return this.f11233p0;
    }

    public void J0(int i6, int i7) {
        if (this.f11232p) {
            return;
        }
        this.Q.t(i6);
        this.S.t(i7);
        this.f11217h0 = i6;
        this.f11209d0 = i7 - i6;
        this.f11232p = true;
    }

    public int K() {
        return this.f11231o0;
    }

    public void K0(int i6) {
        this.Q.t(i6);
        this.f11217h0 = i6;
    }

    public e L(int i6) {
        d dVar;
        d dVar2;
        if (i6 != 0) {
            if (i6 == 1 && (dVar2 = (dVar = this.T).f11197f) != null && dVar2.f11197f == dVar) {
                return dVar2.f11195d;
            }
            return null;
        }
        d dVar3 = this.S;
        d dVar4 = dVar3.f11197f;
        if (dVar4 == null || dVar4.f11197f != dVar3) {
            return null;
        }
        return dVar4.f11195d;
    }

    public void L0(int i6) {
        this.R.t(i6);
        this.f11219i0 = i6;
    }

    public e M() {
        return this.f11207c0;
    }

    public void M0(int i6, int i7) {
        if (this.f11234q) {
            return;
        }
        this.R.t(i6);
        this.T.t(i7);
        this.f11219i0 = i6;
        this.f11211e0 = i7 - i6;
        if (this.L) {
            this.U.t(i6 + this.f11229n0);
        }
        this.f11234q = true;
    }

    public e N(int i6) {
        d dVar;
        d dVar2;
        if (i6 != 0) {
            if (i6 == 1 && (dVar2 = (dVar = this.R).f11197f) != null && dVar2.f11197f == dVar) {
                return dVar2.f11195d;
            }
            return null;
        }
        d dVar3 = this.Q;
        d dVar4 = dVar3.f11197f;
        if (dVar4 == null || dVar4.f11197f != dVar3) {
            return null;
        }
        return dVar4.f11195d;
    }

    public void N0(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = i8 - i6;
        int i13 = i9 - i7;
        this.f11217h0 = i6;
        this.f11219i0 = i7;
        if (this.f11243u0 == 8) {
            this.f11209d0 = 0;
            this.f11211e0 = 0;
            return;
        }
        b[] bVarArr = this.f11205b0;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i12 < (i11 = this.f11209d0)) {
            i12 = i11;
        }
        if (bVarArr[1] == bVar2 && i13 < (i10 = this.f11211e0)) {
            i13 = i10;
        }
        this.f11209d0 = i12;
        this.f11211e0 = i13;
        int i14 = this.f11233p0;
        if (i13 < i14) {
            this.f11211e0 = i14;
        }
        int i15 = this.f11231o0;
        if (i12 < i15) {
            this.f11209d0 = i15;
        }
        int i16 = this.A;
        if (i16 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f11209d0 = Math.min(this.f11209d0, i16);
        }
        int i17 = this.D;
        if (i17 > 0 && this.f11205b0[1] == b.MATCH_CONSTRAINT) {
            this.f11211e0 = Math.min(this.f11211e0, i17);
        }
        int i18 = this.f11209d0;
        if (i12 != i18) {
            this.f11224l = i18;
        }
        int i19 = this.f11211e0;
        if (i13 != i19) {
            this.f11226m = i19;
        }
    }

    public int O() {
        return Z() + this.f11209d0;
    }

    public void O0(boolean z5) {
        this.L = z5;
    }

    public p P(int i6) {
        if (i6 == 0) {
            return this.f11210e;
        }
        if (i6 == 1) {
            return this.f11212f;
        }
        return null;
    }

    public void P0(int i6) {
        this.f11211e0 = i6;
        int i7 = this.f11233p0;
        if (i6 < i7) {
            this.f11211e0 = i7;
        }
    }

    public void Q(StringBuilder sb) {
        sb.append("  " + this.f11230o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f11209d0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f11211e0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f11217h0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f11219i0);
        sb.append("\n");
        S(sb, "left", this.Q);
        S(sb, "top", this.R);
        S(sb, "right", this.S);
        S(sb, "bottom", this.T);
        S(sb, "baseline", this.U);
        S(sb, "centerX", this.V);
        S(sb, "centerY", this.W);
        R(sb, "    width", this.f11209d0, this.f11231o0, this.J[0], this.f11224l, this.f11252z, this.f11246w, this.B, this.N0[0]);
        R(sb, "    height", this.f11211e0, this.f11233p0, this.J[1], this.f11226m, this.C, this.f11248x, this.E, this.N0[1]);
        C0(sb, "    dimensionRatio", this.f11213f0, this.f11215g0);
        A0(sb, "    horizontalBias", this.f11235q0, U0);
        A0(sb, "    verticalBias", this.f11237r0, U0);
        B0(sb, "    horizontalChainStyle", this.J0, 0);
        B0(sb, "    verticalChainStyle", this.K0, 0);
        sb.append("  }");
    }

    public void Q0(float f6) {
        this.f11235q0 = f6;
    }

    public void R0(int i6) {
        this.J0 = i6;
    }

    public void S0(int i6, int i7) {
        this.f11217h0 = i6;
        int i8 = i7 - i6;
        this.f11209d0 = i8;
        int i9 = this.f11231o0;
        if (i8 < i9) {
            this.f11209d0 = i9;
        }
    }

    public float T() {
        return this.f11237r0;
    }

    public void T0(b bVar) {
        this.f11205b0[0] = bVar;
    }

    public int U() {
        return this.K0;
    }

    public void U0(int i6, int i7, int i8, float f6) {
        this.f11246w = i6;
        this.f11252z = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.A = i8;
        this.B = f6;
        if (f6 <= 0.0f || f6 >= 1.0f || i6 != 0) {
            return;
        }
        this.f11246w = 2;
    }

    public b V() {
        return this.f11205b0[1];
    }

    public void V0(float f6) {
        this.N0[0] = f6;
    }

    public int W() {
        int i6 = this.Q != null ? this.R.f11198g : 0;
        return this.S != null ? i6 + this.T.f11198g : i6;
    }

    protected void W0(int i6, boolean z5) {
        this.f11203a0[i6] = z5;
    }

    public int X() {
        return this.f11243u0;
    }

    public void X0(boolean z5) {
        this.M = z5;
    }

    public int Y() {
        if (this.f11243u0 == 8) {
            return 0;
        }
        return this.f11209d0;
    }

    public void Y0(boolean z5) {
        this.N = z5;
    }

    public int Z() {
        e eVar = this.f11207c0;
        return (eVar == null || !(eVar instanceof f)) ? this.f11217h0 : ((f) eVar).f11258c1 + this.f11217h0;
    }

    public void Z0(int i6, int i7) {
        this.O = i6;
        this.P = i7;
        c1(false);
    }

    public int a0() {
        e eVar = this.f11207c0;
        return (eVar == null || !(eVar instanceof f)) ? this.f11219i0 : ((f) eVar).f11259d1 + this.f11219i0;
    }

    public void a1(int i6) {
        this.J[1] = i6;
    }

    public boolean b0() {
        return this.L;
    }

    public void b1(int i6) {
        this.J[0] = i6;
    }

    public boolean c0(int i6) {
        if (i6 == 0) {
            return (this.Q.f11197f != null ? 1 : 0) + (this.S.f11197f != null ? 1 : 0) < 2;
        }
        return ((this.R.f11197f != null ? 1 : 0) + (this.T.f11197f != null ? 1 : 0)) + (this.U.f11197f != null ? 1 : 0) < 2;
    }

    public void c1(boolean z5) {
        this.f11218i = z5;
    }

    public boolean d0() {
        int size = this.Z.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.Z.get(i6).m()) {
                return true;
            }
        }
        return false;
    }

    public void d1(int i6) {
        if (i6 < 0) {
            this.f11233p0 = 0;
        } else {
            this.f11233p0 = i6;
        }
    }

    public void e(f fVar, b4.d dVar, HashSet<e> hashSet, int i6, boolean z5) {
        if (z5) {
            if (!hashSet.contains(this)) {
                return;
            }
            k.a(fVar, dVar, this);
            hashSet.remove(this);
            g(dVar, fVar.Y1(64));
        }
        if (i6 == 0) {
            HashSet<d> hashSetD = this.Q.d();
            if (hashSetD != null) {
                Iterator<d> it = hashSetD.iterator();
                while (it.hasNext()) {
                    it.next().f11195d.e(fVar, dVar, hashSet, i6, true);
                }
            }
            HashSet<d> hashSetD2 = this.S.d();
            if (hashSetD2 != null) {
                Iterator<d> it2 = hashSetD2.iterator();
                while (it2.hasNext()) {
                    it2.next().f11195d.e(fVar, dVar, hashSet, i6, true);
                }
                return;
            }
            return;
        }
        HashSet<d> hashSetD3 = this.R.d();
        if (hashSetD3 != null) {
            Iterator<d> it3 = hashSetD3.iterator();
            while (it3.hasNext()) {
                it3.next().f11195d.e(fVar, dVar, hashSet, i6, true);
            }
        }
        HashSet<d> hashSetD4 = this.T.d();
        if (hashSetD4 != null) {
            Iterator<d> it4 = hashSetD4.iterator();
            while (it4.hasNext()) {
                it4.next().f11195d.e(fVar, dVar, hashSet, i6, true);
            }
        }
        HashSet<d> hashSetD5 = this.U.d();
        if (hashSetD5 != null) {
            Iterator<d> it5 = hashSetD5.iterator();
            while (it5.hasNext()) {
                it5.next().f11195d.e(fVar, dVar, hashSet, i6, true);
            }
        }
    }

    public boolean e0() {
        return (this.f11224l == -1 && this.f11226m == -1) ? false : true;
    }

    public void e1(int i6) {
        if (i6 < 0) {
            this.f11231o0 = 0;
        } else {
            this.f11231o0 = i6;
        }
    }

    boolean f() {
        return (this instanceof m) || (this instanceof h);
    }

    public boolean f0(int i6, int i7) {
        d dVar;
        d dVar2;
        if (i6 == 0) {
            d dVar3 = this.Q.f11197f;
            return dVar3 != null && dVar3.n() && (dVar2 = this.S.f11197f) != null && dVar2.n() && (this.S.f11197f.e() - this.S.f()) - (this.Q.f11197f.e() + this.Q.f()) >= i7;
        }
        d dVar4 = this.R.f11197f;
        if (dVar4 != null && dVar4.n() && (dVar = this.T.f11197f) != null && dVar.n() && (this.T.f11197f.e() - this.T.f()) - (this.R.f11197f.e() + this.R.f()) >= i7) {
            return true;
        }
        return false;
    }

    public void f1(int i6, int i7) {
        this.f11217h0 = i6;
        this.f11219i0 = i7;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x030b  */
    /* JADX WARN: Code duplicated, block: B:230:0x036a  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0449  */
    /* JADX WARN: Code duplicated, block: B:264:0x045b  */
    /* JADX WARN: Code duplicated, block: B:265:0x045d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0460  */
    /* JADX WARN: Code duplicated, block: B:304:0x0537  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0545  */
    /* JADX WARN: Code duplicated, block: B:309:0x0554  */
    /* JADX WARN: Code duplicated, block: B:310:0x0557  */
    /* JADX WARN: Code duplicated, block: B:313:0x056f  */
    /* JADX WARN: Multi-variable type inference failed */
    public void g(b4.d dVar, boolean z5) {
        boolean z6;
        boolean z7;
        e eVar;
        e eVar2;
        boolean z8;
        boolean z9;
        int i6;
        b4.i iVar;
        int i7;
        int i8;
        boolean z10;
        int i9;
        boolean z11;
        b bVar;
        b bVar2;
        boolean z12;
        int i10;
        int i11;
        boolean z13;
        b4.i iVar2;
        b4.i iVar3;
        b4.i iVar4;
        int i12;
        int i13;
        char c6;
        int i14;
        int i15;
        b4.d dVar2;
        boolean z14;
        f4.n nVar;
        f4.l lVar;
        int i16;
        int i17;
        boolean zK0;
        boolean zM0;
        f4.l lVar2;
        f4.n nVar2;
        b4.d dVar3 = dVar;
        b4.i iVarQ = dVar3.q(this.Q);
        b4.i iVarQ2 = dVar3.q(this.S);
        b4.i iVarQ3 = dVar3.q(this.R);
        b4.i iVarQ4 = dVar3.q(this.T);
        b4.i iVarQ5 = dVar3.q(this.U);
        e eVar3 = this.f11207c0;
        if (eVar3 == null) {
            z6 = false;
            z7 = false;
        } else {
            z7 = eVar3 != null && eVar3.f11205b0[0] == b.WRAP_CONTENT;
            z6 = eVar3 != null && eVar3.f11205b0[1] == b.WRAP_CONTENT;
            int i18 = this.f11244v;
            if (i18 == 1) {
                z6 = false;
            } else if (i18 == 2) {
                z7 = false;
            } else if (i18 == 3) {
                z6 = false;
                z7 = false;
            }
        }
        if (this.f11243u0 == 8 && !this.f11245v0 && !d0()) {
            boolean[] zArr = this.f11203a0;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z15 = this.f11232p;
        if (z15 || this.f11234q) {
            if (z15) {
                dVar3.f(iVarQ, this.f11217h0);
                dVar3.f(iVarQ2, this.f11217h0 + this.f11209d0);
                if (z7 && (eVar2 = this.f11207c0) != null) {
                    if (this.f11222k) {
                        f fVar = (f) eVar2;
                        fVar.D1(this.Q);
                        fVar.C1(this.S);
                    } else {
                        dVar3.h(dVar3.q(eVar2.S), iVarQ2, 0, 5);
                    }
                }
            }
            if (this.f11234q) {
                dVar3.f(iVarQ3, this.f11219i0);
                dVar3.f(iVarQ4, this.f11219i0 + this.f11211e0);
                if (this.U.m()) {
                    dVar3.f(iVarQ5, this.f11219i0 + this.f11229n0);
                }
                if (z6 && (eVar = this.f11207c0) != null) {
                    if (this.f11222k) {
                        f fVar2 = (f) eVar;
                        fVar2.I1(this.R);
                        fVar2.H1(this.T);
                    } else {
                        dVar3.h(dVar3.q(eVar.T), iVarQ4, 0, 5);
                    }
                }
            }
            if (this.f11232p && this.f11234q) {
                this.f11232p = false;
                this.f11234q = false;
                return;
            }
        }
        boolean z16 = b4.d.f8484r;
        if (z5 && (lVar2 = this.f11210e) != null && (nVar2 = this.f11212f) != null) {
            f4.f fVar3 = lVar2.f11500h;
            if (fVar3.f11458j && lVar2.f11501i.f11458j && nVar2.f11500h.f11458j && nVar2.f11501i.f11458j) {
                dVar3.f(iVarQ, fVar3.f11455g);
                dVar3.f(iVarQ2, this.f11210e.f11501i.f11455g);
                dVar3.f(iVarQ3, this.f11212f.f11500h.f11455g);
                dVar3.f(iVarQ4, this.f11212f.f11501i.f11455g);
                dVar3.f(iVarQ5, this.f11212f.f11475k.f11455g);
                if (this.f11207c0 != null) {
                    if (z7 && this.f11214g[0] && !k0()) {
                        dVar3.h(dVar3.q(this.f11207c0.S), iVarQ2, 0, 8);
                    }
                    if (z6 && this.f11214g[1] && !m0()) {
                        dVar3.h(dVar3.q(this.f11207c0.T), iVarQ4, 0, 8);
                    }
                }
                this.f11232p = false;
                this.f11234q = false;
                return;
            }
        }
        if (this.f11207c0 != null) {
            if (h0(0)) {
                ((f) this.f11207c0).z1(this, 0);
                zK0 = true;
            } else {
                zK0 = k0();
            }
            if (h0(1)) {
                ((f) this.f11207c0).z1(this, 1);
                zM0 = true;
            } else {
                zM0 = m0();
            }
            if (!zK0 && z7 && this.f11243u0 != 8 && this.Q.f11197f == null && this.S.f11197f == null) {
                dVar3.h(dVar3.q(this.f11207c0.S), iVarQ2, 0, 1);
            }
            if (!zM0 && z6 && this.f11243u0 != 8 && this.R.f11197f == null && this.T.f11197f == null && this.U == null) {
                dVar3.h(dVar3.q(this.f11207c0.T), iVarQ4, 0, 1);
            }
            z8 = zK0;
            z9 = zM0;
        } else {
            z8 = false;
            z9 = false;
        }
        int i19 = this.f11209d0;
        int i20 = this.f11231o0;
        if (i19 >= i20) {
            i20 = i19;
        }
        int i21 = this.f11211e0;
        int i22 = this.f11233p0;
        if (i21 >= i22) {
            i22 = i21;
        }
        b[] bVarArr = this.f11205b0;
        b bVar3 = bVarArr[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        boolean z17 = bVar3 != bVar4;
        b bVar5 = bVarArr[1];
        boolean z18 = bVar5 != bVar4;
        int i23 = this.f11215g0;
        this.H = i23;
        int i24 = i20;
        float f6 = this.f11213f0;
        this.I = f6;
        int i25 = this.f11246w;
        int i26 = this.f11248x;
        if (f6 > 0.0f) {
            i6 = i22;
            if (this.f11243u0 != 8) {
                i7 = (bVar3 == bVar4 && i25 == 0) ? 3 : i25;
                int i27 = (bVar5 == bVar4 && i26 == 0) ? 3 : i26;
                if (bVar3 == bVar4 && bVar5 == bVar4) {
                    iVar = iVarQ2;
                    i17 = 3;
                    if (i7 == 3 && i27 == 3) {
                        s1(z7, z6, z17, z18);
                    }
                    i8 = i27;
                    z10 = true;
                    int[] iArr = this.f11250y;
                    iArr[0] = i7;
                    iArr[1] = i8;
                    this.f11216h = z10;
                    if (z10) {
                        int i28 = this.H;
                        i9 = -1;
                        boolean z19 = i28 != 0 || i28 == -1;
                        if (z10 || !((i16 = this.H) == 1 || i16 == i9)) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        bVar = this.f11205b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2 || !(this instanceof f)) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            i10 = 0;
                        } else {
                            i10 = i24;
                        }
                        boolean z20 = !this.X.o();
                        boolean[] zArr2 = this.f11203a0;
                        boolean z21 = zArr2[0];
                        boolean z22 = zArr2[1];
                        if (this.f11240t != 2 || this.f11232p) {
                            i11 = i7;
                            z13 = z7;
                        } else {
                            if (z5 && (lVar = this.f11210e) != null) {
                                f4.f fVar4 = lVar.f11500h;
                                if (fVar4.f11458j && lVar.f11501i.f11458j) {
                                    if (z5) {
                                        dVar3.f(iVarQ, fVar4.f11455g);
                                        b4.i iVar5 = iVar;
                                        dVar3.f(iVar5, this.f11210e.f11501i.f11455g);
                                        if (this.f11207c0 != null && z7 && this.f11214g[0] && !k0()) {
                                            dVar3.h(dVar3.q(this.f11207c0.S), iVar5, 0, 8);
                                        }
                                        iVar = iVar5;
                                    }
                                    i11 = i7;
                                    z13 = z7;
                                }
                            }
                            b4.i iVar6 = iVar;
                            e eVar4 = this.f11207c0;
                            b4.i iVarQ6 = eVar4 != null ? dVar3.q(eVar4.S) : null;
                            e eVar5 = this.f11207c0;
                            b4.i iVarQ7 = eVar5 != null ? dVar3.q(eVar5.Q) : null;
                            boolean z23 = this.f11214g[0];
                            b[] bVarArr2 = this.f11205b0;
                            iVar = iVar6;
                            b bVar6 = bVarArr2[0];
                            d dVar4 = this.Q;
                            b4.i iVar7 = iVarQ7;
                            d dVar5 = this.S;
                            z10 = z10;
                            z13 = z7;
                            int i29 = this.f11217h0;
                            int i30 = this.f11231o0;
                            int i31 = this.J[0];
                            float f7 = this.f11235q0;
                            boolean z24 = bVarArr2[1] == bVar4;
                            iVarQ = iVarQ;
                            boolean z25 = z6;
                            b4.i iVar8 = iVarQ6;
                            z6 = z25;
                            i11 = i7;
                            bVar2 = bVar2;
                            dVar3 = dVar;
                            i(dVar3, true, z13, z6, z23, iVar7, iVar8, bVar6, z12, dVar4, dVar5, i29, i10, i30, i31, f7, z19, z24, z8, z9, z21, i11, i8, this.f11252z, this.A, this.B, z20);
                        }
                        if (z5 || (nVar = this.f11212f) == null) {
                            iVar2 = r24;
                            iVar3 = r25;
                            iVar4 = r26;
                            i12 = 0;
                            i13 = 8;
                            c6 = 1;
                            i14 = 1;
                        } else {
                            f4.f fVar5 = nVar.f11500h;
                            if (fVar5.f11458j && nVar.f11501i.f11458j) {
                                int i32 = fVar5.f11455g;
                                iVar2 = iVarQ3;
                                dVar3.f(iVar2, i32);
                                iVar3 = iVarQ4;
                                dVar3.f(iVar3, this.f11212f.f11501i.f11455g);
                                iVar4 = iVarQ5;
                                dVar3.f(iVar4, this.f11212f.f11475k.f11455g);
                                e eVar6 = this.f11207c0;
                                if (eVar6 == null || z9 || !z6) {
                                    i12 = 0;
                                    i13 = 8;
                                    c6 = 1;
                                } else {
                                    c6 = 1;
                                    if (this.f11214g[1]) {
                                        i12 = 0;
                                        i13 = 8;
                                        dVar3.h(dVar3.q(eVar6.T), iVar3, 0, 8);
                                    } else {
                                        i12 = 0;
                                        i13 = 8;
                                    }
                                }
                                i14 = i12;
                            } else {
                                iVar2 = r24;
                                iVar3 = r25;
                                iVar4 = r26;
                                i12 = 0;
                                i13 = 8;
                                c6 = 1;
                                i14 = 1;
                            }
                        }
                        if (this.f11242u == 2) {
                            i15 = i12;
                        } else {
                            i15 = i14;
                        }
                        if (i15 == 0 && !this.f11234q) {
                            boolean z26 = (this.f11205b0[c6] == bVar2 && (this instanceof f)) ? c6 : i12;
                            int i33 = z26 != 0 ? i12 : i6;
                            e eVar7 = this.f11207c0;
                            b4.i iVarQ8 = eVar7 != null ? dVar3.q(eVar7.T) : null;
                            e eVar8 = this.f11207c0;
                            b4.i iVarQ9 = eVar8 != null ? dVar3.q(eVar8.R) : null;
                            if (this.f11229n0 > 0 || this.f11243u0 == i13) {
                                z14 = z20;
                                d dVar6 = this.U;
                                if (dVar6.f11197f != null) {
                                    dVar3.e(iVar4, iVar2, r(), i13);
                                    dVar3.e(iVar4, dVar3.q(this.U.f11197f), this.U.f(), i13);
                                    if (z6) {
                                        dVar3.h(iVarQ8, dVar3.q(this.T), i12, 5);
                                    }
                                    z14 = i12;
                                } else if (this.f11243u0 == i13) {
                                    dVar3.e(iVar4, iVar2, dVar6.f(), i13);
                                    z14 = z20;
                                } else {
                                    dVar3.e(iVar4, iVar2, r(), i13);
                                    z14 = z20;
                                }
                            }
                            z14 = z20;
                            boolean z27 = this.f11214g[c6];
                            b[] bVarArr3 = this.f11205b0;
                            int i34 = i12;
                            i(dVar, false, z6, z13, z27, iVarQ9, iVarQ8, bVarArr3[c6], z26, this.R, this.T, this.f11219i0, i33, this.f11233p0, this.J[c6], this.f11237r0, z11, bVarArr3[i34] == bVar4 ? c6 : i34, z9, z8, z22, i8, i11, this.C, this.D, this.E, z14);
                        }
                        if (!z10) {
                            dVar2 = dVar;
                        } else if (this.H == 1) {
                            dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                            dVar2 = dVar;
                        } else {
                            dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                            dVar2 = dVar;
                        }
                        if (this.X.o()) {
                            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                        }
                        this.f11232p = false;
                        this.f11234q = false;
                    }
                    i9 = -1;
                    if (z10) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    bVar = this.f11205b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i10 = 0;
                    } else {
                        i10 = i24;
                    }
                    boolean z28 = !this.X.o();
                    boolean[] zArr3 = this.f11203a0;
                    boolean z29 = zArr3[0];
                    boolean z210 = zArr3[1];
                    if (this.f11240t != 2) {
                        i11 = i7;
                        z13 = z7;
                    } else {
                        i11 = i7;
                        z13 = z7;
                    }
                    if (z5) {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    } else {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    }
                    if (this.f11242u == 2) {
                        i15 = i12;
                    } else {
                        i15 = i14;
                    }
                    if (i15 == 0) {
                    }
                    if (!z10) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f11232p = false;
                    this.f11234q = false;
                }
                iVar = iVarQ2;
                i17 = 3;
                if (bVar3 == bVar4 && i7 == i17) {
                    this.H = 0;
                    i24 = (int) (i21 * f6);
                    if (bVar5 != bVar4) {
                        i7 = 4;
                        i8 = i27;
                    } else {
                        i8 = i27;
                        z10 = true;
                    }
                    int[] iArr2 = this.f11250y;
                    iArr2[0] = i7;
                    iArr2[1] = i8;
                    this.f11216h = z10;
                    if (z10) {
                        int i210 = this.H;
                        i9 = -1;
                        if (i210 != 0) {
                        }
                        if (z10) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        bVar = this.f11205b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            i10 = 0;
                        } else {
                            i10 = i24;
                        }
                        boolean z211 = !this.X.o();
                        boolean[] zArr4 = this.f11203a0;
                        boolean z212 = zArr4[0];
                        boolean z213 = zArr4[1];
                        if (this.f11240t != 2) {
                            i11 = i7;
                            z13 = z7;
                        } else {
                            i11 = i7;
                            z13 = z7;
                        }
                        if (z5) {
                            iVar2 = r24;
                            iVar3 = r25;
                            iVar4 = r26;
                            i12 = 0;
                            i13 = 8;
                            c6 = 1;
                            i14 = 1;
                        } else {
                            iVar2 = r24;
                            iVar3 = r25;
                            iVar4 = r26;
                            i12 = 0;
                            i13 = 8;
                            c6 = 1;
                            i14 = 1;
                        }
                        if (this.f11242u == 2) {
                            i15 = i12;
                        } else {
                            i15 = i14;
                        }
                        if (i15 == 0) {
                        }
                        if (!z10) {
                            dVar2 = dVar;
                        } else if (this.H == 1) {
                            dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                            dVar2 = dVar;
                        } else {
                            dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                            dVar2 = dVar;
                        }
                        if (this.X.o()) {
                            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                        }
                        this.f11232p = false;
                        this.f11234q = false;
                    }
                    i9 = -1;
                    if (z10) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    bVar = this.f11205b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i10 = 0;
                    } else {
                        i10 = i24;
                    }
                    boolean z214 = !this.X.o();
                    boolean[] zArr5 = this.f11203a0;
                    boolean z215 = zArr5[0];
                    boolean z216 = zArr5[1];
                    if (this.f11240t != 2) {
                        i11 = i7;
                        z13 = z7;
                    } else {
                        i11 = i7;
                        z13 = z7;
                    }
                    if (z5) {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    } else {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    }
                    if (this.f11242u == 2) {
                        i15 = i12;
                    } else {
                        i15 = i14;
                    }
                    if (i15 == 0) {
                    }
                    if (!z10) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f11232p = false;
                    this.f11234q = false;
                }
                if (bVar5 == bVar4 && i27 == i17) {
                    this.H = 1;
                    if (i23 == -1) {
                        this.I = 1.0f / f6;
                    }
                    i6 = (int) (this.I * i19);
                    if (bVar3 != bVar4) {
                        i8 = 4;
                    }
                    int[] iArr3 = this.f11250y;
                    iArr3[0] = i7;
                    iArr3[1] = i8;
                    this.f11216h = z10;
                    if (z10) {
                        int i211 = this.H;
                        i9 = -1;
                        if (i211 != 0) {
                        }
                        if (z10) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        bVar = this.f11205b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            i10 = 0;
                        } else {
                            i10 = i24;
                        }
                        boolean z217 = !this.X.o();
                        boolean[] zArr6 = this.f11203a0;
                        boolean z218 = zArr6[0];
                        boolean z219 = zArr6[1];
                        if (this.f11240t != 2) {
                            i11 = i7;
                            z13 = z7;
                        } else {
                            i11 = i7;
                            z13 = z7;
                        }
                        if (z5) {
                            iVar2 = r24;
                            iVar3 = r25;
                            iVar4 = r26;
                            i12 = 0;
                            i13 = 8;
                            c6 = 1;
                            i14 = 1;
                        } else {
                            iVar2 = r24;
                            iVar3 = r25;
                            iVar4 = r26;
                            i12 = 0;
                            i13 = 8;
                            c6 = 1;
                            i14 = 1;
                        }
                        if (this.f11242u == 2) {
                            i15 = i12;
                        } else {
                            i15 = i14;
                        }
                        if (i15 == 0) {
                        }
                        if (!z10) {
                            dVar2 = dVar;
                        } else if (this.H == 1) {
                            dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                            dVar2 = dVar;
                        } else {
                            dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                            dVar2 = dVar;
                        }
                        if (this.X.o()) {
                            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                        }
                        this.f11232p = false;
                        this.f11234q = false;
                    }
                    i9 = -1;
                    if (z10) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    bVar = this.f11205b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i10 = 0;
                    } else {
                        i10 = i24;
                    }
                    boolean z2110 = !this.X.o();
                    boolean[] zArr7 = this.f11203a0;
                    boolean z2111 = zArr7[0];
                    boolean z2112 = zArr7[1];
                    if (this.f11240t != 2) {
                        i11 = i7;
                        z13 = z7;
                    } else {
                        i11 = i7;
                        z13 = z7;
                    }
                    if (z5) {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    } else {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    }
                    if (this.f11242u == 2) {
                        i15 = i12;
                    } else {
                        i15 = i14;
                    }
                    if (i15 == 0) {
                    }
                    if (!z10) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f11232p = false;
                    this.f11234q = false;
                }
                i8 = i27;
                z10 = true;
                int[] iArr4 = this.f11250y;
                iArr4[0] = i7;
                iArr4[1] = i8;
                this.f11216h = z10;
                if (z10) {
                    int i212 = this.H;
                    i9 = -1;
                    if (i212 != 0) {
                    }
                    if (z10) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    bVar = this.f11205b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i10 = 0;
                    } else {
                        i10 = i24;
                    }
                    boolean z2113 = !this.X.o();
                    boolean[] zArr8 = this.f11203a0;
                    boolean z2114 = zArr8[0];
                    boolean z2115 = zArr8[1];
                    if (this.f11240t != 2) {
                        i11 = i7;
                        z13 = z7;
                    } else {
                        i11 = i7;
                        z13 = z7;
                    }
                    if (z5) {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    } else {
                        iVar2 = r24;
                        iVar3 = r25;
                        iVar4 = r26;
                        i12 = 0;
                        i13 = 8;
                        c6 = 1;
                        i14 = 1;
                    }
                    if (this.f11242u == 2) {
                        i15 = i12;
                    } else {
                        i15 = i14;
                    }
                    if (i15 == 0) {
                    }
                    if (!z10) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f11232p = false;
                    this.f11234q = false;
                }
                i9 = -1;
                if (z10) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                bVar = this.f11205b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (z12) {
                    i10 = 0;
                } else {
                    i10 = i24;
                }
                boolean z2116 = !this.X.o();
                boolean[] zArr9 = this.f11203a0;
                boolean z2117 = zArr9[0];
                boolean z2118 = zArr9[1];
                if (this.f11240t != 2) {
                    i11 = i7;
                    z13 = z7;
                } else {
                    i11 = i7;
                    z13 = z7;
                }
                if (z5) {
                    iVar2 = r24;
                    iVar3 = r25;
                    iVar4 = r26;
                    i12 = 0;
                    i13 = 8;
                    c6 = 1;
                    i14 = 1;
                } else {
                    iVar2 = r24;
                    iVar3 = r25;
                    iVar4 = r26;
                    i12 = 0;
                    i13 = 8;
                    c6 = 1;
                    i14 = 1;
                }
                if (this.f11242u == 2) {
                    i15 = i12;
                } else {
                    i15 = i14;
                }
                if (i15 == 0) {
                }
                if (!z10) {
                    dVar2 = dVar;
                } else if (this.H == 1) {
                    dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                    dVar2 = dVar;
                } else {
                    dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                    dVar2 = dVar;
                }
                if (this.X.o()) {
                    dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                }
                this.f11232p = false;
                this.f11234q = false;
            }
            z10 = false;
            int[] iArr5 = this.f11250y;
            iArr5[0] = i7;
            iArr5[1] = i8;
            this.f11216h = z10;
            if (z10) {
                int i213 = this.H;
                i9 = -1;
                if (i213 != 0) {
                }
                if (z10) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                bVar = this.f11205b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (z12) {
                    i10 = 0;
                } else {
                    i10 = i24;
                }
                boolean z2119 = !this.X.o();
                boolean[] zArr10 = this.f11203a0;
                boolean z21110 = zArr10[0];
                boolean z21111 = zArr10[1];
                if (this.f11240t != 2) {
                    i11 = i7;
                    z13 = z7;
                } else {
                    i11 = i7;
                    z13 = z7;
                }
                if (z5) {
                    iVar2 = r24;
                    iVar3 = r25;
                    iVar4 = r26;
                    i12 = 0;
                    i13 = 8;
                    c6 = 1;
                    i14 = 1;
                } else {
                    iVar2 = r24;
                    iVar3 = r25;
                    iVar4 = r26;
                    i12 = 0;
                    i13 = 8;
                    c6 = 1;
                    i14 = 1;
                }
                if (this.f11242u == 2) {
                    i15 = i12;
                } else {
                    i15 = i14;
                }
                if (i15 == 0) {
                }
                if (!z10) {
                    dVar2 = dVar;
                } else if (this.H == 1) {
                    dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                    dVar2 = dVar;
                } else {
                    dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                    dVar2 = dVar;
                }
                if (this.X.o()) {
                    dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                }
                this.f11232p = false;
                this.f11234q = false;
            }
            i9 = -1;
            if (z10) {
                z11 = false;
            } else {
                z11 = false;
            }
            bVar = this.f11205b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = i24;
            }
            boolean z21112 = !this.X.o();
            boolean[] zArr11 = this.f11203a0;
            boolean z21113 = zArr11[0];
            boolean z21114 = zArr11[1];
            if (this.f11240t != 2) {
                i11 = i7;
                z13 = z7;
            } else {
                i11 = i7;
                z13 = z7;
            }
            if (z5) {
                iVar2 = r24;
                iVar3 = r25;
                iVar4 = r26;
                i12 = 0;
                i13 = 8;
                c6 = 1;
                i14 = 1;
            } else {
                iVar2 = r24;
                iVar3 = r25;
                iVar4 = r26;
                i12 = 0;
                i13 = 8;
                c6 = 1;
                i14 = 1;
            }
            if (this.f11242u == 2) {
                i15 = i12;
            } else {
                i15 = i14;
            }
            if (i15 == 0) {
            }
            if (!z10) {
                dVar2 = dVar;
            } else if (this.H == 1) {
                dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                dVar2 = dVar;
            } else {
                dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                dVar2 = dVar;
            }
            if (this.X.o()) {
                dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
            }
            this.f11232p = false;
            this.f11234q = false;
        }
        i6 = i22;
        iVar = iVarQ2;
        i7 = i25;
        i8 = i26;
        z10 = false;
        int[] iArr6 = this.f11250y;
        iArr6[0] = i7;
        iArr6[1] = i8;
        this.f11216h = z10;
        if (z10) {
            int i214 = this.H;
            i9 = -1;
            if (i214 != 0) {
            }
            if (z10) {
                z11 = false;
            } else {
                z11 = false;
            }
            bVar = this.f11205b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = i24;
            }
            boolean z21115 = !this.X.o();
            boolean[] zArr12 = this.f11203a0;
            boolean z21116 = zArr12[0];
            boolean z21117 = zArr12[1];
            if (this.f11240t != 2) {
                i11 = i7;
                z13 = z7;
            } else {
                i11 = i7;
                z13 = z7;
            }
            if (z5) {
                iVar2 = r24;
                iVar3 = r25;
                iVar4 = r26;
                i12 = 0;
                i13 = 8;
                c6 = 1;
                i14 = 1;
            } else {
                iVar2 = r24;
                iVar3 = r25;
                iVar4 = r26;
                i12 = 0;
                i13 = 8;
                c6 = 1;
                i14 = 1;
            }
            if (this.f11242u == 2) {
                i15 = i12;
            } else {
                i15 = i14;
            }
            if (i15 == 0) {
            }
            if (!z10) {
                dVar2 = dVar;
            } else if (this.H == 1) {
                dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
                dVar2 = dVar;
            } else {
                dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
                dVar2 = dVar;
            }
            if (this.X.o()) {
                dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
            }
            this.f11232p = false;
            this.f11234q = false;
        }
        i9 = -1;
        if (z10) {
            z11 = false;
        } else {
            z11 = false;
        }
        bVar = this.f11205b0[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z12 = false;
        } else {
            z12 = false;
        }
        if (z12) {
            i10 = 0;
        } else {
            i10 = i24;
        }
        boolean z21118 = !this.X.o();
        boolean[] zArr13 = this.f11203a0;
        boolean z21119 = zArr13[0];
        boolean z211110 = zArr13[1];
        if (this.f11240t != 2) {
            i11 = i7;
            z13 = z7;
        } else {
            i11 = i7;
            z13 = z7;
        }
        if (z5) {
            iVar2 = r24;
            iVar3 = r25;
            iVar4 = r26;
            i12 = 0;
            i13 = 8;
            c6 = 1;
            i14 = 1;
        } else {
            iVar2 = r24;
            iVar3 = r25;
            iVar4 = r26;
            i12 = 0;
            i13 = 8;
            c6 = 1;
            i14 = 1;
        }
        if (this.f11242u == 2) {
            i15 = i12;
        } else {
            i15 = i14;
        }
        if (i15 == 0) {
        }
        if (!z10) {
            dVar2 = dVar;
        } else if (this.H == 1) {
            dVar.k(iVar3, iVar2, iVar, iVarQ, this.I, 8);
            dVar2 = dVar;
        } else {
            dVar.k(iVar, iVarQ, iVar3, iVar2, this.I, 8);
            dVar2 = dVar;
        }
        if (this.X.o()) {
            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
        }
        this.f11232p = false;
        this.f11234q = false;
    }

    public void g0(d.b bVar, e eVar, d.b bVar2, int i6, int i7) {
        q(bVar).b(eVar.q(bVar2), i6, i7, true);
    }

    public void g1(e eVar) {
        this.f11207c0 = eVar;
    }

    public boolean h() {
        return this.f11243u0 != 8;
    }

    public void h1(float f6) {
        this.f11237r0 = f6;
    }

    public boolean i0() {
        return this.f11236r;
    }

    public void i1(int i6) {
        this.K0 = i6;
    }

    public void j(d.b bVar, e eVar, d.b bVar2) {
        k(bVar, eVar, bVar2, 0);
    }

    public boolean j0(int i6) {
        return this.f11203a0[i6];
    }

    public void j1(int i6, int i7) {
        this.f11219i0 = i6;
        int i8 = i7 - i6;
        this.f11211e0 = i8;
        int i9 = this.f11233p0;
        if (i8 < i9) {
            this.f11211e0 = i9;
        }
    }

    public void k(d.b bVar, e eVar, d.b bVar2, int i6) {
        d.b bVar3;
        d.b bVar4;
        boolean z5;
        d.b bVar5 = d.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                d.b bVar6 = d.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == d.b.RIGHT) {
                    k(bVar6, eVar, bVar2, 0);
                    k(d.b.RIGHT, eVar, bVar2, 0);
                    q(bVar5).a(eVar.q(bVar2), 0);
                    return;
                }
                d.b bVar7 = d.b.TOP;
                if (bVar2 == bVar7 || bVar2 == d.b.BOTTOM) {
                    k(bVar7, eVar, bVar2, 0);
                    k(d.b.BOTTOM, eVar, bVar2, 0);
                    q(bVar5).a(eVar.q(bVar2), 0);
                    return;
                }
                return;
            }
            d.b bVar8 = d.b.LEFT;
            d dVarQ = q(bVar8);
            d.b bVar9 = d.b.RIGHT;
            d dVarQ2 = q(bVar9);
            d.b bVar10 = d.b.TOP;
            d dVarQ3 = q(bVar10);
            d.b bVar11 = d.b.BOTTOM;
            d dVarQ4 = q(bVar11);
            boolean z6 = true;
            if ((dVarQ == null || !dVarQ.o()) && (dVarQ2 == null || !dVarQ2.o())) {
                k(bVar8, eVar, bVar8, 0);
                k(bVar9, eVar, bVar9, 0);
                z5 = true;
            } else {
                z5 = false;
            }
            if ((dVarQ3 == null || !dVarQ3.o()) && (dVarQ4 == null || !dVarQ4.o())) {
                k(bVar10, eVar, bVar10, 0);
                k(bVar11, eVar, bVar11, 0);
            } else {
                z6 = false;
            }
            if (z5 && z6) {
                q(bVar5).a(eVar.q(bVar5), 0);
                return;
            }
            if (z5) {
                d.b bVar12 = d.b.CENTER_X;
                q(bVar12).a(eVar.q(bVar12), 0);
                return;
            } else {
                if (z6) {
                    d.b bVar13 = d.b.CENTER_Y;
                    q(bVar13).a(eVar.q(bVar13), 0);
                    return;
                }
                return;
            }
        }
        d.b bVar14 = d.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = d.b.LEFT) || bVar2 == d.b.RIGHT)) {
            d dVarQ5 = q(bVar4);
            d dVarQ6 = eVar.q(bVar2);
            d dVarQ7 = q(d.b.RIGHT);
            dVarQ5.a(dVarQ6, 0);
            dVarQ7.a(dVarQ6, 0);
            q(bVar14).a(dVarQ6, 0);
            return;
        }
        d.b bVar15 = d.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = d.b.TOP) || bVar2 == d.b.BOTTOM)) {
            d dVarQ8 = eVar.q(bVar2);
            q(bVar3).a(dVarQ8, 0);
            q(d.b.BOTTOM).a(dVarQ8, 0);
            q(bVar15).a(dVarQ8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            d.b bVar16 = d.b.LEFT;
            q(bVar16).a(eVar.q(bVar16), 0);
            d.b bVar17 = d.b.RIGHT;
            q(bVar17).a(eVar.q(bVar17), 0);
            q(bVar14).a(eVar.q(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            d.b bVar18 = d.b.TOP;
            q(bVar18).a(eVar.q(bVar18), 0);
            d.b bVar19 = d.b.BOTTOM;
            q(bVar19).a(eVar.q(bVar19), 0);
            q(bVar15).a(eVar.q(bVar2), 0);
            return;
        }
        d dVarQ9 = q(bVar);
        d dVarQ10 = eVar.q(bVar2);
        if (dVarQ9.p(dVarQ10)) {
            d.b bVar20 = d.b.BASELINE;
            if (bVar == bVar20) {
                d dVarQ11 = q(d.b.TOP);
                d dVarQ12 = q(d.b.BOTTOM);
                if (dVarQ11 != null) {
                    dVarQ11.q();
                }
                if (dVarQ12 != null) {
                    dVarQ12.q();
                }
            } else if (bVar == d.b.TOP || bVar == d.b.BOTTOM) {
                d dVarQ13 = q(bVar20);
                if (dVarQ13 != null) {
                    dVarQ13.q();
                }
                d dVarQ14 = q(bVar5);
                if (dVarQ14.j() != dVarQ10) {
                    dVarQ14.q();
                }
                d dVarG = q(bVar).g();
                d dVarQ15 = q(bVar15);
                if (dVarQ15.o()) {
                    dVarG.q();
                    dVarQ15.q();
                }
            } else if (bVar == d.b.LEFT || bVar == d.b.RIGHT) {
                d dVarQ16 = q(bVar5);
                if (dVarQ16.j() != dVarQ10) {
                    dVarQ16.q();
                }
                d dVarG2 = q(bVar).g();
                d dVarQ17 = q(bVar14);
                if (dVarQ17.o()) {
                    dVarG2.q();
                    dVarQ17.q();
                }
            }
            dVarQ9.a(dVarQ10, i6);
        }
    }

    public boolean k0() {
        d dVar = this.Q;
        d dVar2 = dVar.f11197f;
        if (dVar2 != null && dVar2.f11197f == dVar) {
            return true;
        }
        d dVar3 = this.S;
        d dVar4 = dVar3.f11197f;
        return dVar4 != null && dVar4.f11197f == dVar3;
    }

    public void k1(b bVar) {
        this.f11205b0[1] = bVar;
    }

    public void l(d dVar, d dVar2, int i6) {
        if (dVar.h() == this) {
            k(dVar.k(), dVar2.h(), dVar2.k(), i6);
        }
    }

    public boolean l0() {
        return this.M;
    }

    public void l1(int i6, int i7, int i8, float f6) {
        this.f11248x = i6;
        this.C = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.D = i8;
        this.E = f6;
        if (f6 <= 0.0f || f6 >= 1.0f || i6 != 0) {
            return;
        }
        this.f11248x = 2;
    }

    public void m(e eVar, float f6, int i6) {
        d.b bVar = d.b.CENTER;
        g0(bVar, eVar, bVar, i6, 0);
        this.K = f6;
    }

    public boolean m0() {
        d dVar = this.R;
        d dVar2 = dVar.f11197f;
        if (dVar2 != null && dVar2.f11197f == dVar) {
            return true;
        }
        d dVar3 = this.T;
        d dVar4 = dVar3.f11197f;
        return dVar4 != null && dVar4.f11197f == dVar3;
    }

    public void m1(float f6) {
        this.N0[1] = f6;
    }

    public void n(e eVar, HashMap<e, e> map) {
        this.f11240t = eVar.f11240t;
        this.f11242u = eVar.f11242u;
        this.f11246w = eVar.f11246w;
        this.f11248x = eVar.f11248x;
        int[] iArr = this.f11250y;
        int[] iArr2 = eVar.f11250y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f11252z = eVar.f11252z;
        this.A = eVar.A;
        this.C = eVar.C;
        this.D = eVar.D;
        this.E = eVar.E;
        this.F = eVar.F;
        this.G = eVar.G;
        this.H = eVar.H;
        this.I = eVar.I;
        int[] iArr3 = eVar.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = eVar.K;
        this.L = eVar.L;
        this.M = eVar.M;
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.f11205b0 = (b[]) Arrays.copyOf(this.f11205b0, 2);
        this.f11207c0 = this.f11207c0 == null ? null : map.get(eVar.f11207c0);
        this.f11209d0 = eVar.f11209d0;
        this.f11211e0 = eVar.f11211e0;
        this.f11213f0 = eVar.f11213f0;
        this.f11215g0 = eVar.f11215g0;
        this.f11217h0 = eVar.f11217h0;
        this.f11219i0 = eVar.f11219i0;
        this.f11221j0 = eVar.f11221j0;
        this.f11223k0 = eVar.f11223k0;
        this.f11225l0 = eVar.f11225l0;
        this.f11227m0 = eVar.f11227m0;
        this.f11229n0 = eVar.f11229n0;
        this.f11231o0 = eVar.f11231o0;
        this.f11233p0 = eVar.f11233p0;
        this.f11235q0 = eVar.f11235q0;
        this.f11237r0 = eVar.f11237r0;
        this.f11239s0 = eVar.f11239s0;
        this.f11241t0 = eVar.f11241t0;
        this.f11243u0 = eVar.f11243u0;
        this.f11245v0 = eVar.f11245v0;
        this.f11247w0 = eVar.f11247w0;
        this.f11249x0 = eVar.f11249x0;
        this.f11251y0 = eVar.f11251y0;
        this.f11253z0 = eVar.f11253z0;
        this.A0 = eVar.A0;
        this.B0 = eVar.B0;
        this.C0 = eVar.C0;
        this.D0 = eVar.D0;
        this.E0 = eVar.E0;
        this.F0 = eVar.F0;
        this.G0 = eVar.G0;
        this.H0 = eVar.H0;
        this.J0 = eVar.J0;
        this.K0 = eVar.K0;
        this.L0 = eVar.L0;
        this.M0 = eVar.M0;
        float[] fArr = this.N0;
        float[] fArr2 = eVar.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        e[] eVarArr = this.O0;
        e[] eVarArr2 = eVar.O0;
        eVarArr[0] = eVarArr2[0];
        eVarArr[1] = eVarArr2[1];
        e[] eVarArr3 = this.P0;
        e[] eVarArr4 = eVar.P0;
        eVarArr3[0] = eVarArr4[0];
        eVarArr3[1] = eVarArr4[1];
        e eVar2 = eVar.Q0;
        this.Q0 = eVar2 == null ? null : map.get(eVar2);
        e eVar3 = eVar.R0;
        this.R0 = eVar3 != null ? map.get(eVar3) : null;
    }

    public boolean n0() {
        return this.N;
    }

    public void n1(int i6) {
        this.f11243u0 = i6;
    }

    public void o(b4.d dVar) {
        dVar.q(this.Q);
        dVar.q(this.R);
        dVar.q(this.S);
        dVar.q(this.T);
        if (this.f11229n0 > 0) {
            dVar.q(this.U);
        }
    }

    public boolean o0() {
        return this.f11218i && this.f11243u0 != 8;
    }

    public void o1(int i6) {
        this.f11209d0 = i6;
        int i7 = this.f11231o0;
        if (i6 < i7) {
            this.f11209d0 = i7;
        }
    }

    public void p() {
        if (this.f11210e == null) {
            this.f11210e = new f4.l(this);
        }
        if (this.f11212f == null) {
            this.f11212f = new f4.n(this);
        }
    }

    public boolean p0() {
        if (this.f11232p) {
            return true;
        }
        return this.Q.n() && this.S.n();
    }

    public void p1(int i6) {
        if (i6 < 0 || i6 > 3) {
            return;
        }
        this.f11244v = i6;
    }

    public d q(d.b bVar) {
        switch (a.f11254a[bVar.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public boolean q0() {
        if (this.f11234q) {
            return true;
        }
        return this.R.n() && this.T.n();
    }

    public void q1(int i6) {
        this.f11217h0 = i6;
    }

    public int r() {
        return this.f11229n0;
    }

    public boolean r0() {
        return this.f11238s;
    }

    public void r1(int i6) {
        this.f11219i0 = i6;
    }

    public float s(int i6) {
        if (i6 == 0) {
            return this.f11235q0;
        }
        if (i6 == 1) {
            return this.f11237r0;
        }
        return -1.0f;
    }

    public void s0() {
        this.f11236r = true;
    }

    public void s1(boolean z5, boolean z6, boolean z7, boolean z8) {
        if (this.H == -1) {
            if (z7 && !z8) {
                this.H = 0;
            } else if (!z7 && z8) {
                this.H = 1;
                if (this.f11215g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.o() || !this.T.o())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.o() || !this.S.o())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.o() || !this.T.o() || !this.Q.o() || !this.S.o())) {
            if (this.R.o() && this.T.o()) {
                this.H = 0;
            } else if (this.Q.o() && this.S.o()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i6 = this.f11252z;
            if (i6 > 0 && this.C == 0) {
                this.H = 0;
            } else {
                if (i6 != 0 || this.C <= 0) {
                    return;
                }
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public int t() {
        return a0() + this.f11211e0;
    }

    public void t0() {
        this.f11238s = true;
    }

    public void t1(boolean z5, boolean z6) {
        int i6;
        int i7;
        boolean zK = z5 & this.f11210e.k();
        boolean zK2 = z6 & this.f11212f.k();
        f4.l lVar = this.f11210e;
        int i8 = lVar.f11500h.f11455g;
        f4.n nVar = this.f11212f;
        int i9 = nVar.f11500h.f11455g;
        int i10 = lVar.f11501i.f11455g;
        int i11 = nVar.f11501i.f11455g;
        int i12 = i11 - i9;
        if (i10 - i8 < 0 || i12 < 0 || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE) {
            i10 = 0;
            i8 = 0;
            i11 = 0;
            i9 = 0;
        }
        int i13 = i10 - i8;
        int i14 = i11 - i9;
        if (zK) {
            this.f11217h0 = i8;
        }
        if (zK2) {
            this.f11219i0 = i9;
        }
        if (this.f11243u0 == 8) {
            this.f11209d0 = 0;
            this.f11211e0 = 0;
            return;
        }
        if (zK) {
            if (this.f11205b0[0] == b.FIXED && i13 < (i7 = this.f11209d0)) {
                i13 = i7;
            }
            this.f11209d0 = i13;
            int i15 = this.f11231o0;
            if (i13 < i15) {
                this.f11209d0 = i15;
            }
        }
        if (zK2) {
            if (this.f11205b0[1] == b.FIXED && i14 < (i6 = this.f11211e0)) {
                i14 = i6;
            }
            this.f11211e0 = i14;
            int i16 = this.f11233p0;
            if (i14 < i16) {
                this.f11211e0 = i16;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f11249x0 != null) {
            str = "type: " + this.f11249x0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f11247w0 != null) {
            str2 = "id: " + this.f11247w0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f11217h0);
        sb.append(", ");
        sb.append(this.f11219i0);
        sb.append(") - (");
        sb.append(this.f11209d0);
        sb.append(" x ");
        sb.append(this.f11211e0);
        sb.append(")");
        return sb.toString();
    }

    public Object u() {
        return this.f11239s0;
    }

    public boolean u0() {
        b[] bVarArr = this.f11205b0;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public void u1(b4.d dVar, boolean z5) {
        f4.n nVar;
        f4.l lVar;
        int iY = dVar.y(this.Q);
        int iY2 = dVar.y(this.R);
        int iY3 = dVar.y(this.S);
        int iY4 = dVar.y(this.T);
        if (z5 && (lVar = this.f11210e) != null) {
            f4.f fVar = lVar.f11500h;
            if (fVar.f11458j) {
                f4.f fVar2 = lVar.f11501i;
                if (fVar2.f11458j) {
                    iY = fVar.f11455g;
                    iY3 = fVar2.f11455g;
                }
            }
        }
        if (z5 && (nVar = this.f11212f) != null) {
            f4.f fVar3 = nVar.f11500h;
            if (fVar3.f11458j) {
                f4.f fVar4 = nVar.f11501i;
                if (fVar4.f11458j) {
                    iY2 = fVar3.f11455g;
                    iY4 = fVar4.f11455g;
                }
            }
        }
        int i6 = iY4 - iY2;
        if (iY3 - iY < 0 || i6 < 0 || iY == Integer.MIN_VALUE || iY == Integer.MAX_VALUE || iY2 == Integer.MIN_VALUE || iY2 == Integer.MAX_VALUE || iY3 == Integer.MIN_VALUE || iY3 == Integer.MAX_VALUE || iY4 == Integer.MIN_VALUE || iY4 == Integer.MAX_VALUE) {
            iY = 0;
            iY4 = 0;
            iY2 = 0;
            iY3 = 0;
        }
        N0(iY, iY2, iY3, iY4);
    }

    public String v() {
        return this.f11247w0;
    }

    public void v0() {
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.f11207c0 = null;
        this.K = 0.0f;
        this.f11209d0 = 0;
        this.f11211e0 = 0;
        this.f11213f0 = 0.0f;
        this.f11215g0 = -1;
        this.f11217h0 = 0;
        this.f11219i0 = 0;
        this.f11225l0 = 0;
        this.f11227m0 = 0;
        this.f11229n0 = 0;
        this.f11231o0 = 0;
        this.f11233p0 = 0;
        float f6 = U0;
        this.f11235q0 = f6;
        this.f11237r0 = f6;
        b[] bVarArr = this.f11205b0;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f11239s0 = null;
        this.f11241t0 = 0;
        this.f11243u0 = 0;
        this.f11249x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f11240t = -1;
        this.f11242u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f11246w = 0;
        this.f11248x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f11252z = 0;
        this.C = 0;
        this.f11216h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.f11214g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.f11203a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f11218i = true;
        int[] iArr2 = this.f11250y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f11224l = -1;
        this.f11226m = -1;
    }

    public b w(int i6) {
        if (i6 == 0) {
            return C();
        }
        if (i6 == 1) {
            return V();
        }
        return null;
    }

    public void w0() {
        x0();
        h1(U0);
        Q0(U0);
    }

    public float x() {
        return this.f11213f0;
    }

    public void x0() {
        e eVarM = M();
        if (eVarM != null && (eVarM instanceof f) && ((f) M()).Q1()) {
            return;
        }
        int size = this.Z.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.Z.get(i6).q();
        }
    }

    public int y() {
        return this.f11215g0;
    }

    public void y0() {
        this.f11232p = false;
        this.f11234q = false;
        this.f11236r = false;
        this.f11238s = false;
        int size = this.Z.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.Z.get(i6).r();
        }
    }

    public int z() {
        if (this.f11243u0 == 8) {
            return 0;
        }
        return this.f11211e0;
    }

    public void z0(b4.c cVar) {
        this.Q.s(cVar);
        this.R.s(cVar);
        this.S.s(cVar);
        this.T.s(cVar);
        this.U.s(cVar);
        this.X.s(cVar);
        this.V.s(cVar);
        this.W.s(cVar);
    }
}
