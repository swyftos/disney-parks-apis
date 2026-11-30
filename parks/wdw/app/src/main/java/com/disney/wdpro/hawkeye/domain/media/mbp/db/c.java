package com.disney.wdpro.hawkeye.domain.media.mbp.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.e;
import androidx.room.f0;
import androidx.room.k;
import androidx.room.r0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;
import r9.g;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements com.disney.wdpro.hawkeye.domain.media.mbp.db.b {
    private final f0 __db;
    private HawkeyeTokenListConverter __hawkeyeTokenListConverter;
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
                gVar.P(1, hawkeyeMagicBandPlusTokens.getVid());
            }
            String strB = c.this.e().b(hawkeyeMagicBandPlusTokens.b());
            if (strB == null) {
                gVar.h(2);
            } else {
                gVar.P(2, strB);
            }
            gVar.f(3, hawkeyeMagicBandPlusTokens.getExpirationTimestamp());
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `mbp_tokens` (`vid`,`token_list`,`expiration_time`) VALUES (?,?,?)";
        }
    }

    class b implements Callable<List<Long>> {
        final /* synthetic */ List val$mbpTokens;

        b(List list) {
            this.val$mbpTokens = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            c.this.__db.beginTransaction();
            try {
                List<Long> listInsertAndReturnIdsList = c.this.__insertionAdapterOfHawkeyeMagicBandPlusTokens.insertAndReturnIdsList(this.val$mbpTokens);
                c.this.__db.setTransactionSuccessful();
                return listInsertAndReturnIdsList;
            } finally {
                c.this.__db.endTransaction();
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.media.mbp.db.c$c, reason: collision with other inner class name */
    class CallableC0031c implements Callable<List<HawkeyeMagicBandPlusTokens>> {
        final /* synthetic */ r0 val$_statement;

        CallableC0031c(r0 r0Var) {
            this.val$_statement = r0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<HawkeyeMagicBandPlusTokens> call() throws Exception {
            Cursor cursorI = m9.c.i(c.this.__db, this.val$_statement, false, (CancellationSignal) null);
            try {
                int iD = m9.b.d(cursorI, "vid");
                int iD2 = m9.b.d(cursorI, "token_list");
                int iD3 = m9.b.d(cursorI, "expiration_time");
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    arrayList.add(new HawkeyeMagicBandPlusTokens(cursorI.isNull(iD) ? null : cursorI.getString(iD), c.this.e().a(cursorI.isNull(iD2) ? null : cursorI.getString(iD2)), cursorI.getLong(iD3)));
                }
                return arrayList;
            } finally {
                cursorI.close();
                this.val$_statement.release();
            }
        }
    }

    public c(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfHawkeyeMagicBandPlusTokens = new a(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized HawkeyeTokenListConverter e() {
        try {
            if (this.__hawkeyeTokenListConverter == null) {
                this.__hawkeyeTokenListConverter = (HawkeyeTokenListConverter) this.__db.getTypeConverter(HawkeyeTokenListConverter.class);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.__hawkeyeTokenListConverter;
    }

    public static List<Class<?>> f() {
        return Arrays.asList(HawkeyeTokenListConverter.class);
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.db.b
    public Object a(List<HawkeyeMagicBandPlusTokens> list, Continuation<? super List<Long>> continuation) {
        return e.c(this.__db, true, new b(list), continuation);
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.db.b
    public Object getAll(Continuation<? super List<HawkeyeMagicBandPlusTokens>> continuation) {
        r0 r0VarA = r0.a("select * from mbp_tokens", 0);
        return e.b(this.__db, false, m9.c.a(), new CallableC0031c(r0VarA), continuation);
    }
}
