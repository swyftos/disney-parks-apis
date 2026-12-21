package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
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
import com.amplitude.android.migration.DatabaseConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) {
        Data dataFromByteArray;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, supportSQLiteQuery, true, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, DatabaseConstants.ID_FIELD);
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
            int i = columnIndex13;
            HashMap map2 = new HashMap();
            while (cursorQuery.moveToNext()) {
                int i2 = columnIndex12;
                String string = cursorQuery.getString(columnIndex);
                if (((ArrayList) map.get(string)) == null) {
                    map.put(string, new ArrayList());
                }
                String string2 = cursorQuery.getString(columnIndex);
                if (((ArrayList) map2.get(string2)) == null) {
                    map2.put(string2, new ArrayList());
                }
                columnIndex12 = i2;
                columnIndex11 = columnIndex11;
            }
            int i3 = columnIndex11;
            int i4 = columnIndex12;
            int i5 = -1;
            cursorQuery.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(map);
            __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                String string3 = (columnIndex == i5 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                WorkInfo.State stateIntToState = columnIndex2 == i5 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                if (columnIndex3 == i5) {
                    dataFromByteArray = null;
                } else {
                    dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                }
                long j = columnIndex4 == i5 ? 0L : cursorQuery.getLong(columnIndex4);
                long j2 = columnIndex5 == i5 ? 0L : cursorQuery.getLong(columnIndex5);
                long j3 = columnIndex6 == i5 ? 0L : cursorQuery.getLong(columnIndex6);
                int i6 = columnIndex7 == i5 ? 0 : cursorQuery.getInt(columnIndex7);
                BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i5 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                long j4 = columnIndex9 == i5 ? 0L : cursorQuery.getLong(columnIndex9);
                long j5 = columnIndex10 == i5 ? 0L : cursorQuery.getLong(columnIndex10);
                int i7 = i3 == i5 ? 0 : cursorQuery.getInt(i3);
                int i8 = i4;
                int i9 = columnIndex2;
                int i10 = i8 == i5 ? 0 : cursorQuery.getInt(i8);
                int i11 = i;
                long j6 = i11 == i5 ? 0L : cursorQuery.getLong(i11);
                int i12 = columnIndex14;
                int i13 = i12 == i5 ? 0 : cursorQuery.getInt(i12);
                int i14 = columnIndex15;
                NetworkType networkTypeIntToNetworkType = i14 == i5 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i14));
                int i15 = columnIndex16;
                if (i15 == i5) {
                    z = false;
                } else {
                    z = cursorQuery.getInt(i15) != 0;
                }
                int i16 = columnIndex17;
                if (i16 == i5) {
                    z2 = false;
                } else {
                    z2 = cursorQuery.getInt(i16) != 0;
                }
                int i17 = columnIndex18;
                if (i17 == i5) {
                    z3 = false;
                } else {
                    z3 = cursorQuery.getInt(i17) != 0;
                }
                int i18 = columnIndex19;
                if (i18 == i5) {
                    z4 = false;
                } else {
                    z4 = cursorQuery.getInt(i18) != 0;
                }
                int i19 = columnIndex20;
                long j7 = i19 == i5 ? 0L : cursorQuery.getLong(i19);
                int i20 = columnIndex21;
                long j8 = i20 != i5 ? cursorQuery.getLong(i20) : 0L;
                int i21 = columnIndex22;
                if (i21 == i5) {
                    setByteArrayToSetOfTriggers = null;
                } else {
                    setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i21) ? null : cursorQuery.getBlob(i21));
                }
                Constraints constraints = new Constraints(networkTypeIntToNetworkType, z, z2, z3, z4, j7, j8, setByteArrayToSetOfTriggers);
                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(columnIndex));
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j, j2, j3, constraints, i6, backoffPolicyIntToBackoffPolicy, j4, j5, i7, i10, j6, i13, arrayList3, arrayList4));
                i3 = i3;
                i5 = -1;
                i = i11;
                columnIndex14 = i12;
                columnIndex15 = i14;
                columnIndex16 = i15;
                columnIndex17 = i16;
                columnIndex18 = i17;
                columnIndex19 = i18;
                columnIndex20 = i19;
                columnIndex21 = i20;
                columnIndex22 = i21;
                columnIndex2 = i9;
                i4 = i8;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List call() {
                Data dataFromByteArray;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, DatabaseConstants.ID_FIELD);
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
                    int i = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i2 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i2;
                        columnIndex11 = columnIndex11;
                    }
                    int i3 = columnIndex11;
                    int i4 = columnIndex12;
                    int i5 = -1;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = (columnIndex == i5 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == i5 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        if (columnIndex3 == i5) {
                            dataFromByteArray = null;
                        } else {
                            dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                        }
                        long j = columnIndex4 == i5 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j2 = columnIndex5 == i5 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j3 = columnIndex6 == i5 ? 0L : cursorQuery.getLong(columnIndex6);
                        int i6 = columnIndex7 == i5 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i5 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j4 = columnIndex9 == i5 ? 0L : cursorQuery.getLong(columnIndex9);
                        long j5 = columnIndex10 == i5 ? 0L : cursorQuery.getLong(columnIndex10);
                        int i7 = i3 == i5 ? 0 : cursorQuery.getInt(i3);
                        int i8 = i4;
                        int i9 = columnIndex2;
                        int i10 = i8 == i5 ? 0 : cursorQuery.getInt(i8);
                        int i11 = i;
                        long j6 = i11 == i5 ? 0L : cursorQuery.getLong(i11);
                        int i12 = columnIndex14;
                        int i13 = i12 == i5 ? 0 : cursorQuery.getInt(i12);
                        int i14 = columnIndex15;
                        NetworkType networkTypeIntToNetworkType = i14 == i5 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i14));
                        int i15 = columnIndex16;
                        if (i15 == i5) {
                            z = false;
                        } else {
                            z = cursorQuery.getInt(i15) != 0;
                        }
                        int i16 = columnIndex17;
                        if (i16 == i5) {
                            z2 = false;
                        } else {
                            z2 = cursorQuery.getInt(i16) != 0;
                        }
                        int i17 = columnIndex18;
                        if (i17 == i5) {
                            z3 = false;
                        } else {
                            z3 = cursorQuery.getInt(i17) != 0;
                        }
                        int i18 = columnIndex19;
                        if (i18 == i5) {
                            z4 = false;
                        } else {
                            z4 = cursorQuery.getInt(i18) != 0;
                        }
                        int i19 = columnIndex20;
                        long j7 = i19 == i5 ? 0L : cursorQuery.getLong(i19);
                        int i20 = columnIndex21;
                        long j8 = i20 != i5 ? cursorQuery.getLong(i20) : 0L;
                        int i21 = columnIndex22;
                        if (i21 == i5) {
                            setByteArrayToSetOfTriggers = null;
                        } else {
                            setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i21) ? null : cursorQuery.getBlob(i21));
                        }
                        Constraints constraints = new Constraints(networkTypeIntToNetworkType, z, z2, z3, z4, j7, j8, setByteArrayToSetOfTriggers);
                        ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(columnIndex));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j, j2, j3, constraints, i6, backoffPolicyIntToBackoffPolicy, j4, j5, i7, i10, j6, i13, arrayList3, arrayList4));
                        i3 = i3;
                        i5 = -1;
                        columnIndex22 = i21;
                        columnIndex2 = i9;
                        i4 = i8;
                        i = i11;
                        columnIndex14 = i12;
                        columnIndex15 = i14;
                        columnIndex16 = i15;
                        columnIndex17 = i16;
                        columnIndex18 = i17;
                        columnIndex19 = i18;
                        columnIndex20 = i19;
                        columnIndex21 = i20;
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }
        });
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public Flow<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosFlow(final SupportSQLiteQuery supportSQLiteQuery) {
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new Callable() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            @Override // java.util.concurrent.Callable
            public List call() {
                Data dataFromByteArray;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, DatabaseConstants.ID_FIELD);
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
                    int i = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i2 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (((ArrayList) map.get(string)) == null) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (((ArrayList) map2.get(string2)) == null) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i2;
                        columnIndex11 = columnIndex11;
                    }
                    int i3 = columnIndex11;
                    int i4 = columnIndex12;
                    int i5 = -1;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = (columnIndex == i5 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == i5 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        if (columnIndex3 == i5) {
                            dataFromByteArray = null;
                        } else {
                            dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                        }
                        long j = columnIndex4 == i5 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j2 = columnIndex5 == i5 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j3 = columnIndex6 == i5 ? 0L : cursorQuery.getLong(columnIndex6);
                        int i6 = columnIndex7 == i5 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i5 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j4 = columnIndex9 == i5 ? 0L : cursorQuery.getLong(columnIndex9);
                        long j5 = columnIndex10 == i5 ? 0L : cursorQuery.getLong(columnIndex10);
                        int i7 = i3 == i5 ? 0 : cursorQuery.getInt(i3);
                        int i8 = i4;
                        int i9 = columnIndex2;
                        int i10 = i8 == i5 ? 0 : cursorQuery.getInt(i8);
                        int i11 = i;
                        long j6 = i11 == i5 ? 0L : cursorQuery.getLong(i11);
                        int i12 = columnIndex14;
                        int i13 = i12 == i5 ? 0 : cursorQuery.getInt(i12);
                        int i14 = columnIndex15;
                        NetworkType networkTypeIntToNetworkType = i14 == i5 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i14));
                        int i15 = columnIndex16;
                        if (i15 == i5) {
                            z = false;
                        } else {
                            z = cursorQuery.getInt(i15) != 0;
                        }
                        int i16 = columnIndex17;
                        if (i16 == i5) {
                            z2 = false;
                        } else {
                            z2 = cursorQuery.getInt(i16) != 0;
                        }
                        int i17 = columnIndex18;
                        if (i17 == i5) {
                            z3 = false;
                        } else {
                            z3 = cursorQuery.getInt(i17) != 0;
                        }
                        int i18 = columnIndex19;
                        if (i18 == i5) {
                            z4 = false;
                        } else {
                            z4 = cursorQuery.getInt(i18) != 0;
                        }
                        int i19 = columnIndex20;
                        long j7 = i19 == i5 ? 0L : cursorQuery.getLong(i19);
                        int i20 = columnIndex21;
                        long j8 = i20 != i5 ? cursorQuery.getLong(i20) : 0L;
                        int i21 = columnIndex22;
                        if (i21 == i5) {
                            setByteArrayToSetOfTriggers = null;
                        } else {
                            setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i21) ? null : cursorQuery.getBlob(i21));
                        }
                        Constraints constraints = new Constraints(networkTypeIntToNetworkType, z, z2, z3, z4, j7, j8, setByteArrayToSetOfTriggers);
                        ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(columnIndex));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j, j2, j3, constraints, i6, backoffPolicyIntToBackoffPolicy, j4, j5, i7, i10, j6, i13, arrayList3, arrayList4));
                        i3 = i3;
                        i5 = -1;
                        columnIndex22 = i21;
                        columnIndex2 = i9;
                        i4 = i8;
                        i = i11;
                        columnIndex14 = i12;
                        columnIndex15 = i14;
                        columnIndex16 = i15;
                        columnIndex17 = i16;
                        columnIndex18 = i17;
                        columnIndex19 = i18;
                        columnIndex20 = i19;
                        columnIndex21 = i20;
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(HashMap map) {
        int i;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap map2 = new HashMap(999);
            Iterator it = setKeySet.iterator();
            loop0: while (true) {
                i = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str = (String) it.next();
                    map2.put(str, (ArrayList) map.get(str));
                    i++;
                } while (i != 999);
                __fetchRelationshipWorkTagAsjavaLangString(map2);
                map2 = new HashMap(999);
            }
            if (i > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(map2);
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
        for (String str2 : setKeySet) {
            if (str2 == null) {
                roomSQLiteQueryAcquire.bindNull(i2);
            } else {
                roomSQLiteQueryAcquire.bindString(i2, str2);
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
                ArrayList arrayList = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(HashMap map) {
        int i;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap map2 = new HashMap(999);
            Iterator it = setKeySet.iterator();
            loop0: while (true) {
                i = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str = (String) it.next();
                    map2.put(str, (ArrayList) map.get(str));
                    i++;
                } while (i != 999);
                __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                map2 = new HashMap(999);
            }
            if (i > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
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
        for (String str2 : setKeySet) {
            if (str2 == null) {
                roomSQLiteQueryAcquire.bindNull(i2);
            } else {
                roomSQLiteQueryAcquire.bindString(i2, str2);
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
                ArrayList arrayList = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(cursorQuery.isNull(0) ? null : cursorQuery.getBlob(0)));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }
}
