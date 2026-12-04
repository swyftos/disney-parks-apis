package p059l2;

import android.database.Cursor;
import androidx.p005lifecycle.LiveData;
import androidx.room.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import p019d2.u;

/* JADX INFO: compiled from: WorkSpecDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.f f18101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.b<p> f18102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f18103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f18104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f18105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f18106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f18107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final m f18108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f18109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f18110j;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class a implements Callable<List<p.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.room.i f18111a;

        a(androidx.room.i iVar) {
            this.f18111a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<p.c> call() throws Exception {
            r.this.f18101a.c();
            try {
                Cursor cursorB = R1.c.b(r.this.f18101a, this.f18111a, true, null);
                try {
                    int iC = R1.b.c(cursorB, "id");
                    int iC2 = R1.b.c(cursorB, "state");
                    int iC3 = R1.b.c(cursorB, "output");
                    int iC4 = R1.b.c(cursorB, "run_attempt_count");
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
                        cVar.f18095a = cursorB.getString(iC);
                        cVar.f18096b = v.g(cursorB.getInt(iC2));
                        cVar.f18097c = androidx.work.b.g(cursorB.getBlob(iC3));
                        cVar.f18098d = cursorB.getInt(iC4);
                        cVar.f18099e = arrayList2;
                        cVar.f18100f = arrayList3;
                        arrayList.add(cVar);
                    }
                    r.this.f18101a.t();
                    cursorB.close();
                    r.this.f18101a.g();
                    return arrayList;
                } catch (Throwable th) {
                    cursorB.close();
                    throw th;
                }
            } catch (Throwable th2) {
                r.this.f18101a.g();
                throw th2;
            }
        }

        protected void finalize() {
            this.f18111a.E();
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
        public void g(T1.f fVar, p pVar) throws Throwable {
            String str = pVar.f18075a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            fVar.u0(2, v.j(pVar.f18076b));
            String str2 = pVar.f18077c;
            if (str2 == null) {
                fVar.O0(3);
            } else {
                fVar.k0(3, str2);
            }
            String str3 = pVar.f18078d;
            if (str3 == null) {
                fVar.O0(4);
            } else {
                fVar.k0(4, str3);
            }
            byte[] bArrM = androidx.work.b.m(pVar.f18079e);
            if (bArrM == null) {
                fVar.O0(5);
            } else {
                fVar.v0(5, bArrM);
            }
            byte[] bArrM2 = androidx.work.b.m(pVar.f18080f);
            if (bArrM2 == null) {
                fVar.O0(6);
            } else {
                fVar.v0(6, bArrM2);
            }
            fVar.u0(7, pVar.f18081g);
            fVar.u0(8, pVar.f18082h);
            fVar.u0(9, pVar.f18083i);
            fVar.u0(10, pVar.f18085k);
            fVar.u0(11, v.a(pVar.f18086l));
            fVar.u0(12, pVar.f18087m);
            fVar.u0(13, pVar.f18088n);
            fVar.u0(14, pVar.f18089o);
            fVar.u0(15, pVar.f18090p);
            fVar.u0(16, pVar.f18091q ? 1L : 0L);
            fVar.u0(17, v.i(pVar.f18092r));
            p019d2.b bVar = pVar.f18084j;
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
            fVar.u0(18, v.h(bVar.b()));
            fVar.u0(19, bVar.g() ? 1L : 0L);
            fVar.u0(20, bVar.h() ? 1L : 0L);
            fVar.u0(21, bVar.f() ? 1L : 0L);
            fVar.u0(22, bVar.i() ? 1L : 0L);
            fVar.u0(23, bVar.c());
            fVar.u0(24, bVar.d());
            byte[] bArrC = v.c(bVar.a());
            if (bArrC == null) {
                fVar.O0(25);
            } else {
                fVar.v0(25, bArrC);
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
        this.f18101a = fVar;
        this.f18102b = new b(fVar);
        this.f18103c = new c(fVar);
        this.f18104d = new d(fVar);
        this.f18105e = new e(fVar);
        this.f18106f = new f(fVar);
        this.f18107g = new g(fVar);
        this.f18108h = new h(fVar);
        this.f18109i = new i(fVar);
        this.f18110j = new j(fVar);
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
            int i5 = 0;
            int i6 = 0;
            while (i5 < size) {
                aVar2.put(aVar.f(i5), aVar.k(i5));
                i5++;
                i6++;
                if (i6 == 999) {
                    u(aVar2);
                    aVar2 = new S.a<>(999);
                    i6 = 0;
                }
            }
            if (i6 > 0) {
                u(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbB = R1.e.b();
        sbB.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        R1.e.a(sbB, size2);
        sbB.append(")");
        androidx.room.i iVarH = androidx.room.i.h(sbB.toString(), size2);
        int i7 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                iVarH.O0(i7);
            } else {
                iVarH.k0(i7, str);
            }
            i7++;
        }
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iB = R1.b.b(cursorB, "work_spec_id");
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
            int i5 = 0;
            int i6 = 0;
            while (i5 < size) {
                aVar2.put(aVar.f(i5), aVar.k(i5));
                i5++;
                i6++;
                if (i6 == 999) {
                    v(aVar2);
                    aVar2 = new S.a<>(999);
                    i6 = 0;
                }
            }
            if (i6 > 0) {
                v(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbB = R1.e.b();
        sbB.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        R1.e.a(sbB, size2);
        sbB.append(")");
        androidx.room.i iVarH = androidx.room.i.h(sbB.toString(), size2);
        int i7 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                iVarH.O0(i7);
            } else {
                iVarH.k0(i7, str);
            }
            i7++;
        }
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iB = R1.b.b(cursorB, "work_spec_id");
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

    @Override // p059l2.q
    public List<p> a(long j5) throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        iVarH.u0(1, j5);
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "required_network_type");
            int iC2 = R1.b.c(cursorB, "requires_charging");
            int iC3 = R1.b.c(cursorB, "requires_device_idle");
            int iC4 = R1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = R1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = R1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = R1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = R1.b.c(cursorB, "content_uri_triggers");
            int iC9 = R1.b.c(cursorB, "id");
            int iC10 = R1.b.c(cursorB, "state");
            int iC11 = R1.b.c(cursorB, "worker_class_name");
            int iC12 = R1.b.c(cursorB, "input_merger_class_name");
            int iC13 = R1.b.c(cursorB, "input");
            int iC14 = R1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = R1.b.c(cursorB, "initial_delay");
                int iC16 = R1.b.c(cursorB, "interval_duration");
                int iC17 = R1.b.c(cursorB, "flex_duration");
                int iC18 = R1.b.c(cursorB, "run_attempt_count");
                int iC19 = R1.b.c(cursorB, "backoff_policy");
                int iC20 = R1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = R1.b.c(cursorB, "period_start_time");
                int iC22 = R1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = R1.b.c(cursorB, "schedule_requested_at");
                int iC24 = R1.b.c(cursorB, "run_in_foreground");
                int iC25 = R1.b.c(cursorB, "out_of_quota_policy");
                int i5 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i6 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i7 = iC11;
                    p019d2.b bVar = new p019d2.b();
                    int i8 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i9 = iC2;
                    int i10 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18076b = v.g(cursorB.getInt(iC10));
                    pVar.f18078d = cursorB.getString(iC12);
                    pVar.f18079e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i11 = i5;
                    pVar.f18080f = androidx.work.b.g(cursorB.getBlob(i11));
                    int i12 = iC15;
                    int i13 = iC4;
                    int i14 = iC5;
                    pVar.f18081g = cursorB.getLong(i12);
                    int i15 = iC16;
                    int i16 = iC6;
                    pVar.f18082h = cursorB.getLong(i15);
                    int i17 = iC17;
                    pVar.f18083i = cursorB.getLong(i17);
                    int i18 = iC18;
                    pVar.f18085k = cursorB.getInt(i18);
                    int i19 = iC19;
                    pVar.f18086l = v.d(cursorB.getInt(i19));
                    iC18 = i18;
                    int i20 = iC20;
                    pVar.f18087m = cursorB.getLong(i20);
                    int i21 = iC21;
                    pVar.f18088n = cursorB.getLong(i21);
                    int i22 = iC22;
                    pVar.f18089o = cursorB.getLong(i22);
                    int i23 = iC23;
                    pVar.f18090p = cursorB.getLong(i23);
                    int i24 = iC24;
                    pVar.f18091q = cursorB.getInt(i24) != 0;
                    int i25 = iC25;
                    pVar.f18092r = v.f(cursorB.getInt(i25));
                    pVar.f18084j = bVar;
                    arrayList.add(pVar);
                    iC6 = i16;
                    iC16 = i15;
                    iC17 = i17;
                    iC21 = i21;
                    i5 = i11;
                    iC24 = i24;
                    iC2 = i9;
                    iC19 = i19;
                    iC20 = i20;
                    iC11 = i7;
                    iC3 = i10;
                    iC = i8;
                    iC25 = i25;
                    iC4 = i13;
                    iC15 = i12;
                    iC22 = i22;
                    iC23 = i23;
                    iC5 = i14;
                    iC9 = i6;
                }
                cursorB.close();
                iVar.E();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.E();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p059l2.q
    public List<p> b() throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "required_network_type");
            int iC2 = R1.b.c(cursorB, "requires_charging");
            int iC3 = R1.b.c(cursorB, "requires_device_idle");
            int iC4 = R1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = R1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = R1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = R1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = R1.b.c(cursorB, "content_uri_triggers");
            int iC9 = R1.b.c(cursorB, "id");
            int iC10 = R1.b.c(cursorB, "state");
            int iC11 = R1.b.c(cursorB, "worker_class_name");
            int iC12 = R1.b.c(cursorB, "input_merger_class_name");
            int iC13 = R1.b.c(cursorB, "input");
            int iC14 = R1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = R1.b.c(cursorB, "initial_delay");
                int iC16 = R1.b.c(cursorB, "interval_duration");
                int iC17 = R1.b.c(cursorB, "flex_duration");
                int iC18 = R1.b.c(cursorB, "run_attempt_count");
                int iC19 = R1.b.c(cursorB, "backoff_policy");
                int iC20 = R1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = R1.b.c(cursorB, "period_start_time");
                int iC22 = R1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = R1.b.c(cursorB, "schedule_requested_at");
                int iC24 = R1.b.c(cursorB, "run_in_foreground");
                int iC25 = R1.b.c(cursorB, "out_of_quota_policy");
                int i5 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i6 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i7 = iC11;
                    p019d2.b bVar = new p019d2.b();
                    int i8 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i9 = iC2;
                    int i10 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18076b = v.g(cursorB.getInt(iC10));
                    pVar.f18078d = cursorB.getString(iC12);
                    pVar.f18079e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i11 = i5;
                    pVar.f18080f = androidx.work.b.g(cursorB.getBlob(i11));
                    int i12 = iC15;
                    int i13 = iC4;
                    int i14 = iC5;
                    pVar.f18081g = cursorB.getLong(i12);
                    int i15 = iC16;
                    int i16 = iC6;
                    pVar.f18082h = cursorB.getLong(i15);
                    int i17 = iC17;
                    pVar.f18083i = cursorB.getLong(i17);
                    int i18 = iC18;
                    pVar.f18085k = cursorB.getInt(i18);
                    int i19 = iC19;
                    pVar.f18086l = v.d(cursorB.getInt(i19));
                    iC18 = i18;
                    int i20 = iC20;
                    pVar.f18087m = cursorB.getLong(i20);
                    int i21 = iC21;
                    pVar.f18088n = cursorB.getLong(i21);
                    int i22 = iC22;
                    pVar.f18089o = cursorB.getLong(i22);
                    int i23 = iC23;
                    pVar.f18090p = cursorB.getLong(i23);
                    int i24 = iC24;
                    pVar.f18091q = cursorB.getInt(i24) != 0;
                    int i25 = iC25;
                    pVar.f18092r = v.f(cursorB.getInt(i25));
                    pVar.f18084j = bVar;
                    arrayList.add(pVar);
                    iC21 = i21;
                    iC6 = i16;
                    iC16 = i15;
                    iC17 = i17;
                    i5 = i11;
                    iC24 = i24;
                    iC2 = i9;
                    iC19 = i19;
                    iC20 = i20;
                    iC11 = i7;
                    iC = i8;
                    iC3 = i10;
                    iC25 = i25;
                    iC4 = i13;
                    iC15 = i12;
                    iC22 = i22;
                    iC23 = i23;
                    iC5 = i14;
                    iC9 = i6;
                }
                cursorB.close();
                iVar.E();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.E();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p059l2.q
    public List<String> c(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            cursorB.close();
            iVarH.E();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.E();
            throw th;
        }
    }

    @Override // p059l2.q
    public u.a d(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            return cursorB.moveToFirst() ? v.g(cursorB.getInt(0)) : null;
        } finally {
            cursorB.close();
            iVarH.E();
        }
    }

    @Override // p059l2.q
    public void delete(String str) {
        this.f18101a.b();
        T1.f fVarA = this.f18103c.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.k0(1, str);
        }
        this.f18101a.c();
        try {
            fVarA.t();
            this.f18101a.t();
        } finally {
            this.f18101a.g();
            this.f18103c.f(fVarA);
        }
    }

    @Override // p059l2.q
    public p e(String str) throws Throwable {
        androidx.room.i iVar;
        p pVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "required_network_type");
            int iC2 = R1.b.c(cursorB, "requires_charging");
            int iC3 = R1.b.c(cursorB, "requires_device_idle");
            int iC4 = R1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = R1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = R1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = R1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = R1.b.c(cursorB, "content_uri_triggers");
            int iC9 = R1.b.c(cursorB, "id");
            int iC10 = R1.b.c(cursorB, "state");
            int iC11 = R1.b.c(cursorB, "worker_class_name");
            int iC12 = R1.b.c(cursorB, "input_merger_class_name");
            int iC13 = R1.b.c(cursorB, "input");
            int iC14 = R1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = R1.b.c(cursorB, "initial_delay");
                int iC16 = R1.b.c(cursorB, "interval_duration");
                int iC17 = R1.b.c(cursorB, "flex_duration");
                int iC18 = R1.b.c(cursorB, "run_attempt_count");
                int iC19 = R1.b.c(cursorB, "backoff_policy");
                int iC20 = R1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = R1.b.c(cursorB, "period_start_time");
                int iC22 = R1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = R1.b.c(cursorB, "schedule_requested_at");
                int iC24 = R1.b.c(cursorB, "run_in_foreground");
                int iC25 = R1.b.c(cursorB, "out_of_quota_policy");
                if (cursorB.moveToFirst()) {
                    String string = cursorB.getString(iC9);
                    String string2 = cursorB.getString(iC11);
                    p019d2.b bVar = new p019d2.b();
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar2 = new p(string, string2);
                    pVar2.f18076b = v.g(cursorB.getInt(iC10));
                    pVar2.f18078d = cursorB.getString(iC12);
                    pVar2.f18079e = androidx.work.b.g(cursorB.getBlob(iC13));
                    pVar2.f18080f = androidx.work.b.g(cursorB.getBlob(iC14));
                    pVar2.f18081g = cursorB.getLong(iC15);
                    pVar2.f18082h = cursorB.getLong(iC16);
                    pVar2.f18083i = cursorB.getLong(iC17);
                    pVar2.f18085k = cursorB.getInt(iC18);
                    pVar2.f18086l = v.d(cursorB.getInt(iC19));
                    pVar2.f18087m = cursorB.getLong(iC20);
                    pVar2.f18088n = cursorB.getLong(iC21);
                    pVar2.f18089o = cursorB.getLong(iC22);
                    pVar2.f18090p = cursorB.getLong(iC23);
                    pVar2.f18091q = cursorB.getInt(iC24) != 0;
                    pVar2.f18092r = v.f(cursorB.getInt(iC25));
                    pVar2.f18084j = bVar;
                    pVar = pVar2;
                } else {
                    pVar = null;
                }
                cursorB.close();
                iVar.E();
                return pVar;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.E();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p059l2.q
    public List<androidx.work.b> f(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(androidx.work.b.g(cursorB.getBlob(0)));
            }
            cursorB.close();
            iVarH.E();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.E();
            throw th;
        }
    }

    @Override // p059l2.q
    public List<p> g(int i5) throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        iVarH.u0(1, i5);
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "required_network_type");
            int iC2 = R1.b.c(cursorB, "requires_charging");
            int iC3 = R1.b.c(cursorB, "requires_device_idle");
            int iC4 = R1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = R1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = R1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = R1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = R1.b.c(cursorB, "content_uri_triggers");
            int iC9 = R1.b.c(cursorB, "id");
            int iC10 = R1.b.c(cursorB, "state");
            int iC11 = R1.b.c(cursorB, "worker_class_name");
            int iC12 = R1.b.c(cursorB, "input_merger_class_name");
            int iC13 = R1.b.c(cursorB, "input");
            int iC14 = R1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = R1.b.c(cursorB, "initial_delay");
                int iC16 = R1.b.c(cursorB, "interval_duration");
                int iC17 = R1.b.c(cursorB, "flex_duration");
                int iC18 = R1.b.c(cursorB, "run_attempt_count");
                int iC19 = R1.b.c(cursorB, "backoff_policy");
                int iC20 = R1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = R1.b.c(cursorB, "period_start_time");
                int iC22 = R1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = R1.b.c(cursorB, "schedule_requested_at");
                int iC24 = R1.b.c(cursorB, "run_in_foreground");
                int iC25 = R1.b.c(cursorB, "out_of_quota_policy");
                int i6 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i7 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i8 = iC11;
                    p019d2.b bVar = new p019d2.b();
                    int i9 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i10 = iC2;
                    int i11 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18076b = v.g(cursorB.getInt(iC10));
                    pVar.f18078d = cursorB.getString(iC12);
                    pVar.f18079e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i12 = i6;
                    pVar.f18080f = androidx.work.b.g(cursorB.getBlob(i12));
                    int i13 = iC15;
                    int i14 = iC4;
                    int i15 = iC5;
                    pVar.f18081g = cursorB.getLong(i13);
                    int i16 = iC16;
                    int i17 = iC6;
                    pVar.f18082h = cursorB.getLong(i16);
                    int i18 = iC17;
                    pVar.f18083i = cursorB.getLong(i18);
                    int i19 = iC18;
                    pVar.f18085k = cursorB.getInt(i19);
                    int i20 = iC19;
                    pVar.f18086l = v.d(cursorB.getInt(i20));
                    iC18 = i19;
                    int i21 = iC20;
                    pVar.f18087m = cursorB.getLong(i21);
                    int i22 = iC21;
                    pVar.f18088n = cursorB.getLong(i22);
                    int i23 = iC22;
                    pVar.f18089o = cursorB.getLong(i23);
                    int i24 = iC23;
                    pVar.f18090p = cursorB.getLong(i24);
                    int i25 = iC24;
                    pVar.f18091q = cursorB.getInt(i25) != 0;
                    int i26 = iC25;
                    pVar.f18092r = v.f(cursorB.getInt(i26));
                    pVar.f18084j = bVar;
                    arrayList.add(pVar);
                    iC21 = i22;
                    iC6 = i17;
                    iC16 = i16;
                    iC17 = i18;
                    i6 = i12;
                    iC24 = i25;
                    iC2 = i10;
                    iC19 = i20;
                    iC20 = i21;
                    iC11 = i8;
                    iC3 = i11;
                    iC = i9;
                    iC25 = i26;
                    iC4 = i14;
                    iC15 = i13;
                    iC22 = i23;
                    iC23 = i24;
                    iC5 = i15;
                    iC9 = i7;
                }
                cursorB.close();
                iVar.E();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.E();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p059l2.q
    public int h() {
        this.f18101a.b();
        T1.f fVarA = this.f18109i.a();
        this.f18101a.c();
        try {
            int iT = fVarA.t();
            this.f18101a.t();
            return iT;
        } finally {
            this.f18101a.g();
            this.f18109i.f(fVarA);
        }
    }

    @Override // p059l2.q
    public int i(String str, long j5) {
        this.f18101a.b();
        T1.f fVarA = this.f18108h.a();
        fVarA.u0(1, j5);
        if (str == null) {
            fVarA.O0(2);
        } else {
            fVarA.k0(2, str);
        }
        this.f18101a.c();
        try {
            int iT = fVarA.t();
            this.f18101a.t();
            return iT;
        } finally {
            this.f18101a.g();
            this.f18108h.f(fVarA);
        }
    }

    @Override // p059l2.q
    public List<p.b> j(String str) {
        androidx.room.i iVarH = androidx.room.i.h("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            iVarH.O0(1);
        } else {
            iVarH.k0(1, str);
        }
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "id");
            int iC2 = R1.b.c(cursorB, "state");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                p.b bVar = new p.b();
                bVar.f18093a = cursorB.getString(iC);
                bVar.f18094b = v.g(cursorB.getInt(iC2));
                arrayList.add(bVar);
            }
            cursorB.close();
            iVarH.E();
            return arrayList;
        } catch (Throwable th) {
            cursorB.close();
            iVarH.E();
            throw th;
        }
    }

    @Override // p059l2.q
    public List<p> k(int i5) throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        iVarH.u0(1, i5);
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "required_network_type");
            int iC2 = R1.b.c(cursorB, "requires_charging");
            int iC3 = R1.b.c(cursorB, "requires_device_idle");
            int iC4 = R1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = R1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = R1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = R1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = R1.b.c(cursorB, "content_uri_triggers");
            int iC9 = R1.b.c(cursorB, "id");
            int iC10 = R1.b.c(cursorB, "state");
            int iC11 = R1.b.c(cursorB, "worker_class_name");
            int iC12 = R1.b.c(cursorB, "input_merger_class_name");
            int iC13 = R1.b.c(cursorB, "input");
            int iC14 = R1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = R1.b.c(cursorB, "initial_delay");
                int iC16 = R1.b.c(cursorB, "interval_duration");
                int iC17 = R1.b.c(cursorB, "flex_duration");
                int iC18 = R1.b.c(cursorB, "run_attempt_count");
                int iC19 = R1.b.c(cursorB, "backoff_policy");
                int iC20 = R1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = R1.b.c(cursorB, "period_start_time");
                int iC22 = R1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = R1.b.c(cursorB, "schedule_requested_at");
                int iC24 = R1.b.c(cursorB, "run_in_foreground");
                int iC25 = R1.b.c(cursorB, "out_of_quota_policy");
                int i6 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i7 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i8 = iC11;
                    p019d2.b bVar = new p019d2.b();
                    int i9 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i10 = iC2;
                    int i11 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18076b = v.g(cursorB.getInt(iC10));
                    pVar.f18078d = cursorB.getString(iC12);
                    pVar.f18079e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i12 = i6;
                    pVar.f18080f = androidx.work.b.g(cursorB.getBlob(i12));
                    int i13 = iC15;
                    int i14 = iC4;
                    int i15 = iC5;
                    pVar.f18081g = cursorB.getLong(i13);
                    int i16 = iC16;
                    int i17 = iC6;
                    pVar.f18082h = cursorB.getLong(i16);
                    int i18 = iC17;
                    pVar.f18083i = cursorB.getLong(i18);
                    int i19 = iC18;
                    pVar.f18085k = cursorB.getInt(i19);
                    int i20 = iC19;
                    pVar.f18086l = v.d(cursorB.getInt(i20));
                    iC18 = i19;
                    int i21 = iC20;
                    pVar.f18087m = cursorB.getLong(i21);
                    int i22 = iC21;
                    pVar.f18088n = cursorB.getLong(i22);
                    int i23 = iC22;
                    pVar.f18089o = cursorB.getLong(i23);
                    int i24 = iC23;
                    pVar.f18090p = cursorB.getLong(i24);
                    int i25 = iC24;
                    pVar.f18091q = cursorB.getInt(i25) != 0;
                    int i26 = iC25;
                    pVar.f18092r = v.f(cursorB.getInt(i26));
                    pVar.f18084j = bVar;
                    arrayList.add(pVar);
                    iC21 = i22;
                    iC6 = i17;
                    iC16 = i16;
                    iC17 = i18;
                    i6 = i12;
                    iC24 = i25;
                    iC2 = i10;
                    iC19 = i20;
                    iC20 = i21;
                    iC11 = i8;
                    iC3 = i11;
                    iC = i9;
                    iC25 = i26;
                    iC4 = i14;
                    iC15 = i13;
                    iC22 = i23;
                    iC23 = i24;
                    iC5 = i15;
                    iC9 = i7;
                }
                cursorB.close();
                iVar.E();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.E();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p059l2.q
    public void l(String str, androidx.work.b bVar) throws Throwable {
        this.f18101a.b();
        T1.f fVarA = this.f18104d.a();
        byte[] bArrM = androidx.work.b.m(bVar);
        if (bArrM == null) {
            fVarA.O0(1);
        } else {
            fVarA.v0(1, bArrM);
        }
        if (str == null) {
            fVarA.O0(2);
        } else {
            fVarA.k0(2, str);
        }
        this.f18101a.c();
        try {
            fVarA.t();
            this.f18101a.t();
        } finally {
            this.f18101a.g();
            this.f18104d.f(fVarA);
        }
    }

    @Override // p059l2.q
    public void m(p pVar) {
        this.f18101a.b();
        this.f18101a.c();
        try {
            this.f18102b.h(pVar);
            this.f18101a.t();
        } finally {
            this.f18101a.g();
        }
    }

    @Override // p059l2.q
    public int n(u.a aVar, String... strArr) {
        this.f18101a.b();
        StringBuilder sbB = R1.e.b();
        sbB.append("UPDATE workspec SET state=");
        sbB.append("?");
        sbB.append(" WHERE id IN (");
        R1.e.a(sbB, strArr.length);
        sbB.append(")");
        T1.f fVarD = this.f18101a.d(sbB.toString());
        fVarD.u0(1, v.j(aVar));
        int i5 = 2;
        for (String str : strArr) {
            if (str == null) {
                fVarD.O0(i5);
            } else {
                fVarD.k0(i5, str);
            }
            i5++;
        }
        this.f18101a.c();
        try {
            int iT = fVarD.t();
            this.f18101a.t();
            return iT;
        } finally {
            this.f18101a.g();
        }
    }

    @Override // p059l2.q
    public List<p> o() throws Throwable {
        androidx.room.i iVar;
        androidx.room.i iVarH = androidx.room.i.h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            int iC = R1.b.c(cursorB, "required_network_type");
            int iC2 = R1.b.c(cursorB, "requires_charging");
            int iC3 = R1.b.c(cursorB, "requires_device_idle");
            int iC4 = R1.b.c(cursorB, "requires_battery_not_low");
            int iC5 = R1.b.c(cursorB, "requires_storage_not_low");
            int iC6 = R1.b.c(cursorB, "trigger_content_update_delay");
            int iC7 = R1.b.c(cursorB, "trigger_max_content_delay");
            int iC8 = R1.b.c(cursorB, "content_uri_triggers");
            int iC9 = R1.b.c(cursorB, "id");
            int iC10 = R1.b.c(cursorB, "state");
            int iC11 = R1.b.c(cursorB, "worker_class_name");
            int iC12 = R1.b.c(cursorB, "input_merger_class_name");
            int iC13 = R1.b.c(cursorB, "input");
            int iC14 = R1.b.c(cursorB, "output");
            iVar = iVarH;
            try {
                int iC15 = R1.b.c(cursorB, "initial_delay");
                int iC16 = R1.b.c(cursorB, "interval_duration");
                int iC17 = R1.b.c(cursorB, "flex_duration");
                int iC18 = R1.b.c(cursorB, "run_attempt_count");
                int iC19 = R1.b.c(cursorB, "backoff_policy");
                int iC20 = R1.b.c(cursorB, "backoff_delay_duration");
                int iC21 = R1.b.c(cursorB, "period_start_time");
                int iC22 = R1.b.c(cursorB, "minimum_retention_duration");
                int iC23 = R1.b.c(cursorB, "schedule_requested_at");
                int iC24 = R1.b.c(cursorB, "run_in_foreground");
                int iC25 = R1.b.c(cursorB, "out_of_quota_policy");
                int i5 = iC14;
                ArrayList arrayList = new ArrayList(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    String string = cursorB.getString(iC9);
                    int i6 = iC9;
                    String string2 = cursorB.getString(iC11);
                    int i7 = iC11;
                    p019d2.b bVar = new p019d2.b();
                    int i8 = iC;
                    bVar.k(v.e(cursorB.getInt(iC)));
                    bVar.m(cursorB.getInt(iC2) != 0);
                    bVar.n(cursorB.getInt(iC3) != 0);
                    bVar.l(cursorB.getInt(iC4) != 0);
                    bVar.o(cursorB.getInt(iC5) != 0);
                    int i9 = iC2;
                    int i10 = iC3;
                    bVar.p(cursorB.getLong(iC6));
                    bVar.q(cursorB.getLong(iC7));
                    bVar.j(v.b(cursorB.getBlob(iC8)));
                    p pVar = new p(string, string2);
                    pVar.f18076b = v.g(cursorB.getInt(iC10));
                    pVar.f18078d = cursorB.getString(iC12);
                    pVar.f18079e = androidx.work.b.g(cursorB.getBlob(iC13));
                    int i11 = i5;
                    pVar.f18080f = androidx.work.b.g(cursorB.getBlob(i11));
                    int i12 = iC15;
                    int i13 = iC4;
                    int i14 = iC5;
                    pVar.f18081g = cursorB.getLong(i12);
                    int i15 = iC16;
                    int i16 = iC6;
                    pVar.f18082h = cursorB.getLong(i15);
                    int i17 = iC17;
                    pVar.f18083i = cursorB.getLong(i17);
                    int i18 = iC18;
                    pVar.f18085k = cursorB.getInt(i18);
                    int i19 = iC19;
                    pVar.f18086l = v.d(cursorB.getInt(i19));
                    iC18 = i18;
                    int i20 = iC20;
                    pVar.f18087m = cursorB.getLong(i20);
                    int i21 = iC21;
                    pVar.f18088n = cursorB.getLong(i21);
                    int i22 = iC22;
                    pVar.f18089o = cursorB.getLong(i22);
                    int i23 = iC23;
                    pVar.f18090p = cursorB.getLong(i23);
                    int i24 = iC24;
                    pVar.f18091q = cursorB.getInt(i24) != 0;
                    int i25 = iC25;
                    pVar.f18092r = v.f(cursorB.getInt(i25));
                    pVar.f18084j = bVar;
                    arrayList.add(pVar);
                    iC21 = i21;
                    iC6 = i16;
                    iC16 = i15;
                    iC17 = i17;
                    i5 = i11;
                    iC24 = i24;
                    iC2 = i9;
                    iC19 = i19;
                    iC20 = i20;
                    iC11 = i7;
                    iC = i8;
                    iC3 = i10;
                    iC25 = i25;
                    iC4 = i13;
                    iC15 = i12;
                    iC22 = i22;
                    iC23 = i23;
                    iC5 = i14;
                    iC9 = i6;
                }
                cursorB.close();
                iVar.E();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorB.close();
                iVar.E();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iVar = iVarH;
        }
    }

    @Override // p059l2.q
    public boolean p() {
        boolean z4 = false;
        androidx.room.i iVarH = androidx.room.i.h("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f18101a.b();
        Cursor cursorB = R1.c.b(this.f18101a, iVarH, false, null);
        try {
            if (cursorB.moveToFirst() && cursorB.getInt(0) != 0) {
                z4 = true;
            }
            return z4;
        } finally {
            cursorB.close();
            iVarH.E();
        }
    }

    @Override // p059l2.q
    public int q(String str) {
        this.f18101a.b();
        T1.f fVarA = this.f18107g.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.k0(1, str);
        }
        this.f18101a.c();
        try {
            int iT = fVarA.t();
            this.f18101a.t();
            return iT;
        } finally {
            this.f18101a.g();
            this.f18107g.f(fVarA);
        }
    }

    @Override // p059l2.q
    public LiveData<List<p.c>> r(List<String> list) {
        StringBuilder sbB = R1.e.b();
        sbB.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        R1.e.a(sbB, size);
        sbB.append(")");
        androidx.room.i iVarH = androidx.room.i.h(sbB.toString(), size);
        int i5 = 1;
        for (String str : list) {
            if (str == null) {
                iVarH.O0(i5);
            } else {
                iVarH.k0(i5, str);
            }
            i5++;
        }
        return this.f18101a.i().d(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new a(iVarH));
    }

    @Override // p059l2.q
    public int s(String str) {
        this.f18101a.b();
        T1.f fVarA = this.f18106f.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.k0(1, str);
        }
        this.f18101a.c();
        try {
            int iT = fVarA.t();
            this.f18101a.t();
            return iT;
        } finally {
            this.f18101a.g();
            this.f18106f.f(fVarA);
        }
    }

    @Override // p059l2.q
    public void t(String str, long j5) {
        this.f18101a.b();
        T1.f fVarA = this.f18105e.a();
        fVarA.u0(1, j5);
        if (str == null) {
            fVarA.O0(2);
        } else {
            fVarA.k0(2, str);
        }
        this.f18101a.c();
        try {
            fVarA.t();
            this.f18101a.t();
        } finally {
            this.f18101a.g();
            this.f18105e.f(fVarA);
        }
    }
}
