package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class c extends RecyclerView.h<b> {
    private final SimpleDateFormat accessibleDateFormatter;
    private com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private final List<n70.a> calendarCategoryList;
    private final Context context;
    private final SimpleDateFormat dateHeaderFormatter;
    private final SimpleDateFormat dateNumberFormatter;
    private final n70.e dateRange;
    private a dateSelectionHandler;
    private final n70.a defaultCalendarCategory;
    private final int itemCount;
    private DisneyCalendarView.e onDateSelectedListener;
    private Calendar selectedDate;

    interface a {
        void a(Calendar calendar);

        void g(View view);
    }

    class b extends RecyclerView.g0 {
        n70.a calendarCategory;
        Calendar calendarDate;
        TextView dayName;
        TextView dayNumber;

        b(View view) {
            super(view);
            this.dayName = (TextView) view.findViewById(h70.g.calendar_day_name);
            this.dayNumber = (TextView) view.findViewById(h70.g.calendar_day_number);
        }

        Calendar c() {
            return (Calendar) this.calendarDate.clone();
        }
    }

    public c(Context context, n70.e eVar, com.disney.wdpro.support.calendar.configurations.g gVar) {
        this.context = context;
        this.dateRange = eVar;
        this.calendarCategoryList = gVar.getCalendarCategoryList();
        Locale locale = gVar.getLocale();
        TimeZone timeZone = gVar.getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getResources().getString(gVar.getDayModeDateHeaderFormatId()), locale);
        this.dateHeaderFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(context.getResources().getString(gVar.getDateFormatId()), locale);
        this.dateNumberFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(context.getResources().getString(gVar.getAccessibleDateFormatId()), locale);
        this.accessibleDateFormatter = simpleDateFormat3;
        simpleDateFormat3.setTimeZone(timeZone);
        this.calendarCategoryAdapter = gVar.getAdapter();
        this.defaultCalendarCategory = gVar.getDefaultCalendarCategory();
        this.itemCount = com.disney.wdpro.support.calendar.d.a(eVar.b(), eVar.a()) + 1;
    }

    private int L(n70.a aVar) {
        int iA;
        return (aVar == null || (iA = aVar.a()) == -1 || !com.disney.wdpro.support.calendar.d.c(this.context, iA)) ? h70.c.calendar_day_date_background : iA;
    }

    private n70.a M(Calendar calendar) {
        if (this.calendarCategoryAdapter != null) {
            for (n70.a aVar : this.calendarCategoryList) {
                Iterator<n70.e> it = this.calendarCategoryAdapter.getDateRangeListForCategory(aVar.b()).iterator();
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
    public /* synthetic */ void O(n70.a aVar, b bVar, View view) {
        n70.c cVarB;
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
        if (view == null || !P(cVarB, bVar.calendarDate, true)) {
            return;
        }
        this.dateSelectionHandler.g(view);
    }

    private boolean P(n70.c cVar, Calendar calendar, boolean z) {
        DisneyCalendarView.e eVar;
        boolean zOnDateSelected = (!z || (eVar = this.onDateSelectedListener) == null) ? true : eVar.onDateSelected(calendar, cVar);
        if (zOnDateSelected) {
            this.selectedDate = calendar;
            notifyDataSetChanged();
        }
        return zOnDateSelected;
    }

    private void V(View view, int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(view.getHeight());
        shapeDrawable.setIntrinsicWidth(view.getHeight());
        shapeDrawable.getPaint().setColor(i);
        view.setBackground(shapeDrawable);
    }

    public void J(boolean z) {
        this.selectedDate = null;
        this.onDateSelectedListener.onSelectionCleared();
        if (z) {
            notifyDataSetChanged();
        }
    }

    int K(Calendar calendar) {
        if (this.dateRange.b().after(calendar)) {
            return 0;
        }
        return this.dateRange.a().before(calendar) ? getItemCount() - 1 : com.disney.wdpro.support.calendar.d.a(this.dateRange.b(), calendar);
    }

    Calendar N() {
        return this.selectedDate;
    }

    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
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
        final n70.a aVarM = M(bVar.calendarDate);
        bVar.calendarCategory = aVarM;
        int iL = L(aVarM);
        int i2 = h70.c.calendar_day_date_background;
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(this.context).f(this.accessibleDateFormatter.format(time));
        boolean zE = com.disney.wdpro.support.calendar.d.e(bVar.calendarDate, this.selectedDate);
        if (aVarM != null) {
            zF = aVarM.f();
            iE = aVarM.e();
            iC = aVarM.c();
        } else {
            iC = -1;
            iE = i2;
            zF = true;
        }
        com.disney.wdpro.support.calendar.d.b(dVarF, zF, zE);
        ((RecyclerView.g0) bVar).itemView.setContentDescription(dVarF.toString());
        if (zE) {
            V(bVar.dayNumber, androidx.core.content.a.getColor(this.context, iE));
            e0.w(bVar.dayNumber, h70.m.CalendarDaySelectedDate);
        } else {
            bVar.dayNumber.setBackgroundColor(androidx.core.content.a.getColor(this.context, iL));
            e0.w(bVar.dayNumber, iC);
        }
        bVar.dayNumber.setTextSize(0, this.context.getResources().getDimension(h70.d.calendar_day_mode_cell_text_size));
        ((RecyclerView.g0) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.O(aVarM, bVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(h70.i.calendar_day_layout, viewGroup, false));
    }

    void S(a aVar) {
        this.dateSelectionHandler = aVar;
    }

    public void T(DisneyCalendarView.e eVar) {
        this.onDateSelectedListener = eVar;
    }

    void U(Calendar calendar, boolean z) {
        if (calendar != null) {
            n70.a aVarM = M(calendar);
            if (aVarM != null && !aVarM.f()) {
                this.selectedDate = null;
                notifyDataSetChanged();
            } else {
                this.selectedDate = calendar;
                if (P(aVarM != null ? aVarM.b() : null, calendar, z)) {
                    this.dateSelectionHandler.a(calendar);
                }
            }
        }
    }

    public int getItemCount() {
        return this.itemCount;
    }
}
