package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R$integer;

/* JADX INFO: loaded from: classes3.dex */
public class RecyclerItemClickListener implements RecyclerView.OnItemTouchListener {
    private DebounceClick debounceClick;
    private final GestureDetector gestureDetector;
    private final OnItemClickListener itemClickListener;

    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView view, MotionEvent motionEvent) {
    }

    public RecyclerItemClickListener(Context context, OnItemClickListener itemClickListener) {
        this(context, itemClickListener, context.getResources().getInteger(R$integer.recycler_item_click_interval));
    }

    public RecyclerItemClickListener(Context context, OnItemClickListener itemClickListener, long minimumInterval) {
        this(new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.disney.wdpro.support.views.RecyclerItemClickListener.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent e) {
                return true;
            }
        }), itemClickListener);
        this.debounceClick = new DebounceClick(minimumInterval);
    }

    RecyclerItemClickListener(GestureDetector gestureDetector, OnItemClickListener itemClickListener) {
        this.gestureDetector = gestureDetector;
        this.itemClickListener = itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView view, MotionEvent e) {
        int childAdapterPosition;
        View viewFindChildViewUnder = view.findChildViewUnder(e.getX(), e.getY());
        if (viewFindChildViewUnder == null || this.itemClickListener == null || !this.gestureDetector.onTouchEvent(e) || !this.debounceClick.debounceClick(view) || (childAdapterPosition = view.getChildAdapterPosition(viewFindChildViewUnder)) < 0) {
            return false;
        }
        this.itemClickListener.onItemClick(viewFindChildViewUnder, childAdapterPosition);
        return false;
    }
}
