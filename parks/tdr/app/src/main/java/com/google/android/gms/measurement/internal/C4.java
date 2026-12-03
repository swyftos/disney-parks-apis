package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.C1002t1;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.C1037y1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C4 {
    private C1009u1 a;
    private Long b;
    private long c;
    final /* synthetic */ C1319b d;

    /* synthetic */ C4(C1319b c1319b, T4.C c) {
        this.d = c1319b;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x01db  */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00e5: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:230), block:B:35:0x00e5 */
    final C1009u1 a(String str, C1009u1 c1009u1) {
        Cursor cursorRawQuery;
        Cursor cursor;
        Pair pairCreate;
        Object obj;
        String strD = c1009u1.D();
        List listE = c1009u1.E();
        this.d.b.g0();
        Long l = (Long) o4.o(c1009u1, "_eid");
        if (l != null) {
            if (strD.equals("_ep")) {
                C0819m.l(l);
                this.d.b.g0();
                String str2 = (String) o4.o(c1009u1, "_en");
                Cursor cursor2 = null;
                if (TextUtils.isEmpty(str2)) {
                    this.d.a.b().t().b("Extra parameter without an event name. eventId", l);
                    return null;
                }
                if (this.a == null || this.b == null || l.longValue() != this.b.longValue()) {
                    C1374l c1374lW = this.d.b.W();
                    c1374lW.h();
                    c1374lW.i();
                    try {
                        try {
                            cursorRawQuery = c1374lW.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((C1009u1) ((C1002t1) o4.C(C1009u1.A(), cursorRawQuery.getBlob(0))).s(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e) {
                                        c1374lW.a.b().r().d("Failed to merge main event. appId, eventId", C1410s1.z(str), l, e);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                                        this.d.a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                        return null;
                                    }
                                    this.a = (C1009u1) obj;
                                    this.c = ((Long) pairCreate.second).longValue();
                                    this.d.b.g0();
                                    this.b = (Long) o4.o(this.a, "_eid");
                                } else {
                                    c1374lW.a.b().v().a("Main event not found");
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                c1374lW.a.b().r().b("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.d.a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                    cursorRawQuery.close();
                    pairCreate = null;
                    if (pairCreate != null) {
                    }
                    this.d.a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l);
                    return null;
                }
                long j = this.c - 1;
                this.c = j;
                if (j <= 0) {
                    C1374l c1374lW2 = this.d.b.W();
                    c1374lW2.h();
                    c1374lW2.a.b().v().b("Clearing complex main event info. appId", str);
                    try {
                        c1374lW2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e4) {
                        c1374lW2.a.b().r().b("Error clearing complex main event", e4);
                    }
                } else {
                    this.d.b.W().v(str, l, this.c, this.a);
                }
                ArrayList arrayList = new ArrayList();
                for (C1037y1 c1037y1 : this.a.E()) {
                    this.d.b.g0();
                    if (o4.n(c1009u1, c1037y1.C()) == null) {
                        arrayList.add(c1037y1);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.d.a.b().t().b("No unique parameters in main event. eventName", str2);
                } else {
                    arrayList.addAll(listE);
                    listE = arrayList;
                }
                strD = str2;
            } else {
                this.b = l;
                this.a = c1009u1;
                this.d.b.g0();
                Object objO = o4.o(c1009u1, "_epc");
                long jLongValue = ((Long) (objO != null ? objO : 0L)).longValue();
                this.c = jLongValue;
                if (jLongValue <= 0) {
                    this.d.a.b().t().b("Complex event with zero extra param count. eventName", strD);
                } else {
                    this.d.b.W().v(str, (Long) C0819m.l(l), this.c, c1009u1);
                }
            }
        }
        C1002t1 c1002t1 = (C1002t1) c1009u1.t();
        c1002t1.D(strD);
        c1002t1.B();
        c1002t1.y(listE);
        return (C1009u1) c1002t1.s();
    }
}
