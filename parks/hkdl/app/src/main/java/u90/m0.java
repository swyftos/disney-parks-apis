package u90;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Singleton
@Instrumented
public class m0 implements u90.d, v90.b, u90.c {
    private static final k90.c f = k90.c.b("proto");
    private final t0 a;
    private final w90.a b;
    private final w90.a c;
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
    m0(w90.a aVar, w90.a aVar2, e eVar, t0 t0Var, @Named("PACKAGE_NAME") Provider<String> provider) {
        this.a = t0Var;
        this.b = aVar;
        this.c = aVar2;
        this.d = eVar;
        this.e = provider;
    }

    public static /* synthetic */ Object A(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.f(cursor.getInt(0), p90.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object B(final m0 m0Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        x1(SQLiteInstrumentation.rawQuery(sQLiteDatabase, str2, (String[]) null), new b() { // from class: u90.v
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.s(this.a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean F(m0 m0Var, m90.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lV0 = m0Var.V0(sQLiteDatabase, oVar);
        if (lV0 == null) {
            return Boolean.FALSE;
        }
        SQLiteDatabase sQLiteDatabaseA0 = m0Var.A0();
        String[] strArr = {lV0.toString()};
        return (Boolean) x1(sQLiteDatabaseA0 == null ? sQLiteDatabaseA0.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA0, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr), new b() { // from class: u90.u
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private p90.b J0() {
        return p90.b.b().b(p90.e.c().b(z0()).c(e.a.f()).a()).a();
    }

    private long K0() {
        return A0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ Object M(long j, m90.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        String[] strArr = {oVar.b(), String.valueOf(x90.a.a(oVar.d()))};
        if ((sQLiteDatabase == null ? sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabase, "transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr)) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(x90.a.a(oVar.d())));
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("transport_contexts", null, contentValues);
                return null;
            }
            SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", (String) null, contentValues);
        }
        return null;
    }

    private long M0() {
        return A0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ byte[] O(Cursor cursor) {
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

    public static /* synthetic */ List S(SQLiteDatabase sQLiteDatabase) {
        String[] strArr = new String[0];
        return (List) x1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", strArr), new b() { // from class: u90.k0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.q((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ p90.a T(m0 m0Var, Map map, p90.a.C0047a c0047a, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            p90.c.b bVarT0 = m0Var.t0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p90.c.c().c(bVarT0).b(j).a());
        }
        m0Var.o1(c0047a, map);
        c0047a.e(m0Var.T0());
        c0047a.d(m0Var.J0());
        c0047a.c((String) m0Var.e.get());
        return c0047a.b();
    }

    private p90.f T0() {
        final long jA = this.b.a();
        return (p90.f) f1(new b() { // from class: u90.c0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.q0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long V0(SQLiteDatabase sQLiteDatabase, m90.o oVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(x90.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        String[] strArr = {"_id"};
        String string = sb.toString();
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        return (Long) x1(sQLiteDatabase == null ? sQLiteDatabase.query("transport_contexts", strArr, string, strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "transport_contexts", strArr, string, strArr2, (String) null, (String) null, (String) null), new b() { // from class: u90.n
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.Y((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long W(m0 m0Var, m90.i iVar, m90.o oVar, SQLiteDatabase sQLiteDatabase) {
        if (m0Var.g1()) {
            m0Var.f(1L, p90.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jY0 = m0Var.y0(sQLiteDatabase, oVar);
        int iE = m0Var.d.e();
        byte[] bArrA = iVar.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jY0));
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
            contentValues3.put(APIConstants.JsonKeys.NAME, entry.getKey());
            contentValues3.put(Constants.VALUE, entry.getValue());
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insert("event_metadata", null, contentValues3);
            } else {
                SQLiteInstrumentation.insert(sQLiteDatabase, "event_metadata", (String) null, contentValues3);
            }
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ Object X(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long Y(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object a0(Throwable th) {
        throw new v90.a("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object f0(String str, p90.c.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {str, Integer.toString(bVar.getNumber())};
        if (!((Boolean) x1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", strArr), new b() { // from class: u90.y
            @Override // u90.m0.b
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

    private boolean g1() {
        return K0() * M0() >= this.d.f();
    }

    public static /* synthetic */ Object i0(Map map, Cursor cursor) {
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

    private List<k> i1(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                m90.i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.a, cVar.b);
                }
                listIterator.set(k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    public static /* synthetic */ Integer j0(final m0 m0Var, long j, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = {String.valueOf(j)};
        x1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: u90.s
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.A(this.a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase == null ? sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabase, "events", "timestamp_ms < ?", strArr));
    }

    private List<k> j1(SQLiteDatabase sQLiteDatabase, final m90.o oVar, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lV0 = V0(sQLiteDatabase, oVar);
        if (lV0 == null) {
            return arrayList;
        }
        String[] strArr = {"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"};
        String[] strArr2 = {lV0.toString()};
        String strValueOf = String.valueOf(i);
        x1(sQLiteDatabase == null ? sQLiteDatabase.query("events", strArr, "context_id = ?", strArr2, null, null, null, strValueOf) : SQLiteInstrumentation.query(sQLiteDatabase, "events", strArr, "context_id = ?", strArr2, (String) null, (String) null, (String) null, strValueOf), new b() { // from class: u90.x
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.l0(this.a, arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ p90.f k(long j, Cursor cursor) {
        cursor.moveToNext();
        return p90.f.c().c(cursor.getLong(0)).b(j).a();
    }

    private Map<Long, Set<c>> k1(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        String[] strArr = {"event_id", APIConstants.JsonKeys.NAME, Constants.VALUE};
        String string = sb.toString();
        x1(sQLiteDatabase == null ? sQLiteDatabase.query("event_metadata", strArr, string, null, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", strArr, string, (String[]) null, (String) null, (String) null, (String) null), new b() { // from class: u90.z
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.i0(map, (Cursor) obj);
            }
        });
        return map;
    }

    public static /* synthetic */ List l(m0 m0Var, m90.o oVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listJ1 = m0Var.j1(sQLiteDatabase, oVar, m0Var.d.d());
        for (k90.e eVar : k90.e.values()) {
            if (eVar != oVar.d()) {
                int iD = m0Var.d.d() - listJ1.size();
                if (iD <= 0) {
                    break;
                }
                listJ1.addAll(m0Var.j1(sQLiteDatabase, oVar.f(eVar), iD));
            }
        }
        return m0Var.i1(listJ1, m0Var.k1(sQLiteDatabase, listJ1));
    }

    public static /* synthetic */ Object l0(m0 m0Var, List list, m90.o oVar, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            m90.i.a aVarK = m90.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new m90.h(v1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new m90.h(v1(cursor.getString(4)), m0Var.p1(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j, oVar, aVarK.d()));
        }
        return null;
    }

    public static /* synthetic */ Object m0(m0 m0Var, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m0Var.b.a()).execute();
        return null;
    }

    private static byte[] m1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static /* synthetic */ p90.a n0(final m0 m0Var, String str, final Map map, final p90.a.C0047a c0047a, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = new String[0];
        return (p90.a) x1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, str, strArr), new b() { // from class: u90.a0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.T(this.a, map, c0047a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long o0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    private void o1(p90.a.C0047a c0047a, Map<String, List<p90.c>> map) {
        for (Map.Entry<String, List<p90.c>> entry : map.entrySet()) {
            c0047a.a(p90.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] p1(long j) {
        SQLiteDatabase sQLiteDatabaseA0 = A0();
        String[] strArr = {"bytes"};
        String[] strArr2 = {String.valueOf(j)};
        return (byte[]) x1(sQLiteDatabaseA0 == null ? sQLiteDatabaseA0.query("event_payloads", strArr, "event_id = ?", strArr2, null, null, "sequence_num") : SQLiteInstrumentation.query(sQLiteDatabaseA0, "event_payloads", strArr, "event_id = ?", strArr2, (String) null, (String) null, "sequence_num"), new b() { // from class: u90.b0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.O((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List q(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(m90.o.a().b(cursor.getString(1)).d(x90.a.b(cursor.getInt(2))).c(m1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ p90.f q0(final long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = new String[0];
        return (p90.f) x1(sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr), new b() { // from class: u90.d0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.k(j, (Cursor) obj);
            }
        });
    }

    private <T> T r1(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.c.a() >= ((long) this.d.b()) + jA) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public static /* synthetic */ Object s(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.f(cursor.getInt(0), p90.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    private p90.c.b t0(int i) {
        p90.c.b bVar = p90.c.b.REASON_UNKNOWN;
        if (i == bVar.getNumber()) {
            return bVar;
        }
        p90.c.b bVar2 = p90.c.b.MESSAGE_TOO_OLD;
        if (i == bVar2.getNumber()) {
            return bVar2;
        }
        p90.c.b bVar3 = p90.c.b.CACHE_FULL;
        if (i == bVar3.getNumber()) {
            return bVar3;
        }
        p90.c.b bVar4 = p90.c.b.PAYLOAD_TOO_BIG;
        if (i == bVar4.getNumber()) {
            return bVar4;
        }
        p90.c.b bVar5 = p90.c.b.MAX_RETRIES_REACHED;
        if (i == bVar5.getNumber()) {
            return bVar5;
        }
        p90.c.b bVar6 = p90.c.b.INVALID_PAYLOD;
        if (i == bVar6.getNumber()) {
            return bVar6;
        }
        p90.c.b bVar7 = p90.c.b.SERVER_ERROR;
        if (i == bVar7.getNumber()) {
            return bVar7;
        }
        q90.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    private static k90.c v1(String str) {
        return str == null ? f : k90.c.b(str);
    }

    private void w0(final SQLiteDatabase sQLiteDatabase) {
        r1(new d() { // from class: u90.l
            @Override // u90.m0.d
            public final Object a() {
                return m0.X(sQLiteDatabase);
            }
        }, new b() { // from class: u90.w
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.a0((Throwable) obj);
            }
        });
    }

    private static String w1(Iterable<k> iterable) {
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

    static <T> T x1(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ SQLiteDatabase y(Throwable th) {
        throw new v90.a("Timed out while trying to open db.", th);
    }

    private long y0(SQLiteDatabase sQLiteDatabase, m90.o oVar) {
        Long lV0 = V0(sQLiteDatabase, oVar);
        if (lV0 != null) {
            return lV0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(x90.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase == null ? sQLiteDatabase.insert("transport_contexts", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", (String) null, contentValues);
    }

    SQLiteDatabase A0() {
        final t0 t0Var = this.a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) r1(new d() { // from class: u90.e0
            @Override // u90.m0.d
            public final Object a() {
                return t0Var.getWritableDatabase();
            }
        }, new b() { // from class: u90.f0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.y((Throwable) obj);
            }
        });
    }

    @Override // u90.d
    public void E0(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            A0().compileStatement("DELETE FROM events WHERE _id in " + w1(iterable)).execute();
        }
    }

    @Override // u90.d
    public long G(m90.o oVar) {
        SQLiteDatabase sQLiteDatabaseA0 = A0();
        String[] strArr = {oVar.b(), String.valueOf(x90.a.a(oVar.d()))};
        return ((Long) x1(sQLiteDatabaseA0 == null ? sQLiteDatabaseA0.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA0, "SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", strArr), new b() { // from class: u90.h0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.o0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // u90.d
    public boolean I(final m90.o oVar) {
        return ((Boolean) f1(new b() { // from class: u90.o
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.F(this.a, oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // u90.d
    public k N0(final m90.o oVar, final m90.i iVar) {
        q90.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) f1(new b() { // from class: u90.i0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.W(this.a, iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, oVar, iVar);
    }

    @Override // u90.d
    public Iterable<m90.o> P0() {
        return (Iterable) f1(new b() { // from class: u90.g0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.S((SQLiteDatabase) obj);
            }
        });
    }

    @Override // u90.d
    public Iterable<k> R(final m90.o oVar) {
        return (Iterable) f1(new b() { // from class: u90.m
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.l(this.a, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // v90.b
    public <T> T a(v90.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseA0 = A0();
        w0(sQLiteDatabaseA0);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseA0.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseA0.endTransaction();
        }
    }

    @Override // u90.c
    public void b() {
        f1(new b() { // from class: u90.q
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.m0(this.a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // u90.c
    public void f(final long j, final p90.c.b bVar, final String str) {
        f1(new b() { // from class: u90.r
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.f0(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    <T> T f1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseA0 = A0();
        sQLiteDatabaseA0.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseA0);
            sQLiteDatabaseA0.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseA0.endTransaction();
        }
    }

    @Override // u90.c
    public p90.a i() {
        final p90.a.C0047a c0047aE = p90.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p90.a) f1(new b() { // from class: u90.t
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.n0(this.a, str, map, c0047aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // u90.d
    public int j() {
        final long jA = this.b.a() - this.d.c();
        return ((Integer) f1(new b() { // from class: u90.j0
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.j0(this.a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // u90.d
    public void s1(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + w1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            f1(new b() { // from class: u90.l0
                @Override // u90.m0.b
                public final Object apply(Object obj) {
                    return m0.B(this.a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // u90.d
    public void u(final m90.o oVar, final long j) {
        f1(new b() { // from class: u90.p
            @Override // u90.m0.b
            public final Object apply(Object obj) {
                return m0.M(j, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    long z0() {
        return K0() * M0();
    }
}
