package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.google.common.collect.Lists;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FilterCategoryView extends LinearLayout {
    private CheckableButtonManager buttonManager;
    private List<CheckableButton> checkableButtonList;
    private ExpandableFlowLayout expandableFlowLayout;
    private FinderFilterFragment.FilterGroup filterGroup;
    private TextView filterOptionIconTextView;
    private LinearLayout filterOptionLayout;
    private TextView filterOptionTitleTextView;
    private TextView groupNameTextView;
    private LayoutInflater inflater;
    private FilterCategoryViewListener listener;
    private TextView multiGroupNameTipTextView;
    private List<FinderFacetItem> selectedFilters;
    private SelectionMode selectionMode;
    private ViewState state;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.views.FilterCategoryView$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$views$FilterCategoryView$ViewState;

        static {
            int[] iArr = new int[ViewState.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$views$FilterCategoryView$ViewState = iArr;
            try {
                iArr[ViewState.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$views$FilterCategoryView$ViewState[ViewState.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private final class CheckableButtonManager {
        private View.OnClickListener onClickListener;

        private CheckableButtonManager() {
            this.onClickListener = fetchOnClickListener();
        }

        private View.OnClickListener fetchOnClickListener() {
            return new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.FilterCategoryView.CheckableButtonManager.1
                @Override // android.view.View.OnClickListener
                @SensorsDataInstrumented
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    CheckableButton checkableButton = (CheckableButton) view;
                    for (CheckableButton checkableButton2 : FilterCategoryView.this.checkableButtonList) {
                        if (checkableButton2 != checkableButton) {
                            checkableButton2.setChecked(false);
                        }
                    }
                    SensorsDataAutoTrackHelper.trackViewOnClick(view);
                    NBSActionInstrumentation.onClickEventExit();
                }
            };
        }

        public void clearSelection() {
            Iterator it = FilterCategoryView.this.checkableButtonList.iterator();
            while (it.hasNext()) {
                ((CheckableButton) it.next()).setChecked(false);
            }
        }

        public void init() {
            Iterator it = FilterCategoryView.this.checkableButtonList.iterator();
            while (it.hasNext()) {
                ((CheckableButton) it.next()).setOnClickListener(null);
            }
            if (FilterCategoryView.this.selectionMode == SelectionMode.SINGLE) {
                for (CheckableButton checkableButton : FilterCategoryView.this.checkableButtonList) {
                    if (checkableButton != null) {
                        checkableButton.setOnClickListener(this.onClickListener);
                    }
                }
            }
        }
    }

    public interface FilterCategoryViewListener {
        void onChangeState(ViewState viewState);

        void onItemChecked(FinderFacetItem finderFacetItem, boolean z, CompoundButton compoundButton);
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
        init();
    }

    public FilterCategoryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.checkableButtonList = Lists.newArrayList();
        init();
    }

    private CheckableButton createFilterItemView(final FinderFacetItem finderFacetItem) {
        boolean z = false;
        CheckableButton checkableButton = (CheckableButton) this.inflater.inflate(R.layout.item_filter_facet_button, (ViewGroup) this.expandableFlowLayout, false);
        checkableButton.setText(finderFacetItem.getValue());
        List<FinderFacetItem> list = this.selectedFilters;
        if (list != null && list.contains(finderFacetItem)) {
            z = true;
        }
        checkableButton.setChecked(z);
        if (checkableButton.isChecked()) {
            checkableButton.setTextAppearance(R.style.filterSelect);
        } else {
            checkableButton.setTextAppearance(R.style.filterNormal);
        }
        checkableButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.facilityui.views.FilterCategoryView.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            @SensorsDataInstrumented
            public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                FilterCategoryView.this.refreshSubgroupTitle();
                if (FilterCategoryView.this.listener != null) {
                    FilterCategoryView.this.listener.onItemChecked(finderFacetItem, z2, compoundButton);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(compoundButton);
            }
        });
        this.expandableFlowLayout.addView(checkableButton);
        return checkableButton;
    }

    private void init() {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        this.inflater = layoutInflater;
        layoutInflater.inflate(R.layout.item_finder_filter_radio, (ViewGroup) this, true);
        this.buttonManager = new CheckableButtonManager();
        this.selectionMode = SelectionMode.MULTIPLE;
        this.groupNameTextView = (TextView) findViewById(R.id.group_header_text_view);
        this.multiGroupNameTipTextView = (TextView) findViewById(R.id.group_header_multiple_tip);
        this.filterOptionLayout = (LinearLayout) findViewById(R.id.filter_option_layout);
        this.filterOptionIconTextView = (TextView) findViewById(R.id.filter_option_icon_text_view);
        this.filterOptionTitleTextView = (TextView) findViewById(R.id.filter_options_title_text_view);
        this.expandableFlowLayout = (ExpandableFlowLayout) findViewById(R.id.options_layout);
        this.filterOptionLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.FilterCategoryView.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (FilterCategoryView.this.expandableFlowLayout.isExpanded()) {
                    FilterCategoryView.this.setState(ViewState.COLLAPSED, true);
                } else {
                    FilterCategoryView.this.setState(ViewState.EXPANDED, true);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.expandableFlowLayout.setNotCollapsibleLines(20);
        this.expandableFlowLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.facilityui.views.FilterCategoryView.2
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (FilterCategoryView.this.expandableFlowLayout.canBeExpanded()) {
                    return;
                }
                FilterCategoryView.this.filterOptionLayout.post(new Runnable() { // from class: com.disney.wdpro.facilityui.views.FilterCategoryView.2.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        FilterCategoryView.this.filterOptionLayout.setVisibility(8);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshSubgroupTitle() {
        if (this.filterGroup.getCategoryWrapper().getFacetCategoryType().isMultipleSelectionAllowed()) {
            this.multiGroupNameTipTextView.setVisibility(0);
        } else {
            this.multiGroupNameTipTextView.setVisibility(8);
        }
        this.groupNameTextView.setText(this.filterGroup.getCategoryWrapper().getCategoryLegend());
    }

    public void clearSelection() {
        this.buttonManager.clearSelection();
    }

    public ViewState getState() {
        return this.state;
    }

    public void setFilterGroup(FinderFilterFragment.FilterGroup filterGroup) {
        this.filterGroup = filterGroup;
    }

    public void setItems(List<FinderFacetItem> list) {
        this.checkableButtonList.clear();
        Iterator<FinderFacetItem> it = list.iterator();
        while (it.hasNext()) {
            this.checkableButtonList.add(createFilterItemView(it.next()));
        }
        this.buttonManager.init();
        refreshSubgroupTitle();
    }

    public void setItemsByGroup(Map<String, List<FinderFacetItem>> map) {
        this.checkableButtonList.clear();
        for (String str : map.keySet()) {
            if (!str.equals(this.filterGroup.getCategoryWrapper().getCategoryLegend())) {
                TextView textView = (TextView) this.inflater.inflate(R.layout.item_filter_facet_subcategory, (ViewGroup) this.expandableFlowLayout, false);
                textView.setText(str);
                this.expandableFlowLayout.addView(textView);
                if (!this.expandableFlowLayout.isCollapsibleByView()) {
                    this.expandableFlowLayout.setFirstCollapsibleView(textView);
                }
            }
            Iterator<FinderFacetItem> it = map.get(str).iterator();
            while (it.hasNext()) {
                this.checkableButtonList.add(createFilterItemView(it.next()));
            }
        }
        this.buttonManager.init();
        refreshSubgroupTitle();
    }

    public void setListener(FilterCategoryViewListener filterCategoryViewListener) {
        this.listener = filterCategoryViewListener;
    }

    public void setSelectedFilters(List<FinderFacetItem> list) {
        this.selectedFilters = list;
    }

    public void setSelectionMode(SelectionMode selectionMode) {
        this.selectionMode = selectionMode;
        this.buttonManager.init();
    }

    public void setState(ViewState viewState) {
        setState(viewState, false);
    }

    public void setState(ViewState viewState, boolean z) {
        this.state = viewState;
        int i = AnonymousClass4.$SwitchMap$com$disney$wdpro$facilityui$views$FilterCategoryView$ViewState[viewState.ordinal()];
        if (i == 1) {
            this.filterOptionIconTextView.setText(com.disney.wdpro.support.R.string.icon_menus_button);
            this.filterOptionTitleTextView.setText(R.string.finder_filter_less_options);
            if (!this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(z);
            }
        } else if (i != 2) {
            this.filterOptionTitleTextView.setVisibility(8);
        } else {
            this.filterOptionIconTextView.setText(com.disney.wdpro.support.R.string.icon_add_button);
            this.filterOptionTitleTextView.setText(R.string.finder_filter_more_options);
            if (this.expandableFlowLayout.isExpanded()) {
                this.expandableFlowLayout.toggle(z);
            }
        }
        FilterCategoryViewListener filterCategoryViewListener = this.listener;
        if (filterCategoryViewListener != null) {
            filterCategoryViewListener.onChangeState(viewState);
        }
    }
}
