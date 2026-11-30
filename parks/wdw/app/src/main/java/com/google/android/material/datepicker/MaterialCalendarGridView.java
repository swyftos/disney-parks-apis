package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.r0;
import java.util.Calendar;

/* JADX INFO: loaded from: classes30.dex */
final class MaterialCalendarGridView extends GridView {
    private final Calendar a;
    private final boolean b;

    class a extends androidx.core.view.a {
        a() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.s0((Object) null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter().m());
        } else if (i == 130) {
            setSelection(getAdapter().b());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    private View e(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    private static int f(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean g(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public l getAdapter() {
        return (l) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int iA;
        int iF;
        int iA2;
        int iF2;
        int width;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        l adapter = materialCalendarGridView.getAdapter();
        DateSelector<?> dateSelector = adapter.b;
        b bVar = adapter.d;
        int iMax = Math.max(adapter.b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(adapter.m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        for (x4.e<Long, Long> eVar : dateSelector.v1()) {
            Object obj = eVar.a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (eVar.b != null) {
                Long l = (Long) obj;
                long jLongValue = l.longValue();
                Long l2 = (Long) eVar.b;
                long jLongValue2 = l2.longValue();
                if (!g(item, item2, l, l2)) {
                    boolean zI = com.google.android.material.internal.o.i(materialCalendarGridView);
                    if (jLongValue < item.longValue()) {
                        iF = adapter.h(iMax) ? 0 : !zI ? materialCalendarGridView.e(iMax - 1).getRight() : materialCalendarGridView.e(iMax - 1).getLeft();
                        iA = iMax;
                    } else {
                        materialCalendarGridView.a.setTimeInMillis(jLongValue);
                        iA = adapter.a(materialCalendarGridView.a.get(5));
                        iF = f(materialCalendarGridView.e(iA));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iF2 = adapter.i(iMin) ? materialCalendarGridView.getWidth() : !zI ? materialCalendarGridView.e(iMin).getRight() : materialCalendarGridView.e(iMin).getLeft();
                        iA2 = iMin;
                    } else {
                        materialCalendarGridView.a.setTimeInMillis(jLongValue2);
                        iA2 = adapter.a(materialCalendarGridView.a.get(5));
                        iF2 = f(materialCalendarGridView.e(iA2));
                    }
                    int itemId = (int) adapter.getItemId(iA);
                    int i2 = iMax;
                    int i3 = iMin;
                    int itemId2 = (int) adapter.getItemId(iA2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View viewE = materialCalendarGridView.e(numColumns);
                        int top = viewE.getTop() + bVar.a.c();
                        l lVar = adapter;
                        int bottom = viewE.getBottom() - bVar.a.b();
                        if (zI) {
                            int i4 = iA2 > numColumns2 ? 0 : iF2;
                            width = numColumns > iA ? getWidth() : iF;
                            i = i4;
                        } else {
                            i = numColumns > iA ? 0 : iF;
                            width = iA2 > numColumns2 ? getWidth() : iF2;
                        }
                        canvas.drawRect(i, top, width, bottom, bVar.h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = lVar;
                    }
                    materialCalendarGridView = this;
                    iMax = i2;
                    iMin = i3;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            b(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1 || (selectedItemPosition >= getAdapter().b() && selectedItemPosition <= getAdapter().m())) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.b) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter().b()) {
            super.setSelection(getAdapter().b());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = r.i();
        if (i.v0(getContext())) {
            setNextFocusLeftId(qa0.g.cancel_button);
            setNextFocusRightId(qa0.g.confirm_button);
        }
        this.b = i.x0(getContext());
        r0.n0(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof l)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), l.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
