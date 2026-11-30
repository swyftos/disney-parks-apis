package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class MonthCellRecyclerView extends RecyclerView {
    private boolean accessibilityCategoryNameEnabled;
    private SimpleDateFormat accessibleDateFormatter;
    private SimpleDateFormat dateFormatter;
    private final String[] dayLabels;
    private Handler handler;
    private g monthCellStyleFactory;
    private j monthModel;
    private MonthModeRecyclerView.d selectionManager;

    /* JADX INFO: Access modifiers changed from: private */
    class a extends RecyclerView.h<d> {
        private RecyclerView.f0 previousSelected;

        a() {
            setHasStableIds(true);
        }

        private String J(Calendar calendar) {
            return MonthCellRecyclerView.this.accessibleDateFormatter.format(calendar.getTime());
        }

        private String K(Calendar calendar) {
            MonthCellRecyclerView.g2(MonthCellRecyclerView.this);
            return "";
        }

        private boolean L(int i) {
            return i < 7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void M(d dVar, View view) {
            if (view.isSelected()) {
                return;
            }
            MonthCellRecyclerView.this.r2(MonthCellRecyclerView.this.monthModel.a(MonthCellRecyclerView.this.getLayoutManager().getPosition(dVar.monthCellView)), true);
            N(this.previousSelected);
            N(dVar);
            this.previousSelected = dVar;
            if (v80.b.k(((RecyclerView.f0) dVar).itemView.getContext()).o()) {
                MonthCellRecyclerView.this.selectionManager.d();
            }
        }

        private void N(RecyclerView.f0 f0Var) {
            if (f0Var != null) {
                MonthCellRecyclerView.this.handler.post(new b(f0Var, MonthCellRecyclerView.this.getAdapter()));
            }
        }

        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(d dVar, int i) {
            final d dVar2;
            if (!L(i)) {
                Calendar calendarA = MonthCellRecyclerView.this.monthModel.a(i);
                boolean zE = t70.c.e(calendarA, MonthCellRecyclerView.this.selectionManager.b());
                h hVarC = MonthCellRecyclerView.this.monthCellStyleFactory.c(MonthCellRecyclerView.this.monthModel, calendarA);
                dVar2 = dVar;
                dVar2.g(MonthCellRecyclerView.this.dateFormatter.format(calendarA.getTime()), J(calendarA), K(calendarA), MonthCellRecyclerView.this.accessibilityCategoryNameEnabled, hVarC, zE);
                MonthCellRecyclerView.l2(MonthCellRecyclerView.this);
                View.OnClickListener onClickListener = hVarC.k() ? new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.M(dVar2, view);
                    }
                } : null;
                dVar2.monthCellView.setOnClickListener(onClickListener);
            }
            dVar.f(MonthCellRecyclerView.this.dayLabels[i], MonthCellRecyclerView.this.monthCellStyleFactory.a());
            dVar2 = dVar;
            dVar2.monthCellView.setOnClickListener(onClickListener);
        }

        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(ViewGroup viewGroup, int i) {
            MonthCellRecyclerView.l2(MonthCellRecyclerView.this);
            return new d(new MonthCellView(viewGroup.getContext()));
        }

        public int getItemCount() {
            return MonthCellRecyclerView.this.monthModel.f();
        }

        public long getItemId(int i) {
            return i;
        }

        public int getItemViewType(int i) {
            return i < 7 ? 1 : 2;
        }
    }

    private static class b implements Runnable {
        private final RecyclerView.h adapter;
        private final RecyclerView.f0 viewHolder;

        b(RecyclerView.f0 f0Var, RecyclerView.h hVar) {
            this.viewHolder = f0Var;
            this.adapter = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.viewHolder.getAdapterPosition() != -1) {
                this.adapter.notifyItemChanged(this.viewHolder.getAdapterPosition());
            }
        }
    }

    public MonthCellRecyclerView(Context context) {
        this(context, null, 0);
    }

    static /* bridge */ /* synthetic */ u70.d g2(MonthCellRecyclerView monthCellRecyclerView) {
        monthCellRecyclerView.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ t70.a l2(MonthCellRecyclerView monthCellRecyclerView) {
        monthCellRecyclerView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(int i) {
        View childAt = getLayoutManager().getChildAt(this.monthModel.b(i));
        if (childAt != null) {
            childAt.sendAccessibilityEvent(8);
        }
    }

    public void g(Calendar calendar) {
        if (this.monthCellStyleFactory.c(this.monthModel, calendar).k()) {
            this.selectionManager.c(calendar);
        }
    }

    public Calendar getFirstDayOfMonth() {
        return this.monthModel.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o2(final int i, int i2) {
        postDelayed(new Runnable() { // from class: w70.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q2(i);
            }
        }, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p2(u70.c cVar, g gVar) {
        TimeZone timeZoneO = cVar.o();
        this.monthCellStyleFactory = gVar;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(cVar.a()), gVar.b());
        this.dateFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZoneO);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(cVar.y()), gVar.b());
        this.accessibleDateFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZoneO);
        cVar.I();
        cVar.v();
        this.accessibilityCategoryNameEnabled = cVar.J();
        if (cVar.B() == null) {
            s(new v70.a(getContext()));
            return;
        }
        Iterator<RecyclerView.p> it = cVar.B().iterator();
        while (it.hasNext()) {
            s(it.next());
        }
    }

    public void r2(Calendar calendar, boolean z) {
        if (this.monthCellStyleFactory.c(this.monthModel, calendar).k()) {
            this.selectionManager.e(calendar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s2(int i, int i2, boolean z, Calendar calendar, u70.c cVar) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(j70.d.calendar_view_separation_wide);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(j70.d.calendar_view_separation_thin);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(j70.d.calendar_month_separation);
        if (i == 0 || i == i2 - 1) {
            int i3 = i == 0 ? dimensionPixelSize3 * 4 : dimensionPixelSize3;
            if (i == i2 - 1) {
                dimensionPixelSize3 = z ? dimensionPixelSize3 * 2 : dimensionPixelSize3 * 4;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.setMargins(i3, 0, dimensionPixelSize3, 0);
            setLayoutParams(marginLayoutParams);
        }
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize);
        b0.t(getContext(), this, j70.d.calendar_month_border_width, j70.c.calendar_border_color, j70.d.button_radius);
        setImportantForAccessibility(2);
        j jVar = new j(calendar);
        this.monthModel = jVar;
        jVar.k(this.dayLabels, getResources().getString(cVar.F()), this.monthCellStyleFactory.b());
        getAdapter().notifyItemRangeChanged(1, this.monthModel.f(), (Object) null);
    }

    public void setSelectionManager(MonthModeRecyclerView.d dVar) {
        this.selectionManager = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MonthCellRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dayLabels = new String[7];
        this.handler = new Handler(Looper.getMainLooper());
        setLayoutManager(new GridLayoutManager(getContext(), 7));
        setAdapter(new a());
        setClipChildren(false);
        setClipToPadding(false);
    }
}
