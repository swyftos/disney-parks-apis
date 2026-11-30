package d90;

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

/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Instrumented
public class m0 implements d90.d, e90.b, d90.c {
    private static final t80.c f = t80.c.b("proto");
    private final t0 a;
    private final f90.a b;
    private final f90.a c;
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
    m0(f90.a aVar, f90.a aVar2, e eVar, t0 t0Var, @Named("PACKAGE_NAME") Provider<String> provider) {
        this.a = t0Var;
        this.b = aVar;
        this.c = aVar2;
        this.d = eVar;
        this.e = provider;
    }

    public static /* synthetic */ y80.f A0(final long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = new String[0];
        return (y80.f) Q1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr), new b() { // from class: d90.d0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.m(j, (Cursor) obj);
            }
        });
    }

    private void A1(y80.a.C0015a c0015a, Map<String, List<y80.c>> map) {
        for (Map.Entry<String, List<y80.c>> entry : map.entrySet()) {
            c0015a.a(y80.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] B1(long j) {
        SQLiteDatabase sQLiteDatabaseS0 = S0();
        String[] strArr = {"bytes"};
        String[] strArr2 = {String.valueOf(j)};
        return (byte[]) Q1(sQLiteDatabaseS0 == null ? sQLiteDatabaseS0.query("event_payloads", strArr, "event_id = ?", strArr2, null, null, "sequence_num") : SQLiteInstrumentation.query(sQLiteDatabaseS0, "event_payloads", strArr, "event_id = ?", strArr2, (String) null, (String) null, "sequence_num"), new b() { // from class: d90.b0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.Q((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ SQLiteDatabase D(Throwable th) {
        throw new e90.a("Timed out while trying to open db.", th);
    }

    private <T> T E1(d<T> dVar, b<Throwable, T> bVar) {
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

    public static /* synthetic */ Object H(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.c(cursor.getInt(0), y80.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    private static t80.c H1(String str) {
        return str == null ? f : t80.c.b(str);
    }

    private y80.c.b J0(int i) {
        y80.c.b bVar = y80.c.b.REASON_UNKNOWN;
        if (i == bVar.getNumber()) {
            return bVar;
        }
        y80.c.b bVar2 = y80.c.b.MESSAGE_TOO_OLD;
        if (i == bVar2.getNumber()) {
            return bVar2;
        }
        y80.c.b bVar3 = y80.c.b.CACHE_FULL;
        if (i == bVar3.getNumber()) {
            return bVar3;
        }
        y80.c.b bVar4 = y80.c.b.PAYLOAD_TOO_BIG;
        if (i == bVar4.getNumber()) {
            return bVar4;
        }
        y80.c.b bVar5 = y80.c.b.MAX_RETRIES_REACHED;
        if (i == bVar5.getNumber()) {
            return bVar5;
        }
        y80.c.b bVar6 = y80.c.b.INVALID_PAYLOD;
        if (i == bVar6.getNumber()) {
            return bVar6;
        }
        y80.c.b bVar7 = y80.c.b.SERVER_ERROR;
        if (i == bVar7.getNumber()) {
            return bVar7;
        }
        z80.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    public static /* synthetic */ Object K(final m0 m0Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        Q1(SQLiteInstrumentation.rawQuery(sQLiteDatabase, str2, (String[]) null), new b() { // from class: d90.v
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.w(this.a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private void K0(final SQLiteDatabase sQLiteDatabase) {
        E1(new d() { // from class: d90.l
            @Override // d90.m0.d
            public final Object a() {
                return m0.c0(sQLiteDatabase);
            }
        }, new b() { // from class: d90.w
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.j0((Throwable) obj);
            }
        });
    }

    private long N0(SQLiteDatabase sQLiteDatabase, v80.o oVar) {
        Long lN1 = n1(sQLiteDatabase, oVar);
        if (lN1 != null) {
            return lN1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(g90.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase == null ? sQLiteDatabase.insert("transport_contexts", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", (String) null, contentValues);
    }

    public static /* synthetic */ Boolean O(m0 m0Var, v80.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lN1 = m0Var.n1(sQLiteDatabase, oVar);
        if (lN1 == null) {
            return Boolean.FALSE;
        }
        SQLiteDatabase sQLiteDatabaseS0 = m0Var.S0();
        String[] strArr = {lN1.toString()};
        return (Boolean) Q1(sQLiteDatabaseS0 == null ? sQLiteDatabaseS0.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseS0, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr), new b() { // from class: d90.u
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private static String O1(Iterable<k> iterable) {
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

    public static /* synthetic */ Object P(long j, v80.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        String[] strArr = {oVar.b(), String.valueOf(g90.a.a(oVar.d()))};
        if ((sQLiteDatabase == null ? sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabase, "transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr)) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(g90.a.a(oVar.d())));
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("transport_contexts", null, contentValues);
                return null;
            }
            SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", (String) null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] Q(Cursor cursor) {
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

    static <T> T Q1(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ List V(SQLiteDatabase sQLiteDatabase) {
        String[] strArr = new String[0];
        return (List) Q1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", strArr), new b() { // from class: d90.k0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.u((Cursor) obj);
            }
        });
    }

    private y80.b V0() {
        return y80.b.b().b(y80.e.c().b(P0()).c(e.a.f()).a()).a();
    }

    public static /* synthetic */ y80.a W(m0 m0Var, Map map, y80.a.C0015a c0015a, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            y80.c.b bVarJ0 = m0Var.J0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(y80.c.c().c(bVarJ0).b(j).a());
        }
        m0Var.A1(c0015a, map);
        c0015a.e(m0Var.m1());
        c0015a.d(m0Var.V0());
        c0015a.c((String) m0Var.e.get());
        return c0015a.b();
    }

    public static /* synthetic */ Long b0(m0 m0Var, v80.i iVar, v80.o oVar, SQLiteDatabase sQLiteDatabase) {
        if (m0Var.q1()) {
            m0Var.c(1L, y80.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jN0 = m0Var.N0(sQLiteDatabase, oVar);
        int iE = m0Var.d.e();
        byte[] bArrA = iVar.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jN0));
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

    public static /* synthetic */ Object c0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    private long c1() {
        return S0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ Long d0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object j0(Throwable th) {
        throw new e90.a("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object k0(String str, y80.c.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {str, Integer.toString(bVar.getNumber())};
        if (!((Boolean) Q1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr), new b() { // from class: d90.y
            @Override // d90.m0.b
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

    private long l1() {
        return S0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ y80.f m(long j, Cursor cursor) {
        cursor.moveToNext();
        return y80.f.c().c(cursor.getLong(0)).b(j).a();
    }

    private y80.f m1() {
        final long time = this.b.getTime();
        return (y80.f) p1(new b() { // from class: d90.c0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.A0(time, (SQLiteDatabase) obj);
            }
        });
    }

    public static /* synthetic */ Object n0(Map map, Cursor cursor) {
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

    private Long n1(SQLiteDatabase sQLiteDatabase, v80.o oVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(g90.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        String[] strArr = {"_id"};
        String string = sb.toString();
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        return (Long) Q1(sQLiteDatabase == null ? sQLiteDatabase.query("transport_contexts", strArr, string, strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "transport_contexts", strArr, string, strArr2, (String) null, (String) null, (String) null), new b() { // from class: d90.n
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.d0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Integer o0(final m0 m0Var, long j, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = {String.valueOf(j)};
        Q1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: d90.s
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.H(this.a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase == null ? sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabase, "events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object p0(m0 m0Var, List list, v80.o oVar, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            v80.i.a aVarK = v80.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new v80.h(H1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new v80.h(H1(cursor.getString(4)), m0Var.B1(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j, oVar, aVarK.d()));
        }
        return null;
    }

    public static /* synthetic */ List q(m0 m0Var, v80.o oVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listT1 = m0Var.t1(sQLiteDatabase, oVar, m0Var.d.d());
        for (t80.e eVar : t80.e.values()) {
            if (eVar != oVar.d()) {
                int iD = m0Var.d.d() - listT1.size();
                if (iD <= 0) {
                    break;
                }
                listT1.addAll(m0Var.t1(sQLiteDatabase, oVar.f(eVar), iD));
            }
        }
        return m0Var.r1(listT1, m0Var.v1(sQLiteDatabase, listT1));
    }

    private boolean q1() {
        return c1() * l1() >= this.d.f();
    }

    public static /* synthetic */ Object r0(m0 m0Var, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m0Var.b.getTime()).execute();
        return null;
    }

    private List<k> r1(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                v80.i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.a, cVar.b);
                }
                listIterator.set(k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    private List<k> t1(SQLiteDatabase sQLiteDatabase, final v80.o oVar, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lN1 = n1(sQLiteDatabase, oVar);
        if (lN1 == null) {
            return arrayList;
        }
        String[] strArr = {"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"};
        String[] strArr2 = {lN1.toString()};
        String strValueOf = String.valueOf(i);
        Q1(sQLiteDatabase == null ? sQLiteDatabase.query("events", strArr, "context_id = ?", strArr2, null, null, null, strValueOf) : SQLiteInstrumentation.query(sQLiteDatabase, "events", strArr, "context_id = ?", strArr2, (String) null, (String) null, (String) null, strValueOf), new b() { // from class: d90.x
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.p0(this.a, arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ List u(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(v80.o.a().b(cursor.getString(1)).d(g90.a.b(cursor.getInt(2))).c(y1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ y80.a v0(final m0 m0Var, String str, final Map map, final y80.a.C0015a c0015a, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = new String[0];
        return (y80.a) Q1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, str, strArr), new b() { // from class: d90.a0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.W(this.a, map, c0015a, (Cursor) obj);
            }
        });
    }

    private Map<Long, Set<c>> v1(SQLiteDatabase sQLiteDatabase, List<k> list) {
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
        Q1(sQLiteDatabase == null ? sQLiteDatabase.query("event_metadata", strArr, string, null, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", strArr, string, (String[]) null, (String) null, (String) null, (String) null), new b() { // from class: d90.z
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.n0(map, (Cursor) obj);
            }
        });
        return map;
    }

    public static /* synthetic */ Object w(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.c(cursor.getInt(0), y80.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    private static byte[] y1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static /* synthetic */ Long z0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    @Override // d90.d
    public void E0(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            S0().compileStatement("DELETE FROM events WHERE _id in " + O1(iterable)).execute();
        }
    }

    @Override // d90.d
    public long F(v80.o oVar) {
        SQLiteDatabase sQLiteDatabaseS0 = S0();
        String[] strArr = {oVar.b(), String.valueOf(g90.a.a(oVar.d()))};
        return ((Long) Q1(sQLiteDatabaseS0 == null ? sQLiteDatabaseS0.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseS0, "SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr), new b() { // from class: d90.h0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.z0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // d90.d
    public k I(final v80.o oVar, final v80.i iVar) {
        z80.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) p1(new b() { // from class: d90.i0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.b0(this.a, iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, oVar, iVar);
    }

    long P0() {
        return c1() * l1();
    }

    @Override // d90.d
    public Iterable<v80.o> Q0() {
        return (Iterable) p1(new b() { // from class: d90.g0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.V((SQLiteDatabase) obj);
            }
        });
    }

    @Override // d90.d
    public void S(final v80.o oVar, final long j) {
        p1(new b() { // from class: d90.p
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.P(j, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    SQLiteDatabase S0() {
        final t0 t0Var = this.a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) E1(new d() { // from class: d90.e0
            @Override // d90.m0.d
            public final Object a() {
                return t0Var.getWritableDatabase();
            }
        }, new b() { // from class: d90.f0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.D((Throwable) obj);
            }
        });
    }

    @Override // d90.d
    public boolean U(final v80.o oVar) {
        return ((Boolean) p1(new b() { // from class: d90.o
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.O(this.a, oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // e90.b
    public <T> T a(e90.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseS0 = S0();
        K0(sQLiteDatabaseS0);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseS0.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseS0.endTransaction();
        }
    }

    @Override // d90.c
    public void b() {
        p1(new b() { // from class: d90.q
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.r0(this.a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // d90.c
    public void c(final long j, final y80.c.b bVar, final String str) {
        p1(new b() { // from class: d90.r
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.k0(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // d90.d
    public Iterable<k> f1(final v80.o oVar) {
        return (Iterable) p1(new b() { // from class: d90.m
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.q(this.a, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // d90.c
    public y80.a n() {
        final y80.a.C0015a c0015aE = y80.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (y80.a) p1(new b() { // from class: d90.t
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.v0(this.a, str, map, c0015aE, (SQLiteDatabase) obj);
            }
        });
    }

    <T> T p1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseS0 = S0();
        sQLiteDatabaseS0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseS0);
            sQLiteDatabaseS0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseS0.endTransaction();
        }
    }

    @Override // d90.d
    public int r() {
        final long time = this.b.getTime() - this.d.c();
        return ((Integer) p1(new b() { // from class: d90.j0
            @Override // d90.m0.b
            public final Object apply(Object obj) {
                return m0.o0(this.a, time, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // d90.d
    public void u1(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + O1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            p1(new b() { // from class: d90.l0
                @Override // d90.m0.b
                public final Object apply(Object obj) {
                    return m0.K(this.a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }
}
