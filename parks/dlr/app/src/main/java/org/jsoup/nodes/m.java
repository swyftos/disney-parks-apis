package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public abstract class m implements Cloneable {
    m a;
    int b;

    private static class a implements eq0.g {
        private Appendable a;
        private f.a b;

        a(Appendable appendable, f.a aVar) {
            this.a = appendable;
            this.b = aVar;
            aVar.h();
        }

        @Override // eq0.g
        public void a(m mVar, int i) {
            if (mVar.w().equals("#text")) {
                return;
            }
            try {
                mVar.B(this.a, i, this.b);
            } catch (IOException e) {
                throw new bq0.b(e);
            }
        }

        @Override // eq0.g
        public void b(m mVar, int i) {
            try {
                mVar.A(this.a, i, this.b);
            } catch (IOException e) {
                throw new bq0.b(e);
            }
        }
    }

    protected m() {
    }

    private void I(int i) {
        List<m> listP = p();
        while (i < listP.size()) {
            listP.get(i).R(i);
            i++;
        }
    }

    abstract void A(Appendable appendable, int i, f.a aVar) throws IOException;

    abstract void B(Appendable appendable, int i, f.a aVar) throws IOException;

    public f C() {
        m mVarO = O();
        if (mVarO instanceof f) {
            return (f) mVarO;
        }
        return null;
    }

    public m E() {
        return this.a;
    }

    public final m F() {
        return this.a;
    }

    public m G() {
        m mVar = this.a;
        if (mVar != null && this.b > 0) {
            return mVar.p().get(this.b - 1);
        }
        return null;
    }

    public void J() {
        cq0.b.i(this.a);
        this.a.K(this);
    }

    protected void K(m mVar) {
        cq0.b.c(mVar.a == this);
        int i = mVar.b;
        p().remove(i);
        I(i);
        mVar.a = null;
    }

    protected void L(m mVar) {
        mVar.Q(this);
    }

    protected void M(m mVar, m mVar2) {
        cq0.b.c(mVar.a == this);
        cq0.b.i(mVar2);
        m mVar3 = mVar2.a;
        if (mVar3 != null) {
            mVar3.K(mVar2);
        }
        int i = mVar.b;
        p().set(i, mVar2);
        mVar2.a = this;
        mVar2.R(i);
        mVar.a = null;
    }

    public void N(m mVar) {
        cq0.b.i(mVar);
        cq0.b.i(this.a);
        this.a.M(this, mVar);
    }

    public m O() {
        while (true) {
            m mVar = this.a;
            if (mVar == null) {
                return this;
            }
            this = mVar;
        }
    }

    public void P(String str) {
        cq0.b.i(str);
        n(str);
    }

    protected void Q(m mVar) {
        cq0.b.i(mVar);
        m mVar2 = this.a;
        if (mVar2 != null) {
            mVar2.K(this);
        }
        this.a = mVar;
    }

    protected void R(int i) {
        this.b = i;
    }

    public int S() {
        return this.b;
    }

    public List<m> T() {
        m mVar = this.a;
        if (mVar == null) {
            return Collections.EMPTY_LIST;
        }
        List<m> listP = mVar.p();
        ArrayList arrayList = new ArrayList(listP.size() - 1);
        for (m mVar2 : listP) {
            if (mVar2 != this) {
                arrayList.add(mVar2);
            }
        }
        return arrayList;
    }

    public String a(String str) {
        cq0.b.g(str);
        return !r(str) ? "" : dq0.b.n(f(), c(str));
    }

    protected void b(int i, m... mVarArr) {
        cq0.b.i(mVarArr);
        if (mVarArr.length == 0) {
            return;
        }
        List<m> listP = p();
        m mVarE = mVarArr[0].E();
        if (mVarE == null || mVarE.i() != mVarArr.length) {
            cq0.b.e(mVarArr);
            for (m mVar : mVarArr) {
                L(mVar);
            }
            listP.addAll(i, Arrays.asList(mVarArr));
            I(i);
            return;
        }
        List<m> listJ = mVarE.j();
        int length = mVarArr.length;
        while (true) {
            int i2 = length - 1;
            if (length <= 0 || mVarArr[i2] != listJ.get(i2)) {
                break;
            } else {
                length = i2;
            }
        }
        mVarE.o();
        listP.addAll(i, Arrays.asList(mVarArr));
        int length2 = mVarArr.length;
        while (true) {
            int i3 = length2 - 1;
            if (length2 <= 0) {
                I(i);
                return;
            } else {
                mVarArr[i3].a = this;
                length2 = i3;
            }
        }
    }

    public String c(String str) {
        cq0.b.i(str);
        if (!s()) {
            return "";
        }
        String strR = e().r(str);
        if (strR.length() > 0) {
            return strR;
        }
        return str.startsWith("abs:") ? a(str.substring(4)) : "";
    }

    public m d(String str, String str2) {
        e().F(n.b(this).d().a(str), str2);
        return this;
    }

    public abstract b e();

    public boolean equals(Object obj) {
        return this == obj;
    }

    public abstract String f();

    public m g(m mVar) {
        cq0.b.i(mVar);
        cq0.b.i(this.a);
        this.a.b(this.b, mVar);
        return this;
    }

    public m h(int i) {
        return p().get(i);
    }

    public abstract int i();

    public List<m> j() {
        return Collections.unmodifiableList(p());
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public m g0() {
        m mVarL = l(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(mVarL);
        while (!linkedList.isEmpty()) {
            m mVar = (m) linkedList.remove();
            int i = mVar.i();
            for (int i2 = 0; i2 < i; i2++) {
                List<m> listP = mVar.p();
                m mVarL2 = listP.get(i2).l(mVar);
                listP.set(i2, mVarL2);
                linkedList.add(mVarL2);
            }
        }
        return mVarL;
    }

    protected m l(m mVar) {
        try {
            m mVar2 = (m) super.clone();
            mVar2.a = mVar;
            mVar2.b = mVar == null ? 0 : this.b;
            return mVar2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract void n(String str);

    public abstract m o();

    protected abstract List<m> p();

    public boolean r(String str) {
        cq0.b.i(str);
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (e().t(strSubstring) && !a(strSubstring).equals("")) {
                return true;
            }
        }
        return e().t(str);
    }

    protected abstract boolean s();

    public boolean t() {
        return this.a != null;
    }

    public String toString() {
        return y();
    }

    protected void u(Appendable appendable, int i, f.a aVar) throws IOException {
        appendable.append('\n').append(dq0.b.l(i * aVar.f()));
    }

    public m v() {
        m mVar = this.a;
        if (mVar == null) {
            return null;
        }
        List<m> listP = mVar.p();
        int i = this.b + 1;
        if (listP.size() > i) {
            return listP.get(i);
        }
        return null;
    }

    public abstract String w();

    void x() {
    }

    public String y() {
        StringBuilder sbB = dq0.b.b();
        z(sbB);
        return dq0.b.m(sbB);
    }

    protected void z(Appendable appendable) {
        eq0.f.b(new a(appendable, n.a(this)), this);
    }
}
