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
import i90.g;
import i90.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y90.i;
import y90.l;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
class RadialViewGroup extends ConstraintLayout {
    private final Runnable a;
    private int b;
    private i c;

    public RadialViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c(List<View> list, androidx.constraintlayout.widget.c cVar, int i) {
        Iterator<View> it = list.iterator();
        float size = BitmapDescriptorFactory.HUE_RED;
        while (it.hasNext()) {
            cVar.u(it.next().getId(), g.c, i, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable d() {
        i iVar = new i();
        this.c = iVar;
        iVar.f0(new l(0.5f));
        this.c.i0(ColorStateList.valueOf(-1));
        return this.c;
    }

    private static boolean h(View view) {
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

    int e(int i) {
        int i2 = this.b;
        return i == 2 ? Math.round(i2 * 0.66f) : i2;
    }

    public int f() {
        return this.b;
    }

    public void g(int i) {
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
            if (childAt.getId() != g.c && !h(childAt)) {
                int i2 = (Integer) childAt.getTag(g.m);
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
            c((List) entry.getValue(), cVar, e(((Integer) entry.getKey()).intValue()));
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
        LayoutInflater.from(context).inflate(i90.i.k, (ViewGroup) this);
        setBackground(d());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.L5, i, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.M5, 0);
        this.a = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
