package bq0;

import org.jsoup.nodes.m;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class f {
    public static e.a a(e eVar, m mVar) {
        m mVarJ = mVar;
        int i = 0;
        while (mVarJ != null) {
            e.a aVarB = eVar.b(mVarJ, i);
            if (aVarB == e.a.STOP) {
                return aVarB;
            }
            if (aVarB != e.a.CONTINUE || mVarJ.k() <= 0) {
                while (mVarJ.w() == null && i > 0) {
                    e.a aVar = e.a.CONTINUE;
                    if ((aVarB == aVar || aVarB == e.a.SKIP_CHILDREN) && (aVarB = eVar.a(mVarJ, i)) == e.a.STOP) {
                        return aVarB;
                    }
                    m mVarI = mVarJ.I();
                    i--;
                    if (aVarB == e.a.REMOVE) {
                        mVarJ.L();
                    }
                    aVarB = aVar;
                    mVarJ = mVarI;
                }
                if ((aVarB == e.a.CONTINUE || aVarB == e.a.SKIP_CHILDREN) && (aVarB = eVar.a(mVarJ, i)) == e.a.STOP) {
                    return aVarB;
                }
                if (mVarJ == mVar) {
                    return aVarB;
                }
                m mVarW = mVarJ.w();
                if (aVarB == e.a.REMOVE) {
                    mVarJ.L();
                }
                mVarJ = mVarW;
            } else {
                mVarJ = mVarJ.j(0);
                i++;
            }
        }
        return e.a.CONTINUE;
    }

    public static void b(g gVar, m mVar) {
        m mVarJ = mVar;
        int i = 0;
        while (mVarJ != null) {
            gVar.b(mVarJ, i);
            if (mVarJ.k() > 0) {
                mVarJ = mVarJ.j(0);
                i++;
            } else {
                while (mVarJ.w() == null && i > 0) {
                    gVar.a(mVarJ, i);
                    mVarJ = mVarJ.I();
                    i--;
                }
                gVar.a(mVarJ, i);
                if (mVarJ == mVar) {
                    return;
                } else {
                    mVarJ = mVarJ.w();
                }
            }
        }
    }
}
