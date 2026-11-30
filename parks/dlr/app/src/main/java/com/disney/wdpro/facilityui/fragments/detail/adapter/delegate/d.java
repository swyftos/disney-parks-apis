package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import jo.MealPeriodsItem;
import ro.ExperienceScheduleCta;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class d implements com.disney.wdpro.commons.adapter.c<b, MealPeriodsItem> {
    private static final String COMMA = ", ";
    private static final String NEW_LINE = "\n";
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.facilityui.model.parkhours.c navigationProvider;
    private final List<ExperienceScheduleCta> parkHourScheduleCtaList;
    private final com.disney.wdpro.commons.x time;
    private final Typeface twdcFontHeavyTypeface;
    private final Typeface twdcFontLightTypeface;

    private static class a {
        private final int additionalInfoContentDescriptionResourceId;
        private final NavigationEntry additionalInfoNavigationEntry;
        private final int additionalInfoTitleResourceId;
        private final boolean extendedMealPeriod;
        private final boolean showAdditionalInfoLabel;
        private final boolean showInitialSectionSeparator;
        private final boolean showLastMealSeparator;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d$a$a, reason: collision with other inner class name */
        public static class C0010a {
            private int additionalInfoContentDescriptionResourceId;
            private NavigationEntry additionalInfoNavigationEntry;
            private int additionalInfoTitleResourceId;
            private boolean extendedMealPeriod;
            private boolean showAdditionalInfoLabel;
            private boolean showInitialSectionSeparator;
            private boolean showLastMealSeparator;

            C0010a(boolean z) {
                this.extendedMealPeriod = z;
            }

            public a h() {
                return new a(this);
            }

            C0010a i(NavigationEntry navigationEntry, int i, int i2) {
                this.showAdditionalInfoLabel = true;
                this.additionalInfoNavigationEntry = navigationEntry;
                this.additionalInfoTitleResourceId = i;
                this.additionalInfoContentDescriptionResourceId = i2;
                return this;
            }

            C0010a j() {
                this.showInitialSectionSeparator = true;
                return this;
            }

            C0010a k() {
                this.showLastMealSeparator = true;
                return this;
            }
        }

        int b() {
            return this.additionalInfoContentDescriptionResourceId;
        }

        NavigationEntry c() {
            return this.additionalInfoNavigationEntry;
        }

        int d() {
            return this.additionalInfoTitleResourceId;
        }

        boolean e() {
            return this.extendedMealPeriod;
        }

        boolean f() {
            return this.showAdditionalInfoLabel;
        }

        boolean g() {
            return this.showInitialSectionSeparator;
        }

        boolean h() {
            return this.showLastMealSeparator;
        }

        private a(C0010a c0010a) {
            this.showInitialSectionSeparator = c0010a.showInitialSectionSeparator;
            this.showLastMealSeparator = c0010a.showLastMealSeparator;
            this.extendedMealPeriod = c0010a.extendedMealPeriod;
            this.showAdditionalInfoLabel = c0010a.showAdditionalInfoLabel;
            this.additionalInfoNavigationEntry = c0010a.additionalInfoNavigationEntry;
            this.additionalInfoTitleResourceId = c0010a.additionalInfoTitleResourceId;
            this.additionalInfoContentDescriptionResourceId = c0010a.additionalInfoContentDescriptionResourceId;
        }
    }

    public static class b extends RecyclerView.g0 {
        ViewGroup extendedMealPeriodsContainer;
        ViewGroup mealPeriodsContainer;

        public b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_dining_meal_periods, viewGroup, false));
            this.mealPeriodsContainer = (ViewGroup) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_dining_meal_periods_container);
            this.extendedMealPeriodsContainer = (ViewGroup) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_dining_extended_meal_periods_container);
        }
    }

    @Inject
    public d(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.model.parkhours.c cVar, com.disney.wdpro.commons.utils.l lVar, yn.i iVar) {
        ArrayList arrayList = new ArrayList();
        this.parkHourScheduleCtaList = arrayList;
        this.context = context;
        this.time = xVar;
        this.twdcFontHeavyTypeface = com.disney.wdpro.support.font.a.d(context);
        this.twdcFontLightTypeface = com.disney.wdpro.support.font.a.e(context);
        this.navigationProvider = cVar;
        this.glueTextUtil = lVar;
        arrayList.addAll(ro.i.c(iVar.b()));
    }

    private String b(String str) {
        String[] strArrD = d(str);
        return (strArrD == null || strArrD.length < 2) ? "" : strArrD[1];
    }

    private String[] d(String str) {
        return com.google.common.base.y.b(str) ? new String[0] : str.split("[\\(\\)]");
    }

    private String e(List<MealPeriod> list) {
        SimpleDateFormat simpleDateFormatZ = this.time.z();
        SimpleDateFormat simpleDateFormatB = this.time.b(com.disney.wdpro.facilityui.util.g.f(this.context));
        ArrayList arrayListI = com.google.common.collect.n1.i();
        ArrayList arrayListI2 = com.google.common.collect.n1.i();
        for (MealPeriod mealPeriod : list) {
            if (mealPeriod.getStartTime().equals(mealPeriod.getEndTime())) {
                arrayListI2.add(com.disney.wdpro.commons.x.g(mealPeriod.getStartTime(), simpleDateFormatZ, simpleDateFormatB));
            } else {
                if (!arrayListI2.isEmpty()) {
                    arrayListI.add(com.google.common.base.l.k(COMMA).f(arrayListI2));
                    arrayListI2.clear();
                }
                arrayListI.add(String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), com.disney.wdpro.commons.x.g(mealPeriod.getStartTime(), simpleDateFormatZ, simpleDateFormatB), com.disney.wdpro.commons.x.g(mealPeriod.getEndTime(), simpleDateFormatZ, simpleDateFormatB)));
            }
        }
        if (!arrayListI2.isEmpty()) {
            arrayListI.add(com.google.common.base.l.k(COMMA).f(arrayListI2));
        }
        return com.google.common.base.l.k(", \n").f(arrayListI);
    }

    private void h(View view, RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, a aVar) {
        if (aVar.f()) {
            m((TextView) view.findViewById(j2.finder_detail_meal_period_additional_info), g0Var.itemView.getContext(), this.glueTextUtil.c(this.context.getResources().getString(aVar.d())), aVar, g0Var, gVar);
        }
    }

    private void i(MealPeriodsItem mealPeriodsItem, b bVar) {
        Map<String, List<MealPeriod>> mapA = mealPeriodsItem.a(Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        Map<String, List<MealPeriod>> mapA2 = mealPeriodsItem.a(Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        Schedule.ScheduleType scheduleType = Schedule.ScheduleType.EARLY_ENTRY;
        Map<String, List<MealPeriod>> mapA3 = mealPeriodsItem.a(scheduleType);
        Map<String, List<MealPeriod>> mapA4 = mealPeriodsItem.a(Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        NavigationEntry navigationEntry = this.navigationProvider.getNavigationEntry(mealPeriodsItem);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        a.C0010a c0010aJ = new a.C0010a(true).j();
        if (!mapA4.isEmpty() || !mapA.isEmpty()) {
            c0010aJ.k();
        }
        int i = n2.cb_finder_detail_extra_magic_hours_and_magic_morning;
        c0010aJ.i(navigationEntry, i, i);
        k(mapA2, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0010aJ.h(), dVar);
        a.C0010a c0010a = new a.C0010a(true);
        if (mapA2.isEmpty()) {
            c0010a.j();
        }
        if (!mapA4.isEmpty()) {
            c0010a.k();
        }
        c0010a.i(navigationEntry, n2.cb_finder_detail_extra_magic_hour, n2.cb_finder_detail_extra_magic_hour_content_description);
        k(mapA, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0010a.h(), dVar);
        ExperienceScheduleCta experienceScheduleCtaA = ro.i.a(this.parkHourScheduleCtaList, scheduleType.getType());
        if (!mapA3.isEmpty() && experienceScheduleCtaA != null) {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(experienceScheduleCtaA.getDeepLink()).k();
            int i2 = n2.cb_finder_detail_early_entry;
            c0010a.i(deepLinkNavigationEntryK, i2, i2);
        }
        k(mapA3, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0010a.h(), dVar);
        a.C0010a c0010a2 = new a.C0010a(true);
        if (mapA.isEmpty() && mapA2.isEmpty()) {
            c0010a2.j();
        }
        int i3 = n2.cb_special_ticketed_event;
        c0010a2.i(null, i3, i3);
        k(mapA4, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0010a2.h(), dVar);
        bVar.extendedMealPeriodsContainer.setContentDescription(dVar.toString());
    }

    private void j(View view, List<MealPeriod> list, com.disney.wdpro.support.accessibility.d dVar, a aVar) {
        MealPeriod mealPeriod = list.get(0);
        TextView textView = (TextView) view.findViewById(j2.finder_detail_meal_period_name);
        TextView textView2 = (TextView) view.findViewById(j2.finder_detail_meal_period_schedule);
        TextView textView3 = (TextView) view.findViewById(j2.finder_detail_meal_period_price);
        TextView textView4 = (TextView) view.findViewById(j2.finder_detail_meal_period_type);
        String mealType = aVar.e() ? String.format(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_extended_meal_period)), mealPeriod.getMealType()) : mealPeriod.getMealType();
        textView.setText(mealType);
        textView.setTypeface(this.twdcFontLightTypeface);
        dVar.m(mealType);
        if (aVar.f()) {
            dVar.k(aVar.additionalInfoTitleResourceId);
        }
        String strE = e(list);
        textView2.setText(strE);
        textView2.setTypeface(this.twdcFontHeavyTypeface);
        dVar.m(com.disney.wdpro.facilityui.adapters.d.g(this.context, strE));
        String strB = b(mealPeriod.getPrice());
        textView3.setText(strB);
        dVar.m(strB);
        textView4.setText(mealPeriod.getExperience());
        textView3.setTypeface(this.twdcFontLightTypeface);
        dVar.m(mealPeriod.getExperience());
    }

    private void k(Map<String, List<MealPeriod>> map, MealPeriodsItem mealPeriodsItem, ViewGroup viewGroup, RecyclerView.g0 g0Var, a aVar, com.disney.wdpro.support.accessibility.d dVar) {
        if (map.isEmpty()) {
            return;
        }
        boolean zG = aVar.g();
        viewGroup.setVisibility(0);
        View viewFindViewById = viewGroup;
        for (Map.Entry<String, List<MealPeriod>> entry : map.entrySet()) {
            View viewInflate = LayoutInflater.from(this.context).inflate(l2.finder_detail_dining_meal_period_schedule, (ViewGroup) null);
            if (zG) {
                viewInflate.findViewById(j2.finder_detail_meal_period_section_separator).setVisibility(0);
                zG = false;
            }
            j(viewInflate, entry.getValue(), dVar, aVar);
            viewFindViewById = viewInflate.findViewById(j2.finder_detail_meal_period_separator);
            h(viewInflate, g0Var, mealPeriodsItem, aVar);
            viewGroup.addView(viewInflate);
        }
        if (aVar.h()) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    private void l(MealPeriodsItem mealPeriodsItem, b bVar) {
        Map<String, List<MealPeriod>> mapA = mealPeriodsItem.a(Schedule.ScheduleType.OPERATING);
        a.C0010a c0010a = new a.C0010a(false);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        k(mapA, mealPeriodsItem, bVar.mealPeriodsContainer, bVar, c0010a.h(), dVar);
        bVar.mealPeriodsContainer.setContentDescription(dVar.toString());
    }

    private void m(TextView textView, Context context, String str, a aVar, RecyclerView.g0 g0Var, final com.disney.wdpro.commons.adapter.g gVar) {
        textView.setText(str);
        final NavigationEntry navigationEntryC = aVar.c();
        if (navigationEntryC != null) {
            final com.disney.wdpro.support.recyclerview.e eVarD = com.disney.wdpro.support.recyclerview.h.d(g0Var);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eVarD.onItemClicked(navigationEntryC, gVar);
                }
            });
            textView.setTextColor(androidx.core.content.a.getColor(context, f2.text_blue));
            com.disney.wdpro.support.util.b.e(textView, aVar.b());
            textView.setImportantForAccessibility(1);
            textView.setFocusable(true);
        } else {
            textView.setTextColor(androidx.core.content.a.getColor(context, f2.text_dark_blue));
            textView.setContentDescription(context.getString(aVar.b()));
        }
        textView.setVisibility(0);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, MealPeriodsItem mealPeriodsItem) {
        bVar.mealPeriodsContainer.removeAllViews();
        bVar.extendedMealPeriodsContainer.removeAllViews();
        l(mealPeriodsItem, bVar);
        i(mealPeriodsItem, bVar);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
