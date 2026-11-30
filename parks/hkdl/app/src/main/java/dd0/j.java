package dd0;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class j implements Externalizable {
    private static final long serialVersionUID = 1;
    private boolean A;
    private boolean C;
    private boolean E;
    private boolean G;
    private boolean I;
    private boolean K;
    private boolean M;
    private boolean O;
    private boolean Q;
    private boolean S;
    private boolean U;
    private boolean W;
    private boolean Y;
    private boolean a;
    private boolean c;
    private boolean c0;
    private boolean e;
    private boolean e0;
    private boolean g;
    private boolean g0;
    private boolean i;
    private boolean i0;
    private boolean k;
    private boolean m;
    private boolean o;
    private boolean q;
    private boolean s;
    private boolean u;
    private boolean w;
    private boolean y;
    private l b = null;
    private l d = null;
    private l f = null;
    private l h = null;
    private l j = null;
    private l l = null;
    private l n = null;
    private l p = null;
    private l r = null;
    private l t = null;
    private l v = null;
    private l x = null;
    private l z = null;
    private l B = null;
    private l D = null;
    private l F = null;
    private l H = null;
    private String J = "";
    private int L = 0;
    private String N = "";
    private String P = "";
    private String R = "";
    private String T = "";
    private String V = "";
    private String X = "";
    private boolean Z = false;
    private List<i> a0 = new ArrayList();
    private List<i> b0 = new ArrayList();
    private boolean d0 = false;
    private String f0 = "";
    private boolean h0 = false;
    private boolean j0 = false;

    public j A(l lVar) {
        lVar.getClass();
        this.a = true;
        this.b = lVar;
        return this;
    }

    public j B(String str) {
        this.I = true;
        this.J = str;
        return this;
    }

    public j C(String str) {
        this.M = true;
        this.N = str;
        return this;
    }

    public j D(String str) {
        this.e0 = true;
        this.f0 = str;
        return this;
    }

    public j E(boolean z) {
        this.g0 = true;
        this.h0 = z;
        return this;
    }

    public j F(boolean z) {
        this.c0 = true;
        this.d0 = z;
        return this;
    }

    public j G(l lVar) {
        lVar.getClass();
        this.e = true;
        this.f = lVar;
        return this;
    }

    public j H(boolean z) {
        this.i0 = true;
        this.j0 = z;
        return this;
    }

    public j I(String str) {
        this.Q = true;
        this.R = str;
        return this;
    }

    public j J(String str) {
        this.U = true;
        this.V = str;
        return this;
    }

    public j K(String str) {
        this.W = true;
        this.X = str;
        return this;
    }

    public j L(l lVar) {
        lVar.getClass();
        this.G = true;
        this.H = lVar;
        return this;
    }

    public j M(l lVar) {
        lVar.getClass();
        this.q = true;
        this.r = lVar;
        return this;
    }

    public j N(l lVar) {
        lVar.getClass();
        this.m = true;
        this.n = lVar;
        return this;
    }

    public j P(String str) {
        this.S = true;
        this.T = str;
        return this;
    }

    public j Q(String str) {
        this.O = true;
        this.P = str;
        return this;
    }

    public j R(l lVar) {
        lVar.getClass();
        this.i = true;
        this.j = lVar;
        return this;
    }

    public j S(boolean z) {
        this.Y = true;
        this.Z = z;
        return this;
    }

    public j T(l lVar) {
        lVar.getClass();
        this.k = true;
        this.l = lVar;
        return this;
    }

    public j U(l lVar) {
        lVar.getClass();
        this.y = true;
        this.z = lVar;
        return this;
    }

    public j V(l lVar) {
        lVar.getClass();
        this.E = true;
        this.F = lVar;
        return this;
    }

    public j W(l lVar) {
        lVar.getClass();
        this.A = true;
        this.B = lVar;
        return this;
    }

    public j X(l lVar) {
        lVar.getClass();
        this.g = true;
        this.h = lVar;
        return this;
    }

    public j Y(l lVar) {
        lVar.getClass();
        this.s = true;
        this.t = lVar;
        return this;
    }

    public j Z(l lVar) {
        lVar.getClass();
        this.w = true;
        this.x = lVar;
        return this;
    }

    public int a() {
        return this.L;
    }

    public j a0(l lVar) {
        lVar.getClass();
        this.o = true;
        this.p = lVar;
        return this;
    }

    public l b() {
        return this.d;
    }

    public l c() {
        return this.b;
    }

    public String d() {
        return this.N;
    }

    public int e() {
        return this.b0.size();
    }

    public String f() {
        return this.f0;
    }

    public l g() {
        return this.f;
    }

    public String h() {
        return this.V;
    }

    public String i() {
        return this.X;
    }

    public int j() {
        return this.a0.size();
    }

    public l k() {
        return this.r;
    }

    public l l() {
        return this.n;
    }

    public l m() {
        return this.j;
    }

    public boolean n() {
        return this.Z;
    }

    public l o() {
        return this.l;
    }

    public l p() {
        return this.h;
    }

    public l q() {
        return this.t;
    }

    public l r() {
        return this.x;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        if (objectInput.readBoolean()) {
            l lVar = new l();
            lVar.readExternal(objectInput);
            A(lVar);
        }
        if (objectInput.readBoolean()) {
            l lVar2 = new l();
            lVar2.readExternal(objectInput);
            z(lVar2);
        }
        if (objectInput.readBoolean()) {
            l lVar3 = new l();
            lVar3.readExternal(objectInput);
            G(lVar3);
        }
        if (objectInput.readBoolean()) {
            l lVar4 = new l();
            lVar4.readExternal(objectInput);
            X(lVar4);
        }
        if (objectInput.readBoolean()) {
            l lVar5 = new l();
            lVar5.readExternal(objectInput);
            R(lVar5);
        }
        if (objectInput.readBoolean()) {
            l lVar6 = new l();
            lVar6.readExternal(objectInput);
            T(lVar6);
        }
        if (objectInput.readBoolean()) {
            l lVar7 = new l();
            lVar7.readExternal(objectInput);
            N(lVar7);
        }
        if (objectInput.readBoolean()) {
            l lVar8 = new l();
            lVar8.readExternal(objectInput);
            a0(lVar8);
        }
        if (objectInput.readBoolean()) {
            l lVar9 = new l();
            lVar9.readExternal(objectInput);
            M(lVar9);
        }
        if (objectInput.readBoolean()) {
            l lVar10 = new l();
            lVar10.readExternal(objectInput);
            Y(lVar10);
        }
        if (objectInput.readBoolean()) {
            l lVar11 = new l();
            lVar11.readExternal(objectInput);
            y(lVar11);
        }
        if (objectInput.readBoolean()) {
            l lVar12 = new l();
            lVar12.readExternal(objectInput);
            Z(lVar12);
        }
        if (objectInput.readBoolean()) {
            l lVar13 = new l();
            lVar13.readExternal(objectInput);
            U(lVar13);
        }
        if (objectInput.readBoolean()) {
            l lVar14 = new l();
            lVar14.readExternal(objectInput);
            W(lVar14);
        }
        if (objectInput.readBoolean()) {
            l lVar15 = new l();
            lVar15.readExternal(objectInput);
            w(lVar15);
        }
        if (objectInput.readBoolean()) {
            l lVar16 = new l();
            lVar16.readExternal(objectInput);
            V(lVar16);
        }
        if (objectInput.readBoolean()) {
            l lVar17 = new l();
            lVar17.readExternal(objectInput);
            L(lVar17);
        }
        B(objectInput.readUTF());
        x(objectInput.readInt());
        C(objectInput.readUTF());
        if (objectInput.readBoolean()) {
            Q(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            I(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            P(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            J(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            K(objectInput.readUTF());
        }
        S(objectInput.readBoolean());
        int i = objectInput.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            i iVar = new i();
            iVar.readExternal(objectInput);
            this.a0.add(iVar);
        }
        int i3 = objectInput.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            i iVar2 = new i();
            iVar2.readExternal(objectInput);
            this.b0.add(iVar2);
        }
        F(objectInput.readBoolean());
        if (objectInput.readBoolean()) {
            D(objectInput.readUTF());
        }
        E(objectInput.readBoolean());
        H(objectInput.readBoolean());
    }

    public l s() {
        return this.p;
    }

    public boolean t() {
        return this.e0;
    }

    @Deprecated
    public int u() {
        return e();
    }

    @Deprecated
    public int v() {
        return j();
    }

    public j w(l lVar) {
        lVar.getClass();
        this.C = true;
        this.D = lVar;
        return this;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeBoolean(this.a);
        if (this.a) {
            this.b.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.c);
        if (this.c) {
            this.d.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.e);
        if (this.e) {
            this.f.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.g);
        if (this.g) {
            this.h.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.i);
        if (this.i) {
            this.j.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.k);
        if (this.k) {
            this.l.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.m);
        if (this.m) {
            this.n.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.o);
        if (this.o) {
            this.p.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.q);
        if (this.q) {
            this.r.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.s);
        if (this.s) {
            this.t.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.u);
        if (this.u) {
            this.v.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.w);
        if (this.w) {
            this.x.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.y);
        if (this.y) {
            this.z.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.A);
        if (this.A) {
            this.B.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.C);
        if (this.C) {
            this.D.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.E);
        if (this.E) {
            this.F.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.G);
        if (this.G) {
            this.H.writeExternal(objectOutput);
        }
        objectOutput.writeUTF(this.J);
        objectOutput.writeInt(this.L);
        objectOutput.writeUTF(this.N);
        objectOutput.writeBoolean(this.O);
        if (this.O) {
            objectOutput.writeUTF(this.P);
        }
        objectOutput.writeBoolean(this.Q);
        if (this.Q) {
            objectOutput.writeUTF(this.R);
        }
        objectOutput.writeBoolean(this.S);
        if (this.S) {
            objectOutput.writeUTF(this.T);
        }
        objectOutput.writeBoolean(this.U);
        if (this.U) {
            objectOutput.writeUTF(this.V);
        }
        objectOutput.writeBoolean(this.W);
        if (this.W) {
            objectOutput.writeUTF(this.X);
        }
        objectOutput.writeBoolean(this.Z);
        int iV = v();
        objectOutput.writeInt(iV);
        for (int i = 0; i < iV; i++) {
            this.a0.get(i).writeExternal(objectOutput);
        }
        int iU = u();
        objectOutput.writeInt(iU);
        for (int i2 = 0; i2 < iU; i2++) {
            this.b0.get(i2).writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.d0);
        objectOutput.writeBoolean(this.e0);
        if (this.e0) {
            objectOutput.writeUTF(this.f0);
        }
        objectOutput.writeBoolean(this.h0);
        objectOutput.writeBoolean(this.j0);
    }

    public j x(int i) {
        this.K = true;
        this.L = i;
        return this;
    }

    public j y(l lVar) {
        lVar.getClass();
        this.u = true;
        this.v = lVar;
        return this;
    }

    public j z(l lVar) {
        lVar.getClass();
        this.c = true;
        this.d = lVar;
        return this;
    }
}
