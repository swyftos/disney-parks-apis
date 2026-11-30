package com.disney.wdpro.support.filter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.disney.wdpro.support.widget.CheckableButton;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FilterCategoryView extends LinearLayout {
    private static final int CONTENT_DESC_DELAY_FULL_MS = 1000;
    private CheckableButtonManager buttonManager;
    private final List<CheckableButton> checkableButtonList;
    private ExpandableFlowLayout expandableFlowLayout;
    private FilterGroup filterGroup;
    private final List<FilterItem> filterItems;
    private LayoutInflater inflater;
    private FilterCategoryViewListener listener;
    private Collection<FilterItem> selectedFilters;
    private SelectionMode selectionMode;
    private ViewState state;
    private TextView txtGroupName;
    private TextView txtToggleButton;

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
        this.filterItems = Lists.newArrayList();
        init();
    }

    public FilterCategoryView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.checkableButtonList = Lists.newArrayList();
        this.filterItems = Lists.newArrayList();
        init();
    }

    private void init() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.inflater = layoutInflaterFrom;
        layoutInflaterFrom.inflate(R.layout.item_filter_radio, (ViewGroup) this, true);
        this.buttonManager = new CheckableButtonManager(this, null);
        this.selectionMode = SelectionMode.MULTIPLE;
        this.txtGroupName = (TextView) findViewById(R.id.group_header);
        this.txtToggleButton = (TextView) findViewById(R.id.more_options_tv);
        this.expandableFlowLayout = (ExpandableFlowLayout) findViewById(R.id.options_layout);
        this.txtToggleButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m77lambda$init$0$comdisneywdprosupportfilterFilterCategoryView(view);
            }
        });
        this.expandableFlowLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.f$0.m79lambda$init$2$comdisneywdprosupportfilterFilterCategoryView(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$init$0$com-disney-wdpro-support-filter-FilterCategoryView, reason: not valid java name */
    /* synthetic */ void m77lambda$init$0$comdisneywdprosupportfilterFilterCategoryView(View view) {
        if (this.expandableFlowLayout.isExpanded()) {
            setState(ViewState.COLLAPSED, true);
        } else {
            setState(ViewState.EXPANDED, true);
        }
    }

    /* JADX INFO: renamed from: lambda$init$2$com-disney-wdpro-support-filter-FilterCategoryView, reason: not valid java name */
    /* synthetic */ void m79lambda$init$2$comdisneywdprosupportfilterFilterCategoryView(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.expandableFlowLayout.isExpandable()) {
            return;
        }
        this.txtToggleButton.post(new Runnable() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m78lambda$init$1$comdisneywdprosupportfilterFilterCategoryView();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$init$1$com-disney-wdpro-support-filter-FilterCategoryView, reason: not valid java name */
    /* synthetic */ void m78lambda$init$1$comdisneywdprosupportfilterFilterCategoryView() {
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
        this.checkableButtonList.clear();
        Iterator<FilterItem> it = itemsList.iterator();
        while (it.hasNext()) {
            this.checkableButtonList.add(createFilterItemView(it.next()));
        }
        this.buttonManager.init();
        refreshSubgroupTitle();
        addGroupContentDescription();
    }

    public void setItemsByGroup(Map<String, List<FilterItem>> groups) {
        this.checkableButtonList.clear();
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
                TextView textView = (TextView) this.inflater.inflate(R.layout.item_filter_subcategory, (ViewGroup) this.expandableFlowLayout, false);
                textView.setText(key);
                this.expandableFlowLayout.addView(textView);
                if (!this.expandableFlowLayout.isCollapsibleByView() && !this.filterGroup.getVisibleSubCategories().contains(key)) {
                    this.expandableFlowLayout.setFirstCollapsibleView(textView);
                }
                addFiltersToLayout(entry2.getValue());
            }
        }
        this.buttonManager.init();
        refreshSubgroupTitle();
        addGroupContentDescription();
    }

    private void addFiltersToLayout(List<FilterItem> itemsList) {
        if (CollectionsUtils.isNullOrEmpty(itemsList)) {
            return;
        }
        this.checkableButtonList.addAll(Lists.transform(itemsList, getFilterToCheckableButtonTransformation()));
    }

    private Function<FilterItem, CheckableButton> getFilterToCheckableButtonTransformation() {
        return new Function() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda0
            public final Object apply(Object obj) {
                return this.f$0.createFilterItemView((FilterItem) obj);
            }
        };
    }

    private void addGroupContentDescription() {
        this.txtGroupName.setContentDescription(getResources().getQuantityString(R.plurals.accessibility_filter_group_title, this.checkableButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.checkableButtonList.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CheckableButton createFilterItemView(final FilterItem filterItem) {
        boolean z = false;
        CheckableButton checkableButton = (CheckableButton) this.inflater.inflate(R.layout.item_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        checkableButton.setText(filterItem.getValue());
        Collection<FilterItem> collection = this.selectedFilters;
        if (collection != null && collection.contains(filterItem)) {
            z = true;
        }
        checkableButton.setChecked(z);
        setFormattedContentDescription(checkableButton, filterItem);
        checkableButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                this.f$0.m76xb8cf4304(filterItem, compoundButton, z2);
            }
        });
        this.expandableFlowLayout.addView(checkableButton);
        return checkableButton;
    }

    /* JADX INFO: renamed from: lambda$createFilterItemView$3$com-disney-wdpro-support-filter-FilterCategoryView, reason: not valid java name */
    /* synthetic */ void m76xb8cf4304(FilterItem filterItem, CompoundButton compoundButton, boolean z) {
        String string;
        refreshSubgroupTitle();
        FilterCategoryViewListener filterCategoryViewListener = this.listener;
        if (filterCategoryViewListener != null) {
            filterCategoryViewListener.onItemChecked(filterItem, z);
        }
        if (z) {
            string = getResources().getString(R.string.accessibility_selected);
        } else {
            string = getResources().getString(R.string.accessibility_unselected);
        }
        compoundButton.announceForAccessibility(string);
        setFormattedContentDescription((CheckableButton) compoundButton, filterItem);
    }

    private void setFormattedContentDescription(CheckableButton button, FilterItem filterItem) {
        String string;
        ContentDescriptionBuilder contentDescriptionBuilderAppendWithSeparator = new ContentDescriptionBuilder(getContext()).appendWithSeparator(filterItem.getValue());
        if (button.isChecked()) {
            string = getResources().getString(R.string.accessibility_selected);
        } else {
            string = getResources().getString(R.string.letter_split);
        }
        AccessibilityUtil.addButtonSuffix(button, contentDescriptionBuilderAppendWithSeparator.appendWithSeparator(string).appendWithSeparator(getResources().getString(R.string.accessibility_filter_items_counter, Integer.valueOf(this.filterItems.indexOf(filterItem) + 1), Integer.valueOf(this.filterItems.size()))).toString());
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
            this.txtGroupName.setText(getContext().getString(R.string.filter_group_counter, this.filterGroup.getGroupTitle(), Integer.valueOf(i)));
        } else {
            this.txtGroupName.setText(this.filterGroup.getGroupTitle());
        }
    }

    public ViewState getState() {
        return this.state;
    }

    public void setState(ViewState state) {
        setState(state, false);
    }

    public void setState(final ViewState state, boolean animated) {
        this.state = state;
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState[this.state.ordinal()];
        if (i == 1) {
            this.txtToggleButton.setText(R.string.filter_less_options);
            this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(R.drawable.minus_icon, 0, 0, 0);
            if (!this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(animated);
            }
        } else if (i == 2) {
            this.txtToggleButton.setText(R.string.filter_more_options);
            this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(R.drawable.plus_icon, 0, 0, 0);
            if (this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(animated);
            }
        } else {
            this.txtToggleButton.setVisibility(8);
        }
        FilterCategoryViewListener filterCategoryViewListener = this.listener;
        if (filterCategoryViewListener != null) {
            filterCategoryViewListener.onChangeState(state);
        }
        this.txtToggleButton.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.filter.FilterCategoryView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m80x5817c80(state);
            }
        }, 1000L);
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

    /* JADX INFO: renamed from: lambda$setState$4$com-disney-wdpro-support-filter-FilterCategoryView, reason: not valid java name */
    /* synthetic */ void m80x5817c80(ViewState viewState) {
        String string;
        TextView textView = this.txtToggleButton;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        if (ViewState.COLLAPSED.equals(viewState)) {
            string = getResources().getString(R.string.accessibility_filter_more_options);
        } else {
            string = getResources().getString(R.string.accessibility_filter_fewer_options);
        }
        AccessibilityUtil.addButtonSuffix(textView, contentDescriptionBuilder.appendWithSeparator(string).toString());
    }

    public void showToggleButton(boolean showToggleButton) {
        this.txtToggleButton.setVisibility(showToggleButton ? 0 : 8);
    }

    public void setSelectedFilters(Collection<FilterItem> selectedFilters) {
        this.selectedFilters = selectedFilters;
    }

    public void setSelectionMode(SelectionMode selectionMode) {
        this.selectionMode = selectionMode;
        this.buttonManager.init();
    }

    public void clearSelection() {
        this.buttonManager.clearSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class CheckableButtonManager {
        private final View.OnClickListener onClickListener;

        /* synthetic */ CheckableButtonManager(FilterCategoryView filterCategoryView, AnonymousClass1 anonymousClass1) {
            this();
        }

        private CheckableButtonManager() {
            this.onClickListener = fetchOnClickListener();
        }

        public void init() {
            for (CheckableButton checkableButton : FilterCategoryView.this.checkableButtonList) {
                checkableButton.setOnClickListener(null);
                checkableButton.setTypeface(DisneyFonts.getAvenirHeavyTypeface(FilterCategoryView.this.getContext()));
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
                    this.f$0.m81xd9dd086d(view);
                }
            };
        }

        /* JADX INFO: renamed from: lambda$fetchOnClickListener$0$com-disney-wdpro-support-filter-FilterCategoryView$CheckableButtonManager, reason: not valid java name */
        /* synthetic */ void m81xd9dd086d(View view) {
            CheckableButton checkableButton = (CheckableButton) view;
            for (CheckableButton checkableButton2 : FilterCategoryView.this.checkableButtonList) {
                if (checkableButton2 != checkableButton) {
                    checkableButton2.setChecked(false);
                }
            }
        }
    }
}
