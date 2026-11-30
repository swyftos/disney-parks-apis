package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.google.android.material.tabs.TabLayout;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {
    private static final String TAG = "DisneyTabLayout";
    public static final int UNDEFINED_DIMENSION = -1;
    private boolean showGrayBar;
    private int tabSelectedStyle;
    private int tabUnselectedStyle;

    public DisneyTabLayout(Context context) {
        super(context);
    }

    public DisneyTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet, 0);
    }

    public DisneyTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet, i);
    }

    private void addIconToTab(int i, View view, boolean z, int i2, float f, float f2) {
        if (i != 0) {
            ImageView imageView = (ImageView) view.findViewById(R.id.tab_icon);
            imageView.setImageDrawable(getContext().getResources().getDrawable(i));
            if (z && i2 != R.string.tab_empty_title) {
                imageView.getLayoutParams().width = (int) getResources().getDimension(R.dimen.default_tab_icon_size);
                imageView.getLayoutParams().height = (int) getResources().getDimension(R.dimen.default_tab_icon_size);
                return;
            }
            if (f != -1.0f) {
                imageView.getLayoutParams().height = (int) f;
            }
            if (f2 != -1.0f) {
                imageView.getLayoutParams().width = (int) f2;
            }
        }
    }

    private void addTab(TabLayout.Tab tab, int i, int i2, int i3, int i4, boolean z, float f, float f2) {
        View viewFindViewById;
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.disney_tab_with_icon, (ViewGroup) this, false);
        if (this.showGrayBar && (viewFindViewById = viewInflate.findViewById(R.id.tablayout_bottom_line)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        tab.setCustomView(viewInflate);
        addIconToTab(i, viewInflate, z, i2, f, f2);
        addTitleToTab(i2, viewInflate, contentDescriptionBuilder);
        contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_tab_suffix).appendPosition(i3 + 1, i4);
        tab.getCustomView().setContentDescription(contentDescriptionBuilder.toString());
        if (tab.getCustomView().getParent() != null) {
            ((View) tab.getCustomView().getParent()).setPadding(0, 0, 0, 0);
        }
    }

    private void addTitleToTab(int i, View view, ContentDescriptionBuilder contentDescriptionBuilder) {
        if (i != 0) {
            TextView textView = (TextView) view.findViewById(R.id.tab_text);
            textView.setText(i);
            textView.setTextAppearance(getContext(), this.tabUnselectedStyle);
            contentDescriptionBuilder.appendWithSeparator(textView.getText().toString());
        }
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.disneyTabLayout, i, 0);
        this.tabSelectedStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyTabLayout_tab_selected_style, R.style.TabsTextAppearance);
        this.tabUnselectedStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyTabLayout_tab_unselected_style, R.style.TabsTextAppearance);
        this.showGrayBar = typedArrayObtainStyledAttributes.getBoolean(R.styleable.disneyTabLayout_tab_show_gray_bar, false);
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    public void addTabs(List<DisneyTab> list) {
        addTabs(list, true, -1.0f, -1.0f);
    }

    public void addTabs(List<DisneyTab> list, boolean z, float f, float f2) {
        boolean z2;
        float f3;
        float f4;
        DisneyTabLayout disneyTabLayout;
        if (list != null) {
            int i = 0;
            while (i < list.size()) {
                TabLayout.Tab tabAt = this.getTabAt(i);
                DisneyTab disneyTab = list.get(i);
                if (tabAt == null) {
                    TabLayout.Tab tabNewTab = this.newTab();
                    z2 = z;
                    f3 = f;
                    f4 = f2;
                    this.addTab(tabNewTab, disneyTab.getIcon(), disneyTab.getTitle(), i, list.size(), z2, f3, f4);
                    super.addTab(tabNewTab, i == 0);
                    disneyTabLayout = this;
                } else {
                    z2 = z;
                    f3 = f;
                    f4 = f2;
                    disneyTabLayout = this;
                    disneyTabLayout.addTab(tabAt, disneyTab.getIcon(), disneyTab.getTitle(), i, list.size(), z2, f3, f4);
                }
                i++;
                this = disneyTabLayout;
                z = z2;
                f = f3;
                f2 = f4;
            }
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    @SensorsDataInstrumented
    public void onTabSelected(TabLayout.Tab tab) {
        if (tab.getCustomView() != null) {
            ((TextView) tab.getCustomView().findViewById(R.id.tab_text)).setTextAppearance(getContext(), this.tabSelectedStyle);
        }
        SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(TabLayout.Tab tab) {
        if (tab.getCustomView() != null) {
            ((TextView) tab.getCustomView().findViewById(R.id.tab_text)).setTextAppearance(getContext(), this.tabUnselectedStyle);
        }
    }

    public void setTabSelectedStyle(int i) {
        this.tabSelectedStyle = i;
    }

    public void setTabUnselectedStyle(int i) {
        this.tabUnselectedStyle = i;
    }
}
