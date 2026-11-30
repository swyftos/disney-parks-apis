package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.CalendarMonthCellViewAdapter;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.configurations.DateAccessibilitySuffixProvider;
import com.disney.wdpro.support.calendar.decoration.HeaderDividerItemDecoration;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MonthCellRecyclerView extends RecyclerView {
    public static final int DAY_VIEW_TYPE = 2;
    private static final int FIRST_LAST_MONTH_PADDING_FACTOR = 4;
    private static final int GRID_SIZE = 7;
    public static final int HEADER_VIEW_TYPE = 1;
    private static final int MESSAGE_VIEW_PADDING_FACTOR = 2;
    private boolean accessibilityCategoryNameEnabled;
    private SimpleDateFormat accessibleDateFormatter;
    private DateAccessibilitySuffixProvider dateAccessibilitySuffixProvider;
    private SimpleDateFormat dateFormatter;
    private final String[] dayLabels;
    private Handler handler;
    private MonthCellStyleFactory monthCellStyleFactory;
    private CalendarMonthCellViewAdapter monthCellViewAdapter;
    private MonthModel monthModel;
    private MonthModeRecyclerView.SelectionManager selectionManager;

    public MonthCellRecyclerView(Context context) {
        this(context, null, 0);
    }

    public MonthCellRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MonthCellRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.dayLabels = new String[7];
        this.handler = new Handler(Looper.getMainLooper());
        setLayoutManager(new GridLayoutManager(getContext(), 7));
        setAdapter(new GridAdapter());
        setClipChildren(false);
        setClipToPadding(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void stylize(int position, int itemCount, boolean endOfCalendarOn, Calendar month, CalendarConfiguration configuration) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.calendar_view_separation_wide);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.calendar_view_separation_thin);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.calendar_month_separation);
        if (position == 0 || position == itemCount - 1) {
            int i = position == 0 ? dimensionPixelSize3 * 4 : dimensionPixelSize3;
            if (position == itemCount - 1) {
                dimensionPixelSize3 = endOfCalendarOn ? dimensionPixelSize3 * 2 : dimensionPixelSize3 * 4;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.setMargins(i, 0, dimensionPixelSize3, 0);
            setLayoutParams(marginLayoutParams);
        }
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize);
        ViewUtil.setBorder(getContext(), this, R.dimen.calendar_month_border_width, R.color.calendar_border_color, R.dimen.button_radius);
        setImportantForAccessibility(2);
        MonthModel monthModel = new MonthModel(month);
        this.monthModel = monthModel;
        monthModel.loadDayHeaders(this.dayLabels, getResources().getString(configuration.getMonthModeDateHeaderFormatId()), this.monthCellStyleFactory.getLocale());
        getAdapter().notifyItemRangeChanged(1, this.monthModel.getTotalDaysShown(), (Object) null);
    }

    public void init(CalendarConfiguration configuration, MonthCellStyleFactory monthCellStyleFactory) {
        TimeZone timeZone = configuration.getTimeZone();
        this.monthCellStyleFactory = monthCellStyleFactory;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(configuration.getDateFormatId()), monthCellStyleFactory.getLocale());
        this.dateFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(configuration.getAccessibleDateFormatId()), monthCellStyleFactory.getLocale());
        this.accessibleDateFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        this.monthCellViewAdapter = configuration.getMonthCellViewAdapter();
        this.dateAccessibilitySuffixProvider = configuration.getDateAccessibilitySuffixProvider();
        this.accessibilityCategoryNameEnabled = configuration.isAccessibilityCategoryNameEnabled();
        if (configuration.getItemDecorations() != null) {
            Iterator<RecyclerView.ItemDecoration> it = configuration.getItemDecorations().iterator();
            while (it.hasNext()) {
                addItemDecoration(it.next());
            }
            return;
        }
        addItemDecoration(new HeaderDividerItemDecoration(getContext()));
    }

    public Calendar getFirstDayOfMonth() {
        return this.monthModel.getFirstDayOfMonth();
    }

    public void focusDayOfMonth(final int dayOfMonth, int delay) {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m37x1c3f553d(dayOfMonth);
            }
        }, delay);
    }

    /* JADX INFO: renamed from: lambda$focusDayOfMonth$0$com-disney-wdpro-support-calendar-internal-MonthCellRecyclerView, reason: not valid java name */
    /* synthetic */ void m37x1c3f553d(int i) {
        View childAt = getLayoutManager().getChildAt(this.monthModel.getDayOfMonthPosition(i));
        if (childAt != null) {
            childAt.sendAccessibilityEvent(8);
        }
    }

    public void setSelectionManager(MonthModeRecyclerView.SelectionManager selectionManager) {
        this.selectionManager = selectionManager;
    }

    public void setSelectDate(Calendar selectedDate, boolean callOnDateSelectedListener) {
        if (this.monthCellStyleFactory.getStyleType(this.monthModel, selectedDate).isSelectable()) {
            this.selectionManager.selectDate(selectedDate, callOnDateSelectedListener);
        }
    }

    public void markDateOnCalendar(Calendar selectedDate) {
        if (this.monthCellStyleFactory.getStyleType(this.monthModel, selectedDate).isSelectable()) {
            this.selectionManager.markDateOnCalendar(selectedDate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class GridAdapter extends RecyclerView.Adapter<DayViewHolder> {
        private RecyclerView.ViewHolder previousSelected;

        private boolean isDayHeader(int position) {
            return position < 7;
        }

        public long getItemId(int position) {
            return position;
        }

        public int getItemViewType(int position) {
            return position < 7 ? 1 : 2;
        }

        GridAdapter() {
            setHasStableIds(true);
        }

        public DayViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            if (MonthCellRecyclerView.this.monthCellViewAdapter != null) {
                return MonthCellRecyclerView.this.monthCellViewAdapter.createMonthCellViewHolder(parent, viewType);
            }
            return new DayViewHolder(new MonthCellView(parent.getContext()));
        }

        public void onBindViewHolder(final DayViewHolder holder, final int position) {
            final DayViewHolder dayViewHolder;
            if (isDayHeader(position)) {
                holder.bind(MonthCellRecyclerView.this.dayLabels[position], MonthCellRecyclerView.this.monthCellStyleFactory.getDayHeaderStyle());
                dayViewHolder = holder;
            } else {
                Calendar date = MonthCellRecyclerView.this.monthModel.getDate(position);
                boolean zIsTheSameDay = DisneyCalendarUtils.isTheSameDay(date, MonthCellRecyclerView.this.selectionManager.getSelectedDate());
                MonthCellViewStyle styleType = MonthCellRecyclerView.this.monthCellStyleFactory.getStyleType(MonthCellRecyclerView.this.monthModel, date);
                dayViewHolder = holder;
                dayViewHolder.bind(MonthCellRecyclerView.this.dateFormatter.format(date.getTime()), getAccessibilityLabel(date), getAccessibilitySuffixLabel(date), MonthCellRecyclerView.this.accessibilityCategoryNameEnabled, styleType, zIsTheSameDay);
                if (MonthCellRecyclerView.this.monthCellViewAdapter != null) {
                    MonthCellRecyclerView.this.monthCellViewAdapter.onBindViewHolder(dayViewHolder, date, zIsTheSameDay, styleType);
                }
                View.OnClickListener onClickListener = styleType.isSelectable() ? new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView$GridAdapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m38xe66597e0(dayViewHolder, view);
                    }
                } : null;
                dayViewHolder.monthCellView.setOnClickListener(onClickListener);
            }
            dayViewHolder.monthCellView.setOnClickListener(onClickListener);
        }

        /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-disney-wdpro-support-calendar-internal-MonthCellRecyclerView$GridAdapter, reason: not valid java name */
        /* synthetic */ void m38xe66597e0(DayViewHolder dayViewHolder, View view) {
            if (view.isSelected()) {
                return;
            }
            MonthCellRecyclerView.this.setSelectDate(MonthCellRecyclerView.this.monthModel.getDate(MonthCellRecyclerView.this.getLayoutManager().getPosition(dayViewHolder.monthCellView)), true);
            notifyViewHolderChanged(this.previousSelected);
            notifyViewHolderChanged(dayViewHolder);
            this.previousSelected = dayViewHolder;
            if (AccessibilityUtil.getInstance(dayViewHolder.itemView.getContext()).isVoiceOverEnabled()) {
                MonthCellRecyclerView.this.selectionManager.onNonInteractiveDateClicked();
            }
        }

        public int getItemCount() {
            return MonthCellRecyclerView.this.monthModel.getTotalDaysShown();
        }

        private void notifyViewHolderChanged(final RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                MonthCellRecyclerView.this.handler.post(new ViewHolderNotify(viewHolder, MonthCellRecyclerView.this.getAdapter()));
            }
        }

        private String getAccessibilityLabel(Calendar date) {
            return MonthCellRecyclerView.this.accessibleDateFormatter.format(date.getTime());
        }

        private String getAccessibilitySuffixLabel(Calendar date) {
            if (MonthCellRecyclerView.this.dateAccessibilitySuffixProvider != null) {
                return MonthCellRecyclerView.this.dateAccessibilitySuffixProvider.getAccessibilitySuffix(date);
            }
            return "";
        }
    }

    private static class ViewHolderNotify implements Runnable {
        private final RecyclerView.Adapter adapter;
        private final RecyclerView.ViewHolder viewHolder;

        ViewHolderNotify(final RecyclerView.ViewHolder viewHolder, final RecyclerView.Adapter adapter) {
            this.viewHolder = viewHolder;
            this.adapter = adapter;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.viewHolder.getAdapterPosition() != -1) {
                this.adapter.notifyItemChanged(this.viewHolder.getAdapterPosition());
            }
        }
    }
}
