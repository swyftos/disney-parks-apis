package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.internal.MonthCellView;
import com.disney.wdpro.support.util.f0;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCell;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCellMap;
import com.disney.wdpro.ticketcommerce.ui.util.AnimationUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Set;

/* JADX INFO: loaded from: classes28.dex */
public class SalesPriceMonthCellViewAdapter extends com.disney.wdpro.support.calendar.b<PriceCalendarViewHolder> implements com.disney.wdpro.support.calendar.configurations.f {
    private static final int AUTO_SIZE_MAX_TEXT_SIZE = 11;
    private static final int AUTO_SIZE_MIN_TEXT_SIZE = 10;
    private static final int AUTO_SIZE_STEP_GRANULARITY = 1;
    private static final float DEFAULT_SCALE = 1.0f;
    private static final float FROM_ALPHA_LOADING_ANIMATION = 0.3f;
    private static final int LOADING_ANIMATION_DURATION = 1000;
    public static final String NO_PRICE_DATE = "NO_PRICE_DATE";
    private static final float SELECTED_DATE_ELEVATION = 2.0f;
    public static final String STOP_SALE = "StopSale";
    private static final float TO_ALPHA_LOADING_ANIMATION = 1.0f;
    public static final String UNAVAILABLE = "Unavailable";
    private static final float UNSELECTED_DATE_ELEVATION = 1.0f;
    private String accessibilityPricePerDayText;
    private Animation animation;
    private boolean isEnable = true;
    private boolean isIotaTicket = false;
    private boolean loading;
    private Set<String> monthFailedToLoad;
    private final SimpleDateFormat monthFormatter;
    private Set<String> monthInLoadingStatus;
    private PriceCellMap priceCellsMap;

    public static class PriceCalendarViewHolder extends com.disney.wdpro.support.calendar.internal.e {
        private int activeGrey;
        private int darkBlue;
        private final TextView dayTextView;
        private final Guideline guideline1;
        private final Guideline guideline2;
        private final Guideline guideline3;
        private final Guideline guideline4;
        private final ImageView loadingImageView;
        private final TextView priceTextView;
        private int red;
        private int whiteColor;

        public PriceCalendarViewHolder(View view) {
            super(view);
            Context context = view.getContext();
            this.priceTextView = (TextView) view.findViewById(R.id.month_cell_price_text_view);
            this.dayTextView = (TextView) view.findViewById(R.id.month_cell_text_view);
            this.loadingImageView = (ImageView) view.findViewById(R.id.delta_calendar_cell_loading);
            this.guideline1 = view.findViewById(R.id.guideline);
            this.guideline2 = view.findViewById(R.id.guideline2);
            this.guideline3 = view.findViewById(R.id.guideline3);
            this.guideline4 = view.findViewById(R.id.guideline4);
            this.darkBlue = androidx.core.content.a.getColor(context, R.color.dark_blue);
            this.whiteColor = androidx.core.content.a.getColor(context, R.color.white);
            this.activeGrey = androidx.core.content.a.getColor(context, R.color.snowball_active_grey);
            this.red = androidx.core.content.a.getColor(context, R.color.calendar_error_red);
        }
    }

    public SalesPriceMonthCellViewAdapter(String str, SimpleDateFormat simpleDateFormat) {
        this.accessibilityPricePerDayText = str;
        this.monthFormatter = simpleDateFormat;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.3f, 1.0f);
        this.animation = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.animation.setRepeatCount(-1);
        this.animation.setRepeatMode(2);
    }

    private void setGuideLineValue(Guideline guideline, int i) {
        ConstraintLayout.b layoutParams = guideline.getLayoutParams();
        layoutParams.c = i / 100.0f;
        guideline.setLayoutParams(layoutParams);
    }

    private void showLoadingStatus(PriceCalendarViewHolder priceCalendarViewHolder) {
        priceCalendarViewHolder.dayTextView.setBackgroundResource(0);
        priceCalendarViewHolder.loadingImageView.setVisibility(0);
        if (priceCalendarViewHolder.loadingImageView.getAnimation() == null) {
            priceCalendarViewHolder.loadingImageView.setAnimation(this.animation);
        }
    }

    public void enable(boolean z) {
        if (this.isEnable != z) {
            this.isEnable = z;
        }
    }

    public String getAccessibilitySuffix(Calendar calendar) {
        PriceCellMap priceCellMap = this.priceCellsMap;
        if (priceCellMap == null) {
            return null;
        }
        PriceCell priceCell = priceCellMap.get(calendar);
        if (priceCell != null && !priceCell.isSelected() && ("StopSale".equals(priceCell.getFormattedPricePerDay()) || "Unavailable".equals(priceCell.getFormattedPricePerDay()))) {
            return "Unavailable";
        }
        if (priceCell == null || priceCell.isSelected() || "Unavailable".equals(priceCell.getFormattedPricePerDay())) {
            return null;
        }
        return priceCell.getFormattedPricePerDay() + this.accessibilityPricePerDayText;
    }

    public void setIsIotaTicket(boolean z) {
        this.isIotaTicket = z;
    }

    public void setMonthStatus(Set<String> set, Set<String> set2) {
        this.monthInLoadingStatus = set;
        this.monthFailedToLoad = set2;
    }

    public void setPrices(PriceCellMap priceCellMap) {
        this.priceCellsMap = priceCellMap;
        this.loading = false;
    }

    public void startLoading() {
        this.loading = true;
    }

    public PriceCalendarViewHolder createMonthCellViewHolder(ViewGroup viewGroup, int i) {
        return i == 1 ? new PriceCalendarViewHolder(new MonthCellView(viewGroup.getContext())) : new PriceCalendarViewHolder(new MonthCellView(viewGroup.getContext(), R.layout.price_month_cell_view));
    }

    public void onBindViewHolder(PriceCalendarViewHolder priceCalendarViewHolder, Calendar calendar, boolean z, com.disney.wdpro.support.calendar.internal.k kVar) {
        int highlightedCellPosition;
        int i;
        boolean zIsDateHighlighted;
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zIsFpAvailability;
        PriceCell priceCell;
        String formattedPricePerDay;
        if (kVar.k() && z) {
            setGuideLineValue(priceCalendarViewHolder.guideline1, 5);
            setGuideLineValue(priceCalendarViewHolder.guideline2, 50);
            setGuideLineValue(priceCalendarViewHolder.guideline3, 57);
            setGuideLineValue(priceCalendarViewHolder.guideline4, 90);
            f0.B(priceCalendarViewHolder.priceTextView, R.style.CalendarSelectedPriceSales);
            androidx.core.widget.i.e(priceCalendarViewHolder.priceTextView, 10, 11, 1, 2);
        } else {
            setGuideLineValue(priceCalendarViewHolder.guideline1, 8);
            setGuideLineValue(priceCalendarViewHolder.guideline2, 56);
            setGuideLineValue(priceCalendarViewHolder.guideline3, 68);
            setGuideLineValue(priceCalendarViewHolder.guideline4, 88);
            f0.B(priceCalendarViewHolder.priceTextView, R.style.CalendarPriceText);
            androidx.core.widget.i.f(priceCalendarViewHolder.priceTextView, 0);
            ((RecyclerView.g0) priceCalendarViewHolder).itemView.setScaleX(1.0f);
            ((RecyclerView.g0) priceCalendarViewHolder).itemView.setScaleY(1.0f);
        }
        PriceCellMap priceCellMap = this.priceCellsMap;
        if (priceCellMap == null || (priceCell = priceCellMap.get(calendar)) == null) {
            highlightedCellPosition = -1;
            i = 8;
            zIsDateHighlighted = false;
            zEquals = false;
            zEquals2 = false;
            zEquals3 = false;
            zIsFpAvailability = false;
        } else {
            zIsDateHighlighted = priceCell.isDateHighlighted();
            highlightedCellPosition = priceCell.getHighlightedCellPosition();
            zEquals = "Unavailable".equals(priceCell.getFormattedPricePerDay());
            zEquals2 = "StopSale".equals(priceCell.getFormattedPricePerDay());
            zEquals3 = "NO_PRICE_DATE".equals(priceCell.getFormattedPricePerDay());
            zIsFpAvailability = priceCell.isFpAvailability();
            if (priceCell.getPricePerDay() == null || zEquals || zEquals3 || zEquals2) {
                i = 8;
            } else {
                if (this.isIotaTicket) {
                    formattedPricePerDay = priceCell.getFormattedPricePerDay() + "+";
                } else {
                    formattedPricePerDay = priceCell.getFormattedPricePerDay();
                }
                priceCalendarViewHolder.priceTextView.setText(formattedPricePerDay);
                i = 0;
            }
        }
        if (zIsDateHighlighted) {
            if (highlightedCellPosition == 0) {
                AnimationUtils.scaleUpAnimator(((RecyclerView.g0) priceCalendarViewHolder).itemView).start();
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundColor(priceCalendarViewHolder.darkBlue);
                priceCalendarViewHolder.dayTextView.setTextColor(priceCalendarViewHolder.whiteColor);
                priceCalendarViewHolder.dayTextView.setBackgroundResource(0);
                priceCalendarViewHolder.priceTextView.setTextColor(priceCalendarViewHolder.whiteColor);
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setElevation(SELECTED_DATE_ELEVATION);
            } else if (highlightedCellPosition == 1) {
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundResource(R.drawable.selected_date_range_middle_cell_with_price_background);
            } else if (highlightedCellPosition == 2) {
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundResource(R.drawable.selected_date_range_right_cell_with_price_background);
            }
        }
        Set<String> set = this.monthInLoadingStatus;
        if (set == null || this.monthFailedToLoad == null) {
            if (this.loading) {
                showLoadingStatus(priceCalendarViewHolder);
                i = 8;
            } else {
                priceCalendarViewHolder.loadingImageView.setVisibility(8);
            }
        } else if (set.contains(this.monthFormatter.format(calendar.getTime()))) {
            showLoadingStatus(priceCalendarViewHolder);
            i = 8;
        } else {
            priceCalendarViewHolder.loadingImageView.setVisibility(8);
        }
        if (this.isEnable && i == 0) {
            if ((kVar.k() && z) || (zIsDateHighlighted && highlightedCellPosition == 0)) {
                AnimationUtils.scaleUpAnimator(((RecyclerView.g0) priceCalendarViewHolder).itemView).start();
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundColor(priceCalendarViewHolder.darkBlue);
                priceCalendarViewHolder.dayTextView.setTextColor(priceCalendarViewHolder.whiteColor);
                priceCalendarViewHolder.priceTextView.setTextColor(priceCalendarViewHolder.whiteColor);
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setElevation(SELECTED_DATE_ELEVATION);
            } else {
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setElevation(1.0f);
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.clearAnimation();
            }
            priceCalendarViewHolder.dayTextView.setBackgroundResource(0);
            ((RecyclerView.g0) priceCalendarViewHolder).itemView.setEnabled(true);
        } else {
            if (priceCalendarViewHolder.loadingImageView.getVisibility() != 8) {
                priceCalendarViewHolder.dayTextView.setBackgroundResource(0);
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundColor(priceCalendarViewHolder.whiteColor);
            } else if (zEquals || (zEquals3 && zIsFpAvailability)) {
                if (zIsDateHighlighted) {
                    if (zEquals) {
                        priceCalendarViewHolder.dayTextView.setBackgroundResource(R.drawable.delta_calendar_strike_through_diagonal);
                    }
                    if (highlightedCellPosition == 1 || highlightedCellPosition == 2) {
                        ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundResource(R.drawable.selected_date_range_middle_cell_unavailable_background);
                    }
                } else {
                    priceCalendarViewHolder.dayTextView.setBackgroundResource(R.drawable.delta_calendar_strike_through_diagonal);
                    ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundColor(priceCalendarViewHolder.whiteColor);
                }
            } else if (!zEquals2) {
                priceCalendarViewHolder.dayTextView.setBackgroundResource(0);
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundColor(priceCalendarViewHolder.whiteColor);
            } else if (!zIsDateHighlighted) {
                priceCalendarViewHolder.dayTextView.setBackgroundResource(R.drawable.delta_calendar_strike_through_diagonal);
                ((RecyclerView.g0) priceCalendarViewHolder).itemView.setBackgroundColor(priceCalendarViewHolder.whiteColor);
            }
            priceCalendarViewHolder.dayTextView.setTextColor(priceCalendarViewHolder.activeGrey);
            priceCalendarViewHolder.priceTextView.setTextColor(priceCalendarViewHolder.activeGrey);
            ((RecyclerView.g0) priceCalendarViewHolder).itemView.setEnabled(false);
        }
        priceCalendarViewHolder.priceTextView.setVisibility(i);
    }
}
