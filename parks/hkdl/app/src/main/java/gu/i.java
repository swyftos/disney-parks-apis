package gu;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import au.ExperienceScheduleCta;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Schedule;
import ft.PerformancesItem;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.n2;
import ls.o2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J[\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u008b\u0001\u0010&\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\u0010 \u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\"\u001a\u0004\u0018\u00010\r2\b\u0010#\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lgu/i;", "", "Lps/a;", "extraMagicHoursAnalytics", "Ljs/j;", "experienceRepository", "<init>", "(Lps/a;Ljs/j;)V", "Lk70/d;", "extendedContentDescription", "Landroid/widget/TextView;", "hoursLabel", "hoursValue", "", "hours", "hoursContentDescription", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "Lns/i;", "scheduleViewHolder", "", "sectionContentDescription", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "scheduleType", "", "b", "(Lk70/d;Landroid/widget/TextView;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/commons/adapter/g;Lns/i;ILcom/disney/wdpro/facility/model/Schedule$ScheduleType;)V", "extendedTitle", "magicHours", "magicHoursContentDescription", "specialHours", "specialHoursContentDescription", "magicMorningHours", "magicMorningContentDescription", "earlyEntryHours", "earlyEntryHoursContentDescription", "extendedEvening", "extendedEveningContentDescription", "e", "(Lns/i;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/commons/adapter/g;Ljava/lang/String;Ljava/lang/String;)V", "Lps/a;", "", "Lau/h;", "parkHourScheduleCtaList", "Ljava/util/List;", "Lbp/l;", "glueTextUtil", "Lbp/l;", "d", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {
    private final ps.a extraMagicHoursAnalytics;

    @Inject
    public bp.l glueTextUtil;
    private final List<ExperienceScheduleCta> parkHourScheduleCtaList;

    @Inject
    public i(ps.a aVar, js.j jVar) {
        Intrinsics.checkNotNullParameter(aVar, "extraMagicHoursAnalytics");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        this.extraMagicHoursAnalytics = aVar;
        this.parkHourScheduleCtaList = au.i.c(jVar.b());
    }

    private final void b(k70.d extendedContentDescription, TextView hoursLabel, TextView hoursValue, String hours, String hoursContentDescription, final com.disney.wdpro.commons.adapter.g recyclerViewType, ns.i scheduleViewHolder, int sectionContentDescription, Schedule.ScheduleType scheduleType) {
        Context context = hoursLabel.getContext();
        bp.l lVarD = d();
        String string = context.getString(sectionContentDescription);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        extendedContentDescription.l(lVarD.c(string));
        hoursValue.setText(hours);
        bp.l lVarD2 = d();
        String string2 = context.getString(n2.finder_detail_extra_magic_hour_content_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        v80.b.e(hoursLabel, lVarD2.c(string2));
        extendedContentDescription.l(hoursContentDescription);
        final t80.c cVarB = t80.d.b(scheduleViewHolder);
        List<ExperienceScheduleCta> list = this.parkHourScheduleCtaList;
        String type = scheduleType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final ExperienceScheduleCta experienceScheduleCtaA = au.i.a(list, type);
        if (experienceScheduleCtaA != null) {
            hoursLabel.setTextAppearance(o2.TWDCFont_Heavy_H3_B);
            hoursLabel.setOnClickListener(new View.OnClickListener() { // from class: gu.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.c(cVarB, experienceScheduleCtaA, recyclerViewType, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(t80.c cVar, ExperienceScheduleCta experienceScheduleCta, com.disney.wdpro.commons.adapter.g gVar, i iVar, View view) {
        cVar.c1(new DeepLinkNavigationEntry.b(experienceScheduleCta.getDeepLink()).build2(), gVar);
        if (gVar instanceof PerformancesItem) {
            iVar.extraMagicHoursAnalytics.b((PerformancesItem) gVar);
        } else if (gVar instanceof ft.t) {
            iVar.extraMagicHoursAnalytics.a((ft.t) gVar);
        }
    }

    public final bp.l d() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void e(ns.i scheduleViewHolder, int extendedTitle, String magicHours, String magicHoursContentDescription, String specialHours, String specialHoursContentDescription, String magicMorningHours, String magicMorningContentDescription, String earlyEntryHours, String earlyEntryHoursContentDescription, com.disney.wdpro.commons.adapter.g recyclerViewType, String extendedEvening, String extendedEveningContentDescription) {
        boolean z;
        Intrinsics.checkNotNullParameter(scheduleViewHolder, "scheduleViewHolder");
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        Context context = ((RecyclerView.f0) scheduleViewHolder).itemView.getContext();
        k70.d dVar = new k70.d(context);
        bp.l lVarD = d();
        String string = context.getResources().getString(extendedTitle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dVar.l(lVarD.c(string));
        boolean z2 = true;
        if (TextUtils.isEmpty(magicMorningHours)) {
            scheduleViewHolder.j(false);
            z = false;
        } else {
            TextView textView = scheduleViewHolder.magicMorningLabel;
            TextView textView2 = scheduleViewHolder.magicMorningValue;
            Intrinsics.checkNotNull(magicMorningHours);
            b(dVar, textView, textView2, magicMorningHours, magicMorningContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_extra_magic_hours_and_magic_morning, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
            scheduleViewHolder.j(true);
            z = true;
        }
        if (TextUtils.isEmpty(magicHours)) {
            scheduleViewHolder.i(false, false);
        } else {
            TextView textView3 = scheduleViewHolder.magicHoursLabel;
            TextView textView4 = scheduleViewHolder.magicHoursValue;
            Intrinsics.checkNotNull(magicHours);
            b(dVar, textView3, textView4, magicHours, magicHoursContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_extra_magic_hour, Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
            scheduleViewHolder.i(true, z);
            z = true;
        }
        if (TextUtils.isEmpty(earlyEntryHours)) {
            scheduleViewHolder.f(false);
        } else {
            TextView textView5 = scheduleViewHolder.earlyEntryLabel;
            TextView textView6 = scheduleViewHolder.earlyEntryValue;
            Intrinsics.checkNotNull(earlyEntryHours);
            b(dVar, textView5, textView6, earlyEntryHours, earlyEntryHoursContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_early_entry, Schedule.ScheduleType.EARLY_ENTRY);
            scheduleViewHolder.f(true);
            z = true;
        }
        if (extendedEvening == null || extendedEvening.length() == 0) {
            scheduleViewHolder.g(false);
        } else {
            TextView textView7 = scheduleViewHolder.extendedEveningHoursLabel;
            TextView textView8 = scheduleViewHolder.extendedEveningHoursValue;
            Intrinsics.checkNotNull(extendedEvening);
            b(dVar, textView7, textView8, extendedEvening, extendedEveningContentDescription, recyclerViewType, scheduleViewHolder, n2.finder_detail_extended_evening, Schedule.ScheduleType.EVENING_ENTRY);
            scheduleViewHolder.g(true);
            z = true;
        }
        if (TextUtils.isEmpty(specialHours)) {
            scheduleViewHolder.k(false, false);
            z2 = z;
        } else {
            bp.l lVarD2 = d();
            String string2 = context.getString(n2.park_hours_schedule_special_ticketed_event);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dVar.l(lVarD2.c(string2));
            scheduleViewHolder.specialHoursValue.setText(specialHours);
            dVar.l(specialHoursContentDescription);
            scheduleViewHolder.k(true, z);
        }
        scheduleViewHolder.extendedHoursHeader.setText(extendedTitle);
        TextView textView9 = scheduleViewHolder.extendedEveningHoursLabel;
        bp.l lVarD3 = d();
        String string3 = context.getResources().getString(n2.cb_finder_detail_schedule_evening_entry);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView9.setText(lVarD3.c(string3));
        TextView textView10 = scheduleViewHolder.earlyEntryLabel;
        bp.l lVarD4 = d();
        String string4 = context.getResources().getString(n2.cb_finder_detail_early_entry);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        textView10.setText(lVarD4.c(string4));
        scheduleViewHolder.h(z2);
        scheduleViewHolder.extendedHoursContainer.setContentDescription(dVar.toString());
    }
}
