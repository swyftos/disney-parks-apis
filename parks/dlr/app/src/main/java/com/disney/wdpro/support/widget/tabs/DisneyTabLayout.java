package com.disney.wdpro.support.widget.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.a;
import com.google.android.material.tabs.TabLayout;
import f80.b;
import h70.d;
import h70.g;
import h70.i;
import h70.l;
import h70.m;
import h70.n;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DisneyTabLayout extends TabLayout implements TabLayout.d {
    private static final String TAG = "DisneyTabLayout";
    public static final int UNDEFINED_DIMENSION = -1;
    private boolean showGrayBar;
    private int tabSelectedStyle;
    private int tabUnselectedStyle;

    public DisneyTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(int i, View view, boolean z, String str, float f, float f2) {
        if (i != 0) {
            ImageView imageView = (ImageView) view.findViewById(g.tab_icon);
            imageView.setImageDrawable(a.getDrawable(getContext(), i));
            if (z && str != null && !str.isEmpty()) {
                imageView.getLayoutParams().width = (int) getResources().getDimension(d.default_tab_icon_size);
                imageView.getLayoutParams().height = (int) getResources().getDimension(d.default_tab_icon_size);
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

    /* JADX WARN: Multi-variable type inference failed */
    private void b(TabLayout.f fVar, int i, String str, int i2, int i3, boolean z, float f, float f2) {
        View viewFindViewById;
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(i.disney_tab_with_icon, (ViewGroup) this, false);
        if (this.showGrayBar && (viewFindViewById = viewInflate.findViewById(g.tablayout_bottom_line)) != null) {
            viewFindViewById.setVisibility(0);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        fVar.p(viewInflate);
        a(i, viewInflate, z, str, f, f2);
        d(str, viewInflate, dVar);
        dVar.i(l.cb_accessibility_tab_suffix).j(i2 + 1, i3);
        fVar.e().setContentDescription(dVar.toString());
        if (fVar.e().getParent() != null) {
            ((View) fVar.e().getParent()).setPadding(0, 0, 0, 0);
        }
    }

    private void d(String str, View view, com.disney.wdpro.support.accessibility.d dVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        TextView textView = (TextView) view.findViewById(g.tab_text);
        textView.setText(str);
        textView.setTextAppearance(this.tabUnselectedStyle);
        dVar.m(textView.getText().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e(Context context, AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.disneyTabLayout, i, 0);
        this.tabSelectedStyle = typedArrayObtainStyledAttributes.getResourceId(n.disneyTabLayout_tab_selected_style, m.TabsTextAppearance);
        this.tabUnselectedStyle = typedArrayObtainStyledAttributes.getResourceId(n.disneyTabLayout_tab_unselected_style, m.TabsTextAppearance);
        this.showGrayBar = typedArrayObtainStyledAttributes.getBoolean(n.disneyTabLayout_tab_show_gray_bar, false);
        addOnTabSelectedListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.view.View, com.google.android.material.tabs.TabLayout] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.disney.wdpro.support.widget.tabs.DisneyTabLayout] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.disney.wdpro.support.widget.tabs.DisneyTabLayout] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public void c(List<b> list, boolean z, float f, float f2) {
        boolean z2;
        float f3;
        float f4;
        ?? r1;
        if (list != null) {
            int i = 0;
            ?? r10 = this;
            while (i < list.size()) {
                TabLayout.f tabAt = r10.getTabAt(i);
                b bVar = list.get(i);
                String strC = bVar.c() != null ? bVar.c() : r10.getContext().getString(bVar.d());
                if (tabAt == null) {
                    TabLayout.f fVarNewTab = r10.newTab();
                    z2 = z;
                    f3 = f;
                    f4 = f2;
                    r10.b(fVarNewTab, bVar.b(), strC, i, list.size(), z2, f3, f4);
                    super.addTab(fVarNewTab, i == 0);
                    r1 = r10;
                } else {
                    z2 = z;
                    f3 = f;
                    f4 = f2;
                    r1 = r10;
                    r1.b(tabAt, bVar.b(), strC, i, list.size(), z2, f3, f4);
                }
                i++;
                r10 = r1;
                z = z2;
                f = f3;
                f2 = f4;
            }
        }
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
