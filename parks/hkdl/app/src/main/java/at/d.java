package at;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import au.ExperienceScheduleCta;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import ft.MealPeriodsItem;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import ls.f2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d implements com.disney.wdpro.commons.adapter.c<b, MealPeriodsItem> {
    private final Context context;
    private final bp.l glueTextUtil;
    private final cu.c navigationProvider;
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

        /* JADX INFO: renamed from: at.d$a$a, reason: collision with other inner class name */
        public static class C0002a {
            private int additionalInfoContentDescriptionResourceId;
            private NavigationEntry additionalInfoNavigationEntry;
            private int additionalInfoTitleResourceId;
            private boolean extendedMealPeriod;
            private boolean showAdditionalInfoLabel;
            private boolean showInitialSectionSeparator;
            private boolean showLastMealSeparator;

            C0002a(boolean z) {
                this.extendedMealPeriod = z;
            }

            public a h() {
                return new a(this);
            }

            C0002a i(NavigationEntry navigationEntry, int i, int i2) {
                this.showAdditionalInfoLabel = true;
                this.additionalInfoNavigationEntry = navigationEntry;
                this.additionalInfoTitleResourceId = i;
                this.additionalInfoContentDescriptionResourceId = i2;
                return this;
            }

            C0002a j() {
                this.showInitialSectionSeparator = true;
                return this;
            }

            C0002a k() {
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

        private a(C0002a c0002a) {
            this.showInitialSectionSeparator = c0002a.showInitialSectionSeparator;
            this.showLastMealSeparator = c0002a.showLastMealSeparator;
            this.extendedMealPeriod = c0002a.extendedMealPeriod;
            this.showAdditionalInfoLabel = c0002a.showAdditionalInfoLabel;
            this.additionalInfoNavigationEntry = c0002a.additionalInfoNavigationEntry;
            this.additionalInfoTitleResourceId = c0002a.additionalInfoTitleResourceId;
            this.additionalInfoContentDescriptionResourceId = c0002a.additionalInfoContentDescriptionResourceId;
        }
    }

    public static class b extends RecyclerView.f0 {
        ViewGroup extendedMealPeriodsContainer;
        ViewGroup mealPeriodsContainer;

        public b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_dining_meal_periods, viewGroup, false));
            this.mealPeriodsContainer = (ViewGroup) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_dining_meal_periods_container);
            this.extendedMealPeriodsContainer = (ViewGroup) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_dining_extended_meal_periods_container);
        }
    }

    @Inject
    public d(Context context, com.disney.wdpro.commons.x xVar, cu.c cVar, bp.l lVar, js.j jVar) {
        ArrayList arrayList = new ArrayList();
        this.parkHourScheduleCtaList = arrayList;
        this.context = context;
        this.time = xVar;
        this.twdcFontHeavyTypeface = com.disney.wdpro.support.font.a.c(context);
        this.twdcFontLightTypeface = com.disney.wdpro.support.font.a.d(context);
        this.navigationProvider = cVar;
        this.glueTextUtil = lVar;
        arrayList.addAll(au.i.c(jVar.b()));
    }

    private String d(String str) {
        String[] strArrE = e(str);
        return (strArrE == null || strArrE.length < 2) ? "" : strArrE[1];
    }

    private String[] e(String str) {
        return com.google.common.base.v.b(str) ? new String[0] : str.split("[\\(\\)]");
    }

    private String f(List<MealPeriod> list) {
        SimpleDateFormat simpleDateFormatR = this.time.r();
        SimpleDateFormat simpleDateFormatB = this.time.b(gu.g.f(this.context));
        ArrayList arrayListH = com.google.common.collect.u0.h();
        ArrayList arrayListH2 = com.google.common.collect.u0.h();
        for (MealPeriod mealPeriod : list) {
            if (mealPeriod.getStartTime().equals(mealPeriod.getEndTime())) {
                arrayListH2.add(com.disney.wdpro.commons.x.f(mealPeriod.getStartTime(), simpleDateFormatR, simpleDateFormatB));
            } else {
                if (!arrayListH2.isEmpty()) {
                    arrayListH.add(com.google.common.base.i.i(", ").e(arrayListH2));
                    arrayListH2.clear();
                }
                arrayListH.add(String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), com.disney.wdpro.commons.x.f(mealPeriod.getStartTime(), simpleDateFormatR, simpleDateFormatB), com.disney.wdpro.commons.x.f(mealPeriod.getEndTime(), simpleDateFormatR, simpleDateFormatB)));
            }
        }
        if (!arrayListH2.isEmpty()) {
            arrayListH.add(com.google.common.base.i.i(", ").e(arrayListH2));
        }
        return com.google.common.base.i.i(", \n").e(arrayListH);
    }

    private void i(View view, RecyclerView.f0 f0Var, com.disney.wdpro.commons.adapter.g gVar, a aVar) {
        if (aVar.f()) {
            n((TextView) view.findViewById(j2.finder_detail_meal_period_additional_info), f0Var.itemView.getContext(), this.glueTextUtil.c(this.context.getResources().getString(aVar.d())), aVar, f0Var, gVar);
        }
    }

    private void j(MealPeriodsItem mealPeriodsItem, b bVar) {
        Map<String, List<MealPeriod>> mapA = mealPeriodsItem.a(Schedule.ScheduleType.EXTRA_MAGIC_HOURS);
        Map<String, List<MealPeriod>> mapA2 = mealPeriodsItem.a(Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING);
        Schedule.ScheduleType scheduleType = Schedule.ScheduleType.EARLY_ENTRY;
        Map<String, List<MealPeriod>> mapA3 = mealPeriodsItem.a(scheduleType);
        Map<String, List<MealPeriod>> mapA4 = mealPeriodsItem.a(Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        NavigationEntry navigationEntryA = this.navigationProvider.a(mealPeriodsItem);
        k70.d dVar = new k70.d(this.context);
        a.C0002a c0002aJ = new a.C0002a(true).j();
        if (!mapA4.isEmpty() || !mapA.isEmpty()) {
            c0002aJ.k();
        }
        int i = n2.cb_finder_detail_extra_magic_hours_and_magic_morning;
        c0002aJ.i(navigationEntryA, i, i);
        l(mapA2, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0002aJ.h(), dVar);
        a.C0002a c0002a = new a.C0002a(true);
        if (mapA2.isEmpty()) {
            c0002a.j();
        }
        if (!mapA4.isEmpty()) {
            c0002a.k();
        }
        c0002a.i(navigationEntryA, n2.cb_finder_detail_extra_magic_hour, n2.cb_finder_detail_extra_magic_hour_content_description);
        l(mapA, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0002a.h(), dVar);
        ExperienceScheduleCta experienceScheduleCtaA = au.i.a(this.parkHourScheduleCtaList, scheduleType.getType());
        if (!mapA3.isEmpty() && experienceScheduleCtaA != null) {
            DeepLinkNavigationEntry deepLinkNavigationEntryBuild2 = new DeepLinkNavigationEntry.b(experienceScheduleCtaA.getDeepLink()).build2();
            int i2 = n2.cb_finder_detail_early_entry;
            c0002a.i(deepLinkNavigationEntryBuild2, i2, i2);
        }
        l(mapA3, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0002a.h(), dVar);
        a.C0002a c0002a2 = new a.C0002a(true);
        if (mapA.isEmpty() && mapA2.isEmpty()) {
            c0002a2.j();
        }
        int i3 = n2.cb_special_ticketed_event;
        c0002a2.i(null, i3, i3);
        l(mapA4, mealPeriodsItem, bVar.extendedMealPeriodsContainer, bVar, c0002a2.h(), dVar);
        bVar.extendedMealPeriodsContainer.setContentDescription(dVar.toString());
    }

    private void k(View view, List<MealPeriod> list, k70.d dVar, a aVar) {
        MealPeriod mealPeriod = list.get(0);
        TextView textView = (TextView) view.findViewById(j2.finder_detail_meal_period_name);
        TextView textView2 = (TextView) view.findViewById(j2.finder_detail_meal_period_schedule);
        TextView textView3 = (TextView) view.findViewById(j2.finder_detail_meal_period_price);
        TextView textView4 = (TextView) view.findViewById(j2.finder_detail_meal_period_type);
        String mealType = aVar.e() ? String.format(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_extended_meal_period)), mealPeriod.getMealType()) : mealPeriod.getMealType();
        textView.setText(mealType);
        textView.setTypeface(this.twdcFontLightTypeface);
        dVar.l(mealType);
        if (aVar.f()) {
            dVar.j(aVar.additionalInfoTitleResourceId);
        }
        String strF = f(list);
        textView2.setText(strF);
        textView2.setTypeface(this.twdcFontHeavyTypeface);
        dVar.l(ns.d.g(this.context, strF));
        String strD = d(mealPeriod.getPrice());
        textView3.setText(strD);
        dVar.l(strD);
        textView4.setText(mealPeriod.getExperience());
        textView3.setTypeface(this.twdcFontLightTypeface);
        dVar.l(mealPeriod.getExperience());
    }

    private void l(Map<String, List<MealPeriod>> map, MealPeriodsItem mealPeriodsItem, ViewGroup viewGroup, RecyclerView.f0 f0Var, a aVar, k70.d dVar) {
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
            k(viewInflate, entry.getValue(), dVar, aVar);
            viewFindViewById = viewInflate.findViewById(j2.finder_detail_meal_period_separator);
            i(viewInflate, f0Var, mealPeriodsItem, aVar);
            viewGroup.addView(viewInflate);
        }
        if (aVar.h()) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    private void m(MealPeriodsItem mealPeriodsItem, b bVar) {
        Map<String, List<MealPeriod>> mapA = mealPeriodsItem.a(Schedule.ScheduleType.OPERATING);
        a.C0002a c0002a = new a.C0002a(false);
        k70.d dVar = new k70.d(this.context);
        l(mapA, mealPeriodsItem, bVar.mealPeriodsContainer, bVar, c0002a.h(), dVar);
        bVar.mealPeriodsContainer.setContentDescription(dVar.toString());
    }

    private void n(TextView textView, Context context, String str, a aVar, RecyclerView.f0 f0Var, final com.disney.wdpro.commons.adapter.g gVar) {
        textView.setText(str);
        final NavigationEntry navigationEntryC = aVar.c();
        if (navigationEntryC != null) {
            final t80.c cVarB = t80.d.b(f0Var);
            textView.setOnClickListener(new View.OnClickListener() { // from class: at.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    cVarB.c1(navigationEntryC, gVar);
                }
            });
            textView.setTextColor(androidx.core.content.a.getColor(context, f2.text_blue));
            v80.b.c(textView, aVar.b());
            textView.setImportantForAccessibility(1);
            textView.setFocusable(true);
        } else {
            textView.setTextColor(androidx.core.content.a.getColor(context, f2.text_dark_blue));
            textView.setContentDescription(context.getString(aVar.b()));
        }
        textView.setVisibility(0);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, MealPeriodsItem mealPeriodsItem) {
        bVar.mealPeriodsContainer.removeAllViews();
        bVar.extendedMealPeriodsContainer.removeAllViews();
        m(mealPeriodsItem, bVar);
        j(mealPeriodsItem, bVar);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
