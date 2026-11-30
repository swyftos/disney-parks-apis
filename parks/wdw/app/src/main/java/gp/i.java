package gp;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.ExperienceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u0004\u0018\u00010\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "ctas", "", "Lgp/h;", "d", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;)Ljava/util/List;", "c", "Lcom/disney/wdpro/facility/model/ExperienceInfo$ScheduleList;", "schedulesList", "b", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$ScheduleList;)Ljava/util/List;", "experienceScheduleCtaList", "", "scheduleType", "a", "(Ljava/util/List;Ljava/lang/String;)Lgp/h;", "facility-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperienceScheduleCta.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperienceScheduleCta.kt\ncom/disney/wdpro/facilityui/model/ExperienceScheduleCtaKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n777#2:40\n873#2,2:41\n1586#2:43\n1661#2,3:44\n*S KotlinDebug\n*F\n+ 1 ExperienceScheduleCta.kt\ncom/disney/wdpro/facilityui/model/ExperienceScheduleCtaKt\n*L\n23#1:40\n23#1:41,2\n25#1:43\n25#1:44,3\n*E\n"})
public final class i {
    @Nullable
    public static final ExperienceScheduleCta a(@NotNull List<ExperienceScheduleCta> list, @NotNull String str) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "experienceScheduleCtaList");
        Intrinsics.checkNotNullParameter(str, "scheduleType");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ExperienceScheduleCta) next).getType(), str)) {
                return (ExperienceScheduleCta) next;
            }
        }
        next = null;
        return (ExperienceScheduleCta) next;
    }

    private static final List<ExperienceScheduleCta> b(ExperienceInfo.ScheduleList scheduleList) {
        List<ExperienceInfo.Schedule> schedules;
        if (scheduleList == null || (schedules = scheduleList.getSchedules()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList<ExperienceInfo.Schedule> arrayList = new ArrayList();
        for (Object obj : schedules) {
            ExperienceInfo.Schedule schedule = (ExperienceInfo.Schedule) obj;
            if (schedule.getType() != null && schedule.getDeeplink() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ExperienceInfo.Schedule schedule2 : arrayList) {
            String type = schedule2.getType();
            Intrinsics.checkNotNull(type);
            String deeplink = schedule2.getDeeplink();
            Intrinsics.checkNotNull(deeplink);
            DynamicAnalytics analytics = schedule2.getAnalytics();
            String action = analytics != null ? analytics.getAction() : null;
            if (action == null) {
                action = "";
            }
            DynamicAnalytics analytics2 = schedule2.getAnalytics();
            Map<String, String> data = analytics2 != null ? analytics2.getData() : null;
            if (data == null) {
                data = MapsKt.emptyMap();
            }
            arrayList2.add(new ExperienceScheduleCta(type, deeplink, action, data));
        }
        return arrayList2;
    }

    @NotNull
    public static final List<ExperienceScheduleCta> c(@Nullable ExperienceInfo.Ctas ctas) {
        return b(ctas != null ? ctas.getDetailSection() : null);
    }

    @NotNull
    public static final List<ExperienceScheduleCta> d(@Nullable ExperienceInfo.Ctas ctas) {
        return b(ctas != null ? ctas.getParkHoursSection() : null);
    }
}
