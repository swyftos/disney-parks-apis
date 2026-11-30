package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0006a;
import com.google.protobuf.n1;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class l2<MType extends a, BType extends a.AbstractC0006a, IType extends n1> implements a.b {
    private a.b a;
    private BType b;
    private MType c;
    private boolean d;

    public l2(MType mtype, a.b bVar, boolean z) {
        this.c = (MType) m0.a(mtype);
        this.a = bVar;
        this.d = z;
    }

    private void i() {
        a.b bVar;
        if (this.b != null) {
            this.c = null;
        }
        if (!this.d || (bVar = this.a) == null) {
            return;
        }
        bVar.a();
        this.d = false;
    }

    @Override // com.google.protobuf.a.b
    public void a() {
        i();
    }

    public MType b() {
        this.d = true;
        return (MType) f();
    }

    public l2<MType, BType, IType> c() {
        MType mtype = this.c;
        this.c = (MType) (mtype != null ? mtype.getDefaultInstanceForType() : this.b.getDefaultInstanceForType());
        BType btype = this.b;
        if (btype != null) {
            btype.f();
            this.b = null;
        }
        i();
        this.d = true;
        return this;
    }

    public void d() {
        this.a = null;
    }

    public BType e() {
        if (this.b == null) {
            BType btype = (BType) this.c.g(this);
            this.b = btype;
            btype.mergeFrom(this.c);
            this.b.i();
        }
        return this.b;
    }

    public MType f() {
        if (this.c == null) {
            this.c = (MType) this.b.buildPartial();
        }
        return this.c;
    }

    public IType g() {
        BType btype = this.b;
        return btype != null ? btype : this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public l2<MType, BType, IType> h(MType mtype) {
        if (this.b == null) {
            h1 h1Var = this.c;
            if (h1Var == h1Var.getDefaultInstanceForType()) {
                this.c = mtype;
            } else {
                e().mergeFrom((h1) mtype);
            }
        } else {
            e().mergeFrom((h1) mtype);
        }
        i();
        return this;
    }

    public l2<MType, BType, IType> j(MType mtype) {
        this.c = (MType) m0.a(mtype);
        BType btype = this.b;
        if (btype != null) {
            btype.f();
            this.b = null;
        }
        i();
        return this;
    }
}
