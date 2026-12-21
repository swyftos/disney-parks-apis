package com.disney.wdpro.photopassdownloads.data.db.models;

import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OverallState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"toOverallState", "Lcom/disney/wdpro/photopassdownloads/data/db/models/OverallState;", "", "Lcom/disney/wdpro/photopassdownloads/data/db/models/StateCount;", "photopass-downloads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverallState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverallState.kt\ncom/disney/wdpro/photopassdownloads/data/db/models/OverallStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n1#2:26\n295#3,2:27\n295#3,2:29\n*S KotlinDebug\n*F\n+ 1 OverallState.kt\ncom/disney/wdpro/photopassdownloads/data/db/models/OverallStateKt\n*L\n17#1:27,2\n18#1:29,2\n*E\n"})
public final class OverallStateKt {
    public static final OverallState toOverallState(List<StateCount> list) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<StateCount> list2 = list;
        Iterator<T> it = list2.iterator();
        int count = 0;
        while (it.hasNext()) {
            count += ((StateCount) it.next()).getCount();
        }
        Iterator<T> it2 = list2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((StateCount) next).getState() != DownloadState.COMPLETED);
        StateCount stateCount = (StateCount) next;
        int count2 = stateCount != null ? stateCount.getCount() : 0;
        Iterator<T> it3 = list2.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((StateCount) next2).getState() != DownloadState.FAILED);
        StateCount stateCount2 = (StateCount) next2;
        int count3 = stateCount2 != null ? stateCount2.getCount() : 0;
        if (count == count2 && count > 0) {
            return OverallState.ALL_COMPLETED;
        }
        if (count == count3 && count > 0) {
            return OverallState.ALL_FAILED;
        }
        if (count3 > 0) {
            return OverallState.PARTIAL_FAILED;
        }
        return null;
    }
}
