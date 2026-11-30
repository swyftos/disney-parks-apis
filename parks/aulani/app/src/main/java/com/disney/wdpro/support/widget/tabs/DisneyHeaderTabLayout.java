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

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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

    public DisneyHeaderTabLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DisneyHeaderTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.tabs = Lists.newArrayList();
        init(context, attrs, defStyleAttr);
    }

    private void init(Context context, AttributeSet attrs, int defStyle) {
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.disney_header_tab_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.toolbar_title);
        this.viewPager = findViewById(R.id.view_pager);
        this.tabLayout = (DisneyTabLayout) findViewById(R.id.tab_content_layout);
        this.toolbar = findViewById(R.id.toolbar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.disneyHeaderTabLayout, defStyle, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.disneyHeaderTabLayout_title);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.disneyHeaderTabLayout_tab_height, 0);
        this.tabsDrawableIconHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.disneyHeaderTabLayout_tab_drawable_icon_height, -1);
        this.tabsDrawableIconWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.disneyHeaderTabLayout_tab_drawable_icon_width, -1);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.disneyHeaderTabLayout_tab_gravity, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.disneyHeaderTabLayout_tab_mode, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyHeaderTabLayout_selected_style, R.style.TabsTextAppearance);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyHeaderTabLayout_unselected_style, R.style.TabsTextAppearance);
        this.tabLayout.setTabSelectedStyle(resourceId);
        this.tabLayout.setTabUnselectedStyle(resourceId2);
        this.tabLayout.setTabGravity(i);
        this.tabLayout.setTabMode(i2);
        if (dimensionPixelSize > 0.0f) {
            this.tabLayout.getLayoutParams().height = (int) dimensionPixelSize;
        } else if (this.tabsDrawableIconWidth == -1.0f && this.tabsDrawableIconHeight == -1.0f) {
            this.defaultBehavior = true;
        }
        if (!TextUtils.isEmpty(string)) {
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyHeaderTabLayout_title_text_appearance, R.style.Avenir_Black_H2_D_Bold_ExtraBold);
            textView.setText(string);
            textView.setTextAppearance(resourceId3);
            return;
        }
        this.toolbar.setVisibility(8);
    }

    public void setTabs(List<DisneyTab> tabs, FragmentManager fragmentManager, int initialPosition) {
        Preconditions.checkArgument((tabs == null || tabs.isEmpty()) ? false : true, "There must be at least one tab.");
        Preconditions.checkArgument(initialPosition < tabs.size() && initialPosition >= 0, "You cannot select a position greater than the number of tabs, or less than zero.");
        this.tabs = tabs;
        initTabs(fragmentManager, initialPosition);
    }

    public void setTabs(List<DisneyTab> tabs, FragmentManager fragmentManager) {
        setTabs(tabs, fragmentManager, 0);
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.viewPager.addOnPageChangeListener(listener);
    }

    public Toolbar getToolbar() {
        return this.toolbar;
    }

    private void initTabs(FragmentManager fragmentManager, int initialPosition) {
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
        this.viewPager.setCurrentItem(initialPosition);
    }
}
