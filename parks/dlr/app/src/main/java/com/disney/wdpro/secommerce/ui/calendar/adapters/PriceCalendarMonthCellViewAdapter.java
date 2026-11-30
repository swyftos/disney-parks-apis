package com.disney.wdpro.secommerce.ui.calendar.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.a;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.ui.calendar.configurations.PriceCalendarConfiguration;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCell;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCellMap;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.support.calendar.b;
import com.disney.wdpro.support.calendar.configurations.h;
import com.disney.wdpro.support.calendar.internal.MonthCellView;
import com.disney.wdpro.support.calendar.internal.e;
import com.disney.wdpro.support.calendar.internal.k;
import com.google.common.base.y;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PriceCalendarMonthCellViewAdapter extends b<PriceCalendarViewHolder> implements h {
    private static final int AUTO_SIZE_MAX_TEXT_SIZE = 16;
    private static final int AUTO_SIZE_MIN_TEXT_SIZE = 10;
    private static final int AUTO_SIZE_STEP_GRANULARITY = 2;
    private static final float DEFAULT_SCALE = 1.0f;
    private static final int MAX_LINE = 1;
    private static final float PERCENT_DENOMINATOR = 100.0f;
    private static final float SELECTED_DATE_ELEVATION = 2.0f;
    private static final float UNSELECTED_DATE_ELEVATION = 1.0f;
    private final CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private PriceCalendarConfiguration priceCalendarConfiguration;
    private boolean priceCellEnabled = false;
    private PriceCellMap priceCellsMap;

    public static class PriceCalendarViewHolder extends e {
        private Context context;
        public final Guideline guidelineLowerBoundDay;
        public final Guideline guidelineLowerBoundPrice;
        public final Guideline guidelineUpperBoundDay;
        public final Guideline guidelineUpperBoundPrice;
        public final TextView priceTextView;

        public PriceCalendarViewHolder(View view) {
            super(view);
            this.context = view.getContext();
            this.priceTextView = (TextView) view.findViewById(R.id.month_cell_price_text_view);
            this.guidelineUpperBoundDay = view.findViewById(R.id.guideline_upper_bound_day);
            this.guidelineLowerBoundDay = view.findViewById(R.id.guideline_lower_bound_day);
            this.guidelineUpperBoundPrice = view.findViewById(R.id.guideline_upper_bound_price);
            this.guidelineLowerBoundPrice = view.findViewById(R.id.guideline_lower_bound_price);
        }

        private boolean isDatePriceEmpty() {
            return this.priceTextView.getText().toString().isEmpty();
        }

        private boolean isDateSoldOut(String str) {
            return this.priceTextView.getText().toString().equalsIgnoreCase(str);
        }

        private void itemFocus(final View view) {
            view.sendAccessibilityEvent(32768);
            view.postDelayed(new Runnable() { // from class: a70.a
                @Override // java.lang.Runnable
                public final void run() {
                    view.sendAccessibilityEvent(8);
                }
            }, 200L);
        }

        public void setAccessibilityForEmptyAndSoldOutDates(Calendar calendar, String str, String str2) {
            if (com.disney.wdpro.facility.flex.b.r(this.context).t()) {
                String str3 = new SimpleDateFormat("MMMM dd, yyyy").format(calendar.getTime());
                if (isDateSoldOut(str)) {
                    this.monthCellView.setContentDescription(str3 + SpecialEventCommerceConstants.WHITESPACE + str);
                    return;
                }
                if (isDatePriceEmpty()) {
                    this.monthCellView.setContentDescription(str3 + SpecialEventCommerceConstants.WHITESPACE + str2);
                }
            }
        }

        public void setAccessibilityForSelectedDate(boolean z, String str, Calendar calendar, Locale locale, String str2) {
            if (com.disney.wdpro.facility.flex.b.r(this.context).t()) {
                CharSequence charSequenceReplace = new SimpleDateFormat(z ? DateTimeUtil.MONTH_DAY_FORMAT : "MMMM dd, yyyy", locale).format(calendar.getTime());
                if (!z) {
                    charSequenceReplace = str2.replace("[date]", charSequenceReplace).replace("[price]", str);
                }
                this.priceTextView.setImportantForAccessibility(1);
                this.monthCellView.setContentDescription(charSequenceReplace);
                if (z) {
                    itemFocus(((RecyclerView.g0) this).itemView);
                }
            }
        }

        public void setDisplayForEmptyAndSoldOutDates(String str) {
            if (isDatePriceEmpty() || isDateSoldOut(str)) {
                this.dayTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.snowball_active_grey));
                this.priceTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.snowball_active_grey));
                ((RecyclerView.g0) this).itemView.setEnabled(false);
            }
        }

        public void setDisplayForSelectedDate(boolean z, boolean z2) {
            if (z) {
                this.dayTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.white));
                this.priceTextView.setTextColor(a.getColor(((RecyclerView.g0) this).itemView.getContext(), R.color.white));
                View view = ((RecyclerView.g0) this).itemView;
                view.setBackgroundColor(a.getColor(view.getContext(), R.color.dark_blue));
                ((RecyclerView.g0) this).itemView.setElevation(PriceCalendarMonthCellViewAdapter.SELECTED_DATE_ELEVATION);
            } else {
                ((RecyclerView.g0) this).itemView.setElevation(1.0f);
            }
            this.priceTextView.setVisibility(z2 ? 0 : 8);
        }
    }

    public PriceCalendarMonthCellViewAdapter(CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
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
        setGuideLineValue(priceCalendarViewHolder.guidelineUpperBoundPrice, 57);
        setGuideLineValue(priceCalendarViewHolder.guidelineLowerBoundPrice, 92);
        ((RecyclerView.g0) priceCalendarViewHolder).itemView.setScaleX(1.0f);
        ((RecyclerView.g0) priceCalendarViewHolder).itemView.setScaleY(1.0f);
    }

    private void setPriceCell(PriceCalendarViewHolder priceCalendarViewHolder, Calendar calendar) {
        PriceCell priceCell = this.priceCellsMap.get(calendar);
        if (priceCell == null || y.b(priceCell.getFormattedPricePerDay())) {
            this.priceCellEnabled = false;
        } else {
            priceCalendarViewHolder.priceTextView.setText(priceCell.getFormattedPricePerDay());
            this.priceCellEnabled = true;
        }
    }

    @Override // com.disney.wdpro.support.calendar.configurations.h
    public String getAccessibilitySuffix(Calendar calendar) {
        PriceCell priceCell;
        PriceCellMap priceCellMap = this.priceCellsMap;
        if (priceCellMap == null || (priceCell = priceCellMap.get(calendar)) == null || priceCell.isSelected()) {
            return null;
        }
        return priceCell.getFormattedPricePerDay();
    }

    public void setConfiguration(PriceCalendarConfiguration priceCalendarConfiguration) {
        this.priceCalendarConfiguration = priceCalendarConfiguration;
    }

    public void setPrices(PriceCellMap priceCellMap) {
        this.priceCellsMap = priceCellMap;
    }

    @Override // com.disney.wdpro.support.calendar.b
    public PriceCalendarViewHolder createMonthCellViewHolder(ViewGroup viewGroup, int i) {
        return i == 1 ? new PriceCalendarViewHolder(new MonthCellView(viewGroup.getContext())) : new PriceCalendarViewHolder(new MonthCellView(viewGroup.getContext(), R.layout.se_price_calendar_month_cell_view));
    }

    @Override // com.disney.wdpro.support.calendar.b
    public void onBindViewHolder(PriceCalendarViewHolder priceCalendarViewHolder, Calendar calendar, boolean z, k kVar) {
        PriceCalendarViewHolder priceCalendarViewHolder2;
        Calendar calendar2;
        setGuidelines(priceCalendarViewHolder, z, kVar);
        setPriceCell(priceCalendarViewHolder, calendar);
        e0.w(priceCalendarViewHolder.priceTextView, z ? R.style.PriceCalendarSelected : R.style.PriceCalendar);
        if (z) {
            priceCalendarViewHolder.priceTextView.setLines(1);
            i.e(priceCalendarViewHolder.priceTextView, 10, 16, 2, 2);
        }
        if (((RecyclerView.g0) priceCalendarViewHolder).itemView.isEnabled()) {
            priceCalendarViewHolder.setDisplayForSelectedDate(z && kVar.k() && ((RecyclerView.g0) priceCalendarViewHolder).itemView.getScaleX() == 1.0f, this.priceCellEnabled);
            priceCalendarViewHolder2 = priceCalendarViewHolder;
            calendar2 = calendar;
            priceCalendarViewHolder2.setAccessibilityForSelectedDate(z, priceCalendarViewHolder.priceTextView.getText().toString(), calendar2, this.priceCalendarConfiguration.getLocale(), this.cbCommerceSpecialEventsManager.getConfigCalendarString(CBSpecialEventsConstants.DATE_CELL_UNSELECTED_ACCESSIBILITY));
        } else {
            priceCalendarViewHolder2 = priceCalendarViewHolder;
            calendar2 = calendar;
        }
        String configCalendarString = this.cbCommerceSpecialEventsManager.getConfigCalendarString(CBSpecialEventsConstants.SOLD_OUT_LABEL);
        String brickString = this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.NOT_CURRENTLY_AVAILABLE_LABEL);
        priceCalendarViewHolder2.setDisplayForEmptyAndSoldOutDates(configCalendarString);
        priceCalendarViewHolder2.setAccessibilityForEmptyAndSoldOutDates(calendar2, configCalendarString, brickString);
    }
}
