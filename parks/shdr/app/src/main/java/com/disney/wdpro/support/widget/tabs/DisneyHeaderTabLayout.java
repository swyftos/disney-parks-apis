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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.TabViewPagerAdapter;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyHeaderTabLayout extends LinearLayout {
    private boolean defaultBehavior;
    private DisneyTabLayout tabLayout;
    private List<DisneyTab> tabs;
    private float tabsDrawableIconHeight;
    private float tabsDrawableIconWidth;
    private Toolbar toolbar;
    private ViewPager viewPager;

    public DisneyHeaderTabLayout(Context context) {
        this(context, null);
    }

    public DisneyHeaderTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DisneyHeaderTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tabs = Lists.newArrayList();
        init(context, attributeSet, i);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.disney_header_tab_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.toolbar_title);
        this.viewPager = (ViewPager) findViewById(R.id.view_pager);
        this.tabLayout = (DisneyTabLayout) findViewById(R.id.tab_content_layout);
        this.toolbar = (Toolbar) findViewById(R.id.toolbar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.disneyHeaderTabLayout, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.disneyHeaderTabLayout_title);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.disneyHeaderTabLayout_tab_height, 0);
        this.tabsDrawableIconHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.disneyHeaderTabLayout_tab_drawable_icon_height, -1);
        this.tabsDrawableIconWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.disneyHeaderTabLayout_tab_drawable_icon_width, -1);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.disneyHeaderTabLayout_tab_gravity, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.disneyHeaderTabLayout_tab_mode, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyHeaderTabLayout_selected_style, R.style.TabsTextAppearance);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyHeaderTabLayout_unselected_style, R.style.TabsTextAppearance);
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
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyHeaderTabLayout_title_text_appearance, R.style.Avenir_Black_H2_D_Bold_ExtraBold);
        textView.setText(string);
        textView.setTextAppearance(getContext(), resourceId3);
    }

    private void initTabs(FragmentManager fragmentManager, int i) {
        TabViewPagerAdapter tabViewPagerAdapter = new TabViewPagerAdapter(fragmentManager);
        for (DisneyTab disneyTab : this.tabs) {
            String string = getContext().getString(disneyTab.getTitle());
            Fragment fragment = disneyTab.getFragment();
            if (TextUtils.isEmpty(string)) {
                string = "";
            }
            tabViewPagerAdapter.add(fragment, string);
        }
        this.viewPager.setAdapter(tabViewPagerAdapter);
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.addTabs(this.tabs, this.defaultBehavior, this.tabsDrawableIconHeight, this.tabsDrawableIconWidth);
        this.viewPager.setCurrentItem(i);
    }

    public Toolbar getToolbar() {
        return this.toolbar;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.viewPager.addOnPageChangeListener(onPageChangeListener);
    }

    public void setTabs(List<DisneyTab> list, FragmentManager fragmentManager) {
        setTabs(list, fragmentManager, 0);
    }

    public void setTabs(List<DisneyTab> list, FragmentManager fragmentManager, int i) {
        boolean z = false;
        Preconditions.checkArgument(list != null && list.size() > 0, "There must be at least one tab.");
        if (i < list.size() && i >= 0) {
            z = true;
        }
        Preconditions.checkArgument(z, "You cannot select a position greater than the number of tabs, or less than zero.");
        this.tabs = list;
        initTabs(fragmentManager, i);
    }
}
