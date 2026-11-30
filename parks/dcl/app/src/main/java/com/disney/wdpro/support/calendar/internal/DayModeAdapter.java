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
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$style;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.disney.wdpro.support.util.ViewUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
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
    private Calendar selectedDate;

    interface DateSelectionHandler {
        void onDayViewSelected(View dayView);
    }

    Calendar getSelectedDate() {
        return this.selectedDate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DayViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new DayViewHolder(LayoutInflater.from(parent.getContext()).inflate(R$layout.calendar_day_layout, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final DayViewHolder holder, int position) {
        int fontStyle;
        int selectionColor;
        boolean zIsSelectable;
        Calendar calendar = (Calendar) this.dateRange.getStart().clone();
        holder.calendarDate = calendar;
        calendar.add(6, position);
        Date time = holder.calendarDate.getTime();
        holder.dayNumber.setText(this.dateNumberFormatter.format(time));
        holder.dayName.setText(this.dateHeaderFormatter.format(time));
        final CalendarCategory dayCategory = getDayCategory(holder.calendarDate);
        holder.calendarCategory = dayCategory;
        int categoryColor = getCategoryColor(dayCategory);
        int i = R$color.calendar_day_date_background;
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
            ViewUtil.setTextAppearance(holder.dayNumber, R$style.CalendarDaySelectedDate);
        } else {
            holder.dayNumber.setBackgroundColor(ContextCompat.getColor(this.context, categoryColor));
            ViewUtil.setTextAppearance(holder.dayNumber, fontStyle);
        }
        holder.dayNumber.setTextSize(0, this.context.getResources().getDimension(R$dimen.calendar_day_mode_cell_text_size));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.DayModeAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onBindViewHolder$0(dayCategory, holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(CalendarCategory calendarCategory, DayViewHolder dayViewHolder, View view) {
        CalendarCategoryInformation calendarCategoryInformation;
        if (calendarCategory != null) {
            calendarCategory.isSelectable();
            calendarCategoryInformation = calendarCategory.getCalendarCategoryInformation();
        } else {
            calendarCategoryInformation = null;
        }
        if (view == null || !markSelectedDate(calendarCategoryInformation, dayViewHolder.calendarDate, true)) {
            return;
        }
        this.dateSelectionHandler.onDayViewSelected(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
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
        return (calendarCategory == null || (boxBackground = calendarCategory.getBoxBackground()) == -1 || !DisneyCalendarUtils.isColorResource(this.context, boxBackground)) ? R$color.calendar_day_date_background : boxBackground;
    }

    private boolean markSelectedDate(CalendarCategoryInformation calendarCategoryInformation, Calendar calendarDate, boolean callOnDateSelectedListener) {
        this.selectedDate = calendarDate;
        notifyDataSetChanged();
        return true;
    }

    class DayViewHolder extends RecyclerView.ViewHolder {
        CalendarCategory calendarCategory;
        Calendar calendarDate;
        TextView dayName;
        TextView dayNumber;

        DayViewHolder(View itemView) {
            super(itemView);
            this.dayName = (TextView) itemView.findViewById(R$id.calendar_day_name);
            this.dayNumber = (TextView) itemView.findViewById(R$id.calendar_day_number);
        }
    }
}
