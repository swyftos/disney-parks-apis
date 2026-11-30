package com.disney.wdpro.support.filter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$font;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$plurals;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.disney.wdpro.support.widget.CheckableButton;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.disney.wdpro.support.widget.OnCheckedChangeListener;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class FilterCategoryView extends LinearLayout {
    private CheckableButtonManager buttonManager;
    private final List<CheckableButton> checkableButtonList;
    private String collapseIcon;
    private String collapseText;
    private final List<DrawerPillButton> drawerPillButtonList;
    private String expandIcon;
    private String expandText;
    private ExpandableFlowLayout expandableFlowLayout;
    private FilterGroup filterGroup;
    private final List<FilterItem> filterItems;
    private LayoutInflater inflater;
    private FilterCategoryViewListener listener;
    private PillButtonManager pillButtonManager;
    private Collection<FilterItem> selectedFilters;
    private SelectionMode selectionMode;
    private ViewState state;
    private TextView txtGroupName;
    private TextView txtToggleButton;
    private boolean usePillStyle;

    public interface FilterCategoryViewListener {
        void onChangeState(ViewState state);

        void onItemChecked(FilterItem filterItem, boolean isChecked);
    }

    public enum SelectionMode {
        SINGLE,
        MULTIPLE
    }

    public enum ViewState {
        NOT_EXPANDABLE,
        EXPANDED,
        COLLAPSED
    }

    public FilterCategoryView(Context context) {
        super(context);
        this.checkableButtonList = Lists.newArrayList();
        this.drawerPillButtonList = Lists.newArrayList();
        this.filterItems = Lists.newArrayList();
        this.collapseText = GlueTextUtilKt.asGlueText(getContext().getString(R$string.filter_collapse_text_default));
        this.collapseIcon = getContext().getString(R$string.filter_collapse_icon_default);
        this.expandText = GlueTextUtilKt.asGlueText(getContext().getString(R$string.filter_expand_text_default));
        this.expandIcon = getContext().getString(R$string.filter_expand_icon_default);
        init();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    private void init() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.inflater = layoutInflaterFrom;
        layoutInflaterFrom.inflate(R$layout.item_filter_radio, (ViewGroup) this, true);
        if (this.usePillStyle) {
            this.pillButtonManager = new PillButtonManager();
        } else {
            this.buttonManager = new CheckableButtonManager();
        }
        this.selectionMode = SelectionMode.MULTIPLE;
        this.txtGroupName = (TextView) findViewById(R$id.group_header);
        this.txtToggleButton = (TextView) findViewById(R$id.more_options_tv);
        this.expandableFlowLayout = (ExpandableFlowLayout) findViewById(R$id.options_layout);
        this.txtToggleButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$init$0(view);
            }
        });
        this.expandableFlowLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.f$0.lambda$init$2(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view) {
        if (this.expandableFlowLayout.isExpanded()) {
            setState(ViewState.COLLAPSED, true);
        } else {
            setState(ViewState.EXPANDED, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.expandableFlowLayout.isExpandable()) {
            return;
        }
        this.txtToggleButton.post(new Runnable() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$init$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1() {
        this.txtToggleButton.setVisibility(8);
    }

    public void setListener(FilterCategoryViewListener listener) {
        this.listener = listener;
    }

    public FilterGroup getFilterGroup() {
        return this.filterGroup;
    }

    public void setFilterGroup(FilterGroup filterGroup) {
        Preconditions.checkNotNull(filterGroup, "Filter Group should not be null.");
        this.filterGroup = filterGroup;
    }

    public void setItems(List<FilterItem> itemsList) {
        this.filterItems.clear();
        this.filterItems.addAll(itemsList);
        if (this.usePillStyle) {
            this.drawerPillButtonList.clear();
            Iterator<FilterItem> it = itemsList.iterator();
            while (it.hasNext()) {
                this.drawerPillButtonList.add(createFilterItemViewWithPillButton(it.next()));
            }
        } else {
            this.checkableButtonList.clear();
            Iterator<FilterItem> it2 = itemsList.iterator();
            while (it2.hasNext()) {
                this.checkableButtonList.add(createFilterItemView(it2.next()));
            }
        }
        if (this.usePillStyle) {
            this.pillButtonManager.init();
            refreshSubgroupTitleForPillButton();
        } else {
            this.buttonManager.init();
            refreshSubgroupTitle();
        }
        addGroupContentDescription();
    }

    public void setItemsByGroup(Map<String, List<FilterItem>> groups) {
        if (this.usePillStyle) {
            this.drawerPillButtonList.clear();
        } else {
            this.checkableButtonList.clear();
        }
        this.filterItems.clear();
        String groupTitle = this.filterGroup.getGroupTitle();
        for (Map.Entry<String, List<FilterItem>> entry : groups.entrySet()) {
            List<FilterItem> value = entry.getValue();
            if (!CollectionsUtils.isNullOrEmpty(value)) {
                if (!entry.getKey().equals(groupTitle)) {
                    this.filterItems.addAll(value);
                } else {
                    this.filterItems.addAll(0, value);
                }
            }
        }
        addFiltersToLayout(groups.get(groupTitle));
        for (Map.Entry<String, List<FilterItem>> entry2 : groups.entrySet()) {
            String key = entry2.getKey();
            if (!key.equals(groupTitle)) {
                TextView textView = (TextView) this.inflater.inflate(R$layout.item_filter_subcategory, (ViewGroup) this.expandableFlowLayout, false);
                textView.setText(key);
                this.expandableFlowLayout.addView(textView);
                if (!this.expandableFlowLayout.isCollapsibleByView() && !this.filterGroup.getVisibleSubCategories().contains(key)) {
                    this.expandableFlowLayout.setFirstCollapsibleView(textView);
                }
                addFiltersToLayout(entry2.getValue());
            }
        }
        if (this.usePillStyle) {
            this.pillButtonManager.init();
            refreshSubgroupTitleForPillButton();
        } else {
            this.buttonManager.init();
            refreshSubgroupTitle();
        }
        addGroupContentDescription();
    }

    private void addFiltersToLayout(List<FilterItem> itemsList) {
        if (CollectionsUtils.isNullOrEmpty(itemsList)) {
            return;
        }
        if (this.usePillStyle) {
            this.drawerPillButtonList.addAll(Lists.transform(itemsList, new Function() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.f$0.createFilterItemViewWithPillButton((FilterItem) obj);
                }
            }));
        } else {
            this.checkableButtonList.addAll(Lists.transform(itemsList, new Function() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda2
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.f$0.createFilterItemView((FilterItem) obj);
                }
            }));
        }
    }

    private void addGroupContentDescription() {
        String quantityString;
        if (this.usePillStyle) {
            quantityString = getResources().getQuantityString(R$plurals.accessibility_filter_group_title, this.drawerPillButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.drawerPillButtonList.size()));
        } else {
            quantityString = getResources().getQuantityString(R$plurals.accessibility_filter_group_title, this.checkableButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.checkableButtonList.size()));
        }
        this.txtGroupName.setContentDescription(quantityString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DrawerPillButton createFilterItemViewWithPillButton(final FilterItem filterItem) {
        boolean z = false;
        DrawerPillButton drawerPillButton = (DrawerPillButton) this.inflater.inflate(R$layout.item_fast_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        drawerPillButton.enableCheckableMode(true);
        drawerPillButton.setText(filterItem.getValue());
        Collection<FilterItem> collection = this.selectedFilters;
        if (collection != null && collection.contains(filterItem)) {
            z = true;
        }
        drawerPillButton.setSelected(z);
        setFormattedContentDescription(drawerPillButton, filterItem);
        drawerPillButton.setOnCheckedChangeListener(new OnCheckedChangeListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.widget.OnCheckedChangeListener
            public final void onSelectChanged(View view, boolean z2) {
                this.f$0.lambda$createFilterItemViewWithPillButton$3(filterItem, view, z2);
            }
        });
        this.expandableFlowLayout.addView(drawerPillButton);
        return drawerPillButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createFilterItemViewWithPillButton$3(FilterItem filterItem, View view, boolean z) {
        String strAsGlueText;
        if (this.usePillStyle) {
            refreshSubgroupTitleForPillButton();
        } else {
            refreshSubgroupTitle();
        }
        FilterCategoryViewListener filterCategoryViewListener = this.listener;
        if (filterCategoryViewListener != null) {
            filterCategoryViewListener.onItemChecked(filterItem, z);
        }
        String string = getResources().getString(R$string.accessibility_selected);
        String string2 = getResources().getString(R$string.accessibility_unselected);
        if (z) {
            strAsGlueText = GlueTextUtilKt.asGlueText(string);
        } else {
            strAsGlueText = GlueTextUtilKt.asGlueText(string2);
        }
        view.announceForAccessibility(strAsGlueText);
        setFormattedContentDescription((DrawerPillButton) view, filterItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CheckableButton createFilterItemView(final FilterItem filterItem) {
        boolean z = false;
        CheckableButton checkableButton = (CheckableButton) this.inflater.inflate(R$layout.item_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        checkableButton.setText(filterItem.getValue());
        Collection<FilterItem> collection = this.selectedFilters;
        if (collection != null && collection.contains(filterItem)) {
            z = true;
        }
        checkableButton.setChecked(z);
        setFormattedContentDescription(checkableButton, filterItem);
        checkableButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                this.f$0.lambda$createFilterItemView$4(filterItem, compoundButton, z2);
            }
        });
        this.expandableFlowLayout.addView(checkableButton);
        return checkableButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createFilterItemView$4(FilterItem filterItem, CompoundButton compoundButton, boolean z) {
        String strAsGlueText;
        if (this.usePillStyle) {
            refreshSubgroupTitleForPillButton();
        } else {
            refreshSubgroupTitle();
        }
        FilterCategoryViewListener filterCategoryViewListener = this.listener;
        if (filterCategoryViewListener != null) {
            filterCategoryViewListener.onItemChecked(filterItem, z);
        }
        String string = getResources().getString(R$string.accessibility_selected);
        String string2 = getResources().getString(R$string.accessibility_unselected);
        if (z) {
            strAsGlueText = GlueTextUtilKt.asGlueText(string);
        } else {
            strAsGlueText = GlueTextUtilKt.asGlueText(string2);
        }
        compoundButton.announceForAccessibility(strAsGlueText);
        setFormattedContentDescription((CheckableButton) compoundButton, filterItem);
    }

    private void setFormattedContentDescription(DrawerPillButton button, FilterItem filterItem) {
        String string;
        String string2 = getResources().getString(R$string.accessibility_selected);
        String string3 = getResources().getString(R$string.accessibility_filter_items_counter);
        ContentDescriptionBuilder contentDescriptionBuilderAppendWithSeparator = new ContentDescriptionBuilder(getContext()).appendWithSeparator(filterItem.getValue());
        if (button.isSelected()) {
            string = GlueTextUtilKt.asGlueText(string2);
        } else {
            string = getResources().getString(R$string.letter_split);
        }
        AccessibilityUtil.addButtonSuffix(button, contentDescriptionBuilderAppendWithSeparator.appendWithSeparator(string).appendWithSeparator(GlueTextUtilKt.asGlueTextFormatted(string3, Integer.valueOf(this.filterItems.indexOf(filterItem) + 1), Integer.valueOf(this.filterItems.size()))).toString());
    }

    private void setFormattedContentDescription(CheckableButton button, FilterItem filterItem) {
        String string;
        String string2 = getResources().getString(R$string.accessibility_selected);
        String string3 = getResources().getString(R$string.accessibility_filter_items_counter);
        ContentDescriptionBuilder contentDescriptionBuilderAppendWithSeparator = new ContentDescriptionBuilder(getContext()).appendWithSeparator(filterItem.getValue());
        if (button.isChecked()) {
            string = GlueTextUtilKt.asGlueText(string2);
        } else {
            string = getResources().getString(R$string.letter_split);
        }
        AccessibilityUtil.addButtonSuffix(button, contentDescriptionBuilderAppendWithSeparator.appendWithSeparator(string).appendWithSeparator(GlueTextUtilKt.asGlueTextFormatted(string3, Integer.valueOf(this.filterItems.indexOf(filterItem) + 1), Integer.valueOf(this.filterItems.size()))).toString());
    }

    private void refreshSubgroupTitle() {
        Iterator<CheckableButton> it = this.checkableButtonList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().isChecked()) {
                i++;
            }
        }
        if (i > 0) {
            String groupTitle = this.filterGroup.getGroupTitle();
            this.txtGroupName.setText(GlueTextUtilKt.asGlueTextFormatted(getContext().getString(R$string.filter_group_counter), groupTitle, Integer.valueOf(i)));
            return;
        }
        this.txtGroupName.setText(this.filterGroup.getGroupTitle());
    }

    private void refreshSubgroupTitleForPillButton() {
        String groupTitle = this.filterGroup.getGroupTitle();
        this.txtGroupName.setText(GlueTextUtilKt.asGlueTextFormatted(getContext().getString(R$string.filter_group_no_counter), groupTitle));
    }

    public ViewState getState() {
        return this.state;
    }

    public void setState(ViewState state) {
        setState(state, false);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.filter.FilterCategoryView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState;

        static {
            int[] iArr = new int[ViewState.values().length];
            $SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState = iArr;
            try {
                iArr[ViewState.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState[ViewState.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void setState(final ViewState state, boolean animated) {
        this.state = state;
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState[state.ordinal()];
        if (i == 1) {
            if (this.usePillStyle) {
                this.txtToggleButton.setText(this.collapseText);
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new FontDrawable(getContext(), R$font.peptasia, ViewUtil.convertIconString(this.collapseIcon), 18.0f, Integer.valueOf(R$color.show_more_filter)), (Drawable) null, (Drawable) null, (Drawable) null);
                this.txtToggleButton.setTextSize(0, getResources().getDimension(R$dimen.font_size_12));
            } else {
                this.txtToggleButton.setText(GlueTextUtilKt.asGlueText(getContext().getString(R$string.filter_less_options)));
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(R$drawable.minus_icon, 0, 0, 0);
            }
            if (!this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(animated);
            }
        } else if (i == 2) {
            if (this.usePillStyle) {
                this.txtToggleButton.setText(this.expandText);
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new FontDrawable(getContext(), R$font.peptasia, ViewUtil.convertIconString(this.expandIcon), 18.0f, Integer.valueOf(R$color.show_more_filter)), (Drawable) null, (Drawable) null, (Drawable) null);
                this.txtToggleButton.setTextSize(0, getResources().getDimension(R$dimen.font_size_12));
            } else {
                this.txtToggleButton.setText(GlueTextUtilKt.asGlueText(getContext().getString(R$string.filter_less_options)));
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(R$drawable.minus_icon, 0, 0, 0);
            }
            if (this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(animated);
            }
        } else {
            if (!this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(animated);
            }
            this.txtToggleButton.setVisibility(8);
        }
        FilterCategoryViewListener filterCategoryViewListener = this.listener;
        if (filterCategoryViewListener != null) {
            filterCategoryViewListener.onChangeState(state);
        }
        this.txtToggleButton.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setState$5(state);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setState$5(ViewState viewState) {
        String strAsGlueText;
        TextView textView = this.txtToggleButton;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        if (ViewState.COLLAPSED.equals(viewState)) {
            strAsGlueText = GlueTextUtilKt.asGlueText(getResources().getString(R$string.accessibility_filter_more_options));
        } else {
            strAsGlueText = GlueTextUtilKt.asGlueText(getResources().getString(R$string.accessibility_filter_fewer_options));
        }
        AccessibilityUtil.addButtonSuffix(textView, contentDescriptionBuilder.appendWithSeparator(strAsGlueText).toString());
    }

    public void showToggleButton(boolean showToggleButton) {
        this.txtToggleButton.setVisibility(showToggleButton ? 0 : 8);
    }

    public void setSelectedFilters(Collection<FilterItem> selectedFilters) {
        this.selectedFilters = selectedFilters;
    }

    public void setSelectionMode(SelectionMode selectionMode) {
        this.selectionMode = selectionMode;
        if (this.usePillStyle) {
            this.pillButtonManager.init();
        } else {
            this.buttonManager.init();
        }
    }

    public void clearSelection() {
        if (this.usePillStyle) {
            this.pillButtonManager.clearSelection();
        } else {
            this.buttonManager.clearSelection();
        }
    }

    public void setNotCollapsibleLines(Integer notCollapsibleLines) {
        this.expandableFlowLayout.setNotCollapsibleLines(notCollapsibleLines);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class CheckableButtonManager {
        private final View.OnClickListener onClickListener;

        private CheckableButtonManager() {
            this.onClickListener = fetchOnClickListener();
        }

        public void init() {
            for (CheckableButton checkableButton : FilterCategoryView.this.checkableButtonList) {
                checkableButton.setOnClickListener(null);
                checkableButton.setTypeface(DisneyFonts.getTWDCFontHeavyTypeface(FilterCategoryView.this.getContext()));
            }
            if (FilterCategoryView.this.selectionMode == SelectionMode.SINGLE) {
                for (CheckableButton checkableButton2 : FilterCategoryView.this.checkableButtonList) {
                    if (checkableButton2 != null) {
                        checkableButton2.setOnClickListener(this.onClickListener);
                    }
                }
            }
        }

        public void clearSelection() {
            Iterator it = FilterCategoryView.this.checkableButtonList.iterator();
            while (it.hasNext()) {
                ((CheckableButton) it.next()).setChecked(false);
            }
        }

        private View.OnClickListener fetchOnClickListener() {
            return new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$CheckableButtonManager$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$fetchOnClickListener$0(view);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$fetchOnClickListener$0(View view) {
            CheckableButton checkableButton = (CheckableButton) view;
            for (CheckableButton checkableButton2 : FilterCategoryView.this.checkableButtonList) {
                if (checkableButton2 != checkableButton) {
                    checkableButton2.setChecked(false);
                }
            }
        }
    }

    private final class PillButtonManager {
        private final DebouncedOnClickListener onClickListener;

        private PillButtonManager() {
            this.onClickListener = fetchDebouncedOnClickListener();
        }

        public void init() {
            Iterator it = FilterCategoryView.this.drawerPillButtonList.iterator();
            while (it.hasNext()) {
                ((DrawerPillButton) it.next()).setOnClickListener(null);
            }
            if (FilterCategoryView.this.selectionMode == SelectionMode.SINGLE) {
                for (DrawerPillButton drawerPillButton : FilterCategoryView.this.drawerPillButtonList) {
                    if (drawerPillButton != null) {
                        drawerPillButton.setOnClickListener(this.onClickListener);
                    }
                }
            }
        }

        public void clearSelection() {
            Iterator it = FilterCategoryView.this.drawerPillButtonList.iterator();
            while (it.hasNext()) {
                ((DrawerPillButton) it.next()).setSelected(false);
            }
        }

        private DebouncedOnClickListener fetchDebouncedOnClickListener() {
            return new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView.PillButtonManager.1
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                public void onDebouncedClick(View view) {
                    DrawerPillButton drawerPillButton = (DrawerPillButton) view;
                    for (DrawerPillButton drawerPillButton2 : FilterCategoryView.this.drawerPillButtonList) {
                        if (drawerPillButton2 != drawerPillButton) {
                            drawerPillButton2.setSelected(false);
                        }
                    }
                }
            };
        }
    }
}
