package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class g0 implements RecyclerView.u {
    private m debounceClick;
    private final GestureDetector gestureDetector;
    private final b itemClickListener;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    public interface b {
        void a(View view, int i);
    }

    public g0(Context context, b bVar) {
        this(context, bVar, context.getResources().getInteger(h70.h.recycler_item_click_interval));
    }

    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int childAdapterPosition;
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
        if (viewFindChildViewUnder == null || this.itemClickListener == null || !this.gestureDetector.onTouchEvent(motionEvent) || !this.debounceClick.a(recyclerView) || (childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder)) < 0) {
            return false;
        }
        this.itemClickListener.a(viewFindChildViewUnder, childAdapterPosition);
        return false;
    }

    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }

    public g0(Context context, b bVar, long j) {
        this(new GestureDetector(context, new a()), bVar);
        this.debounceClick = new m(j);
    }

    g0(GestureDetector gestureDetector, b bVar) {
        this.gestureDetector = gestureDetector;
        this.itemClickListener = bVar;
    }
}
