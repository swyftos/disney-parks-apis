package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.myplanrevamp.databinding.SearchEditBarLayoutBinding;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001-B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0011J\u0012\u0010\"\u001a\u00020\u00172\b\b\u0002\u0010#\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0011H\u0002J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0011H\u0002J\u000e\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0011J\b\u0010*\u001a\u00020\u0017H\u0002J\b\u0010+\u001a\u00020\u0017H\u0002J\b\u0010,\u001a\u00020\u0017H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006."}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/SearchEditBarView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "onSearchBarCallBackListener", "Lcom/disney/wdpro/myplanrevamp/widget/SearchEditBarView$OnSearchBarCallBackListener;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/SearchEditBarLayoutBinding;", "exitHintStr", "", "isSearchStatus", "", "isDeleteIconClick", "searchContentStr", "getSearchContentStr", "()Ljava/lang/String;", "setAnalyticsHelper", "", "analyticsHelper", "setOnSearchBarCallBackListener", "setSearchText", "query", "setHintText", "hintText", "initView", "initViewListener", "setSearchEditTextFocus", "isFocus", "searchList", "isDefaultSearchStatus", "isShowDeleteIcon", "isShow", "setSearchBtnColor", "isBlueColor", "initSearchText", "isSearchBtn", "cancelSearchEdit", "showKeyboard", "hideKeyboard", "OnSearchBarCallBackListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchEditBarView extends FrameLayout {
    private SearchEditBarLayoutBinding bindingView;
    private String exitHintStr;
    private boolean isDeleteIconClick;
    private boolean isSearchStatus;
    private MyPlanTrackingHelper myPlanTrackingHelper;
    private OnSearchBarCallBackListener onSearchBarCallBackListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/SearchEditBarView$OnSearchBarCallBackListener;", "", "onSearchSubmit", "", "query", "", "onCancelBtnClick", "onBackBtnClick", "onSearchEditClick", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnSearchBarCallBackListener {
        void onBackBtnClick();

        void onCancelBtnClick();

        void onSearchEditClick();

        void onSearchSubmit(String query);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchEditBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.exitHintStr = "";
        this.isSearchStatus = true;
        this.bindingView = SearchEditBarLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        initView();
    }

    private final void cancelSearchEdit() {
        this.bindingView.searchEt.setText("");
        setSearchEditTextFocus(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSearchContentStr() {
        return StringsKt.trim(this.bindingView.searchEt.getText().toString()).toString();
    }

    private final void hideKeyboard() {
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(this.bindingView.searchEt.getWindowToken(), 0);
    }

    private final void initView() {
        initSearchText(true);
        setSearchBtnColor(false);
        initViewListener();
        setSearchEditTextFocus(true);
    }

    private final void initViewListener() {
        this.bindingView.searchTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchEditBarView.initViewListener$lambda$0(this.f$0, view);
            }
        });
        this.bindingView.backIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchEditBarView.initViewListener$lambda$1(this.f$0, view);
            }
        });
        this.bindingView.searchEt.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView.initViewListener.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence inputText, int start, int before, int count) {
                CharSequence hint;
                if ((inputText == null || inputText.length() == 0) && ((hint = SearchEditBarView.this.bindingView.searchEt.getHint()) == null || hint.length() == 0)) {
                    SearchEditBarView.this.isDeleteIconClick = false;
                    SearchEditBarView.this.isShowDeleteIcon(false);
                    SearchEditBarView.this.initSearchText(true);
                    SearchEditBarView.this.setSearchBtnColor(false);
                    return;
                }
                SearchEditBarView searchEditBarView = SearchEditBarView.this;
                searchEditBarView.isShowDeleteIcon(searchEditBarView.getSearchContentStr().length() > 0);
                SearchEditBarView.this.initSearchText(true);
                SearchEditBarView.this.setSearchBtnColor(true);
            }
        });
        this.bindingView.searchEt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchEditBarView.initViewListener$lambda$2(this.f$0, textView, i, keyEvent);
            }
        });
        this.bindingView.searchEt.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchEditBarView.initViewListener$lambda$3(this.f$0, view);
            }
        });
        this.bindingView.deleteIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchEditBarView.initViewListener$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$0(SearchEditBarView searchEditBarView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (searchEditBarView.isSearchStatus) {
            searchList$default(searchEditBarView, false, 1, null);
        } else {
            searchEditBarView.cancelSearchEdit();
            OnSearchBarCallBackListener onSearchBarCallBackListener = searchEditBarView.onSearchBarCallBackListener;
            if (onSearchBarCallBackListener != null) {
                onSearchBarCallBackListener.onCancelBtnClick();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$1(SearchEditBarView searchEditBarView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        searchEditBarView.setSearchEditTextFocus(true);
        searchEditBarView.isShowDeleteIcon(searchEditBarView.getSearchContentStr().length() > 0);
        searchEditBarView.initSearchText(true);
        searchEditBarView.setSearchBtnColor(searchEditBarView.getSearchContentStr().length() > 0);
        OnSearchBarCallBackListener onSearchBarCallBackListener = searchEditBarView.onSearchBarCallBackListener;
        if (onSearchBarCallBackListener != null) {
            onSearchBarCallBackListener.onBackBtnClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initViewListener$lambda$2(SearchEditBarView searchEditBarView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        searchList$default(searchEditBarView, false, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$3(SearchEditBarView searchEditBarView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        searchEditBarView.isShowDeleteIcon(searchEditBarView.getSearchContentStr().length() > 0);
        searchEditBarView.initSearchText(true);
        searchEditBarView.setSearchBtnColor(searchEditBarView.getSearchContentStr().length() > 0);
        searchEditBarView.setSearchEditTextFocus(true);
        OnSearchBarCallBackListener onSearchBarCallBackListener = searchEditBarView.onSearchBarCallBackListener;
        if (onSearchBarCallBackListener != null) {
            onSearchBarCallBackListener.onSearchEditClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initViewListener$lambda$4(SearchEditBarView searchEditBarView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        searchEditBarView.isDeleteIconClick = true;
        searchEditBarView.bindingView.searchEt.setText("");
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void isShowDeleteIcon(boolean isShow) {
        this.bindingView.deleteIv.setVisibility(isShow ? 0 : 8);
    }

    private final void searchList(boolean isDefaultSearchStatus) {
        MyPlanTrackingHelper myPlanTrackingHelper;
        String searchContentStr = getSearchContentStr();
        if (TextUtils.isEmpty(searchContentStr) && !TextUtils.isEmpty(this.exitHintStr)) {
            searchContentStr = String.valueOf(this.exitHintStr);
            this.bindingView.searchEt.setText(searchContentStr);
        }
        if (TextUtils.isEmpty(searchContentStr)) {
            return;
        }
        initSearchText(false);
        setSearchBtnColor(true);
        setSearchEditTextFocus(false);
        isShowDeleteIcon(false);
        OnSearchBarCallBackListener onSearchBarCallBackListener = this.onSearchBarCallBackListener;
        if (onSearchBarCallBackListener != null) {
            onSearchBarCallBackListener.onSearchSubmit(searchContentStr);
        }
        if (!isDefaultSearchStatus || (myPlanTrackingHelper = this.myPlanTrackingHelper) == null) {
            return;
        }
        myPlanTrackingHelper.trackingSearchClickEvent(searchContentStr);
    }

    static /* synthetic */ void searchList$default(SearchEditBarView searchEditBarView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        searchEditBarView.searchList(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchBtnColor(boolean isBlueColor) {
        this.bindingView.searchTv.setTextColor(getContext().getColor(isBlueColor ? R.color.shdr_mulan_activate_blue : R.color.shdr_mulan_gray_eighty));
    }

    private final void showKeyboard() {
        this.bindingView.searchEt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        final InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        this.bindingView.getRoot().getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.myplanrevamp.widget.SearchEditBarView.showKeyboard.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                inputMethodManager.showSoftInput(this.bindingView.searchEt, 1);
                this.bindingView.getRoot().getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
    }

    public final void initSearchText(boolean isSearchBtn) {
        this.isSearchStatus = isSearchBtn;
        this.bindingView.searchTv.setText(getContext().getText(isSearchBtn ? com.disney.wdpro.facilityui.R.string.finder_search_text : com.disney.wdpro.myplanrevamp.R.string.close));
    }

    public final void setAnalyticsHelper(MyPlanTrackingHelper analyticsHelper) {
        this.myPlanTrackingHelper = analyticsHelper;
    }

    public final void setHintText(String hintText) {
        setSearchBtnColor(!(hintText == null || hintText.length() == 0));
        if (hintText == null || hintText.length() == 0) {
            return;
        }
        this.exitHintStr = hintText;
        this.bindingView.searchEt.setHint(hintText);
        initSearchText(true);
    }

    public final void setOnSearchBarCallBackListener(OnSearchBarCallBackListener onSearchBarCallBackListener) {
        Intrinsics.checkNotNullParameter(onSearchBarCallBackListener, "onSearchBarCallBackListener");
        this.onSearchBarCallBackListener = onSearchBarCallBackListener;
    }

    public final void setSearchEditTextFocus(boolean isFocus) {
        this.bindingView.searchEt.setFocusable(isFocus);
        this.bindingView.searchEt.setFocusableInTouchMode(isFocus);
        this.bindingView.searchEt.setCursorVisible(isFocus);
        EditText editText = this.bindingView.searchEt;
        editText.setSelection(editText.getText().length());
        if (isFocus) {
            showKeyboard();
        } else {
            hideKeyboard();
        }
    }

    public final void setSearchText(String query) {
        if (query == null || query.length() == 0) {
            return;
        }
        this.bindingView.searchEt.setText(query, TextView.BufferType.EDITABLE);
        EditText editText = this.bindingView.searchEt;
        Editable text = editText.getText();
        editText.setSelection(text != null ? text.length() : 0);
        searchList(false);
    }
}
