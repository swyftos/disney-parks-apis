package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MonthCellRecyclerView extends RecyclerView {
    private static final int FIRST_LAST_MONTH_PADDING_FACTOR = 4;
    private static final int MESSAGE_VIEW_PADDING_FACTOR = 2;
    private SimpleDateFormat accessibleDateFormatter;
    private SimpleDateFormat dateFormatter;
    private final String[] dayLabels;
    private MonthCellStyleFactory monthCellStyleFactory;
    private MonthModel monthModel;
    private MonthModeRecyclerView.SelectionManager selectionManager;

    private class DayViewHolder extends RecyclerView.ViewHolder {
        private final MonthCellView monthCellView;

        DayViewHolder(View view, final MonthModeRecyclerView.SelectionManager selectionManager) {
            super(view);
            MonthCellView monthCellView = (MonthCellView) view;
            this.monthCellView = monthCellView;
            monthCellView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView.DayViewHolder.1
                @Override // android.view.View.OnClickListener
                @SensorsDataInstrumented
                public void onClick(View view2) {
                    NBSActionInstrumentation.onClickEventEnter(view2);
                    if (!view2.isSelected()) {
                        MonthCellRecyclerView.this.setSelectDate(MonthCellRecyclerView.this.monthModel.getDate(MonthCellRecyclerView.this.getLayoutManager().getPosition(DayViewHolder.this.monthCellView)), true);
                        if (AccessibilityUtil.getInstance(MonthCellRecyclerView.this.getContext()).isVoiceOverEnabled()) {
                            selectionManager.onNonInteractiveDateClicked();
                        }
                    }
                    SensorsDataAutoTrackHelper.trackViewOnClick(view2);
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }

        void bind(String str, String str2, MonthCellViewStyle monthCellViewStyle, boolean z) {
            this.monthCellView.bind(str, str2, monthCellViewStyle, z);
        }
    }

    @NBSInstrumented
    private class GridAdapter extends RecyclerView.Adapter {
        GridAdapter() {
            setHasStableIds(true);
        }

        private boolean isDayHeader(int i) {
            return i < 7;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return MonthCellRecyclerView.this.monthModel.getTotalDaysShown();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i);
            onBindViewHolder((DayViewHolder) viewHolder, i);
        }

        public void onBindViewHolder(DayViewHolder dayViewHolder, int i) {
            if (isDayHeader(i)) {
                dayViewHolder.bind(MonthCellRecyclerView.this.dayLabels[i], null, MonthCellRecyclerView.this.monthCellStyleFactory.getDayHeaderStyle(), false);
            } else {
                Calendar date = MonthCellRecyclerView.this.monthModel.getDate(i);
                dayViewHolder.bind(MonthCellRecyclerView.this.dateFormatter.format(date.getTime()), MonthCellRecyclerView.this.getAccessibilityLabel(date), MonthCellRecyclerView.this.monthCellStyleFactory.getStyleType(MonthCellRecyclerView.this.monthModel, date), DisneyCalendarUtils.isTheSameDay(date, MonthCellRecyclerView.this.selectionManager.getSelectedDate()));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public DayViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return MonthCellRecyclerView.this.new DayViewHolder(new MonthCellView(viewGroup.getContext()), MonthCellRecyclerView.this.selectionManager);
        }
    }

    private class SimpleDividerItemDecoration extends RecyclerView.ItemDecoration {
        private static final int HEADER_POSITION = 1;
        private Drawable divider;

        SimpleDividerItemDecoration(Context context) {
            this.divider = ContextCompat.getDrawable(context, R.drawable.calendar_divider);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            int paddingLeft = recyclerView.getPaddingLeft();
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            View childAt = recyclerView.getChildAt(1);
            if (childAt != null) {
                int bottom = childAt.getBottom();
                this.divider.setBounds(paddingLeft, bottom, width, this.divider.getIntrinsicHeight() + bottom);
                this.divider.draw(canvas);
            }
        }
    }

    public MonthCellRecyclerView(Context context) {
        this(context, null, 0);
    }

    public MonthCellRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MonthCellRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dayLabels = new String[7];
        initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAccessibilityLabel(Calendar calendar) {
        return this.accessibleDateFormatter.format(calendar.getTime());
    }

    private void stylize(int i, int i2, boolean z) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.calendar_view_separation_wide);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.calendar_view_separation_thin);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.calendar_month_separation);
        int i3 = i == 0 ? dimensionPixelSize3 * 4 : dimensionPixelSize3;
        if (i == i2 - 1) {
            dimensionPixelSize3 *= z ? 2 : 4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(i3, 0, dimensionPixelSize3, 0);
        setLayoutParams(marginLayoutParams);
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize);
        ViewUtil.setBorder(getContext(), this, R.dimen.calendar_month_border_width, R.color.calendar_border_color, R.dimen.button_radius);
        setImportantForAccessibility(2);
    }

    public void focusDayOfMonth(final int i, int i2) {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int dayOfMonthPosition = MonthCellRecyclerView.this.monthModel.getDayOfMonthPosition(i);
                if (MonthCellRecyclerView.this.getLayoutManager().getChildAt(dayOfMonthPosition) == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                View childAt = MonthCellRecyclerView.this.getLayoutManager().getChildAt(dayOfMonthPosition);
                if (childAt != null) {
                    childAt.sendAccessibilityEvent(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, i2);
    }

    public Calendar getFirstDayOfMonth() {
        return this.monthModel.getFirstDayOfMonth();
    }

    public void init(CalendarConfiguration calendarConfiguration, Calendar calendar, MonthCellStyleFactory monthCellStyleFactory, int i, int i2, boolean z) {
        stylize(i, i2, z);
        TimeZone timeZone = calendarConfiguration.getTimeZone();
        MonthModel monthModel = new MonthModel(calendar);
        this.monthModel = monthModel;
        monthModel.loadDayHeaders(this.dayLabels, getResources().getString(calendarConfiguration.getMonthModeDateHeaderFormatId()), monthCellStyleFactory.getLocale());
        getAdapter().notifyItemRangeChanged(1, this.monthModel.getTotalDaysShown(), null);
        this.monthCellStyleFactory = monthCellStyleFactory;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(calendarConfiguration.getDateFormatId()), monthCellStyleFactory.getLocale());
        this.dateFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(calendarConfiguration.getAccessibleDateFormatId()), monthCellStyleFactory.getLocale());
        this.accessibleDateFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
    }

    public void initialize() {
        setLayoutManager(new GridLayoutManager(getContext(), 7));
        setAdapter(new GridAdapter());
        addItemDecoration(new SimpleDividerItemDecoration(getContext()));
    }

    public void setSelectDate(Calendar calendar, boolean z) {
        if (this.monthCellStyleFactory.getStyleType(this.monthModel, calendar).isSelectable()) {
            this.selectionManager.selectDate(calendar, z);
        }
    }

    public void setSelectionManager(MonthModeRecyclerView.SelectionManager selectionManager) {
        this.selectionManager = selectionManager;
    }
}
