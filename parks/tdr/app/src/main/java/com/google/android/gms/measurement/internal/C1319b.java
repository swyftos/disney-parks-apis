package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.C0982q1;
import com.google.android.gms.internal.measurement.C0995s1;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.I5;
import com.google.android.gms.internal.measurement.L5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1319b extends AbstractC1324b4 {
    private String d;
    private Set e;
    private Map f;
    private Long g;
    private Long h;

    C1319b(m4 m4Var) {
        super(m4Var);
    }

    private final B4 n(Integer num) {
        if (this.f.containsKey(num)) {
            return (B4) this.f.get(num);
        }
        B4 b4 = new B4(this, this.d, null);
        this.f.put(num, b4);
        return b4;
    }

    private final boolean o(int i, int i2) {
        B4 b4 = (B4) this.f.get(Integer.valueOf(i));
        if (b4 == null) {
            return false;
        }
        return b4.d.get(i2);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1324b4
    protected final boolean l() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:105:0x0259  */
    /* JADX WARN: Code duplicated, block: B:107:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:0x0290 A[Catch: all -> 0x02ab, SQLiteException -> 0x02ad, LOOP:11: B:111:0x0290->B:523:?, LOOP_START, TryCatch #5 {all -> 0x02ab, blocks: (B:109:0x028a, B:111:0x0290, B:113:0x02a1, B:119:0x02af, B:122:0x02c4, B:131:0x02d2), top: B:448:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a1 A[Catch: all -> 0x02ab, SQLiteException -> 0x02ad, TryCatch #5 {all -> 0x02ab, blocks: (B:109:0x028a, B:111:0x0290, B:113:0x02a1, B:119:0x02af, B:122:0x02c4, B:131:0x02d2), top: B:448:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02c4 A[Catch: all -> 0x02ab, SQLiteException -> 0x02ad, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02ab, blocks: (B:109:0x028a, B:111:0x0290, B:113:0x02a1, B:119:0x02af, B:122:0x02c4, B:131:0x02d2), top: B:448:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:140:0x030d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0324  */
    /* JADX WARN: Code duplicated, block: B:183:0x0443  */
    /* JADX WARN: Code duplicated, block: B:185:0x0447  */
    /* JADX WARN: Code duplicated, block: B:189:0x0454  */
    /* JADX WARN: Code duplicated, block: B:191:0x0474  */
    /* JADX WARN: Code duplicated, block: B:197:0x048b  */
    /* JADX WARN: Code duplicated, block: B:201:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:202:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:206:0x04be  */
    /* JADX WARN: Code duplicated, block: B:212:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:218:0x050b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0514  */
    /* JADX WARN: Code duplicated, block: B:223:0x051e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0540  */
    /* JADX WARN: Code duplicated, block: B:226:0x0544  */
    /* JADX WARN: Code duplicated, block: B:231:0x055d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:259:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:263:0x061f  */
    /* JADX WARN: Code duplicated, block: B:264:0x065e  */
    /* JADX WARN: Code duplicated, block: B:267:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:273:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:280:0x0715 A[Catch: all -> 0x071e, SQLiteException -> 0x0720, TryCatch #4 {SQLiteException -> 0x0720, blocks: (B:275:0x06f0, B:276:0x06f4, B:278:0x0705, B:280:0x0715, B:285:0x0722, B:288:0x0738, B:287:0x0727, B:292:0x0745), top: B:446:0x06f0 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0743  */
    /* JADX WARN: Code duplicated, block: B:293:0x0747 A[PHI: r0 r6 r20 r22
  0x0747: PHI (r0v111 java.util.Map) = (r0v113 java.util.Map), (r0v119 java.util.Map) binds: [B:306:0x0771, B:292:0x0745] A[DONT_GENERATE, DONT_INLINE]
  0x0747: PHI (r6v21 android.database.Cursor) = (r6v22 android.database.Cursor), (r6v23 android.database.Cursor) binds: [B:306:0x0771, B:292:0x0745] A[DONT_GENERATE, DONT_INLINE]
  0x0747: PHI (r20v8 long) = (r20v9 long), (r20v12 long) binds: [B:306:0x0771, B:292:0x0745] A[DONT_GENERATE, DONT_INLINE]
  0x0747: PHI (r22v12 com.google.android.gms.measurement.internal.r) = (r22v13 com.google.android.gms.measurement.internal.r), (r22v15 com.google.android.gms.measurement.internal.r) binds: [B:306:0x0771, B:292:0x0745] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:312:0x077e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0798  */
    /* JADX WARN: Code duplicated, block: B:322:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:324:0x07f2 A[LOOP:10: B:320:0x07c3->B:324:0x07f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:328:0x0806  */
    /* JADX WARN: Code duplicated, block: B:334:0x0820  */
    /* JADX WARN: Code duplicated, block: B:337:0x082f  */
    /* JADX WARN: Code duplicated, block: B:339:0x0842  */
    /* JADX WARN: Code duplicated, block: B:343:0x087b A[Catch: all -> 0x08ac, SQLiteException -> 0x08bc, LOOP:3: B:343:0x087b->B:365:0x08e3, LOOP_START, PHI: r3 r6
  0x087b: PHI (r3v44 java.lang.String) = (r3v36 java.lang.String), (r3v48 java.lang.String) binds: [B:342:0x0879, B:365:0x08e3] A[DONT_GENERATE, DONT_INLINE]
  0x087b: PHI (r6v43 java.util.Iterator) = (r6v35 java.util.Iterator), (r6v45 java.util.Iterator) binds: [B:342:0x0879, B:365:0x08e3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {all -> 0x08ac, blocks: (B:341:0x0875, B:343:0x087b, B:344:0x0880, B:346:0x0891, B:349:0x08a3, B:355:0x08b6, B:362:0x08d8, B:378:0x0901, B:359:0x08c1, B:361:0x08d1, B:369:0x08ee), top: B:449:0x0875 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:354:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:365:0x08e3 A[LOOP:3: B:343:0x087b->B:365:0x08e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:368:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:370:0x08f0 A[PHI: r0 r13 r18 r48
  0x08f0: PHI (r0v172 java.util.Map) = (r0v174 java.util.Map), (r0v180 java.util.Map) binds: [B:379:0x0914, B:369:0x08ee] A[DONT_GENERATE, DONT_INLINE]
  0x08f0: PHI (r13v14 android.database.Cursor) = (r13v15 android.database.Cursor), (r13v16 android.database.Cursor) binds: [B:379:0x0914, B:369:0x08ee] A[DONT_GENERATE, DONT_INLINE]
  0x08f0: PHI (r18v7 java.lang.String) = (r18v8 java.lang.String), (r18v13 java.lang.String) binds: [B:379:0x0914, B:369:0x08ee] A[DONT_GENERATE, DONT_INLINE]
  0x08f0: PHI (r48v7 java.util.Iterator) = (r48v8 java.util.Iterator), (r48v11 java.util.Iterator) binds: [B:379:0x0914, B:369:0x08ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:385:0x0921  */
    /* JADX WARN: Code duplicated, block: B:389:0x0933  */
    /* JADX WARN: Code duplicated, block: B:393:0x0958  */
    /* JADX WARN: Code duplicated, block: B:396:0x0969  */
    /* JADX WARN: Code duplicated, block: B:398:0x0980  */
    /* JADX WARN: Code duplicated, block: B:400:0x0990  */
    /* JADX WARN: Code duplicated, block: B:401:0x0999  */
    /* JADX WARN: Code duplicated, block: B:403:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:406:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:420:0x0a32 A[PHI: r49
  0x0a32: PHI (r49v3 java.util.Map) = (r49v4 java.util.Map), (r0v152 java.util.Map) binds: [B:419:0x0a30, B:417:0x0a24] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:425:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:493:0x08de A[EDGE_INSN: B:493:0x08de->B:364:0x08de BREAK  A[LOOP:3: B:343:0x087b->B:365:0x08e3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x0945 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x0a37 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x0a2e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x0a04 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0aaf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x0a4f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0609 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x07b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x07aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:0x0802 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x07fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x05bf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x04cf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x032a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:570:0x020f A[EDGE_INSN: B:570:0x020f->B:83:0x020f BREAK  A[LOOP:22: B:70:0x01c3->B:84:0x0214], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4 A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_LEAVE, TryCatch #13 {all -> 0x01b2, blocks: (B:59:0x019e, B:61:0x01a4, B:69:0x01be, B:70:0x01c3, B:71:0x01cd, B:72:0x01dd, B:81:0x0209, B:74:0x01ec, B:78:0x01fc, B:80:0x0202, B:98:0x0232), top: B:463:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01be A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_ENTER, TryCatch #13 {all -> 0x01b2, blocks: (B:59:0x019e, B:61:0x01a4, B:69:0x01be, B:70:0x01c3, B:71:0x01cd, B:72:0x01dd, B:81:0x0209, B:74:0x01ec, B:78:0x01fc, B:80:0x0202, B:98:0x0232), top: B:463:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0214 A[LOOP:22: B:70:0x01c3->B:84:0x0214, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    final List m(String str, List list, List list2, Long l, Long l2) throws Throwable {
        int i;
        int i2;
        boolean z;
        Object obj;
        Map map;
        Cursor cursor;
        boolean z2;
        String str2;
        Cursor cursorQuery;
        Map map2;
        HashSet hashSet;
        HashSet<Integer> hashSet2;
        Map map3;
        com.google.android.gms.internal.measurement.K1 k1;
        BitSet bitSet;
        BitSet bitSet2;
        S.a aVar;
        com.google.android.gms.internal.measurement.K1 k2;
        List list3;
        int i3;
        boolean z3;
        Iterator it;
        com.google.android.gms.internal.measurement.M1 m1;
        Long lValueOf;
        String str3;
        Map aVar2;
        SQLiteDatabase sQLiteDatabaseP;
        ?? r9;
        Cursor cursorRawQuery;
        Map aVar3;
        Iterator it2;
        Integer num;
        com.google.android.gms.internal.measurement.K1 k3;
        List list4;
        Map map4;
        Integer numValueOf;
        List arrayList;
        String str4;
        String str5;
        C4 c4;
        S.a aVar4;
        Iterator it3;
        C1009u1 c1009u1;
        C1009u1 c1009u1A;
        C1374l c1374lW;
        String str6;
        String strD;
        r rVarV;
        r rVar;
        long j;
        String strD2;
        Map map5;
        r rVar2;
        long j2;
        String str7;
        String str8;
        int iIntValue;
        Iterator it4;
        boolean zK;
        Map map6;
        D4 d4;
        C1374l c1374lW2;
        String str9;
        Map aVar5;
        Cursor cursor2;
        Cursor cursorQuery2;
        Integer numValueOf2;
        List arrayList2;
        String str10;
        String str11;
        ArrayList arrayList3;
        C1374l c1374lW3;
        String str12;
        ContentValues contentValues;
        S.a aVar6;
        Iterator it5;
        String strB;
        Map map7;
        String str13;
        Iterator it6;
        boolean zK2;
        com.google.android.gms.internal.measurement.T0 t0;
        Integer numValueOf3;
        F4 f4;
        Integer numValueOf4;
        C1374l c1374lW4;
        String str14;
        Map aVar7;
        Cursor cursor3;
        Cursor cursorQuery3;
        Integer numValueOf5;
        List list5;
        List arrayList4;
        Map aVar8;
        int i4;
        ?? r10;
        Cursor cursorQuery4;
        List arrayList5;
        C0819m.f(str);
        C0819m.l(list);
        C0819m.l(list2);
        this.d = str;
        this.e = new HashSet();
        this.f = new S.a();
        this.g = l;
        this.h = l2;
        Iterator it7 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it7.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(((C1009u1) it7.next()).D())) {
                z = true;
                break;
            }
        }
        I5.b();
        boolean zB = this.a.z().B(this.d, C1366j1.Y);
        I5.b();
        boolean zB2 = this.a.z().B(this.d, C1366j1.X);
        if (z) {
            C1374l c1374lW5 = this.b.W();
            String str15 = this.d;
            c1374lW5.i();
            c1374lW5.h();
            C0819m.f(str15);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseP2 = c1374lW5.P();
                sQLiteDatabaseP2.update("events", contentValues2, "app_id = ?", new String[]{str15});
                obj = sQLiteDatabaseP2;
            } catch (SQLiteException e) {
                c1374lW5.a.b().r().c("Error resetting session-scoped event counts. appId", C1410s1.z(str15), e);
                obj = "Error resetting session-scoped event counts. appId";
            }
        }
        Map map8 = Collections.EMPTY_MAP;
        String str16 = "data";
        String str17 = "audience_id";
        if (zB2 && zB) {
            C1374l c1374lW6 = this.b.W();
            String str18 = this.d;
            C0819m.f(str18);
            Map aVar9 = new S.a();
            try {
                try {
                    cursorQuery4 = c1374lW6.P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str18}, null, null, null);
                    try {
                        if (cursorQuery4.moveToFirst()) {
                            while (true) {
                                try {
                                    com.google.android.gms.internal.measurement.K0 k0 = (com.google.android.gms.internal.measurement.K0) ((com.google.android.gms.internal.measurement.J0) o4.C(com.google.android.gms.internal.measurement.K0.y(), cursorQuery4.getBlob(i2))).s();
                                    if (k0.J()) {
                                        Integer numValueOf6 = Integer.valueOf(cursorQuery4.getInt(i));
                                        List list6 = (List) aVar9.get(numValueOf6);
                                        if (list6 == null) {
                                            arrayList5 = new ArrayList();
                                            aVar9.put(numValueOf6, arrayList5);
                                        } else {
                                            arrayList5 = list6;
                                        }
                                        arrayList5.add(k0);
                                    }
                                } catch (IOException e2) {
                                    c1374lW6.a.b().r().c("Failed to merge filter. appId", C1410s1.z(str18), e2);
                                }
                                if (!cursorQuery4.moveToNext()) {
                                    break;
                                }
                                i = 0;
                                i2 = 1;
                            }
                            cursorQuery4.close();
                            map = aVar9;
                        } else {
                            cursorQuery4.close();
                            map = map8;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        c1374lW6.a.b().r().c("Database error querying filters. appId", C1410s1.z(str18), e);
                        map8 = Collections.EMPTY_MAP;
                        if (cursorQuery4 != null) {
                        }
                        map = map8;
                        C1374l c1374lW7 = this.b.W();
                        String str19 = this.d;
                        c1374lW7.i();
                        c1374lW7.h();
                        C0819m.f(str19);
                        cursorQuery = c1374lW7.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str19}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    aVar8 = new S.a();
                                    while (true) {
                                        i4 = cursorQuery.getInt(0);
                                        try {
                                            aVar8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.K1) ((com.google.android.gms.internal.measurement.J1) o4.C(com.google.android.gms.internal.measurement.K1.B(), cursorQuery.getBlob(1))).s());
                                            z2 = z;
                                            str2 = str16;
                                        } catch (IOException e4) {
                                            z2 = z;
                                            str2 = str16;
                                            try {
                                                c1374lW7.a.b().r().d("Failed to merge filter results. appId, audienceId, error", C1410s1.z(str19), Integer.valueOf(i4), e4);
                                            } catch (SQLiteException e9) {
                                                e = e9;
                                                str17 = str17;
                                                c1374lW7.a.b().r().c("Database error querying filter results. appId", C1410s1.z(str19), e);
                                                Map map9 = Collections.EMPTY_MAP;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                map2 = map9;
                                                if (!map2.isEmpty()) {
                                                    hashSet = new HashSet(map2.keySet());
                                                    if (z2) {
                                                        String str20 = this.d;
                                                        C1374l c1374lW8 = this.b.W();
                                                        str3 = this.d;
                                                        c1374lW8.i();
                                                        c1374lW8.h();
                                                        C0819m.f(str3);
                                                        aVar2 = new S.a();
                                                        sQLiteDatabaseP = c1374lW8.P();
                                                        try {
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                                                try {
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) aVar2.get(numValueOf);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                aVar2.put(numValueOf, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        aVar2 = Collections.EMPTY_MAP;
                                                                    }
                                                                } catch (SQLiteException e10) {
                                                                    e = e10;
                                                                    c1374lW8.a.b().r().c("Database error querying scoped filters. appId", C1410s1.z(str3), e);
                                                                    aVar2 = Collections.EMPTY_MAP;
                                                                    if (cursorRawQuery != null) {
                                                                    }
                                                                    C0819m.f(str20);
                                                                    C0819m.l(map2);
                                                                    aVar3 = new S.a();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.intValue();
                                                                            k3 = (com.google.android.gms.internal.measurement.K1) map2.get(num);
                                                                            list4 = (List) aVar2.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            map4 = aVar2;
                                                                            aVar3.put(num, k3);
                                                                            aVar2 = map4;
                                                                            hashSet = hashSet;
                                                                            it2 = it2;
                                                                        }
                                                                    }
                                                                    hashSet2 = hashSet;
                                                                    map3 = aVar3;
                                                                    for (Integer num2 : hashSet2) {
                                                                        num2.intValue();
                                                                        k1 = (com.google.android.gms.internal.measurement.K1) map3.get(num2);
                                                                        bitSet = new BitSet();
                                                                        bitSet2 = new BitSet();
                                                                        aVar = new S.a();
                                                                        if (k1 != null) {
                                                                            for (C0995s1 c0995s1 : k1.F()) {
                                                                                if (c0995s1.D()) {
                                                                                    Map map10 = map3;
                                                                                    Integer numValueOf7 = Integer.valueOf(c0995s1.w());
                                                                                    if (c0995s1.C()) {
                                                                                        lValueOf = Long.valueOf(c0995s1.x());
                                                                                    } else {
                                                                                        lValueOf = null;
                                                                                    }
                                                                                    aVar.put(numValueOf7, lValueOf);
                                                                                    map3 = map10;
                                                                                }
                                                                            }
                                                                        }
                                                                        Map map11 = map3;
                                                                        S.a aVar10 = new S.a();
                                                                        if (k1 != null) {
                                                                            it = k1.H().iterator();
                                                                            while (it.hasNext()) {
                                                                                m1 = (com.google.android.gms.internal.measurement.M1) it.next();
                                                                                if (!m1.E()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        k2 = k1;
                                                                        if (k2 != null) {
                                                                            i3 = 0;
                                                                            while (i3 < k2.z() * 64) {
                                                                                if (o4.L(k2.I(), i3)) {
                                                                                    z3 = zB;
                                                                                    this.a.b().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                                                                                    bitSet2.set(i3);
                                                                                    if (o4.L(k2.G(), i3)) {
                                                                                        bitSet.set(i3);
                                                                                    }
                                                                                    i3++;
                                                                                    zB = z3;
                                                                                } else {
                                                                                    z3 = zB;
                                                                                }
                                                                                aVar.remove(Integer.valueOf(i3));
                                                                                i3++;
                                                                                zB = z3;
                                                                            }
                                                                        }
                                                                        boolean z8 = zB;
                                                                        com.google.android.gms.internal.measurement.K1 k4 = (com.google.android.gms.internal.measurement.K1) map2.get(num2);
                                                                        if (!zB2) {
                                                                        }
                                                                        this.f.put(num2, new B4(this, this.d, k4, bitSet, bitSet2, aVar, aVar10, null));
                                                                        zB = z8;
                                                                        map3 = map11;
                                                                    }
                                                                    str4 = str2;
                                                                    str5 = str17;
                                                                    if (!list.isEmpty()) {
                                                                        c4 = new C4(this, null);
                                                                        aVar4 = new S.a();
                                                                        it3 = list.iterator();
                                                                        while (it3.hasNext()) {
                                                                            c1009u1 = (C1009u1) it3.next();
                                                                            c1009u1A = c4.a(this.d, c1009u1);
                                                                            if (c1009u1A != null) {
                                                                                c1374lW = this.b.W();
                                                                                str6 = this.d;
                                                                                strD = c1009u1A.D();
                                                                                rVarV = c1374lW.V(str6, c1009u1.D());
                                                                                if (rVarV == null) {
                                                                                    c1374lW.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", C1410s1.z(str6), c1374lW.a.D().d(strD));
                                                                                    rVar = new r(str6, c1009u1.D(), 1L, 1L, 1L, c1009u1.z(), 0L, null, null, null, null);
                                                                                } else {
                                                                                    rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                                                                                }
                                                                                this.b.W().q(rVar);
                                                                                j = rVar.c;
                                                                                strD2 = c1009u1A.D();
                                                                                map5 = (Map) aVar4.get(strD2);
                                                                                if (map5 == null) {
                                                                                    c1374lW2 = this.b.W();
                                                                                    str9 = this.d;
                                                                                    c1374lW2.i();
                                                                                    c1374lW2.h();
                                                                                    C0819m.f(str9);
                                                                                    C0819m.f(strD2);
                                                                                    aVar5 = new S.a();
                                                                                    str7 = str4;
                                                                                    str8 = str5;
                                                                                    try {
                                                                                        try {
                                                                                            rVar2 = rVar;
                                                                                            try {
                                                                                                cursorQuery2 = c1374lW2.P().query("event_filters", new String[]{str8, str7}, "app_id=? AND event_name=?", new String[]{str9, strD2}, null, null, null);
                                                                                                try {
                                                                                                    try {
                                                                                                        if (cursorQuery2.moveToFirst()) {
                                                                                                            j2 = j;
                                                                                                            do {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        com.google.android.gms.internal.measurement.K0 k9 = (com.google.android.gms.internal.measurement.K0) ((com.google.android.gms.internal.measurement.J0) o4.C(com.google.android.gms.internal.measurement.K0.y(), cursorQuery2.getBlob(1))).s();
                                                                                                                        numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                        arrayList2 = (List) aVar5.get(numValueOf2);
                                                                                                                        if (arrayList2 == null) {
                                                                                                                            arrayList2 = new ArrayList();
                                                                                                                            aVar5.put(numValueOf2, arrayList2);
                                                                                                                        }
                                                                                                                        arrayList2.add(k9);
                                                                                                                    } catch (IOException e11) {
                                                                                                                        c1374lW2.a.b().r().c("Failed to merge filter. appId", C1410s1.z(str9), e11);
                                                                                                                    }
                                                                                                                } catch (SQLiteException e12) {
                                                                                                                    e = e12;
                                                                                                                    c1374lW2.a.b().r().c("Database error querying filters. appId", C1410s1.z(str9), e);
                                                                                                                    map5 = Collections.EMPTY_MAP;
                                                                                                                    if (cursorQuery2 != null) {
                                                                                                                        cursorQuery2.close();
                                                                                                                    }
                                                                                                                }
                                                                                                            } while (cursorQuery2.moveToNext());
                                                                                                            cursorQuery2.close();
                                                                                                            map5 = aVar5;
                                                                                                        } else {
                                                                                                            j2 = j;
                                                                                                            map5 = Collections.EMPTY_MAP;
                                                                                                            cursorQuery2.close();
                                                                                                        }
                                                                                                    } catch (Throwable th) {
                                                                                                        th = th;
                                                                                                        cursor2 = cursorQuery2;
                                                                                                        if (cursor2 != null) {
                                                                                                            cursor2.close();
                                                                                                        }
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (SQLiteException e13) {
                                                                                                    e = e13;
                                                                                                    j2 = j;
                                                                                                }
                                                                                            } catch (SQLiteException e14) {
                                                                                                e = e14;
                                                                                                j2 = j;
                                                                                                cursorQuery2 = null;
                                                                                                c1374lW2.a.b().r().c("Database error querying filters. appId", C1410s1.z(str9), e);
                                                                                                map5 = Collections.EMPTY_MAP;
                                                                                                if (cursorQuery2 != null) {
                                                                                                    cursorQuery2.close();
                                                                                                }
                                                                                                aVar4.put(strD2, map5);
                                                                                                for (Integer num3 : map5.keySet()) {
                                                                                                    iIntValue = num3.intValue();
                                                                                                    if (this.e.contains(num3)) {
                                                                                                        this.a.b().v().b("Skipping failed audience ID", num3);
                                                                                                    } else {
                                                                                                        it4 = ((List) map5.get(num3)).iterator();
                                                                                                        zK = true;
                                                                                                        while (true) {
                                                                                                            if (!it4.hasNext()) {
                                                                                                                map6 = map5;
                                                                                                                break;
                                                                                                            }
                                                                                                            com.google.android.gms.internal.measurement.K0 k10 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                                                                                            d4 = new D4(this, this.d, iIntValue, k10);
                                                                                                            map6 = map5;
                                                                                                            zK = d4.k(this.g, this.h, c1009u1A, j2, rVar2, o(iIntValue, k10.x()));
                                                                                                            if (!zK) {
                                                                                                                this.e.add(num3);
                                                                                                                break;
                                                                                                            }
                                                                                                            n(num3).c(d4);
                                                                                                            map5 = map6;
                                                                                                        }
                                                                                                        if (!zK) {
                                                                                                            this.e.add(num3);
                                                                                                        }
                                                                                                        map5 = map6;
                                                                                                    }
                                                                                                }
                                                                                                str4 = str7;
                                                                                                str5 = str8;
                                                                                                c4 = c4;
                                                                                                it3 = it3;
                                                                                            }
                                                                                        } catch (SQLiteException e15) {
                                                                                            e = e15;
                                                                                            rVar2 = rVar;
                                                                                        }
                                                                                        aVar4.put(strD2, map5);
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                        cursor2 = null;
                                                                                    }
                                                                                } else {
                                                                                    rVar2 = rVar;
                                                                                    j2 = j;
                                                                                    str7 = str4;
                                                                                    str8 = str5;
                                                                                }
                                                                                while (r6.hasNext()) {
                                                                                    iIntValue = num3.intValue();
                                                                                    if (this.e.contains(num3)) {
                                                                                        this.a.b().v().b("Skipping failed audience ID", num3);
                                                                                    } else {
                                                                                        it4 = ((List) map5.get(num3)).iterator();
                                                                                        zK = true;
                                                                                        while (true) {
                                                                                            if (!it4.hasNext()) {
                                                                                                map6 = map5;
                                                                                                break;
                                                                                            }
                                                                                            com.google.android.gms.internal.measurement.K0 k11 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                                                                            d4 = new D4(this, this.d, iIntValue, k11);
                                                                                            map6 = map5;
                                                                                            zK = d4.k(this.g, this.h, c1009u1A, j2, rVar2, o(iIntValue, k11.x()));
                                                                                            if (!zK) {
                                                                                                this.e.add(num3);
                                                                                                break;
                                                                                            }
                                                                                            n(num3).c(d4);
                                                                                            map5 = map6;
                                                                                        }
                                                                                        if (!zK) {
                                                                                            this.e.add(num3);
                                                                                        }
                                                                                        map5 = map6;
                                                                                    }
                                                                                }
                                                                                str4 = str7;
                                                                                str5 = str8;
                                                                                c4 = c4;
                                                                                it3 = it3;
                                                                            }
                                                                        }
                                                                    }
                                                                    str10 = str4;
                                                                    str11 = str5;
                                                                    if (!list2.isEmpty()) {
                                                                        aVar6 = new S.a();
                                                                        it5 = list2.iterator();
                                                                        while (it5.hasNext()) {
                                                                            com.google.android.gms.internal.measurement.O1 o1 = (com.google.android.gms.internal.measurement.O1) it5.next();
                                                                            strB = o1.B();
                                                                            map7 = (Map) aVar6.get(strB);
                                                                            if (map7 == null) {
                                                                                c1374lW4 = this.b.W();
                                                                                str14 = this.d;
                                                                                c1374lW4.i();
                                                                                c1374lW4.h();
                                                                                C0819m.f(str14);
                                                                                C0819m.f(strB);
                                                                                aVar7 = new S.a();
                                                                                try {
                                                                                    cursorQuery3 = c1374lW4.P().query("property_filters", new String[]{str11, str10}, "app_id=? AND property_name=?", new String[]{str14, strB}, null, null, null);
                                                                                    try {
                                                                                        try {
                                                                                            if (cursorQuery3.moveToFirst()) {
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        com.google.android.gms.internal.measurement.T0 t1 = (com.google.android.gms.internal.measurement.T0) ((com.google.android.gms.internal.measurement.S0) o4.C(com.google.android.gms.internal.measurement.T0.y(), cursorQuery3.getBlob(1))).s();
                                                                                                        numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                                                        list5 = (List) aVar7.get(numValueOf5);
                                                                                                        if (list5 == null) {
                                                                                                            str13 = str10;
                                                                                                            try {
                                                                                                                arrayList4 = new ArrayList();
                                                                                                                aVar7.put(numValueOf5, arrayList4);
                                                                                                            } catch (SQLiteException e16) {
                                                                                                                e = e16;
                                                                                                                it5 = it5;
                                                                                                                c1374lW4.a.b().r().c("Database error querying filters. appId", C1410s1.z(str14), e);
                                                                                                                map7 = Collections.EMPTY_MAP;
                                                                                                                if (cursorQuery3 != null) {
                                                                                                                    cursorQuery3.close();
                                                                                                                }
                                                                                                                aVar6.put(strB, map7);
                                                                                                                for (Integer num4 : map7.keySet()) {
                                                                                                                    int iIntValue2 = num4.intValue();
                                                                                                                    if (this.e.contains(num4)) {
                                                                                                                        this.a.b().v().b("Skipping failed audience ID", num4);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    it6 = ((List) map7.get(num4)).iterator();
                                                                                                                    zK2 = true;
                                                                                                                    while (true) {
                                                                                                                        if (it6.hasNext()) {
                                                                                                                            t0 = (com.google.android.gms.internal.measurement.T0) it6.next();
                                                                                                                            if (Log.isLoggable(this.a.b().C(), 2)) {
                                                                                                                                C1401q1 c1401q1V = this.a.b().v();
                                                                                                                                if (t0.F()) {
                                                                                                                                    numValueOf4 = Integer.valueOf(t0.w());
                                                                                                                                } else {
                                                                                                                                    numValueOf4 = null;
                                                                                                                                }
                                                                                                                                c1401q1V.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.a.D().f(t0.A()));
                                                                                                                                this.a.b().v().b("Filter definition", this.b.g0().F(t0));
                                                                                                                            }
                                                                                                                            if (t0.F()) {
                                                                                                                            }
                                                                                                                            C1401q1 c1401q1W = this.a.b().w();
                                                                                                                            Object objZ = C1410s1.z(this.d);
                                                                                                                            if (t0.F()) {
                                                                                                                                numValueOf3 = Integer.valueOf(t0.w());
                                                                                                                            } else {
                                                                                                                                numValueOf3 = null;
                                                                                                                            }
                                                                                                                            c1401q1W.c("Invalid property filter ID. appId, id", objZ, String.valueOf(numValueOf3));
                                                                                                                            this.e.add(num4);
                                                                                                                            map7 = map7;
                                                                                                                        } else {
                                                                                                                            map7 = map7;
                                                                                                                        }
                                                                                                                        if (!zK2) {
                                                                                                                            this.e.add(num4);
                                                                                                                        }
                                                                                                                        map7 = map7;
                                                                                                                        n(num4).c(f4);
                                                                                                                        map7 = map7;
                                                                                                                    }
                                                                                                                }
                                                                                                                it5 = it5;
                                                                                                                str10 = str13;
                                                                                                            }
                                                                                                        } else {
                                                                                                            str13 = str10;
                                                                                                            arrayList4 = list5;
                                                                                                        }
                                                                                                        arrayList4.add(t1);
                                                                                                    } catch (IOException e17) {
                                                                                                        str13 = str10;
                                                                                                        c1374lW4.a.b().r().c("Failed to merge filter", C1410s1.z(str14), e17);
                                                                                                    }
                                                                                                    try {
                                                                                                        if (!cursorQuery3.moveToNext()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        it5 = it5;
                                                                                                        str10 = str13;
                                                                                                    } catch (SQLiteException e18) {
                                                                                                        e = e18;
                                                                                                        c1374lW4.a.b().r().c("Database error querying filters. appId", C1410s1.z(str14), e);
                                                                                                        map7 = Collections.EMPTY_MAP;
                                                                                                        if (cursorQuery3 != null) {
                                                                                                            cursorQuery3.close();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                cursorQuery3.close();
                                                                                                map7 = aVar7;
                                                                                            } else {
                                                                                                str13 = str10;
                                                                                                it5 = it5;
                                                                                                map7 = Collections.EMPTY_MAP;
                                                                                                cursorQuery3.close();
                                                                                            }
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            cursor3 = cursorQuery3;
                                                                                            if (cursor3 != null) {
                                                                                                cursor3.close();
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (SQLiteException e19) {
                                                                                        e = e19;
                                                                                        str13 = str10;
                                                                                    }
                                                                                } catch (SQLiteException e20) {
                                                                                    e = e20;
                                                                                    str13 = str10;
                                                                                    it5 = it5;
                                                                                    cursorQuery3 = null;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    cursor3 = null;
                                                                                }
                                                                                aVar6.put(strB, map7);
                                                                            } else {
                                                                                str13 = str10;
                                                                                it5 = it5;
                                                                            }
                                                                            while (r3.hasNext()) {
                                                                                int iIntValue3 = num4.intValue();
                                                                                if (this.e.contains(num4)) {
                                                                                    this.a.b().v().b("Skipping failed audience ID", num4);
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                it6 = ((List) map7.get(num4)).iterator();
                                                                                zK2 = true;
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        t0 = (com.google.android.gms.internal.measurement.T0) it6.next();
                                                                                        if (Log.isLoggable(this.a.b().C(), 2)) {
                                                                                            C1401q1 c1401q1V2 = this.a.b().v();
                                                                                            if (t0.F()) {
                                                                                                numValueOf4 = Integer.valueOf(t0.w());
                                                                                            } else {
                                                                                                numValueOf4 = null;
                                                                                            }
                                                                                            c1401q1V2.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.a.D().f(t0.A()));
                                                                                            this.a.b().v().b("Filter definition", this.b.g0().F(t0));
                                                                                        }
                                                                                        if (t0.F()) {
                                                                                        }
                                                                                        C1401q1 c1401q1W2 = this.a.b().w();
                                                                                        Object objZ2 = C1410s1.z(this.d);
                                                                                        if (t0.F()) {
                                                                                            numValueOf3 = Integer.valueOf(t0.w());
                                                                                        } else {
                                                                                            numValueOf3 = null;
                                                                                        }
                                                                                        c1401q1W2.c("Invalid property filter ID. appId, id", objZ2, String.valueOf(numValueOf3));
                                                                                        this.e.add(num4);
                                                                                        map7 = map7;
                                                                                    } else {
                                                                                        map7 = map7;
                                                                                    }
                                                                                    if (!zK2) {
                                                                                        this.e.add(num4);
                                                                                    }
                                                                                    map7 = map7;
                                                                                    n(num4).c(f4);
                                                                                    map7 = map7;
                                                                                }
                                                                            }
                                                                            it5 = it5;
                                                                            str10 = str13;
                                                                        }
                                                                    }
                                                                    arrayList3 = new ArrayList();
                                                                    Set<Integer> setKeySet = this.f.keySet();
                                                                    setKeySet.removeAll(this.e);
                                                                    for (Integer num5 : setKeySet) {
                                                                        int iIntValue4 = num5.intValue();
                                                                        B4 b4 = (B4) this.f.get(num5);
                                                                        C0819m.l(b4);
                                                                        C0982q1 c0982q1A = b4.a(iIntValue4);
                                                                        arrayList3.add(c0982q1A);
                                                                        c1374lW3 = this.b.W();
                                                                        str12 = this.d;
                                                                        com.google.android.gms.internal.measurement.K1 k1Z = c0982q1A.z();
                                                                        c1374lW3.i();
                                                                        c1374lW3.h();
                                                                        C0819m.f(str12);
                                                                        C0819m.l(k1Z);
                                                                        byte[] bArrI = k1Z.i();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str12);
                                                                        contentValues.put(str11, num5);
                                                                        contentValues.put("current_results", bArrI);
                                                                        try {
                                                                            try {
                                                                                if (c1374lW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                    c1374lW3.a.b().r().b("Failed to insert filter results (got -1). appId", C1410s1.z(str12));
                                                                                }
                                                                            } catch (SQLiteException e21) {
                                                                                e = e21;
                                                                                c1374lW3.a.b().r().c("Error storing filter results. appId", C1410s1.z(str12), e);
                                                                            }
                                                                        } catch (SQLiteException e22) {
                                                                            e = e22;
                                                                        }
                                                                    }
                                                                    return arrayList3;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                r9 = sQLiteDatabaseP;
                                                                if (r9 != 0) {
                                                                    r9.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (SQLiteException e23) {
                                                            e = e23;
                                                            cursorRawQuery = null;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            r9 = 0;
                                                            if (r9 != 0) {
                                                                r9.close();
                                                            }
                                                            throw th;
                                                        }
                                                        cursorRawQuery.close();
                                                        C0819m.f(str20);
                                                        C0819m.l(map2);
                                                        aVar3 = new S.a();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.intValue();
                                                                k3 = (com.google.android.gms.internal.measurement.K1) map2.get(num);
                                                                list4 = (List) aVar2.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                map4 = aVar2;
                                                                aVar3.put(num, k3);
                                                                aVar2 = map4;
                                                                hashSet = hashSet;
                                                                it2 = it2;
                                                            }
                                                        }
                                                        hashSet2 = hashSet;
                                                        map3 = aVar3;
                                                    } else {
                                                        hashSet2 = hashSet;
                                                        map3 = map2;
                                                    }
                                                    while (r16.hasNext()) {
                                                        num2.intValue();
                                                        k1 = (com.google.android.gms.internal.measurement.K1) map3.get(num2);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        aVar = new S.a();
                                                        if (k1 != null) {
                                                            while (r7.hasNext()) {
                                                                if (c0995s1.D()) {
                                                                    Map map12 = map3;
                                                                    Integer numValueOf8 = Integer.valueOf(c0995s1.w());
                                                                    if (c0995s1.C()) {
                                                                        lValueOf = Long.valueOf(c0995s1.x());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    aVar.put(numValueOf8, lValueOf);
                                                                    map3 = map12;
                                                                }
                                                            }
                                                        }
                                                        Map map13 = map3;
                                                        S.a aVar11 = new S.a();
                                                        if (k1 != null) {
                                                            it = k1.H().iterator();
                                                            while (it.hasNext()) {
                                                                m1 = (com.google.android.gms.internal.measurement.M1) it.next();
                                                                if (!m1.E()) {
                                                                }
                                                            }
                                                        }
                                                        k2 = k1;
                                                        if (k2 != null) {
                                                            i3 = 0;
                                                            while (i3 < k2.z() * 64) {
                                                                if (o4.L(k2.I(), i3)) {
                                                                    z3 = zB;
                                                                    this.a.b().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                                                                    bitSet2.set(i3);
                                                                    if (o4.L(k2.G(), i3)) {
                                                                        bitSet.set(i3);
                                                                    }
                                                                    i3++;
                                                                    zB = z3;
                                                                } else {
                                                                    z3 = zB;
                                                                }
                                                                aVar.remove(Integer.valueOf(i3));
                                                                i3++;
                                                                zB = z3;
                                                            }
                                                        }
                                                        boolean z9 = zB;
                                                        com.google.android.gms.internal.measurement.K1 k12 = (com.google.android.gms.internal.measurement.K1) map2.get(num2);
                                                        if (!zB2) {
                                                        }
                                                        this.f.put(num2, new B4(this, this.d, k12, bitSet, bitSet2, aVar, aVar11, null));
                                                        zB = z9;
                                                        map3 = map13;
                                                    }
                                                }
                                                str4 = str2;
                                                str5 = str17;
                                                if (!list.isEmpty()) {
                                                    c4 = new C4(this, null);
                                                    aVar4 = new S.a();
                                                    it3 = list.iterator();
                                                    while (it3.hasNext()) {
                                                        c1009u1 = (C1009u1) it3.next();
                                                        c1009u1A = c4.a(this.d, c1009u1);
                                                        if (c1009u1A != null) {
                                                            c1374lW = this.b.W();
                                                            str6 = this.d;
                                                            strD = c1009u1A.D();
                                                            rVarV = c1374lW.V(str6, c1009u1.D());
                                                            if (rVarV == null) {
                                                                c1374lW.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", C1410s1.z(str6), c1374lW.a.D().d(strD));
                                                                rVar = new r(str6, c1009u1.D(), 1L, 1L, 1L, c1009u1.z(), 0L, null, null, null, null);
                                                            } else {
                                                                rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                                                            }
                                                            this.b.W().q(rVar);
                                                            j = rVar.c;
                                                            strD2 = c1009u1A.D();
                                                            map5 = (Map) aVar4.get(strD2);
                                                            if (map5 == null) {
                                                                c1374lW2 = this.b.W();
                                                                str9 = this.d;
                                                                c1374lW2.i();
                                                                c1374lW2.h();
                                                                C0819m.f(str9);
                                                                C0819m.f(strD2);
                                                                aVar5 = new S.a();
                                                                str7 = str4;
                                                                str8 = str5;
                                                                rVar2 = rVar;
                                                                cursorQuery2 = c1374lW2.P().query("event_filters", new String[]{str8, str7}, "app_id=? AND event_name=?", new String[]{str9, strD2}, null, null, null);
                                                                if (cursorQuery2.moveToFirst()) {
                                                                    j2 = j;
                                                                    do {
                                                                        com.google.android.gms.internal.measurement.K0 k13 = (com.google.android.gms.internal.measurement.K0) ((com.google.android.gms.internal.measurement.J0) o4.C(com.google.android.gms.internal.measurement.K0.y(), cursorQuery2.getBlob(1))).s();
                                                                        numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                        arrayList2 = (List) aVar5.get(numValueOf2);
                                                                        if (arrayList2 == null) {
                                                                            arrayList2 = new ArrayList();
                                                                            aVar5.put(numValueOf2, arrayList2);
                                                                        }
                                                                        arrayList2.add(k13);
                                                                    } while (cursorQuery2.moveToNext());
                                                                    cursorQuery2.close();
                                                                    map5 = aVar5;
                                                                } else {
                                                                    j2 = j;
                                                                    map5 = Collections.EMPTY_MAP;
                                                                    cursorQuery2.close();
                                                                }
                                                                aVar4.put(strD2, map5);
                                                            } else {
                                                                rVar2 = rVar;
                                                                j2 = j;
                                                                str7 = str4;
                                                                str8 = str5;
                                                            }
                                                            while (r6.hasNext()) {
                                                                iIntValue = num3.intValue();
                                                                if (this.e.contains(num3)) {
                                                                    this.a.b().v().b("Skipping failed audience ID", num3);
                                                                } else {
                                                                    it4 = ((List) map5.get(num3)).iterator();
                                                                    zK = true;
                                                                    while (true) {
                                                                        if (!it4.hasNext()) {
                                                                            map6 = map5;
                                                                            break;
                                                                        }
                                                                        com.google.android.gms.internal.measurement.K0 k14 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                                                        d4 = new D4(this, this.d, iIntValue, k14);
                                                                        map6 = map5;
                                                                        zK = d4.k(this.g, this.h, c1009u1A, j2, rVar2, o(iIntValue, k14.x()));
                                                                        if (!zK) {
                                                                            this.e.add(num3);
                                                                            break;
                                                                        }
                                                                        n(num3).c(d4);
                                                                        map5 = map6;
                                                                    }
                                                                    if (!zK) {
                                                                        this.e.add(num3);
                                                                    }
                                                                    map5 = map6;
                                                                }
                                                            }
                                                            str4 = str7;
                                                            str5 = str8;
                                                            c4 = c4;
                                                            it3 = it3;
                                                        }
                                                    }
                                                }
                                                str10 = str4;
                                                str11 = str5;
                                                if (!list2.isEmpty()) {
                                                    aVar6 = new S.a();
                                                    it5 = list2.iterator();
                                                    while (it5.hasNext()) {
                                                        com.google.android.gms.internal.measurement.O1 o2 = (com.google.android.gms.internal.measurement.O1) it5.next();
                                                        strB = o2.B();
                                                        map7 = (Map) aVar6.get(strB);
                                                        if (map7 == null) {
                                                            c1374lW4 = this.b.W();
                                                            str14 = this.d;
                                                            c1374lW4.i();
                                                            c1374lW4.h();
                                                            C0819m.f(str14);
                                                            C0819m.f(strB);
                                                            aVar7 = new S.a();
                                                            cursorQuery3 = c1374lW4.P().query("property_filters", new String[]{str11, str10}, "app_id=? AND property_name=?", new String[]{str14, strB}, null, null, null);
                                                            if (cursorQuery3.moveToFirst()) {
                                                                while (true) {
                                                                    com.google.android.gms.internal.measurement.T0 t2 = (com.google.android.gms.internal.measurement.T0) ((com.google.android.gms.internal.measurement.S0) o4.C(com.google.android.gms.internal.measurement.T0.y(), cursorQuery3.getBlob(1))).s();
                                                                    numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                                                    list5 = (List) aVar7.get(numValueOf5);
                                                                    if (list5 == null) {
                                                                        str13 = str10;
                                                                        arrayList4 = new ArrayList();
                                                                        aVar7.put(numValueOf5, arrayList4);
                                                                    } else {
                                                                        str13 = str10;
                                                                        arrayList4 = list5;
                                                                    }
                                                                    arrayList4.add(t2);
                                                                    if (!cursorQuery3.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    it5 = it5;
                                                                    str10 = str13;
                                                                }
                                                                cursorQuery3.close();
                                                                map7 = aVar7;
                                                            } else {
                                                                str13 = str10;
                                                                it5 = it5;
                                                                map7 = Collections.EMPTY_MAP;
                                                                cursorQuery3.close();
                                                            }
                                                            aVar6.put(strB, map7);
                                                        } else {
                                                            str13 = str10;
                                                            it5 = it5;
                                                        }
                                                        while (r3.hasNext()) {
                                                            int iIntValue5 = num4.intValue();
                                                            if (this.e.contains(num4)) {
                                                                this.a.b().v().b("Skipping failed audience ID", num4);
                                                                break;
                                                                break;
                                                            }
                                                            it6 = ((List) map7.get(num4)).iterator();
                                                            zK2 = true;
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    t0 = (com.google.android.gms.internal.measurement.T0) it6.next();
                                                                    if (Log.isLoggable(this.a.b().C(), 2)) {
                                                                        C1401q1 c1401q1V3 = this.a.b().v();
                                                                        if (t0.F()) {
                                                                            numValueOf4 = Integer.valueOf(t0.w());
                                                                        } else {
                                                                            numValueOf4 = null;
                                                                        }
                                                                        c1401q1V3.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.a.D().f(t0.A()));
                                                                        this.a.b().v().b("Filter definition", this.b.g0().F(t0));
                                                                    }
                                                                    if (t0.F()) {
                                                                    }
                                                                    C1401q1 c1401q1W3 = this.a.b().w();
                                                                    Object objZ3 = C1410s1.z(this.d);
                                                                    if (t0.F()) {
                                                                        numValueOf3 = Integer.valueOf(t0.w());
                                                                    } else {
                                                                        numValueOf3 = null;
                                                                    }
                                                                    c1401q1W3.c("Invalid property filter ID. appId, id", objZ3, String.valueOf(numValueOf3));
                                                                    this.e.add(num4);
                                                                    map7 = map7;
                                                                } else {
                                                                    map7 = map7;
                                                                }
                                                                if (!zK2) {
                                                                    this.e.add(num4);
                                                                }
                                                                map7 = map7;
                                                                n(num4).c(f4);
                                                                map7 = map7;
                                                            }
                                                        }
                                                        it5 = it5;
                                                        str10 = str13;
                                                    }
                                                }
                                                arrayList3 = new ArrayList();
                                                Set<Integer> setKeySet2 = this.f.keySet();
                                                setKeySet2.removeAll(this.e);
                                                while (r3.hasNext()) {
                                                    int iIntValue6 = num5.intValue();
                                                    B4 b9 = (B4) this.f.get(num5);
                                                    C0819m.l(b9);
                                                    C0982q1 c0982q1A2 = b9.a(iIntValue6);
                                                    arrayList3.add(c0982q1A2);
                                                    c1374lW3 = this.b.W();
                                                    str12 = this.d;
                                                    com.google.android.gms.internal.measurement.K1 k1Z2 = c0982q1A2.z();
                                                    c1374lW3.i();
                                                    c1374lW3.h();
                                                    C0819m.f(str12);
                                                    C0819m.l(k1Z2);
                                                    byte[] bArrI2 = k1Z2.i();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str12);
                                                    contentValues.put(str11, num5);
                                                    contentValues.put("current_results", bArrI2);
                                                    if (c1374lW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        c1374lW3.a.b().r().b("Failed to insert filter results (got -1). appId", C1410s1.z(str12));
                                                    }
                                                }
                                                return arrayList3;
                                            }
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            z = z2;
                                            str16 = str2;
                                            str17 = str17;
                                        } catch (SQLiteException e24) {
                                            e = e24;
                                            c1374lW7.a.b().r().c("Database error querying filter results. appId", C1410s1.z(str19), e);
                                            Map map14 = Collections.EMPTY_MAP;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map2 = map14;
                                        }
                                    }
                                    cursorQuery.close();
                                    map2 = aVar8;
                                } else {
                                    Map map15 = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    map2 = map15;
                                    z2 = z;
                                    str2 = "data";
                                    str17 = "audience_id";
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e25) {
                            e = e25;
                            z2 = z;
                            str2 = "data";
                        }
                        if (!map2.isEmpty()) {
                            hashSet = new HashSet(map2.keySet());
                            if (z2) {
                                String str21 = this.d;
                                C1374l c1374lW9 = this.b.W();
                                str3 = this.d;
                                c1374lW9.i();
                                c1374lW9.h();
                                C0819m.f(str3);
                                aVar2 = new S.a();
                                sQLiteDatabaseP = c1374lW9.P();
                                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) aVar2.get(numValueOf);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            aVar2.put(numValueOf, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    aVar2 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                C0819m.f(str21);
                                C0819m.l(map2);
                                aVar3 = new S.a();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.intValue();
                                        k3 = (com.google.android.gms.internal.measurement.K1) map2.get(num);
                                        list4 = (List) aVar2.get(num);
                                        if (list4 != null) {
                                        }
                                        map4 = aVar2;
                                        aVar3.put(num, k3);
                                        aVar2 = map4;
                                        hashSet = hashSet;
                                        it2 = it2;
                                    }
                                }
                                hashSet2 = hashSet;
                                map3 = aVar3;
                            } else {
                                hashSet2 = hashSet;
                                map3 = map2;
                            }
                            while (r16.hasNext()) {
                                num2.intValue();
                                k1 = (com.google.android.gms.internal.measurement.K1) map3.get(num2);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                aVar = new S.a();
                                if (k1 != null) {
                                    while (r7.hasNext()) {
                                        if (c0995s1.D()) {
                                            Map map16 = map3;
                                            Integer numValueOf9 = Integer.valueOf(c0995s1.w());
                                            if (c0995s1.C()) {
                                                lValueOf = Long.valueOf(c0995s1.x());
                                            } else {
                                                lValueOf = null;
                                            }
                                            aVar.put(numValueOf9, lValueOf);
                                            map3 = map16;
                                        }
                                    }
                                }
                                Map map17 = map3;
                                S.a aVar12 = new S.a();
                                if (k1 != null) {
                                    it = k1.H().iterator();
                                    while (it.hasNext()) {
                                        m1 = (com.google.android.gms.internal.measurement.M1) it.next();
                                        if (!m1.E()) {
                                        }
                                    }
                                }
                                k2 = k1;
                                if (k2 != null) {
                                    i3 = 0;
                                    while (i3 < k2.z() * 64) {
                                        if (o4.L(k2.I(), i3)) {
                                            z3 = zB;
                                            this.a.b().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                                            bitSet2.set(i3);
                                            if (o4.L(k2.G(), i3)) {
                                                bitSet.set(i3);
                                            }
                                            i3++;
                                            zB = z3;
                                        } else {
                                            z3 = zB;
                                        }
                                        aVar.remove(Integer.valueOf(i3));
                                        i3++;
                                        zB = z3;
                                    }
                                }
                                boolean z10 = zB;
                                com.google.android.gms.internal.measurement.K1 k15 = (com.google.android.gms.internal.measurement.K1) map2.get(num2);
                                if (!zB2) {
                                }
                                this.f.put(num2, new B4(this, this.d, k15, bitSet, bitSet2, aVar, aVar12, null));
                                zB = z10;
                                map3 = map17;
                            }
                        }
                        str4 = str2;
                        str5 = str17;
                        if (!list.isEmpty()) {
                            c4 = new C4(this, null);
                            aVar4 = new S.a();
                            it3 = list.iterator();
                            while (it3.hasNext()) {
                                c1009u1 = (C1009u1) it3.next();
                                c1009u1A = c4.a(this.d, c1009u1);
                                if (c1009u1A != null) {
                                    c1374lW = this.b.W();
                                    str6 = this.d;
                                    strD = c1009u1A.D();
                                    rVarV = c1374lW.V(str6, c1009u1.D());
                                    if (rVarV == null) {
                                        c1374lW.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", C1410s1.z(str6), c1374lW.a.D().d(strD));
                                        rVar = new r(str6, c1009u1.D(), 1L, 1L, 1L, c1009u1.z(), 0L, null, null, null, null);
                                    } else {
                                        rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                                    }
                                    this.b.W().q(rVar);
                                    j = rVar.c;
                                    strD2 = c1009u1A.D();
                                    map5 = (Map) aVar4.get(strD2);
                                    if (map5 == null) {
                                        c1374lW2 = this.b.W();
                                        str9 = this.d;
                                        c1374lW2.i();
                                        c1374lW2.h();
                                        C0819m.f(str9);
                                        C0819m.f(strD2);
                                        aVar5 = new S.a();
                                        str7 = str4;
                                        str8 = str5;
                                        rVar2 = rVar;
                                        cursorQuery2 = c1374lW2.P().query("event_filters", new String[]{str8, str7}, "app_id=? AND event_name=?", new String[]{str9, strD2}, null, null, null);
                                        if (cursorQuery2.moveToFirst()) {
                                            j2 = j;
                                            do {
                                                com.google.android.gms.internal.measurement.K0 k16 = (com.google.android.gms.internal.measurement.K0) ((com.google.android.gms.internal.measurement.J0) o4.C(com.google.android.gms.internal.measurement.K0.y(), cursorQuery2.getBlob(1))).s();
                                                numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                                arrayList2 = (List) aVar5.get(numValueOf2);
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                    aVar5.put(numValueOf2, arrayList2);
                                                }
                                                arrayList2.add(k16);
                                            } while (cursorQuery2.moveToNext());
                                            cursorQuery2.close();
                                            map5 = aVar5;
                                        } else {
                                            j2 = j;
                                            map5 = Collections.EMPTY_MAP;
                                            cursorQuery2.close();
                                        }
                                        aVar4.put(strD2, map5);
                                    } else {
                                        rVar2 = rVar;
                                        j2 = j;
                                        str7 = str4;
                                        str8 = str5;
                                    }
                                    while (r6.hasNext()) {
                                        iIntValue = num3.intValue();
                                        if (this.e.contains(num3)) {
                                            this.a.b().v().b("Skipping failed audience ID", num3);
                                        } else {
                                            it4 = ((List) map5.get(num3)).iterator();
                                            zK = true;
                                            while (true) {
                                                if (!it4.hasNext()) {
                                                    map6 = map5;
                                                    break;
                                                }
                                                com.google.android.gms.internal.measurement.K0 k17 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                                d4 = new D4(this, this.d, iIntValue, k17);
                                                map6 = map5;
                                                zK = d4.k(this.g, this.h, c1009u1A, j2, rVar2, o(iIntValue, k17.x()));
                                                if (!zK) {
                                                    this.e.add(num3);
                                                    break;
                                                }
                                                n(num3).c(d4);
                                                map5 = map6;
                                            }
                                            if (!zK) {
                                                this.e.add(num3);
                                            }
                                            map5 = map6;
                                        }
                                    }
                                    str4 = str7;
                                    str5 = str8;
                                    c4 = c4;
                                    it3 = it3;
                                }
                            }
                        }
                        str10 = str4;
                        str11 = str5;
                        if (!list2.isEmpty()) {
                            aVar6 = new S.a();
                            it5 = list2.iterator();
                            while (it5.hasNext()) {
                                com.google.android.gms.internal.measurement.O1 o3 = (com.google.android.gms.internal.measurement.O1) it5.next();
                                strB = o3.B();
                                map7 = (Map) aVar6.get(strB);
                                if (map7 == null) {
                                    c1374lW4 = this.b.W();
                                    str14 = this.d;
                                    c1374lW4.i();
                                    c1374lW4.h();
                                    C0819m.f(str14);
                                    C0819m.f(strB);
                                    aVar7 = new S.a();
                                    cursorQuery3 = c1374lW4.P().query("property_filters", new String[]{str11, str10}, "app_id=? AND property_name=?", new String[]{str14, strB}, null, null, null);
                                    if (cursorQuery3.moveToFirst()) {
                                        while (true) {
                                            com.google.android.gms.internal.measurement.T0 t3 = (com.google.android.gms.internal.measurement.T0) ((com.google.android.gms.internal.measurement.S0) o4.C(com.google.android.gms.internal.measurement.T0.y(), cursorQuery3.getBlob(1))).s();
                                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                                            list5 = (List) aVar7.get(numValueOf5);
                                            if (list5 == null) {
                                                str13 = str10;
                                                arrayList4 = new ArrayList();
                                                aVar7.put(numValueOf5, arrayList4);
                                            } else {
                                                str13 = str10;
                                                arrayList4 = list5;
                                            }
                                            arrayList4.add(t3);
                                            if (!cursorQuery3.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            it5 = it5;
                                            str10 = str13;
                                        }
                                        cursorQuery3.close();
                                        map7 = aVar7;
                                    } else {
                                        str13 = str10;
                                        it5 = it5;
                                        map7 = Collections.EMPTY_MAP;
                                        cursorQuery3.close();
                                    }
                                    aVar6.put(strB, map7);
                                } else {
                                    str13 = str10;
                                    it5 = it5;
                                }
                                while (r3.hasNext()) {
                                    int iIntValue7 = num4.intValue();
                                    if (this.e.contains(num4)) {
                                        this.a.b().v().b("Skipping failed audience ID", num4);
                                        break;
                                        break;
                                    }
                                    it6 = ((List) map7.get(num4)).iterator();
                                    zK2 = true;
                                    while (true) {
                                        if (it6.hasNext()) {
                                            t0 = (com.google.android.gms.internal.measurement.T0) it6.next();
                                            if (Log.isLoggable(this.a.b().C(), 2)) {
                                                C1401q1 c1401q1V4 = this.a.b().v();
                                                if (t0.F()) {
                                                    numValueOf4 = Integer.valueOf(t0.w());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                c1401q1V4.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.a.D().f(t0.A()));
                                                this.a.b().v().b("Filter definition", this.b.g0().F(t0));
                                            }
                                            if (t0.F()) {
                                            }
                                            C1401q1 c1401q1W4 = this.a.b().w();
                                            Object objZ4 = C1410s1.z(this.d);
                                            if (t0.F()) {
                                                numValueOf3 = Integer.valueOf(t0.w());
                                            } else {
                                                numValueOf3 = null;
                                            }
                                            c1401q1W4.c("Invalid property filter ID. appId, id", objZ4, String.valueOf(numValueOf3));
                                            this.e.add(num4);
                                            map7 = map7;
                                        } else {
                                            map7 = map7;
                                        }
                                        if (!zK2) {
                                            this.e.add(num4);
                                        }
                                        map7 = map7;
                                        n(num4).c(f4);
                                        map7 = map7;
                                    }
                                }
                                it5 = it5;
                                str10 = str13;
                            }
                        }
                        arrayList3 = new ArrayList();
                        Set<Integer> setKeySet3 = this.f.keySet();
                        setKeySet3.removeAll(this.e);
                        while (r3.hasNext()) {
                            int iIntValue8 = num5.intValue();
                            B4 b10 = (B4) this.f.get(num5);
                            C0819m.l(b10);
                            C0982q1 c0982q1A3 = b10.a(iIntValue8);
                            arrayList3.add(c0982q1A3);
                            c1374lW3 = this.b.W();
                            str12 = this.d;
                            com.google.android.gms.internal.measurement.K1 k1Z3 = c0982q1A3.z();
                            c1374lW3.i();
                            c1374lW3.h();
                            C0819m.f(str12);
                            C0819m.l(k1Z3);
                            byte[] bArrI3 = k1Z3.i();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str12);
                            contentValues.put(str11, num5);
                            contentValues.put("current_results", bArrI3);
                            if (c1374lW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                c1374lW3.a.b().r().b("Failed to insert filter results (got -1). appId", C1410s1.z(str12));
                            }
                        }
                        return arrayList3;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    r10 = obj;
                    if (r10 != 0) {
                        r10.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e26) {
                e = e26;
                cursorQuery4 = null;
            } catch (Throwable th9) {
                th = th9;
                r10 = 0;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } else {
            map = map8;
        }
        C1374l c1374lW10 = this.b.W();
        String str110 = this.d;
        c1374lW10.i();
        c1374lW10.h();
        C0819m.f(str110);
        try {
            cursorQuery = c1374lW10.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str110}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map map18 = Collections.EMPTY_MAP;
                cursorQuery.close();
                map2 = map18;
                z2 = z;
                str2 = "data";
                str17 = "audience_id";
            } else {
                aVar8 = new S.a();
                while (true) {
                    i4 = cursorQuery.getInt(0);
                    aVar8.put(Integer.valueOf(i4), (com.google.android.gms.internal.measurement.K1) ((com.google.android.gms.internal.measurement.J1) o4.C(com.google.android.gms.internal.measurement.K1.B(), cursorQuery.getBlob(1))).s());
                    z2 = z;
                    str2 = str16;
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    z = z2;
                    str16 = str2;
                    str17 = str17;
                }
                cursorQuery.close();
                map2 = aVar8;
            }
        } catch (SQLiteException e27) {
            e = e27;
            z2 = z;
            str2 = "data";
            str17 = "audience_id";
            cursorQuery = null;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
        }
        if (!map2.isEmpty()) {
            hashSet = new HashSet(map2.keySet());
            if (z2) {
                String str22 = this.d;
                C1374l c1374lW11 = this.b.W();
                str3 = this.d;
                c1374lW11.i();
                c1374lW11.h();
                C0819m.f(str3);
                aVar2 = new S.a();
                sQLiteDatabaseP = c1374lW11.P();
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str3, str3});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) aVar2.get(numValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            aVar2.put(numValueOf, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    aVar2 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                C0819m.f(str22);
                C0819m.l(map2);
                aVar3 = new S.a();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.intValue();
                        k3 = (com.google.android.gms.internal.measurement.K1) map2.get(num);
                        list4 = (List) aVar2.get(num);
                        if (list4 != null || list4.isEmpty()) {
                            map4 = aVar2;
                            aVar3.put(num, k3);
                            aVar2 = map4;
                            hashSet = hashSet;
                            it2 = it2;
                        } else {
                            map4 = aVar2;
                            List listG = this.b.g0().G(k3.G(), list4);
                            if (listG.isEmpty()) {
                                aVar2 = map4;
                            } else {
                                com.google.android.gms.internal.measurement.J1 j1 = (com.google.android.gms.internal.measurement.J1) k3.t();
                                j1.A();
                                j1.w(listG);
                                List listG2 = this.b.g0().G(k3.I(), list4);
                                j1.C();
                                j1.y(listG2);
                                L5.b();
                                if (this.a.z().B(null, C1366j1.J0)) {
                                    ArrayList arrayList6 = new ArrayList();
                                    Iterator it8 = k3.F().iterator();
                                    while (it8.hasNext()) {
                                        C0995s1 c0995s2 = (C0995s1) it8.next();
                                        Iterator it9 = it8;
                                        if (!list4.contains(Integer.valueOf(c0995s2.w()))) {
                                            arrayList6.add(c0995s2);
                                        }
                                        it8 = it9;
                                    }
                                    j1.z();
                                    j1.v(arrayList6);
                                    ArrayList arrayList7 = new ArrayList();
                                    for (com.google.android.gms.internal.measurement.M1 m2 : k3.H()) {
                                        if (!list4.contains(Integer.valueOf(m2.x()))) {
                                            arrayList7.add(m2);
                                        }
                                    }
                                    j1.B();
                                    j1.x(arrayList7);
                                } else {
                                    for (int i9 = 0; i9 < k3.w(); i9++) {
                                        if (list4.contains(Integer.valueOf(k3.A(i9).w()))) {
                                            j1.D(i9);
                                        }
                                    }
                                    for (int i10 = 0; i10 < k3.y(); i10++) {
                                        if (list4.contains(Integer.valueOf(k3.E(i10).x()))) {
                                            j1.F(i10);
                                        }
                                    }
                                }
                                aVar3.put(num, (com.google.android.gms.internal.measurement.K1) j1.s());
                                aVar2 = map4;
                                hashSet = hashSet;
                                it2 = it2;
                            }
                        }
                    }
                }
                hashSet2 = hashSet;
                map3 = aVar3;
            } else {
                hashSet2 = hashSet;
                map3 = map2;
            }
            while (r16.hasNext()) {
                num2.intValue();
                k1 = (com.google.android.gms.internal.measurement.K1) map3.get(num2);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                aVar = new S.a();
                if (k1 != null && k1.w() != 0) {
                    while (r7.hasNext()) {
                        if (c0995s1.D()) {
                            Map map19 = map3;
                            Integer numValueOf10 = Integer.valueOf(c0995s1.w());
                            if (c0995s1.C()) {
                                lValueOf = Long.valueOf(c0995s1.x());
                            } else {
                                lValueOf = null;
                            }
                            aVar.put(numValueOf10, lValueOf);
                            map3 = map19;
                        }
                    }
                }
                Map map110 = map3;
                S.a aVar13 = new S.a();
                if (k1 != null && k1.y() != 0) {
                    it = k1.H().iterator();
                    while (it.hasNext()) {
                        m1 = (com.google.android.gms.internal.measurement.M1) it.next();
                        if (!m1.E() && m1.w() > 0) {
                            aVar13.put(Integer.valueOf(m1.x()), Long.valueOf(m1.y(m1.w() - 1)));
                            it = it;
                            k1 = k1;
                        }
                    }
                }
                k2 = k1;
                if (k2 != null) {
                    i3 = 0;
                    while (i3 < k2.z() * 64) {
                        if (o4.L(k2.I(), i3)) {
                            z3 = zB;
                            this.a.b().v().c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (o4.L(k2.G(), i3)) {
                                bitSet.set(i3);
                            }
                            i3++;
                            zB = z3;
                        } else {
                            z3 = zB;
                        }
                        aVar.remove(Integer.valueOf(i3));
                        i3++;
                        zB = z3;
                    }
                }
                boolean z11 = zB;
                com.google.android.gms.internal.measurement.K1 k18 = (com.google.android.gms.internal.measurement.K1) map2.get(num2);
                if (!zB2 && z11 && (list3 = (List) map.get(num2)) != null && this.h != null && this.g != null) {
                    Iterator it10 = list3.iterator();
                    while (it10.hasNext()) {
                        com.google.android.gms.internal.measurement.K0 k19 = (com.google.android.gms.internal.measurement.K0) it10.next();
                        int iX = k19.x();
                        Iterator it11 = it10;
                        long jLongValue = this.h.longValue() / 1000;
                        if (k19.H()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        Integer numValueOf11 = Integer.valueOf(iX);
                        if (aVar.containsKey(numValueOf11)) {
                            aVar.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        if (aVar13.containsKey(numValueOf11)) {
                            aVar13.put(numValueOf11, Long.valueOf(jLongValue));
                        }
                        it10 = it11;
                    }
                }
                this.f.put(num2, new B4(this, this.d, k18, bitSet, bitSet2, aVar, aVar13, null));
                zB = z11;
                map3 = map110;
            }
        }
        str4 = str2;
        str5 = str17;
        if (!list.isEmpty()) {
            c4 = new C4(this, null);
            aVar4 = new S.a();
            it3 = list.iterator();
            while (it3.hasNext()) {
                c1009u1 = (C1009u1) it3.next();
                c1009u1A = c4.a(this.d, c1009u1);
                if (c1009u1A != null) {
                    c1374lW = this.b.W();
                    str6 = this.d;
                    strD = c1009u1A.D();
                    rVarV = c1374lW.V(str6, c1009u1.D());
                    if (rVarV == null) {
                        c1374lW.a.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", C1410s1.z(str6), c1374lW.a.D().d(strD));
                        rVar = new r(str6, c1009u1.D(), 1L, 1L, 1L, c1009u1.z(), 0L, null, null, null, null);
                    } else {
                        rVar = new r(rVarV.a, rVarV.b, rVarV.c + 1, rVarV.d + 1, rVarV.e + 1, rVarV.f, rVarV.g, rVarV.h, rVarV.i, rVarV.j, rVarV.k);
                    }
                    this.b.W().q(rVar);
                    j = rVar.c;
                    strD2 = c1009u1A.D();
                    map5 = (Map) aVar4.get(strD2);
                    if (map5 == null) {
                        c1374lW2 = this.b.W();
                        str9 = this.d;
                        c1374lW2.i();
                        c1374lW2.h();
                        C0819m.f(str9);
                        C0819m.f(strD2);
                        aVar5 = new S.a();
                        str7 = str4;
                        str8 = str5;
                        rVar2 = rVar;
                        cursorQuery2 = c1374lW2.P().query("event_filters", new String[]{str8, str7}, "app_id=? AND event_name=?", new String[]{str9, strD2}, null, null, null);
                        if (cursorQuery2.moveToFirst()) {
                            j2 = j;
                            do {
                                com.google.android.gms.internal.measurement.K0 k110 = (com.google.android.gms.internal.measurement.K0) ((com.google.android.gms.internal.measurement.J0) o4.C(com.google.android.gms.internal.measurement.K0.y(), cursorQuery2.getBlob(1))).s();
                                numValueOf2 = Integer.valueOf(cursorQuery2.getInt(0));
                                arrayList2 = (List) aVar5.get(numValueOf2);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    aVar5.put(numValueOf2, arrayList2);
                                }
                                arrayList2.add(k110);
                            } while (cursorQuery2.moveToNext());
                            cursorQuery2.close();
                            map5 = aVar5;
                        } else {
                            j2 = j;
                            map5 = Collections.EMPTY_MAP;
                            cursorQuery2.close();
                        }
                        aVar4.put(strD2, map5);
                    } else {
                        rVar2 = rVar;
                        j2 = j;
                        str7 = str4;
                        str8 = str5;
                    }
                    while (r6.hasNext()) {
                        iIntValue = num3.intValue();
                        if (this.e.contains(num3)) {
                            this.a.b().v().b("Skipping failed audience ID", num3);
                        } else {
                            it4 = ((List) map5.get(num3)).iterator();
                            zK = true;
                            while (true) {
                                if (!it4.hasNext()) {
                                    map6 = map5;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.K0 k111 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                d4 = new D4(this, this.d, iIntValue, k111);
                                map6 = map5;
                                zK = d4.k(this.g, this.h, c1009u1A, j2, rVar2, o(iIntValue, k111.x()));
                                if (!zK) {
                                    this.e.add(num3);
                                    break;
                                }
                                n(num3).c(d4);
                                map5 = map6;
                            }
                            if (!zK) {
                                this.e.add(num3);
                            }
                            map5 = map6;
                        }
                    }
                    str4 = str7;
                    str5 = str8;
                    c4 = c4;
                    it3 = it3;
                }
            }
        }
        str10 = str4;
        str11 = str5;
        if (!list2.isEmpty()) {
            aVar6 = new S.a();
            it5 = list2.iterator();
            while (it5.hasNext()) {
                com.google.android.gms.internal.measurement.O1 o4 = (com.google.android.gms.internal.measurement.O1) it5.next();
                strB = o4.B();
                map7 = (Map) aVar6.get(strB);
                if (map7 == null) {
                    c1374lW4 = this.b.W();
                    str14 = this.d;
                    c1374lW4.i();
                    c1374lW4.h();
                    C0819m.f(str14);
                    C0819m.f(strB);
                    aVar7 = new S.a();
                    cursorQuery3 = c1374lW4.P().query("property_filters", new String[]{str11, str10}, "app_id=? AND property_name=?", new String[]{str14, strB}, null, null, null);
                    if (cursorQuery3.moveToFirst()) {
                        while (true) {
                            com.google.android.gms.internal.measurement.T0 t4 = (com.google.android.gms.internal.measurement.T0) ((com.google.android.gms.internal.measurement.S0) o4.C(com.google.android.gms.internal.measurement.T0.y(), cursorQuery3.getBlob(1))).s();
                            numValueOf5 = Integer.valueOf(cursorQuery3.getInt(0));
                            list5 = (List) aVar7.get(numValueOf5);
                            if (list5 == null) {
                                str13 = str10;
                                arrayList4 = new ArrayList();
                                aVar7.put(numValueOf5, arrayList4);
                            } else {
                                str13 = str10;
                                arrayList4 = list5;
                            }
                            arrayList4.add(t4);
                            if (!cursorQuery3.moveToNext()) {
                                break;
                                break;
                            }
                            it5 = it5;
                            str10 = str13;
                        }
                        cursorQuery3.close();
                        map7 = aVar7;
                    } else {
                        str13 = str10;
                        it5 = it5;
                        map7 = Collections.EMPTY_MAP;
                        cursorQuery3.close();
                    }
                    aVar6.put(strB, map7);
                } else {
                    str13 = str10;
                    it5 = it5;
                }
                while (r3.hasNext()) {
                    int iIntValue9 = num4.intValue();
                    if (this.e.contains(num4)) {
                        this.a.b().v().b("Skipping failed audience ID", num4);
                        break;
                        break;
                    }
                    it6 = ((List) map7.get(num4)).iterator();
                    zK2 = true;
                    while (true) {
                        if (it6.hasNext()) {
                            t0 = (com.google.android.gms.internal.measurement.T0) it6.next();
                            if (Log.isLoggable(this.a.b().C(), 2)) {
                                C1401q1 c1401q1V5 = this.a.b().v();
                                if (t0.F()) {
                                    numValueOf4 = Integer.valueOf(t0.w());
                                } else {
                                    numValueOf4 = null;
                                }
                                c1401q1V5.d("Evaluating filter. audience, filter, property", num4, numValueOf4, this.a.D().f(t0.A()));
                                this.a.b().v().b("Filter definition", this.b.g0().F(t0));
                            }
                            if (t0.F() || t0.w() > 256) {
                                C1401q1 c1401q1W5 = this.a.b().w();
                                Object objZ5 = C1410s1.z(this.d);
                                if (t0.F()) {
                                    numValueOf3 = Integer.valueOf(t0.w());
                                } else {
                                    numValueOf3 = null;
                                }
                                c1401q1W5.c("Invalid property filter ID. appId, id", objZ5, String.valueOf(numValueOf3));
                                this.e.add(num4);
                                map7 = map7;
                            } else {
                                f4 = new F4(this, this.d, iIntValue9, t0);
                                zK2 = f4.k(this.g, this.h, o4, o(iIntValue9, t0.w()));
                                if (zK2) {
                                    n(num4).c(f4);
                                    map7 = map7;
                                } else {
                                    this.e.add(num4);
                                }
                            }
                        } else {
                            map7 = map7;
                        }
                        if (!zK2) {
                            this.e.add(num4);
                        }
                        map7 = map7;
                    }
                }
                it5 = it5;
                str10 = str13;
            }
        }
        arrayList3 = new ArrayList();
        Set<Integer> setKeySet4 = this.f.keySet();
        setKeySet4.removeAll(this.e);
        while (r3.hasNext()) {
            int iIntValue10 = num5.intValue();
            B4 b11 = (B4) this.f.get(num5);
            C0819m.l(b11);
            C0982q1 c0982q1A4 = b11.a(iIntValue10);
            arrayList3.add(c0982q1A4);
            c1374lW3 = this.b.W();
            str12 = this.d;
            com.google.android.gms.internal.measurement.K1 k1Z4 = c0982q1A4.z();
            c1374lW3.i();
            c1374lW3.h();
            C0819m.f(str12);
            C0819m.l(k1Z4);
            byte[] bArrI4 = k1Z4.i();
            contentValues = new ContentValues();
            contentValues.put("app_id", str12);
            contentValues.put(str11, num5);
            contentValues.put("current_results", bArrI4);
            if (c1374lW3.P().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                c1374lW3.a.b().r().b("Failed to insert filter results (got -1). appId", C1410s1.z(str12));
            }
        }
        return arrayList3;
    }
}
