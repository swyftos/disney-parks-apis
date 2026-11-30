package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import j70.m;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class c extends RecyclerView.h<b> {
    private final SimpleDateFormat accessibleDateFormatter;
    private com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private final List<x70.a> calendarCategoryList;
    private final Context context;
    private final SimpleDateFormat dateHeaderFormatter;
    private final SimpleDateFormat dateNumberFormatter;
    private final x70.e dateRange;
    private a dateSelectionHandler;
    private final x70.a defaultCalendarCategory;
    private final int itemCount;
    private DisneyCalendarView.e onDateSelectedListener;
    private Calendar selectedDate;

    interface a {
        void a(Calendar calendar);

        void j(View view);
    }

    class b extends RecyclerView.f0 {
        x70.a calendarCategory;
        Calendar calendarDate;
        TextView dayName;
        TextView dayNumber;

        b(View view) {
            super(view);
            this.dayName = (TextView) view.findViewById(j70.g.calendar_day_name);
            this.dayNumber = (TextView) view.findViewById(j70.g.calendar_day_number);
        }

        Calendar f() {
            return (Calendar) this.calendarDate.clone();
        }
    }

    public c(Context context, x70.e eVar, u70.c cVar) {
        this.context = context;
        this.dateRange = eVar;
        this.calendarCategoryList = cVar.c();
        Locale locale = cVar.getLocale();
        TimeZone timeZoneO = cVar.o();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getResources().getString(cVar.p()), locale);
        this.dateHeaderFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZoneO);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(context.getResources().getString(cVar.a()), locale);
        this.dateNumberFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZoneO);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(context.getResources().getString(cVar.y()), locale);
        this.accessibleDateFormatter = simpleDateFormat3;
        simpleDateFormat3.setTimeZone(timeZoneO);
        this.calendarCategoryAdapter = cVar.d();
        this.defaultCalendarCategory = cVar.u();
        this.itemCount = t70.c.a(eVar.b(), eVar.a()) + 1;
    }

    private int L(x70.a aVar) {
        int iA;
        return (aVar == null || (iA = aVar.a()) == -1 || !t70.c.c(this.context, iA)) ? j70.c.calendar_day_date_background : iA;
    }

    private x70.a M(Calendar calendar) {
        if (this.calendarCategoryAdapter != null) {
            for (x70.a aVar : this.calendarCategoryList) {
                Iterator<x70.e> it = this.calendarCategoryAdapter.b(aVar.b()).iterator();
                while (it.hasNext()) {
                    if (t70.c.d(it.next(), calendar)) {
                        return aVar;
                    }
                }
            }
        }
        return this.defaultCalendarCategory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(x70.a aVar, b bVar, View view) {
        x70.c cVarB;
        DisneyCalendarView.e eVar;
        if (aVar == null) {
            cVarB = null;
        } else {
            if (!aVar.f() && (eVar = this.onDateSelectedListener) != null) {
                eVar.b();
                return;
            }
            cVarB = aVar.b();
        }
        if (view == null || !P(cVarB, bVar.calendarDate, true)) {
            return;
        }
        this.dateSelectionHandler.j(view);
    }

    private boolean P(x70.c cVar, Calendar calendar, boolean z) {
        DisneyCalendarView.e eVar;
        boolean zC = (!z || (eVar = this.onDateSelectedListener) == null) ? true : eVar.c(calendar, cVar);
        if (zC) {
            this.selectedDate = calendar;
            notifyDataSetChanged();
        }
        return zC;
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
        this.onDateSelectedListener.e();
        if (z) {
            notifyDataSetChanged();
        }
    }

    int K(Calendar calendar) {
        if (this.dateRange.b().after(calendar)) {
            return 0;
        }
        return this.dateRange.a().before(calendar) ? getItemCount() - 1 : t70.c.a(this.dateRange.b(), calendar);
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
        final x70.a aVarM = M(bVar.calendarDate);
        bVar.calendarCategory = aVarM;
        int iL = L(aVarM);
        int i2 = j70.c.calendar_day_date_background;
        k70.d dVarE = new k70.d(this.context).e(this.accessibleDateFormatter.format(time));
        boolean zE = t70.c.e(bVar.calendarDate, this.selectedDate);
        if (aVarM != null) {
            zF = aVarM.f();
            iE = aVarM.e();
            iC = aVarM.c();
        } else {
            iC = -1;
            iE = i2;
            zF = true;
        }
        t70.c.b(dVarE, zF, zE);
        ((RecyclerView.f0) bVar).itemView.setContentDescription(dVarE.toString());
        if (zE) {
            V(bVar.dayNumber, androidx.core.content.a.getColor(this.context, iE));
            b0.w(bVar.dayNumber, m.CalendarDaySelectedDate);
        } else {
            bVar.dayNumber.setBackgroundColor(androidx.core.content.a.getColor(this.context, iL));
            b0.w(bVar.dayNumber, iC);
        }
        bVar.dayNumber.setTextSize(0, this.context.getResources().getDimension(j70.d.calendar_day_mode_cell_text_size));
        ((RecyclerView.f0) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.O(aVarM, bVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(j70.i.calendar_day_layout, viewGroup, false));
    }

    void S(a aVar) {
        this.dateSelectionHandler = aVar;
    }

    public void T(DisneyCalendarView.e eVar) {
        this.onDateSelectedListener = eVar;
    }

    void U(Calendar calendar, boolean z) {
        if (calendar != null) {
            x70.a aVarM = M(calendar);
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
