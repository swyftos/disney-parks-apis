package com.disney.wdpro.facilityui.views.search;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.LayoutMapSearchBinding;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002*+B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0016\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\rJ \u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001aJ\b\u0010\u001b\u001a\u00020\u0015H\u0002J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\u0015H\u0002J\b\u0010\"\u001a\u00020\u0015H\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\u0018\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000fH\u0002J\u0010\u0010)\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/views/search/MapSearchLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "onSearchSubmitListener", "Lcom/disney/wdpro/facilityui/views/search/MapSearchLayout$OnSearchSubmitListener;", "onSearchStatusChangeListener", "Lcom/disney/wdpro/facilityui/views/search/MapSearchLayout$OnSearchStatusChangeListener;", "exitHintStr", "", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/LayoutMapSearchBinding;", "getViewBinding", "()Lcom/disney/wdpro/facilityui/databinding/LayoutMapSearchBinding;", "setOnSearchSubmitListener", "", "setOnSearchStatusChangeListener", "loadSearchView", "hintText", "hotWords", "", "initView", "setSearchBtnColor", "initViewListener", "setSearchEditTextFocus", "isFocus", "", "searchList", "cancelSearch", "showKeyboard", "hideKeyboard", "hotKeywordClickTrack", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "hotKeyword", "setAnalyticsHelper", "OnSearchSubmitListener", "OnSearchStatusChangeListener", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MapSearchLayout extends FrameLayout {
    private AnalyticsHelper analyticsHelper;
    private String exitHintStr;
    private OnSearchStatusChangeListener onSearchStatusChangeListener;
    private OnSearchSubmitListener onSearchSubmitListener;
    private final LayoutMapSearchBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facilityui/views/search/MapSearchLayout$OnSearchStatusChangeListener;", "", "onCancelSearchClick", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSearchStatusChangeListener {
        void onCancelSearchClick();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/views/search/MapSearchLayout$OnSearchSubmitListener;", "", "onSearchSubmit", "", "query", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSearchSubmitListener {
        void onSearchSubmit(String query);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapSearchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.exitHintStr = "";
        LayoutMapSearchBinding layoutMapSearchBindingInflate = LayoutMapSearchBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(layoutMapSearchBindingInflate, "inflate(...)");
        this.viewBinding = layoutMapSearchBindingInflate;
        addView(layoutMapSearchBindingInflate.getRoot());
        initView();
        AccessibilityUtil.setAccessibilityDelegate(this, context.getString(R.string.finder_search_text), Button.class.getName());
    }

    private final void cancelSearch() {
        this.viewBinding.searchEditText.setText("");
        setSearchEditTextFocus(false);
        OnSearchStatusChangeListener onSearchStatusChangeListener = this.onSearchStatusChangeListener;
        if (onSearchStatusChangeListener != null) {
            onSearchStatusChangeListener.onCancelSearchClick();
        }
    }

    private final void hideKeyboard() {
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(this.viewBinding.searchEditText.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hotKeywordClickTrack(int position, String hotKeyword) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent("hot_keyword_click", Maps.immutableEntry("screen_type", FinderAnalyticsConstants.FINDER_MAP_SEARCH_INPUT_SCREEN_TYPE), Maps.immutableEntry("page_name", FinderAnalyticsConstants.FINDER_MAP_SEARCH_INPUT), Maps.immutableEntry("search_keyword", hotKeyword), Maps.immutableEntry("search_keyword_ranking", String.valueOf(position)));
        }
    }

    private final void initView() {
        LayoutMapSearchBinding layoutMapSearchBinding = this.viewBinding;
        layoutMapSearchBinding.textFlowLayout.setSubTextBackgroundRe(R.drawable.bg_search_hot_word_tag_drawable);
        layoutMapSearchBinding.textFlowLayout.setViewBeanMarginParams(new TextFlowLayout.ViewBeanMarginParams(0.0f, 8.0f, 8.0f, 0.0f));
        layoutMapSearchBinding.popularRecommendTitleTv.setVisibility(8);
        setSearchBtnColor(this.exitHintStr);
        initViewListener();
    }

    private final void initViewListener() {
        final LayoutMapSearchBinding layoutMapSearchBinding = this.viewBinding;
        layoutMapSearchBinding.searchTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapSearchLayout.initViewListener$lambda$7$lambda$2(this.f$0, view);
            }
        });
        layoutMapSearchBinding.backImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapSearchLayout.initViewListener$lambda$7$lambda$3(this.f$0, view);
            }
        });
        layoutMapSearchBinding.searchEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$initViewListener$1$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String string = StringsKt.trim(layoutMapSearchBinding.searchEditText.getText().toString()).toString();
                if (!TextUtils.isEmpty(string)) {
                    layoutMapSearchBinding.deleteImageView.setVisibility(0);
                    this.setSearchBtnColor(string);
                } else {
                    layoutMapSearchBinding.deleteImageView.setVisibility(8);
                    MapSearchLayout mapSearchLayout = this;
                    mapSearchLayout.setSearchBtnColor(mapSearchLayout.exitHintStr);
                }
            }
        });
        layoutMapSearchBinding.searchEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return MapSearchLayout.initViewListener$lambda$7$lambda$4(this.f$0, textView, i, keyEvent);
            }
        });
        layoutMapSearchBinding.searchEditText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapSearchLayout.initViewListener$lambda$7$lambda$5(this.f$0, view);
            }
        });
        layoutMapSearchBinding.deleteImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapSearchLayout.initViewListener$lambda$7$lambda$6(layoutMapSearchBinding, view);
            }
        });
        layoutMapSearchBinding.textFlowLayout.setOnTabClickListener(new TextFlowLayout.OnTabClickListener() { // from class: com.disney.wdpro.facilityui.views.search.MapSearchLayout$initViewListener$1$7
            @Override // com.disney.wdpro.support.widget.TextFlowLayout.OnTabClickListener
            public void onTabClick(int position, TextView textView) {
                layoutMapSearchBinding.searchEditText.setText(textView != null ? textView.getText() : null, TextView.BufferType.EDITABLE);
                EditText editText = layoutMapSearchBinding.searchEditText;
                editText.setSelection(editText.getText().length());
                this.searchList();
                this.hotKeywordClickTrack(position + 1, StringsKt.trim(layoutMapSearchBinding.searchEditText.getText().toString()).toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$7$lambda$2(MapSearchLayout mapSearchLayout, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        mapSearchLayout.searchList();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$7$lambda$3(MapSearchLayout mapSearchLayout, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        mapSearchLayout.cancelSearch();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initViewListener$lambda$7$lambda$4(MapSearchLayout mapSearchLayout, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        mapSearchLayout.searchList();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$7$lambda$5(MapSearchLayout mapSearchLayout, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        mapSearchLayout.setSearchEditTextFocus(true);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$7$lambda$6(LayoutMapSearchBinding layoutMapSearchBinding, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        layoutMapSearchBinding.searchEditText.setText("");
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void searchList() {
        String string = StringsKt.trim(this.viewBinding.searchEditText.getText().toString()).toString();
        if (TextUtils.isEmpty(string) && !TextUtils.isEmpty(this.exitHintStr)) {
            string = String.valueOf(this.exitHintStr);
            this.viewBinding.searchEditText.setText(string);
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        setSearchEditTextFocus(false);
        OnSearchSubmitListener onSearchSubmitListener = this.onSearchSubmitListener;
        if (onSearchSubmitListener != null) {
            onSearchSubmitListener.onSearchSubmit(string);
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent("search_apply_click", Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("cta_name", "search"), Maps.immutableEntry("search_keyword", string), Maps.immutableEntry("page_name", FinderAnalyticsConstants.FINDER_MAP_SEARCH_INPUT));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchBtnColor(String exitHintStr) {
        this.viewBinding.searchTextView.setTextColor(getContext().getColor(!TextUtils.isEmpty(exitHintStr) ? com.disney.wdpro.support.R.color.shdr_mulan_activate_blue : com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
    }

    private final void showKeyboard() {
        this.viewBinding.searchEditText.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(this.viewBinding.searchEditText, 1);
    }

    public final LayoutMapSearchBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void loadSearchView(String hintText, List<String> hotWords) {
        this.exitHintStr = hintText;
        LayoutMapSearchBinding layoutMapSearchBinding = this.viewBinding;
        layoutMapSearchBinding.searchEditText.setHint(hintText);
        setSearchBtnColor(this.exitHintStr);
        List<String> list = hotWords;
        if (list == null || list.isEmpty()) {
            layoutMapSearchBinding.popularRecommendTitleTv.setVisibility(8);
            layoutMapSearchBinding.textFlowLayout.initData(CollectionsKt.emptyList());
        } else {
            layoutMapSearchBinding.popularRecommendTitleTv.setVisibility(0);
            layoutMapSearchBinding.textFlowLayout.initData(hotWords);
        }
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    public final void setOnSearchStatusChangeListener(OnSearchStatusChangeListener onSearchStatusChangeListener) {
        this.onSearchStatusChangeListener = onSearchStatusChangeListener;
    }

    public final void setOnSearchSubmitListener(OnSearchSubmitListener onSearchSubmitListener) {
        this.onSearchSubmitListener = onSearchSubmitListener;
    }

    public final void setSearchEditTextFocus(boolean isFocus) {
        LayoutMapSearchBinding layoutMapSearchBinding = this.viewBinding;
        layoutMapSearchBinding.searchEditText.setFocusable(isFocus);
        layoutMapSearchBinding.searchEditText.setFocusableInTouchMode(isFocus);
        layoutMapSearchBinding.searchEditText.setCursorVisible(isFocus);
        EditText editText = layoutMapSearchBinding.searchEditText;
        editText.setSelection(editText.getText().length());
        if (isFocus) {
            showKeyboard();
        } else {
            hideKeyboard();
        }
    }
}
