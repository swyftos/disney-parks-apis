package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.google.common.annotations.VisibleForTesting;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class RecyclerItemClickListener implements RecyclerView.OnItemTouchListener {
    private DebounceClick debounceClick;
    private final GestureDetector gestureDetector;
    private final OnItemClickListener itemClickListener;

    public interface OnItemClickListener {
        void onItemClick(View view, int i);
    }

    public RecyclerItemClickListener(Context context, OnItemClickListener onItemClickListener) {
        this(context, onItemClickListener, context.getResources().getInteger(R.integer.recycler_item_click_interval));
    }

    public RecyclerItemClickListener(Context context, OnItemClickListener onItemClickListener, long j) {
        this(new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.disney.wdpro.support.views.RecyclerItemClickListener.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return true;
            }
        }), onItemClickListener);
        this.debounceClick = new DebounceClick(j);
    }

    @VisibleForTesting
    RecyclerItemClickListener(GestureDetector gestureDetector, OnItemClickListener onItemClickListener) {
        this.gestureDetector = gestureDetector;
        this.itemClickListener = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
        if (viewFindChildViewUnder == null || this.itemClickListener == null || !this.gestureDetector.onTouchEvent(motionEvent) || !this.debounceClick.debounceClick(recyclerView)) {
            return false;
        }
        this.itemClickListener.onItemClick(viewFindChildViewUnder, recyclerView.getChildAdapterPosition(viewFindChildViewUnder));
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
