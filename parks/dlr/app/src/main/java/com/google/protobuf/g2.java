package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0006a;
import com.google.protobuf.n1;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class g2<MType extends com.google.protobuf.a, BType extends com.google.protobuf.a.AbstractC0006a, IType extends n1> implements com.google.protobuf.a.b {
    private com.google.protobuf.a.b a;
    private List<MType> b;
    private boolean c;
    private List<l2<MType, BType, IType>> d;
    private boolean e;
    private b<MType, BType, IType> f;
    private a<MType, BType, IType> g;
    private c<MType, BType, IType> h;

    private static class a<MType extends com.google.protobuf.a, BType extends com.google.protobuf.a.AbstractC0006a, IType extends n1> extends AbstractList<BType> implements List<BType>, RandomAccess {
        g2<MType, BType, IType> a;

        a(g2<MType, BType, IType> g2Var) {
            this.a = g2Var;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public BType get(int i) {
            return (BType) this.a.l(i);
        }

        void e() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.n();
        }
    }

    private static class b<MType extends com.google.protobuf.a, BType extends com.google.protobuf.a.AbstractC0006a, IType extends n1> extends AbstractList<MType> implements List<MType>, RandomAccess {
        g2<MType, BType, IType> a;

        b(g2<MType, BType, IType> g2Var) {
            this.a = g2Var;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public MType get(int i) {
            return (MType) this.a.o(i);
        }

        void e() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.n();
        }
    }

    private static class c<MType extends com.google.protobuf.a, BType extends com.google.protobuf.a.AbstractC0006a, IType extends n1> extends AbstractList<IType> implements List<IType>, RandomAccess {
        g2<MType, BType, IType> a;

        c(g2<MType, BType, IType> g2Var) {
            this.a = g2Var;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public IType get(int i) {
            return (IType) this.a.r(i);
        }

        void e() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.n();
        }
    }

    public g2(List<MType> list, boolean z, com.google.protobuf.a.b bVar, boolean z2) {
        this.b = list;
        this.c = z;
        this.a = bVar;
        this.e = z2;
    }

    private void j() {
        if (this.d == null) {
            this.d = new ArrayList(this.b.size());
            for (int i = 0; i < this.b.size(); i++) {
                this.d.add(null);
            }
        }
    }

    private void k() {
        if (this.c) {
            return;
        }
        this.b = new ArrayList(this.b);
        this.c = true;
    }

    private MType p(int i, boolean z) {
        l2<MType, BType, IType> l2Var;
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null && (l2Var = list.get(i)) != null) {
            return z ? (MType) l2Var.b() : (MType) l2Var.f();
        }
        return this.b.get(i);
    }

    private void t() {
        b<MType, BType, IType> bVar = this.f;
        if (bVar != null) {
            bVar.e();
        }
        a<MType, BType, IType> aVar = this.g;
        if (aVar != null) {
            aVar.e();
        }
        c<MType, BType, IType> cVar = this.h;
        if (cVar != null) {
            cVar.e();
        }
    }

    private void v() {
        com.google.protobuf.a.b bVar;
        if (!this.e || (bVar = this.a) == null) {
            return;
        }
        bVar.a();
        this.e = false;
    }

    @Override // com.google.protobuf.a.b
    public void a() {
        v();
    }

    public g2<MType, BType, IType> b(Iterable<? extends MType> iterable) {
        int size;
        Iterator<? extends MType> it = iterable.iterator();
        while (it.hasNext()) {
            m0.a(it.next());
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return this;
            }
            size = collection.size();
        } else {
            size = -1;
        }
        k();
        if (size >= 0) {
            List<MType> list = this.b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator<? extends MType> it2 = iterable.iterator();
        while (it2.hasNext()) {
            f(it2.next());
        }
        v();
        t();
        return this;
    }

    public BType c(int i, MType mtype) {
        k();
        j();
        l2<MType, BType, IType> l2Var = new l2<>(mtype, this, this.e);
        this.b.add(i, null);
        this.d.add(i, l2Var);
        v();
        t();
        return (BType) l2Var.e();
    }

    public BType d(MType mtype) {
        k();
        j();
        l2<MType, BType, IType> l2Var = new l2<>(mtype, this, this.e);
        this.b.add(null);
        this.d.add(l2Var);
        v();
        t();
        return (BType) l2Var.e();
    }

    public g2<MType, BType, IType> e(int i, MType mtype) {
        m0.a(mtype);
        k();
        this.b.add(i, mtype);
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null) {
            list.add(i, null);
        }
        v();
        t();
        return this;
    }

    public g2<MType, BType, IType> f(MType mtype) {
        m0.a(mtype);
        k();
        this.b.add(mtype);
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null) {
            list.add(null);
        }
        v();
        t();
        return this;
    }

    public List<MType> g() {
        this.e = true;
        boolean z = this.c;
        if (!z && this.d == null) {
            return this.b;
        }
        if (!z) {
            for (int i = 0; i < this.b.size(); i++) {
                MType mtype = this.b.get(i);
                l2<MType, BType, IType> l2Var = this.d.get(i);
                if (l2Var == null || l2Var.b() == mtype) {
                }
            }
            return this.b;
        }
        k();
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            this.b.set(i2, (MType) p(i2, true));
        }
        List<MType> listUnmodifiableList = Collections.unmodifiableList(this.b);
        this.b = listUnmodifiableList;
        this.c = false;
        return listUnmodifiableList;
    }

    public void h() {
        this.b = Collections.EMPTY_LIST;
        this.c = false;
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null) {
            for (l2<MType, BType, IType> l2Var : list) {
                if (l2Var != null) {
                    l2Var.d();
                }
            }
            this.d = null;
        }
        v();
        t();
    }

    public void i() {
        this.a = null;
    }

    public BType l(int i) {
        j();
        l2<MType, BType, IType> l2Var = this.d.get(i);
        if (l2Var == null) {
            l2<MType, BType, IType> l2Var2 = new l2<>(this.b.get(i), this, this.e);
            this.d.set(i, l2Var2);
            l2Var = l2Var2;
        }
        return (BType) l2Var.e();
    }

    public List<BType> m() {
        if (this.g == null) {
            this.g = new a<>(this);
        }
        return this.g;
    }

    public int n() {
        return this.b.size();
    }

    public MType o(int i) {
        return (MType) p(i, false);
    }

    public List<MType> q() {
        if (this.f == null) {
            this.f = new b<>(this);
        }
        return this.f;
    }

    public IType r(int i) {
        l2<MType, BType, IType> l2Var;
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null && (l2Var = list.get(i)) != null) {
            return (IType) l2Var.g();
        }
        return this.b.get(i);
    }

    public List<IType> s() {
        if (this.h == null) {
            this.h = new c<>(this);
        }
        return this.h;
    }

    public boolean u() {
        return this.b.isEmpty();
    }

    public void w(int i) {
        l2<MType, BType, IType> l2VarRemove;
        k();
        this.b.remove(i);
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null && (l2VarRemove = list.remove(i)) != null) {
            l2VarRemove.d();
        }
        v();
        t();
    }

    public g2<MType, BType, IType> x(int i, MType mtype) {
        l2<MType, BType, IType> l2Var;
        m0.a(mtype);
        k();
        this.b.set(i, mtype);
        List<l2<MType, BType, IType>> list = this.d;
        if (list != null && (l2Var = list.set(i, null)) != null) {
            l2Var.d();
        }
        v();
        t();
        return this;
    }
}
