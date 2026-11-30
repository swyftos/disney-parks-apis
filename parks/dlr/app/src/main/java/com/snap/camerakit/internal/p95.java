package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p95 extends sm1 {
    private static final p95 DEFAULT_INSTANCE;
    public static final int MAX_SEQUENCE_ID_ON_INSTANCE_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int SERVER_ALL_UPDATE_EVENTS_FIELD_NUMBER = 2;
    public static final int SERVER_EVENTS_FIELD_NUMBER = 4;
    public static final int SERVER_UPLOAD_TS_FIELD_NUMBER = 1;
    private long maxSequenceIdOnInstance_;
    private b75 serverAllUpdateEvents_;
    private b75 serverEvents_;
    private double serverUploadTs_;

    static {
        p95 p95Var = new p95();
        DEFAULT_INSTANCE = p95Var;
        sm1.j(p95.class, p95Var);
    }

    public p95() {
        mz mzVar = mz.d;
        this.serverAllUpdateEvents_ = mzVar;
        this.serverEvents_ = mzVar;
    }

    public static void s(p95 p95Var, ArrayList arrayList) {
        b75 b75Var = p95Var.serverEvents_;
        if (!((a91) b75Var).a) {
            int size = b75Var.size();
            p95Var.serverEvents_ = b75Var.c(size == 0 ? 10 : size * 2);
        }
        t40.d(arrayList, p95Var.serverEvents_);
    }

    public static pz4 u() {
        return (pz4) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp4.a[lc1Var.ordinal()]) {
            case 1:
                return new p95();
            case 2:
                return new pz4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0000\u0002\u001b\u0003\u0003\u0004\u001b", new Object[]{"serverUploadTs_", "serverAllUpdateEvents_", m91.class, "maxSequenceIdOnInstance_", "serverEvents_", pf4.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (p95.class) {
                    try {
                        l21Var = PARSER;
                        if (l21Var == null) {
                            l21Var = new l21(DEFAULT_INSTANCE);
                            PARSER = l21Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return l21Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
