package com.disney.wdpro.photopassdownloads.models;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import com.disney.wdpro.photopassdownloads.data.db.models.StateCount;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ModelExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\f\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"toProgressState", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "", "Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "retried", "", "toSnackBarState", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/DownloadSession;", "photopass-downloads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelExt.kt\ncom/disney/wdpro/photopassdownloads/models/ModelExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1#2:42\n1208#3,2:43\n1236#3,4:45\n*S KotlinDebug\n*F\n+ 1 ModelExt.kt\ncom/disney/wdpro/photopassdownloads/models/ModelExtKt\n*L\n14#1:43,2\n14#1:45,4\n*E\n"})
public final class ModelExtKt {
    public static final ProgressState toProgressState(List<StateCount> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return ProgressState.Idle.INSTANCE;
        }
        List<StateCount> list2 = list;
        Iterator<T> it = list2.iterator();
        int count = 0;
        while (it.hasNext()) {
            count += ((StateCount) it.next()).getCount();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(((StateCount) obj).getState(), obj);
        }
        StateCount stateCount = (StateCount) linkedHashMap.get(DownloadState.PENDING);
        int count2 = stateCount != null ? stateCount.getCount() : 0;
        StateCount stateCount2 = (StateCount) linkedHashMap.get(DownloadState.IN_PROGRESS);
        int count3 = stateCount2 != null ? stateCount2.getCount() : 0;
        StateCount stateCount3 = (StateCount) linkedHashMap.get(DownloadState.COMPLETED);
        int count4 = stateCount3 != null ? stateCount3.getCount() : 0;
        StateCount stateCount4 = (StateCount) linkedHashMap.get(DownloadState.FAILED);
        int count5 = stateCount4 != null ? stateCount4.getCount() : 0;
        if (count3 > 0 || count2 > 0) {
            return new ProgressState.InProgress(count4, count, z);
        }
        if (count4 == count && count > 0) {
            return new ProgressState.AllCompleted(count4);
        }
        if (count5 != count && count5 > 0) {
            return new ProgressState.PartialFailed(count5, count);
        }
        if (count5 == count) {
            return new ProgressState.AllFailed(count5, count);
        }
        return ProgressState.Idle.INSTANCE;
    }

    public static final SnackBarState toSnackBarState(DownloadSession downloadSession) {
        if (downloadSession == null || downloadSession.getNotificationDisplayed()) {
            return SnackBarState.None.INSTANCE;
        }
        if (downloadSession.getState() == OverallState.ALL_COMPLETED) {
            return SnackBarState.Success.INSTANCE;
        }
        if (downloadSession.getState() == OverallState.PARTIAL_FAILED) {
            return SnackBarState.PartialFailure.INSTANCE;
        }
        if (downloadSession.getState() != OverallState.ALL_FAILED && downloadSession.getState() != OverallState.LOW_STORAGE) {
            return SnackBarState.None.INSTANCE;
        }
        return SnackBarState.AllFailure.INSTANCE;
    }
}
