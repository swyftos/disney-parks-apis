package com.baidu.location.b;

import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.Jni;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e extends com.baidu.location.e.g {
    public int A;
    public int A0;
    public float[] A1;
    public int A2;
    public int A3;
    public int A4;
    public int B;
    public float B0;
    public float[] B1;
    public int B2;
    public int B3;
    public int C;
    public float C0;
    public float[] C1;
    public int C2;
    public int C3;
    public int D;
    public float D0;
    public float[] D1;
    public int D2;
    public int D3;
    public int E;
    public float E0;
    public int E1;
    public int E2;
    public int E3;
    public int F;
    public float F0;
    public int F1;
    public int F2;
    public int F3;
    public int G;
    public float G0;
    public boolean G1;
    public String G2;
    public int G3;
    public int H;
    public float H0;
    public int H1;
    public String H2;
    public int H3;
    public int I;
    public float I0;
    public float I1;
    public String I2;
    public int I3;
    public int J;
    public float J0;
    public int J1;
    public String J2;
    public int J3;
    public int K;
    public boolean K0;
    public float K1;
    public int K2;
    public int K3;
    public int L;
    public int L0;
    public float L1;
    public int L2;
    public int L3;
    public int M;
    public int M0;
    public float M1;
    public int M2;
    public int M3;
    public int N;
    public int N0;
    public boolean N1;
    public int N2;
    public int N3;
    public int O;
    public int O0;
    public int O1;
    public int O2;
    public int O3;
    public int P;
    public int P0;
    public int P1;
    public int P2;
    public int P3;
    public int[] Q;
    public int Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int R;
    public int R0;
    public long R1;
    public int R2;
    public int R3;
    public float S;
    public int S0;
    private ArrayList<ArrayList<Float>> S1;
    public String S2;
    public int S3;
    public float T;
    public int T0;
    private ArrayList<ArrayList<Double>> T1;
    public int T2;
    public int T3;
    public int U;
    public float U0;
    public boolean U1;
    public int U2;
    public int U3;
    public int V;
    public int V0;
    public boolean V1;
    public int V2;
    public String V3;
    public int W;
    public int W0;
    public int W1;
    public int W2;
    public int W3;
    public int X;
    public int X0;
    public String X1;
    public int X2;
    public int X3;
    public int Y;
    public int Y0;
    public boolean Y1;
    public int Y2;
    public int Y3;
    public int Z;
    public int Z0;
    public boolean Z1;
    public int Z2;
    public int Z3;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f11175a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f11176a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public boolean f11177a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public int f11178a3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public int f11179a4;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f11180b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f11181b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public boolean f11182b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public int f11183b3;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    public int f11184b4;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f11185c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f11186c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public int f11187c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public int f11188c3;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    public int f11189c4;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f11190d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public float f11191d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public String f11192d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public int f11193d3;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public int f11194d4;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f11195e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f11196e1;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public double f11197e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public double f11198e3;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    public int f11199e4;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f11200f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public int f11201f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public boolean f11202f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public int f11203f3;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public int f11204f4;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f11205g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f11206g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public int f11207g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public long f11208g3;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public int f11209g4;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f11210h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f11211h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public double f11212h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public int f11213h3;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    public int f11214h4;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f11215i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f11216i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public boolean f11217i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public int f11218i3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    public int f11219i4;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f11220j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public int f11221j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public int f11222j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public float f11223j3;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    public int f11224j4;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f11225k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public int f11226k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public int f11227k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public float f11228k3;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    public int f11229k4;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f11230l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public int f11231l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public int f11232l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public int f11233l3;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    public int f11234l4;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f11235m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public int f11236m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public int f11237m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public int f11238m3;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    public int f11239m4;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f11240n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f11241n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public int f11242n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public int f11243n3;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public int f11244n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11245o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private double f11246o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f11247o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public double f11248o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public int f11249o3;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public int f11250o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f11251p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private double f11252p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public int f11253p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public double f11254p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public int f11255p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public int f11256p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Handler f11257q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f11258q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public int f11259q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public int f11260q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public int f11261q3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public int f11262q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f11263r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f11264r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public int f11265r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public int f11266r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public int f11267r3;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public int f11268r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11269s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public float f11270s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public float f11271s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public int f11272s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public int f11273s3;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public int f11274s4;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f11275t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f11276t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public float f11277t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public String f11278t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public int f11279t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public int f11280t4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11281u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public float f11282u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public float f11283u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public int f11284u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public String f11285u3;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public int f11286u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11287v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f11288v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public int f11289v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public String f11290v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public int f11291v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public int f11292v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11293w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public float f11294w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public float f11295w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public int f11296w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public int f11297w3;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public int f11298w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f11299x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f11300x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public float f11301x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public int f11302x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public int f11303x3;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public long f11304x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11305y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f11306y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public float[] f11307y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public int f11308y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public int f11309y3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public int f11310y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11311z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f11312z0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public float[] f11313z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public String f11314z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public int f11315z3;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public int f11316z4;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExecutorService executorServiceC = z.a().c();
            e eVar = e.this;
            if (executorServiceC != null) {
                eVar.a(executorServiceC, com.baidu.location.e.e.c);
            } else {
                eVar.b(com.baidu.location.e.e.c);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zI = com.baidu.location.e.i.i(com.baidu.location.f.getServiceContext());
            e eVar = e.this;
            if (zI) {
                eVar.c();
            } else {
                eVar.j();
            }
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final e f11319a = new e(null);
    }

    private e() {
        this.f11245o = false;
        this.f11251p = 0L;
        this.f11257q = null;
        this.f11263r = null;
        this.f11269s = true;
        this.f11275t = true;
        this.f11281u = true;
        this.f11287v = true;
        this.f11293w = true;
        this.f11299x = true;
        this.f11305y = true;
        this.f11311z = 1800;
        this.A = 10;
        this.B = 600;
        this.C = 1000;
        this.D = 400;
        this.E = 400;
        this.F = 200;
        this.G = 400;
        this.H = 1;
        this.I = 2;
        this.J = 10;
        this.K = 30;
        this.L = 25;
        this.M = 50;
        this.N = 40;
        this.O = 200;
        this.P = 0;
        this.Q = null;
        this.R = 0;
        this.S = 1.0f;
        this.T = 0.1f;
        this.U = 15;
        this.V = 1000;
        this.W = 100;
        this.X = 40;
        this.Y = 30;
        this.Z = 20;
        this.f11175a0 = 50;
        this.f11180b0 = 60;
        this.f11185c0 = 200;
        this.f11190d0 = 0;
        this.f11195e0 = 500;
        this.f11200f0 = true;
        this.f11205g0 = false;
        this.f11210h0 = false;
        this.f11215i0 = false;
        this.f11220j0 = true;
        this.f11225k0 = 300;
        this.f11230l0 = true;
        this.f11235m0 = true;
        this.f11240n0 = -1;
        this.f11246o0 = 0.0d;
        this.f11252p0 = 0.0d;
        this.f11258q0 = 30.0f;
        this.f11264r0 = 100.0f;
        this.f11270s0 = 1000.0f;
        this.f11276t0 = 30.0f;
        this.f11282u0 = 100.0f;
        this.f11288v0 = 1000.0f;
        this.f11294w0 = 0.0f;
        this.f11300x0 = 30;
        this.f11306y0 = 200;
        this.f11312z0 = 30;
        this.A0 = 30;
        this.B0 = 0.8f;
        this.C0 = 500.0f;
        this.D0 = 100.0f;
        this.E0 = 1000.0f;
        this.F0 = 500.0f;
        this.G0 = 1000.0f;
        this.H0 = 500.0f;
        this.I0 = 1000.0f;
        this.J0 = 500.0f;
        this.K0 = false;
        this.L0 = 1;
        this.M0 = 1;
        this.N0 = 3;
        this.O0 = 300;
        this.P0 = 1000;
        this.Q0 = 1;
        this.R0 = 30000;
        this.S0 = 0;
        this.T0 = 0;
        this.U0 = 1.0f;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        this.f11176a1 = 0;
        this.f11181b1 = 30;
        this.f11186c1 = 30;
        this.f11191d1 = 1.0f;
        this.f11196e1 = 30;
        this.f11201f1 = 1;
        this.f11206g1 = 1;
        this.f11211h1 = 1;
        this.f11216i1 = 120;
        this.f11221j1 = 0;
        this.f11226k1 = 0;
        this.f11231l1 = 0;
        this.f11236m1 = 0;
        this.f11241n1 = 0;
        this.f11247o1 = 0;
        this.f11253p1 = 0;
        this.f11259q1 = 1;
        this.f11265r1 = 3;
        this.f11271s1 = 0.4f;
        this.f11277t1 = 0.01f;
        this.f11283u1 = 0.4f;
        this.f11289v1 = 5;
        this.f11295w1 = 0.0f;
        this.f11301x1 = 0.0f;
        this.f11307y1 = new float[]{0.0f};
        this.f11313z1 = new float[]{0.0f};
        this.A1 = new float[]{0.0f};
        this.B1 = new float[]{0.0f};
        this.C1 = new float[]{0.0f};
        this.D1 = new float[]{0.0f};
        this.E1 = 0;
        this.F1 = 1;
        this.G1 = true;
        this.H1 = 1;
        this.I1 = 4.0f;
        this.J1 = 300;
        this.K1 = 0.9f;
        this.L1 = 1000.0f;
        this.M1 = 4.0f;
        this.N1 = true;
        this.O1 = 1;
        this.P1 = 0;
        this.Q1 = 0.0f;
        this.R1 = 72L;
        this.S1 = null;
        this.T1 = null;
        this.U1 = false;
        this.V1 = false;
        this.W1 = 3;
        this.X1 = "";
        this.Y1 = false;
        this.Z1 = false;
        this.f11177a2 = false;
        this.f11182b2 = false;
        this.f11187c2 = -1;
        this.f11192d2 = "NULL";
        this.f11197e2 = 1.0d;
        this.f11202f2 = false;
        this.f11207g2 = 0;
        this.f11212h2 = 1.0d;
        this.f11217i2 = false;
        this.f11222j2 = 0;
        this.f11227k2 = 29;
        this.f11232l2 = 0;
        this.f11237m2 = -1;
        this.f11242n2 = 1;
        this.f11248o2 = 2005.0d;
        this.f11254p2 = 2021.0d;
        this.f11260q2 = 0;
        this.f11266r2 = 0;
        this.f11272s2 = 0;
        this.f11278t2 = "";
        this.f11284u2 = 0;
        this.f11290v2 = "";
        this.f11296w2 = 0;
        this.f11302x2 = 10;
        this.f11308y2 = 4000;
        this.f11314z2 = "1,1,300,4,30,10,5,10";
        this.A2 = 1;
        this.B2 = 1;
        this.C2 = 1;
        this.D2 = 1;
        this.E2 = 1;
        this.F2 = 1;
        this.G2 = "";
        this.H2 = "";
        this.I2 = "";
        this.J2 = "";
        this.K2 = 1;
        this.L2 = 1;
        this.M2 = 1;
        this.N2 = 5;
        this.O2 = 5;
        this.P2 = 0;
        this.Q2 = 0;
        this.R2 = 300;
        this.S2 = "25,10,4";
        this.T2 = 1;
        this.U2 = 1;
        this.V2 = 100;
        this.W2 = 25;
        this.X2 = 10;
        this.Y2 = 4;
        this.Z2 = 15;
        this.f11178a3 = 2;
        this.f11183b3 = 1;
        this.f11188c3 = 0;
        this.f11193d3 = 0;
        this.f11198e3 = 3.3d;
        this.f11203f3 = 1;
        this.f11208g3 = 30000L;
        this.f11213h3 = 0;
        this.f11218i3 = 1;
        this.f11223j3 = 0.8f;
        this.f11228k3 = 0.2f;
        this.f11233l3 = 0;
        this.f11238m3 = 0;
        this.f11243n3 = 0;
        this.f11249o3 = 1;
        this.f11255p3 = 1;
        this.f11261q3 = 0;
        this.f11267r3 = 1;
        this.f11273s3 = 500;
        this.f11279t3 = 15;
        this.f11285u3 = null;
        this.f11291v3 = 1;
        this.f11297w3 = 0;
        this.f11303x3 = 0;
        this.f11309y3 = 2000;
        this.f11315z3 = 1;
        this.A3 = 0;
        this.B3 = -1;
        this.C3 = 1;
        this.D3 = 1;
        this.E3 = 1500;
        this.F3 = 1800000;
        this.G3 = 1;
        this.H3 = 30;
        this.I3 = 64;
        this.J3 = 1;
        this.K3 = 0;
        this.L3 = 60000;
        this.M3 = 1;
        this.N3 = 0;
        this.O3 = 0;
        this.P3 = 1;
        this.Q3 = 200;
        this.R3 = 5;
        this.S3 = 5;
        this.T3 = 1;
        this.U3 = 1;
        this.V3 = "10|3|10|20|20";
        this.W3 = 2000;
        this.X3 = 2000;
        this.Y3 = 5000;
        this.Z3 = 200;
        this.f11179a4 = 0;
        this.f11184b4 = 1;
        this.f11189c4 = 1;
        this.f11194d4 = 0;
        this.f11199e4 = 10;
        this.f11204f4 = 50;
        this.f11209g4 = 1;
        this.f11214h4 = 1;
        this.f11219i4 = 1200;
        this.f11224j4 = 1200;
        this.f11229k4 = 1200;
        this.f11234l4 = 200;
        this.f11239m4 = 80;
        this.f11244n4 = 1000;
        this.f11250o4 = 100;
        this.f11256p4 = 20;
        this.f11262q4 = 0;
        this.f11268r4 = 1;
        this.f11274s4 = 60;
        this.f11280t4 = 28;
        this.f11286u4 = 1;
        this.f11292v4 = 0;
        this.f11298w4 = 1;
        this.f11304x4 = 86400000L;
        this.f11310y4 = 1;
        this.f11316z4 = 30;
        this.A4 = 30;
        this.f11251p = u.a().a("vdrtt", 0L);
        this.f11263r = u.a().a("mapcity", (String) null);
    }

    public static e b() {
        return c.f11319a;
    }

    private void d() {
        String[] strArrSplit = "1|0|300|80|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0.15|3|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|2|0|20|10|60|2|100|2|10|1|20|0|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5.0|50|6.0|2.0|4.0|1|1|0|0|1|0.5|1|0.0|1|200|100|1|8|5|25|20|1|70.0|110.0|300|1|15|1.0".split("\\|");
        this.f11307y1 = new float[strArrSplit.length];
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            try {
                this.f11307y1[i6] = Float.parseFloat(strArrSplit[i6]);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
    }

    private void e() {
        String[] strArrSplit = "1|0.05|60|45|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|1|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5|50|6|2|4|1|1|0|0|1|0.5|1|0|1|200|100|1".split("\\|");
        this.f11313z1 = new float[strArrSplit.length];
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            try {
                this.f11313z1[i6] = Float.parseFloat(strArrSplit[i6]);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
    }

    private void f() {
        String[] strArrSplit = "1|0.05|200|80|1|300|80|2|100|40|30|3|8|4050|5|30|0.1|1|1|0|0.325|0|0|0.5|1|5|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|0".split("\\|");
        this.A1 = new float[strArrSplit.length];
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            try {
                this.A1[i6] = Float.parseFloat(strArrSplit[i6]);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
    }

    private void g() {
        String[] strArrSplit = "1|0.05|30|25|1|15|80|2|100|40|30|3|8|4050|10|7|0.1|1|1|0.1|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|0|1|1|0|1".split("\\|");
        this.B1 = new float[strArrSplit.length];
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            try {
                this.B1[i6] = Float.parseFloat(strArrSplit[i6]);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
    }

    private void h() {
        String[] strArrSplit = "1|10000|90|5|3|3|85|87|5|10|15|8|5|5".split("\\|");
        this.C1 = new float[strArrSplit.length];
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            try {
                this.C1[i6] = Float.parseFloat(strArrSplit[i6]);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
    }

    private void i() {
        String[] strArrSplit = "1|0.05|60|45|2|300|80|2|100|40|30|3|8|4050|5|5|0.1|1|1|0|0.325|0|0|0.5|1|6|15|10|0.05|10|10|1|5|10|10|30|5|5.5|1|0|1|40|0.5|120|180|20|200|300|600|2|10|2|4|1.02|0|0|20|10|60|2|100|2|10|1|20|1|0.2|0|0|0.5|0|1|1000|10|1|40|5|10|5|0.8|1|5|50|6|2|4|1|1|0|0|1|0.5|1|0|1|200|100|1".split("\\|");
        this.D1 = new float[strArrSplit.length];
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            try {
                this.D1[i6] = Float.parseFloat(strArrSplit[i6]);
            } catch (NumberFormatException e7) {
                e7.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Handler handler = this.f11257q;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new b(), 3000L);
    }

    public void a() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.663f);
        stringBuffer.append("&stp=1");
        if (com.baidu.location.e.c.a().h == null) {
            stringBuffer.append("&im=");
            str = com.baidu.location.e.c.a().f;
        } else {
            stringBuffer.append("&cu=");
            str = com.baidu.location.e.c.a().h;
        }
        stringBuffer.append(str);
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&abtest=1");
        stringBuffer.append("&fixa9=2");
        stringBuffer.append("&sv=");
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 10) {
            strSubstring = strSubstring.substring(0, 10);
        }
        stringBuffer.append(strSubstring);
        stringBuffer.append("&os=");
        stringBuffer.append(Build.VERSION.SDK_INT);
        stringBuffer.append("&pack=");
        stringBuffer.append(com.baidu.location.e.c.a);
        stringBuffer.append("&city=");
        stringBuffer.append(this.f11263r);
        stringBuffer.append("&resid=");
        stringBuffer.append("12");
        stringBuffer.append("&locmode=");
        stringBuffer.append(com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext()));
        stringBuffer.append("&locper=");
        stringBuffer.append(com.baidu.location.e.i.a(com.baidu.location.f.getServiceContext(), "android.permission.ACCESS_FINE_LOCATION"));
        if (this.f11252p0 > 0.10000000149011612d && this.f11246o0 > 0.10000000149011612d) {
            stringBuffer.append("&x=");
            stringBuffer.append(this.f11252p0);
            stringBuffer.append("&y=");
            stringBuffer.append(this.f11246o0);
        }
        stringBuffer.append("&selftest=");
        stringBuffer.append(0);
        stringBuffer.append("&rpmmc=");
        stringBuffer.append("0");
        stringBuffer.append("&cnloc=");
        stringBuffer.append(n.a().b());
        if (((com.baidu.location.e.g) this).g == null) {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }
        Map map = ((com.baidu.location.e.g) this).g;
        if (map != null) {
            map.clear();
            ((com.baidu.location.e.g) this).g.put("it", Jni.en1(stringBuffer.toString()));
            ((com.baidu.location.e.g) this).g.put("qt", "vdr");
        }
    }

    public void c() {
        if (this.f11257q == null) {
            this.f11257q = new Handler();
        }
        boolean z6 = true;
        boolean z7 = System.currentTimeMillis() - this.f11251p > 86400000;
        String strA = u.a().a("vdrconfig_gz", "");
        if (strA != null && !"".equals(strA)) {
            z6 = z7;
        }
        if (z6) {
            this.f11251p = System.currentTimeMillis();
            u.a().b("vdrtt", this.f11251p);
            Handler handler = this.f11257q;
            if (handler != null) {
                handler.postDelayed(new a(), 5000L);
            }
        }
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public void a(double d7, double d8) {
        this.f11246o0 = d7;
        this.f11252p0 = d8;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:529:0x0a4e A[Catch: Exception -> 0x14e9, TryCatch #5 {Exception -> 0x14e9, blocks: (B:16:0x0057, B:18:0x0062, B:20:0x0068, B:21:0x006b, B:22:0x006e, B:25:0x007a, B:27:0x0088, B:29:0x0094, B:31:0x009a, B:33:0x00a4, B:35:0x00b9, B:37:0x00c1, B:38:0x00cb, B:40:0x00d3, B:41:0x00dc, B:43:0x00e4, B:44:0x00ed, B:46:0x00f5, B:47:0x00fe, B:49:0x0106, B:50:0x0110, B:52:0x0118, B:53:0x0122, B:55:0x012a, B:56:0x0134, B:58:0x013c, B:59:0x0145, B:61:0x014d, B:62:0x0156, B:64:0x015e, B:65:0x0168, B:67:0x0171, B:68:0x0179, B:70:0x0181, B:71:0x018a, B:73:0x0192, B:74:0x019b, B:76:0x01a3, B:78:0x01ac, B:79:0x01b0, B:80:0x01b5, B:82:0x01bd, B:202:0x042b, B:204:0x0433, B:205:0x0438, B:207:0x0440, B:208:0x0445, B:210:0x044d, B:211:0x0452, B:213:0x045a, B:214:0x0462, B:216:0x046a, B:217:0x0472, B:219:0x047a, B:220:0x0482, B:222:0x048a, B:223:0x0492, B:225:0x049a, B:227:0x04a2, B:228:0x04a6, B:229:0x04a9, B:231:0x04b1, B:233:0x04b9, B:234:0x04bd, B:235:0x04c0, B:237:0x04c8, B:239:0x04d0, B:240:0x04d4, B:241:0x04d7, B:243:0x04df, B:245:0x04e7, B:246:0x04eb, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:252:0x0502, B:253:0x0505, B:255:0x050d, B:256:0x0518, B:258:0x0520, B:260:0x0528, B:261:0x052c, B:262:0x052f, B:264:0x0537, B:266:0x053f, B:267:0x0543, B:268:0x0546, B:270:0x054e, B:272:0x0556, B:273:0x055a, B:274:0x055d, B:276:0x0565, B:277:0x056d, B:279:0x0575, B:280:0x057d, B:282:0x0585, B:283:0x058e, B:285:0x0596, B:286:0x059e, B:288:0x05a6, B:289:0x05af, B:291:0x05b7, B:292:0x05c0, B:294:0x05c8, B:295:0x05d1, B:297:0x05d9, B:299:0x05e1, B:300:0x05e5, B:301:0x05e8, B:303:0x05f0, B:305:0x05f8, B:306:0x05fc, B:307:0x05ff, B:309:0x0607, B:311:0x060f, B:312:0x0613, B:313:0x0616, B:315:0x061e, B:317:0x0626, B:318:0x062a, B:319:0x062d, B:321:0x0635, B:323:0x063d, B:324:0x0641, B:325:0x0644, B:327:0x064c, B:329:0x0654, B:330:0x0658, B:331:0x065b, B:333:0x0663, B:335:0x066b, B:336:0x066f, B:337:0x0672, B:339:0x067a, B:340:0x0682, B:342:0x068a, B:343:0x0692, B:345:0x069a, B:346:0x06a2, B:348:0x06aa, B:349:0x06b2, B:351:0x06ba, B:352:0x06c2, B:354:0x06ca, B:355:0x06d3, B:357:0x06db, B:358:0x06e4, B:360:0x06ec, B:361:0x06f5, B:363:0x06fd, B:364:0x0706, B:366:0x070e, B:367:0x0717, B:369:0x071f, B:370:0x0728, B:372:0x0730, B:373:0x0739, B:375:0x0741, B:376:0x074a, B:378:0x0752, B:379:0x075b, B:381:0x0761, B:382:0x0767, B:384:0x076f, B:385:0x0778, B:387:0x0780, B:388:0x0789, B:390:0x078f, B:391:0x0795, B:393:0x079b, B:394:0x07a1, B:396:0x07a9, B:397:0x07b1, B:399:0x07b7, B:400:0x07bd, B:402:0x07c5, B:403:0x07cd, B:405:0x07d5, B:406:0x07dd, B:408:0x07e5, B:409:0x07ed, B:411:0x07f3, B:412:0x07f9, B:414:0x07ff, B:415:0x0805, B:417:0x080b, B:418:0x0811, B:420:0x0817, B:421:0x081d, B:423:0x0825, B:424:0x082b, B:426:0x0833, B:427:0x0839, B:429:0x0841, B:430:0x0849, B:432:0x0851, B:433:0x0859, B:435:0x0861, B:436:0x0869, B:438:0x0871, B:439:0x0879, B:441:0x0881, B:442:0x0889, B:444:0x0891, B:445:0x0899, B:447:0x08a1, B:448:0x08a9, B:450:0x08b1, B:451:0x08b9, B:453:0x08c1, B:455:0x08d3, B:457:0x08db, B:458:0x08e4, B:460:0x08ec, B:461:0x08f4, B:463:0x08fc, B:464:0x0904, B:466:0x090c, B:467:0x0914, B:469:0x091c, B:470:0x0924, B:472:0x092c, B:473:0x0935, B:475:0x093d, B:476:0x0946, B:478:0x094e, B:479:0x0957, B:481:0x095f, B:482:0x0967, B:484:0x096f, B:485:0x0977, B:487:0x097f, B:488:0x0987, B:490:0x098f, B:491:0x0997, B:494:0x09a8, B:497:0x09b9, B:500:0x09ca, B:503:0x09db, B:506:0x09e5, B:508:0x09f1, B:509:0x09f3, B:512:0x0a04, B:515:0x0a15, B:517:0x0a1d, B:519:0x0a29, B:521:0x0a2f, B:522:0x0a39, B:524:0x0a3c, B:528:0x0a4b, B:530:0x0a51, B:532:0x0a59, B:534:0x0a65, B:536:0x0a6b, B:537:0x0a75, B:539:0x0a78, B:543:0x0a87, B:545:0x0a8d, B:547:0x0a95, B:549:0x0aa1, B:551:0x0aa7, B:552:0x0ab1, B:554:0x0ab4, B:558:0x0ac3, B:560:0x0ac9, B:562:0x0ad1, B:564:0x0add, B:566:0x0ae3, B:567:0x0aed, B:569:0x0af0, B:573:0x0aff, B:575:0x0b05, B:577:0x0b0d, B:579:0x0b19, B:581:0x0b1f, B:582:0x0b29, B:584:0x0b2c, B:588:0x0b3b, B:590:0x0b41, B:592:0x0b49, B:594:0x0b55, B:596:0x0b5b, B:597:0x0b65, B:599:0x0b68, B:603:0x0b77, B:605:0x0b7d, B:607:0x0b85, B:609:0x0b8d, B:611:0x0b93, B:613:0x0ba1, B:617:0x0bc4, B:619:0x0bcc, B:621:0x0bd8, B:622:0x0bde, B:624:0x0be4, B:625:0x0bea, B:627:0x0bf0, B:628:0x0bf6, B:630:0x0bfc, B:631:0x0c02, B:633:0x0c08, B:634:0x0c0e, B:636:0x0c14, B:637:0x0c1a, B:639:0x0c20, B:640:0x0c26, B:642:0x0c2c, B:643:0x0c32, B:645:0x0c3a, B:646:0x0c40, B:648:0x0c48, B:649:0x0c4e, B:651:0x0c56, B:653:0x0c64, B:654:0x0c6d, B:656:0x0c75, B:657:0x0c7e, B:659:0x0c86, B:660:0x0c8f, B:662:0x0c97, B:663:0x0ca0, B:665:0x0ca8, B:666:0x0cb1, B:668:0x0cb9, B:669:0x0cc2, B:671:0x0cca, B:672:0x0cd3, B:674:0x0cdb, B:675:0x0ce3, B:677:0x0ceb, B:678:0x0cf3, B:692:0x0d5e, B:714:0x0deb, B:716:0x0df3, B:717:0x0dfb, B:719:0x0e03, B:720:0x0e0b, B:722:0x0e13, B:723:0x0e1b, B:725:0x0e23, B:726:0x0e2b, B:728:0x0e33, B:729:0x0e3b, B:731:0x0e43, B:732:0x0e4b, B:734:0x0e53, B:735:0x0e5b, B:737:0x0e63, B:738:0x0e6b, B:740:0x0e73, B:741:0x0e7b, B:743:0x0e83, B:744:0x0e8c, B:746:0x0e94, B:747:0x0e9c, B:749:0x0ea4, B:750:0x0eac, B:752:0x0eb4, B:753:0x0ebc, B:755:0x0ec4, B:756:0x0ecc, B:758:0x0ed4, B:759:0x0edc, B:761:0x0ee4, B:762:0x0eec, B:764:0x0ef4, B:765:0x0efc, B:767:0x0f04, B:768:0x0f0c, B:770:0x0f14, B:771:0x0f1d, B:773:0x0f25, B:774:0x0f2d, B:776:0x0f35, B:777:0x0f3d, B:779:0x0f45, B:780:0x0f4e, B:782:0x0f56, B:783:0x0f60, B:785:0x0f68, B:786:0x0f71, B:788:0x0f79, B:789:0x0f83, B:791:0x0f8b, B:792:0x0f95, B:794:0x0f9d, B:795:0x0fa5, B:797:0x0fad, B:798:0x0fb5, B:800:0x0fbd, B:801:0x0fc5, B:803:0x0fcd, B:804:0x0fd5, B:806:0x0fdd, B:807:0x0fe6, B:809:0x0fee, B:810:0x0ff8, B:812:0x1000, B:813:0x1009, B:815:0x1011, B:816:0x101a, B:818:0x1022, B:819:0x102b, B:821:0x1033, B:827:0x1072, B:829:0x107a, B:830:0x1086, B:832:0x108e, B:833:0x1096, B:835:0x109e, B:836:0x10a7, B:838:0x10af, B:839:0x10b9, B:841:0x10c1, B:842:0x10ca, B:844:0x10d2, B:845:0x10da, B:847:0x10e2, B:848:0x10eb, B:850:0x10f3, B:851:0x10fb, B:853:0x1103, B:854:0x110d, B:856:0x1115, B:857:0x111e, B:859:0x1126, B:860:0x112f, B:862:0x1137, B:863:0x1145, B:865:0x114d, B:866:0x115b, B:868:0x1163, B:869:0x116c, B:871:0x1174, B:872:0x117c, B:874:0x1184, B:875:0x118c, B:877:0x1194, B:878:0x119c, B:880:0x11a4, B:881:0x11ac, B:883:0x11b4, B:884:0x11bd, B:886:0x11c5, B:887:0x11ce, B:889:0x11d8, B:890:0x11e0, B:892:0x11e8, B:893:0x11f2, B:895:0x11fa, B:896:0x1203, B:898:0x120b, B:899:0x1214, B:901:0x121c, B:902:0x1227, B:904:0x122f, B:905:0x1237, B:907:0x123f, B:908:0x1247, B:910:0x124f, B:911:0x1257, B:913:0x125f, B:914:0x1267, B:916:0x126f, B:917:0x1277, B:919:0x127f, B:921:0x128b, B:923:0x1293, B:924:0x12a7, B:926:0x12af, B:927:0x12b7, B:929:0x12bf, B:930:0x12c7, B:932:0x12cf, B:933:0x12d7, B:935:0x12df, B:936:0x12e7, B:938:0x12ef, B:939:0x12f7, B:941:0x12ff, B:942:0x1307, B:944:0x130f, B:945:0x1317, B:947:0x131f, B:948:0x1327, B:950:0x132f, B:951:0x1338, B:953:0x1340, B:954:0x1348, B:956:0x1350, B:957:0x1358, B:959:0x1360, B:960:0x1368, B:962:0x1370, B:963:0x137e, B:965:0x1386, B:966:0x138f, B:968:0x1397, B:969:0x13a1, B:971:0x13a9, B:972:0x13b3, B:974:0x13bb, B:975:0x13c3, B:977:0x13cb, B:978:0x13d3, B:980:0x13db, B:981:0x13e3, B:983:0x13eb, B:984:0x13f3, B:986:0x13fb, B:987:0x1403, B:989:0x140b, B:990:0x1413, B:992:0x141b, B:993:0x1423, B:995:0x142b, B:996:0x1433, B:998:0x143b, B:999:0x1443, B:1001:0x144b, B:1002:0x1453, B:1004:0x145b, B:1005:0x1463, B:1007:0x146b, B:1008:0x1473, B:1010:0x147b, B:1011:0x1483, B:1013:0x148b, B:1014:0x1493, B:1016:0x149b, B:1017:0x14a4, B:1019:0x14ac, B:1020:0x14b7, B:1022:0x14bf, B:1023:0x14c8, B:1025:0x14d0, B:1026:0x14d8, B:1028:0x14e0, B:713:0x0de8, B:691:0x0d5b, B:602:0x0b74, B:604:0x0b7a, B:587:0x0b38, B:589:0x0b3e, B:572:0x0afc, B:574:0x0b02, B:557:0x0ac0, B:559:0x0ac6, B:542:0x0a84, B:544:0x0a8a, B:527:0x0a48, B:529:0x0a4e, B:201:0x0428, B:680:0x0cfb, B:682:0x0d08, B:684:0x0d14, B:686:0x0d49, B:689:0x0d53, B:694:0x0d66, B:696:0x0d73, B:698:0x0d79, B:700:0x0d81, B:702:0x0d89, B:704:0x0d91, B:706:0x0d99, B:708:0x0dd6, B:711:0x0de0), top: B:1054:0x0057, inners: #0, #3, #6, #11, #12, #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:544:0x0a8a A[Catch: Exception -> 0x14e9, TryCatch #5 {Exception -> 0x14e9, blocks: (B:16:0x0057, B:18:0x0062, B:20:0x0068, B:21:0x006b, B:22:0x006e, B:25:0x007a, B:27:0x0088, B:29:0x0094, B:31:0x009a, B:33:0x00a4, B:35:0x00b9, B:37:0x00c1, B:38:0x00cb, B:40:0x00d3, B:41:0x00dc, B:43:0x00e4, B:44:0x00ed, B:46:0x00f5, B:47:0x00fe, B:49:0x0106, B:50:0x0110, B:52:0x0118, B:53:0x0122, B:55:0x012a, B:56:0x0134, B:58:0x013c, B:59:0x0145, B:61:0x014d, B:62:0x0156, B:64:0x015e, B:65:0x0168, B:67:0x0171, B:68:0x0179, B:70:0x0181, B:71:0x018a, B:73:0x0192, B:74:0x019b, B:76:0x01a3, B:78:0x01ac, B:79:0x01b0, B:80:0x01b5, B:82:0x01bd, B:202:0x042b, B:204:0x0433, B:205:0x0438, B:207:0x0440, B:208:0x0445, B:210:0x044d, B:211:0x0452, B:213:0x045a, B:214:0x0462, B:216:0x046a, B:217:0x0472, B:219:0x047a, B:220:0x0482, B:222:0x048a, B:223:0x0492, B:225:0x049a, B:227:0x04a2, B:228:0x04a6, B:229:0x04a9, B:231:0x04b1, B:233:0x04b9, B:234:0x04bd, B:235:0x04c0, B:237:0x04c8, B:239:0x04d0, B:240:0x04d4, B:241:0x04d7, B:243:0x04df, B:245:0x04e7, B:246:0x04eb, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:252:0x0502, B:253:0x0505, B:255:0x050d, B:256:0x0518, B:258:0x0520, B:260:0x0528, B:261:0x052c, B:262:0x052f, B:264:0x0537, B:266:0x053f, B:267:0x0543, B:268:0x0546, B:270:0x054e, B:272:0x0556, B:273:0x055a, B:274:0x055d, B:276:0x0565, B:277:0x056d, B:279:0x0575, B:280:0x057d, B:282:0x0585, B:283:0x058e, B:285:0x0596, B:286:0x059e, B:288:0x05a6, B:289:0x05af, B:291:0x05b7, B:292:0x05c0, B:294:0x05c8, B:295:0x05d1, B:297:0x05d9, B:299:0x05e1, B:300:0x05e5, B:301:0x05e8, B:303:0x05f0, B:305:0x05f8, B:306:0x05fc, B:307:0x05ff, B:309:0x0607, B:311:0x060f, B:312:0x0613, B:313:0x0616, B:315:0x061e, B:317:0x0626, B:318:0x062a, B:319:0x062d, B:321:0x0635, B:323:0x063d, B:324:0x0641, B:325:0x0644, B:327:0x064c, B:329:0x0654, B:330:0x0658, B:331:0x065b, B:333:0x0663, B:335:0x066b, B:336:0x066f, B:337:0x0672, B:339:0x067a, B:340:0x0682, B:342:0x068a, B:343:0x0692, B:345:0x069a, B:346:0x06a2, B:348:0x06aa, B:349:0x06b2, B:351:0x06ba, B:352:0x06c2, B:354:0x06ca, B:355:0x06d3, B:357:0x06db, B:358:0x06e4, B:360:0x06ec, B:361:0x06f5, B:363:0x06fd, B:364:0x0706, B:366:0x070e, B:367:0x0717, B:369:0x071f, B:370:0x0728, B:372:0x0730, B:373:0x0739, B:375:0x0741, B:376:0x074a, B:378:0x0752, B:379:0x075b, B:381:0x0761, B:382:0x0767, B:384:0x076f, B:385:0x0778, B:387:0x0780, B:388:0x0789, B:390:0x078f, B:391:0x0795, B:393:0x079b, B:394:0x07a1, B:396:0x07a9, B:397:0x07b1, B:399:0x07b7, B:400:0x07bd, B:402:0x07c5, B:403:0x07cd, B:405:0x07d5, B:406:0x07dd, B:408:0x07e5, B:409:0x07ed, B:411:0x07f3, B:412:0x07f9, B:414:0x07ff, B:415:0x0805, B:417:0x080b, B:418:0x0811, B:420:0x0817, B:421:0x081d, B:423:0x0825, B:424:0x082b, B:426:0x0833, B:427:0x0839, B:429:0x0841, B:430:0x0849, B:432:0x0851, B:433:0x0859, B:435:0x0861, B:436:0x0869, B:438:0x0871, B:439:0x0879, B:441:0x0881, B:442:0x0889, B:444:0x0891, B:445:0x0899, B:447:0x08a1, B:448:0x08a9, B:450:0x08b1, B:451:0x08b9, B:453:0x08c1, B:455:0x08d3, B:457:0x08db, B:458:0x08e4, B:460:0x08ec, B:461:0x08f4, B:463:0x08fc, B:464:0x0904, B:466:0x090c, B:467:0x0914, B:469:0x091c, B:470:0x0924, B:472:0x092c, B:473:0x0935, B:475:0x093d, B:476:0x0946, B:478:0x094e, B:479:0x0957, B:481:0x095f, B:482:0x0967, B:484:0x096f, B:485:0x0977, B:487:0x097f, B:488:0x0987, B:490:0x098f, B:491:0x0997, B:494:0x09a8, B:497:0x09b9, B:500:0x09ca, B:503:0x09db, B:506:0x09e5, B:508:0x09f1, B:509:0x09f3, B:512:0x0a04, B:515:0x0a15, B:517:0x0a1d, B:519:0x0a29, B:521:0x0a2f, B:522:0x0a39, B:524:0x0a3c, B:528:0x0a4b, B:530:0x0a51, B:532:0x0a59, B:534:0x0a65, B:536:0x0a6b, B:537:0x0a75, B:539:0x0a78, B:543:0x0a87, B:545:0x0a8d, B:547:0x0a95, B:549:0x0aa1, B:551:0x0aa7, B:552:0x0ab1, B:554:0x0ab4, B:558:0x0ac3, B:560:0x0ac9, B:562:0x0ad1, B:564:0x0add, B:566:0x0ae3, B:567:0x0aed, B:569:0x0af0, B:573:0x0aff, B:575:0x0b05, B:577:0x0b0d, B:579:0x0b19, B:581:0x0b1f, B:582:0x0b29, B:584:0x0b2c, B:588:0x0b3b, B:590:0x0b41, B:592:0x0b49, B:594:0x0b55, B:596:0x0b5b, B:597:0x0b65, B:599:0x0b68, B:603:0x0b77, B:605:0x0b7d, B:607:0x0b85, B:609:0x0b8d, B:611:0x0b93, B:613:0x0ba1, B:617:0x0bc4, B:619:0x0bcc, B:621:0x0bd8, B:622:0x0bde, B:624:0x0be4, B:625:0x0bea, B:627:0x0bf0, B:628:0x0bf6, B:630:0x0bfc, B:631:0x0c02, B:633:0x0c08, B:634:0x0c0e, B:636:0x0c14, B:637:0x0c1a, B:639:0x0c20, B:640:0x0c26, B:642:0x0c2c, B:643:0x0c32, B:645:0x0c3a, B:646:0x0c40, B:648:0x0c48, B:649:0x0c4e, B:651:0x0c56, B:653:0x0c64, B:654:0x0c6d, B:656:0x0c75, B:657:0x0c7e, B:659:0x0c86, B:660:0x0c8f, B:662:0x0c97, B:663:0x0ca0, B:665:0x0ca8, B:666:0x0cb1, B:668:0x0cb9, B:669:0x0cc2, B:671:0x0cca, B:672:0x0cd3, B:674:0x0cdb, B:675:0x0ce3, B:677:0x0ceb, B:678:0x0cf3, B:692:0x0d5e, B:714:0x0deb, B:716:0x0df3, B:717:0x0dfb, B:719:0x0e03, B:720:0x0e0b, B:722:0x0e13, B:723:0x0e1b, B:725:0x0e23, B:726:0x0e2b, B:728:0x0e33, B:729:0x0e3b, B:731:0x0e43, B:732:0x0e4b, B:734:0x0e53, B:735:0x0e5b, B:737:0x0e63, B:738:0x0e6b, B:740:0x0e73, B:741:0x0e7b, B:743:0x0e83, B:744:0x0e8c, B:746:0x0e94, B:747:0x0e9c, B:749:0x0ea4, B:750:0x0eac, B:752:0x0eb4, B:753:0x0ebc, B:755:0x0ec4, B:756:0x0ecc, B:758:0x0ed4, B:759:0x0edc, B:761:0x0ee4, B:762:0x0eec, B:764:0x0ef4, B:765:0x0efc, B:767:0x0f04, B:768:0x0f0c, B:770:0x0f14, B:771:0x0f1d, B:773:0x0f25, B:774:0x0f2d, B:776:0x0f35, B:777:0x0f3d, B:779:0x0f45, B:780:0x0f4e, B:782:0x0f56, B:783:0x0f60, B:785:0x0f68, B:786:0x0f71, B:788:0x0f79, B:789:0x0f83, B:791:0x0f8b, B:792:0x0f95, B:794:0x0f9d, B:795:0x0fa5, B:797:0x0fad, B:798:0x0fb5, B:800:0x0fbd, B:801:0x0fc5, B:803:0x0fcd, B:804:0x0fd5, B:806:0x0fdd, B:807:0x0fe6, B:809:0x0fee, B:810:0x0ff8, B:812:0x1000, B:813:0x1009, B:815:0x1011, B:816:0x101a, B:818:0x1022, B:819:0x102b, B:821:0x1033, B:827:0x1072, B:829:0x107a, B:830:0x1086, B:832:0x108e, B:833:0x1096, B:835:0x109e, B:836:0x10a7, B:838:0x10af, B:839:0x10b9, B:841:0x10c1, B:842:0x10ca, B:844:0x10d2, B:845:0x10da, B:847:0x10e2, B:848:0x10eb, B:850:0x10f3, B:851:0x10fb, B:853:0x1103, B:854:0x110d, B:856:0x1115, B:857:0x111e, B:859:0x1126, B:860:0x112f, B:862:0x1137, B:863:0x1145, B:865:0x114d, B:866:0x115b, B:868:0x1163, B:869:0x116c, B:871:0x1174, B:872:0x117c, B:874:0x1184, B:875:0x118c, B:877:0x1194, B:878:0x119c, B:880:0x11a4, B:881:0x11ac, B:883:0x11b4, B:884:0x11bd, B:886:0x11c5, B:887:0x11ce, B:889:0x11d8, B:890:0x11e0, B:892:0x11e8, B:893:0x11f2, B:895:0x11fa, B:896:0x1203, B:898:0x120b, B:899:0x1214, B:901:0x121c, B:902:0x1227, B:904:0x122f, B:905:0x1237, B:907:0x123f, B:908:0x1247, B:910:0x124f, B:911:0x1257, B:913:0x125f, B:914:0x1267, B:916:0x126f, B:917:0x1277, B:919:0x127f, B:921:0x128b, B:923:0x1293, B:924:0x12a7, B:926:0x12af, B:927:0x12b7, B:929:0x12bf, B:930:0x12c7, B:932:0x12cf, B:933:0x12d7, B:935:0x12df, B:936:0x12e7, B:938:0x12ef, B:939:0x12f7, B:941:0x12ff, B:942:0x1307, B:944:0x130f, B:945:0x1317, B:947:0x131f, B:948:0x1327, B:950:0x132f, B:951:0x1338, B:953:0x1340, B:954:0x1348, B:956:0x1350, B:957:0x1358, B:959:0x1360, B:960:0x1368, B:962:0x1370, B:963:0x137e, B:965:0x1386, B:966:0x138f, B:968:0x1397, B:969:0x13a1, B:971:0x13a9, B:972:0x13b3, B:974:0x13bb, B:975:0x13c3, B:977:0x13cb, B:978:0x13d3, B:980:0x13db, B:981:0x13e3, B:983:0x13eb, B:984:0x13f3, B:986:0x13fb, B:987:0x1403, B:989:0x140b, B:990:0x1413, B:992:0x141b, B:993:0x1423, B:995:0x142b, B:996:0x1433, B:998:0x143b, B:999:0x1443, B:1001:0x144b, B:1002:0x1453, B:1004:0x145b, B:1005:0x1463, B:1007:0x146b, B:1008:0x1473, B:1010:0x147b, B:1011:0x1483, B:1013:0x148b, B:1014:0x1493, B:1016:0x149b, B:1017:0x14a4, B:1019:0x14ac, B:1020:0x14b7, B:1022:0x14bf, B:1023:0x14c8, B:1025:0x14d0, B:1026:0x14d8, B:1028:0x14e0, B:713:0x0de8, B:691:0x0d5b, B:602:0x0b74, B:604:0x0b7a, B:587:0x0b38, B:589:0x0b3e, B:572:0x0afc, B:574:0x0b02, B:557:0x0ac0, B:559:0x0ac6, B:542:0x0a84, B:544:0x0a8a, B:527:0x0a48, B:529:0x0a4e, B:201:0x0428, B:680:0x0cfb, B:682:0x0d08, B:684:0x0d14, B:686:0x0d49, B:689:0x0d53, B:694:0x0d66, B:696:0x0d73, B:698:0x0d79, B:700:0x0d81, B:702:0x0d89, B:704:0x0d91, B:706:0x0d99, B:708:0x0dd6, B:711:0x0de0), top: B:1054:0x0057, inners: #0, #3, #6, #11, #12, #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:559:0x0ac6 A[Catch: Exception -> 0x14e9, TryCatch #5 {Exception -> 0x14e9, blocks: (B:16:0x0057, B:18:0x0062, B:20:0x0068, B:21:0x006b, B:22:0x006e, B:25:0x007a, B:27:0x0088, B:29:0x0094, B:31:0x009a, B:33:0x00a4, B:35:0x00b9, B:37:0x00c1, B:38:0x00cb, B:40:0x00d3, B:41:0x00dc, B:43:0x00e4, B:44:0x00ed, B:46:0x00f5, B:47:0x00fe, B:49:0x0106, B:50:0x0110, B:52:0x0118, B:53:0x0122, B:55:0x012a, B:56:0x0134, B:58:0x013c, B:59:0x0145, B:61:0x014d, B:62:0x0156, B:64:0x015e, B:65:0x0168, B:67:0x0171, B:68:0x0179, B:70:0x0181, B:71:0x018a, B:73:0x0192, B:74:0x019b, B:76:0x01a3, B:78:0x01ac, B:79:0x01b0, B:80:0x01b5, B:82:0x01bd, B:202:0x042b, B:204:0x0433, B:205:0x0438, B:207:0x0440, B:208:0x0445, B:210:0x044d, B:211:0x0452, B:213:0x045a, B:214:0x0462, B:216:0x046a, B:217:0x0472, B:219:0x047a, B:220:0x0482, B:222:0x048a, B:223:0x0492, B:225:0x049a, B:227:0x04a2, B:228:0x04a6, B:229:0x04a9, B:231:0x04b1, B:233:0x04b9, B:234:0x04bd, B:235:0x04c0, B:237:0x04c8, B:239:0x04d0, B:240:0x04d4, B:241:0x04d7, B:243:0x04df, B:245:0x04e7, B:246:0x04eb, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:252:0x0502, B:253:0x0505, B:255:0x050d, B:256:0x0518, B:258:0x0520, B:260:0x0528, B:261:0x052c, B:262:0x052f, B:264:0x0537, B:266:0x053f, B:267:0x0543, B:268:0x0546, B:270:0x054e, B:272:0x0556, B:273:0x055a, B:274:0x055d, B:276:0x0565, B:277:0x056d, B:279:0x0575, B:280:0x057d, B:282:0x0585, B:283:0x058e, B:285:0x0596, B:286:0x059e, B:288:0x05a6, B:289:0x05af, B:291:0x05b7, B:292:0x05c0, B:294:0x05c8, B:295:0x05d1, B:297:0x05d9, B:299:0x05e1, B:300:0x05e5, B:301:0x05e8, B:303:0x05f0, B:305:0x05f8, B:306:0x05fc, B:307:0x05ff, B:309:0x0607, B:311:0x060f, B:312:0x0613, B:313:0x0616, B:315:0x061e, B:317:0x0626, B:318:0x062a, B:319:0x062d, B:321:0x0635, B:323:0x063d, B:324:0x0641, B:325:0x0644, B:327:0x064c, B:329:0x0654, B:330:0x0658, B:331:0x065b, B:333:0x0663, B:335:0x066b, B:336:0x066f, B:337:0x0672, B:339:0x067a, B:340:0x0682, B:342:0x068a, B:343:0x0692, B:345:0x069a, B:346:0x06a2, B:348:0x06aa, B:349:0x06b2, B:351:0x06ba, B:352:0x06c2, B:354:0x06ca, B:355:0x06d3, B:357:0x06db, B:358:0x06e4, B:360:0x06ec, B:361:0x06f5, B:363:0x06fd, B:364:0x0706, B:366:0x070e, B:367:0x0717, B:369:0x071f, B:370:0x0728, B:372:0x0730, B:373:0x0739, B:375:0x0741, B:376:0x074a, B:378:0x0752, B:379:0x075b, B:381:0x0761, B:382:0x0767, B:384:0x076f, B:385:0x0778, B:387:0x0780, B:388:0x0789, B:390:0x078f, B:391:0x0795, B:393:0x079b, B:394:0x07a1, B:396:0x07a9, B:397:0x07b1, B:399:0x07b7, B:400:0x07bd, B:402:0x07c5, B:403:0x07cd, B:405:0x07d5, B:406:0x07dd, B:408:0x07e5, B:409:0x07ed, B:411:0x07f3, B:412:0x07f9, B:414:0x07ff, B:415:0x0805, B:417:0x080b, B:418:0x0811, B:420:0x0817, B:421:0x081d, B:423:0x0825, B:424:0x082b, B:426:0x0833, B:427:0x0839, B:429:0x0841, B:430:0x0849, B:432:0x0851, B:433:0x0859, B:435:0x0861, B:436:0x0869, B:438:0x0871, B:439:0x0879, B:441:0x0881, B:442:0x0889, B:444:0x0891, B:445:0x0899, B:447:0x08a1, B:448:0x08a9, B:450:0x08b1, B:451:0x08b9, B:453:0x08c1, B:455:0x08d3, B:457:0x08db, B:458:0x08e4, B:460:0x08ec, B:461:0x08f4, B:463:0x08fc, B:464:0x0904, B:466:0x090c, B:467:0x0914, B:469:0x091c, B:470:0x0924, B:472:0x092c, B:473:0x0935, B:475:0x093d, B:476:0x0946, B:478:0x094e, B:479:0x0957, B:481:0x095f, B:482:0x0967, B:484:0x096f, B:485:0x0977, B:487:0x097f, B:488:0x0987, B:490:0x098f, B:491:0x0997, B:494:0x09a8, B:497:0x09b9, B:500:0x09ca, B:503:0x09db, B:506:0x09e5, B:508:0x09f1, B:509:0x09f3, B:512:0x0a04, B:515:0x0a15, B:517:0x0a1d, B:519:0x0a29, B:521:0x0a2f, B:522:0x0a39, B:524:0x0a3c, B:528:0x0a4b, B:530:0x0a51, B:532:0x0a59, B:534:0x0a65, B:536:0x0a6b, B:537:0x0a75, B:539:0x0a78, B:543:0x0a87, B:545:0x0a8d, B:547:0x0a95, B:549:0x0aa1, B:551:0x0aa7, B:552:0x0ab1, B:554:0x0ab4, B:558:0x0ac3, B:560:0x0ac9, B:562:0x0ad1, B:564:0x0add, B:566:0x0ae3, B:567:0x0aed, B:569:0x0af0, B:573:0x0aff, B:575:0x0b05, B:577:0x0b0d, B:579:0x0b19, B:581:0x0b1f, B:582:0x0b29, B:584:0x0b2c, B:588:0x0b3b, B:590:0x0b41, B:592:0x0b49, B:594:0x0b55, B:596:0x0b5b, B:597:0x0b65, B:599:0x0b68, B:603:0x0b77, B:605:0x0b7d, B:607:0x0b85, B:609:0x0b8d, B:611:0x0b93, B:613:0x0ba1, B:617:0x0bc4, B:619:0x0bcc, B:621:0x0bd8, B:622:0x0bde, B:624:0x0be4, B:625:0x0bea, B:627:0x0bf0, B:628:0x0bf6, B:630:0x0bfc, B:631:0x0c02, B:633:0x0c08, B:634:0x0c0e, B:636:0x0c14, B:637:0x0c1a, B:639:0x0c20, B:640:0x0c26, B:642:0x0c2c, B:643:0x0c32, B:645:0x0c3a, B:646:0x0c40, B:648:0x0c48, B:649:0x0c4e, B:651:0x0c56, B:653:0x0c64, B:654:0x0c6d, B:656:0x0c75, B:657:0x0c7e, B:659:0x0c86, B:660:0x0c8f, B:662:0x0c97, B:663:0x0ca0, B:665:0x0ca8, B:666:0x0cb1, B:668:0x0cb9, B:669:0x0cc2, B:671:0x0cca, B:672:0x0cd3, B:674:0x0cdb, B:675:0x0ce3, B:677:0x0ceb, B:678:0x0cf3, B:692:0x0d5e, B:714:0x0deb, B:716:0x0df3, B:717:0x0dfb, B:719:0x0e03, B:720:0x0e0b, B:722:0x0e13, B:723:0x0e1b, B:725:0x0e23, B:726:0x0e2b, B:728:0x0e33, B:729:0x0e3b, B:731:0x0e43, B:732:0x0e4b, B:734:0x0e53, B:735:0x0e5b, B:737:0x0e63, B:738:0x0e6b, B:740:0x0e73, B:741:0x0e7b, B:743:0x0e83, B:744:0x0e8c, B:746:0x0e94, B:747:0x0e9c, B:749:0x0ea4, B:750:0x0eac, B:752:0x0eb4, B:753:0x0ebc, B:755:0x0ec4, B:756:0x0ecc, B:758:0x0ed4, B:759:0x0edc, B:761:0x0ee4, B:762:0x0eec, B:764:0x0ef4, B:765:0x0efc, B:767:0x0f04, B:768:0x0f0c, B:770:0x0f14, B:771:0x0f1d, B:773:0x0f25, B:774:0x0f2d, B:776:0x0f35, B:777:0x0f3d, B:779:0x0f45, B:780:0x0f4e, B:782:0x0f56, B:783:0x0f60, B:785:0x0f68, B:786:0x0f71, B:788:0x0f79, B:789:0x0f83, B:791:0x0f8b, B:792:0x0f95, B:794:0x0f9d, B:795:0x0fa5, B:797:0x0fad, B:798:0x0fb5, B:800:0x0fbd, B:801:0x0fc5, B:803:0x0fcd, B:804:0x0fd5, B:806:0x0fdd, B:807:0x0fe6, B:809:0x0fee, B:810:0x0ff8, B:812:0x1000, B:813:0x1009, B:815:0x1011, B:816:0x101a, B:818:0x1022, B:819:0x102b, B:821:0x1033, B:827:0x1072, B:829:0x107a, B:830:0x1086, B:832:0x108e, B:833:0x1096, B:835:0x109e, B:836:0x10a7, B:838:0x10af, B:839:0x10b9, B:841:0x10c1, B:842:0x10ca, B:844:0x10d2, B:845:0x10da, B:847:0x10e2, B:848:0x10eb, B:850:0x10f3, B:851:0x10fb, B:853:0x1103, B:854:0x110d, B:856:0x1115, B:857:0x111e, B:859:0x1126, B:860:0x112f, B:862:0x1137, B:863:0x1145, B:865:0x114d, B:866:0x115b, B:868:0x1163, B:869:0x116c, B:871:0x1174, B:872:0x117c, B:874:0x1184, B:875:0x118c, B:877:0x1194, B:878:0x119c, B:880:0x11a4, B:881:0x11ac, B:883:0x11b4, B:884:0x11bd, B:886:0x11c5, B:887:0x11ce, B:889:0x11d8, B:890:0x11e0, B:892:0x11e8, B:893:0x11f2, B:895:0x11fa, B:896:0x1203, B:898:0x120b, B:899:0x1214, B:901:0x121c, B:902:0x1227, B:904:0x122f, B:905:0x1237, B:907:0x123f, B:908:0x1247, B:910:0x124f, B:911:0x1257, B:913:0x125f, B:914:0x1267, B:916:0x126f, B:917:0x1277, B:919:0x127f, B:921:0x128b, B:923:0x1293, B:924:0x12a7, B:926:0x12af, B:927:0x12b7, B:929:0x12bf, B:930:0x12c7, B:932:0x12cf, B:933:0x12d7, B:935:0x12df, B:936:0x12e7, B:938:0x12ef, B:939:0x12f7, B:941:0x12ff, B:942:0x1307, B:944:0x130f, B:945:0x1317, B:947:0x131f, B:948:0x1327, B:950:0x132f, B:951:0x1338, B:953:0x1340, B:954:0x1348, B:956:0x1350, B:957:0x1358, B:959:0x1360, B:960:0x1368, B:962:0x1370, B:963:0x137e, B:965:0x1386, B:966:0x138f, B:968:0x1397, B:969:0x13a1, B:971:0x13a9, B:972:0x13b3, B:974:0x13bb, B:975:0x13c3, B:977:0x13cb, B:978:0x13d3, B:980:0x13db, B:981:0x13e3, B:983:0x13eb, B:984:0x13f3, B:986:0x13fb, B:987:0x1403, B:989:0x140b, B:990:0x1413, B:992:0x141b, B:993:0x1423, B:995:0x142b, B:996:0x1433, B:998:0x143b, B:999:0x1443, B:1001:0x144b, B:1002:0x1453, B:1004:0x145b, B:1005:0x1463, B:1007:0x146b, B:1008:0x1473, B:1010:0x147b, B:1011:0x1483, B:1013:0x148b, B:1014:0x1493, B:1016:0x149b, B:1017:0x14a4, B:1019:0x14ac, B:1020:0x14b7, B:1022:0x14bf, B:1023:0x14c8, B:1025:0x14d0, B:1026:0x14d8, B:1028:0x14e0, B:713:0x0de8, B:691:0x0d5b, B:602:0x0b74, B:604:0x0b7a, B:587:0x0b38, B:589:0x0b3e, B:572:0x0afc, B:574:0x0b02, B:557:0x0ac0, B:559:0x0ac6, B:542:0x0a84, B:544:0x0a8a, B:527:0x0a48, B:529:0x0a4e, B:201:0x0428, B:680:0x0cfb, B:682:0x0d08, B:684:0x0d14, B:686:0x0d49, B:689:0x0d53, B:694:0x0d66, B:696:0x0d73, B:698:0x0d79, B:700:0x0d81, B:702:0x0d89, B:704:0x0d91, B:706:0x0d99, B:708:0x0dd6, B:711:0x0de0), top: B:1054:0x0057, inners: #0, #3, #6, #11, #12, #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:574:0x0b02 A[Catch: Exception -> 0x14e9, TryCatch #5 {Exception -> 0x14e9, blocks: (B:16:0x0057, B:18:0x0062, B:20:0x0068, B:21:0x006b, B:22:0x006e, B:25:0x007a, B:27:0x0088, B:29:0x0094, B:31:0x009a, B:33:0x00a4, B:35:0x00b9, B:37:0x00c1, B:38:0x00cb, B:40:0x00d3, B:41:0x00dc, B:43:0x00e4, B:44:0x00ed, B:46:0x00f5, B:47:0x00fe, B:49:0x0106, B:50:0x0110, B:52:0x0118, B:53:0x0122, B:55:0x012a, B:56:0x0134, B:58:0x013c, B:59:0x0145, B:61:0x014d, B:62:0x0156, B:64:0x015e, B:65:0x0168, B:67:0x0171, B:68:0x0179, B:70:0x0181, B:71:0x018a, B:73:0x0192, B:74:0x019b, B:76:0x01a3, B:78:0x01ac, B:79:0x01b0, B:80:0x01b5, B:82:0x01bd, B:202:0x042b, B:204:0x0433, B:205:0x0438, B:207:0x0440, B:208:0x0445, B:210:0x044d, B:211:0x0452, B:213:0x045a, B:214:0x0462, B:216:0x046a, B:217:0x0472, B:219:0x047a, B:220:0x0482, B:222:0x048a, B:223:0x0492, B:225:0x049a, B:227:0x04a2, B:228:0x04a6, B:229:0x04a9, B:231:0x04b1, B:233:0x04b9, B:234:0x04bd, B:235:0x04c0, B:237:0x04c8, B:239:0x04d0, B:240:0x04d4, B:241:0x04d7, B:243:0x04df, B:245:0x04e7, B:246:0x04eb, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:252:0x0502, B:253:0x0505, B:255:0x050d, B:256:0x0518, B:258:0x0520, B:260:0x0528, B:261:0x052c, B:262:0x052f, B:264:0x0537, B:266:0x053f, B:267:0x0543, B:268:0x0546, B:270:0x054e, B:272:0x0556, B:273:0x055a, B:274:0x055d, B:276:0x0565, B:277:0x056d, B:279:0x0575, B:280:0x057d, B:282:0x0585, B:283:0x058e, B:285:0x0596, B:286:0x059e, B:288:0x05a6, B:289:0x05af, B:291:0x05b7, B:292:0x05c0, B:294:0x05c8, B:295:0x05d1, B:297:0x05d9, B:299:0x05e1, B:300:0x05e5, B:301:0x05e8, B:303:0x05f0, B:305:0x05f8, B:306:0x05fc, B:307:0x05ff, B:309:0x0607, B:311:0x060f, B:312:0x0613, B:313:0x0616, B:315:0x061e, B:317:0x0626, B:318:0x062a, B:319:0x062d, B:321:0x0635, B:323:0x063d, B:324:0x0641, B:325:0x0644, B:327:0x064c, B:329:0x0654, B:330:0x0658, B:331:0x065b, B:333:0x0663, B:335:0x066b, B:336:0x066f, B:337:0x0672, B:339:0x067a, B:340:0x0682, B:342:0x068a, B:343:0x0692, B:345:0x069a, B:346:0x06a2, B:348:0x06aa, B:349:0x06b2, B:351:0x06ba, B:352:0x06c2, B:354:0x06ca, B:355:0x06d3, B:357:0x06db, B:358:0x06e4, B:360:0x06ec, B:361:0x06f5, B:363:0x06fd, B:364:0x0706, B:366:0x070e, B:367:0x0717, B:369:0x071f, B:370:0x0728, B:372:0x0730, B:373:0x0739, B:375:0x0741, B:376:0x074a, B:378:0x0752, B:379:0x075b, B:381:0x0761, B:382:0x0767, B:384:0x076f, B:385:0x0778, B:387:0x0780, B:388:0x0789, B:390:0x078f, B:391:0x0795, B:393:0x079b, B:394:0x07a1, B:396:0x07a9, B:397:0x07b1, B:399:0x07b7, B:400:0x07bd, B:402:0x07c5, B:403:0x07cd, B:405:0x07d5, B:406:0x07dd, B:408:0x07e5, B:409:0x07ed, B:411:0x07f3, B:412:0x07f9, B:414:0x07ff, B:415:0x0805, B:417:0x080b, B:418:0x0811, B:420:0x0817, B:421:0x081d, B:423:0x0825, B:424:0x082b, B:426:0x0833, B:427:0x0839, B:429:0x0841, B:430:0x0849, B:432:0x0851, B:433:0x0859, B:435:0x0861, B:436:0x0869, B:438:0x0871, B:439:0x0879, B:441:0x0881, B:442:0x0889, B:444:0x0891, B:445:0x0899, B:447:0x08a1, B:448:0x08a9, B:450:0x08b1, B:451:0x08b9, B:453:0x08c1, B:455:0x08d3, B:457:0x08db, B:458:0x08e4, B:460:0x08ec, B:461:0x08f4, B:463:0x08fc, B:464:0x0904, B:466:0x090c, B:467:0x0914, B:469:0x091c, B:470:0x0924, B:472:0x092c, B:473:0x0935, B:475:0x093d, B:476:0x0946, B:478:0x094e, B:479:0x0957, B:481:0x095f, B:482:0x0967, B:484:0x096f, B:485:0x0977, B:487:0x097f, B:488:0x0987, B:490:0x098f, B:491:0x0997, B:494:0x09a8, B:497:0x09b9, B:500:0x09ca, B:503:0x09db, B:506:0x09e5, B:508:0x09f1, B:509:0x09f3, B:512:0x0a04, B:515:0x0a15, B:517:0x0a1d, B:519:0x0a29, B:521:0x0a2f, B:522:0x0a39, B:524:0x0a3c, B:528:0x0a4b, B:530:0x0a51, B:532:0x0a59, B:534:0x0a65, B:536:0x0a6b, B:537:0x0a75, B:539:0x0a78, B:543:0x0a87, B:545:0x0a8d, B:547:0x0a95, B:549:0x0aa1, B:551:0x0aa7, B:552:0x0ab1, B:554:0x0ab4, B:558:0x0ac3, B:560:0x0ac9, B:562:0x0ad1, B:564:0x0add, B:566:0x0ae3, B:567:0x0aed, B:569:0x0af0, B:573:0x0aff, B:575:0x0b05, B:577:0x0b0d, B:579:0x0b19, B:581:0x0b1f, B:582:0x0b29, B:584:0x0b2c, B:588:0x0b3b, B:590:0x0b41, B:592:0x0b49, B:594:0x0b55, B:596:0x0b5b, B:597:0x0b65, B:599:0x0b68, B:603:0x0b77, B:605:0x0b7d, B:607:0x0b85, B:609:0x0b8d, B:611:0x0b93, B:613:0x0ba1, B:617:0x0bc4, B:619:0x0bcc, B:621:0x0bd8, B:622:0x0bde, B:624:0x0be4, B:625:0x0bea, B:627:0x0bf0, B:628:0x0bf6, B:630:0x0bfc, B:631:0x0c02, B:633:0x0c08, B:634:0x0c0e, B:636:0x0c14, B:637:0x0c1a, B:639:0x0c20, B:640:0x0c26, B:642:0x0c2c, B:643:0x0c32, B:645:0x0c3a, B:646:0x0c40, B:648:0x0c48, B:649:0x0c4e, B:651:0x0c56, B:653:0x0c64, B:654:0x0c6d, B:656:0x0c75, B:657:0x0c7e, B:659:0x0c86, B:660:0x0c8f, B:662:0x0c97, B:663:0x0ca0, B:665:0x0ca8, B:666:0x0cb1, B:668:0x0cb9, B:669:0x0cc2, B:671:0x0cca, B:672:0x0cd3, B:674:0x0cdb, B:675:0x0ce3, B:677:0x0ceb, B:678:0x0cf3, B:692:0x0d5e, B:714:0x0deb, B:716:0x0df3, B:717:0x0dfb, B:719:0x0e03, B:720:0x0e0b, B:722:0x0e13, B:723:0x0e1b, B:725:0x0e23, B:726:0x0e2b, B:728:0x0e33, B:729:0x0e3b, B:731:0x0e43, B:732:0x0e4b, B:734:0x0e53, B:735:0x0e5b, B:737:0x0e63, B:738:0x0e6b, B:740:0x0e73, B:741:0x0e7b, B:743:0x0e83, B:744:0x0e8c, B:746:0x0e94, B:747:0x0e9c, B:749:0x0ea4, B:750:0x0eac, B:752:0x0eb4, B:753:0x0ebc, B:755:0x0ec4, B:756:0x0ecc, B:758:0x0ed4, B:759:0x0edc, B:761:0x0ee4, B:762:0x0eec, B:764:0x0ef4, B:765:0x0efc, B:767:0x0f04, B:768:0x0f0c, B:770:0x0f14, B:771:0x0f1d, B:773:0x0f25, B:774:0x0f2d, B:776:0x0f35, B:777:0x0f3d, B:779:0x0f45, B:780:0x0f4e, B:782:0x0f56, B:783:0x0f60, B:785:0x0f68, B:786:0x0f71, B:788:0x0f79, B:789:0x0f83, B:791:0x0f8b, B:792:0x0f95, B:794:0x0f9d, B:795:0x0fa5, B:797:0x0fad, B:798:0x0fb5, B:800:0x0fbd, B:801:0x0fc5, B:803:0x0fcd, B:804:0x0fd5, B:806:0x0fdd, B:807:0x0fe6, B:809:0x0fee, B:810:0x0ff8, B:812:0x1000, B:813:0x1009, B:815:0x1011, B:816:0x101a, B:818:0x1022, B:819:0x102b, B:821:0x1033, B:827:0x1072, B:829:0x107a, B:830:0x1086, B:832:0x108e, B:833:0x1096, B:835:0x109e, B:836:0x10a7, B:838:0x10af, B:839:0x10b9, B:841:0x10c1, B:842:0x10ca, B:844:0x10d2, B:845:0x10da, B:847:0x10e2, B:848:0x10eb, B:850:0x10f3, B:851:0x10fb, B:853:0x1103, B:854:0x110d, B:856:0x1115, B:857:0x111e, B:859:0x1126, B:860:0x112f, B:862:0x1137, B:863:0x1145, B:865:0x114d, B:866:0x115b, B:868:0x1163, B:869:0x116c, B:871:0x1174, B:872:0x117c, B:874:0x1184, B:875:0x118c, B:877:0x1194, B:878:0x119c, B:880:0x11a4, B:881:0x11ac, B:883:0x11b4, B:884:0x11bd, B:886:0x11c5, B:887:0x11ce, B:889:0x11d8, B:890:0x11e0, B:892:0x11e8, B:893:0x11f2, B:895:0x11fa, B:896:0x1203, B:898:0x120b, B:899:0x1214, B:901:0x121c, B:902:0x1227, B:904:0x122f, B:905:0x1237, B:907:0x123f, B:908:0x1247, B:910:0x124f, B:911:0x1257, B:913:0x125f, B:914:0x1267, B:916:0x126f, B:917:0x1277, B:919:0x127f, B:921:0x128b, B:923:0x1293, B:924:0x12a7, B:926:0x12af, B:927:0x12b7, B:929:0x12bf, B:930:0x12c7, B:932:0x12cf, B:933:0x12d7, B:935:0x12df, B:936:0x12e7, B:938:0x12ef, B:939:0x12f7, B:941:0x12ff, B:942:0x1307, B:944:0x130f, B:945:0x1317, B:947:0x131f, B:948:0x1327, B:950:0x132f, B:951:0x1338, B:953:0x1340, B:954:0x1348, B:956:0x1350, B:957:0x1358, B:959:0x1360, B:960:0x1368, B:962:0x1370, B:963:0x137e, B:965:0x1386, B:966:0x138f, B:968:0x1397, B:969:0x13a1, B:971:0x13a9, B:972:0x13b3, B:974:0x13bb, B:975:0x13c3, B:977:0x13cb, B:978:0x13d3, B:980:0x13db, B:981:0x13e3, B:983:0x13eb, B:984:0x13f3, B:986:0x13fb, B:987:0x1403, B:989:0x140b, B:990:0x1413, B:992:0x141b, B:993:0x1423, B:995:0x142b, B:996:0x1433, B:998:0x143b, B:999:0x1443, B:1001:0x144b, B:1002:0x1453, B:1004:0x145b, B:1005:0x1463, B:1007:0x146b, B:1008:0x1473, B:1010:0x147b, B:1011:0x1483, B:1013:0x148b, B:1014:0x1493, B:1016:0x149b, B:1017:0x14a4, B:1019:0x14ac, B:1020:0x14b7, B:1022:0x14bf, B:1023:0x14c8, B:1025:0x14d0, B:1026:0x14d8, B:1028:0x14e0, B:713:0x0de8, B:691:0x0d5b, B:602:0x0b74, B:604:0x0b7a, B:587:0x0b38, B:589:0x0b3e, B:572:0x0afc, B:574:0x0b02, B:557:0x0ac0, B:559:0x0ac6, B:542:0x0a84, B:544:0x0a8a, B:527:0x0a48, B:529:0x0a4e, B:201:0x0428, B:680:0x0cfb, B:682:0x0d08, B:684:0x0d14, B:686:0x0d49, B:689:0x0d53, B:694:0x0d66, B:696:0x0d73, B:698:0x0d79, B:700:0x0d81, B:702:0x0d89, B:704:0x0d91, B:706:0x0d99, B:708:0x0dd6, B:711:0x0de0), top: B:1054:0x0057, inners: #0, #3, #6, #11, #12, #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:589:0x0b3e A[Catch: Exception -> 0x14e9, TryCatch #5 {Exception -> 0x14e9, blocks: (B:16:0x0057, B:18:0x0062, B:20:0x0068, B:21:0x006b, B:22:0x006e, B:25:0x007a, B:27:0x0088, B:29:0x0094, B:31:0x009a, B:33:0x00a4, B:35:0x00b9, B:37:0x00c1, B:38:0x00cb, B:40:0x00d3, B:41:0x00dc, B:43:0x00e4, B:44:0x00ed, B:46:0x00f5, B:47:0x00fe, B:49:0x0106, B:50:0x0110, B:52:0x0118, B:53:0x0122, B:55:0x012a, B:56:0x0134, B:58:0x013c, B:59:0x0145, B:61:0x014d, B:62:0x0156, B:64:0x015e, B:65:0x0168, B:67:0x0171, B:68:0x0179, B:70:0x0181, B:71:0x018a, B:73:0x0192, B:74:0x019b, B:76:0x01a3, B:78:0x01ac, B:79:0x01b0, B:80:0x01b5, B:82:0x01bd, B:202:0x042b, B:204:0x0433, B:205:0x0438, B:207:0x0440, B:208:0x0445, B:210:0x044d, B:211:0x0452, B:213:0x045a, B:214:0x0462, B:216:0x046a, B:217:0x0472, B:219:0x047a, B:220:0x0482, B:222:0x048a, B:223:0x0492, B:225:0x049a, B:227:0x04a2, B:228:0x04a6, B:229:0x04a9, B:231:0x04b1, B:233:0x04b9, B:234:0x04bd, B:235:0x04c0, B:237:0x04c8, B:239:0x04d0, B:240:0x04d4, B:241:0x04d7, B:243:0x04df, B:245:0x04e7, B:246:0x04eb, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:252:0x0502, B:253:0x0505, B:255:0x050d, B:256:0x0518, B:258:0x0520, B:260:0x0528, B:261:0x052c, B:262:0x052f, B:264:0x0537, B:266:0x053f, B:267:0x0543, B:268:0x0546, B:270:0x054e, B:272:0x0556, B:273:0x055a, B:274:0x055d, B:276:0x0565, B:277:0x056d, B:279:0x0575, B:280:0x057d, B:282:0x0585, B:283:0x058e, B:285:0x0596, B:286:0x059e, B:288:0x05a6, B:289:0x05af, B:291:0x05b7, B:292:0x05c0, B:294:0x05c8, B:295:0x05d1, B:297:0x05d9, B:299:0x05e1, B:300:0x05e5, B:301:0x05e8, B:303:0x05f0, B:305:0x05f8, B:306:0x05fc, B:307:0x05ff, B:309:0x0607, B:311:0x060f, B:312:0x0613, B:313:0x0616, B:315:0x061e, B:317:0x0626, B:318:0x062a, B:319:0x062d, B:321:0x0635, B:323:0x063d, B:324:0x0641, B:325:0x0644, B:327:0x064c, B:329:0x0654, B:330:0x0658, B:331:0x065b, B:333:0x0663, B:335:0x066b, B:336:0x066f, B:337:0x0672, B:339:0x067a, B:340:0x0682, B:342:0x068a, B:343:0x0692, B:345:0x069a, B:346:0x06a2, B:348:0x06aa, B:349:0x06b2, B:351:0x06ba, B:352:0x06c2, B:354:0x06ca, B:355:0x06d3, B:357:0x06db, B:358:0x06e4, B:360:0x06ec, B:361:0x06f5, B:363:0x06fd, B:364:0x0706, B:366:0x070e, B:367:0x0717, B:369:0x071f, B:370:0x0728, B:372:0x0730, B:373:0x0739, B:375:0x0741, B:376:0x074a, B:378:0x0752, B:379:0x075b, B:381:0x0761, B:382:0x0767, B:384:0x076f, B:385:0x0778, B:387:0x0780, B:388:0x0789, B:390:0x078f, B:391:0x0795, B:393:0x079b, B:394:0x07a1, B:396:0x07a9, B:397:0x07b1, B:399:0x07b7, B:400:0x07bd, B:402:0x07c5, B:403:0x07cd, B:405:0x07d5, B:406:0x07dd, B:408:0x07e5, B:409:0x07ed, B:411:0x07f3, B:412:0x07f9, B:414:0x07ff, B:415:0x0805, B:417:0x080b, B:418:0x0811, B:420:0x0817, B:421:0x081d, B:423:0x0825, B:424:0x082b, B:426:0x0833, B:427:0x0839, B:429:0x0841, B:430:0x0849, B:432:0x0851, B:433:0x0859, B:435:0x0861, B:436:0x0869, B:438:0x0871, B:439:0x0879, B:441:0x0881, B:442:0x0889, B:444:0x0891, B:445:0x0899, B:447:0x08a1, B:448:0x08a9, B:450:0x08b1, B:451:0x08b9, B:453:0x08c1, B:455:0x08d3, B:457:0x08db, B:458:0x08e4, B:460:0x08ec, B:461:0x08f4, B:463:0x08fc, B:464:0x0904, B:466:0x090c, B:467:0x0914, B:469:0x091c, B:470:0x0924, B:472:0x092c, B:473:0x0935, B:475:0x093d, B:476:0x0946, B:478:0x094e, B:479:0x0957, B:481:0x095f, B:482:0x0967, B:484:0x096f, B:485:0x0977, B:487:0x097f, B:488:0x0987, B:490:0x098f, B:491:0x0997, B:494:0x09a8, B:497:0x09b9, B:500:0x09ca, B:503:0x09db, B:506:0x09e5, B:508:0x09f1, B:509:0x09f3, B:512:0x0a04, B:515:0x0a15, B:517:0x0a1d, B:519:0x0a29, B:521:0x0a2f, B:522:0x0a39, B:524:0x0a3c, B:528:0x0a4b, B:530:0x0a51, B:532:0x0a59, B:534:0x0a65, B:536:0x0a6b, B:537:0x0a75, B:539:0x0a78, B:543:0x0a87, B:545:0x0a8d, B:547:0x0a95, B:549:0x0aa1, B:551:0x0aa7, B:552:0x0ab1, B:554:0x0ab4, B:558:0x0ac3, B:560:0x0ac9, B:562:0x0ad1, B:564:0x0add, B:566:0x0ae3, B:567:0x0aed, B:569:0x0af0, B:573:0x0aff, B:575:0x0b05, B:577:0x0b0d, B:579:0x0b19, B:581:0x0b1f, B:582:0x0b29, B:584:0x0b2c, B:588:0x0b3b, B:590:0x0b41, B:592:0x0b49, B:594:0x0b55, B:596:0x0b5b, B:597:0x0b65, B:599:0x0b68, B:603:0x0b77, B:605:0x0b7d, B:607:0x0b85, B:609:0x0b8d, B:611:0x0b93, B:613:0x0ba1, B:617:0x0bc4, B:619:0x0bcc, B:621:0x0bd8, B:622:0x0bde, B:624:0x0be4, B:625:0x0bea, B:627:0x0bf0, B:628:0x0bf6, B:630:0x0bfc, B:631:0x0c02, B:633:0x0c08, B:634:0x0c0e, B:636:0x0c14, B:637:0x0c1a, B:639:0x0c20, B:640:0x0c26, B:642:0x0c2c, B:643:0x0c32, B:645:0x0c3a, B:646:0x0c40, B:648:0x0c48, B:649:0x0c4e, B:651:0x0c56, B:653:0x0c64, B:654:0x0c6d, B:656:0x0c75, B:657:0x0c7e, B:659:0x0c86, B:660:0x0c8f, B:662:0x0c97, B:663:0x0ca0, B:665:0x0ca8, B:666:0x0cb1, B:668:0x0cb9, B:669:0x0cc2, B:671:0x0cca, B:672:0x0cd3, B:674:0x0cdb, B:675:0x0ce3, B:677:0x0ceb, B:678:0x0cf3, B:692:0x0d5e, B:714:0x0deb, B:716:0x0df3, B:717:0x0dfb, B:719:0x0e03, B:720:0x0e0b, B:722:0x0e13, B:723:0x0e1b, B:725:0x0e23, B:726:0x0e2b, B:728:0x0e33, B:729:0x0e3b, B:731:0x0e43, B:732:0x0e4b, B:734:0x0e53, B:735:0x0e5b, B:737:0x0e63, B:738:0x0e6b, B:740:0x0e73, B:741:0x0e7b, B:743:0x0e83, B:744:0x0e8c, B:746:0x0e94, B:747:0x0e9c, B:749:0x0ea4, B:750:0x0eac, B:752:0x0eb4, B:753:0x0ebc, B:755:0x0ec4, B:756:0x0ecc, B:758:0x0ed4, B:759:0x0edc, B:761:0x0ee4, B:762:0x0eec, B:764:0x0ef4, B:765:0x0efc, B:767:0x0f04, B:768:0x0f0c, B:770:0x0f14, B:771:0x0f1d, B:773:0x0f25, B:774:0x0f2d, B:776:0x0f35, B:777:0x0f3d, B:779:0x0f45, B:780:0x0f4e, B:782:0x0f56, B:783:0x0f60, B:785:0x0f68, B:786:0x0f71, B:788:0x0f79, B:789:0x0f83, B:791:0x0f8b, B:792:0x0f95, B:794:0x0f9d, B:795:0x0fa5, B:797:0x0fad, B:798:0x0fb5, B:800:0x0fbd, B:801:0x0fc5, B:803:0x0fcd, B:804:0x0fd5, B:806:0x0fdd, B:807:0x0fe6, B:809:0x0fee, B:810:0x0ff8, B:812:0x1000, B:813:0x1009, B:815:0x1011, B:816:0x101a, B:818:0x1022, B:819:0x102b, B:821:0x1033, B:827:0x1072, B:829:0x107a, B:830:0x1086, B:832:0x108e, B:833:0x1096, B:835:0x109e, B:836:0x10a7, B:838:0x10af, B:839:0x10b9, B:841:0x10c1, B:842:0x10ca, B:844:0x10d2, B:845:0x10da, B:847:0x10e2, B:848:0x10eb, B:850:0x10f3, B:851:0x10fb, B:853:0x1103, B:854:0x110d, B:856:0x1115, B:857:0x111e, B:859:0x1126, B:860:0x112f, B:862:0x1137, B:863:0x1145, B:865:0x114d, B:866:0x115b, B:868:0x1163, B:869:0x116c, B:871:0x1174, B:872:0x117c, B:874:0x1184, B:875:0x118c, B:877:0x1194, B:878:0x119c, B:880:0x11a4, B:881:0x11ac, B:883:0x11b4, B:884:0x11bd, B:886:0x11c5, B:887:0x11ce, B:889:0x11d8, B:890:0x11e0, B:892:0x11e8, B:893:0x11f2, B:895:0x11fa, B:896:0x1203, B:898:0x120b, B:899:0x1214, B:901:0x121c, B:902:0x1227, B:904:0x122f, B:905:0x1237, B:907:0x123f, B:908:0x1247, B:910:0x124f, B:911:0x1257, B:913:0x125f, B:914:0x1267, B:916:0x126f, B:917:0x1277, B:919:0x127f, B:921:0x128b, B:923:0x1293, B:924:0x12a7, B:926:0x12af, B:927:0x12b7, B:929:0x12bf, B:930:0x12c7, B:932:0x12cf, B:933:0x12d7, B:935:0x12df, B:936:0x12e7, B:938:0x12ef, B:939:0x12f7, B:941:0x12ff, B:942:0x1307, B:944:0x130f, B:945:0x1317, B:947:0x131f, B:948:0x1327, B:950:0x132f, B:951:0x1338, B:953:0x1340, B:954:0x1348, B:956:0x1350, B:957:0x1358, B:959:0x1360, B:960:0x1368, B:962:0x1370, B:963:0x137e, B:965:0x1386, B:966:0x138f, B:968:0x1397, B:969:0x13a1, B:971:0x13a9, B:972:0x13b3, B:974:0x13bb, B:975:0x13c3, B:977:0x13cb, B:978:0x13d3, B:980:0x13db, B:981:0x13e3, B:983:0x13eb, B:984:0x13f3, B:986:0x13fb, B:987:0x1403, B:989:0x140b, B:990:0x1413, B:992:0x141b, B:993:0x1423, B:995:0x142b, B:996:0x1433, B:998:0x143b, B:999:0x1443, B:1001:0x144b, B:1002:0x1453, B:1004:0x145b, B:1005:0x1463, B:1007:0x146b, B:1008:0x1473, B:1010:0x147b, B:1011:0x1483, B:1013:0x148b, B:1014:0x1493, B:1016:0x149b, B:1017:0x14a4, B:1019:0x14ac, B:1020:0x14b7, B:1022:0x14bf, B:1023:0x14c8, B:1025:0x14d0, B:1026:0x14d8, B:1028:0x14e0, B:713:0x0de8, B:691:0x0d5b, B:602:0x0b74, B:604:0x0b7a, B:587:0x0b38, B:589:0x0b3e, B:572:0x0afc, B:574:0x0b02, B:557:0x0ac0, B:559:0x0ac6, B:542:0x0a84, B:544:0x0a8a, B:527:0x0a48, B:529:0x0a4e, B:201:0x0428, B:680:0x0cfb, B:682:0x0d08, B:684:0x0d14, B:686:0x0d49, B:689:0x0d53, B:694:0x0d66, B:696:0x0d73, B:698:0x0d79, B:700:0x0d81, B:702:0x0d89, B:704:0x0d91, B:706:0x0d99, B:708:0x0dd6, B:711:0x0de0), top: B:1054:0x0057, inners: #0, #3, #6, #11, #12, #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:604:0x0b7a A[Catch: Exception -> 0x14e9, TryCatch #5 {Exception -> 0x14e9, blocks: (B:16:0x0057, B:18:0x0062, B:20:0x0068, B:21:0x006b, B:22:0x006e, B:25:0x007a, B:27:0x0088, B:29:0x0094, B:31:0x009a, B:33:0x00a4, B:35:0x00b9, B:37:0x00c1, B:38:0x00cb, B:40:0x00d3, B:41:0x00dc, B:43:0x00e4, B:44:0x00ed, B:46:0x00f5, B:47:0x00fe, B:49:0x0106, B:50:0x0110, B:52:0x0118, B:53:0x0122, B:55:0x012a, B:56:0x0134, B:58:0x013c, B:59:0x0145, B:61:0x014d, B:62:0x0156, B:64:0x015e, B:65:0x0168, B:67:0x0171, B:68:0x0179, B:70:0x0181, B:71:0x018a, B:73:0x0192, B:74:0x019b, B:76:0x01a3, B:78:0x01ac, B:79:0x01b0, B:80:0x01b5, B:82:0x01bd, B:202:0x042b, B:204:0x0433, B:205:0x0438, B:207:0x0440, B:208:0x0445, B:210:0x044d, B:211:0x0452, B:213:0x045a, B:214:0x0462, B:216:0x046a, B:217:0x0472, B:219:0x047a, B:220:0x0482, B:222:0x048a, B:223:0x0492, B:225:0x049a, B:227:0x04a2, B:228:0x04a6, B:229:0x04a9, B:231:0x04b1, B:233:0x04b9, B:234:0x04bd, B:235:0x04c0, B:237:0x04c8, B:239:0x04d0, B:240:0x04d4, B:241:0x04d7, B:243:0x04df, B:245:0x04e7, B:246:0x04eb, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:252:0x0502, B:253:0x0505, B:255:0x050d, B:256:0x0518, B:258:0x0520, B:260:0x0528, B:261:0x052c, B:262:0x052f, B:264:0x0537, B:266:0x053f, B:267:0x0543, B:268:0x0546, B:270:0x054e, B:272:0x0556, B:273:0x055a, B:274:0x055d, B:276:0x0565, B:277:0x056d, B:279:0x0575, B:280:0x057d, B:282:0x0585, B:283:0x058e, B:285:0x0596, B:286:0x059e, B:288:0x05a6, B:289:0x05af, B:291:0x05b7, B:292:0x05c0, B:294:0x05c8, B:295:0x05d1, B:297:0x05d9, B:299:0x05e1, B:300:0x05e5, B:301:0x05e8, B:303:0x05f0, B:305:0x05f8, B:306:0x05fc, B:307:0x05ff, B:309:0x0607, B:311:0x060f, B:312:0x0613, B:313:0x0616, B:315:0x061e, B:317:0x0626, B:318:0x062a, B:319:0x062d, B:321:0x0635, B:323:0x063d, B:324:0x0641, B:325:0x0644, B:327:0x064c, B:329:0x0654, B:330:0x0658, B:331:0x065b, B:333:0x0663, B:335:0x066b, B:336:0x066f, B:337:0x0672, B:339:0x067a, B:340:0x0682, B:342:0x068a, B:343:0x0692, B:345:0x069a, B:346:0x06a2, B:348:0x06aa, B:349:0x06b2, B:351:0x06ba, B:352:0x06c2, B:354:0x06ca, B:355:0x06d3, B:357:0x06db, B:358:0x06e4, B:360:0x06ec, B:361:0x06f5, B:363:0x06fd, B:364:0x0706, B:366:0x070e, B:367:0x0717, B:369:0x071f, B:370:0x0728, B:372:0x0730, B:373:0x0739, B:375:0x0741, B:376:0x074a, B:378:0x0752, B:379:0x075b, B:381:0x0761, B:382:0x0767, B:384:0x076f, B:385:0x0778, B:387:0x0780, B:388:0x0789, B:390:0x078f, B:391:0x0795, B:393:0x079b, B:394:0x07a1, B:396:0x07a9, B:397:0x07b1, B:399:0x07b7, B:400:0x07bd, B:402:0x07c5, B:403:0x07cd, B:405:0x07d5, B:406:0x07dd, B:408:0x07e5, B:409:0x07ed, B:411:0x07f3, B:412:0x07f9, B:414:0x07ff, B:415:0x0805, B:417:0x080b, B:418:0x0811, B:420:0x0817, B:421:0x081d, B:423:0x0825, B:424:0x082b, B:426:0x0833, B:427:0x0839, B:429:0x0841, B:430:0x0849, B:432:0x0851, B:433:0x0859, B:435:0x0861, B:436:0x0869, B:438:0x0871, B:439:0x0879, B:441:0x0881, B:442:0x0889, B:444:0x0891, B:445:0x0899, B:447:0x08a1, B:448:0x08a9, B:450:0x08b1, B:451:0x08b9, B:453:0x08c1, B:455:0x08d3, B:457:0x08db, B:458:0x08e4, B:460:0x08ec, B:461:0x08f4, B:463:0x08fc, B:464:0x0904, B:466:0x090c, B:467:0x0914, B:469:0x091c, B:470:0x0924, B:472:0x092c, B:473:0x0935, B:475:0x093d, B:476:0x0946, B:478:0x094e, B:479:0x0957, B:481:0x095f, B:482:0x0967, B:484:0x096f, B:485:0x0977, B:487:0x097f, B:488:0x0987, B:490:0x098f, B:491:0x0997, B:494:0x09a8, B:497:0x09b9, B:500:0x09ca, B:503:0x09db, B:506:0x09e5, B:508:0x09f1, B:509:0x09f3, B:512:0x0a04, B:515:0x0a15, B:517:0x0a1d, B:519:0x0a29, B:521:0x0a2f, B:522:0x0a39, B:524:0x0a3c, B:528:0x0a4b, B:530:0x0a51, B:532:0x0a59, B:534:0x0a65, B:536:0x0a6b, B:537:0x0a75, B:539:0x0a78, B:543:0x0a87, B:545:0x0a8d, B:547:0x0a95, B:549:0x0aa1, B:551:0x0aa7, B:552:0x0ab1, B:554:0x0ab4, B:558:0x0ac3, B:560:0x0ac9, B:562:0x0ad1, B:564:0x0add, B:566:0x0ae3, B:567:0x0aed, B:569:0x0af0, B:573:0x0aff, B:575:0x0b05, B:577:0x0b0d, B:579:0x0b19, B:581:0x0b1f, B:582:0x0b29, B:584:0x0b2c, B:588:0x0b3b, B:590:0x0b41, B:592:0x0b49, B:594:0x0b55, B:596:0x0b5b, B:597:0x0b65, B:599:0x0b68, B:603:0x0b77, B:605:0x0b7d, B:607:0x0b85, B:609:0x0b8d, B:611:0x0b93, B:613:0x0ba1, B:617:0x0bc4, B:619:0x0bcc, B:621:0x0bd8, B:622:0x0bde, B:624:0x0be4, B:625:0x0bea, B:627:0x0bf0, B:628:0x0bf6, B:630:0x0bfc, B:631:0x0c02, B:633:0x0c08, B:634:0x0c0e, B:636:0x0c14, B:637:0x0c1a, B:639:0x0c20, B:640:0x0c26, B:642:0x0c2c, B:643:0x0c32, B:645:0x0c3a, B:646:0x0c40, B:648:0x0c48, B:649:0x0c4e, B:651:0x0c56, B:653:0x0c64, B:654:0x0c6d, B:656:0x0c75, B:657:0x0c7e, B:659:0x0c86, B:660:0x0c8f, B:662:0x0c97, B:663:0x0ca0, B:665:0x0ca8, B:666:0x0cb1, B:668:0x0cb9, B:669:0x0cc2, B:671:0x0cca, B:672:0x0cd3, B:674:0x0cdb, B:675:0x0ce3, B:677:0x0ceb, B:678:0x0cf3, B:692:0x0d5e, B:714:0x0deb, B:716:0x0df3, B:717:0x0dfb, B:719:0x0e03, B:720:0x0e0b, B:722:0x0e13, B:723:0x0e1b, B:725:0x0e23, B:726:0x0e2b, B:728:0x0e33, B:729:0x0e3b, B:731:0x0e43, B:732:0x0e4b, B:734:0x0e53, B:735:0x0e5b, B:737:0x0e63, B:738:0x0e6b, B:740:0x0e73, B:741:0x0e7b, B:743:0x0e83, B:744:0x0e8c, B:746:0x0e94, B:747:0x0e9c, B:749:0x0ea4, B:750:0x0eac, B:752:0x0eb4, B:753:0x0ebc, B:755:0x0ec4, B:756:0x0ecc, B:758:0x0ed4, B:759:0x0edc, B:761:0x0ee4, B:762:0x0eec, B:764:0x0ef4, B:765:0x0efc, B:767:0x0f04, B:768:0x0f0c, B:770:0x0f14, B:771:0x0f1d, B:773:0x0f25, B:774:0x0f2d, B:776:0x0f35, B:777:0x0f3d, B:779:0x0f45, B:780:0x0f4e, B:782:0x0f56, B:783:0x0f60, B:785:0x0f68, B:786:0x0f71, B:788:0x0f79, B:789:0x0f83, B:791:0x0f8b, B:792:0x0f95, B:794:0x0f9d, B:795:0x0fa5, B:797:0x0fad, B:798:0x0fb5, B:800:0x0fbd, B:801:0x0fc5, B:803:0x0fcd, B:804:0x0fd5, B:806:0x0fdd, B:807:0x0fe6, B:809:0x0fee, B:810:0x0ff8, B:812:0x1000, B:813:0x1009, B:815:0x1011, B:816:0x101a, B:818:0x1022, B:819:0x102b, B:821:0x1033, B:827:0x1072, B:829:0x107a, B:830:0x1086, B:832:0x108e, B:833:0x1096, B:835:0x109e, B:836:0x10a7, B:838:0x10af, B:839:0x10b9, B:841:0x10c1, B:842:0x10ca, B:844:0x10d2, B:845:0x10da, B:847:0x10e2, B:848:0x10eb, B:850:0x10f3, B:851:0x10fb, B:853:0x1103, B:854:0x110d, B:856:0x1115, B:857:0x111e, B:859:0x1126, B:860:0x112f, B:862:0x1137, B:863:0x1145, B:865:0x114d, B:866:0x115b, B:868:0x1163, B:869:0x116c, B:871:0x1174, B:872:0x117c, B:874:0x1184, B:875:0x118c, B:877:0x1194, B:878:0x119c, B:880:0x11a4, B:881:0x11ac, B:883:0x11b4, B:884:0x11bd, B:886:0x11c5, B:887:0x11ce, B:889:0x11d8, B:890:0x11e0, B:892:0x11e8, B:893:0x11f2, B:895:0x11fa, B:896:0x1203, B:898:0x120b, B:899:0x1214, B:901:0x121c, B:902:0x1227, B:904:0x122f, B:905:0x1237, B:907:0x123f, B:908:0x1247, B:910:0x124f, B:911:0x1257, B:913:0x125f, B:914:0x1267, B:916:0x126f, B:917:0x1277, B:919:0x127f, B:921:0x128b, B:923:0x1293, B:924:0x12a7, B:926:0x12af, B:927:0x12b7, B:929:0x12bf, B:930:0x12c7, B:932:0x12cf, B:933:0x12d7, B:935:0x12df, B:936:0x12e7, B:938:0x12ef, B:939:0x12f7, B:941:0x12ff, B:942:0x1307, B:944:0x130f, B:945:0x1317, B:947:0x131f, B:948:0x1327, B:950:0x132f, B:951:0x1338, B:953:0x1340, B:954:0x1348, B:956:0x1350, B:957:0x1358, B:959:0x1360, B:960:0x1368, B:962:0x1370, B:963:0x137e, B:965:0x1386, B:966:0x138f, B:968:0x1397, B:969:0x13a1, B:971:0x13a9, B:972:0x13b3, B:974:0x13bb, B:975:0x13c3, B:977:0x13cb, B:978:0x13d3, B:980:0x13db, B:981:0x13e3, B:983:0x13eb, B:984:0x13f3, B:986:0x13fb, B:987:0x1403, B:989:0x140b, B:990:0x1413, B:992:0x141b, B:993:0x1423, B:995:0x142b, B:996:0x1433, B:998:0x143b, B:999:0x1443, B:1001:0x144b, B:1002:0x1453, B:1004:0x145b, B:1005:0x1463, B:1007:0x146b, B:1008:0x1473, B:1010:0x147b, B:1011:0x1483, B:1013:0x148b, B:1014:0x1493, B:1016:0x149b, B:1017:0x14a4, B:1019:0x14ac, B:1020:0x14b7, B:1022:0x14bf, B:1023:0x14c8, B:1025:0x14d0, B:1026:0x14d8, B:1028:0x14e0, B:713:0x0de8, B:691:0x0d5b, B:602:0x0b74, B:604:0x0b7a, B:587:0x0b38, B:589:0x0b3e, B:572:0x0afc, B:574:0x0b02, B:557:0x0ac0, B:559:0x0ac6, B:542:0x0a84, B:544:0x0a8a, B:527:0x0a48, B:529:0x0a4e, B:201:0x0428, B:680:0x0cfb, B:682:0x0d08, B:684:0x0d14, B:686:0x0d49, B:689:0x0d53, B:694:0x0d66, B:696:0x0d73, B:698:0x0d79, B:700:0x0d81, B:702:0x0d89, B:704:0x0d91, B:706:0x0d99, B:708:0x0dd6, B:711:0x0de0), top: B:1054:0x0057, inners: #0, #3, #6, #11, #12, #13, #14, #16 }] */
    public void b(boolean z6) {
        String str;
        int i6;
        String str2;
        String string;
        String string2;
        String[] strArrSplit;
        String strA = u.a().a("vdrconfig_gz", "");
        if (TextUtils.isEmpty(strA)) {
            str = "vdt";
        } else {
            try {
                byte[] bArrB = com.baidu.location.e.i.b(Base64.decode(strA, 0));
                if (bArrB != null) {
                    str = "vdt";
                    try {
                        strA = new String(bArrB, "UTF-8");
                    } catch (Exception unused) {
                        strA = null;
                    }
                } else {
                    str = "vdt";
                }
            } catch (Exception unused2) {
                str = "vdt";
            }
        }
        if (strA == null || strA.length() <= 1) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strA);
            if (jSONObject.has("ison")) {
                if (jSONObject.getInt("ison") > 0) {
                    this.f11269s = true;
                } else {
                    this.f11269s = false;
                }
            }
            if (jSONObject.has("hysV2")) {
                this.f11291v3 = jSONObject.optInt("hysV2", 1);
                if (jSONObject.has("hdyfms")) {
                    String strOptString = jSONObject.optString("hdyfms");
                    if ("".equals(strOptString) || !strOptString.contains("|")) {
                        i6 = 1;
                    } else {
                        String[] strArrSplit2 = strOptString.split("\\|");
                        i6 = 1;
                        if (strArrSplit2.length >= 2) {
                            this.f11297w3 = Integer.parseInt(strArrSplit2[0]);
                            this.f11303x3 = Integer.parseInt(strArrSplit2[1]);
                        }
                    }
                } else {
                    i6 = 1;
                }
            } else {
                i6 = 1;
            }
            if (jSONObject.has("hdynwot")) {
                this.f11309y3 = jSONObject.optInt("hdynwot", 2000);
            }
            if (jSONObject.has("hyp")) {
                this.f11285u3 = jSONObject.optString("hyp", null);
            }
            if (jSONObject.has("navilane")) {
                this.f11261q3 = jSONObject.optInt("navilane", 0);
            }
            if (jSONObject.has("navilane_dr")) {
                this.f11267r3 = jSONObject.optInt("navilane_dr", 0);
            }
            if (jSONObject.has("navilane_uat")) {
                this.f11279t3 = jSONObject.optInt("navilane_uat", 15);
            }
            if (jSONObject.has("navilane_dr_para")) {
                this.f11273s3 = jSONObject.optInt("navilane_dr_para", 500);
            }
            if (jSONObject.has("bmsrco")) {
                this.C2 = jSONObject.optInt("bmsrco", i6);
            }
            if (jSONObject.has("bhyco")) {
                this.D2 = jSONObject.optInt("bhyco", 1);
            }
            if (jSONObject.has("rcapso")) {
                this.E2 = jSONObject.optInt("rcapso", 1);
            }
            if (jSONObject.has("rcpgn")) {
                this.Z2 = jSONObject.optInt("rcpgn", 15);
            }
            if (jSONObject.has("rcjlgt")) {
                this.f11178a3 = jSONObject.optInt("rcjlgt", 3);
            }
            if (jSONObject.has("lelogo")) {
                this.f11268r4 = jSONObject.optInt("lelogo", 1);
            }
            if (jSONObject.has("hdlrc")) {
                this.I = jSONObject.optInt("hdlrc", 2);
            }
            if (jSONObject.has("splprs")) {
                int iOptInt = jSONObject.optInt("splprs", -1);
                if (iOptInt < 0) {
                    this.A3 = 0;
                } else {
                    this.A3 = 1;
                    this.B3 = iOptInt;
                }
            }
            if (jSONObject.has("cbds")) {
                this.C3 = jSONObject.optInt("cbds");
            }
            try {
                if (jSONObject.has("hploc")) {
                    String string3 = jSONObject.getString("hploc");
                    if (!TextUtils.isEmpty(string3) && string3.contains("|") && (strArrSplit = string3.split("\\|")) != null && strArrSplit.length >= 2) {
                        if (strArrSplit[0].equals("RMS")) {
                            this.Y1 = true;
                        } else if (strArrSplit[0].equals("BMS")) {
                            this.f11177a2 = true;
                        } else if (strArrSplit[0].equals("HMS")) {
                            this.U1 = true;
                        } else if (strArrSplit[0].equals("HPMS")) {
                            this.f11182b2 = true;
                        } else if (strArrSplit[0].equals("HMS,BMS")) {
                            this.V1 = true;
                        }
                        if (this.Y1 || this.f11177a2 || this.U1 || this.f11182b2 || this.V1) {
                            if (strArrSplit[1].equals("ALL")) {
                                this.f11232l2 = 1;
                            } else if (strArrSplit[1].equals("NAVI")) {
                                this.f11232l2 = 2;
                            }
                        }
                        this.X1 = string3 + "," + this.Y1 + "," + this.f11182b2 + "," + this.U1 + "," + this.f11177a2 + "," + this.V1 + "," + this.f11232l2;
                    }
                }
                if (jSONObject.has("hplocst")) {
                    this.W1 = jSONObject.optInt("hplocst", 3);
                }
                if (jSONObject.has("hdlnp")) {
                    this.D3 = jSONObject.optInt("hdlnp", 1);
                }
                if (jSONObject.has("hdlnpt")) {
                    this.E3 = jSONObject.optInt("hdlnpt", 1500);
                }
                if (jSONObject.has("hdldngt")) {
                    this.F3 = jSONObject.optInt("hdldngt", 1800000);
                }
                if (jSONObject.has("viaduct") && (string2 = jSONObject.getString("viaduct")) != null && "RY".equals(string2)) {
                    this.Z1 = true;
                }
            } catch (Exception unused3) {
            }
            try {
                if (jSONObject.has("cfms")) {
                    jSONObject.getJSONArray("cfms");
                }
            } catch (Exception unused4) {
            }
            try {
                if (jSONObject.has("traf_ctrl_value")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("traf_ctrl_value");
                    if (jSONObjectOptJSONObject.has("subway_switch")) {
                        this.f11187c2 = jSONObjectOptJSONObject.optInt("subway_switch");
                    }
                    if (jSONObjectOptJSONObject.has("subway_paramter")) {
                        this.f11192d2 = jSONObjectOptJSONObject.optString("subway_paramter");
                    }
                    if (jSONObjectOptJSONObject.has("sub_col_prob")) {
                        str2 = "\\|";
                        try {
                            this.f11197e2 = jSONObjectOptJSONObject.optDouble("sub_col_prob");
                            if (new Random().nextDouble() > this.f11197e2) {
                                this.f11202f2 = true;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            e.printStackTrace();
                        }
                    } else {
                        str2 = "\\|";
                    }
                    if (jSONObjectOptJSONObject.has("sub_col_onland")) {
                        this.f11222j2 = jSONObjectOptJSONObject.optInt("sub_col_onland");
                    }
                    if (jSONObjectOptJSONObject.has("press_col_switch")) {
                        this.f11207g2 = jSONObjectOptJSONObject.optInt("press_col_switch");
                    }
                    if (jSONObjectOptJSONObject.has("press_col_prob")) {
                        this.f11212h2 = jSONObjectOptJSONObject.optDouble("press_col_prob");
                        if (new Random().nextDouble() > this.f11212h2) {
                            this.f11217i2 = true;
                        } else {
                            this.f11217i2 = false;
                        }
                    }
                    if (jSONObjectOptJSONObject.has("traffic_switch")) {
                        this.f11272s2 = jSONObjectOptJSONObject.optInt("traffic_switch");
                    }
                    if (jSONObjectOptJSONObject.has("traffic_paramter")) {
                        this.f11278t2 = jSONObjectOptJSONObject.optString("traffic_paramter");
                    }
                    if (jSONObjectOptJSONObject.has("gps_checker_switch_android")) {
                        this.f11284u2 = jSONObjectOptJSONObject.optInt("gps_checker_switch_android");
                    }
                    if (jSONObjectOptJSONObject.has("gps_checker_params_android")) {
                        this.f11290v2 = jSONObjectOptJSONObject.optString("gps_checker_params_android");
                    }
                    if (jSONObjectOptJSONObject.has("model")) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("model");
                        int i7 = 0;
                        while (i7 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i7);
                            JSONArray jSONArray = jSONArrayOptJSONArray;
                            if (jSONObjectOptJSONObject2.has("name")) {
                                jSONObjectOptJSONObject2.optString("name");
                            }
                            i7++;
                            jSONArrayOptJSONArray = jSONArray;
                        }
                    }
                } else {
                    str2 = "\\|";
                }
            } catch (Exception e8) {
                e = e8;
                str2 = "\\|";
            }
            if (jSONObject.has("rpmp_indoor_model")) {
                jSONObject.optString("rpmp_indoor_model");
            }
            if (jSONObject.has("rpmp_indoor_md5")) {
                jSONObject.optString("rpmp_indoor_md5");
            }
            if (jSONObject.has("rpmp_indoor_ver")) {
                jSONObject.optString("rpmp_indoor_ver");
            }
            if (jSONObject.has("rpmp_indoor_switch")) {
                this.F2 = jSONObject.optInt("rpmp_indoor_switch");
            }
            if (jSONObject.has("ipbos")) {
                this.K2 = jSONObject.optInt("ipbos");
            }
            if (jSONObject.has("cell_scan_ver")) {
                this.f11227k2 = jSONObject.optInt("cell_scan_ver");
            }
            if (jSONObject.has("tvurnd")) {
                this.P2 = jSONObject.optInt("tvurnd");
            }
            if (jSONObject.has("vo_t")) {
                if (jSONObject.getInt("vo_t") > 0) {
                    this.f11287v = true;
                } else {
                    this.f11287v = false;
                }
            }
            if (jSONObject.has("vo_ep")) {
                if (jSONObject.getInt("vo_ep") > 0) {
                    this.f11305y = true;
                } else {
                    this.f11305y = false;
                }
            }
            if (jSONObject.has("vo_sl")) {
                if (jSONObject.getInt("vo_sl") > 0) {
                    this.f11281u = true;
                } else {
                    this.f11281u = false;
                }
            }
            if (jSONObject.has("nvso")) {
                if (jSONObject.getInt("nvso") > 0) {
                    this.f11299x = true;
                } else {
                    this.f11299x = false;
                }
            }
            if (jSONObject.has("vo_d")) {
                if (jSONObject.getInt("vo_d") > 0) {
                    this.f11293w = true;
                } else {
                    this.f11293w = false;
                }
            }
            if (jSONObject.has("grrct")) {
                this.R1 = jSONObject.optInt("grrct", 72);
            }
            if (jSONObject.has("vnrlon")) {
                if (jSONObject.getInt("vnrlon") > 0) {
                    this.f11200f0 = true;
                } else {
                    this.f11200f0 = false;
                }
            }
            if (jSONObject.has("vlogon")) {
                if (jSONObject.getInt("vlogon") > 0) {
                    this.f11205g0 = true;
                } else {
                    this.f11205g0 = false;
                }
            }
            if (jSONObject.has("vrtlog")) {
                if (jSONObject.getInt("vrtlog") > 0) {
                    this.G1 = true;
                } else {
                    this.G1 = false;
                }
            }
            if (jSONObject.has("tbs")) {
                this.H1 = jSONObject.getInt("tbs");
            }
            if (jSONObject.has("rls")) {
                this.O1 = jSONObject.getInt("rls");
            }
            if (jSONObject.has("sdth")) {
                this.I1 = (float) jSONObject.getDouble("sdth");
            }
            if (jSONObject.has("couth")) {
                this.J1 = jSONObject.getInt("couth");
            }
            if (jSONObject.has("accth")) {
                this.K1 = (float) jSONObject.getDouble("accth");
            }
            if (jSONObject.has("lenth")) {
                this.L1 = (float) jSONObject.getDouble("lenth");
            }
            if (jSONObject.has("seth")) {
                this.M1 = (float) jSONObject.getDouble("seth");
            }
            if (jSONObject.has("vcso")) {
                if (jSONObject.getInt("vcso") > 0) {
                    this.f11210h0 = true;
                } else {
                    this.f11210h0 = false;
                }
            }
            if (jSONObject.has("laeso")) {
                if (jSONObject.getInt("laeso") > 0) {
                    this.f11235m0 = true;
                } else {
                    this.f11235m0 = false;
                }
            }
            if (jSONObject.has("vdro")) {
                if (jSONObject.getInt("vdro") > 0) {
                    this.f11215i0 = true;
                } else {
                    this.f11215i0 = false;
                }
            }
            if (jSONObject.has("snco")) {
                if (jSONObject.getInt("snco") > 0) {
                    this.f11220j0 = true;
                } else {
                    this.f11220j0 = false;
                }
            }
            if (jSONObject.has("vnmlo")) {
                if (jSONObject.getInt("vnmlo") > 0) {
                    this.f11230l0 = true;
                } else {
                    this.f11230l0 = false;
                }
            }
            if (jSONObject.has("vtcrf")) {
                if (jSONObject.getInt("vtcrf") > 0) {
                    this.N1 = true;
                } else {
                    this.N1 = false;
                }
            }
            if (jSONObject.has("vnsl")) {
                if (jSONObject.getInt("vnsl") > 0) {
                    this.K0 = true;
                } else {
                    this.K0 = false;
                }
            }
            if (jSONObject.has("vt_max_drift")) {
                this.f11311z = jSONObject.getInt("vt_max_drift");
            }
            if (jSONObject.has("wnsgrs")) {
                this.F1 = jSONObject.getInt("wnsgrs");
            }
            if (jSONObject.has("snct")) {
                this.f11225k0 = jSONObject.getInt("snct");
            }
            if (jSONObject.has("vd_cross")) {
                this.A = jSONObject.getInt("vd_cross");
            }
            if (jSONObject.has("vpan")) {
                this.f11195e0 = jSONObject.getInt("vpan");
            }
            if (jSONObject.has("yw")) {
                this.B0 = (float) jSONObject.getDouble("yw");
            }
            if (jSONObject.has("yd1")) {
                this.C0 = (float) jSONObject.getDouble("yd1");
            }
            if (jSONObject.has("yd2")) {
                this.D0 = (float) jSONObject.getDouble("yd2");
            }
            if (jSONObject.has("yd3")) {
                this.E0 = (float) jSONObject.getDouble("yd3");
            }
            if (jSONObject.has("yd4")) {
                this.F0 = (float) jSONObject.getDouble("yd4");
            }
            if (jSONObject.has("yd5")) {
                this.G0 = (float) jSONObject.getDouble("yd5");
            }
            if (jSONObject.has("yd6")) {
                this.H0 = (float) jSONObject.getDouble("yd6");
            }
            if (jSONObject.has("yd7")) {
                this.I0 = (float) jSONObject.getDouble("yd7");
            }
            if (jSONObject.has("yd8")) {
                this.J0 = (float) jSONObject.getDouble("yd8");
            }
            if (jSONObject.has("vt")) {
                this.B = jSONObject.getInt("vt");
            }
            if (jSONObject.has("vwnp")) {
                this.S = (float) jSONObject.getDouble("vwnp");
            }
            if (jSONObject.has("vtpct")) {
                this.T = (float) jSONObject.getDouble("vtpct");
            }
            if (jSONObject.has("vr")) {
                this.C = jSONObject.getInt("vr");
            }
            if (jSONObject.has("vl")) {
                this.D = jSONObject.getInt("vl");
            }
            if (jSONObject.has("vg")) {
                this.E = jSONObject.getInt("vg");
            }
            if (jSONObject.has("vds")) {
                this.J = jSONObject.getInt("vds");
            }
            if (jSONObject.has("vnt1")) {
                this.f11312z0 = jSONObject.getInt("vnt1");
            }
            if (jSONObject.has("vnt2")) {
                this.A0 = jSONObject.getInt("vnt2");
            }
            if (jSONObject.has("vndis")) {
                this.f11306y0 = jSONObject.getInt("vndis");
            }
            if (jSONObject.has("vir")) {
                this.K = jSONObject.getInt("vir");
            }
            if (jSONObject.has("vzo")) {
                this.L = jSONObject.getInt("vzo");
            }
            if (jSONObject.has("vte")) {
                this.M = jSONObject.getInt("vte");
            }
            if (jSONObject.has("vgs")) {
                this.N = jSONObject.getInt("vgs");
            }
            String str3 = str;
            if (jSONObject.has(str3)) {
                this.O = jSONObject.getInt(str3);
            }
            if (jSONObject.has("voc")) {
                this.P = jSONObject.getInt("voc");
            }
            if (jSONObject.has("gdco")) {
                this.f11206g1 = jSONObject.getInt("gdco");
            }
            if (jSONObject.has("sopt")) {
                this.f11211h1 = jSONObject.getInt("sopt");
            }
            if (jSONObject.has("vsd")) {
                this.R = jSONObject.getInt("vsd");
            }
            if (jSONObject.has("vtast")) {
                this.f11216i1 = jSONObject.getInt("vtast");
            }
            if (jSONObject.has("otd")) {
                this.f11221j1 = jSONObject.getInt("otd");
            }
            if (jSONObject.has("atrf")) {
                this.f11226k1 = jSONObject.getInt("atrf");
            }
            if (jSONObject.has("mdin")) {
                this.f11231l1 = jSONObject.getInt("mdin");
            }
            if (jSONObject.has("dmd")) {
                this.f11236m1 = jSONObject.getInt("dmd");
            }
            if (jSONObject.has("tunnel_vl")) {
                this.f11301x1 = (float) jSONObject.getDouble("tunnel_vl");
            }
            if (jSONObject.has("vtarm")) {
                this.f11295w1 = (float) jSONObject.getDouble("vtarm");
            }
            if (jSONObject.has("pms")) {
                this.f11241n1 = jSONObject.getInt("pms");
            }
            if (jSONObject.has("ipblo")) {
                this.f11259q1 = jSONObject.getInt("ipblo");
            }
            if (jSONObject.has("ipbwn")) {
                this.f11265r1 = jSONObject.getInt("ipbwn");
            }
            if (jSONObject.has("ipbdalp")) {
                this.f11289v1 = jSONObject.getInt("ipbdalp");
            }
            if (jSONObject.has("ipbalp")) {
                this.f11271s1 = (float) jSONObject.getDouble("ipbalp");
            }
            if (jSONObject.has("ipbmt")) {
                this.f11277t1 = (float) jSONObject.getDouble("ipbmt");
            }
            if (jSONObject.has("ipbmth")) {
                this.f11283u1 = (float) jSONObject.getDouble("ipbmth");
            }
            if (jSONObject.has("ews")) {
                this.E1 = jSONObject.getInt("ews");
            }
            if (jSONObject.has("mds")) {
                this.f11247o1 = jSONObject.getInt("mds");
            }
            if (jSONObject.has("nps")) {
                this.f11253p1 = jSONObject.getInt("nps");
            }
            if (jSONObject.has("raws")) {
                this.P1 = jSONObject.getInt("raws");
            }
            if (jSONObject.has("rawp")) {
                try {
                    this.Q1 = (float) jSONObject.optDouble("rawp");
                } catch (Exception unused5) {
                }
            }
            if (jSONObject.has("tspp")) {
                try {
                    this.f11260q2 = jSONObject.optInt("tspp", 0);
                } catch (Exception unused6) {
                }
            }
            if (jSONObject.has("ircbms")) {
                try {
                    this.f11266r2 = jSONObject.optInt("ircbms", 0);
                } catch (Exception unused7) {
                }
            }
            if (jSONObject.has("dbds")) {
                try {
                    this.f11237m2 = jSONObject.optInt("dbds", -1);
                } catch (Exception unused8) {
                }
            }
            if (jSONObject.has("spic")) {
                String strOptString2 = jSONObject.optString("spic", this.f11314z2);
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.f11314z2 = strOptString2;
                }
            }
            if (jSONObject.has("total_spic")) {
                try {
                    this.A2 = jSONObject.optInt("total_spic", 0);
                } catch (Exception unused9) {
                }
            }
            if (jSONObject.has("total_spic_2")) {
                try {
                    this.B2 = jSONObject.optInt("total_spic_2", 0);
                } catch (Exception unused10) {
                }
            }
            if (jSONObject.has("cfgs_params_mode0_new")) {
                String string4 = jSONObject.getString("cfgs_params_mode0_new");
                if (TextUtils.isEmpty(string4) || !string4.contains("|")) {
                    d();
                } else {
                    String[] strArrSplit3 = string4.split(str2);
                    this.f11307y1 = new float[strArrSplit3.length];
                    for (int i8 = 0; i8 < strArrSplit3.length; i8++) {
                        try {
                            this.f11307y1[i8] = Float.parseFloat(strArrSplit3[i8]);
                        } catch (NumberFormatException e9) {
                            e9.printStackTrace();
                        }
                    }
                }
            } else {
                d();
            }
            if (jSONObject.has("cfgs_params_mode1")) {
                String string5 = jSONObject.getString("cfgs_params_mode1");
                if (TextUtils.isEmpty(string5) || !string5.contains("|")) {
                    e();
                } else {
                    String[] strArrSplit4 = string5.split(str2);
                    this.f11313z1 = new float[strArrSplit4.length];
                    for (int i9 = 0; i9 < strArrSplit4.length; i9++) {
                        try {
                            this.f11313z1[i9] = Float.parseFloat(strArrSplit4[i9]);
                        } catch (NumberFormatException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            } else {
                e();
            }
            if (jSONObject.has("cfgs_params_mode2")) {
                String string6 = jSONObject.getString("cfgs_params_mode2");
                if (TextUtils.isEmpty(string6) || !string6.contains("|")) {
                    f();
                } else {
                    String[] strArrSplit5 = string6.split(str2);
                    this.A1 = new float[strArrSplit5.length];
                    for (int i10 = 0; i10 < strArrSplit5.length; i10++) {
                        try {
                            this.A1[i10] = Float.parseFloat(strArrSplit5[i10]);
                        } catch (NumberFormatException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            } else {
                f();
            }
            if (jSONObject.has("cfgs_params_mode4")) {
                String string7 = jSONObject.getString("cfgs_params_mode4");
                if (TextUtils.isEmpty(string7) || !string7.contains("|")) {
                    g();
                } else {
                    String[] strArrSplit6 = string7.split(str2);
                    this.B1 = new float[strArrSplit6.length];
                    for (int i11 = 0; i11 < strArrSplit6.length; i11++) {
                        try {
                            this.B1[i11] = Float.parseFloat(strArrSplit6[i11]);
                        } catch (NumberFormatException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            } else {
                g();
            }
            if (jSONObject.has("cfgs_params_mode5")) {
                String string8 = jSONObject.getString("cfgs_params_mode5");
                if (TextUtils.isEmpty(string8) || !string8.contains("|")) {
                    h();
                } else {
                    String[] strArrSplit7 = string8.split(str2);
                    this.C1 = new float[strArrSplit7.length];
                    for (int i12 = 0; i12 < strArrSplit7.length; i12++) {
                        try {
                            this.C1[i12] = Float.parseFloat(strArrSplit7[i12]);
                        } catch (NumberFormatException e13) {
                            e13.printStackTrace();
                        }
                    }
                }
            } else {
                h();
            }
            if (jSONObject.has("cfgs_params_mode6")) {
                String string9 = jSONObject.getString("cfgs_params_mode6");
                if (TextUtils.isEmpty(string9) || !string9.contains("|")) {
                    i();
                } else {
                    String[] strArrSplit8 = string9.split(str2);
                    this.D1 = new float[strArrSplit8.length];
                    for (int i13 = 0; i13 < strArrSplit8.length; i13++) {
                        try {
                            this.D1[i13] = Float.parseFloat(strArrSplit8[i13]);
                        } catch (NumberFormatException e14) {
                            e14.printStackTrace();
                        }
                    }
                }
            } else {
                i();
            }
            if (jSONObject.has("vsc") && (string = jSONObject.getString("vsc")) != null && string.contains(",")) {
                String[] strArrSplit9 = string.split(",");
                this.Q = new int[strArrSplit9.length];
                int length = strArrSplit9.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    String str4 = strArrSplit9[i14];
                    String[] strArr = strArrSplit9;
                    this.Q[i15] = 0;
                    if (str4.length() > 0) {
                        try {
                            this.Q[i15] = Integer.valueOf(str4).intValue();
                        } catch (Throwable unused11) {
                        }
                    }
                    i15++;
                    i14++;
                    strArrSplit9 = strArr;
                }
            }
            if (jSONObject.has("d")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("d");
                if (jSONObject2.has("vt")) {
                    this.U = jSONObject2.getInt("vt");
                }
                if (jSONObject2.has("vr")) {
                    this.V = jSONObject2.getInt("vr");
                }
                if (jSONObject2.has("vl")) {
                    this.W = jSONObject2.getInt("vl");
                }
                if (jSONObject2.has("vds")) {
                    this.X = jSONObject2.getInt("vds");
                }
                if (jSONObject2.has("vir")) {
                    this.Y = jSONObject2.getInt("vir");
                }
                if (jSONObject2.has("vzo")) {
                    this.Z = jSONObject2.getInt("vzo");
                }
                if (jSONObject2.has("vte")) {
                    this.f11175a0 = jSONObject2.getInt("vte");
                }
                if (jSONObject2.has("vgs")) {
                    this.f11180b0 = jSONObject2.getInt("vgs");
                }
                if (jSONObject2.has(str3)) {
                    this.f11185c0 = jSONObject2.getInt(str3);
                }
                if (jSONObject2.has("voc")) {
                    this.f11190d0 = jSONObject2.getInt("voc");
                }
            }
            if (jSONObject.has("ao")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("ao");
                if (jSONObject3.has("rn0")) {
                    this.f11258q0 = (float) jSONObject3.getDouble("rn0");
                }
                if (jSONObject3.has("rn1")) {
                    this.f11264r0 = (float) jSONObject3.getDouble("rn1");
                }
                if (jSONObject3.has("rn2")) {
                    this.f11270s0 = (float) jSONObject3.getDouble("rn2");
                }
                if (jSONObject3.has("rv0")) {
                    this.f11276t0 = (float) jSONObject3.getDouble("rv0");
                }
                if (jSONObject3.has("rv1")) {
                    this.f11282u0 = (float) jSONObject3.getDouble("rv1");
                }
                if (jSONObject3.has("rv2")) {
                    this.f11288v0 = (float) jSONObject3.getDouble("rv2");
                }
                if (jSONObject3.has("rvb")) {
                    this.f11294w0 = (float) jSONObject3.getDouble("rvb");
                }
                if (jSONObject3.has("swt")) {
                    this.f11300x0 = jSONObject3.getInt("swt");
                }
            }
            if (jSONObject.has("vcr")) {
                this.f11240n0 = jSONObject.getInt("vcr");
            }
            if (jSONObject.has("vgrids")) {
                try {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("vgrids");
                    int length2 = jSONArray2.length();
                    for (int i16 = 0; i16 < length2; i16++) {
                        String[] strArrSplit10 = jSONArray2.getString(i16).split(",");
                        if (strArrSplit10.length == 4) {
                            ArrayList<Float> arrayList = new ArrayList<>();
                            arrayList.add(Float.valueOf(strArrSplit10[0]));
                            arrayList.add(Float.valueOf(strArrSplit10[1]));
                            arrayList.add(Float.valueOf(strArrSplit10[2]));
                            arrayList.add(Float.valueOf(strArrSplit10[3]));
                            if (this.S1 == null) {
                                this.S1 = new ArrayList<>();
                            }
                            this.S1.add(arrayList);
                        }
                    }
                } catch (Exception e15) {
                    e15.printStackTrace();
                }
            }
            if (jSONObject.has("net_vdr_polygon")) {
                try {
                    JSONArray jSONArray3 = jSONObject.getJSONArray("net_vdr_polygon");
                    int length3 = jSONArray3.length();
                    for (int i17 = 0; i17 < length3; i17++) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i17);
                        if (jSONObject4 != null && jSONObject4.has("x1") && jSONObject4.has("x2") && jSONObject4.has("y1") && jSONObject4.has("y2")) {
                            ArrayList<Double> arrayList2 = new ArrayList<>();
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("x1")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("y1")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("x2")));
                            arrayList2.add(Double.valueOf(jSONObject4.getDouble("y2")));
                            if (this.T1 == null) {
                                this.T1 = new ArrayList<>();
                            }
                            this.T1.add(arrayList2);
                        }
                    }
                } catch (Exception e16) {
                    e16.printStackTrace();
                }
                if (jSONObject.has("pps")) {
                    this.L0 = jSONObject.getInt("pps");
                }
                if (jSONObject.has("ppsw")) {
                    this.M0 = jSONObject.getInt("ppsw");
                }
                if (jSONObject.has("ppsv")) {
                    this.N0 = jSONObject.getInt("ppsv");
                }
                if (jSONObject.has("ppsmt")) {
                    this.O0 = jSONObject.getInt("ppsmt");
                }
                if (jSONObject.has("ppst")) {
                    this.P0 = jSONObject.getInt("ppst");
                }
                if (jSONObject.has("spef")) {
                    this.Q0 = jSONObject.getInt("spef");
                }
                if (jSONObject.has("ppsut")) {
                    this.R0 = jSONObject.getInt("ppsut");
                }
                if (jSONObject.has("csps")) {
                    this.S0 = jSONObject.getInt("csps");
                }
                if (jSONObject.has("cspd")) {
                    this.T0 = jSONObject.getInt("cspd");
                }
                if (jSONObject.has("cspr")) {
                    this.U0 = (float) jSONObject.getDouble("cspr");
                }
                if (jSONObject.has("ntb")) {
                    this.V0 = jSONObject.getInt("ntb");
                }
                if (jSONObject.has("hcs")) {
                    this.W0 = jSONObject.getInt("hcs");
                }
                if (jSONObject.has("hss")) {
                    this.X0 = jSONObject.getInt("hss");
                }
                if (jSONObject.has("drs")) {
                    this.Y0 = jSONObject.getInt("drs");
                }
                if (jSONObject.has("rfdd")) {
                    this.Z0 = jSONObject.getInt("rfdd");
                }
                if (jSONObject.has("ncls")) {
                    this.f11176a1 = jSONObject.getInt("ncls");
                }
                if (jSONObject.has("nclw")) {
                    this.f11181b1 = jSONObject.getInt("nclw");
                }
                if (jSONObject.has("nvwst")) {
                    this.f11186c1 = jSONObject.getInt("nvwst");
                }
                if (jSONObject.has("ctz")) {
                    this.f11191d1 = (float) jSONObject.getDouble("ctz");
                }
                if (jSONObject.has("cdt")) {
                    this.f11196e1 = jSONObject.getInt("cdt");
                }
                if (jSONObject.has("ccfb")) {
                    this.f11201f1 = jSONObject.getInt("ccfb");
                }
                if (jSONObject.has("epoch_switch")) {
                    this.f11242n2 = jSONObject.optInt("epoch_switch", 0);
                }
                if (jSONObject.has("epoch_to")) {
                    this.f11254p2 = jSONObject.optDouble("epoch_to", -1.0d);
                }
                if (jSONObject.has("cl_list_switch")) {
                    this.f11296w2 = jSONObject.optInt("cl_list_switch", 0);
                }
                if (jSONObject.has("cell_number")) {
                    this.f11302x2 = jSONObject.optInt("cell_number", 10);
                }
                if (jSONObject.has("loc_str_length")) {
                    this.f11308y2 = jSONObject.optInt("loc_str_length", 4000);
                }
                if (jSONObject.has("hrck")) {
                    this.G2 = jSONObject.getString("hrck");
                }
                if (jSONObject.has("hmsk")) {
                    this.H2 = jSONObject.getString("hmsk");
                }
                if (jSONObject.has("rmsk")) {
                    this.I2 = jSONObject.getString("rmsk");
                }
                if (jSONObject.has("hpstdk")) {
                    this.J2 = jSONObject.getString("hpstdk");
                }
                if (jSONObject.has("doubt_loc_switch")) {
                    this.Q2 = jSONObject.optInt("doubt_loc_switch", 0);
                }
                if (jSONObject.has("doubt_loc_time")) {
                    this.R2 = jSONObject.optInt("doubt_loc_time", 3600);
                }
                if (jSONObject.has("gps_pre_switch")) {
                    this.L2 = jSONObject.optInt("gps_pre_switch", 1);
                }
                if (jSONObject.has("net_pre_switch")) {
                    this.M2 = jSONObject.optInt("net_pre_switch", 1);
                }
                if (jSONObject.has("gps_pre_length")) {
                    this.N2 = jSONObject.optInt("gps_pre_length", 5);
                }
                if (jSONObject.has("net_pre_length")) {
                    this.O2 = jSONObject.optInt("net_pre_length", 5);
                }
            }
            try {
                if (jSONObject.has("iblqp")) {
                    String strOptString3 = jSONObject.optString("iblqp");
                    this.S2 = strOptString3;
                    String[] strArrSplit11 = strOptString3.split(",");
                    if (strArrSplit11.length >= 3) {
                        this.W2 = Integer.parseInt(strArrSplit11[0]);
                        this.X2 = Integer.parseInt(strArrSplit11[1]);
                        this.Y2 = Integer.parseInt(strArrSplit11[2]);
                    }
                }
            } catch (Exception unused12) {
            }
            if (jSONObject.has("miytp")) {
                this.T2 = jSONObject.optInt("miytp") + 1;
            }
            if (jSONObject.has("itptn")) {
                this.f11183b3 = jSONObject.optInt("itptn ");
            }
            if (jSONObject.has("new_cl_scan_switch")) {
                this.U2 = jSONObject.optInt("new_cl_scan_switch", 1);
            }
            if (jSONObject.has("new_cl_scan_time")) {
                this.V2 = jSONObject.optInt("new_cl_scan_time", 100);
            }
            if (jSONObject.has("click_nlp_switch")) {
                this.f11188c3 = jSONObject.optInt("click_nlp_switch", 0);
            }
            if (jSONObject.has("irgs")) {
                this.f11198e3 = jSONObject.optDouble("irgs");
            }
            if (jSONObject.has("pdr_indoor_switch")) {
                this.f11193d3 = jSONObject.optInt("pdr_indoor_switch", 0);
            }
            if (jSONObject.has("ilprs")) {
                this.f11203f3 = jSONObject.optInt("ilprs");
            }
            if (jSONObject.has("cell_scan_time")) {
                this.f11208g3 = jSONObject.optLong("cell_scan_time", 30000L);
            }
            if (jSONObject.has("tunnel_mobile_switch")) {
                this.f11213h3 = jSONObject.optInt("tunnel_mobile_switch", 0);
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f11218i3 = jSONObject.optInt("new_loc_cache_switch", 1);
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f11223j3 = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f11228k3 = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("wf_high_freq_vdr_loss")) {
                this.f11233l3 = jSONObject.optInt("wf_high_freq_vdr_loss", 0);
            }
            if (jSONObject.has("gnssods")) {
                this.f11238m3 = jSONObject.optInt("gnssods");
            }
            if (jSONObject.has("rtdrns")) {
                this.f11243n3 = jSONObject.optInt("rtdrns");
            }
            if (jSONObject.has("vcsrps")) {
                this.f11249o3 = jSONObject.optInt("vcsrps");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f11255p3 = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("lspfnis")) {
                this.f11315z3 = jSONObject.optInt("lspfnis", 1);
            }
            if (jSONObject.has("upload_ssid_switch")) {
                this.G3 = jSONObject.optInt("upload_ssid_switch", 1);
            }
            if (jSONObject.has("single_ssid_length_max")) {
                this.H3 = jSONObject.optInt("single_ssid_length_max", 30);
            }
            if (jSONObject.has("max_request_ssid_number")) {
                this.I3 = jSONObject.optInt("max_request_ssid_number", 64);
            }
            if (jSONObject.has("fix_telephony_crash")) {
                this.J3 = jSONObject.optInt("fix_telephony_crash", 1);
            }
            if (jSONObject.has("is_monitor_index")) {
                this.K3 = jSONObject.optInt("is_monitor_index", 0);
            }
            if (jSONObject.has("monitor_frequency")) {
                this.L3 = jSONObject.optInt("monitor_frequency", 60000);
            }
            if (jSONObject.has("iens")) {
                this.M3 = jSONObject.optInt("iens");
            }
            if (jSONObject.has("kahts")) {
                this.N3 = jSONObject.optInt("kahts");
            }
            if (jSONObject.has("kahtsrtk")) {
                this.O3 = jSONObject.optInt("kahtsrtk");
            }
            if (jSONObject.has("nvlyps")) {
                this.P3 = jSONObject.optInt("nvlyps");
            }
            if (jSONObject.has("nvlypsl")) {
                this.Q3 = jSONObject.optInt("nvlypsl");
            }
            if (jSONObject.has("nvlypsp")) {
                String strOptString4 = jSONObject.optString("nvlypsp");
                if (strOptString4.contains(str2)) {
                    String[] strArrSplit12 = strOptString4.split(str2);
                    if (strArrSplit12.length >= 2) {
                        this.R3 = Integer.parseInt(strArrSplit12[0]);
                        this.S3 = Integer.parseInt(strArrSplit12[1]);
                    }
                }
            }
            if (jSONObject.has("nvlgfs")) {
                this.T3 = jSONObject.optInt("nvlgfs");
            }
            if (jSONObject.has("sppfs")) {
                this.U3 = jSONObject.optInt("sppfs");
            }
            if (jSONObject.has("ipsd")) {
                this.V3 = jSONObject.optString("ipsd");
            }
            if (jSONObject.has("nipvgdt")) {
                this.W3 = jSONObject.optInt("nipvgdt");
            }
            if (jSONObject.has("nipvpyt")) {
                this.X3 = jSONObject.optInt("nipvpyt");
            }
            if (jSONObject.has("nipvdcf")) {
                this.Y3 = jSONObject.optInt("nipvdcf");
            }
            if (jSONObject.has("aordrl")) {
                this.Z3 = jSONObject.optInt("aordrl");
            }
            if (jSONObject.has("locenc")) {
                this.f11179a4 = jSONObject.optInt("locenc");
            }
            if (jSONObject.has("ovgs")) {
                this.f11184b4 = jSONObject.optInt("ovgs", 1);
            }
            if (jSONObject.has("vgv2")) {
                this.F = jSONObject.optInt("vgv2");
            }
            if (jSONObject.has("vgwv2")) {
                this.G = jSONObject.optInt("vgwv2");
            }
            if (jSONObject.has("nrdnwsv2")) {
                this.H = jSONObject.optInt("nrdnwsv2");
            }
            if (jSONObject.has("iubs")) {
                this.f11189c4 = Integer.parseInt(jSONObject.optString("iubs", "1"));
            }
            if (jSONObject.has("iucd")) {
                this.f11194d4 = jSONObject.optInt("iucd", 0);
            }
            if (jSONObject.has("hfat")) {
                this.f11199e4 = jSONObject.optInt("hfat", 10);
            }
            if (jSONObject.has("hmsLocNumber")) {
                this.f11204f4 = jSONObject.optInt("hmsLocNumber", 50);
            }
            if (jSONObject.has("rtkms")) {
                this.f11209g4 = jSONObject.optInt("rtkms");
            }
            if (jSONObject.has("rtkchdel")) {
                this.f11214h4 = jSONObject.optInt("rtkchdel");
            }
            if (jSONObject.has("rtkrawerr")) {
                this.f11219i4 = jSONObject.optInt("rtkrawerr");
            }
            if (jSONObject.has("rtkouterr")) {
                this.f11224j4 = jSONObject.optInt("rtkouterr");
            }
            if (jSONObject.has("sdkouterr")) {
                this.f11229k4 = jSONObject.optInt("sdkouterr");
            }
            if (jSONObject.has("rtkchaerr")) {
                this.f11234l4 = jSONObject.optInt("rtkchaerr");
            }
            if (jSONObject.has("sdkchaerr")) {
                this.f11239m4 = jSONObject.optInt("sdkchaerr");
            }
            if (jSONObject.has("navchaerr")) {
                this.f11244n4 = jSONObject.optInt("navchaerr");
            }
            if (jSONObject.has("navpchaerr")) {
                this.f11250o4 = jSONObject.optInt("navpchaerr");
            }
            if (jSONObject.has("sdkpterr")) {
                this.f11256p4 = jSONObject.optInt("sdkpterr");
            }
            if (jSONObject.has("rtkecs")) {
                this.f11262q4 = jSONObject.optInt("rtkecs");
            }
            if (jSONObject.has("bfwtl")) {
                this.f11274s4 = jSONObject.optInt("bfwtl");
            }
            if (jSONObject.has("ocav")) {
                this.f11280t4 = jSONObject.optInt("ocav");
            }
            if (jSONObject.has("hdrs")) {
                this.f11286u4 = jSONObject.optInt("hdrs");
            }
            if (jSONObject.has("iohd")) {
                this.f11298w4 = jSONObject.optInt("iohd", 1);
            }
            if (jSONObject.has("ulti")) {
                this.f11304x4 = jSONObject.optLong("ulti", 86400000L);
            }
            if (jSONObject.has("sfos")) {
                this.f11310y4 = jSONObject.optInt("sfos", 1);
            }
            if (jSONObject.has("csdv")) {
                this.f11316z4 = jSONObject.optInt("csdv", 30);
            }
            if (jSONObject.has("frlsi")) {
                this.A4 = jSONObject.optInt("frlsi", 30);
            }
        } catch (Exception e17) {
            e17.printStackTrace();
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f11263r = str;
    }

    public void a(boolean z6) {
        String str;
        if (!z6 || (str = ((com.baidu.location.e.g) this).e) == null) {
            j();
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    String string = jSONObject.getString("data");
                    u.a().b("vdrconfig", "");
                    u.a().b("vdrconfig_gz", string);
                    b(true);
                } else if (!this.f11245o) {
                    c();
                    this.f11245o = true;
                }
            } catch (Exception unused) {
                if (!this.f11245o) {
                    c();
                    this.f11245o = true;
                }
            }
        }
        Map map = ((com.baidu.location.e.g) this).g;
        if (map != null) {
            map.clear();
        }
    }
}
