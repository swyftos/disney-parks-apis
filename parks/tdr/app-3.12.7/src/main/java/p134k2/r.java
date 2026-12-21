package p134k2;

import android.database.Cursor;
import androidx.p013lifecycle.LiveData;
import androidx.room.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import p030c2.u;

/* JADX INFO: compiled from: WorkSpecDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.f f47063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.b<p> f47064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f47065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f47066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f47067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f47068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f47069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final m f47070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f47071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f47072j;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class a implements Callable<List<p.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.room.i f47073a;

        a(androidx.room.i iVar) {
            this.f47073a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<p.c> call() throws Exception {
            r.this.f47063a.c();
            try {
                Cursor cursorB = Q1.c.b(r.this.f47063a, this.f47073a, true, null);
                try {
                    int iC = Q1.b.c(cursorB, "id");
                    int iC2 = Q1.b.c(cursorB, "state");
                    int iC3 = Q1.b.c(cursorB, "output");
                    int iC4 = Q1.b.c(cursorB, "run_attempt_count");
                    S.a aVar = new S.a();
                    S.a aVar2 = new S.a();
                    while (cursorB.moveToNext()) {
                        if (!cursorB.isNull(iC)) {
                            String string = cursorB.getString(iC);
                            if (((ArrayList) aVar.get(string)) == null) {
                                aVar.put(string, new ArrayList());
                            }
                        }
                        if (!cursorB.isNull(iC)) {
                            String string2 = cursorB.getString(iC);
                            if (((ArrayList) aVar2.get(string2)) == null) {
                                aVar2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorB.moveToPosition(-1);
                    r.this.v(aVar);
                    r.this.u(aVar2);
                    ArrayList arrayList = new ArrayList(cursorB.getCount());
                    while (cursorB.moveToNext()) {
                        ArrayList arrayList2 = !cursorB.isNull(iC) ? (ArrayList) aVar.get(cursorB.getString(iC)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorB.isNull(iC) ? (ArrayList) aVar2.get(cursorB.getString(iC)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        p.c cVar = new p.c();
                        cVar.f47057a = cursorB.getString(iC);
                        cVar.f47058b = v.g(cursorB.getInt(iC2));
                        cVar.f47059c = androidx.work.b.g(cursorB.getBlob(iC3));
                        cVar.f47060d = cursorB.getInt(iC4);
                        cVar.f47061e = arrayList2;
                        cVar.f47062f = arrayList3;
                        arrayList.add(cVar);
                    }
                    r.this.f47063a.t();
                    cursorB.close();
                    r.this.f47063a.g();
                    return arrayList;
                } catch (Throwable th) {
                    cursorB.close();
                    throw th;
                }
            } catch (Throwable th2) {
                r.this.f47063a.g();
                throw th2;
            }
        }

        protected void finalize() {
            this.f47073a.D();
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class b extends androidx.room.b<p> {
        b(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(S1.f fVar, p pVar) throws Throwable {
            String str = pVar.f47037a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            fVar.w0(2, v.j(pVar.f47038b));
            String str2 = pVar.f47039c;
            if (str2 == null) {
                fVar.O0(3);
            } else {
                fVar.n0(3, str2);
            }
            String str3 = pVar.f47040d;
            if (str3 == null) {
                fVar.O0(4);
            } else {
                fVar.n0(4, str3);
            }
            byte[] bArrM = androidx.work.b.m(pVar.f47041e);
            if (bArrM == null) {
                fVar.O0(5);
            } else {
                fVar.x0(5, bArrM);
            }
            byte[] bArrM2 = androidx.work.b.m(pVar.f47042f);
            if (bArrM2 == null) {
                fVar.O0(6);
            } else {
                fVar.x0(6, bArrM2);
            }
            fVar.w0(7, pVar.f47043g);
            fVar.w0(8, pVar.f47044h);
            fVar.w0(9, pVar.f47045i);
            fVar.w0(10, pVar.f47047k);
            fVar.w0(11, v.a(pVar.f47048l));
            fVar.w0(12, pVar.f47049m);
            fVar.w0(13, pVar.f47050n);
            fVar.w0(14, pVar.f47051o);
            fVar.w0(15, pVar.f47052p);
            fVar.w0(16, pVar.f47053q ? 1L : 0L);
            fVar.w0(17, v.i(pVar.f47054r));
            p030c2.b bVar = pVar.f47046j;
            if (bVar == null) {
                fVar.O0(18);
                fVar.O0(19);
                fVar.O0(20);
                fVar.O0(21);
                fVar.O0(22);
                fVar.O0(23);
                fVar.O0(24);
                fVar.O0(25);
                return;
            }
            fVar.w0(18, v.h(bVar.b()));
            fVar.w0(19, bVar.g() ? 1L : 0L);
            fVar.w0(20, bVar.h() ? 1L : 0L);
            fVar.w0(21, bVar.f() ? 1L : 0L);
            fVar.w0(22, bVar.i() ? 1L : 0L);
            fVar.w0(23, bVar.c());
            fVar.w0(24, bVar.d());
            byte[] bArrC = v.c(bVar.a());
            if (bArrC == null) {
                fVar.O0(25);
            } else {
                fVar.x0(25, bArrC);
            }
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class c extends m {
        c(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class d extends m {
        d(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class e extends m {
        e(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class f extends m {
        f(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class g extends m {
        g(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class h extends m {
        h(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class i extends m {
        i(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class j extends m {
        j(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r(androidx.room.f fVar) {
        this.f47063a = fVar;
        this.f47064b = new b(fVar);
        this.f47065c = new c(fVar);
        this.f47066d = new d(fVar);
        this.f47067e = new e(fVar);
        this.f47068f = new f(fVar);
        this.f47069g = new g(fVar);
        this.f47070h = new h(fVar);
        this.f47071i = new i(fVar);
        this.f47072j = new j(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(S.a<String, ArrayList<androidx.work.b>> aVar) {
        ArrayList<androidx.work.b> arrayList;
        Set<String> setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.getSize() > 999) {
            S.a<String, ArrayList<androidx.work.b>> aVar2 = new S.a<>(999);
            int size = aVar.getSize();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                aVar2.put(aVar.f(i10), aVar.j(i10));
                i10++;
                i11++;
                if (i11 == 999) {
                    u(aVar2);
                    aVar2 = new S.a<>(999);
                    i11 = 0;
                }
            }
            if (i11 > 0) {
                u(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbB = Q1.e.b();
        sbB.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        Q1.e.a(sbB, size2);
        sbB.append(")");
        androidx.room.i iVarH = androidx.room.i.h(sbB.toString(), size2);
        int i12 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                iVarH.O0(i12);
            } else {
                iVarH.n0(i12, str);
            }
            i12++;
        }
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iB = Q1.b.b(cursorB, "work_spec_id");
            if (iB == -1) {
                cursorB.close();
                return;
            }
            while (cursorB.moveToNext()) {
                if (!cursorB.isNull(iB) && (arrayList = aVar.get(cursorB.getString(iB))) != null) {
                    arrayList.add(androidx.work.b.g(cursorB.getBlob(0)));
                }
            }
            cursorB.close();
        } catch (Throwable th) {
            cursorB.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(S.a<String, ArrayList<String>> aVar) {
        ArrayList<String> arrayList;
        Set<String> setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.getSize() > 999) {
            S.a<String, ArrayList<String>> aVar2 = new S.a<>(999);
            int size = aVar.getSize();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                aVar2.put(aVar.f(i10), aVar.j(i10));
                i10++;
                i11++;
                if (i11 == 999) {
                    v(aVar2);
                    aVar2 = new S.a<>(999);
                    i11 = 0;
                }
            }
            if (i11 > 0) {
                v(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbB = Q1.e.b();
        sbB.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        Q1.e.a(sbB, size2);
        sbB.append(")");
        androidx.room.i iVarH = androidx.room.i.h(sbB.toString(), size2);
        int i12 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                iVarH.O0(i12);
            } else {
                iVarH.n0(i12, str);
            }
            i12++;
        }
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iB = Q1.b.b(cursorB, "work_spec_id");
            if (iB == -1) {
                cursorB.close();
                return;
            }
            while (cursorB.moveToNext()) {
                if (!cursorB.isNull(iB) && (arrayList = aVar.get(cursorB.getString(iB))) != null) {
                    arrayList.add(cursorB.getString(0));
                }
            }
            cursorB.close();
        } catch (Throwable th) {
            cursorB.close();
            throw th;
        }
    }

    @Override // p134k2.q
    public List<p> a(long j10) throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        iVarH.w0(1, j10);
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "required_network_type");
            int iC2 = Q1.b.c(cursorB, "requires_charging");
            int iC3 = Q1.b.c(cursorB, "requires_device_idle");
            int iC4 = Q1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = Q1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = Q1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = Q1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = Q1.b.c(cursorB, "content_uri_triggers");
            int iC9 = Q1.b.c(cursorB, "id");
            int iC10 = Q1.b.c(cursorB, "state");
            int iC11 = Q1.b.c(cursorB, "worker_class_name");
            int iC12 = Q1.b.c(cursorB, "input_merger_class_name");
            int iC13 = Q1.b.c(cursorB, "input");
            int iC14 = Q1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = Q1.b.c(cursorB, "initial_delay");
                int iC16 = Q1.b.c(cursorB, "interval_duration");
                int iC17 = Q1.b.c(cursorB, "flex_duration");
                int iC18 = Q1.b.c(cursorB, "run_attempt_count");
                int iC19 = Q1.b.c(cursorB, "backoff_policy");
                int iC20 = Q1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = Q1.b.c(cursorB, "period_start_time");
                int iC22 = Q1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = Q1.b.c(cursorB, "schedule_requested_at");
                int iC24 = Q1.b.c(cursorB, "run_in_foreground");
                int iC25 = Q1.b.c(cursorB, "out_of_quota_policy");
                int i10 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i11 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i12 = iC11;
                    p030c2.b bVar = new p030c2.b();
                    int i13 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i14 = iC2;
                    int i15 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f47038b = v.g(cursorB.getInt(iC10));
                    pVar.f47040d = cursorB.getString(iC12);
                    pVar.f47041e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i16 = i10;
                    pVar.f47042f = androidx.work.b.g(cursorB.getBlob(i16));
                    int i17 = iC15;
                    int i18 = iC4;
                    int i19 = iC5;
                    pVar.f47043g = cursorB.getLong(i17);
                    int i20 = iC16;
                    int i21 = iC6;
                    pVar.f47044h = cursorB.getLong(i20);
                    int i22 = iC17;
                    pVar.f47045i = cursorB.getLong(i22);
                    int i23 = iC18;
                    pVar.f47047k = cursorB.getInt(i23);
                    int i24 = iC19;
                    pVar.f47048l = v.d(cursorB.getInt(i24));
                    iC18 = i23;
                    int i25 = iC20;
                    pVar.f47049m = cursorB.getLong(i25);
                    int i26 = iC21;
                    pVar.f47050n = cursorB.getLong(i26);
                    int i27 = iC22;
                    pVar.f47051o = cursorB.getLong(i27);
                    int i28 = iC23;
                    pVar.f47052p = cursorB.getLong(i28);
                    int i29 = iC24;
                    pVar.f47053q = cursorB.getInt(i29) != 0;
                    int i30 = iC25;
                    pVar.f47054r = v.f(cursorB.getInt(i30));
                    pVar.f47046j = bVar;
                    arrayList.add(pVar);
                    iC6 = i21;
                    iC16 = i20;
                    iC17 = i22;
                    iC21 = i26;
                    i10 = i16;
                    iC24 = i29;
                    iC2 = i14;
                    iC19 = i24;
                    iC20 = i25;
                    iC11 = i12;
                    iC3 = i15;
                    iC = i13;
                    iC25 = i30;
                    iC4 = i18;
                    iC15 = i17;
                    iC22 = i27;
                    iC23 = i28;
                    iC5 = i19;
                    iC9 = i11;
                }
                cursorB.close();
                iVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p134k2.q
    public List<p> b() throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "required_network_type");
            int iC2 = Q1.b.c(cursorB, "requires_charging");
            int iC3 = Q1.b.c(cursorB, "requires_device_idle");
            int iC4 = Q1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = Q1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = Q1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = Q1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = Q1.b.c(cursorB, "content_uri_triggers");
            int iC9 = Q1.b.c(cursorB, "id");
            int iC10 = Q1.b.c(cursorB, "state");
            int iC11 = Q1.b.c(cursorB, "worker_class_name");
            int iC12 = Q1.b.c(cursorB, "input_merger_class_name");
            int iC13 = Q1.b.c(cursorB, "input");
            int iC14 = Q1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = Q1.b.c(cursorB, "initial_delay");
                int iC16 = Q1.b.c(cursorB, "interval_duration");
                int iC17 = Q1.b.c(cursorB, "flex_duration");
                int iC18 = Q1.b.c(cursorB, "run_attempt_count");
                int iC19 = Q1.b.c(cursorB, "backoff_policy");
                int iC20 = Q1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = Q1.b.c(cursorB, "period_start_time");
                int iC22 = Q1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = Q1.b.c(cursorB, "schedule_requested_at");
                int iC24 = Q1.b.c(cursorB, "run_in_foreground");
                int iC25 = Q1.b.c(cursorB, "out_of_quota_policy");
                int i10 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i11 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i12 = iC11;
                    p030c2.b bVar = new p030c2.b();
                    int i13 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i14 = iC2;
                    int i15 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f47038b = v.g(cursorB.getInt(iC10));
                    pVar.f47040d = cursorB.getString(iC12);
                    pVar.f47041e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i16 = i10;
                    pVar.f47042f = androidx.work.b.g(cursorB.getBlob(i16));
                    int i17 = iC15;
                    int i18 = iC4;
                    int i19 = iC5;
                    pVar.f47043g = cursorB.getLong(i17);
                    int i20 = iC16;
                    int i21 = iC6;
                    pVar.f47044h = cursorB.getLong(i20);
                    int i22 = iC17;
                    pVar.f47045i = cursorB.getLong(i22);
                    int i23 = iC18;
                    pVar.f47047k = cursorB.getInt(i23);
                    int i24 = iC19;
                    pVar.f47048l = v.d(cursorB.getInt(i24));
                    iC18 = i23;
                    int i25 = iC20;
                    pVar.f47049m = cursorB.getLong(i25);
                    int i26 = iC21;
                    pVar.f47050n = cursorB.getLong(i26);
                    int i27 = iC22;
                    pVar.f47051o = cursorB.getLong(i27);
                    int i28 = iC23;
                    pVar.f47052p = cursorB.getLong(i28);
                    int i29 = iC24;
                    pVar.f47053q = cursorB.getInt(i29) != 0;
                    int i30 = iC25;
                    pVar.f47054r = v.f(cursorB.getInt(i30));
                    pVar.f47046j = bVar;
                    arrayList.add(pVar);
                    iC21 = i26;
                    iC6 = i21;
                    iC16 = i20;
                    iC17 = i22;
                    i10 = i16;
                    iC24 = i29;
                    iC2 = i14;
                    iC19 = i24;
                    iC20 = i25;
                    iC11 = i12;
                    iC = i13;
                    iC3 = i15;
                    iC25 = i30;
                    iC4 = i18;
                    iC15 = i17;
                    iC22 = i27;
                    iC23 = i28;
                    iC5 = i19;
                    iC9 = i11;
                }
                cursorB.close();
                iVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p134k2.q
    public int c(u.a aVar, String... strArr) {
        this.f47063a.b();
        StringBuilder sbB = Q1.e.b();
        sbB.append("UPDATE workspec SET state=");
        sbB.append("?");
        sbB.append(" WHERE id IN (");
        Q1.e.a(sbB, strArr.length);
        sbB.append(")");
        S1.f fVarD = this.f47063a.d(sbB.toString());
        fVarD.w0(1, v.j(aVar));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                fVarD.O0(i10);
            } else {
                fVarD.n0(i10, str);
            }
            i10++;
        }
        this.f47063a.c();
        try {
            int iU = fVarD.u();
            this.f47063a.t();
            return iU;
        } finally {
            this.f47063a.g();
        }
    }

    @Override // p134k2.q
    public List<String> d(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            cursorB.close();
            iVarH.D();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.D();
            throw th;
        }
    }

    @Override // p134k2.q
    public void delete(String str) {
        this.f47063a.b();
        S1.f fVarA = this.f47065c.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.n0(1, str);
        }
        this.f47063a.c();
        try {
            fVarA.u();
            this.f47063a.t();
        } finally {
            this.f47063a.g();
            this.f47065c.f(fVarA);
        }
    }

    @Override // p134k2.q
    public u.a e(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            return cursorB.moveToFirst() ? v.g(cursorB.getInt(0)) : null;
        } finally {
            cursorB.close();
            iVarH.D();
        }
    }

    @Override // p134k2.q
    public p f(String str) throws Throwable {
        androidx.room.i iVar;
        p pVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "required_network_type");
            int iC2 = Q1.b.c(cursorB, "requires_charging");
            int iC3 = Q1.b.c(cursorB, "requires_device_idle");
            int iC4 = Q1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = Q1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = Q1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = Q1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = Q1.b.c(cursorB, "content_uri_triggers");
            int iC9 = Q1.b.c(cursorB, "id");
            int iC10 = Q1.b.c(cursorB, "state");
            int iC11 = Q1.b.c(cursorB, "worker_class_name");
            int iC12 = Q1.b.c(cursorB, "input_merger_class_name");
            int iC13 = Q1.b.c(cursorB, "input");
            int iC14 = Q1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = Q1.b.c(cursorB, "initial_delay");
                int iC16 = Q1.b.c(cursorB, "interval_duration");
                int iC17 = Q1.b.c(cursorB, "flex_duration");
                int iC18 = Q1.b.c(cursorB, "run_attempt_count");
                int iC19 = Q1.b.c(cursorB, "backoff_policy");
                int iC20 = Q1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = Q1.b.c(cursorB, "period_start_time");
                int iC22 = Q1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = Q1.b.c(cursorB, "schedule_requested_at");
                int iC24 = Q1.b.c(cursorB, "run_in_foreground");
                int iC25 = Q1.b.c(cursorB, "out_of_quota_policy");
                if (cursorB.moveToFirst()) {
                    String string = cursorB.getString(iC9);
                    String string2 = cursorB.getString(iC11);
                    p030c2.b bVar = new p030c2.b();
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar2 = new p(string, string2);
                    pVar2.f47038b = v.g(cursorB.getInt(iC10));
                    pVar2.f47040d = cursorB.getString(iC12);
                    pVar2.f47041e = androidx.work.b.g(cursorB.getBlob(iC13));
                    pVar2.f47042f = androidx.work.b.g(cursorB.getBlob(iC14));
                    pVar2.f47043g = cursorB.getLong(iC15);
                    pVar2.f47044h = cursorB.getLong(iC16);
                    pVar2.f47045i = cursorB.getLong(iC17);
                    pVar2.f47047k = cursorB.getInt(iC18);
                    pVar2.f47048l = v.d(cursorB.getInt(iC19));
                    pVar2.f47049m = cursorB.getLong(iC20);
                    pVar2.f47050n = cursorB.getLong(iC21);
                    pVar2.f47051o = cursorB.getLong(iC22);
                    pVar2.f47052p = cursorB.getLong(iC23);
                    pVar2.f47053q = cursorB.getInt(iC24) != 0;
                    pVar2.f47054r = v.f(cursorB.getInt(iC25));
                    pVar2.f47046j = bVar;
                    pVar = pVar2;
                } else {
                    pVar = null;
                }
                cursorB.close();
                iVar.D();
                return pVar;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p134k2.q
    public List<androidx.work.b> g(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(androidx.work.b.g(cursorB.getBlob(0)));
            }
            cursorB.close();
            iVarH.D();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.D();
            throw th;
        }
    }

    @Override // p134k2.q
    public List<p> h(int i10) throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        iVarH.w0(1, i10);
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "required_network_type");
            int iC2 = Q1.b.c(cursorB, "requires_charging");
            int iC3 = Q1.b.c(cursorB, "requires_device_idle");
            int iC4 = Q1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = Q1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = Q1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = Q1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = Q1.b.c(cursorB, "content_uri_triggers");
            int iC9 = Q1.b.c(cursorB, "id");
            int iC10 = Q1.b.c(cursorB, "state");
            int iC11 = Q1.b.c(cursorB, "worker_class_name");
            int iC12 = Q1.b.c(cursorB, "input_merger_class_name");
            int iC13 = Q1.b.c(cursorB, "input");
            int iC14 = Q1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = Q1.b.c(cursorB, "initial_delay");
                int iC16 = Q1.b.c(cursorB, "interval_duration");
                int iC17 = Q1.b.c(cursorB, "flex_duration");
                int iC18 = Q1.b.c(cursorB, "run_attempt_count");
                int iC19 = Q1.b.c(cursorB, "backoff_policy");
                int iC20 = Q1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = Q1.b.c(cursorB, "period_start_time");
                int iC22 = Q1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = Q1.b.c(cursorB, "schedule_requested_at");
                int iC24 = Q1.b.c(cursorB, "run_in_foreground");
                int iC25 = Q1.b.c(cursorB, "out_of_quota_policy");
                int i11 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i12 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i13 = iC11;
                    p030c2.b bVar = new p030c2.b();
                    int i14 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i15 = iC2;
                    int i16 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f47038b = v.g(cursorB.getInt(iC10));
                    pVar.f47040d = cursorB.getString(iC12);
                    pVar.f47041e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i17 = i11;
                    pVar.f47042f = androidx.work.b.g(cursorB.getBlob(i17));
                    int i18 = iC15;
                    int i19 = iC4;
                    int i20 = iC5;
                    pVar.f47043g = cursorB.getLong(i18);
                    int i21 = iC16;
                    int i22 = iC6;
                    pVar.f47044h = cursorB.getLong(i21);
                    int i23 = iC17;
                    pVar.f47045i = cursorB.getLong(i23);
                    int i24 = iC18;
                    pVar.f47047k = cursorB.getInt(i24);
                    int i25 = iC19;
                    pVar.f47048l = v.d(cursorB.getInt(i25));
                    iC18 = i24;
                    int i26 = iC20;
                    pVar.f47049m = cursorB.getLong(i26);
                    int i27 = iC21;
                    pVar.f47050n = cursorB.getLong(i27);
                    int i28 = iC22;
                    pVar.f47051o = cursorB.getLong(i28);
                    int i29 = iC23;
                    pVar.f47052p = cursorB.getLong(i29);
                    int i30 = iC24;
                    pVar.f47053q = cursorB.getInt(i30) != 0;
                    int i31 = iC25;
                    pVar.f47054r = v.f(cursorB.getInt(i31));
                    pVar.f47046j = bVar;
                    arrayList.add(pVar);
                    iC21 = i27;
                    iC6 = i22;
                    iC16 = i21;
                    iC17 = i23;
                    i11 = i17;
                    iC24 = i30;
                    iC2 = i15;
                    iC19 = i25;
                    iC20 = i26;
                    iC11 = i13;
                    iC3 = i16;
                    iC = i14;
                    iC25 = i31;
                    iC4 = i19;
                    iC15 = i18;
                    iC22 = i28;
                    iC23 = i29;
                    iC5 = i20;
                    iC9 = i12;
                }
                cursorB.close();
                iVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p134k2.q
    public int i() {
        this.f47063a.b();
        S1.f fVarA = this.f47071i.a();
        this.f47063a.c();
        try {
            int iU = fVarA.u();
            this.f47063a.t();
            return iU;
        } finally {
            this.f47063a.g();
            this.f47071i.f(fVarA);
        }
    }

    @Override // p134k2.q
    public int j(String str, long j10) {
        this.f47063a.b();
        S1.f fVarA = this.f47070h.a();
        fVarA.w0(1, j10);
        if (str == null) {
            fVarA.O0(2);
        } else {
            fVarA.n0(2, str);
        }
        this.f47063a.c();
        try {
            int iU = fVarA.u();
            this.f47063a.t();
            return iU;
        } finally {
            this.f47063a.g();
            this.f47070h.f(fVarA);
        }
    }

    @Override // p134k2.q
    public List<p.b> k(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.n0(1, str);
        }
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "id");
            int iC2 = Q1.b.c(cursorB, "state");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                p.b bVar = new p.b();
                bVar.f47055a = cursorB.getString(iC);
                bVar.f47056b = v.g(cursorB.getInt(iC2));
                arrayList.add(bVar);
            }
            cursorB.close();
            iVarH.D();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.D();
            throw th;
        }
    }

    @Override // p134k2.q
    public List<p> l(int i10) throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        iVarH.w0(1, i10);
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "required_network_type");
            int iC2 = Q1.b.c(cursorB, "requires_charging");
            int iC3 = Q1.b.c(cursorB, "requires_device_idle");
            int iC4 = Q1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = Q1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = Q1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = Q1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = Q1.b.c(cursorB, "content_uri_triggers");
            int iC9 = Q1.b.c(cursorB, "id");
            int iC10 = Q1.b.c(cursorB, "state");
            int iC11 = Q1.b.c(cursorB, "worker_class_name");
            int iC12 = Q1.b.c(cursorB, "input_merger_class_name");
            int iC13 = Q1.b.c(cursorB, "input");
            int iC14 = Q1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = Q1.b.c(cursorB, "initial_delay");
                int iC16 = Q1.b.c(cursorB, "interval_duration");
                int iC17 = Q1.b.c(cursorB, "flex_duration");
                int iC18 = Q1.b.c(cursorB, "run_attempt_count");
                int iC19 = Q1.b.c(cursorB, "backoff_policy");
                int iC20 = Q1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = Q1.b.c(cursorB, "period_start_time");
                int iC22 = Q1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = Q1.b.c(cursorB, "schedule_requested_at");
                int iC24 = Q1.b.c(cursorB, "run_in_foreground");
                int iC25 = Q1.b.c(cursorB, "out_of_quota_policy");
                int i11 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i12 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i13 = iC11;
                    p030c2.b bVar = new p030c2.b();
                    int i14 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i15 = iC2;
                    int i16 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f47038b = v.g(cursorB.getInt(iC10));
                    pVar.f47040d = cursorB.getString(iC12);
                    pVar.f47041e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i17 = i11;
                    pVar.f47042f = androidx.work.b.g(cursorB.getBlob(i17));
                    int i18 = iC15;
                    int i19 = iC4;
                    int i20 = iC5;
                    pVar.f47043g = cursorB.getLong(i18);
                    int i21 = iC16;
                    int i22 = iC6;
                    pVar.f47044h = cursorB.getLong(i21);
                    int i23 = iC17;
                    pVar.f47045i = cursorB.getLong(i23);
                    int i24 = iC18;
                    pVar.f47047k = cursorB.getInt(i24);
                    int i25 = iC19;
                    pVar.f47048l = v.d(cursorB.getInt(i25));
                    iC18 = i24;
                    int i26 = iC20;
                    pVar.f47049m = cursorB.getLong(i26);
                    int i27 = iC21;
                    pVar.f47050n = cursorB.getLong(i27);
                    int i28 = iC22;
                    pVar.f47051o = cursorB.getLong(i28);
                    int i29 = iC23;
                    pVar.f47052p = cursorB.getLong(i29);
                    int i30 = iC24;
                    pVar.f47053q = cursorB.getInt(i30) != 0;
                    int i31 = iC25;
                    pVar.f47054r = v.f(cursorB.getInt(i31));
                    pVar.f47046j = bVar;
                    arrayList.add(pVar);
                    iC21 = i27;
                    iC6 = i22;
                    iC16 = i21;
                    iC17 = i23;
                    i11 = i17;
                    iC24 = i30;
                    iC2 = i15;
                    iC19 = i25;
                    iC20 = i26;
                    iC11 = i13;
                    iC3 = i16;
                    iC = i14;
                    iC25 = i31;
                    iC4 = i19;
                    iC15 = i18;
                    iC22 = i28;
                    iC23 = i29;
                    iC5 = i20;
                    iC9 = i12;
                }
                cursorB.close();
                iVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p134k2.q
    public void m(String str, androidx.work.b bVar) throws Throwable {
        this.f47063a.b();
        S1.f fVarA = this.f47066d.a();
        byte[] bArrM = androidx.work.b.m(bVar);
        if (bArrM == null) {
            fVarA.O0(1);
        } else {
            fVarA.x0(1, bArrM);
        }
        if (str == null) {
            fVarA.O0(2);
        } else {
            fVarA.n0(2, str);
        }
        this.f47063a.c();
        try {
            fVarA.u();
            this.f47063a.t();
        } finally {
            this.f47063a.g();
            this.f47066d.f(fVarA);
        }
    }

    @Override // p134k2.q
    public List<p> n() throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            int iC = Q1.b.c(cursorB, "required_network_type");
            int iC2 = Q1.b.c(cursorB, "requires_charging");
            int iC3 = Q1.b.c(cursorB, "requires_device_idle");
            int iC4 = Q1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = Q1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = Q1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = Q1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = Q1.b.c(cursorB, "content_uri_triggers");
            int iC9 = Q1.b.c(cursorB, "id");
            int iC10 = Q1.b.c(cursorB, "state");
            int iC11 = Q1.b.c(cursorB, "worker_class_name");
            int iC12 = Q1.b.c(cursorB, "input_merger_class_name");
            int iC13 = Q1.b.c(cursorB, "input");
            int iC14 = Q1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = Q1.b.c(cursorB, "initial_delay");
                int iC16 = Q1.b.c(cursorB, "interval_duration");
                int iC17 = Q1.b.c(cursorB, "flex_duration");
                int iC18 = Q1.b.c(cursorB, "run_attempt_count");
                int iC19 = Q1.b.c(cursorB, "backoff_policy");
                int iC20 = Q1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = Q1.b.c(cursorB, "period_start_time");
                int iC22 = Q1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = Q1.b.c(cursorB, "schedule_requested_at");
                int iC24 = Q1.b.c(cursorB, "run_in_foreground");
                int iC25 = Q1.b.c(cursorB, "out_of_quota_policy");
                int i10 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i11 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i12 = iC11;
                    p030c2.b bVar = new p030c2.b();
                    int i13 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i14 = iC2;
                    int i15 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f47038b = v.g(cursorB.getInt(iC10));
                    pVar.f47040d = cursorB.getString(iC12);
                    pVar.f47041e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i16 = i10;
                    pVar.f47042f = androidx.work.b.g(cursorB.getBlob(i16));
                    int i17 = iC15;
                    int i18 = iC4;
                    int i19 = iC5;
                    pVar.f47043g = cursorB.getLong(i17);
                    int i20 = iC16;
                    int i21 = iC6;
                    pVar.f47044h = cursorB.getLong(i20);
                    int i22 = iC17;
                    pVar.f47045i = cursorB.getLong(i22);
                    int i23 = iC18;
                    pVar.f47047k = cursorB.getInt(i23);
                    int i24 = iC19;
                    pVar.f47048l = v.d(cursorB.getInt(i24));
                    iC18 = i23;
                    int i25 = iC20;
                    pVar.f47049m = cursorB.getLong(i25);
                    int i26 = iC21;
                    pVar.f47050n = cursorB.getLong(i26);
                    int i27 = iC22;
                    pVar.f47051o = cursorB.getLong(i27);
                    int i28 = iC23;
                    pVar.f47052p = cursorB.getLong(i28);
                    int i29 = iC24;
                    pVar.f47053q = cursorB.getInt(i29) != 0;
                    int i30 = iC25;
                    pVar.f47054r = v.f(cursorB.getInt(i30));
                    pVar.f47046j = bVar;
                    arrayList.add(pVar);
                    iC21 = i26;
                    iC6 = i21;
                    iC16 = i20;
                    iC17 = i22;
                    i10 = i16;
                    iC24 = i29;
                    iC2 = i14;
                    iC19 = i24;
                    iC20 = i25;
                    iC11 = i12;
                    iC = i13;
                    iC3 = i15;
                    iC25 = i30;
                    iC4 = i18;
                    iC15 = i17;
                    iC22 = i27;
                    iC23 = i28;
                    iC5 = i19;
                    iC9 = i11;
                }
                cursorB.close();
                iVar.D();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.D();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p134k2.q
    public boolean o() {
        boolean z10 = false;
        androidx.room.i iVarH = androidx.room.i.h("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f47063a.b();
        Cursor cursorB = Q1.c.b(this.f47063a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst() && cursorB.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorB.close();
            iVarH.D();
        }
    }

    @Override // p134k2.q
    public int p(String str) {
        this.f47063a.b();
        S1.f fVarA = this.f47069g.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.n0(1, str);
        }
        this.f47063a.c();
        try {
            int iU = fVarA.u();
            this.f47063a.t();
            return iU;
        } finally {
            this.f47063a.g();
            this.f47069g.f(fVarA);
        }
    }

    @Override // p134k2.q
    public void q(p pVar) {
        this.f47063a.b();
        this.f47063a.c();
        try {
            this.f47064b.h(pVar);
            this.f47063a.t();
        } finally {
            this.f47063a.g();
        }
    }

    @Override // p134k2.q
    public LiveData<List<p.c>> r(List<String> list) {
        StringBuilder sbB = Q1.e.b();
        sbB.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        Q1.e.a(sbB, size);
        sbB.append(")");
        androidx.room.i iVarH = androidx.room.i.h(sbB.toString(), size);
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                iVarH.O0(i10);
            } else {
                iVarH.n0(i10, str);
            }
            i10++;
        }
        return this.f47063a.i().d(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new a(iVarH));
    }

    @Override // p134k2.q
    public int s(String str) {
        this.f47063a.b();
        S1.f fVarA = this.f47068f.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.n0(1, str);
        }
        this.f47063a.c();
        try {
            int iU = fVarA.u();
            this.f47063a.t();
            return iU;
        } finally {
            this.f47063a.g();
            this.f47068f.f(fVarA);
        }
    }

    @Override // p134k2.q
    public void t(String str, long j10) {
        this.f47063a.b();
        S1.f fVarA = this.f47067e.a();
        fVarA.w0(1, j10);
        if (str == null) {
            fVarA.O0(2);
        } else {
            fVarA.n0(2, str);
        }
        this.f47063a.c();
        try {
            fVarA.u();
            this.f47063a.t();
        } finally {
            this.f47063a.g();
            this.f47067e.f(fVarA);
        }
    }
}
