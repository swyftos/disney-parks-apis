package ur0;

import org.jsoup.nodes.m;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    public static e.a a(e eVar, m mVar) {
        m mVarH = mVar;
        int i = 0;
        while (mVarH != null) {
            e.a aVarB = eVar.b(mVarH, i);
            if (aVarB == e.a.STOP) {
                return aVarB;
            }
            if (aVarB != e.a.CONTINUE || mVarH.i() <= 0) {
                while (mVarH.v() == null && i > 0) {
                    e.a aVar = e.a.CONTINUE;
                    if ((aVarB == aVar || aVarB == e.a.SKIP_CHILDREN) && (aVarB = eVar.a(mVarH, i)) == e.a.STOP) {
                        return aVarB;
                    }
                    m mVarE = mVarH.E();
                    i--;
                    if (aVarB == e.a.REMOVE) {
                        mVarH.I();
                    }
                    aVarB = aVar;
                    mVarH = mVarE;
                }
                if ((aVarB == e.a.CONTINUE || aVarB == e.a.SKIP_CHILDREN) && (aVarB = eVar.a(mVarH, i)) == e.a.STOP) {
                    return aVarB;
                }
                if (mVarH == mVar) {
                    return aVarB;
                }
                m mVarV = mVarH.v();
                if (aVarB == e.a.REMOVE) {
                    mVarH.I();
                }
                mVarH = mVarV;
            } else {
                mVarH = mVarH.h(0);
                i++;
            }
        }
        return e.a.CONTINUE;
    }

    public static void b(g gVar, m mVar) {
        m mVarH = mVar;
        int i = 0;
        while (mVarH != null) {
            gVar.b(mVarH, i);
            if (mVarH.i() > 0) {
                mVarH = mVarH.h(0);
                i++;
            } else {
                while (mVarH.v() == null && i > 0) {
                    gVar.a(mVarH, i);
                    mVarH = mVarH.E();
                    i--;
                }
                gVar.a(mVarH, i);
                if (mVarH == mVar) {
                    return;
                } else {
                    mVarH = mVarH.v();
                }
            }
        }
    }
}
