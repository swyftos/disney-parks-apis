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
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DayModeAdapter extends RecyclerView.Adapter<DayViewHolder> {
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
        void onDayViewSelected(View dayView);

        void scrollToDate(Calendar date);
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
    }

    public void setOnDateSelectedListener(DisneyCalendarView.OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }

    void setDateSelectionHandler(DateSelectionHandler dateSelectionHandler) {
        this.dateSelectionHandler = dateSelectionHandler;
    }

    Calendar getSelectedDate() {
        return this.selectedDate;
    }

    void setSelectedDate(Calendar selectedDate, boolean callOnDateSelectedListener) {
        if (selectedDate != null) {
            CalendarCategory dayCategory = getDayCategory(selectedDate);
            if (dayCategory != null && !dayCategory.isSelectable()) {
                this.selectedDate = null;
                notifyDataSetChanged();
            } else {
                this.selectedDate = selectedDate;
                if (markSelectedDate(dayCategory != null ? dayCategory.getCalendarCategoryInformation() : null, selectedDate, callOnDateSelectedListener)) {
                    this.dateSelectionHandler.scrollToDate(selectedDate);
                }
            }
        }
    }

    int findPositionForDate(Calendar date) {
        if (this.dateRange.getStart().after(date)) {
            return 0;
        }
        if (this.dateRange.getEnd().before(date)) {
            return getItemCount() - 1;
        }
        return DisneyCalendarUtils.calculateDaysBetween(this.dateRange.getStart(), date);
    }

    public void clearSelection(boolean shouldNotifyDataSetChanged) {
        this.selectedDate = null;
        this.onDateSelectedListener.onSelectionCleared();
        if (shouldNotifyDataSetChanged) {
            notifyDataSetChanged();
        }
    }

    public DayViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new DayViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.calendar_day_layout, parent, false));
    }

    public void onBindViewHolder(final DayViewHolder holder, int position) {
        int fontStyle;
        int selectionColor;
        boolean zIsSelectable;
        holder.calendarDate = (Calendar) this.dateRange.getStart().clone();
        holder.calendarDate.add(6, position);
        Date time = holder.calendarDate.getTime();
        holder.dayNumber.setText(this.dateNumberFormatter.format(time));
        holder.dayName.setText(this.dateHeaderFormatter.format(time));
        final CalendarCategory dayCategory = getDayCategory(holder.calendarDate);
        holder.calendarCategory = dayCategory;
        int categoryColor = getCategoryColor(dayCategory);
        int i = R.color.calendar_day_date_background;
        ContentDescriptionBuilder contentDescriptionBuilderAppend = new ContentDescriptionBuilder(this.context).append(this.accessibleDateFormatter.format(time));
        boolean zIsTheSameDay = DisneyCalendarUtils.isTheSameDay(holder.calendarDate, this.selectedDate);
        if (dayCategory != null) {
            zIsSelectable = dayCategory.isSelectable();
            selectionColor = dayCategory.getSelectionColor();
            fontStyle = dayCategory.getFontStyle();
        } else {
            fontStyle = -1;
            selectionColor = i;
            zIsSelectable = true;
        }
        DisneyCalendarUtils.getDateSuffix(contentDescriptionBuilderAppend, zIsSelectable, zIsTheSameDay);
        holder.itemView.setContentDescription(contentDescriptionBuilderAppend.toString());
        if (zIsTheSameDay) {
            setSelectedDateBackground(holder.dayNumber, ContextCompat.getColor(this.context, selectionColor));
            ViewUtil.setTextAppearance(holder.dayNumber, R.style.CalendarDaySelectedDate);
        } else {
            holder.dayNumber.setBackgroundColor(ContextCompat.getColor(this.context, categoryColor));
            ViewUtil.setTextAppearance(holder.dayNumber, fontStyle);
        }
        holder.dayNumber.setTextSize(0, this.context.getResources().getDimension(R.dimen.calendar_day_mode_cell_text_size));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.DayModeAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m34x7185833b(dayCategory, holder, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-disney-wdpro-support-calendar-internal-DayModeAdapter, reason: not valid java name */
    /* synthetic */ void m34x7185833b(CalendarCategory calendarCategory, DayViewHolder dayViewHolder, View view) {
        CalendarCategoryInformation calendarCategoryInformation;
        DisneyCalendarView.OnDateSelectedListener onDateSelectedListener;
        if (calendarCategory == null) {
            calendarCategoryInformation = null;
        } else {
            if (!calendarCategory.isSelectable() && (onDateSelectedListener = this.onDateSelectedListener) != null) {
                onDateSelectedListener.onNonSelectableDateTapped();
                return;
            }
            calendarCategoryInformation = calendarCategory.getCalendarCategoryInformation();
        }
        if (view == null || !markSelectedDate(calendarCategoryInformation, dayViewHolder.calendarDate, true)) {
            return;
        }
        this.dateSelectionHandler.onDayViewSelected(view);
    }

    public int getItemCount() {
        return this.itemCount;
    }

    private CalendarCategory getDayCategory(Calendar calendarDay) {
        if (this.calendarCategoryAdapter != null) {
            for (CalendarCategory calendarCategory : this.calendarCategoryList) {
                Iterator<DateRange> it = this.calendarCategoryAdapter.getDateRangeListForCategory(calendarCategory.getCalendarCategoryInformation()).iterator();
                while (it.hasNext()) {
                    if (DisneyCalendarUtils.isDateInRange(it.next(), calendarDay)) {
                        return calendarCategory;
                    }
                }
            }
        }
        return this.defaultCalendarCategory;
    }

    private void setSelectedDateBackground(View view, int color) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(view.getHeight());
        shapeDrawable.setIntrinsicWidth(view.getHeight());
        shapeDrawable.getPaint().setColor(color);
        view.setBackground(shapeDrawable);
    }

    private int getCategoryColor(CalendarCategory calendarCategory) {
        int boxBackground;
        return (calendarCategory == null || (boxBackground = calendarCategory.getBoxBackground()) == -1 || !DisneyCalendarUtils.isColorResource(this.context, boxBackground)) ? R.color.calendar_day_date_background : boxBackground;
    }

    private boolean markSelectedDate(CalendarCategoryInformation calendarCategoryInformation, Calendar calendarDate, boolean callOnDateSelectedListener) {
        DisneyCalendarView.OnDateSelectedListener onDateSelectedListener;
        boolean zOnDateSelected = (!callOnDateSelectedListener || (onDateSelectedListener = this.onDateSelectedListener) == null) ? true : onDateSelectedListener.onDateSelected(calendarDate, calendarCategoryInformation);
        if (zOnDateSelected) {
            this.selectedDate = calendarDate;
            notifyDataSetChanged();
        }
        return zOnDateSelected;
    }

    class DayViewHolder extends RecyclerView.ViewHolder {
        CalendarCategory calendarCategory;
        Calendar calendarDate;
        TextView dayName;
        TextView dayNumber;

        DayViewHolder(View itemView) {
            super(itemView);
            this.dayName = (TextView) itemView.findViewById(R.id.calendar_day_name);
            this.dayNumber = (TextView) itemView.findViewById(R.id.calendar_day_number);
        }

        Calendar getCalendarDate() {
            return (Calendar) this.calendarDate.clone();
        }
    }
}
