package com.disney.wdpro.general_ticket_sales_ui.calendar.delta;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.a;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.utils.TimeUtility;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.calendar.b;
import com.disney.wdpro.support.calendar.internal.MonthCellView;
import com.disney.wdpro.support.calendar.internal.e;
import com.disney.wdpro.support.calendar.internal.k;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.y;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class PriceCalendarMonthCellViewAdapter extends b<PriceCalendarViewHolder> {
    private static final int AUTO_SIZE_MAX_TEXT_SIZE = 16;
    private static final int AUTO_SIZE_MIN_TEXT_SIZE = 10;
    private static final int AUTO_SIZE_STEP_GRANULARITY = 2;
    private static final int CALENDAR_FOCUS_DELAY = 200;
    private static final float DEFAULT_SCALE = 1.0f;
    private static final int GUIDELINE_NOT_SELECTABLE_1 = 8;
    private static final int GUIDELINE_NOT_SELECTABLE_2 = 56;
    private static final int GUIDELINE_NOT_SELECTABLE_3 = 68;
    private static final int GUIDELINE_NOT_SELECTABLE_4 = 88;
    private static final int GUIDELINE_SELECTABLE_1 = 5;
    private static final int GUIDELINE_SELECTABLE_2 = 50;
    private static final int GUIDELINE_SELECTABLE_3 = 57;
    private static final int GUIDELINE_SELECTABLE_4 = 90;
    private static final int INVALID_PRIORITY = -1;
    private static final int MAX_LINE = 1;
    private static final float PERCENT_DENOMINATOR = 100.0f;
    private static final float SELECTED_DATE_ELEVATION = 2.0f;
    private static final float UNSELECTED_DATE_ELEVATION = 1.0f;
    private SimpleDateFormat dateFormat = new SimpleDateFormat(TimeUtility.SERVICE_YEAR_MONTH_DAY);
    private Locale locale;
    private Map<String, PriceCell> priceCells;
    private Calendar selectedDate;

    public static class PriceCalendarViewHolder extends e {
        private Context context;
        private final Guideline guidelineLowerBoundDay;
        private final Guideline guidelineLowerBoundPrice;
        private final Guideline guidelineUpperBoundDay;
        private final Guideline guidelineUpperBoundPrice;
        private final TextView priceTextView;

        public PriceCalendarViewHolder(View view) {
            super(view);
            this.context = view.getContext();
            this.priceTextView = (TextView) view.findViewById(R.id.month_cell_price_text_view);
            this.guidelineUpperBoundDay = view.findViewById(R.id.guideline);
            this.guidelineLowerBoundDay = view.findViewById(R.id.guideline2);
            this.guidelineUpperBoundPrice = view.findViewById(R.id.guideline3);
            this.guidelineLowerBoundPrice = view.findViewById(R.id.guideline4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setAccessibilityForEnabledDates$0() {
            ((RecyclerView.g0) this).itemView.sendAccessibilityEvent(8);
        }

        public void setAccessibilityForEnabledDates(boolean z, PriceCell priceCell, Calendar calendar, Locale locale) {
            if (com.disney.wdpro.support.util.b.r(this.context).t()) {
                if (!((RecyclerView.g0) this).itemView.isAccessibilityFocused() && z) {
                    ((RecyclerView.g0) this).itemView.sendAccessibilityEvent(32768);
                    ((RecyclerView.g0) this).itemView.postDelayed(new Runnable() { // from class: rq.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$setAccessibilityForEnabledDates$0();
                        }
                    }, 200L);
                }
                String str = new SimpleDateFormat(TimeUtility.FULL_LONG_TIME_FORMAT, locale).format(calendar.getTime());
                d dVar = new d(this.context);
                dVar.m(str);
                if (!z) {
                    dVar.m(this.context.getString(R.string.ticket_sales_tier_calendar_drawer, priceCell.getTierName())).m(this.context.getString(R.string.ticket_sales_price_accessibility, priceCell.getPrice()));
                }
                dVar.m(this.context.getString(R.string.accessibility_button_suffix));
                ((RecyclerView.g0) this).itemView.setImportantForAccessibility(1);
                ((RecyclerView.g0) this).itemView.setContentDescription(dVar.toString());
            }
        }

        public void setDisplayForEmptyDates() {
            ((e) this).dayTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.snowball_active_grey));
            ((RecyclerView.g0) this).itemView.setEnabled(false);
            ((RecyclerView.g0) this).itemView.setImportantForAccessibility(2);
        }

        public void setDisplayForEnabledDates(boolean z) {
            if (!z) {
                ((RecyclerView.g0) this).itemView.setElevation(1.0f);
                return;
            }
            ((e) this).dayTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.white));
            this.priceTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.white));
            View view = ((RecyclerView.g0) this).itemView;
            view.setBackgroundColor(a.getColor(view.getContext(), R.color.dark_blue));
            ((RecyclerView.g0) this).itemView.setElevation(PriceCalendarMonthCellViewAdapter.SELECTED_DATE_ELEVATION);
        }
    }

    public PriceCalendarMonthCellViewAdapter(Locale locale) {
        this.locale = locale;
    }

    private void setGuideLineValue(Guideline guideline, int i) {
        ConstraintLayout.b layoutParams = guideline.getLayoutParams();
        layoutParams.c = i / PERCENT_DENOMINATOR;
        guideline.setLayoutParams(layoutParams);
    }

    private void setGuidelines(PriceCalendarViewHolder priceCalendarViewHolder, boolean z, k kVar) {
        if (kVar.k() && z) {
            setGuideLineValue(priceCalendarViewHolder.guidelineUpperBoundDay, 5);
            setGuideLineValue(priceCalendarViewHolder.guidelineLowerBoundDay, 50);
            setGuideLineValue(priceCalendarViewHolder.guidelineUpperBoundPrice, 57);
            setGuideLineValue(priceCalendarViewHolder.guidelineLowerBoundPrice, 90);
            return;
        }
        setGuideLineValue(priceCalendarViewHolder.guidelineUpperBoundDay, 8);
        setGuideLineValue(priceCalendarViewHolder.guidelineLowerBoundDay, 56);
        setGuideLineValue(priceCalendarViewHolder.guidelineUpperBoundPrice, GUIDELINE_NOT_SELECTABLE_3);
        setGuideLineValue(priceCalendarViewHolder.guidelineLowerBoundPrice, GUIDELINE_NOT_SELECTABLE_4);
        ((RecyclerView.g0) priceCalendarViewHolder).itemView.setScaleX(1.0f);
        ((RecyclerView.g0) priceCalendarViewHolder).itemView.setScaleY(1.0f);
    }

    private boolean updatePriceCell(PriceCell priceCell, PriceCalendarViewHolder priceCalendarViewHolder, Calendar calendar) {
        boolean z = false;
        if (priceCell == null || y.b(priceCell.getPrice())) {
            priceCalendarViewHolder.priceTextView.setVisibility(8);
            return false;
        }
        priceCalendarViewHolder.priceTextView.setVisibility(0);
        priceCalendarViewHolder.priceTextView.setText(priceCell.getPrice());
        if (this.selectedDate != null && getPriceCellSelected() != null && priceCell.getPriority() != INVALID_PRIORITY && priceCell.getPriority() <= getPriceCellSelected().getPriority()) {
            z = true;
        }
        View view = ((RecyclerView.g0) priceCalendarViewHolder).itemView;
        view.setBackgroundColor(a.getColor(view.getContext(), z ? R.color.available_date : R.color.white));
        return true;
    }

    public PriceCell getPriceCellSelected() {
        Calendar calendar = this.selectedDate;
        if (calendar != null) {
            return this.priceCells.get(this.dateFormat.format(calendar.getTime()));
        }
        return null;
    }

    public void setCalendarToDefaultView() {
        this.selectedDate = null;
    }

    public void setPrices(Map<String, PriceCell> map) {
        this.priceCells = map;
    }

    public void setSelectedDate(Calendar calendar) {
        this.selectedDate = calendar;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: createMonthCellViewHolder, reason: merged with bridge method [inline-methods] */
    public PriceCalendarViewHolder m19createMonthCellViewHolder(ViewGroup viewGroup, int i) {
        return i == 1 ? new PriceCalendarViewHolder(new MonthCellView(viewGroup.getContext())) : new PriceCalendarViewHolder(new MonthCellView(viewGroup.getContext(), R.layout.delta_month_cell_view));
    }

    public void onBindViewHolder(PriceCalendarViewHolder priceCalendarViewHolder, Calendar calendar, boolean z, k kVar) {
        setGuidelines(priceCalendarViewHolder, z, kVar);
        PriceCell priceCell = this.priceCells.get(this.dateFormat.format(calendar.getTime()));
        boolean zUpdatePriceCell = updatePriceCell(priceCell, priceCalendarViewHolder, calendar);
        e0.w(priceCalendarViewHolder.priceTextView, z ? R.style.CalendarSelectedPrice : R.style.CalendarPriceText);
        if (z) {
            priceCalendarViewHolder.priceTextView.setLines(1);
            i.e(priceCalendarViewHolder.priceTextView, 10, 16, 2, 2);
        }
        if (!zUpdatePriceCell) {
            priceCalendarViewHolder.setDisplayForEmptyDates();
        } else {
            priceCalendarViewHolder.setDisplayForEnabledDates(z && kVar.k() && ((RecyclerView.g0) priceCalendarViewHolder).itemView.getScaleX() == 1.0f);
            priceCalendarViewHolder.setAccessibilityForEnabledDates(z, priceCell, calendar, this.locale);
        }
    }
}
