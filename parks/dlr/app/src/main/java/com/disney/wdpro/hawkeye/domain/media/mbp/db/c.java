package com.disney.wdpro.hawkeye.domain.media.mbp.db;

import androidx.room.f0;
import androidx.room.k;
import java.util.Arrays;
import java.util.List;
import r9.g;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements b {
    private final f0 __db;
    private d __hawkeyeTokenListConverter;
    private final k<HawkeyeMagicBandPlusTokens> __insertionAdapterOfHawkeyeMagicBandPlusTokens;

    class a extends k<HawkeyeMagicBandPlusTokens> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeMagicBandPlusTokens hawkeyeMagicBandPlusTokens) {
            if (hawkeyeMagicBandPlusTokens.getVid() == null) {
                gVar.h(1);
            } else {
                gVar.N(1, hawkeyeMagicBandPlusTokens.getVid());
            }
            String strA = c.this.b().a(hawkeyeMagicBandPlusTokens.b());
            if (strA == null) {
                gVar.h(2);
            } else {
                gVar.N(2, strA);
            }
            gVar.f(3, hawkeyeMagicBandPlusTokens.getExpirationTimestamp());
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `mbp_tokens` (`vid`,`token_list`,`expiration_time`) VALUES (?,?,?)";
        }
    }

    public c(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfHawkeyeMagicBandPlusTokens = new a(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized d b() {
        try {
            if (this.__hawkeyeTokenListConverter == null) {
                this.__hawkeyeTokenListConverter = (d) this.__db.getTypeConverter(d.class);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.__hawkeyeTokenListConverter;
    }

    public static List<Class<?>> c() {
        return Arrays.asList(d.class);
    }
}
