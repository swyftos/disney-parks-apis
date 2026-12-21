package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public Flow<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosFlow(final SupportSQLiteQuery query) {
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                Data dataFromByteArray;
                int i;
                int i2;
                int i3;
                int i4;
                long j;
                int i5;
                int i6;
                int i7;
                int i8;
                NetworkType networkType;
                int i9;
                boolean z;
                int i10;
                boolean z2;
                int i11;
                boolean z3;
                int i12;
                boolean z4;
                long j2;
                int i13;
                Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, query, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, "stop_reason");
                    int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                    int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                    int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                    int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                    int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i14 = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i15 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i15;
                        columnIndex11 = columnIndex11;
                    }
                    int i16 = columnIndex11;
                    int i17 = columnIndex12;
                    int i18 = -1;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = (columnIndex == i18 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == i18 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        if (columnIndex3 == i18) {
                            dataFromByteArray = null;
                        } else {
                            dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                        }
                        long j3 = columnIndex4 == i18 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j4 = columnIndex5 == i18 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j5 = columnIndex6 == i18 ? 0L : cursorQuery.getLong(columnIndex6);
                        int i19 = columnIndex7 == i18 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i18 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j6 = columnIndex9 == i18 ? 0L : cursorQuery.getLong(columnIndex9);
                        long j7 = columnIndex10 == i18 ? 0L : cursorQuery.getLong(columnIndex10);
                        int i20 = i16;
                        if (i20 == i18) {
                            i = i17;
                            i2 = 0;
                        } else {
                            i = i17;
                            i2 = cursorQuery.getInt(i20);
                        }
                        if (i == i18) {
                            i3 = i14;
                            i4 = 0;
                        } else {
                            int i21 = cursorQuery.getInt(i);
                            i3 = i14;
                            i4 = i21;
                        }
                        if (i3 == i18) {
                            i5 = columnIndex14;
                            j = 0;
                        } else {
                            j = cursorQuery.getLong(i3);
                            i5 = columnIndex14;
                        }
                        if (i5 == i18) {
                            i6 = columnIndex15;
                            i7 = 0;
                        } else {
                            int i22 = cursorQuery.getInt(i5);
                            i6 = columnIndex15;
                            i7 = i22;
                        }
                        if (i6 == i18) {
                            i8 = columnIndex16;
                            networkType = null;
                        } else {
                            NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i6));
                            i8 = columnIndex16;
                            networkType = networkTypeIntToNetworkType;
                        }
                        if (i8 == i18) {
                            i9 = columnIndex17;
                            z = false;
                        } else {
                            boolean z5 = cursorQuery.getInt(i8) != 0;
                            i9 = columnIndex17;
                            z = z5;
                        }
                        if (i9 == i18) {
                            i10 = columnIndex18;
                            z2 = false;
                        } else {
                            boolean z6 = cursorQuery.getInt(i9) != 0;
                            i10 = columnIndex18;
                            z2 = z6;
                        }
                        if (i10 == i18) {
                            i11 = columnIndex19;
                            z3 = false;
                        } else {
                            boolean z7 = cursorQuery.getInt(i10) != 0;
                            i11 = columnIndex19;
                            z3 = z7;
                        }
                        if (i11 == i18) {
                            i12 = columnIndex20;
                            z4 = false;
                        } else {
                            boolean z8 = cursorQuery.getInt(i11) != 0;
                            i12 = columnIndex20;
                            z4 = z8;
                        }
                        if (i12 == i18) {
                            i13 = columnIndex21;
                            j2 = 0;
                        } else {
                            j2 = cursorQuery.getLong(i12);
                            i13 = columnIndex21;
                        }
                        int i23 = columnIndex22;
                        int i24 = i13;
                        long j8 = i13 != i18 ? cursorQuery.getLong(i13) : 0L;
                        if (i23 == i18) {
                            setByteArrayToSetOfTriggers = null;
                        } else {
                            setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i23) ? null : cursorQuery.getBlob(i23));
                        }
                        Constraints constraints = new Constraints(networkType, z, z2, z3, z4, j2, j8, setByteArrayToSetOfTriggers);
                        ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        HashMap map3 = map;
                        ArrayList arrayList3 = (ArrayList) map2.get(cursorQuery.getString(columnIndex));
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j3, j4, j5, constraints, i19, backoffPolicyIntToBackoffPolicy, j6, j7, i2, i4, j, i7, arrayList2, arrayList3));
                        columnIndex22 = i23;
                        columnIndex2 = columnIndex2;
                        i17 = i;
                        i14 = i3;
                        columnIndex14 = i5;
                        columnIndex15 = i6;
                        columnIndex16 = i8;
                        columnIndex17 = i9;
                        columnIndex18 = i10;
                        columnIndex19 = i11;
                        columnIndex20 = i12;
                        columnIndex21 = i24;
                        i16 = i20;
                        map = map3;
                        i18 = -1;
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(final HashMap<String, ArrayList<String>> _map) {
        int i;
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            HashMap<String, ArrayList<String>> map = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            Iterator<String> it = setKeySet.iterator();
            loop0: while (true) {
                i = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String next = it.next();
                    map.put(next, _map.get(next));
                    i++;
                } while (i != 999);
                __fetchRelationshipWorkTagAsjavaLangString(map);
                map = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(map);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i2 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i2);
            } else {
                roomSQLiteQueryAcquire.bindString(i2, str);
            }
            i2++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<String> arrayList = _map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(final HashMap<String, ArrayList<Data>> _map) {
        int i;
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            HashMap<String, ArrayList<Data>> map = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            Iterator<String> it = setKeySet.iterator();
            loop0: while (true) {
                i = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String next = it.next();
                    map.put(next, _map.get(next));
                    i++;
                } while (i != 999);
                __fetchRelationshipWorkProgressAsandroidxWorkData(map);
                map = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(map);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i2 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i2);
            } else {
                roomSQLiteQueryAcquire.bindString(i2, str);
            }
            i2++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<Data> arrayList = _map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(cursorQuery.isNull(0) ? null : cursorQuery.getBlob(0)));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }
}
