package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import j70.g;
import j70.m;
import j70.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DisneyTabLayout extends TabLayout implements TabLayout.d {
    private boolean showGrayBar;
    private int tabSelectedStyle;
    private int tabUnselectedStyle;

    public DisneyTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        X(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void X(Context context, AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.disneyTabLayout, i, 0);
        this.tabSelectedStyle = typedArrayObtainStyledAttributes.getResourceId(n.disneyTabLayout_tab_selected_style, m.TabsTextAppearance);
        this.tabUnselectedStyle = typedArrayObtainStyledAttributes.getResourceId(n.disneyTabLayout_tab_unselected_style, m.TabsTextAppearance);
        this.showGrayBar = typedArrayObtainStyledAttributes.getBoolean(n.disneyTabLayout_tab_show_gray_bar, false);
        h(this);
    }

    public void onTabReselected(TabLayout.f fVar) {
    }

    public void onTabSelected(TabLayout.f fVar) {
        if (fVar.e() != null) {
            ((TextView) fVar.e().findViewById(g.tab_text)).setTextAppearance(this.tabSelectedStyle);
        }
    }

    public void onTabUnselected(TabLayout.f fVar) {
        if (fVar.e() != null) {
            ((TextView) fVar.e().findViewById(g.tab_text)).setTextAppearance(this.tabUnselectedStyle);
        }
    }

    public void setTabSelectedStyle(int i) {
        this.tabSelectedStyle = i;
    }

    public void setTabUnselectedStyle(int i) {
        this.tabUnselectedStyle = i;
    }
}
