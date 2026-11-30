package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i9 extends sm1 {
    private static final i9 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 4;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERSION_FIELD_NUMBER = 3;
    public static final int WEB_URL_FIELD_NUMBER = 2;
    private nk4 timestamp_;
    private int type_;
    private String webUrl_ = Utils.Str.EMPTY_STRING;
    private String version_ = Utils.Str.EMPTY_STRING;

    static {
        i9 i9Var = new i9();
        DEFAULT_INSTANCE = i9Var;
        sm1.j(i9.class, i9Var);
    }

    public static vs5 B() {
        return (vs5) DEFAULT_INSTANCE.n();
    }

    public static void s(i9 i9Var) {
        i9Var.getClass();
        i9Var.version_ = "1";
    }

    public static void t(i9 i9Var, r rVar) {
        i9Var.getClass();
        i9Var.type_ = rVar.a();
    }

    public static void u(i9 i9Var, nk4 nk4Var) {
        i9Var.getClass();
        i9Var.timestamp_ = nk4Var;
    }

    public static void v(i9 i9Var, String str) {
        i9Var.getClass();
        i9Var.webUrl_ = str;
    }

    public final String A() {
        return this.webUrl_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (zi5.a[lc1Var.ordinal()]) {
            case 1:
                return new i9();
            case 2:
                return new vs5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004\t", new Object[]{"type_", "webUrl_", "version_", "timestamp_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (i9.class) {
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

    public final nk4 x() {
        nk4 nk4Var = this.timestamp_;
        return nk4Var == null ? nk4.v() : nk4Var;
    }

    public final r y() {
        r rVar;
        int i = this.type_;
        if (i == 0) {
            rVar = r.UNSET;
        } else if (i == 1) {
            rVar = r.TERMS_OF_SERVICE;
        } else if (i != 2) {
            rVar = i != 3 ? null : r.LEARN_MORE;
        } else {
            rVar = r.PRIVACY_POLICY;
        }
        return rVar == null ? r.UNRECOGNIZED : rVar;
    }

    public final String z() {
        return this.version_;
    }
}
