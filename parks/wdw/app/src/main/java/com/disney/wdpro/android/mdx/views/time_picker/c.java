package com.disney.wdpro.android.mdx.views.time_picker;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.drawable.StateListDrawable;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CheckBox;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.List;
import vk.g;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class c<T> extends RecyclerView.h<b> {
    private Activity mContext;
    private RecyclerView mRecyclerView;
    private InterfaceC0015c mTimeClickedListener;
    private int mSelectedIndex = -1;
    private List<d> mItems = q1.i();

    class a extends View.AccessibilityDelegate {
        final /* synthetic */ int val$position;

        a(int i) {
            this.val$position = i;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 32768) {
                c.this.k0(view, this.val$position);
            }
        }
    }

    class b extends RecyclerView.g0 {
        private View container;
        private CheckBox timeSelector;

        public b(View view) {
            super(view);
            this.container = view.findViewById(g.rb_reservation_time_container);
            this.timeSelector = (CheckBox) view.findViewById(g.rb_reservation_modify_time);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.views.time_picker.c$c, reason: collision with other inner class name */
    public interface InterfaceC0015c {
        void Z(Calendar calendar);
    }

    public c(Activity activity, RecyclerView recyclerView) {
        this.mContext = activity;
        this.mRecyclerView = recyclerView;
    }

    private void d0(View view, boolean z, String str, int i, int i2) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.mContext);
        if (z) {
            dVar.k(k.accessibility_checkbox_checked);
        }
        dVar.m(str).k(k.accessibility_radiobutton).j(i, i2);
        view.setContentDescription(dVar.toString());
    }

    private void e0(View view, String str) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.mContext);
        dVar.m(str);
        dVar.k(k.accessibility_checkbox_checked);
        view.announceForAccessibility(dVar.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(b bVar, View view) {
        int i = this.mSelectedIndex;
        if (i != -1) {
            this.mItems.get(i).f(false);
        }
        int adapterPosition = bVar.getAdapterPosition();
        this.mSelectedIndex = adapterPosition;
        d dVar = this.mItems.get(adapterPosition);
        dVar.f(true);
        notifyDataSetChanged();
        j0(bVar.container);
        InterfaceC0015c interfaceC0015c = this.mTimeClickedListener;
        if (interfaceC0015c != null) {
            interfaceC0015c.Z(dVar.d());
        }
        e0(view, dVar.c());
    }

    private void i0(View view, int i) {
        view.setAccessibilityDelegate(new a(i));
    }

    private void j0(View view) {
        k0(view, this.mSelectedIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(View view, int i) {
        LinearLayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager != null) {
            Display defaultDisplay = this.mContext.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mRecyclerView.getLayoutParams();
            int i2 = point.x;
            int leftDecorationWidth = layoutManager.getLeftDecorationWidth(view);
            layoutManager.scrollToPositionWithOffset(i, (((i2 - ((view.getWidth() + leftDecorationWidth) + leftDecorationWidth)) - (this.mRecyclerView.getPaddingLeft() + this.mRecyclerView.getPaddingRight())) - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) / 2);
        }
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final b bVar, int i) {
        d dVar = this.mItems.get(i);
        bVar.timeSelector.setText(dVar.c());
        bVar.timeSelector.setButtonDrawable(new StateListDrawable());
        bVar.timeSelector.setChecked(dVar.e());
        d0(bVar.container, dVar.e(), dVar.c(), i + 1, this.mItems.size());
        i0(bVar.container, i);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.views.time_picker.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.f0(bVar, view);
            }
        };
        bVar.container.setOnClickListener(onClickListener);
        bVar.timeSelector.setOnClickListener(onClickListener);
    }

    public int getItemCount() {
        return this.mItems.size();
    }

    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public c<T>.b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(this.mContext).inflate(i.view_reservation_modify_time, viewGroup, false));
    }

    public void l0(InterfaceC0015c interfaceC0015c) {
        this.mTimeClickedListener = interfaceC0015c;
    }

    public void setItems(List<d> list) {
        this.mSelectedIndex = -1;
        this.mItems = list;
        notifyDataSetChanged();
    }
}
