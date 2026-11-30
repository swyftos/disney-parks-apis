package com.disney.wdpro.dine.mvvm.common.binder;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.configurations.o;
import java.util.Calendar;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0007*\u0001\u0015\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0019\u001a\u0018B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;", t.CONFIG_PROPERTY, "Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "listener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;)V", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "viewHolder", "recyclerModel", "", "bind", "(Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Model;)V", "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;", "getConfig", "()Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;", "Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "getListener", "()Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "com/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$emptyDisneyCalendarListener$1", "emptyDisneyCalendarListener", "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$emptyDisneyCalendarListener$1;", "Companion", "Model", "Configuration", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarViewBinder.kt\ncom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class CalendarViewBinder extends WiredViewBinder<Model> {
    private static final long CALENDAR_ACCESSIBILITY_DELAY = 600;

    @NotNull
    public static final String NAMED_CALENDAR_LISTENER = "NAMED_CALENDAR_LISTENER";
    public static final int VIEW_TYPE = 601;

    @NotNull
    private final Configuration config;

    @NotNull
    private final CalendarViewBinder$emptyDisneyCalendarListener$1 emptyDisneyCalendarListener;

    @NotNull
    private final DisneyCalendarView.e listener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;", "", "timeZone", "Ljava/util/TimeZone;", "getTimeZone", "()Ljava/util/TimeZone;", "dayModeOn", "", "getDayModeOn", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Configuration {
        boolean getDayModeOn();

        @NotNull
        TimeZone getTimeZone();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Ljava/util/Calendar;", "startDate", "endDate", DineCrashHelper.DINE_SEARCH_SELECTED_DATE, "<init>", "(Ljava/util/Calendar;Ljava/util/Calendar;Ljava/util/Calendar;)V", "", "getViewType", "()I", "component1", "()Ljava/util/Calendar;", "component2", "component3", "copy", "(Ljava/util/Calendar;Ljava/util/Calendar;Ljava/util/Calendar;)Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Model;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Calendar;", "getStartDate", "getEndDate", "getSelectedDate", "setSelectedDate", "(Ljava/util/Calendar;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {

        @NotNull
        private final Calendar endDate;

        @NotNull
        private Calendar selectedDate;

        @NotNull
        private final Calendar startDate;

        public Model(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull Calendar calendar3) {
            Intrinsics.checkNotNullParameter(calendar, "startDate");
            Intrinsics.checkNotNullParameter(calendar2, "endDate");
            Intrinsics.checkNotNullParameter(calendar3, DineCrashHelper.DINE_SEARCH_SELECTED_DATE);
            this.startDate = calendar;
            this.endDate = calendar2;
            this.selectedDate = calendar3;
        }

        public static /* synthetic */ Model copy$default(Model model, Calendar calendar, Calendar calendar2, Calendar calendar3, int i, Object obj) {
            if ((i & 1) != 0) {
                calendar = model.startDate;
            }
            if ((i & 2) != 0) {
                calendar2 = model.endDate;
            }
            if ((i & 4) != 0) {
                calendar3 = model.selectedDate;
            }
            return model.copy(calendar, calendar2, calendar3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Calendar getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Calendar getEndDate() {
            return this.endDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Calendar getSelectedDate() {
            return this.selectedDate;
        }

        @NotNull
        public final Model copy(@NotNull Calendar startDate, @NotNull Calendar endDate, @NotNull Calendar selectedDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(selectedDate, DineCrashHelper.DINE_SEARCH_SELECTED_DATE);
            return new Model(startDate, endDate, selectedDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.startDate, model.startDate) && Intrinsics.areEqual(this.endDate, model.endDate) && Intrinsics.areEqual(this.selectedDate, model.selectedDate);
        }

        @NotNull
        public final Calendar getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final Calendar getSelectedDate() {
            return this.selectedDate;
        }

        @NotNull
        public final Calendar getStartDate() {
            return this.startDate;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 601;
        }

        public int hashCode() {
            return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.selectedDate.hashCode();
        }

        public final void setSelectedDate(@NotNull Calendar calendar) {
            Intrinsics.checkNotNullParameter(calendar, "<set-?>");
            this.selectedDate = calendar;
        }

        @NotNull
        public String toString() {
            return "Model(startDate=" + this.startDate + ", endDate=" + this.endDate + ", selectedDate=" + this.selectedDate + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder$emptyDisneyCalendarListener$1] */
    @Inject
    public CalendarViewBinder(@NotNull Configuration configuration, @Named(NAMED_CALENDAR_LISTENER) @NotNull DisneyCalendarView.e eVar) {
        super(R.layout.dine_ui_calendar_da_view);
        Intrinsics.checkNotNullParameter(configuration, t.CONFIG_PROPERTY);
        Intrinsics.checkNotNullParameter(eVar, "listener");
        this.config = configuration;
        this.listener = eVar;
        this.emptyDisneyCalendarListener = new DisneyCalendarDefaultOnDateSelectedListener() { // from class: com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder$emptyDisneyCalendarListener$1
            @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
            public /* bridge */ boolean onDateSelected(Calendar calendar, n70.c cVar) {
                return super.onDateSelected(calendar, cVar);
            }

            @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
            public /* bridge */ void onNonSelectableDateTapped() {
                super.onNonSelectableDateTapped();
            }

            @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
            public /* bridge */ void onSelectionCleared() {
                super.onSelectionCleared();
            }
        };
    }

    @NotNull
    public final Configuration getConfig() {
        return this.config;
    }

    @NotNull
    public final DisneyCalendarView.e getListener() {
        return this.listener;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull final Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        DisneyCalendarView disneyCalendarView = ((RecyclerView.g0) viewHolder).itemView;
        final DisneyCalendarView disneyCalendarView2 = disneyCalendarView instanceof DisneyCalendarView ? disneyCalendarView : null;
        if (disneyCalendarView2 != null) {
            disneyCalendarView2.setImportantForAccessibility(4);
            o.a aVar = new o.a();
            if (this.config.getDayModeOn()) {
                aVar.g();
            }
            disneyCalendarView2.configure(aVar.d(recyclerModel.getStartDate()).b(recyclerModel.getEndDate()).e(this.config.getTimeZone()).f());
            disneyCalendarView2.setOnDateSelectedListener(this.emptyDisneyCalendarListener);
            disneyCalendarView2.setSelectedDate(recyclerModel.getSelectedDate());
            disneyCalendarView2.setOnDateSelectedListener(new DisneyCalendarDefaultOnDateSelectedListener() { // from class: com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder$bind$1$2
                @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
                public boolean onDateSelected(Calendar calendar, n70.c calendarCategoryInformation) {
                    disneyCalendarView2.onMonthChanged(calendar);
                    if (calendar != null) {
                        recyclerModel.setSelectedDate(calendar);
                    }
                    return this.getListener().onDateSelected(calendar, calendarCategoryInformation);
                }

                @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
                public /* bridge */ void onNonSelectableDateTapped() {
                    super.onNonSelectableDateTapped();
                }

                @Override // com.disney.wdpro.dine.mvvm.common.view.DisneyCalendarDefaultOnDateSelectedListener
                public /* bridge */ void onSelectionCleared() {
                    super.onSelectionCleared();
                }
            });
            disneyCalendarView2.postDelayed(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.common.binder.a
                @Override // java.lang.Runnable
                public final void run() {
                    disneyCalendarView2.setImportantForAccessibility(1);
                }
            }, CALENDAR_ACCESSIBILITY_DELAY);
        }
    }
}
