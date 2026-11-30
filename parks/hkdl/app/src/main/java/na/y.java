package na;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import androidx.coroutines.v0;
import androidx.lifecycle.m0;
import androidx.p000work.j0;
import androidx.p000work.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t4.NetworkRequestCompat;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
                Cursor cursorG = f9.c.g(y.this.a, this.a, true, null);
                try {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    while (cursorG.moveToNext()) {
                        String string = cursorG.getString(0);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorG.getString(0);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                    }
                    cursorG.moveToPosition(-1);
                    y.this.G(map);
                    y.this.F(map2);
                    ArrayList arrayList = new ArrayList(cursorG.getCount());
                    while (cursorG.moveToNext()) {
                        String string3 = cursorG.getString(0);
                        s0.c cVarG = d0.g(cursorG.getInt(1));
                        androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(2));
                        int i = cursorG.getInt(3);
                        int i2 = cursorG.getInt(4);
                        arrayList.add(new u.WorkInfoPojo(string3, cVarG, fVarB, cursorG.getLong(14), cursorG.getLong(15), cursorG.getLong(16), new androidx.p000work.e(d0.l(cursorG.getBlob(6)), d0.e(cursorG.getInt(5)), cursorG.getInt(7) != 0, cursorG.getInt(8) != 0, cursorG.getInt(9) != 0, cursorG.getInt(10) != 0, cursorG.getLong(11), cursorG.getLong(12), d0.b(cursorG.getBlob(13))), i, d0.d(cursorG.getInt(17)), cursorG.getLong(18), cursorG.getLong(19), cursorG.getInt(20), i2, cursorG.getLong(21), cursorG.getInt(22), (ArrayList) map.get(cursorG.getString(0)), (ArrayList) map2.get(cursorG.getString(0))));
                    }
                    y.this.a.setTransactionSuccessful();
                    cursorG.close();
                    y.this.a.endTransaction();
                    return arrayList;
                } catch (Throwable th2) {
                    cursorG.close();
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
        public void bind(k9.g gVar, u uVar) {
            gVar.L(1, uVar.id);
            d0 d0Var = d0.a;
            gVar.d(2, d0.k(uVar.state));
            gVar.L(3, uVar.workerClassName);
            gVar.L(4, uVar.inputMergerClassName);
            gVar.e(5, androidx.p000work.f.j(uVar.input));
            gVar.e(6, androidx.p000work.f.j(uVar.output));
            gVar.d(7, uVar.initialDelay);
            gVar.d(8, uVar.intervalDuration);
            gVar.d(9, uVar.flexDuration);
            gVar.d(10, uVar.runAttemptCount);
            gVar.d(11, d0.a(uVar.backoffPolicy));
            gVar.d(12, uVar.backoffDelayDuration);
            gVar.d(13, uVar.lastEnqueueTime);
            gVar.d(14, uVar.minimumRetentionDuration);
            gVar.d(15, uVar.scheduleRequestedAt);
            gVar.d(16, uVar.expedited ? 1L : 0L);
            gVar.d(17, d0.i(uVar.outOfQuotaPolicy));
            gVar.d(18, uVar.getPeriodCount());
            gVar.d(19, uVar.getGeneration());
            gVar.d(20, uVar.getNextScheduleTimeOverride());
            gVar.d(21, uVar.getNextScheduleTimeOverrideGeneration());
            gVar.d(22, uVar.getStopReason());
            if (uVar.getTraceTag() == null) {
                gVar.p(23);
            } else {
                gVar.L(23, uVar.getTraceTag());
            }
            androidx.p000work.e eVar = uVar.constraints;
            gVar.d(24, d0.h(eVar.getRequiredNetworkType()));
            gVar.e(25, d0.c(eVar.getRequiredNetworkRequestCompat()));
            gVar.d(26, eVar.getRequiresCharging() ? 1L : 0L);
            gVar.d(27, eVar.getRequiresDeviceIdle() ? 1L : 0L);
            gVar.d(28, eVar.getRequiresBatteryNotLow() ? 1L : 0L);
            gVar.d(29, eVar.getRequiresStorageNotLow() ? 1L : 0L);
            gVar.d(30, eVar.getContentTriggerUpdateDelayMillis());
            gVar.d(31, eVar.getContentTriggerMaxDelayMillis());
            gVar.e(32, d0.j(eVar.c()));
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    class k implements Callable<Boolean> {
        final /* synthetic */ r0 a;

        k(r0 r0Var) {
            this.a = r0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorG = f9.c.g(y.this.a, this.a, false, null);
            try {
                if (cursorG.moveToFirst()) {
                    boolValueOf = Boolean.valueOf(cursorG.getInt(0) != 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                return boolValueOf;
            } finally {
                cursorG.close();
            }
        }

        protected void finalize() {
            this.a.release();
        }
    }

    class l extends androidx.coroutines.i<u> {
        l(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(k9.g gVar, u uVar) {
            gVar.L(1, uVar.id);
            d0 d0Var = d0.a;
            gVar.d(2, d0.k(uVar.state));
            gVar.L(3, uVar.workerClassName);
            gVar.L(4, uVar.inputMergerClassName);
            gVar.e(5, androidx.p000work.f.j(uVar.input));
            gVar.e(6, androidx.p000work.f.j(uVar.output));
            gVar.d(7, uVar.initialDelay);
            gVar.d(8, uVar.intervalDuration);
            gVar.d(9, uVar.flexDuration);
            gVar.d(10, uVar.runAttemptCount);
            gVar.d(11, d0.a(uVar.backoffPolicy));
            gVar.d(12, uVar.backoffDelayDuration);
            gVar.d(13, uVar.lastEnqueueTime);
            gVar.d(14, uVar.minimumRetentionDuration);
            gVar.d(15, uVar.scheduleRequestedAt);
            gVar.d(16, uVar.expedited ? 1L : 0L);
            gVar.d(17, d0.i(uVar.outOfQuotaPolicy));
            gVar.d(18, uVar.getPeriodCount());
            gVar.d(19, uVar.getGeneration());
            gVar.d(20, uVar.getNextScheduleTimeOverride());
            gVar.d(21, uVar.getNextScheduleTimeOverrideGeneration());
            gVar.d(22, uVar.getStopReason());
            if (uVar.getTraceTag() == null) {
                gVar.p(23);
            } else {
                gVar.L(23, uVar.getTraceTag());
            }
            androidx.p000work.e eVar = uVar.constraints;
            gVar.d(24, d0.h(eVar.getRequiredNetworkType()));
            gVar.e(25, d0.c(eVar.getRequiredNetworkRequestCompat()));
            gVar.d(26, eVar.getRequiresCharging() ? 1L : 0L);
            gVar.d(27, eVar.getRequiresDeviceIdle() ? 1L : 0L);
            gVar.d(28, eVar.getRequiresBatteryNotLow() ? 1L : 0L);
            gVar.d(29, eVar.getRequiresStorageNotLow() ? 1L : 0L);
            gVar.d(30, eVar.getContentTriggerUpdateDelayMillis());
            gVar.d(31, eVar.getContentTriggerMaxDelayMillis());
            gVar.e(32, d0.j(eVar.c()));
            gVar.L(33, uVar.id);
        }

        @Override // androidx.coroutines.i, androidx.coroutines.v0
        protected String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    class m extends v0 {
        m(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class n extends v0 {
        n(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    class o extends v0 {
        o(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    class p extends v0 {
        p(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    class q extends v0 {
        q(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class r extends v0 {
        r(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    class s extends v0 {
        s(f0 f0Var) {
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
        this.c = new l(f0Var);
        this.d = new m(f0Var);
        this.e = new n(f0Var);
        this.f = new o(f0Var);
        this.g = new p(f0Var);
        this.h = new q(f0Var);
        this.i = new r(f0Var);
        this.j = new s(f0Var);
        this.k = new a(f0Var);
        this.l = new b(f0Var);
        this.m = new c(f0Var);
        this.n = new d(f0Var);
        this.o = new e(f0Var);
        this.p = new f(f0Var);
        this.q = new g(f0Var);
        this.r = new h(f0Var);
    }

    public static /* synthetic */ Unit D(y yVar, HashMap map) {
        yVar.F(map);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit E(y yVar, HashMap map) {
        yVar.G(map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(HashMap<String, ArrayList<androidx.p000work.f>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            f9.k.b(map, true, new Function1() { // from class: na.x
                public final Object invoke(Object obj) {
                    return y.D(this.a, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbB = f9.s.b();
        sbB.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        f9.s.a(sbB, size);
        sbB.append(")");
        r0 r0VarF = r0.f(sbB.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            r0VarF.L(i2, it.next());
            i2++;
        }
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iC = f9.b.c(cursorG, "work_spec_id");
            if (iC == -1) {
                cursorG.close();
                return;
            }
            while (cursorG.moveToNext()) {
                ArrayList<androidx.p000work.f> arrayList = map.get(cursorG.getString(iC));
                if (arrayList != null) {
                    arrayList.add(androidx.p000work.f.b(cursorG.getBlob(0)));
                }
            }
            cursorG.close();
        } catch (Throwable th2) {
            cursorG.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(HashMap<String, ArrayList<String>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            f9.k.b(map, true, new Function1() { // from class: na.w
                public final Object invoke(Object obj) {
                    return y.E(this.a, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbB = f9.s.b();
        sbB.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        f9.s.a(sbB, size);
        sbB.append(")");
        r0 r0VarF = r0.f(sbB.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            r0VarF.L(i2, it.next());
            i2++;
        }
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iC = f9.b.c(cursorG, "work_spec_id");
            if (iC == -1) {
                cursorG.close();
                return;
            }
            while (cursorG.moveToNext()) {
                ArrayList<String> arrayList = map.get(cursorG.getString(iC));
                if (arrayList != null) {
                    arrayList.add(cursorG.getString(0));
                }
            }
            cursorG.close();
        } catch (Throwable th2) {
            cursorG.close();
            throw th2;
        }
    }

    public static List<Class<?>> K() {
        return Collections.EMPTY_LIST;
    }

    @Override // na.v
    public void A(String str, androidx.p000work.f fVar) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.h.acquire();
        gVarAcquire.e(1, androidx.p000work.f.j(fVar));
        gVarAcquire.L(2, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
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

    @Override // na.v
    public List<u> B() throws Throwable {
        r0 r0Var;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE state=1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iD);
                    s0.c cVarG = d0.g(cursorG.getInt(iD2));
                    String string2 = cursorG.getString(iD3);
                    String string3 = cursorG.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorG.getBlob(iD6));
                    long j2 = cursorG.getLong(iD7);
                    long j3 = cursorG.getLong(iD8);
                    long j4 = cursorG.getLong(iD9);
                    int i3 = cursorG.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorG.getInt(iD11));
                    long j5 = cursorG.getLong(iD12);
                    long j10 = cursorG.getLong(iD13);
                    int i4 = i2;
                    long j11 = cursorG.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j12 = cursorG.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorG.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorG.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorG.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorG.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j13 = cursorG.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorG.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorG.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorG.isNull(i22) ? null : cursorG.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorG.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorG.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorG.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorG.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorG.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z5 = cursorG.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j14 = cursorG.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j15 = cursorG.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z5, j14, j15, d0.b(cursorG.getBlob(i31))), i3, aVarD, j5, j10, j11, j12, z, j0VarF, i14, i16, j13, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // na.v
    public int C(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.j.acquire();
        gVarAcquire.L(1, str);
        try {
            this.a.beginTransaction();
            try {
                int iR = gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.j.release(gVarAcquire);
                return iR;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.j.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.v
    public void a(String str, int i2) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.r.acquire();
        gVarAcquire.d(1, i2);
        gVarAcquire.L(2, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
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

    @Override // na.v
    public List<String> b(String str) {
        r0 r0VarF = r0.f("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(cursorG.getString(0));
            }
            cursorG.close();
            r0VarF.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorG.close();
            r0VarF.release();
            throw th2;
        }
    }

    @Override // na.v
    public s0.c c(String str) {
        r0 r0VarF = r0.f("SELECT state FROM workspec WHERE id=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        s0.c cVarG = null;
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            if (cursorG.moveToFirst()) {
                Integer numValueOf = cursorG.isNull(0) ? null : Integer.valueOf(cursorG.getInt(0));
                if (numValueOf != null) {
                    d0 d0Var = d0.a;
                    cVarG = d0.g(numValueOf.intValue());
                }
            }
            return cVarG;
        } finally {
            cursorG.close();
            r0VarF.release();
        }
    }

    @Override // na.v
    public int d(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.f.acquire();
        gVarAcquire.L(1, str);
        try {
            this.a.beginTransaction();
            try {
                int iR = gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.f.release(gVarAcquire);
                return iR;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.v
    public void delete(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.d.acquire();
        gVarAcquire.L(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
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

    @Override // na.v
    public List<androidx.p000work.f> e(String str) {
        r0 r0VarF = r0.f("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(androidx.p000work.f.b(cursorG.getBlob(0)));
            }
            cursorG.close();
            r0VarF.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorG.close();
            r0VarF.release();
            throw th2;
        }
    }

    @Override // na.v
    public List<u.WorkInfoPojo> f(String str) {
        r0 r0VarF = r0.f("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor cursorG = f9.c.g(this.a, r0VarF, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.p000work.f>> map2 = new HashMap<>();
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorG.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorG.moveToPosition(-1);
                G(map);
                F(map2);
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string3 = cursorG.getString(0);
                    s0.c cVarG = d0.g(cursorG.getInt(1));
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(2));
                    int i2 = cursorG.getInt(3);
                    int i3 = cursorG.getInt(4);
                    arrayList.add(new u.WorkInfoPojo(string3, cVarG, fVarB, cursorG.getLong(14), cursorG.getLong(15), cursorG.getLong(16), new androidx.p000work.e(d0.l(cursorG.getBlob(6)), d0.e(cursorG.getInt(5)), cursorG.getInt(7) != 0, cursorG.getInt(8) != 0, cursorG.getInt(9) != 0, cursorG.getInt(10) != 0, cursorG.getLong(11), cursorG.getLong(12), d0.b(cursorG.getBlob(13))), i2, d0.d(cursorG.getInt(17)), cursorG.getLong(18), cursorG.getLong(19), cursorG.getInt(20), i3, cursorG.getLong(21), cursorG.getInt(22), map.get(cursorG.getString(0)), map2.get(cursorG.getString(0))));
                }
                this.a.setTransactionSuccessful();
                cursorG.close();
                r0VarF.release();
                this.a.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorG.close();
                r0VarF.release();
                throw th2;
            }
        } catch (Throwable th3) {
            this.a.endTransaction();
            throw th3;
        }
    }

    @Override // na.v
    public List<u> g(int i2) throws Throwable {
        r0 r0Var;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        r0VarF.d(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                int i3 = iD14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iD);
                    s0.c cVarG = d0.g(cursorG.getInt(iD2));
                    String string2 = cursorG.getString(iD3);
                    String string3 = cursorG.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorG.getBlob(iD6));
                    long j2 = cursorG.getLong(iD7);
                    long j3 = cursorG.getLong(iD8);
                    long j4 = cursorG.getLong(iD9);
                    int i4 = cursorG.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorG.getInt(iD11));
                    long j5 = cursorG.getLong(iD12);
                    long j10 = cursorG.getLong(iD13);
                    int i5 = i3;
                    long j11 = cursorG.getLong(i5);
                    int i10 = iD;
                    int i11 = iD15;
                    long j12 = cursorG.getLong(i11);
                    iD15 = i11;
                    int i12 = iD16;
                    boolean z = cursorG.getInt(i12) != 0;
                    iD16 = i12;
                    int i13 = iD17;
                    j0 j0VarF = d0.f(cursorG.getInt(i13));
                    iD17 = i13;
                    int i14 = iD18;
                    int i15 = cursorG.getInt(i14);
                    iD18 = i14;
                    int i16 = iD19;
                    int i17 = cursorG.getInt(i16);
                    iD19 = i16;
                    int i18 = iD20;
                    long j13 = cursorG.getLong(i18);
                    iD20 = i18;
                    int i19 = iD21;
                    int i20 = cursorG.getInt(i19);
                    iD21 = i19;
                    int i21 = iD22;
                    int i22 = cursorG.getInt(i21);
                    iD22 = i21;
                    int i23 = iD23;
                    String string4 = cursorG.isNull(i23) ? null : cursorG.getString(i23);
                    iD23 = i23;
                    int i24 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorG.getInt(i24));
                    iD24 = i24;
                    int i25 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorG.getBlob(i25));
                    iD25 = i25;
                    int i26 = iD26;
                    boolean z2 = cursorG.getInt(i26) != 0;
                    iD26 = i26;
                    int i27 = iD27;
                    boolean z3 = cursorG.getInt(i27) != 0;
                    iD27 = i27;
                    int i28 = iD28;
                    boolean z4 = cursorG.getInt(i28) != 0;
                    iD28 = i28;
                    int i29 = iD29;
                    boolean z5 = cursorG.getInt(i29) != 0;
                    iD29 = i29;
                    int i30 = iD30;
                    long j14 = cursorG.getLong(i30);
                    iD30 = i30;
                    int i31 = iD31;
                    long j15 = cursorG.getLong(i31);
                    iD31 = i31;
                    int i32 = iD32;
                    iD32 = i32;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z5, j14, j15, d0.b(cursorG.getBlob(i32))), i4, aVarD, j5, j10, j11, j12, z, j0VarF, i15, i17, j13, i20, i22, string4));
                    iD = i10;
                    i3 = i5;
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // na.v
    public int h(s0.c cVar, String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.e.acquire();
        gVarAcquire.d(1, d0.k(cVar));
        gVarAcquire.L(2, str);
        try {
            this.a.beginTransaction();
            try {
                int iR = gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.e.release(gVarAcquire);
                return iR;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.e.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.v
    public void i(String str, long j2) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.i.acquire();
        gVarAcquire.d(1, j2);
        gVarAcquire.L(2, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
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

    @Override // na.v
    public List<u> j() throws Throwable {
        r0 r0Var;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iD);
                    s0.c cVarG = d0.g(cursorG.getInt(iD2));
                    String string2 = cursorG.getString(iD3);
                    String string3 = cursorG.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorG.getBlob(iD6));
                    long j2 = cursorG.getLong(iD7);
                    long j3 = cursorG.getLong(iD8);
                    long j4 = cursorG.getLong(iD9);
                    int i3 = cursorG.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorG.getInt(iD11));
                    long j5 = cursorG.getLong(iD12);
                    long j10 = cursorG.getLong(iD13);
                    int i4 = i2;
                    long j11 = cursorG.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j12 = cursorG.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorG.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorG.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorG.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorG.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j13 = cursorG.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorG.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorG.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorG.isNull(i22) ? null : cursorG.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorG.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorG.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorG.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorG.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorG.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z5 = cursorG.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j14 = cursorG.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j15 = cursorG.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z5, j14, j15, d0.b(cursorG.getBlob(i31))), i3, aVarD, j5, j10, j11, j12, z, j0VarF, i14, i16, j13, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // na.v
    public int k(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.k.acquire();
        gVarAcquire.L(1, str);
        try {
            this.a.beginTransaction();
            try {
                int iR = gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.k.release(gVarAcquire);
                return iR;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.k.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.v
    public m0<List<u.WorkInfoPojo>> l(List<String> list) {
        StringBuilder sbB = f9.s.b();
        sbB.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        f9.s.a(sbB, size);
        sbB.append(")");
        r0 r0VarF = r0.f(sbB.toString(), size);
        Iterator<String> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            r0VarF.L(i2, it.next());
            i2++;
        }
        return this.a.getInvalidationTracker().m(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new i(r0VarF));
    }

    @Override // na.v
    public int m() {
        r0 r0VarF = r0.f("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            return cursorG.moveToFirst() ? cursorG.getInt(0) : 0;
        } finally {
            cursorG.close();
            r0VarF.release();
        }
    }

    @Override // na.v
    public void n(String str, int i2) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.m.acquire();
        gVarAcquire.L(1, str);
        gVarAcquire.d(2, i2);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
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

    @Override // na.v
    public void o(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.g.acquire();
        gVarAcquire.L(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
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

    @Override // na.v
    public void p(u uVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(uVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.v
    public List<u> q(long j2) throws Throwable {
        r0 r0Var;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        r0VarF.d(1, j2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iD);
                    s0.c cVarG = d0.g(cursorG.getInt(iD2));
                    String string2 = cursorG.getString(iD3);
                    String string3 = cursorG.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorG.getBlob(iD6));
                    long j3 = cursorG.getLong(iD7);
                    long j4 = cursorG.getLong(iD8);
                    long j5 = cursorG.getLong(iD9);
                    int i3 = cursorG.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorG.getInt(iD11));
                    long j10 = cursorG.getLong(iD12);
                    long j11 = cursorG.getLong(iD13);
                    int i4 = i2;
                    long j12 = cursorG.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j13 = cursorG.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorG.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorG.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorG.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorG.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j14 = cursorG.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorG.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorG.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorG.isNull(i22) ? null : cursorG.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorG.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorG.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorG.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorG.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorG.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z5 = cursorG.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j15 = cursorG.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j16 = cursorG.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j3, j4, j5, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z5, j15, j16, d0.b(cursorG.getBlob(i31))), i3, aVarD, j10, j11, j12, j13, z, j0VarF, i14, i16, j14, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // na.v
    public List<u> r() throws Throwable {
        r0 r0Var;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                int i2 = iD14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iD);
                    s0.c cVarG = d0.g(cursorG.getInt(iD2));
                    String string2 = cursorG.getString(iD3);
                    String string3 = cursorG.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorG.getBlob(iD6));
                    long j2 = cursorG.getLong(iD7);
                    long j3 = cursorG.getLong(iD8);
                    long j4 = cursorG.getLong(iD9);
                    int i3 = cursorG.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorG.getInt(iD11));
                    long j5 = cursorG.getLong(iD12);
                    long j10 = cursorG.getLong(iD13);
                    int i4 = i2;
                    long j11 = cursorG.getLong(i4);
                    int i5 = iD;
                    int i10 = iD15;
                    long j12 = cursorG.getLong(i10);
                    iD15 = i10;
                    int i11 = iD16;
                    boolean z = cursorG.getInt(i11) != 0;
                    iD16 = i11;
                    int i12 = iD17;
                    j0 j0VarF = d0.f(cursorG.getInt(i12));
                    iD17 = i12;
                    int i13 = iD18;
                    int i14 = cursorG.getInt(i13);
                    iD18 = i13;
                    int i15 = iD19;
                    int i16 = cursorG.getInt(i15);
                    iD19 = i15;
                    int i17 = iD20;
                    long j13 = cursorG.getLong(i17);
                    iD20 = i17;
                    int i18 = iD21;
                    int i19 = cursorG.getInt(i18);
                    iD21 = i18;
                    int i20 = iD22;
                    int i21 = cursorG.getInt(i20);
                    iD22 = i20;
                    int i22 = iD23;
                    String string4 = cursorG.isNull(i22) ? null : cursorG.getString(i22);
                    iD23 = i22;
                    int i23 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorG.getInt(i23));
                    iD24 = i23;
                    int i24 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorG.getBlob(i24));
                    iD25 = i24;
                    int i25 = iD26;
                    boolean z2 = cursorG.getInt(i25) != 0;
                    iD26 = i25;
                    int i26 = iD27;
                    boolean z3 = cursorG.getInt(i26) != 0;
                    iD27 = i26;
                    int i27 = iD28;
                    boolean z4 = cursorG.getInt(i27) != 0;
                    iD28 = i27;
                    int i28 = iD29;
                    boolean z5 = cursorG.getInt(i28) != 0;
                    iD29 = i28;
                    int i29 = iD30;
                    long j14 = cursorG.getLong(i29);
                    iD30 = i29;
                    int i30 = iD31;
                    long j15 = cursorG.getLong(i30);
                    iD31 = i30;
                    int i31 = iD32;
                    iD32 = i31;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z5, j14, j15, d0.b(cursorG.getBlob(i31))), i3, aVarD, j5, j10, j11, j12, z, j0VarF, i14, i16, j13, i19, i21, string4));
                    iD = i5;
                    i2 = i4;
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // na.v
    public u.WorkInfoPojo s(String str) {
        r0 r0VarF = r0.f("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            u.WorkInfoPojo workInfoPojo = null;
            Cursor cursorG = f9.c.g(this.a, r0VarF, true, null);
            try {
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                HashMap<String, ArrayList<androidx.p000work.f>> map2 = new HashMap<>();
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorG.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList<>());
                    }
                }
                cursorG.moveToPosition(-1);
                G(map);
                F(map2);
                if (cursorG.moveToFirst()) {
                    String string3 = cursorG.getString(0);
                    s0.c cVarG = d0.g(cursorG.getInt(1));
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(2));
                    int i2 = cursorG.getInt(3);
                    int i3 = cursorG.getInt(4);
                    workInfoPojo = new u.WorkInfoPojo(string3, cVarG, fVarB, cursorG.getLong(14), cursorG.getLong(15), cursorG.getLong(16), new androidx.p000work.e(d0.l(cursorG.getBlob(6)), d0.e(cursorG.getInt(5)), cursorG.getInt(7) != 0, cursorG.getInt(8) != 0, cursorG.getInt(9) != 0, cursorG.getInt(10) != 0, cursorG.getLong(11), cursorG.getLong(12), d0.b(cursorG.getBlob(13))), i2, d0.d(cursorG.getInt(17)), cursorG.getLong(18), cursorG.getLong(19), cursorG.getInt(20), i3, cursorG.getLong(21), cursorG.getInt(22), map.get(cursorG.getString(0)), map2.get(cursorG.getString(0)));
                }
                this.a.setTransactionSuccessful();
                cursorG.close();
                r0VarF.release();
                this.a.endTransaction();
                return workInfoPojo;
            } catch (Throwable th2) {
                cursorG.close();
                r0VarF.release();
                throw th2;
            }
        } catch (Throwable th3) {
            this.a.endTransaction();
            throw th3;
        }
    }

    @Override // na.v
    public u t(String str) throws Throwable {
        r0 r0Var;
        u uVar;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE id=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                if (cursorG.moveToFirst()) {
                    uVar = new u(cursorG.getString(iD), d0.g(cursorG.getInt(iD2)), cursorG.getString(iD3), cursorG.getString(iD4), androidx.p000work.f.b(cursorG.getBlob(iD5)), androidx.p000work.f.b(cursorG.getBlob(iD6)), cursorG.getLong(iD7), cursorG.getLong(iD8), cursorG.getLong(iD9), new androidx.p000work.e(d0.l(cursorG.getBlob(iD25)), d0.e(cursorG.getInt(iD24)), cursorG.getInt(iD26) != 0, cursorG.getInt(iD27) != 0, cursorG.getInt(iD28) != 0, cursorG.getInt(iD29) != 0, cursorG.getLong(iD30), cursorG.getLong(iD31), d0.b(cursorG.getBlob(iD32))), cursorG.getInt(iD10), d0.d(cursorG.getInt(iD11)), cursorG.getLong(iD12), cursorG.getLong(iD13), cursorG.getLong(iD14), cursorG.getLong(iD15), cursorG.getInt(iD16) != 0, d0.f(cursorG.getInt(iD17)), cursorG.getInt(iD18), cursorG.getInt(iD19), cursorG.getLong(iD20), cursorG.getInt(iD21), cursorG.getInt(iD22), cursorG.isNull(iD23) ? null : cursorG.getString(iD23));
                } else {
                    uVar = null;
                }
                cursorG.close();
                r0Var.release();
                return uVar;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // na.v
    public void u(u uVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(uVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.v
    public int v() {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.o.acquire();
        try {
            this.a.beginTransaction();
            try {
                int iR = gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.o.release(gVarAcquire);
                return iR;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.o.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.v
    public int w(String str, long j2) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.n.acquire();
        gVarAcquire.d(1, j2);
        gVarAcquire.L(2, str);
        try {
            this.a.beginTransaction();
            try {
                int iR = gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.n.release(gVarAcquire);
                return iR;
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.n.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.v
    public List<u.IdAndState> x(String str) {
        r0 r0VarF = r0.f("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(new u.IdAndState(cursorG.getString(0), d0.g(cursorG.getInt(1))));
            }
            cursorG.close();
            r0VarF.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorG.close();
            r0VarF.release();
            throw th2;
        }
    }

    @Override // na.v
    public ln0.i<Boolean> y() {
        return androidx.coroutines.e.a(this.a, false, new String[]{"workspec"}, new k(r0.f("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0)));
    }

    @Override // na.v
    public List<u> z(int i2) throws Throwable {
        r0 r0Var;
        r0 r0VarF = r0.f("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        r0VarF.d(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            int iD = f9.b.d(cursorG, "id");
            int iD2 = f9.b.d(cursorG, "state");
            int iD3 = f9.b.d(cursorG, "worker_class_name");
            int iD4 = f9.b.d(cursorG, "input_merger_class_name");
            int iD5 = f9.b.d(cursorG, "input");
            int iD6 = f9.b.d(cursorG, "output");
            int iD7 = f9.b.d(cursorG, "initial_delay");
            int iD8 = f9.b.d(cursorG, "interval_duration");
            int iD9 = f9.b.d(cursorG, "flex_duration");
            int iD10 = f9.b.d(cursorG, "run_attempt_count");
            int iD11 = f9.b.d(cursorG, "backoff_policy");
            int iD12 = f9.b.d(cursorG, "backoff_delay_duration");
            int iD13 = f9.b.d(cursorG, "last_enqueue_time");
            int iD14 = f9.b.d(cursorG, "minimum_retention_duration");
            r0Var = r0VarF;
            try {
                int iD15 = f9.b.d(cursorG, "schedule_requested_at");
                int iD16 = f9.b.d(cursorG, "run_in_foreground");
                int iD17 = f9.b.d(cursorG, "out_of_quota_policy");
                int iD18 = f9.b.d(cursorG, "period_count");
                int iD19 = f9.b.d(cursorG, "generation");
                int iD20 = f9.b.d(cursorG, "next_schedule_time_override");
                int iD21 = f9.b.d(cursorG, "next_schedule_time_override_generation");
                int iD22 = f9.b.d(cursorG, "stop_reason");
                int iD23 = f9.b.d(cursorG, "trace_tag");
                int iD24 = f9.b.d(cursorG, "required_network_type");
                int iD25 = f9.b.d(cursorG, "required_network_request");
                int iD26 = f9.b.d(cursorG, "requires_charging");
                int iD27 = f9.b.d(cursorG, "requires_device_idle");
                int iD28 = f9.b.d(cursorG, "requires_battery_not_low");
                int iD29 = f9.b.d(cursorG, "requires_storage_not_low");
                int iD30 = f9.b.d(cursorG, "trigger_content_update_delay");
                int iD31 = f9.b.d(cursorG, "trigger_max_content_delay");
                int iD32 = f9.b.d(cursorG, "content_uri_triggers");
                int i3 = iD14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iD);
                    s0.c cVarG = d0.g(cursorG.getInt(iD2));
                    String string2 = cursorG.getString(iD3);
                    String string3 = cursorG.getString(iD4);
                    androidx.p000work.f fVarB = androidx.p000work.f.b(cursorG.getBlob(iD5));
                    androidx.p000work.f fVarB2 = androidx.p000work.f.b(cursorG.getBlob(iD6));
                    long j2 = cursorG.getLong(iD7);
                    long j3 = cursorG.getLong(iD8);
                    long j4 = cursorG.getLong(iD9);
                    int i4 = cursorG.getInt(iD10);
                    androidx.p000work.a aVarD = d0.d(cursorG.getInt(iD11));
                    long j5 = cursorG.getLong(iD12);
                    long j10 = cursorG.getLong(iD13);
                    int i5 = i3;
                    long j11 = cursorG.getLong(i5);
                    int i10 = iD;
                    int i11 = iD15;
                    long j12 = cursorG.getLong(i11);
                    iD15 = i11;
                    int i12 = iD16;
                    boolean z = cursorG.getInt(i12) != 0;
                    iD16 = i12;
                    int i13 = iD17;
                    j0 j0VarF = d0.f(cursorG.getInt(i13));
                    iD17 = i13;
                    int i14 = iD18;
                    int i15 = cursorG.getInt(i14);
                    iD18 = i14;
                    int i16 = iD19;
                    int i17 = cursorG.getInt(i16);
                    iD19 = i16;
                    int i18 = iD20;
                    long j13 = cursorG.getLong(i18);
                    iD20 = i18;
                    int i19 = iD21;
                    int i20 = cursorG.getInt(i19);
                    iD21 = i19;
                    int i21 = iD22;
                    int i22 = cursorG.getInt(i21);
                    iD22 = i21;
                    int i23 = iD23;
                    String string4 = cursorG.isNull(i23) ? null : cursorG.getString(i23);
                    iD23 = i23;
                    int i24 = iD24;
                    androidx.p000work.b0 b0VarE = d0.e(cursorG.getInt(i24));
                    iD24 = i24;
                    int i25 = iD25;
                    NetworkRequestCompat networkRequestCompatL = d0.l(cursorG.getBlob(i25));
                    iD25 = i25;
                    int i26 = iD26;
                    boolean z2 = cursorG.getInt(i26) != 0;
                    iD26 = i26;
                    int i27 = iD27;
                    boolean z3 = cursorG.getInt(i27) != 0;
                    iD27 = i27;
                    int i28 = iD28;
                    boolean z4 = cursorG.getInt(i28) != 0;
                    iD28 = i28;
                    int i29 = iD29;
                    boolean z5 = cursorG.getInt(i29) != 0;
                    iD29 = i29;
                    int i30 = iD30;
                    long j14 = cursorG.getLong(i30);
                    iD30 = i30;
                    int i31 = iD31;
                    long j15 = cursorG.getLong(i31);
                    iD31 = i31;
                    int i32 = iD32;
                    iD32 = i32;
                    arrayList.add(new u(string, cVarG, string2, string3, fVarB, fVarB2, j2, j3, j4, new androidx.p000work.e(networkRequestCompatL, b0VarE, z2, z3, z4, z5, j14, j15, d0.b(cursorG.getBlob(i32))), i4, aVarD, j5, j10, j11, j12, z, j0VarF, i15, i17, j13, i20, i22, string4));
                    iD = i10;
                    i3 = i5;
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorG.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }
}
