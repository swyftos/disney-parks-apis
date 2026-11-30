package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.CalendarMonthCellViewAdapter;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public class MonthCellRecyclerView extends RecyclerView {
    private final String[] dayLabels;
    private Handler handler;
    private CalendarMonthCellViewAdapter monthCellViewAdapter;
    private MonthModel monthModel;

    /* JADX INFO: renamed from: -$$Nest$fgetmonthCellStyleFactory, reason: not valid java name */
    static /* bridge */ /* synthetic */ MonthCellStyleFactory m3833$$Nest$fgetmonthCellStyleFactory(MonthCellRecyclerView monthCellRecyclerView) {
        monthCellRecyclerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetselectionManager, reason: not valid java name */
    static /* bridge */ /* synthetic */ MonthModeRecyclerView.SelectionManager m3836$$Nest$fgetselectionManager(MonthCellRecyclerView monthCellRecyclerView) {
        monthCellRecyclerView.getClass();
        return null;
    }

    public void setSelectionManager(MonthModeRecyclerView.SelectionManager selectionManager) {
    }

    public MonthCellRecyclerView(Context context) {
        this(context, null, 0);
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

    public Calendar getFirstDayOfMonth() {
        return this.monthModel.getFirstDayOfMonth();
    }

    private class GridAdapter extends RecyclerView.Adapter<DayViewHolder> {
        private boolean isDayHeader(int position) {
            return position < 7;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return position < 7 ? 1 : 2;
        }

        GridAdapter() {
            setHasStableIds(true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public DayViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            if (MonthCellRecyclerView.this.monthCellViewAdapter == null) {
                return new DayViewHolder(new MonthCellView(parent.getContext()));
            }
            return MonthCellRecyclerView.this.monthCellViewAdapter.createMonthCellViewHolder(parent, viewType);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(final DayViewHolder holder, final int position) {
            if (isDayHeader(position)) {
                String str = MonthCellRecyclerView.this.dayLabels[position];
                MonthCellRecyclerView.m3833$$Nest$fgetmonthCellStyleFactory(MonthCellRecyclerView.this);
                throw null;
            }
            MonthCellRecyclerView.this.monthModel.getDate(position);
            MonthCellRecyclerView.m3836$$Nest$fgetselectionManager(MonthCellRecyclerView.this);
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return MonthCellRecyclerView.this.monthModel.getTotalDaysShown();
        }
    }
}
