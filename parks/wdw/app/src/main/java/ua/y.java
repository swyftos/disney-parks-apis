package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import androidx.coroutines.v0;
import androidx.p000work.j0;
import androidx.p000work.s0;
import androidx.view.m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import x4.NetworkRequestCompat;

/* JADX INFO: loaded from: classes13.dex */
public final class y implements v {
    private final f0 a;
    private final androidx.coroutines.k<u> b;
    private final androidx.coroutines.i<u> c;
    private final v0 d;
    private final v0 e;
    private final v0 f;
    private final v0 g;
    private final v0 h;
    private final v0 i;
    private final v0 j;
    private final v0 k;
    private final v0 l;
    private final v0 m;
    private final v0 n;
    private final v0 o;
    private final v0 p;
    private final v0 q;
    private final v0 r;

    class a extends v0 {
        a(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    class b extends v0 {
        b(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    class c extends v0 {
        c(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    class d extends v0 {
        d(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    class e extends v0 {
        e(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    class f extends v0 {
        f(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    class g extends v0 {
        g(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    class h extends v0 {
        h(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    class i implements Callable<List<u.WorkInfoPojo>> {
        final /* synthetic */ r0 a;

        i(r0 r0Var) {
            this.a = r0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<u.WorkInfoPojo> call() throws Exception {
            y.this.a.beginTransaction();
            try {
                Cursor cursorI = m9.c.i(y.this.a, this.a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorI.moveToNext()) {
                        String string = cursorI.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorI.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorI.moveToPosition(-1);
                    y.this.I(map);
                    y.this.H(map2);
                    ArrayList arrayList = new ArrayList(cursorI.getCount());
                    while (cursorI.moveToNext()) {
                        String string3 = cursorI.getString(0);
                        s0.c cVarG = d0.g(cursorI.getInt(1));
                        androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(2));
                        int i = cursorI.getInt(3);
                        int i2 = cursorI.getInt(4);
                        arrayList.add(new u.WorkInfoPojo(string3, cVarG, fVarB, cursorI.getLong(14), cursorI.getLong(15), cursorI.getLong(16), new androidx.p000work.e(d0.l(cursorI.getBlob(6)), d0.e(cursorI.getInt(5)), cursorI.getInt(7) != 0, cursorI.getInt(8) != 0, cursorI.getInt(9) != 0, cursorI.getInt(10) != 0, cursorI.getLong(11), cursorI.getLong(12), d0.b(cursorI.getBlob(13))), i, d0.d(cursorI.getInt(17)), cursorI.getLong(18), cursorI.getLong(19), cursorI.getInt(20), i2, cursorI.getLong(21), cursorI.getInt(22), (ArrayList) map.get(cursorI.getString(0)), (ArrayList) map2.get(cursorI.getString(0))));
                    }
                    y.this.a.setTransactionSuccessful();
                    cursorI.close();
                    y.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th2) {
                    cursorI.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                y.this.a.endTransaction();
                throw th3;
            }
        }

        protected void finalize() {
            this.a.release();
        }
    }

    class j extends androidx.coroutines.k<u> {
        j(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(r9.g gVar, u uVar) {
            gVar.P(1, uVar.id);
            d0 d0Var = d0.a;
            gVar.f(2, d0.k(uVar.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String));
            gVar.P(3, uVar.workerClassName);
            gVar.P(4, uVar.inputMergerClassName);
            gVar.g(5, androidx.p000work.f.k(uVar.input));
            gVar.g(6, androidx.p000work.f.k(uVar.output));
            gVar.f(7, uVar.initialDelay);
            gVar.f(8, uVar.intervalDuration);
            gVar.f(9, uVar.flexDuration);
            gVar.f(10, uVar.runAttemptCount);
            gVar.f(11, d0.a(uVar.backoffPolicy));
            gVar.f(12, uVar.backoffDelayDuration);
            gVar.f(13, uVar.lastEnqueueTime);
            gVar.f(14, uVar.minimumRetentionDuration);
            gVar.f(15, uVar.scheduleRequestedAt);
            gVar.f(16, uVar.expedited ? 1L : 0L);
            gVar.f(17, d0.i(uVar.outOfQuotaPolicy));
            gVar.f(18, uVar.getPeriodCount());
            gVar.f(19, uVar.getGeneration());
            gVar.f(20, uVar.getNextScheduleTimeOverride());
            gVar.f(21, uVar.getNextScheduleTimeOverrideGeneration());
            gVar.f(22, uVar.getStopReason());
            if (uVar.getTraceTag() == null) {
                gVar.h(23);
            } else {
                gVar.P(23, uVar.getTraceTag());
            }
            androidx.p000work.e eVar = uVar.constraints;
            gVar.f(24, d0.h(eVar.getRequiredNetworkType()));
            gVar.g(25, d0.c(eVar.getRequiredNetworkRequestCompat()));
            gVar.f(26, eVar.getRequiresCharging() ? 1L : 0L);
            gVar.f(27, eVar.getRequiresDeviceIdle() ? 1L : 0L);
            gVar.f(28, eVar.getRequiresBatteryNotLow() ? 1L : 0L);
            gVar.f(29, eVar.getRequiresStorageNotLow() ? 1L : 0L);
            gVar.f(30, eVar.getContentTriggerUpdateDelayMillis());
            gVar.f(31, eVar.getContentTriggerMaxDelayMillis());
            gVar.g(32, d0.j(eVar.c()));
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    class k implements Callable<List<u.WorkInfoPojo>> {
        final /* synthetic */ r0 a;

        k(r0 r0Var) {
            this.a = r0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<u.WorkInfoPojo> call() throws Exception {
            y.this.a.beginTransaction();
            try {
                Cursor cursorI = m9.c.i(y.this.a, this.a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorI.moveToNext()) {
                        String string = cursorI.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorI.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorI.moveToPosition(-1);
                    y.this.I(map);
                    y.this.H(map2);
                    ArrayList arrayList = new ArrayList(cursorI.getCount());
                    while (cursorI.moveToNext()) {
                        String string3 = cursorI.getString(0);
                        s0.c cVarG = d0.g(cursorI.getInt(1));
                        androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(2));
                        int i = cursorI.getInt(3);
                        int i2 = cursorI.getInt(4);
                        arrayList.add(new u.WorkInfoPojo(string3, cVarG, fVarB, cursorI.getLong(14), cursorI.getLong(15), cursorI.getLong(16), new androidx.p000work.e(d0.l(cursorI.getBlob(6)), d0.e(cursorI.getInt(5)), cursorI.getInt(7) != 0, cursorI.getInt(8) != 0, cursorI.getInt(9) != 0, cursorI.getInt(10) != 0, cursorI.getLong(11), cursorI.getLong(12), d0.b(cursorI.getBlob(13))), i, d0.d(cursorI.getInt(17)), cursorI.getLong(18), cursorI.getLong(19), cursorI.getInt(20), i2, cursorI.getLong(21), cursorI.getInt(22), (ArrayList) map.get(cursorI.getString(0)), (ArrayList) map2.get(cursorI.getString(0))));
                    }
                    y.this.a.setTransactionSuccessful();
                    cursorI.close();
                    y.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th2) {
                    cursorI.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                y.this.a.endTransaction();
                throw th3;
            }
        }

        protected void finalize() {
            this.a.release();
        }
    }

    class l implements Callable<Boolean> {
        final /* synthetic */ r0 a;

        l(r0 r0Var) {
            this.a = r0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorI = m9.c.i(y.this.a, this.a, false, null);
            try {
                if (cursorI.moveToFirst()) {
                    boolValueOf = Boolean.valueOf(cursorI.getInt(0) != 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                return boolValueOf;
            } finally {
                cursorI.close();
            }
        }

        protected void finalize() {
            this.a.release();
        }
    }

    class m extends androidx.coroutines.i<u> {
        m(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(r9.g gVar, u uVar) {
            gVar.P(1, uVar.id);
            d0 d0Var = d0.a;
            gVar.f(2, d0.k(uVar.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String));
            gVar.P(3, uVar.workerClassName);
            gVar.P(4, uVar.inputMergerClassName);
            gVar.g(5, androidx.p000work.f.k(uVar.input));
            gVar.g(6, androidx.p000work.f.k(uVar.output));
            gVar.f(7, uVar.initialDelay);
            gVar.f(8, uVar.intervalDuration);
            gVar.f(9, uVar.flexDuration);
            gVar.f(10, uVar.runAttemptCount);
            gVar.f(11, d0.a(uVar.backoffPolicy));
            gVar.f(12, uVar.backoffDelayDuration);
            gVar.f(13, uVar.lastEnqueueTime);
            gVar.f(14, uVar.minimumRetentionDuration);
            gVar.f(15, uVar.scheduleRequestedAt);
            gVar.f(16, uVar.expedited ? 1L : 0L);
            gVar.f(17, d0.i(uVar.outOfQuotaPolicy));
            gVar.f(18, uVar.getPeriodCount());
            gVar.f(19, uVar.getGeneration());
            gVar.f(20, uVar.getNextScheduleTimeOverride());
            gVar.f(21, uVar.getNextScheduleTimeOverrideGeneration());
            gVar.f(22, uVar.getStopReason());
            if (uVar.getTraceTag() == null) {
                gVar.h(23);
            } else {
                gVar.P(23, uVar.getTraceTag());
            }
            androidx.p000work.e eVar = uVar.constraints;
            gVar.f(24, d0.h(eVar.getRequiredNetworkType()));
            gVar.g(25, d0.c(eVar.getRequiredNetworkRequestCompat()));
            gVar.f(26, eVar.getRequiresCharging() ? 1L : 0L);
            gVar.f(27, eVar.getRequiresDeviceIdle() ? 1L : 0L);
            gVar.f(28, eVar.getRequiresBatteryNotLow() ? 1L : 0L);
            gVar.f(29, eVar.getRequiresStorageNotLow() ? 1L : 0L);
            gVar.f(30, eVar.getContentTriggerUpdateDelayMillis());
            gVar.f(31, eVar.getContentTriggerMaxDelayMillis());
            gVar.g(32, d0.j(eVar.c()));
            gVar.P(33, uVar.id);
        }

        @Override // androidx.coroutines.i, androidx.coroutines.v0
        protected String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    class n extends v0 {
        n(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class o extends v0 {
        o(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    class p extends v0 {
        p(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    class q extends v0 {
        q(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    class r extends v0 {
        r(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class s extends v0 {
        s(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    class t extends v0 {
        t(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public y(f0 f0Var) {
        this.a = f0Var;
        this.b = new j(f0Var);
        this.c = new m(f0Var);
        this.d = new n(f0Var);
        this.e = new o(f0Var);
        this.f = new p(f0Var);
        this.g = new q(f0Var);
        this.h = new r(f0Var);
        this.i = new s(f0Var);
        this.j = new t(f0Var);
        this.k = new a(f0Var);
        this.l = new b(f0Var);
        this.m = new c(f0Var);
        this.n = new d(f0Var);
        this.o = new e(f0Var);
        this.p = new f(f0Var);
        this.q = new g(f0Var);
        this.r = new h(f0Var);
    }

    public static /* synthetic */ Unit F(y yVar, HashMap map) {
        yVar.H(map);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit G(y yVar, HashMap map) {
        yVar.I(map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(HashMap<String, ArrayList<androidx.p000work.f>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            m9.k.b(map, true, new Function1() { // from class: ua.x
                public final Object invoke(Object obj) {
                    return y.F(this.a, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbB = m9.s.b();
        sbB.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        m9.s.a(sbB, size);
        sbB.append(")");
        r0 r0VarA = r0.a(sbB.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            r0VarA.P(i2, it.next());
            i2++;
        }
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iC = m9.b.c(cursorI, "work_spec_id");
            if (iC == -1) {
                cursorI.close();
                return;
            }
            while (cursorI.moveToNext()) {
                ArrayList<androidx.p000work.f> arrayList = map.get(cursorI.getString(iC));
                if (arrayList != null) {
                    arrayList.add(androidx.p000work.f.b(cursorI.getBlob(0)));
                }
            }
            cursorI.close();
        } catch (Throwable th2) {
            cursorI.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(HashMap<String, ArrayList<String>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            m9.k.b(map, true, new Function1() { // from class: ua.w
                public final Object invoke(Object obj) {
                    return y.G(this.a, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbB = m9.s.b();
        sbB.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        m9.s.a(sbB, size);
        sbB.append(")");
        r0 r0VarA = r0.a(sbB.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            r0VarA.P(i2, it.next());
            i2++;
        }
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iC = m9.b.c(cursorI, "work_spec_id");
            if (iC == -1) {
                cursorI.close();
                return;
            }
            while (cursorI.moveToNext()) {
                ArrayList<String> arrayList = map.get(cursorI.getString(iC));
                if (arrayList != null) {
                    arrayList.add(cursorI.getString(0));
                }
            }
            cursorI.close();
        } catch (Throwable th2) {
            cursorI.close();
            throw th2;
        }
    }

    public static List<Class<?>> M() {
        return Collections.EMPTY_LIST;
    }

    @Override // ua.v
    public List<u> A(int i2) throws Throwable {
        r0 r0Var;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        r0VarA.f(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                int i3 = iD14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iD);
                    s0.c cVarG = d0.g(cursorI.getInt(iD2));
                    String string2 = cursorI.getString(iD3);
                    String string3 = cursorI.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorI.getBlob(iD6));
                    long j2 = cursorI.getLong(iD7);
                    long j3 = cursorI.getLong(iD8);
                    long j4 = cursorI.getLong(iD9);
                    int i4 = cursorI.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorI.getInt(iD11));
                    long j5 = cursorI.getLong(iD12);
                    long j10 = cursorI.getLong(iD13);
                    int i5 = i3;
                    long j11 = cursorI.getLong(i5);
                    int i10 = iD;
                    int i11 = iD15;
                    long j12 = cursorI.getLong(i11);
                    iD15 = i11;
                    int i12 = iD16;
                    boolean z = cursorI.getInt(i12) != 0;
                    iD16 = i12;
                    int i13 = iD17;
                    j0 j0VarF = d0.f(cursorI.getInt(i13));
                    iD17 = i13;
                    int i14 = iD18;
                    int i15 = cursorI.getInt(i14);
                    iD18 = i14;
                    int i16 = iD19;
                    int i17 = cursorI.getInt(i16);
                    iD19 = i16;
                    int i18 = iD20;
                    long j13 = cursorI.getLong(i18);
                    iD20 = i18;
                    int i19 = iD21;
                    int i20 = cursorI.getInt(i19);
                    iD21 = i19;
                    int i21 = iD22;
                    int i22 = cursorI.getInt(i21);
                    iD22 = i21;
                    int i23 = iD23;
                    String string4 = cursorI.isNull(i23) ? null : cursorI.getString(i23);
                    iD23 = i23;
                    int i24 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorI.getInt(i24));
                    iD24 = i24;
                    int i25 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorI.getBlob(i25));
                    iD25 = i25;
                    int i26 = iD26;
                    boolean z2 = cursorI.getInt(i26) != 0;
                    iD26 = i26;
                    int i27 = iD27;
                    boolean z3 = cursorI.getInt(i27) != 0;
                    iD27 = i27;
                    int i28 = iD28;
                    boolean z4 = cursorI.getInt(i28) != 0;
                    iD28 = i28;
                    int i29 = iD29;
                    boolean z10 = cursorI.getInt(i29) != 0;
                    iD29 = i29;
                    int i30 = iD30;
                    long j14 = cursorI.getLong(i30);
                    iD30 = i30;
                    int i31 = iD31;
                    long j15 = cursorI.getLong(i31);
                    iD31 = i31;
                    int i32 = iD32;
                    iD32 = i32;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z10, j14, j15, d0.b(cursorI.getBlob(i32))), i4, aVarD, j5, j10, j11, j12, z, j0VarF, i15, i17, j13, i20, i22, string4));
                    iD = i10;
                    i3 = i5;
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public void B(String str, androidx.p000work.f fVar) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.h.acquire();
        gVarAcquire.g(1, androidx.p000work.f.k(fVar));
        gVarAcquire.P(2, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.h.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.h.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public List<u> C() throws Throwable {
        r0 r0Var;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE state=1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iD);
                    s0.c cVarG = d0.g(cursorI.getInt(iD2));
                    String string2 = cursorI.getString(iD3);
                    String string3 = cursorI.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorI.getBlob(iD6));
                    long j2 = cursorI.getLong(iD7);
                    long j3 = cursorI.getLong(iD8);
                    long j4 = cursorI.getLong(iD9);
                    int i3 = cursorI.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorI.getInt(iD11));
                    long j5 = cursorI.getLong(iD12);
                    long j10 = cursorI.getLong(iD13);
                    int i4 = i2;
                    long j11 = cursorI.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j12 = cursorI.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorI.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorI.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorI.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorI.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j13 = cursorI.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorI.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorI.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorI.isNull(i22) ? null : cursorI.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorI.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorI.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorI.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorI.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorI.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z10 = cursorI.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j14 = cursorI.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j15 = cursorI.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z10, j14, j15, d0.b(cursorI.getBlob(i31))), i3, aVarD, j5, j10, j11, j12, z, j0VarF, i14, i16, j13, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public List<u.WorkInfoPojo> D(String str) {
        r0 r0VarA = r0.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor cursorI = m9.c.i(this.a, r0VarA, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.p000work.f>> map2 = new HashMap<>();
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorI.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorI.moveToPosition(-1);
                I(map);
                H(map2);
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string3 = cursorI.getString(0);
                    s0.c cVarG = d0.g(cursorI.getInt(1));
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(2));
                    int i2 = cursorI.getInt(3);
                    int i3 = cursorI.getInt(4);
                    arrayList.add(new u.WorkInfoPojo(string3, cVarG, fVarB, cursorI.getLong(14), cursorI.getLong(15), cursorI.getLong(16), new androidx.p000work.e(d0.l(cursorI.getBlob(6)), d0.e(cursorI.getInt(5)), cursorI.getInt(7) != 0, cursorI.getInt(8) != 0, cursorI.getInt(9) != 0, cursorI.getInt(10) != 0, cursorI.getLong(11), cursorI.getLong(12), d0.b(cursorI.getBlob(13))), i2, d0.d(cursorI.getInt(17)), cursorI.getLong(18), cursorI.getLong(19), cursorI.getInt(20), i3, cursorI.getLong(21), cursorI.getInt(22), map.get(cursorI.getString(0)), map2.get(cursorI.getString(0))));
                }
                this.a.setTransactionSuccessful();
                cursorI.close();
                r0VarA.release();
                this.a.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorI.close();
                r0VarA.release();
                throw th2;
            }
        } catch (Throwable th3) {
            this.a.endTransaction();
            throw th3;
        }
    }

    @Override // ua.v
    public int E(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.j.acquire();
        gVarAcquire.P(1, str);
        try {
            this.a.beginTransaction();
            try {
                int iV = gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.j.release(gVarAcquire);
                return iV;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.j.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public void a(u uVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(uVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // ua.v
    public List<String> b(String str) {
        r0 r0VarA = r0.a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(cursorI.getString(0));
            }
            cursorI.close();
            r0VarA.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            r0VarA.release();
            throw th2;
        }
    }

    @Override // ua.v
    public s0.c c(String str) {
        r0 r0VarA = r0.a("SELECT state FROM workspec WHERE id=?", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        s0.c cVarG = null;
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            if (cursorI.moveToFirst()) {
                Integer numValueOf = cursorI.isNull(0) ? null : Integer.valueOf(cursorI.getInt(0));
                if (numValueOf != null) {
                    d0 d0Var = d0.a;
                    cVarG = d0.g(numValueOf.intValue());
                }
            }
            return cVarG;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }

    @Override // ua.v
    public void d(u uVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(uVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // ua.v
    public void delete(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.d.acquire();
        gVarAcquire.P(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.d.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.d.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public int e(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.f.acquire();
        gVarAcquire.P(1, str);
        try {
            this.a.beginTransaction();
            try {
                int iV = gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.f.release(gVarAcquire);
                return iV;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public List<String> f(String str) {
        r0 r0VarA = r0.a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(cursorI.getString(0));
            }
            cursorI.close();
            r0VarA.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            r0VarA.release();
            throw th2;
        }
    }

    @Override // ua.v
    public List<androidx.p000work.f> g(String str) {
        r0 r0VarA = r0.a("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(androidx.p000work.f.b(cursorI.getBlob(0)));
            }
            cursorI.close();
            r0VarA.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            r0VarA.release();
            throw th2;
        }
    }

    @Override // ua.v
    public List<u.WorkInfoPojo> h(String str) {
        r0 r0VarA = r0.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor cursorI = m9.c.i(this.a, r0VarA, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.p000work.f>> map2 = new HashMap<>();
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorI.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorI.moveToPosition(-1);
                I(map);
                H(map2);
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string3 = cursorI.getString(0);
                    s0.c cVarG = d0.g(cursorI.getInt(1));
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(2));
                    int i2 = cursorI.getInt(3);
                    int i3 = cursorI.getInt(4);
                    arrayList.add(new u.WorkInfoPojo(string3, cVarG, fVarB, cursorI.getLong(14), cursorI.getLong(15), cursorI.getLong(16), new androidx.p000work.e(d0.l(cursorI.getBlob(6)), d0.e(cursorI.getInt(5)), cursorI.getInt(7) != 0, cursorI.getInt(8) != 0, cursorI.getInt(9) != 0, cursorI.getInt(10) != 0, cursorI.getLong(11), cursorI.getLong(12), d0.b(cursorI.getBlob(13))), i2, d0.d(cursorI.getInt(17)), cursorI.getLong(18), cursorI.getLong(19), cursorI.getInt(20), i3, cursorI.getLong(21), cursorI.getInt(22), map.get(cursorI.getString(0)), map2.get(cursorI.getString(0))));
                }
                this.a.setTransactionSuccessful();
                cursorI.close();
                r0VarA.release();
                this.a.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorI.close();
                r0VarA.release();
                throw th2;
            }
        } catch (Throwable th3) {
            this.a.endTransaction();
            throw th3;
        }
    }

    @Override // ua.v
    public List<u> i(int i2) throws Throwable {
        r0 r0Var;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        r0VarA.f(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                int i3 = iD14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iD);
                    s0.c cVarG = d0.g(cursorI.getInt(iD2));
                    String string2 = cursorI.getString(iD3);
                    String string3 = cursorI.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorI.getBlob(iD6));
                    long j2 = cursorI.getLong(iD7);
                    long j3 = cursorI.getLong(iD8);
                    long j4 = cursorI.getLong(iD9);
                    int i4 = cursorI.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorI.getInt(iD11));
                    long j5 = cursorI.getLong(iD12);
                    long j10 = cursorI.getLong(iD13);
                    int i5 = i3;
                    long j11 = cursorI.getLong(i5);
                    int i10 = iD;
                    int i11 = iD15;
                    long j12 = cursorI.getLong(i11);
                    iD15 = i11;
                    int i12 = iD16;
                    boolean z = cursorI.getInt(i12) != 0;
                    iD16 = i12;
                    int i13 = iD17;
                    j0 j0VarF = d0.f(cursorI.getInt(i13));
                    iD17 = i13;
                    int i14 = iD18;
                    int i15 = cursorI.getInt(i14);
                    iD18 = i14;
                    int i16 = iD19;
                    int i17 = cursorI.getInt(i16);
                    iD19 = i16;
                    int i18 = iD20;
                    long j13 = cursorI.getLong(i18);
                    iD20 = i18;
                    int i19 = iD21;
                    int i20 = cursorI.getInt(i19);
                    iD21 = i19;
                    int i21 = iD22;
                    int i22 = cursorI.getInt(i21);
                    iD22 = i21;
                    int i23 = iD23;
                    String string4 = cursorI.isNull(i23) ? null : cursorI.getString(i23);
                    iD23 = i23;
                    int i24 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorI.getInt(i24));
                    iD24 = i24;
                    int i25 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorI.getBlob(i25));
                    iD25 = i25;
                    int i26 = iD26;
                    boolean z2 = cursorI.getInt(i26) != 0;
                    iD26 = i26;
                    int i27 = iD27;
                    boolean z3 = cursorI.getInt(i27) != 0;
                    iD27 = i27;
                    int i28 = iD28;
                    boolean z4 = cursorI.getInt(i28) != 0;
                    iD28 = i28;
                    int i29 = iD29;
                    boolean z10 = cursorI.getInt(i29) != 0;
                    iD29 = i29;
                    int i30 = iD30;
                    long j14 = cursorI.getLong(i30);
                    iD30 = i30;
                    int i31 = iD31;
                    long j15 = cursorI.getLong(i31);
                    iD31 = i31;
                    int i32 = iD32;
                    iD32 = i32;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z10, j14, j15, d0.b(cursorI.getBlob(i32))), i4, aVarD, j5, j10, j11, j12, z, j0VarF, i15, i17, j13, i20, i22, string4));
                    iD = i10;
                    i3 = i5;
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public int j(s0.c cVar, String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.e.acquire();
        gVarAcquire.f(1, d0.k(cVar));
        gVarAcquire.P(2, str);
        try {
            this.a.beginTransaction();
            try {
                int iV = gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.e.release(gVarAcquire);
                return iV;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.e.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public m0<List<u.WorkInfoPojo>> k(String str) {
        r0 r0VarA = r0.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarA.P(1, str);
        return this.a.getInvalidationTracker().m(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new k(r0VarA));
    }

    @Override // ua.v
    public void l(String str, long j2) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.i.acquire();
        gVarAcquire.f(1, j2);
        gVarAcquire.P(2, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.i.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.i.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public List<u> m() throws Throwable {
        r0 r0Var;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iD);
                    s0.c cVarG = d0.g(cursorI.getInt(iD2));
                    String string2 = cursorI.getString(iD3);
                    String string3 = cursorI.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorI.getBlob(iD6));
                    long j2 = cursorI.getLong(iD7);
                    long j3 = cursorI.getLong(iD8);
                    long j4 = cursorI.getLong(iD9);
                    int i3 = cursorI.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorI.getInt(iD11));
                    long j5 = cursorI.getLong(iD12);
                    long j10 = cursorI.getLong(iD13);
                    int i4 = i2;
                    long j11 = cursorI.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j12 = cursorI.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorI.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorI.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorI.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorI.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j13 = cursorI.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorI.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorI.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorI.isNull(i22) ? null : cursorI.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorI.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorI.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorI.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorI.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorI.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z10 = cursorI.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j14 = cursorI.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j15 = cursorI.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z10, j14, j15, d0.b(cursorI.getBlob(i31))), i3, aVarD, j5, j10, j11, j12, z, j0VarF, i14, i16, j13, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public int n(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.k.acquire();
        gVarAcquire.P(1, str);
        try {
            this.a.beginTransaction();
            try {
                int iV = gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.k.release(gVarAcquire);
                return iV;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.k.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public m0<List<u.WorkInfoPojo>> o(List<String> list) {
        StringBuilder sbB = m9.s.b();
        sbB.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        m9.s.a(sbB, size);
        sbB.append(")");
        r0 r0VarA = r0.a(sbB.toString(), size);
        Iterator<String> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            r0VarA.P(i2, it.next());
            i2++;
        }
        return this.a.getInvalidationTracker().m(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new i(r0VarA));
    }

    @Override // ua.v
    public int p() {
        r0 r0VarA = r0.a("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            return cursorI.moveToFirst() ? cursorI.getInt(0) : 0;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }

    @Override // ua.v
    public void q(String str, int i2) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.m.acquire();
        gVarAcquire.P(1, str);
        gVarAcquire.f(2, i2);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.m.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.m.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public void r(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.g.acquire();
        gVarAcquire.P(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.g.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.g.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public List<u> s(long j2) throws Throwable {
        r0 r0Var;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        r0VarA.f(1, j2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iD);
                    s0.c cVarG = d0.g(cursorI.getInt(iD2));
                    String string2 = cursorI.getString(iD3);
                    String string3 = cursorI.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorI.getBlob(iD6));
                    long j3 = cursorI.getLong(iD7);
                    long j4 = cursorI.getLong(iD8);
                    long j5 = cursorI.getLong(iD9);
                    int i3 = cursorI.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorI.getInt(iD11));
                    long j10 = cursorI.getLong(iD12);
                    long j11 = cursorI.getLong(iD13);
                    int i4 = i2;
                    long j12 = cursorI.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j13 = cursorI.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorI.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorI.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorI.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorI.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j14 = cursorI.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorI.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorI.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorI.isNull(i22) ? null : cursorI.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorI.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorI.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorI.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorI.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorI.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z10 = cursorI.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j15 = cursorI.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j16 = cursorI.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j3, j4, j5, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z10, j15, j16, d0.b(cursorI.getBlob(i31))), i3, aVarD, j10, j11, j12, j13, z, j0VarF, i14, i16, j14, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public void setStopReason(String str, int i2) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.r.acquire();
        gVarAcquire.f(1, i2);
        gVarAcquire.P(2, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.r.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.r.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public List<u> t() throws Throwable {
        r0 r0Var;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iD);
                    s0.c cVarG = d0.g(cursorI.getInt(iD2));
                    String string2 = cursorI.getString(iD3);
                    String string3 = cursorI.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorI.getBlob(iD6));
                    long j2 = cursorI.getLong(iD7);
                    long j3 = cursorI.getLong(iD8);
                    long j4 = cursorI.getLong(iD9);
                    int i3 = cursorI.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorI.getInt(iD11));
                    long j5 = cursorI.getLong(iD12);
                    long j10 = cursorI.getLong(iD13);
                    int i4 = i2;
                    long j11 = cursorI.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j12 = cursorI.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorI.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorI.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorI.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorI.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j13 = cursorI.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorI.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorI.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorI.isNull(i22) ? null : cursorI.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorI.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorI.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorI.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorI.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorI.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z10 = cursorI.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j14 = cursorI.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j15 = cursorI.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z10, j14, j15, d0.b(cursorI.getBlob(i31))), i3, aVarD, j5, j10, j11, j12, z, j0VarF, i14, i16, j13, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorI.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public u.WorkInfoPojo u(String str) {
        r0 r0VarA = r0.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            u.WorkInfoPojo workInfoPojo = null;
            Cursor cursorI = m9.c.i(this.a, r0VarA, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.p000work.f>> map2 = new HashMap<>();
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorI.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorI.moveToPosition(-1);
                I(map);
                H(map2);
                if (cursorI.moveToFirst()) {
                    String string3 = cursorI.getString(0);
                    s0.c cVarG = d0.g(cursorI.getInt(1));
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorI.getBlob(2));
                    int i2 = cursorI.getInt(3);
                    int i3 = cursorI.getInt(4);
                    workInfoPojo = new u.WorkInfoPojo(string3, cVarG, fVarB, cursorI.getLong(14), cursorI.getLong(15), cursorI.getLong(16), new androidx.p000work.e(d0.l(cursorI.getBlob(6)), d0.e(cursorI.getInt(5)), cursorI.getInt(7) != 0, cursorI.getInt(8) != 0, cursorI.getInt(9) != 0, cursorI.getInt(10) != 0, cursorI.getLong(11), cursorI.getLong(12), d0.b(cursorI.getBlob(13))), i2, d0.d(cursorI.getInt(17)), cursorI.getLong(18), cursorI.getLong(19), cursorI.getInt(20), i3, cursorI.getLong(21), cursorI.getInt(22), map.get(cursorI.getString(0)), map2.get(cursorI.getString(0)));
                }
                this.a.setTransactionSuccessful();
                cursorI.close();
                r0VarA.release();
                this.a.endTransaction();
                return workInfoPojo;
            } catch (Throwable th2) {
                cursorI.close();
                r0VarA.release();
                throw th2;
            }
        } catch (Throwable th3) {
            this.a.endTransaction();
            throw th3;
        }
    }

    @Override // ua.v
    public u v(String str) throws Throwable {
        r0 r0Var;
        u uVar;
        r0 r0VarA = r0.a("SELECT * FROM workspec WHERE id=?", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            int iD = m9.b.d(cursorI, "id");
            int iD2 = m9.b.d(cursorI, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            int iD3 = m9.b.d(cursorI, "worker_class_name");
            int iD4 = m9.b.d(cursorI, "input_merger_class_name");
            int iD5 = m9.b.d(cursorI, "input");
            int iD6 = m9.b.d(cursorI, "output");
            int iD7 = m9.b.d(cursorI, "initial_delay");
            int iD8 = m9.b.d(cursorI, "interval_duration");
            int iD9 = m9.b.d(cursorI, "flex_duration");
            int iD10 = m9.b.d(cursorI, "run_attempt_count");
            int iD11 = m9.b.d(cursorI, "backoff_policy");
            int iD12 = m9.b.d(cursorI, "backoff_delay_duration");
            int iD13 = m9.b.d(cursorI, "last_enqueue_time");
            int iD14 = m9.b.d(cursorI, "minimum_retention_duration");
            r0Var = r0VarA;
            try {
                int iD15 = m9.b.d(cursorI, "schedule_requested_at");
                int iD16 = m9.b.d(cursorI, "run_in_foreground");
                int iD17 = m9.b.d(cursorI, "out_of_quota_policy");
                int iD18 = m9.b.d(cursorI, "period_count");
                int iD19 = m9.b.d(cursorI, "generation");
                int iD20 = m9.b.d(cursorI, "next_schedule_time_override");
                int iD21 = m9.b.d(cursorI, "next_schedule_time_override_generation");
                int iD22 = m9.b.d(cursorI, "stop_reason");
                int iD23 = m9.b.d(cursorI, "trace_tag");
                int iD24 = m9.b.d(cursorI, "required_network_type");
                int iD25 = m9.b.d(cursorI, "required_network_request");
                int iD26 = m9.b.d(cursorI, "requires_charging");
                int iD27 = m9.b.d(cursorI, "requires_device_idle");
                int iD28 = m9.b.d(cursorI, "requires_battery_not_low");
                int iD29 = m9.b.d(cursorI, "requires_storage_not_low");
                int iD30 = m9.b.d(cursorI, "trigger_content_update_delay");
                int iD31 = m9.b.d(cursorI, "trigger_max_content_delay");
                int iD32 = m9.b.d(cursorI, "content_uri_triggers");
                if (cursorI.moveToFirst()) {
                    uVar = new u(cursorI.getString(iD), d0.g(cursorI.getInt(iD2)), cursorI.getString(iD3), cursorI.getString(iD4), androidx.p000work.f.b(cursorI.getBlob(iD5)), androidx.p000work.f.b(cursorI.getBlob(iD6)), cursorI.getLong(iD7), cursorI.getLong(iD8), cursorI.getLong(iD9), new androidx.p000work.e(d0.l(cursorI.getBlob(iD25)), d0.e(cursorI.getInt(iD24)), cursorI.getInt(iD26) != 0, cursorI.getInt(iD27) != 0, cursorI.getInt(iD28) != 0, cursorI.getInt(iD29) != 0, cursorI.getLong(iD30), cursorI.getLong(iD31), d0.b(cursorI.getBlob(iD32))), cursorI.getInt(iD10), d0.d(cursorI.getInt(iD11)), cursorI.getLong(iD12), cursorI.getLong(iD13), cursorI.getLong(iD14), cursorI.getLong(iD15), cursorI.getInt(iD16) != 0, d0.f(cursorI.getInt(iD17)), cursorI.getInt(iD18), cursorI.getInt(iD19), cursorI.getLong(iD20), cursorI.getInt(iD21), cursorI.getInt(iD22), cursorI.isNull(iD23) ? null : cursorI.getString(iD23));
                } else {
                    uVar = null;
                }
                cursorI.close();
                r0Var.release();
                return uVar;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // ua.v
    public int w() {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.o.acquire();
        try {
            this.a.beginTransaction();
            try {
                int iV = gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.o.release(gVarAcquire);
                return iV;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.o.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public int x(String str, long j2) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.n.acquire();
        gVarAcquire.f(1, j2);
        gVarAcquire.P(2, str);
        try {
            this.a.beginTransaction();
            try {
                int iV = gVarAcquire.v();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.n.release(gVarAcquire);
                return iV;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.n.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // ua.v
    public List<u.IdAndState> y(String str) {
        r0 r0VarA = r0.a("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(new u.IdAndState(cursorI.getString(0), d0.g(cursorI.getInt(1))));
            }
            cursorI.close();
            r0VarA.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            r0VarA.release();
            throw th2;
        }
    }

    @Override // ua.v
    public po0.i<Boolean> z() {
        return androidx.coroutines.e.a(this.a, false, new String[]{"workspec"}, new l(r0.a("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0)));
    }
}
