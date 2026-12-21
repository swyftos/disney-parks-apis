package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R$integer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RecyclerItemClickListener implements RecyclerView.OnItemTouchListener {
    private DebounceClick debounceClick;
    private final GestureDetector gestureDetector;
    private final OnItemClickListener itemClickListener;

    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }

    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }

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
