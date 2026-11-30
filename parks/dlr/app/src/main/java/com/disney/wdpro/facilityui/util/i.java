package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import jo.PerformancesItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.ExperienceScheduleCta;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J[\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u008b\u0001\u0010&\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\u0010 \u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\"\u001a\u0004\u0018\u00010\r2\b\u0010#\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/facilityui/util/i;", "", "Lao/a;", "extraMagicHoursAnalytics", "Lyn/i;", "experienceRepository", "<init>", "(Lao/a;Lyn/i;)V", "Lcom/disney/wdpro/support/accessibility/d;", "extendedContentDescription", "Landroid/widget/TextView;", "hoursLabel", "hoursValue", "", "hours", "hoursContentDescription", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "Lcom/disney/wdpro/facilityui/adapters/i;", "scheduleViewHolder", "", "sectionContentDescription", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "scheduleType", "", "b", "(Lcom/disney/wdpro/support/accessibility/d;Landroid/widget/TextView;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/commons/adapter/g;Lcom/disney/wdpro/facilityui/adapters/i;ILcom/disney/wdpro/facility/model/Schedule$ScheduleType;)V", "extendedTitle", "magicHours", "magicHoursContentDescription", "specialHours", "specialHoursContentDescription", "magicMorningHours", "magicMorningContentDescription", "earlyEntryHours", "earlyEntryHoursContentDescription", "extendedEvening", "extendedEveningContentDescription", "e", "(Lcom/disney/wdpro/facilityui/adapters/i;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/commons/adapter/g;Ljava/lang/String;Ljava/lang/String;)V", "Lao/a;", "", "Lro/h;", "parkHourScheduleCtaList", "Ljava/util/List;", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "d", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {

    @NotNull
    private final ao.a extraMagicHoursAnalytics;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final List<ExperienceScheduleCta> parkHourScheduleCtaList;

    @Inject
    public i(@NotNull ao.a aVar, @NotNull yn.i iVar) {
        Intrinsics.checkNotNullParameter(aVar, "extraMagicHoursAnalytics");
        Intrinsics.checkNotNullParameter(iVar, "experienceRepository");
        this.extraMagicHoursAnalytics = aVar;
        this.parkHourScheduleCtaList = ro.i.c(iVar.b());
    }

    private final void b(com.disney.wdpro.support.accessibility.d extendedContentDescription, TextView hoursLabel, TextView hoursValue, String hours, String hoursContentDescription, final com.disney.wdpro.commons.adapter.g recyclerViewType, com.disney.wdpro.facilityui.adapters.i scheduleViewHolder, int sectionContentDescription, Schedule.ScheduleType scheduleType) {
        Context context = hoursLabel.getContext();
        com.disney.wdpro.commons.utils.l lVarD = d();
        String string = context.getString(sectionContentDescription);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        extendedContentDescription.m(lVarD.c(string));
        hoursValue.setText(hours);
        com.disney.wdpro.commons.utils.l lVarD2 = d();
        String string2 = context.getString(n2.finder_detail_extra_magic_hour_content_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        com.disney.wdpro.support.util.b.g(hoursLabel, lVarD2.c(string2));
        extendedContentDescription.m(hoursContentDescription);
        final com.disney.wdpro.support.recyclerview.e eVarD = com.disney.wdpro.support.recyclerview.h.d(scheduleViewHolder);
        List<ExperienceScheduleCta> list = this.parkHourScheduleCtaList;
        String type = scheduleType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final ExperienceScheduleCta experienceScheduleCtaA = ro.i.a(list, type);
        if (experienceScheduleCtaA != null) {
            hoursLabel.setTextAppearance(o2.TWDCFont_Heavy_H3_B);
            hoursLabel.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.util.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.c(eVarD, experienceScheduleCtaA, recyclerViewType, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(com.disney.wdpro.support.recyclerview.e eVar, ExperienceScheduleCta experienceScheduleCta, com.disney.wdpro.commons.adapter.g gVar, i iVar, View view) {
        eVar.onItemClicked(new DeepLinkNavigationEntry.b(experienceScheduleCta.getDeepLink()).k(), gVar);
        if (gVar instanceof PerformancesItem) {
            iVar.extraMagicHoursAnalytics.c((PerformancesItem) gVar);
        } else if (gVar instanceof jo.t) {
            iVar.extraMagicHoursAnalytics.b((jo.t) gVar);
        }
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l d() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void e(@NotNull com.disney.wdpro.facilityui.adapters.i scheduleViewHolder, int extendedTitle, @Nullable String magicHours, @Nullable String magicHoursContentDescription, @Nullable String specialHours, @Nullable String specialHoursContentDescription, @Nullable String magicMorningHours, @Nullable String magicMorningContentDescription, @Nullable String earlyEntryHours, @Nullable String earlyEntryHoursContentDescription, @NotNull com.disney.wdpro.commons.adapter.g recyclerViewType, @Nullable String extendedEvening, @Nullable String extendedEveningContentDescription) {
        boolean z;
        Intrinsics.checkNotNullParameter(scheduleViewHolder, "scheduleViewHolder");
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        Context context = ((RecyclerView.g0) scheduleViewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        com.disney.wdpro.commons.utils.l lVarD = d();
        String string = context.getResources().getString(extendedTitle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dVar.m(lVarD.c(string));
        boolean z2 = true;
        if (TextUtils.isEmpty(magicMorningHours)) {
            scheduleViewHolder.g(false);
            z = false;
        } else {
            TextView textView = scheduleViewHolder.magicMorningLabel;
            TextView textView2 = scheduleViewHolder.magicMorningValue;
            Intrinsics.checkNotNull(magicMorningHours);
            b(dVar, textView, textView2, magicMorningHours, magicMorningContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_extra_magic_hours_and_magic_morning, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
            scheduleViewHolder.g(true);
            z = true;
        }
        if (TextUtils.isEmpty(magicHours)) {
            scheduleViewHolder.f(false, false);
        } else {
            TextView textView3 = scheduleViewHolder.magicHoursLabel;
            TextView textView4 = scheduleViewHolder.magicHoursValue;
            Intrinsics.checkNotNull(magicHours);
            b(dVar, textView3, textView4, magicHours, magicHoursContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_extra_magic_hour, Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
            scheduleViewHolder.f(true, z);
            z = true;
        }
        if (TextUtils.isEmpty(earlyEntryHours)) {
            scheduleViewHolder.c(false);
        } else {
            TextView textView5 = scheduleViewHolder.earlyEntryLabel;
            TextView textView6 = scheduleViewHolder.earlyEntryValue;
            Intrinsics.checkNotNull(earlyEntryHours);
            b(dVar, textView5, textView6, earlyEntryHours, earlyEntryHoursContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_early_entry, Schedule.ScheduleType.EARLY_ENTRY);
            scheduleViewHolder.c(true);
            z = true;
        }
        if (extendedEvening == null || extendedEvening.length() == 0) {
            scheduleViewHolder.d(false);
        } else {
            TextView textView7 = scheduleViewHolder.extendedEveningHoursLabel;
            TextView textView8 = scheduleViewHolder.extendedEveningHoursValue;
            Intrinsics.checkNotNull(extendedEvening);
            b(dVar, textView7, textView8, extendedEvening, extendedEveningContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_extended_evening, Schedule.ScheduleType.EVENING_ENTRY);
            scheduleViewHolder.d(true);
            z = true;
        }
        if (TextUtils.isEmpty(specialHours)) {
            scheduleViewHolder.h(false, false);
            z2 = z;
        } else {
            com.disney.wdpro.commons.utils.l lVarD2 = d();
            String string2 = context.getString(n2.park_hours_schedule_special_ticketed_event);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dVar.m(lVarD2.c(string2));
            scheduleViewHolder.specialHoursValue.setText(specialHours);
            dVar.m(specialHoursContentDescription);
            scheduleViewHolder.h(true, z);
        }
        scheduleViewHolder.extendedHoursHeader.setText(extendedTitle);
        TextView textView9 = scheduleViewHolder.extendedEveningHoursLabel;
        com.disney.wdpro.commons.utils.l lVarD3 = d();
        String string3 = context.getResources().getString(n2.cb_finder_detail_schedule_evening_entry);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView9.setText(lVarD3.c(string3));
        TextView textView10 = scheduleViewHolder.earlyEntryLabel;
        com.disney.wdpro.commons.utils.l lVarD4 = d();
        String string4 = context.getResources().getString(n2.cb_finder_detail_early_entry);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        textView10.setText(lVarD4.c(string4));
        scheduleViewHolder.e(z2);
        scheduleViewHolder.extendedHoursContainer.setContentDescription(dVar.toString());
    }
}
