package jo;

import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: jo.y, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\r2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljo/y;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/facility/model/MealPeriod;", "mealPeriods", "<init>", "(Ljava/util/List;)V", "", "getViewType", "()I", "", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "scheduleTypes", "", "", "a", "([Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;)Ljava/util/Map;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getMealPeriods", "()Ljava/util/List;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMealPeriodsItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MealPeriodsItem.kt\ncom/disney/wdpro/facilityui/fragments/detail/models/MealPeriodsItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n777#2:41\n873#2,2:42\n*S KotlinDebug\n*F\n+ 1 MealPeriodsItem.kt\ncom/disney/wdpro/facilityui/fragments/detail/models/MealPeriodsItem\n*L\n18#1:41\n18#1:42,2\n*E\n"})
public final /* data */ class MealPeriodsItem implements com.disney.wdpro.commons.adapter.g {

    @NotNull
    private final List<MealPeriod> mealPeriods;

    public MealPeriodsItem(@NotNull List<MealPeriod> list) {
        Intrinsics.checkNotNullParameter(list, "mealPeriods");
        this.mealPeriods = list;
    }

    @NotNull
    public final Map<String, List<MealPeriod>> a(@NotNull Schedule.ScheduleType... scheduleTypes) {
        Intrinsics.checkNotNullParameter(scheduleTypes, "scheduleTypes");
        List<MealPeriod> list = this.mealPeriods;
        ArrayList<MealPeriod> arrayList = new ArrayList();
        for (Object obj : list) {
            MealPeriod mealPeriod = (MealPeriod) obj;
            for (Schedule.ScheduleType scheduleType : scheduleTypes) {
                if (Intrinsics.areEqual(scheduleType.getType(), mealPeriod.getScheduleType())) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        LinkedHashMap linkedHashMapX = q1.x();
        for (MealPeriod mealPeriod2 : arrayList) {
            String id = mealPeriod2.getId();
            if (linkedHashMapX.containsKey(id)) {
                List list2 = (List) linkedHashMapX.get(id);
                if (list2 != null) {
                    list2.add(mealPeriod2);
                }
            } else {
                ArrayList arrayListI = n1.i();
                arrayListI.add(mealPeriod2);
                Intrinsics.checkNotNull(linkedHashMapX);
                linkedHashMapX.put(id, arrayListI);
            }
        }
        Intrinsics.checkNotNull(linkedHashMapX);
        return linkedHashMapX;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MealPeriodsItem) && Intrinsics.areEqual(this.mealPeriods, ((MealPeriodsItem) other).mealPeriods);
    }

    public int getViewType() {
        return 25029;
    }

    public int hashCode() {
        return this.mealPeriods.hashCode();
    }

    @NotNull
    public String toString() {
        return "MealPeriodsItem(mealPeriods=" + this.mealPeriods + ")";
    }
}
