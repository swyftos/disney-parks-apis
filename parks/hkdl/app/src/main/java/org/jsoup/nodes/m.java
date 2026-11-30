package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class m implements Cloneable {
    m a;
    int b;

    private static class a implements bq0.g {
        private Appendable a;
        private f.a b;

        a(Appendable appendable, f.a aVar) {
            this.a = appendable;
            this.b = aVar;
            aVar.j();
        }

        @Override // bq0.g
        public void a(m mVar, int i) {
            if (mVar.x().equals("#text")) {
                return;
            }
            try {
                mVar.E(this.a, i, this.b);
            } catch (IOException e) {
                throw new yp0.b(e);
            }
        }

        @Override // bq0.g
        public void b(m mVar, int i) {
            try {
                mVar.D(this.a, i, this.b);
            } catch (IOException e) {
                throw new yp0.b(e);
            }
        }
    }

    protected m() {
    }

    private void K(int i) {
        List<m> listR = r();
        while (i < listR.size()) {
            listR.get(i).T(i);
            i++;
        }
    }

    protected void C(Appendable appendable) {
        bq0.f.b(new a(appendable, n.a(this)), this);
    }

    abstract void D(Appendable appendable, int i, f.a aVar) throws IOException;

    abstract void E(Appendable appendable, int i, f.a aVar) throws IOException;

    public f G() {
        m mVarQ = Q();
        if (mVarQ instanceof f) {
            return (f) mVarQ;
        }
        return null;
    }

    public m H() {
        return this.a;
    }

    public final m I() {
        return this.a;
    }

    public m J() {
        m mVar = this.a;
        if (mVar != null && this.b > 0) {
            return mVar.r().get(this.b - 1);
        }
        return null;
    }

    public void L() {
        zp0.b.i(this.a);
        this.a.M(this);
    }

    protected void M(m mVar) {
        zp0.b.c(mVar.a == this);
        int i = mVar.b;
        r().remove(i);
        K(i);
        mVar.a = null;
    }

    protected void N(m mVar) {
        mVar.S(this);
    }

    protected void O(m mVar, m mVar2) {
        zp0.b.c(mVar.a == this);
        zp0.b.i(mVar2);
        m mVar3 = mVar2.a;
        if (mVar3 != null) {
            mVar3.M(mVar2);
        }
        int i = mVar.b;
        r().set(i, mVar2);
        mVar2.a = this;
        mVar2.T(i);
        mVar.a = null;
    }

    public void P(m mVar) {
        zp0.b.i(mVar);
        zp0.b.i(this.a);
        this.a.O(this, mVar);
    }

    public m Q() {
        while (true) {
            m mVar = this.a;
            if (mVar == null) {
                return this;
            }
            this = mVar;
        }
    }

    public void R(String str) {
        zp0.b.i(str);
        o(str);
    }

    protected void S(m mVar) {
        zp0.b.i(mVar);
        m mVar2 = this.a;
        if (mVar2 != null) {
            mVar2.M(this);
        }
        this.a = mVar;
    }

    protected void T(int i) {
        this.b = i;
    }

    public int U() {
        return this.b;
    }

    public List<m> V() {
        m mVar = this.a;
        if (mVar == null) {
            return Collections.EMPTY_LIST;
        }
        List<m> listR = mVar.r();
        ArrayList arrayList = new ArrayList(listR.size() - 1);
        for (m mVar2 : listR) {
            if (mVar2 != this) {
                arrayList.add(mVar2);
            }
        }
        return arrayList;
    }

    public String a(String str) {
        zp0.b.g(str);
        return !s(str) ? "" : aq0.b.n(g(), c(str));
    }

    protected void b(int i, m... mVarArr) {
        zp0.b.i(mVarArr);
        if (mVarArr.length == 0) {
            return;
        }
        List<m> listR = r();
        m mVarH = mVarArr[0].H();
        if (mVarH == null || mVarH.k() != mVarArr.length) {
            zp0.b.e(mVarArr);
            for (m mVar : mVarArr) {
                N(mVar);
            }
            listR.addAll(i, Arrays.asList(mVarArr));
            K(i);
            return;
        }
        List<m> listL = mVarH.l();
        int length = mVarArr.length;
        while (true) {
            int i2 = length - 1;
            if (length <= 0 || mVarArr[i2] != listL.get(i2)) {
                break;
            } else {
                length = i2;
            }
        }
        mVarH.p();
        listR.addAll(i, Arrays.asList(mVarArr));
        int length2 = mVarArr.length;
        while (true) {
            int i3 = length2 - 1;
            if (length2 <= 0) {
                K(i);
                return;
            } else {
                mVarArr[i3].a = this;
                length2 = i3;
            }
        }
    }

    public String c(String str) {
        zp0.b.i(str);
        if (!t()) {
            return "";
        }
        String strT = e().t(str);
        if (strT.length() > 0) {
            return strT;
        }
        return str.startsWith("abs:") ? a(str.substring(4)) : "";
    }

    public m d(String str, String str2) {
        e().J(n.b(this).d().a(str), str2);
        return this;
    }

    public abstract b e();

    public boolean equals(Object obj) {
        return this == obj;
    }

    public abstract String g();

    public m h(m mVar) {
        zp0.b.i(mVar);
        zp0.b.i(this.a);
        this.a.b(this.b, mVar);
        return this;
    }

    public m j(int i) {
        return r().get(i);
    }

    public abstract int k();

    public List<m> l() {
        return Collections.unmodifiableList(r());
    }

    @Override // 
    public m m() {
        m mVarN = n(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(mVarN);
        while (!linkedList.isEmpty()) {
            m mVar = (m) linkedList.remove();
            int iK = mVar.k();
            for (int i = 0; i < iK; i++) {
                List<m> listR = mVar.r();
                m mVarN2 = listR.get(i).n(mVar);
                listR.set(i, mVarN2);
                linkedList.add(mVarN2);
            }
        }
        return mVarN;
    }

    protected m n(m mVar) {
        try {
            m mVar2 = (m) super.clone();
            mVar2.a = mVar;
            mVar2.b = mVar == null ? 0 : this.b;
            return mVar2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract void o(String str);

    public abstract m p();

    protected abstract List<m> r();

    public boolean s(String str) {
        zp0.b.i(str);
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (e().v(strSubstring) && !a(strSubstring).equals("")) {
                return true;
            }
        }
        return e().v(str);
    }

    protected abstract boolean t();

    public String toString() {
        return z();
    }

    public boolean u() {
        return this.a != null;
    }

    protected void v(Appendable appendable, int i, f.a aVar) throws IOException {
        appendable.append('\n').append(aq0.b.l(i * aVar.g()));
    }

    public m w() {
        m mVar = this.a;
        if (mVar == null) {
            return null;
        }
        List<m> listR = mVar.r();
        int i = this.b + 1;
        if (listR.size() > i) {
            return listR.get(i);
        }
        return null;
    }

    public abstract String x();

    void y() {
    }

    public String z() {
        StringBuilder sbB = aq0.b.b();
        C(sbB);
        return aq0.b.m(sbB);
    }
}
