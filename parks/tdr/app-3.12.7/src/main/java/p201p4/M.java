package p201p4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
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
import p071f4.e;
import p097h4.h;
import p097h4.i;
import p097h4.o;
import p136k4.f;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class M implements InterfaceC4787d, p214q4.a, InterfaceC4786c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p071f4.c f49998f = p071f4.c.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f49999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p227r4.a f50000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p227r4.a f50001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC4788e f50002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<String> f50003e;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SQLiteEventStore.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f50004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f50005b;

        private c(String str, String str2) {
            this.f50004a = str;
            this.f50005b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    @p139k7.a
    M(p227r4.a aVar, p227r4.a aVar2, AbstractC4788e abstractC4788e, U u10, p139k7.b<String> bVar) {
        this.f49999a = u10;
        this.f50000b = aVar;
        this.f50001c = aVar2;
        this.f50002d = abstractC4788e;
        this.f50003e = bVar;
    }

    public static /* synthetic */ List D(M m10, o oVar, SQLiteDatabase sQLiteDatabase) {
        List<AbstractC4794k> listM1 = m10.m1(sQLiteDatabase, oVar, m10.f50002d.d());
        for (e eVar : e.values()) {
            if (eVar != oVar.d()) {
                int iD = m10.f50002d.d() - listM1.size();
                if (iD <= 0) {
                    break;
                }
                listM1.addAll(m10.m1(sQLiteDatabase, oVar.f(eVar), iD));
            }
        }
        return m10.l1(listM1, m10.n1(sQLiteDatabase, listM1));
    }

    public static /* synthetic */ Object G0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ List H(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(o.a().b(cursor.getString(1)).d(p240s4.a.b(cursor.getInt(2))).c(o1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object H0(String str, k4.c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) u1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: p4.y
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j10));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object I(M m10, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            m10.a(cursor.getInt(0), k4.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ SQLiteDatabase K(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Object L0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer M0(final M m10, long j10, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        String[] strArr = {String.valueOf(j10)};
        u1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: p4.s
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.R(this.f50053a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object N0(M m10, List list, o oVar, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            i.a aVarK = i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z10) {
                aVarK.h(new h(s1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new h(s1(cursor.getString(4)), m10.q1(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC4794k.a(j10, oVar, aVarK.d()));
        }
        return null;
    }

    public static /* synthetic */ Object R(M m10, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            m10.a(cursor.getInt(0), k4.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object S(final M m10, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        u1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: p4.v
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.I(this.f50058a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean T(M m10, o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lI1 = m10.i1(sQLiteDatabase, oVar);
        return lI1 == null ? Boolean.FALSE : (Boolean) u1(m10.d1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lI1.toString()}), new b() { // from class: p4.u
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object U(long j10, o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(p240s4.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(p240s4.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ Object V0(M m10, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m10.f50000b.a()).execute();
        return null;
    }

    public static /* synthetic */ byte[] W(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ p136k4.a W0(final M m10, String str, final Map map, final p136k4.a.C0436a c0436a, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        return (p136k4.a) u1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: p4.A
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.b0(this.f49984a, map, c0436a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List X(SQLiteDatabase sQLiteDatabase) {
        return (List) u1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: p4.K
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.H((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long X0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ f Y0(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (f) u1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: p4.D
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.k(j10, (Cursor) obj);
            }
        });
    }

    private k4.c.b Z0(int i10) {
        k4.c.b bVar = k4.c.b.REASON_UNKNOWN;
        if (i10 == bVar.getNumber()) {
            return bVar;
        }
        k4.c.b bVar2 = k4.c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.getNumber()) {
            return bVar2;
        }
        k4.c.b bVar3 = k4.c.b.CACHE_FULL;
        if (i10 == bVar3.getNumber()) {
            return bVar3;
        }
        k4.c.b bVar4 = k4.c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.getNumber()) {
            return bVar4;
        }
        k4.c.b bVar5 = k4.c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.getNumber()) {
            return bVar5;
        }
        k4.c.b bVar6 = k4.c.b.INVALID_PAYLOD;
        if (i10 == bVar6.getNumber()) {
            return bVar6;
        }
        k4.c.b bVar7 = k4.c.b.SERVER_ERROR;
        if (i10 == bVar7.getNumber()) {
            return bVar7;
        }
        p150l4.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    private void a1(final SQLiteDatabase sQLiteDatabase) {
        r1(new d() { // from class: p4.l
            @Override // p4.M.d
            public final Object a() {
                return M.t0(sQLiteDatabase);
            }
        }, new b() { // from class: p4.w
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.G0((Throwable) obj);
            }
        });
    }

    public static /* synthetic */ p136k4.a b0(M m10, Map map, p136k4.a.C0436a c0436a, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            k4.c.b bVarZ0 = m10.Z0(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p136k4.c.c().c(bVarZ0).b(j10).a());
        }
        m10.p1(c0436a, map);
        c0436a.e(m10.h1());
        c0436a.d(m10.e1());
        c0436a.c(m10.f50003e.get());
        return c0436a.b();
    }

    private long b1(SQLiteDatabase sQLiteDatabase, o oVar) {
        Long lI1 = i1(sQLiteDatabase, oVar);
        if (lI1 != null) {
            return lI1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(p240s4.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private p136k4.b e1() {
        return p136k4.b.b().b(p136k4.e.c().b(c1()).c(AbstractC4788e.f50037a.f()).a()).a();
    }

    private long f1() {
        return d1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long g1() {
        return d1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private f h1() {
        final long jA = this.f50000b.a();
        return (f) j1(new b() { // from class: p4.C
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.Y0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long i1(SQLiteDatabase sQLiteDatabase, o oVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(p240s4.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) u1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: p4.n
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.y0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ f k(long j10, Cursor cursor) {
        cursor.moveToNext();
        return f.c().c(cursor.getLong(0)).b(j10).a();
    }

    private boolean k1() {
        return f1() * g1() >= this.f50002d.f();
    }

    private List<AbstractC4794k> l1(List<AbstractC4794k> list, Map<Long, Set<c>> map) {
        ListIterator<AbstractC4794k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC4794k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.f50004a, cVar.f50005b);
                }
                listIterator.set(AbstractC4794k.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    public static /* synthetic */ Long m0(M m10, i iVar, o oVar, SQLiteDatabase sQLiteDatabase) {
        if (m10.k1()) {
            m10.a(1L, k4.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jB1 = m10.b1(sQLiteDatabase, oVar);
        int iE = m10.f50002d.e();
        byte[] bArrA = iVar.e().a();
        boolean z10 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jB1));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i10 - 1) * iE, Math.min(i10 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    private List<AbstractC4794k> m1(SQLiteDatabase sQLiteDatabase, final o oVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lI1 = i1(sQLiteDatabase, oVar);
        if (lI1 == null) {
            return arrayList;
        }
        u1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lI1.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: p4.x
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.N0(this.f50059a, arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> n1(SQLiteDatabase sQLiteDatabase, List<AbstractC4794k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        u1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: p4.z
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.L0(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] o1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void p1(p136k4.a.C0436a c0436a, Map<String, List<p136k4.c>> map) {
        for (Map.Entry<String, List<p136k4.c>> entry : map.entrySet()) {
            c0436a.a(p136k4.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] q1(long j10) {
        return (byte[]) u1(d1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: p4.B
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.W((Cursor) obj);
            }
        });
    }

    private <T> T r1(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.f50001c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f50001c.a() >= ((long) this.f50002d.b()) + jA) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static p071f4.c s1(String str) {
        return str == null ? f49998f : p071f4.c.b(str);
    }

    public static /* synthetic */ Object t0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    private static String t1(Iterable<AbstractC4794k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<AbstractC4794k> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    static <T> T u1(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Long y0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    @Override // p201p4.InterfaceC4787d
    public Iterable<o> A() {
        return (Iterable) j1(new b() { // from class: p4.G
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.X((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p201p4.InterfaceC4787d
    public AbstractC4794k A0(final o oVar, final i iVar) {
        p150l4.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) j1(new b() { // from class: p4.I
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.m0(this.f49990a, iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC4794k.a(jLongValue, oVar, iVar);
    }

    @Override // p201p4.InterfaceC4787d
    public void E(final o oVar, final long j10) {
        j1(new b() { // from class: p4.p
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.U(j10, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p201p4.InterfaceC4786c
    public void a(final long j10, final k4.c.b bVar, final String str) {
        j1(new b() { // from class: p4.r
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.H0(str, bVar, j10, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p201p4.InterfaceC4786c
    public void c() {
        j1(new b() { // from class: p4.q
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.V0(this.f50049a, (SQLiteDatabase) obj);
            }
        });
    }

    long c1() {
        return f1() * g1();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f49999a.close();
    }

    @Override // p201p4.InterfaceC4787d
    public long d0(o oVar) {
        return ((Long) u1(d1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(p240s4.a.a(oVar.d()))}), new b() { // from class: p4.H
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.X0((Cursor) obj);
            }
        })).longValue();
    }

    SQLiteDatabase d1() {
        final U u10 = this.f49999a;
        Objects.requireNonNull(u10);
        return (SQLiteDatabase) r1(new d() { // from class: p4.E
            @Override // p4.M.d
            public final Object a() {
                return u10.getWritableDatabase();
            }
        }, new b() { // from class: p4.F
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.K((Throwable) obj);
            }
        });
    }

    @Override // p201p4.InterfaceC4787d
    public void f0(Iterable<AbstractC4794k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + t1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            j1(new b() { // from class: p4.L
                @Override // p4.M.b
                public final Object apply(Object obj) {
                    return M.S(this.f49995a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p214q4.a
    public <T> T h(p214q4.a.InterfaceC0472a<T> interfaceC0472a) {
        SQLiteDatabase sQLiteDatabaseD1 = d1();
        a1(sQLiteDatabaseD1);
        try {
            T tExecute = interfaceC0472a.execute();
            sQLiteDatabaseD1.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseD1.endTransaction();
        }
    }

    @Override // p201p4.InterfaceC4786c
    public p136k4.a i() {
        final p136k4.a.C0436a c0436aE = p136k4.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p136k4.a) j1(new b() { // from class: p4.t
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.W0(this.f50054a, str, map, c0436aE, (SQLiteDatabase) obj);
            }
        });
    }

    <T> T j1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseD1 = d1();
        sQLiteDatabaseD1.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseD1);
            sQLiteDatabaseD1.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseD1.endTransaction();
        }
    }

    @Override // p201p4.InterfaceC4787d
    public int n() {
        final long jA = this.f50000b.a() - this.f50002d.c();
        return ((Integer) j1(new b() { // from class: p4.J
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.M0(this.f49993a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p201p4.InterfaceC4787d
    public void o(Iterable<AbstractC4794k> iterable) {
        if (iterable.iterator().hasNext()) {
            d1().compileStatement("DELETE FROM events WHERE _id in " + t1(iterable)).execute();
        }
    }

    @Override // p201p4.InterfaceC4787d
    public boolean x(final o oVar) {
        return ((Boolean) j1(new b() { // from class: p4.o
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.T(this.f50045a, oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // p201p4.InterfaceC4787d
    public Iterable<AbstractC4794k> z0(final o oVar) {
        return (Iterable) j1(new b() { // from class: p4.m
            @Override // p4.M.b
            public final Object apply(Object obj) {
                return M.D(this.f50043a, oVar, (SQLiteDatabase) obj);
            }
        });
    }
}
