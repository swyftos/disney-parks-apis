package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.f0;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
public class c extends RecyclerView.h<b> {
    private final SimpleDateFormat accessibleDateFormatter;
    private com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private final List<n80.a> calendarCategoryList;
    private final Context context;
    private final SimpleDateFormat dateHeaderFormatter;
    private final SimpleDateFormat dateNumberFormatter;
    private final n80.e dateRange;
    private a dateSelectionHandler;
    private final n80.a defaultCalendarCategory;
    private final int itemCount;
    private DisneyCalendarView.e onDateSelectedListener;
    private Calendar selectedDate;

    interface a {
        void a(Calendar calendar);

        void g(View view);
    }

    class b extends RecyclerView.g0 {
        n80.a calendarCategory;
        Calendar calendarDate;
        TextView dayName;
        TextView dayNumber;

        b(View view) {
            super(view);
            this.dayName = (TextView) view.findViewById(h80.g.calendar_day_name);
            this.dayNumber = (TextView) view.findViewById(h80.g.calendar_day_number);
        }

        Calendar c() {
            return (Calendar) this.calendarDate.clone();
        }
    }

    public c(Context context, n80.e eVar, com.disney.wdpro.support.calendar.configurations.e eVar2) {
        this.context = context;
        this.dateRange = eVar;
        this.calendarCategoryList = eVar2.getCalendarCategoryList();
        Locale locale = eVar2.getLocale();
        TimeZone timeZone = eVar2.getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getResources().getString(eVar2.getDayModeDateHeaderFormatId()), locale);
        this.dateHeaderFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(context.getResources().getString(eVar2.getDateFormatId()), locale);
        this.dateNumberFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(context.getResources().getString(eVar2.getAccessibleDateFormatId()), locale);
        this.accessibleDateFormatter = simpleDateFormat3;
        simpleDateFormat3.setTimeZone(timeZone);
        this.calendarCategoryAdapter = eVar2.getAdapter();
        this.defaultCalendarCategory = eVar2.getDefaultCalendarCategory();
        this.itemCount = com.disney.wdpro.support.calendar.d.a(eVar.b(), eVar.a()) + 1;
    }

    private int e0(n80.a aVar) {
        int iA;
        return (aVar == null || (iA = aVar.a()) == -1 || !com.disney.wdpro.support.calendar.d.c(this.context, iA)) ? h80.c.calendar_day_date_background : iA;
    }

    private n80.a f0(Calendar calendar) {
        if (this.calendarCategoryAdapter != null) {
            for (n80.a aVar : this.calendarCategoryList) {
                Iterator<n80.e> it = this.calendarCategoryAdapter.getDateRangeListForCategory(aVar.b()).iterator();
                while (it.hasNext()) {
                    if (com.disney.wdpro.support.calendar.d.d(it.next(), calendar)) {
                        return aVar;
                    }
                }
            }
        }
        return this.defaultCalendarCategory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(n80.a aVar, b bVar, View view) {
        n80.c cVarB;
        DisneyCalendarView.e eVar;
        if (aVar == null) {
            cVarB = null;
        } else {
            if (!aVar.f() && (eVar = this.onDateSelectedListener) != null) {
                eVar.onNonSelectableDateTapped();
                return;
            }
            cVarB = aVar.b();
        }
        if (view == null || !i0(cVarB, bVar.calendarDate, true)) {
            return;
        }
        this.dateSelectionHandler.g(view);
    }

    private boolean i0(n80.c cVar, Calendar calendar, boolean z) {
        DisneyCalendarView.e eVar;
        boolean zOnDateSelected = (!z || (eVar = this.onDateSelectedListener) == null) ? true : eVar.onDateSelected(calendar, cVar);
        if (zOnDateSelected) {
            this.selectedDate = calendar;
            notifyDataSetChanged();
        }
        return zOnDateSelected;
    }

    private void o0(View view, int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(view.getHeight());
        shapeDrawable.setIntrinsicWidth(view.getHeight());
        shapeDrawable.getPaint().setColor(i);
        view.setBackground(shapeDrawable);
    }

    public void c0(boolean z) {
        this.selectedDate = null;
        this.onDateSelectedListener.onSelectionCleared();
        if (z) {
            notifyDataSetChanged();
        }
    }

    int d0(Calendar calendar) {
        if (this.dateRange.b().after(calendar)) {
            return 0;
        }
        return this.dateRange.a().before(calendar) ? getItemCount() - 1 : com.disney.wdpro.support.calendar.d.a(this.dateRange.b(), calendar);
    }

    Calendar g0() {
        return this.selectedDate;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final b bVar, int i) {
        int iC;
        int iE;
        boolean zF;
        Calendar calendar = (Calendar) this.dateRange.b().clone();
        bVar.calendarDate = calendar;
        calendar.add(6, i);
        Date time = bVar.calendarDate.getTime();
        bVar.dayNumber.setText(this.dateNumberFormatter.format(time));
        bVar.dayName.setText(this.dateHeaderFormatter.format(time));
        final n80.a aVarF0 = f0(bVar.calendarDate);
        bVar.calendarCategory = aVarF0;
        int iE0 = e0(aVarF0);
        int i2 = h80.c.calendar_day_date_background;
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(this.context).f(this.accessibleDateFormatter.format(time));
        boolean zE = com.disney.wdpro.support.calendar.d.e(bVar.calendarDate, this.selectedDate);
        if (aVarF0 != null) {
            zF = aVarF0.f();
            iE = aVarF0.e();
            iC = aVarF0.c();
        } else {
            iC = -1;
            iE = i2;
            zF = true;
        }
        com.disney.wdpro.support.calendar.d.b(dVarF, zF, zE);
        ((RecyclerView.g0) bVar).itemView.setContentDescription(dVarF.toString());
        if (zE) {
            o0(bVar.dayNumber, androidx.core.content.a.getColor(this.context, iE));
            f0.B(bVar.dayNumber, h80.m.CalendarDaySelectedDate);
        } else {
            bVar.dayNumber.setBackgroundColor(androidx.core.content.a.getColor(this.context, iE0));
            f0.B(bVar.dayNumber, iC);
        }
        bVar.dayNumber.setTextSize(0, this.context.getResources().getDimension(h80.d.calendar_day_mode_cell_text_size));
        ((RecyclerView.g0) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.h0(aVarF0, bVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(h80.i.calendar_day_layout, viewGroup, false));
    }

    void l0(a aVar) {
        this.dateSelectionHandler = aVar;
    }

    public void m0(DisneyCalendarView.e eVar) {
        this.onDateSelectedListener = eVar;
    }

    void n0(Calendar calendar, boolean z) {
        if (calendar != null) {
            n80.a aVarF0 = f0(calendar);
            if (aVarF0 != null && !aVarF0.f()) {
                this.selectedDate = null;
                notifyDataSetChanged();
            } else {
                this.selectedDate = calendar;
                if (i0(aVarF0 != null ? aVarF0.b() : null, calendar, z)) {
                    this.dateSelectionHandler.a(calendar);
                }
            }
        }
    }
}
