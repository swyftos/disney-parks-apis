package la0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes30.dex */
@Singleton
@Instrumented
public class m0 implements la0.d, ma0.b, la0.c {
    private static final ba0.c f = ba0.c.b("proto");
    private final t0 a;
    private final na0.a b;
    private final na0.a c;
    private final e d;
    private final Provider<String> e;

    interface b<T, U> {
        U apply(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {
        final String a;
        final String b;

        private c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    interface d<T> {
        T a();
    }

    @Inject
    m0(na0.a aVar, na0.a aVar2, e eVar, t0 t0Var, @Named("PACKAGE_NAME") Provider<String> provider) {
        this.a = t0Var;
        this.b = aVar;
        this.c = aVar2;
        this.d = eVar;
        this.e = provider;
    }

    private List<k> A1(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                da0.i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.a, cVar.b);
                }
                listIterator.set(k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    public static /* synthetic */ Object E(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.c(cursor.getInt(0), ga0.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ SQLiteDatabase F(Throwable th) {
        throw new ma0.a("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Object H(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.c(cursor.getInt(0), ga0.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Long H0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    private List<k> H1(SQLiteDatabase sQLiteDatabase, final da0.o oVar, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lS1 = s1(sQLiteDatabase, oVar);
        if (lS1 == null) {
            return arrayList;
        }
        String[] strArr = {"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"};
        String[] strArr2 = {lS1.toString()};
        String strValueOf = String.valueOf(i);
        d2(sQLiteDatabase == null ? sQLiteDatabase.query("events", strArr, "context_id = ?", strArr2, null, null, null, strValueOf) : SQLiteInstrumentation.query(sQLiteDatabase, "events", strArr, "context_id = ?", strArr2, (String) null, (String) null, (String) null, strValueOf), new b() { // from class: la0.x
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.u0(this.a, arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ ga0.f I0(final long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = new String[0];
        return (ga0.f) d2(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr), new b() { // from class: la0.d0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.l(j, (Cursor) obj);
            }
        });
    }

    private Map<Long, Set<c>> J1(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        String[] strArr = {"event_id", "name", "value"};
        String string = sb.toString();
        d2(sQLiteDatabase == null ? sQLiteDatabase.query("event_metadata", strArr, string, null, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", strArr, string, (String[]) null, (String) null, (String) null, (String) null), new b() { // from class: la0.z
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.o0(map, (Cursor) obj);
            }
        });
        return map;
    }

    public static /* synthetic */ Object K(final m0 m0Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        d2(SQLiteInstrumentation.rawQuery(sQLiteDatabase, str2, (String[]) null), new b() { // from class: la0.v
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.E(this.a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private static byte[] K1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private ga0.c.b L0(int i) {
        ga0.c.b bVar = ga0.c.b.REASON_UNKNOWN;
        if (i == bVar.getNumber()) {
            return bVar;
        }
        ga0.c.b bVar2 = ga0.c.b.MESSAGE_TOO_OLD;
        if (i == bVar2.getNumber()) {
            return bVar2;
        }
        ga0.c.b bVar3 = ga0.c.b.CACHE_FULL;
        if (i == bVar3.getNumber()) {
            return bVar3;
        }
        ga0.c.b bVar4 = ga0.c.b.PAYLOAD_TOO_BIG;
        if (i == bVar4.getNumber()) {
            return bVar4;
        }
        ga0.c.b bVar5 = ga0.c.b.MAX_RETRIES_REACHED;
        if (i == bVar5.getNumber()) {
            return bVar5;
        }
        ga0.c.b bVar6 = ga0.c.b.INVALID_PAYLOD;
        if (i == bVar6.getNumber()) {
            return bVar6;
        }
        ga0.c.b bVar7 = ga0.c.b.SERVER_ERROR;
        if (i == bVar7.getNumber()) {
            return bVar7;
        }
        ha0.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    public static /* synthetic */ Boolean M(m0 m0Var, da0.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lS1 = m0Var.s1(sQLiteDatabase, oVar);
        if (lS1 == null) {
            return Boolean.FALSE;
        }
        SQLiteDatabase sQLiteDatabaseH1 = m0Var.h1();
        String[] strArr = {lS1.toString()};
        return (Boolean) d2(sQLiteDatabaseH1 == null ? sQLiteDatabaseH1.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseH1, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr), new b() { // from class: la0.u
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private void N0(final SQLiteDatabase sQLiteDatabase) {
        Z1(new d() { // from class: la0.l
            @Override // la0.m0.d
            public final Object a() {
                return m0.i0(sQLiteDatabase);
            }
        }, new b() { // from class: la0.w
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.m0((Throwable) obj);
            }
        });
    }

    public static /* synthetic */ Object Q(long j, da0.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        String[] strArr = {oVar.b(), String.valueOf(oa0.a.a(oVar.d()))};
        if ((sQLiteDatabase == null ? sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabase, "transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr)) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(oa0.a.a(oVar.d())));
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("transport_contexts", null, contentValues);
                return null;
            }
            SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", (String) null, contentValues);
        }
        return null;
    }

    private void Q1(ga0.a.C0037a c0037a, Map<String, List<ga0.c>> map) {
        for (Map.Entry<String, List<ga0.c>> entry : map.entrySet()) {
            c0037a.a(ga0.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private long S0(SQLiteDatabase sQLiteDatabase, da0.o oVar) {
        Long lS1 = s1(sQLiteDatabase, oVar);
        if (lS1 != null) {
            return lS1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(oa0.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase == null ? sQLiteDatabase.insert("transport_contexts", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", (String) null, contentValues);
    }

    public static /* synthetic */ byte[] U(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private byte[] U1(long j) {
        SQLiteDatabase sQLiteDatabaseH1 = h1();
        String[] strArr = {"bytes"};
        String[] strArr2 = {String.valueOf(j)};
        return (byte[]) d2(sQLiteDatabaseH1 == null ? sQLiteDatabaseH1.query("event_payloads", strArr, "event_id = ?", strArr2, null, null, "sequence_num") : SQLiteInstrumentation.query(sQLiteDatabaseH1, "event_payloads", strArr, "event_id = ?", strArr2, (String) null, (String) null, "sequence_num"), new b() { // from class: la0.b0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.U((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List V(SQLiteDatabase sQLiteDatabase) {
        String[] strArr = new String[0];
        return (List) d2(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", strArr), new b() { // from class: la0.k0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.q((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ ga0.a X(m0 m0Var, Map map, ga0.a.C0037a c0037a, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            ga0.c.b bVarL0 = m0Var.L0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(ga0.c.c().c(bVarL0).b(j).a());
        }
        m0Var.Q1(c0037a, map);
        c0037a.e(m0Var.m1());
        c0037a.d(m0Var.j1());
        c0037a.c((String) m0Var.e.get());
        return c0037a.b();
    }

    private <T> T Z1(d<T> dVar, b<Throwable, T> bVar) {
        long time = this.c.getTime();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.c.getTime() >= ((long) this.d.b()) + time) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static ba0.c b2(String str) {
        return str == null ? f : ba0.c.b(str);
    }

    private static String c2(Iterable<k> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<k> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static /* synthetic */ Long d0(m0 m0Var, da0.i iVar, da0.o oVar, SQLiteDatabase sQLiteDatabase) {
        if (m0Var.v1()) {
            m0Var.c(1L, ga0.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jS0 = m0Var.S0(sQLiteDatabase, oVar);
        int iE = m0Var.d.e();
        byte[] bArrA = iVar.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jS0));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase == null ? sQLiteDatabase.insert("events", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase, "events", (String) null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                if (sQLiteDatabase == null) {
                    sQLiteDatabase.insert("event_payloads", null, contentValues2);
                } else {
                    SQLiteInstrumentation.insert(sQLiteDatabase, "event_payloads", (String) null, contentValues2);
                }
            }
        }
        for (Map.Entry<String, String> entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("event_metadata", null, contentValues3);
            } else {
                SQLiteInstrumentation.insert(sQLiteDatabase, "event_metadata", (String) null, contentValues3);
            }
        }
        return Long.valueOf(jInsert);
    }

    static <T> T d2(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object i0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long j0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    private ga0.b j1() {
        return ga0.b.b().b(ga0.e.c().b(g1()).c(e.a.f()).a()).a();
    }

    private long k1() {
        return h1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ ga0.f l(long j, Cursor cursor) {
        cursor.moveToNext();
        return ga0.f.c().c(cursor.getLong(0)).b(j).a();
    }

    private long l1() {
        return h1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ List m(m0 m0Var, da0.o oVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listH1 = m0Var.H1(sQLiteDatabase, oVar, m0Var.d.d());
        for (ba0.e eVar : ba0.e.values()) {
            if (eVar != oVar.d()) {
                int iD = m0Var.d.d() - listH1.size();
                if (iD <= 0) {
                    break;
                }
                listH1.addAll(m0Var.H1(sQLiteDatabase, oVar.f(eVar), iD));
            }
        }
        return m0Var.A1(listH1, m0Var.J1(sQLiteDatabase, listH1));
    }

    public static /* synthetic */ Object m0(Throwable th) {
        throw new ma0.a("Timed out while trying to acquire the lock.", th);
    }

    private ga0.f m1() {
        final long time = this.b.getTime();
        return (ga0.f) u1(new b() { // from class: la0.c0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.I0(time, (SQLiteDatabase) obj);
            }
        });
    }

    public static /* synthetic */ Object n0(String str, ga0.c.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {str, Integer.toString(bVar.getNumber())};
        if (!((Boolean) d2(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr), new b() { // from class: la0.y
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                return null;
            }
            SQLiteInstrumentation.insert(sQLiteDatabase, "log_event_dropped", (String) null, contentValues);
            return null;
        }
        String str2 = "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?";
        String[] strArr2 = {str, Integer.toString(bVar.getNumber())};
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str2, strArr2);
            return null;
        }
        SQLiteInstrumentation.execSQL(sQLiteDatabase, str2, strArr2);
        return null;
    }

    public static /* synthetic */ Object o0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ List q(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(da0.o.a().b(cursor.getString(1)).d(oa0.a.b(cursor.getInt(2))).c(K1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Integer q0(final m0 m0Var, long j, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = {String.valueOf(j)};
        d2(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: la0.s
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.H(this.a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase == null ? sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabase, "events", "timestamp_ms < ?", strArr));
    }

    private Long s1(SQLiteDatabase sQLiteDatabase, da0.o oVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(oa0.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        String[] strArr = {"_id"};
        String string = sb.toString();
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        return (Long) d2(sQLiteDatabase == null ? sQLiteDatabase.query("transport_contexts", strArr, string, strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "transport_contexts", strArr, string, strArr2, (String) null, (String) null, (String) null), new b() { // from class: la0.n
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.j0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object u0(m0 m0Var, List list, da0.o oVar, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            da0.i.a aVarK = da0.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new da0.h(b2(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new da0.h(b2(cursor.getString(4)), m0Var.U1(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j, oVar, aVarK.d()));
        }
        return null;
    }

    private boolean v1() {
        return k1() * l1() >= this.d.f();
    }

    public static /* synthetic */ Object y0(m0 m0Var, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m0Var.b.getTime()).execute();
        return null;
    }

    public static /* synthetic */ ga0.a z0(final m0 m0Var, String str, final Map map, final ga0.a.C0037a c0037a, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = new String[0];
        return (ga0.a) d2(sQLiteDatabase == null ? sQLiteDatabase.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, str, strArr), new b() { // from class: la0.a0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.X(this.a, map, c0037a, (Cursor) obj);
            }
        });
    }

    @Override // la0.d
    public Iterable<k> A(final da0.o oVar) {
        return (Iterable) u1(new b() { // from class: la0.m
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.m(this.a, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // la0.d
    public void D0(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            h1().compileStatement("DELETE FROM events WHERE _id in " + c2(iterable)).execute();
        }
    }

    @Override // la0.d
    public long G(da0.o oVar) {
        SQLiteDatabase sQLiteDatabaseH1 = h1();
        String[] strArr = {oVar.b(), String.valueOf(oa0.a.a(oVar.d()))};
        return ((Long) d2(sQLiteDatabaseH1 == null ? sQLiteDatabaseH1.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseH1, "SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr), new b() { // from class: la0.h0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.H0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // la0.d
    public Iterable<da0.o> O0() {
        return (Iterable) u1(new b() { // from class: la0.g0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.V((SQLiteDatabase) obj);
            }
        });
    }

    @Override // la0.d
    public void R(final da0.o oVar, final long j) {
        u1(new b() { // from class: la0.p
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.Q(j, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // ma0.b
    public <T> T a(ma0.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseH1 = h1();
        N0(sQLiteDatabaseH1);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseH1.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseH1.endTransaction();
        }
    }

    @Override // la0.c
    public void b() {
        u1(new b() { // from class: la0.q
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.y0(this.a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // la0.c
    public void c(final long j, final ga0.c.b bVar, final String str) {
        u1(new b() { // from class: la0.r
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.n0(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    long g1() {
        return k1() * l1();
    }

    SQLiteDatabase h1() {
        final t0 t0Var = this.a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) Z1(new d() { // from class: la0.e0
            @Override // la0.m0.d
            public final Object a() {
                return t0Var.getWritableDatabase();
            }
        }, new b() { // from class: la0.f0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.F((Throwable) obj);
            }
        });
    }

    @Override // la0.c
    public ga0.a n() {
        final ga0.a.C0037a c0037aE = ga0.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (ga0.a) u1(new b() { // from class: la0.t
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.z0(this.a, str, map, c0037aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // la0.d
    public void p1(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + c2(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            u1(new b() { // from class: la0.l0
                @Override // la0.m0.b
                public final Object apply(Object obj) {
                    return m0.K(this.a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // la0.d
    public int r() {
        final long time = this.b.getTime() - this.d.c();
        return ((Integer) u1(new b() { // from class: la0.j0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.q0(this.a, time, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // la0.d
    public boolean s(final da0.o oVar) {
        return ((Boolean) u1(new b() { // from class: la0.o
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.M(this.a, oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    <T> T u1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseH1 = h1();
        sQLiteDatabaseH1.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseH1);
            sQLiteDatabaseH1.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseH1.endTransaction();
        }
    }

    @Override // la0.d
    public k w(final da0.o oVar, final da0.i iVar) {
        ha0.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) u1(new b() { // from class: la0.i0
            @Override // la0.m0.b
            public final Object apply(Object obj) {
                return m0.d0(this.a, iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, oVar, iVar);
    }
}
