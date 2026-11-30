package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class la5 extends sm1 {
    public static final int ASSET_MANIFEST_FIELD_NUMBER = 5;
    public static final int DEFAULT_HINT_ID_FIELD_NUMBER = 6;
    private static final la5 DEFAULT_INSTANCE;
    public static final int HINT_TRANSLATIONS_FIELD_NUMBER = 7;
    public static final int ICON_URL_BOLT_FIELD_NUMBER = 9;
    public static final int ICON_URL_FIELD_NUMBER = 3;
    public static final int LNS_SHA256_FIELD_NUMBER = 2;
    public static final int LNS_URL_BOLT_FIELD_NUMBER = 8;
    public static final int LNS_URL_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER = null;
    public static final int PREVIEW_FIELD_NUMBER = 4;
    private x13 preview_;
    private wo hintTranslations_ = wo.b;
    private String lnsUrl_ = Utils.Str.EMPTY_STRING;
    private String lnsSha256_ = Utils.Str.EMPTY_STRING;
    private String iconUrl_ = Utils.Str.EMPTY_STRING;
    private b75 assetManifest_ = mz.d;
    private String defaultHintId_ = Utils.Str.EMPTY_STRING;
    private String lnsUrlBolt_ = Utils.Str.EMPTY_STRING;
    private String iconUrlBolt_ = Utils.Str.EMPTY_STRING;

    static {
        la5 la5Var = new la5();
        DEFAULT_INSTANCE = la5Var;
        sm1.j(la5.class, la5Var);
    }

    public static la5 v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.lnsUrl_;
    }

    public final String B() {
        return this.lnsUrlBolt_;
    }

    public final x13 C() {
        x13 x13Var = this.preview_;
        return x13Var == null ? x13.t() : x13Var;
    }

    public final boolean D() {
        return this.preview_ != null;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ng4.a[lc1Var.ordinal()]) {
            case 1:
                return new la5();
            case 2:
                return new mq4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0001\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\t\u0005\u001b\u0006Ȉ\u00072\bȈ\tȈ", new Object[]{"lnsUrl_", "lnsSha256_", "iconUrl_", "preview_", "assetManifest_", ok.class, "defaultHintId_", "hintTranslations_", m05.a, "lnsUrlBolt_", "iconUrlBolt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (la5.class) {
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

    public final b75 t() {
        return this.assetManifest_;
    }

    public final String u() {
        return this.defaultHintId_;
    }

    public final Map w() {
        return Collections.unmodifiableMap(this.hintTranslations_);
    }

    public final String x() {
        return this.iconUrl_;
    }

    public final String y() {
        return this.iconUrlBolt_;
    }

    public final String z() {
        return this.lnsSha256_;
    }
}
