package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$style;
import com.disney.wdpro.support.R$styleable;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DisneyTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {
    private boolean showGrayBar;
    private int tabSelectedStyle;
    private int tabUnselectedStyle;

    public void onTabReselected(TabLayout.Tab tab) {
    }

    public DisneyTabLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init(Context context, AttributeSet attrs, int defStyle) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.disneyTabLayout, defStyle, 0);
        this.tabSelectedStyle = typedArrayObtainStyledAttributes.getResourceId(R$styleable.disneyTabLayout_tab_selected_style, R$style.TabsTextAppearance);
        this.tabUnselectedStyle = typedArrayObtainStyledAttributes.getResourceId(R$styleable.disneyTabLayout_tab_unselected_style, R$style.TabsTextAppearance);
        this.showGrayBar = typedArrayObtainStyledAttributes.getBoolean(R$styleable.disneyTabLayout_tab_show_gray_bar, false);
        addOnTabSelectedListener(this);
    }

    public void setTabUnselectedStyle(int tabUnselectedStyle) {
        this.tabUnselectedStyle = tabUnselectedStyle;
    }

    public void setTabSelectedStyle(int tabSelectedStyle) {
        this.tabSelectedStyle = tabSelectedStyle;
    }

    public void onTabSelected(TabLayout.Tab tab) {
        if (tab.getCustomView() != null) {
            ((TextView) tab.getCustomView().findViewById(R$id.tab_text)).setTextAppearance(this.tabSelectedStyle);
        }
    }

    public void onTabUnselected(TabLayout.Tab tab) {
        if (tab.getCustomView() != null) {
            ((TextView) tab.getCustomView().findViewById(R$id.tab_text)).setTextAppearance(this.tabUnselectedStyle);
        }
    }
}
