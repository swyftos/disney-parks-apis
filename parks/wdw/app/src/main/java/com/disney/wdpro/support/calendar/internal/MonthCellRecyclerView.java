package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.f0;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
public class MonthCellRecyclerView extends RecyclerView {
    public static final int DAY_VIEW_TYPE = 2;
    private static final int FIRST_LAST_MONTH_PADDING_FACTOR = 4;
    private static final int GRID_SIZE = 7;
    public static final int HEADER_VIEW_TYPE = 1;
    private static final int MESSAGE_VIEW_PADDING_FACTOR = 2;
    private boolean accessibilityCategoryNameEnabled;
    private SimpleDateFormat accessibleDateFormatter;
    private com.disney.wdpro.support.calendar.configurations.f dateAccessibilitySuffixProvider;
    private SimpleDateFormat dateFormatter;
    private final String[] dayLabels;
    private Handler handler;
    private i monthCellStyleFactory;
    private com.disney.wdpro.support.calendar.b monthCellViewAdapter;
    private s monthModel;
    private MonthModeRecyclerView.d selectionManager;

    /* JADX INFO: Access modifiers changed from: private */
    class a extends RecyclerView.h<e> {
        private RecyclerView.g0 previousSelected;

        a() {
            setHasStableIds(true);
        }

        private String c0(Calendar calendar) {
            return MonthCellRecyclerView.this.accessibleDateFormatter.format(calendar.getTime());
        }

        private String d0(Calendar calendar) {
            return MonthCellRecyclerView.this.dateAccessibilitySuffixProvider != null ? MonthCellRecyclerView.this.dateAccessibilitySuffixProvider.getAccessibilitySuffix(calendar) : "";
        }

        private boolean e0(int i) {
            return i < MonthCellRecyclerView.GRID_SIZE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f0(e eVar, View view) {
            if (view.isSelected()) {
                return;
            }
            MonthCellRecyclerView.this.w(MonthCellRecyclerView.this.monthModel.a(MonthCellRecyclerView.this.getLayoutManager().getPosition(eVar.monthCellView)), true);
            g0(this.previousSelected);
            g0(eVar);
            this.previousSelected = eVar;
            if (com.disney.wdpro.facility.flex.b.u(((RecyclerView.g0) eVar).itemView.getContext()).z()) {
                MonthCellRecyclerView.this.selectionManager.d();
            }
        }

        private void g0(RecyclerView.g0 g0Var) {
            if (g0Var != null) {
                MonthCellRecyclerView.this.handler.post(new b(g0Var, MonthCellRecyclerView.this.getAdapter()));
            }
        }

        public int getItemCount() {
            return MonthCellRecyclerView.this.monthModel.f();
        }

        public long getItemId(int i) {
            return i;
        }

        public int getItemViewType(int i) {
            return i < MonthCellRecyclerView.GRID_SIZE ? 1 : 2;
        }

        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(e eVar, int i) {
            final e eVar2;
            if (!e0(i)) {
                Calendar calendarA = MonthCellRecyclerView.this.monthModel.a(i);
                boolean zE = com.disney.wdpro.support.calendar.d.e(calendarA, MonthCellRecyclerView.this.selectionManager.b());
                k kVarC = MonthCellRecyclerView.this.monthCellStyleFactory.c(MonthCellRecyclerView.this.monthModel, calendarA);
                eVar2 = eVar;
                eVar2.bind(MonthCellRecyclerView.this.dateFormatter.format(calendarA.getTime()), c0(calendarA), d0(calendarA), MonthCellRecyclerView.this.accessibilityCategoryNameEnabled, kVarC, zE);
                if (MonthCellRecyclerView.this.monthCellViewAdapter != null) {
                    MonthCellRecyclerView.this.monthCellViewAdapter.onBindViewHolder(eVar2, calendarA, zE, kVarC);
                }
                View.OnClickListener onClickListener = kVarC.k() ? new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.internal.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.f0(eVar2, view);
                    }
                } : null;
                eVar2.monthCellView.setOnClickListener(onClickListener);
            }
            eVar.bind(MonthCellRecyclerView.this.dayLabels[i], MonthCellRecyclerView.this.monthCellStyleFactory.a());
            eVar2 = eVar;
            eVar2.monthCellView.setOnClickListener(onClickListener);
        }

        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public e onCreateViewHolder(ViewGroup viewGroup, int i) {
            return MonthCellRecyclerView.this.monthCellViewAdapter == null ? new e(new MonthCellView(viewGroup.getContext())) : MonthCellRecyclerView.this.monthCellViewAdapter.createMonthCellViewHolder(viewGroup, i);
        }
    }

    private static class b implements Runnable {
        private final RecyclerView.h adapter;
        private final RecyclerView.g0 viewHolder;

        b(RecyclerView.g0 g0Var, RecyclerView.h hVar) {
            this.viewHolder = g0Var;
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(int i) {
        View childAt = getLayoutManager().getChildAt(this.monthModel.b(i));
        if (childAt != null) {
            childAt.sendAccessibilityEvent(8);
        }
    }

    public void e(Calendar calendar) {
        if (this.monthCellStyleFactory.c(this.monthModel, calendar).k()) {
            this.selectionManager.c(calendar);
        }
    }

    public Calendar getFirstDayOfMonth() {
        return this.monthModel.c();
    }

    public void setSelectionManager(MonthModeRecyclerView.d dVar) {
        this.selectionManager = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void t(final int i, int i2) {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.g
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v(i);
            }
        }, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void u(com.disney.wdpro.support.calendar.configurations.e eVar, i iVar) {
        TimeZone timeZone = eVar.getTimeZone();
        this.monthCellStyleFactory = iVar;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(eVar.getDateFormatId()), iVar.b());
        this.dateFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(eVar.getAccessibleDateFormatId()), iVar.b());
        this.accessibleDateFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        this.monthCellViewAdapter = eVar.getMonthCellViewAdapter();
        this.dateAccessibilitySuffixProvider = eVar.getDateAccessibilitySuffixProvider();
        this.accessibilityCategoryNameEnabled = eVar.isAccessibilityCategoryNameEnabled();
        if (eVar.getItemDecorations() == null) {
            addItemDecoration(new m80.b(getContext()));
            return;
        }
        Iterator<RecyclerView.p> it = eVar.getItemDecorations().iterator();
        while (it.hasNext()) {
            addItemDecoration(it.next());
        }
    }

    public void w(Calendar calendar, boolean z) {
        if (this.monthCellStyleFactory.c(this.monthModel, calendar).k()) {
            this.selectionManager.e(calendar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x(int i, int i2, boolean z, Calendar calendar, com.disney.wdpro.support.calendar.configurations.e eVar) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(h80.d.calendar_view_separation_wide);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(h80.d.calendar_view_separation_thin);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(h80.d.calendar_month_separation);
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
        f0.y(getContext(), this, h80.d.calendar_month_border_width, h80.c.calendar_border_color, h80.d.button_radius);
        setImportantForAccessibility(2);
        s sVar = new s(calendar);
        this.monthModel = sVar;
        sVar.k(this.dayLabels, getResources().getString(eVar.getMonthModeDateHeaderFormatId()), this.monthCellStyleFactory.b());
        getAdapter().notifyItemRangeChanged(1, this.monthModel.f(), (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MonthCellRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dayLabels = new String[GRID_SIZE];
        this.handler = new Handler(Looper.getMainLooper());
        setLayoutManager(new GridLayoutManager(getContext(), GRID_SIZE));
        setAdapter(new a());
        setClipChildren(false);
        setClipToPadding(false);
    }
}
