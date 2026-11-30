package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import gb0.i;
import gb0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import qa0.g;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
class RadialViewGroup extends ConstraintLayout {
    private final Runnable a;
    private int b;
    private i c;

    public RadialViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(List<View> list, androidx.constraintlayout.widget.c cVar, int i) {
        Iterator<View> it = list.iterator();
        float size = BitmapDescriptorFactory.HUE_RED;
        while (it.hasNext()) {
            cVar.u(it.next().getId(), g.circle_center, i, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable c() {
        i iVar = new i();
        this.c = iVar;
        iVar.f0(new l(0.5f));
        this.c.i0(ColorStateList.valueOf(-1));
        return this.c;
    }

    private static boolean g(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.a);
            handler.post(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super/*android.view.ViewGroup*/.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        j();
    }

    int d(int i) {
        int i2 = this.b;
        return i == 2 ? Math.round(i2 * 0.66f) : i2;
    }

    public int e() {
        return this.b;
    }

    public void f(int i) {
        this.b = i;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void i() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != g.circle_center && !g(childAt)) {
                int i2 = (Integer) childAt.getTag(g.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            b((List) entry.getValue(), cVar, d(((Integer) entry.getKey()).intValue()));
        }
        cVar.i(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onFinishInflate() {
        super/*android.view.View*/.onFinishInflate();
        i();
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        j();
    }

    public void setBackgroundColor(int i) {
        this.c.i0(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadialViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(qa0.i.material_radial_view_group, (ViewGroup) this);
        setBackground(c());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.RadialViewGroup, i, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.RadialViewGroup_materialCircleRadius, 0);
        this.a = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
