package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.support.adapter.d;
import com.google.common.base.s;
import com.google.common.collect.n1;
import f80.b;
import h70.g;
import h70.i;
import h70.l;
import h70.m;
import h70.n;
import h70.p;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DisneyHeaderTabLayout extends LinearLayout {

    @Inject
    public o crashHelper;
    private boolean defaultBehavior;
    private DisneyTabLayout tabLayout;
    private List<b> tabs;
    private float tabsDrawableIconHeight;
    private float tabsDrawableIconWidth;
    private Toolbar toolbar;
    private ViewPager viewPager;

    public DisneyHeaderTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        if (getContext().getApplicationContext() instanceof p) {
            ((p) getContext().getApplicationContext()).q().d(this);
        }
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i.disney_header_tab_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(g.toolbar_title);
        this.viewPager = findViewById(g.view_pager);
        this.tabLayout = (DisneyTabLayout) findViewById(g.tab_content_layout);
        this.toolbar = findViewById(g.toolbar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.disneyHeaderTabLayout, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(n.disneyHeaderTabLayout_title);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.disneyHeaderTabLayout_tab_height, 0);
        this.tabsDrawableIconHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.disneyHeaderTabLayout_tab_drawable_icon_height, -1);
        this.tabsDrawableIconWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.disneyHeaderTabLayout_tab_drawable_icon_width, -1);
        int i2 = typedArrayObtainStyledAttributes.getInt(n.disneyHeaderTabLayout_tab_gravity, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(n.disneyHeaderTabLayout_tab_mode, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.disneyHeaderTabLayout_selected_style, m.TabsTextAppearance);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.disneyHeaderTabLayout_unselected_style, m.TabsTextAppearance);
        this.tabLayout.setTabSelectedStyle(resourceId);
        this.tabLayout.setTabUnselectedStyle(resourceId2);
        this.tabLayout.setTabGravity(i2);
        this.tabLayout.setTabMode(i3);
        if (dimensionPixelSize > 0.0f) {
            this.tabLayout.getLayoutParams().height = (int) dimensionPixelSize;
        } else if (this.tabsDrawableIconWidth == -1.0f && this.tabsDrawableIconHeight == -1.0f) {
            this.defaultBehavior = true;
        }
        if (TextUtils.isEmpty(string)) {
            this.toolbar.setVisibility(8);
            return;
        }
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(n.disneyHeaderTabLayout_title_text_appearance, m.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        textView.setText(string);
        textView.setTextAppearance(resourceId3);
    }

    private void b(FragmentManager fragmentManager, int i) {
        d dVar = new d(fragmentManager);
        for (b bVar : this.tabs) {
            String strC = bVar.c() != null ? bVar.c() : getContext().getString(bVar.d());
            Fragment fragmentA = bVar.a();
            if (TextUtils.isEmpty(strC)) {
                strC = "";
            }
            dVar.add(fragmentA, strC);
        }
        this.viewPager.setAdapter(dVar);
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.c(this.tabs, this.defaultBehavior, this.tabsDrawableIconHeight, this.tabsDrawableIconWidth);
        this.viewPager.setCurrentItem(i);
    }

    public void c(List<b> list, FragmentManager fragmentManager, int i) {
        boolean z = false;
        s.e((list == null || list.isEmpty()) ? false : true, "There must be at least one tab.");
        if (i < list.size() && i >= 0) {
            z = true;
        }
        s.e(z, "You cannot select a position greater than the number of tabs, or less than zero.");
        this.tabs = list;
        b(fragmentManager, i);
    }

    public Toolbar getToolbar() {
        return this.toolbar;
    }

    public void setCurrentTab(int i) {
        if (i < this.tabs.size() && i >= 0) {
            this.viewPager.setCurrentItem(i);
            return;
        }
        Exception exc = new Exception(com.disney.wdpro.commons.utils.m.a(getContext().getString(l.disney_tab_layout_index_outofbounds_exception)), new IndexOutOfBoundsException());
        com.disney.wdpro.commons.utils.m.a(getContext().getString(l.disney_tab_layout_index_outofbounds_exception));
        this.crashHelper.recordHandledException(exc);
    }

    public void setOnPageChangeListener(ViewPager.j jVar) {
        this.viewPager.addOnPageChangeListener(jVar);
    }

    public DisneyHeaderTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tabs = n1.i();
        a(context, attributeSet, i);
    }
}
