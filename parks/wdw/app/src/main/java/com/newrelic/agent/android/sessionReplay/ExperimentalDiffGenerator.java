package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¨\u0006\f"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/ExperimentalDiffGenerator;", "", "()V", "findAddedAndRemovedItems", "Lcom/newrelic/agent/android/sessionReplay/ExperimentalDiffGenerator$DiffResult;", "oldItems", "", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "newItems", "generateDiff", "Lcom/newrelic/agent/android/sessionReplay/IncrementalDiffGenerator$Operation;", "DiffResult", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class ExperimentalDiffGenerator {
    public static final int $stable = 0;

    @NotNull
    public static final ExperimentalDiffGenerator INSTANCE = new ExperimentalDiffGenerator();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/ExperimentalDiffGenerator$DiffResult;", "", "addedItems", "", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "removedItems", "updatedItems", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAddedItems", "()Ljava/util/List;", "getRemovedItems", "getUpdatedItems", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final /* data */ class DiffResult {
        public static final int $stable = 8;

        @NotNull
        private final List<SessionReplayViewThingyInterface> addedItems;

        @NotNull
        private final List<SessionReplayViewThingyInterface> removedItems;

        @NotNull
        private final List<SessionReplayViewThingyInterface> updatedItems;

        /* JADX WARN: Multi-variable type inference failed */
        public DiffResult(@NotNull List<? extends SessionReplayViewThingyInterface> list, @NotNull List<? extends SessionReplayViewThingyInterface> list2, @NotNull List<? extends SessionReplayViewThingyInterface> list3) {
            Intrinsics.checkNotNullParameter(list, "addedItems");
            Intrinsics.checkNotNullParameter(list2, "removedItems");
            Intrinsics.checkNotNullParameter(list3, "updatedItems");
            this.addedItems = list;
            this.removedItems = list2;
            this.updatedItems = list3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DiffResult copy$default(DiffResult diffResult, List list, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = diffResult.addedItems;
            }
            if ((i & 2) != 0) {
                list2 = diffResult.removedItems;
            }
            if ((i & 4) != 0) {
                list3 = diffResult.updatedItems;
            }
            return diffResult.copy(list, list2, list3);
        }

        @NotNull
        public final List<SessionReplayViewThingyInterface> component1() {
            return this.addedItems;
        }

        @NotNull
        public final List<SessionReplayViewThingyInterface> component2() {
            return this.removedItems;
        }

        @NotNull
        public final List<SessionReplayViewThingyInterface> component3() {
            return this.updatedItems;
        }

        @NotNull
        public final DiffResult copy(@NotNull List<? extends SessionReplayViewThingyInterface> addedItems, @NotNull List<? extends SessionReplayViewThingyInterface> removedItems, @NotNull List<? extends SessionReplayViewThingyInterface> updatedItems) {
            Intrinsics.checkNotNullParameter(addedItems, "addedItems");
            Intrinsics.checkNotNullParameter(removedItems, "removedItems");
            Intrinsics.checkNotNullParameter(updatedItems, "updatedItems");
            return new DiffResult(addedItems, removedItems, updatedItems);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiffResult)) {
                return false;
            }
            DiffResult diffResult = (DiffResult) other;
            return Intrinsics.areEqual(this.addedItems, diffResult.addedItems) && Intrinsics.areEqual(this.removedItems, diffResult.removedItems) && Intrinsics.areEqual(this.updatedItems, diffResult.updatedItems);
        }

        @NotNull
        public final List<SessionReplayViewThingyInterface> getAddedItems() {
            return this.addedItems;
        }

        @NotNull
        public final List<SessionReplayViewThingyInterface> getRemovedItems() {
            return this.removedItems;
        }

        @NotNull
        public final List<SessionReplayViewThingyInterface> getUpdatedItems() {
            return this.updatedItems;
        }

        public int hashCode() {
            return (((this.addedItems.hashCode() * 31) + this.removedItems.hashCode()) * 31) + this.updatedItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiffResult(addedItems=" + this.addedItems + ", removedItems=" + this.removedItems + ", updatedItems=" + this.updatedItems + ')';
        }
    }

    private ExperimentalDiffGenerator() {
    }

    @JvmStatic
    @NotNull
    public static final DiffResult findAddedAndRemovedItems(@NotNull List<? extends SessionReplayViewThingyInterface> oldItems, @NotNull List<? extends SessionReplayViewThingyInterface> newItems) {
        SessionReplayViewThingyInterface sessionReplayViewThingyInterface;
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        List<? extends SessionReplayViewThingyInterface> list = oldItems;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((SessionReplayViewThingyInterface) obj).getViewId()), obj);
        }
        List<? extends SessionReplayViewThingyInterface> list2 = newItems;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj2 : list2) {
            linkedHashMap2.put(Integer.valueOf(((SessionReplayViewThingyInterface) obj2).getViewId()), obj2);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((SessionReplayViewThingyInterface) it.next()).getViewId()));
        }
        HashSet hashSet = new HashSet(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((SessionReplayViewThingyInterface) it2.next()).getViewId()));
        }
        HashSet hashSet2 = new HashSet(arrayList2);
        Set setMinus = SetsKt.minus(hashSet2, hashSet);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (setMinus.contains(Integer.valueOf(((SessionReplayViewThingyInterface) obj3).getViewId()))) {
                arrayList3.add(obj3);
            }
        }
        Set setMinus2 = SetsKt.minus(hashSet, hashSet2);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            if (setMinus2.contains(Integer.valueOf(((SessionReplayViewThingyInterface) obj4).getViewId()))) {
                arrayList4.add(obj4);
            }
        }
        Set<Integer> setIntersect = CollectionsKt.intersect(hashSet, hashSet2);
        ArrayList arrayList5 = new ArrayList();
        for (Integer num : setIntersect) {
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 = (SessionReplayViewThingyInterface) linkedHashMap.get(num);
            if (sessionReplayViewThingyInterface2 != null && (sessionReplayViewThingyInterface = (SessionReplayViewThingyInterface) linkedHashMap2.get(num)) != null && sessionReplayViewThingyInterface2.hasChanged(sessionReplayViewThingyInterface)) {
                arrayList5.add(sessionReplayViewThingyInterface);
            }
        }
        return new DiffResult(arrayList3, arrayList4, arrayList5);
    }

    @JvmStatic
    @NotNull
    public static final List<IncrementalDiffGenerator.Operation> generateDiff(@NotNull List<? extends SessionReplayViewThingyInterface> oldItems, @NotNull List<? extends SessionReplayViewThingyInterface> newItems) {
        Object next;
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        DiffResult diffResultFindAddedAndRemovedItems = findAddedAndRemovedItems(oldItems, newItems);
        ArrayList arrayList = new ArrayList();
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface : diffResultFindAddedAndRemovedItems.getAddedItems()) {
            IncrementalDiffGenerator.Operation operationAdd = IncrementalDiffGenerator.Operation.add(new IncrementalDiffGenerator.Operation.AddChange(sessionReplayViewThingyInterface.getParentViewId(), Integer.valueOf(sessionReplayViewThingyInterface.getViewId()), sessionReplayViewThingyInterface));
            Intrinsics.checkNotNullExpressionValue(operationAdd, "add(addChange)");
            arrayList.add(operationAdd);
        }
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 : diffResultFindAddedAndRemovedItems.getRemovedItems()) {
            IncrementalDiffGenerator.Operation operationRemove = IncrementalDiffGenerator.Operation.remove(new IncrementalDiffGenerator.Operation.RemoveChange(sessionReplayViewThingyInterface2.getParentViewId(), sessionReplayViewThingyInterface2.getViewId()));
            Intrinsics.checkNotNullExpressionValue(operationRemove, "remove(removeChange)");
            arrayList.add(operationRemove);
        }
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface3 : diffResultFindAddedAndRemovedItems.getUpdatedItems()) {
            Iterator<T> it = oldItems.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((SessionReplayViewThingyInterface) next).getViewId() != sessionReplayViewThingyInterface3.getViewId());
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface4 = (SessionReplayViewThingyInterface) next;
            if (sessionReplayViewThingyInterface4 != null) {
                IncrementalDiffGenerator.Operation operationUpdate = IncrementalDiffGenerator.Operation.update(new IncrementalDiffGenerator.Operation.UpdateChange(sessionReplayViewThingyInterface4, sessionReplayViewThingyInterface3));
                Intrinsics.checkNotNullExpressionValue(operationUpdate, "update(updateChange)");
                arrayList.add(operationUpdate);
            }
        }
        return arrayList;
    }
}
