package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {
    private static final String TAG = "DisneyTabLayout";
    public static final int UNDEFINED_DIMENSION = -1;
    private boolean showGrayBar;
    private int tabSelectedStyle;
    private int tabUnselectedStyle;

    public void onTabReselected(TabLayout.Tab tab) {
    }

    public DisneyTabLayout(Context context) {
        super(context);
    }

    public DisneyTabLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs, 0);
    }

    public DisneyTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs, defStyleAttr);
    }

    private void init(Context context, AttributeSet attrs, int defStyle) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.disneyTabLayout, defStyle, 0);
        this.tabSelectedStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyTabLayout_tab_selected_style, R.style.TabsTextAppearance);
        this.tabUnselectedStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.disneyTabLayout_tab_unselected_style, R.style.TabsTextAppearance);
        this.showGrayBar = typedArrayObtainStyledAttributes.getBoolean(R.styleable.disneyTabLayout_tab_show_gray_bar, false);
        addOnTabSelectedListener(this);
    }

    public void setTabUnselectedStyle(int tabUnselectedStyle) {
        this.tabUnselectedStyle = tabUnselectedStyle;
    }

    public void setTabSelectedStyle(int tabSelectedStyle) {
        this.tabSelectedStyle = tabSelectedStyle;
    }

    public void addTabs(List<DisneyTab> tabs, boolean resizeTabIcon, float drawableIconHeight, float drawableIconWidth) {
        boolean z;
        float f;
        float f2;
        DisneyTabLayout disneyTabLayout;
        if (tabs != null) {
            int i = 0;
            while (i < tabs.size()) {
                TabLayout.Tab tabAt = this.getTabAt(i);
                DisneyTab disneyTab = tabs.get(i);
                if (tabAt == null) {
                    TabLayout.Tab tabNewTab = this.newTab();
                    z = resizeTabIcon;
                    f = drawableIconHeight;
                    f2 = drawableIconWidth;
                    this.addTab(tabNewTab, disneyTab.getIcon(), disneyTab.getTitle(), i, tabs.size(), z, f, f2);
                    super.addTab(tabNewTab, i == 0);
                    disneyTabLayout = this;
                } else {
                    z = resizeTabIcon;
                    f = drawableIconHeight;
                    f2 = drawableIconWidth;
                    disneyTabLayout = this;
                    disneyTabLayout.addTab(tabAt, disneyTab.getIcon(), disneyTab.getTitle(), i, tabs.size(), z, f, f2);
                }
                i++;
                this = disneyTabLayout;
                resizeTabIcon = z;
                drawableIconHeight = f;
                drawableIconWidth = f2;
            }
            return;
        }
        DLog.e(TAG, new Object[]{"Could not add null list of tabs."});
    }

    public void addTabs(List<DisneyTab> tabs) {
        addTabs(tabs, true, -1.0f, -1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addTab(TabLayout.Tab tab, int icon, int title, int position, int numberOfTabs, boolean defaultBehavior, float drawableIconHeight, float drawableIconWidth) {
        View viewFindViewById;
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.disney_tab_with_icon, (ViewGroup) this, false);
        if (this.showGrayBar && (viewFindViewById = viewInflate.findViewById(R.id.tablayout_bottom_line)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        tab.setCustomView(viewInflate);
        addIconToTab(icon, viewInflate, defaultBehavior, title, drawableIconHeight, drawableIconWidth);
        addTitleToTab(title, viewInflate, contentDescriptionBuilder);
        contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_tab_suffix).appendPosition(position + 1, numberOfTabs);
        tab.getCustomView().setContentDescription(contentDescriptionBuilder.toString());
        if (tab.getCustomView().getParent() != null) {
            ((View) tab.getCustomView().getParent()).setPadding(0, 0, 0, 0);
        }
    }

    public void onTabSelected(TabLayout.Tab tab) {
        if (tab.getCustomView() != null) {
            ((TextView) tab.getCustomView().findViewById(R.id.tab_text)).setTextAppearance(this.tabSelectedStyle);
        }
    }

    public void onTabUnselected(TabLayout.Tab tab) {
        if (tab.getCustomView() != null) {
            ((TextView) tab.getCustomView().findViewById(R.id.tab_text)).setTextAppearance(this.tabUnselectedStyle);
        }
    }

    private void addIconToTab(final int icon, final View view, final boolean defaultBehavior, final int title, float drawableIconHeight, float drawableIconWidth) {
        if (icon != 0) {
            ImageView imageView = (ImageView) view.findViewById(R.id.tab_icon);
            imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), icon));
            if (defaultBehavior && title != R.string.tab_empty_title) {
                imageView.getLayoutParams().width = (int) getResources().getDimension(R.dimen.default_tab_icon_size);
                imageView.getLayoutParams().height = (int) getResources().getDimension(R.dimen.default_tab_icon_size);
                return;
            }
            if (drawableIconHeight != -1.0f) {
                imageView.getLayoutParams().height = (int) drawableIconHeight;
            }
            if (drawableIconWidth != -1.0f) {
                imageView.getLayoutParams().width = (int) drawableIconWidth;
            }
        }
    }

    private void addTitleToTab(final int title, final View view, final ContentDescriptionBuilder contentDescriptionBuilder) {
        if (title != 0) {
            TextView textView = (TextView) view.findViewById(R.id.tab_text);
            textView.setText(title);
            textView.setTextAppearance(this.tabUnselectedStyle);
            contentDescriptionBuilder.appendWithSeparator(textView.getText().toString());
        }
    }
}
