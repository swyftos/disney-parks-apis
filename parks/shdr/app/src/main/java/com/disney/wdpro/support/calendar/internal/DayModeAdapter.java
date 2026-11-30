package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class DayModeAdapter extends RecyclerView.Adapter {
    private static int debounceInterval;
    private final SimpleDateFormat accessibleDateFormatter;
    private CalendarCategoryAdapter calendarCategoryAdapter;
    private final List<CalendarCategory> calendarCategoryList;
    private final Context context;
    private final SimpleDateFormat dateHeaderFormatter;
    private final SimpleDateFormat dateNumberFormatter;
    private final DateRange dateRange;
    private DateSelectionHandler dateSelectionHandler;
    private final CalendarCategory defaultCalendarCategory;
    private final int itemCount;
    private DisneyCalendarView.OnDateSelectedListener onDateSelectedListener;
    private Calendar selectedDate;

    interface DateSelectionHandler {
        void onDayViewSelected(View view, Calendar calendar);

        void scrollToDate(Calendar calendar);
    }

    class DayViewHolder extends RecyclerView.ViewHolder {
        CalendarCategory calendarCategory;
        Calendar calendarDate;
        TextView dayName;
        TextView dayNumber;

        DayViewHolder(View view) {
            super(view);
            this.dayName = (TextView) view.findViewById(R.id.calendar_day_name);
            this.dayNumber = (TextView) view.findViewById(R.id.calendar_day_number);
        }

        Calendar getCalendarDate() {
            return (Calendar) this.calendarDate.clone();
        }
    }

    public DayModeAdapter(Context context, DateRange dateRange, CalendarConfiguration calendarConfiguration) {
        this.context = context;
        this.dateRange = dateRange;
        this.calendarCategoryList = calendarConfiguration.getCalendarCategoryList();
        Locale locale = calendarConfiguration.getLocale();
        TimeZone timeZone = calendarConfiguration.getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getResources().getString(calendarConfiguration.getDayModeDateHeaderFormatId()), locale);
        this.dateHeaderFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(context.getResources().getString(calendarConfiguration.getDateFormatId()), locale);
        this.dateNumberFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(context.getResources().getString(calendarConfiguration.getAccessibleDateFormatId()), locale);
        this.accessibleDateFormatter = simpleDateFormat3;
        simpleDateFormat3.setTimeZone(timeZone);
        this.calendarCategoryAdapter = calendarConfiguration.getAdapter();
        this.defaultCalendarCategory = calendarConfiguration.getDefaultCalendarCategory();
        this.itemCount = DisneyCalendarUtils.calculateDaysBetween(dateRange.getStart(), dateRange.getEnd()) + 1;
        debounceInterval = context.getResources().getInteger(R.integer.debounce_interval);
    }

    private int getCategoryColor(CalendarCategory calendarCategory) {
        int boxBackground;
        return (calendarCategory == null || (boxBackground = calendarCategory.getBoxBackground()) == -1 || !DisneyCalendarUtils.isColorResource(this.context, boxBackground)) ? R.color.calendar_day_date_background : boxBackground;
    }

    private CalendarCategory getDayCategory(Calendar calendar) {
        if (this.calendarCategoryAdapter != null) {
            for (CalendarCategory calendarCategory : this.calendarCategoryList) {
                Iterator<DateRange> it = this.calendarCategoryAdapter.getDateRangeListForCategory(calendarCategory.getCalendarCategoryInformation()).iterator();
                while (it.hasNext()) {
                    if (DisneyCalendarUtils.isDateInRange(it.next(), calendar)) {
                        return calendarCategory;
                    }
                }
            }
        }
        return this.defaultCalendarCategory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean markSelectedDate(CalendarCategoryInformation calendarCategoryInformation, Calendar calendar, boolean z) {
        DisneyCalendarView.OnDateSelectedListener onDateSelectedListener;
        boolean zOnDateSelected = (!z || (onDateSelectedListener = this.onDateSelectedListener) == null) ? true : onDateSelectedListener.onDateSelected(calendar, calendarCategoryInformation);
        if (zOnDateSelected) {
            this.selectedDate = calendar;
            notifyDataSetChanged();
        }
        return zOnDateSelected;
    }

    private void setSelectedDateBackground(View view, int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(view.getHeight());
        shapeDrawable.setIntrinsicWidth(view.getHeight());
        shapeDrawable.getPaint().setColor(i);
        view.setBackground(shapeDrawable);
    }

    public void clearSelection(boolean z) {
        this.selectedDate = null;
        this.onDateSelectedListener.onSelectionCleared();
        if (z) {
            notifyDataSetChanged();
        }
    }

    int findPositionForDate(Calendar calendar) {
        if (this.dateRange.getStart().after(calendar)) {
            return 0;
        }
        return this.dateRange.getEnd().before(calendar) ? getItemCount() - 1 : DisneyCalendarUtils.calculateDaysBetween(this.dateRange.getStart(), calendar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemCount;
    }

    Calendar getSelectedDate() {
        return this.selectedDate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((DayViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(DayViewHolder dayViewHolder, int i) {
        int fontStyle;
        int selectionColor;
        boolean zIsSelectable;
        Calendar calendar = (Calendar) this.dateRange.getStart().clone();
        dayViewHolder.calendarDate = calendar;
        calendar.add(6, i);
        Date time = dayViewHolder.calendarDate.getTime();
        dayViewHolder.dayNumber.setText(this.dateNumberFormatter.format(time));
        dayViewHolder.dayName.setText(this.dateHeaderFormatter.format(time));
        final CalendarCategory dayCategory = getDayCategory(dayViewHolder.calendarDate);
        dayViewHolder.calendarCategory = dayCategory;
        int categoryColor = getCategoryColor(dayCategory);
        int i2 = R.color.calendar_day_date_background;
        ContentDescriptionBuilder contentDescriptionBuilderAppend = new ContentDescriptionBuilder(this.context).append(this.accessibleDateFormatter.format(time));
        boolean zIsTheSameDay = DisneyCalendarUtils.isTheSameDay(dayViewHolder.calendarDate, this.selectedDate);
        if (dayCategory != null) {
            zIsSelectable = dayCategory.isSelectable();
            selectionColor = dayCategory.getSelectionColor();
            fontStyle = dayCategory.getFontStyle();
        } else {
            fontStyle = -1;
            selectionColor = i2;
            zIsSelectable = true;
        }
        DisneyCalendarUtils.getDateSuffix(contentDescriptionBuilderAppend, zIsSelectable, zIsTheSameDay);
        dayViewHolder.itemView.setContentDescription(contentDescriptionBuilderAppend.toString());
        if (zIsTheSameDay) {
            setSelectedDateBackground(dayViewHolder.dayNumber, ContextCompat.getColor(this.context, selectionColor));
            ViewUtil.setTextAppearance(dayViewHolder.dayNumber, R.style.CalendarDaySelectedDate);
        } else {
            dayViewHolder.dayNumber.setBackgroundColor(ContextCompat.getColor(this.context, categoryColor));
            ViewUtil.setTextAppearance(dayViewHolder.dayNumber, fontStyle);
        }
        dayViewHolder.dayNumber.setTextSize(0, this.context.getResources().getDimension(R.dimen.calendar_day_mode_cell_text_size));
        final Calendar calendar2 = dayViewHolder.calendarDate;
        dayViewHolder.itemView.setOnClickListener(new DebouncedOnClickListener(debounceInterval) { // from class: com.disney.wdpro.support.calendar.internal.DayModeAdapter.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                CalendarCategoryInformation calendarCategoryInformation;
                CalendarCategory calendarCategory = dayCategory;
                if (calendarCategory == null) {
                    calendarCategoryInformation = null;
                } else {
                    if (!calendarCategory.isSelectable() && DayModeAdapter.this.onDateSelectedListener != null) {
                        DayModeAdapter.this.onDateSelectedListener.onNonSelectableDateTapped();
                        return;
                    }
                    calendarCategoryInformation = dayCategory.getCalendarCategoryInformation();
                }
                if (DayModeAdapter.this.markSelectedDate(calendarCategoryInformation, calendar2, true)) {
                    DayModeAdapter.this.dateSelectionHandler.onDayViewSelected(view, calendar2);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DayViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new DayViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.calendar_day_layout, viewGroup, false));
    }

    void setDateSelectionHandler(DateSelectionHandler dateSelectionHandler) {
        this.dateSelectionHandler = dateSelectionHandler;
    }

    public void setOnDateSelectedListener(DisneyCalendarView.OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }

    void setSelectedDate(Calendar calendar, boolean z) {
        if (calendar != null) {
            CalendarCategory dayCategory = getDayCategory(calendar);
            if (dayCategory != null && !dayCategory.isSelectable()) {
                this.selectedDate = null;
                notifyDataSetChanged();
            } else {
                this.selectedDate = calendar;
                if (markSelectedDate(dayCategory != null ? dayCategory.getCalendarCategoryInformation() : null, calendar, z)) {
                    this.dateSelectionHandler.scrollToDate(calendar);
                }
            }
        }
    }
}
