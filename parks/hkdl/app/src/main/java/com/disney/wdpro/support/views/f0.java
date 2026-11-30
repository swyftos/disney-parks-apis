package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class f0 implements RecyclerView.u {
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

    public f0(Context context, b bVar) {
        this(context, bVar, context.getResources().getInteger(j70.h.recycler_item_click_interval));
    }

    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
    }

    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int iX0;
        View viewI0 = recyclerView.i0(motionEvent.getX(), motionEvent.getY());
        if (viewI0 == null || this.itemClickListener == null || !this.gestureDetector.onTouchEvent(motionEvent) || !this.debounceClick.a(recyclerView) || (iX0 = recyclerView.x0(viewI0)) < 0) {
            return false;
        }
        this.itemClickListener.a(viewI0, iX0);
        return false;
    }

    public void c(boolean z) {
    }

    public f0(Context context, b bVar, long j) {
        this(new GestureDetector(context, new a()), bVar);
        this.debounceClick = new m(j);
    }

    f0(GestureDetector gestureDetector, b bVar) {
        this.gestureDetector = gestureDetector;
        this.itemClickListener = bVar;
    }
}
