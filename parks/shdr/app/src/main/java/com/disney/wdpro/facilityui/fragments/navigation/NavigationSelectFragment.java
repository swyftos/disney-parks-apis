package com.disney.wdpro.facilityui.fragments.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.NavigationAdapter;
import com.disney.wdpro.facilityui.adapters.NavigationSelectAdapter;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewDataKt;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.NavigationSelectTypeEnum;
import com.disney.wdpro.facilityui.viewmodels.NavigationInputState;
import com.disney.wdpro.facilityui.viewmodels.NavigationPage;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import com.disney.wdpro.facilityui.views.TrackeableEditText;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 X2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J&\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u001a\u0010E\u001a\u00020<2\u0006\u0010F\u001a\u00020@2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010G\u001a\u00020<H\u0016J\b\u0010H\u001a\u00020<H\u0016J\b\u0010I\u001a\u00020<H\u0016J\b\u0010J\u001a\u000202H\u0016J\b\u0010K\u001a\u00020<H\u0002J\b\u0010L\u001a\u00020<H\u0003J\b\u0010M\u001a\u00020<H\u0002J\b\u0010N\u001a\u00020<H\u0002J\u0010\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020<H\u0002J\u0010\u0010S\u001a\u00020<2\u0006\u0010T\u001a\u000202H\u0002J\b\u0010U\u001a\u00020<H\u0002J\b\u0010V\u001a\u00020<H\u0002J\b\u0010W\u001a\u00020<H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082.¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "naviAnalyticsTracker", "Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "getNaviAnalyticsTracker", "()Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "setNaviAnalyticsTracker", "(Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;)V", "facilityNavigationManager", "Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "getFacilityNavigationManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "setFacilityNavigationManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;)V", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "getNavigationViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "setNavigationViewModel", "(Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;)V", "recycleViewAdapter", "Lcom/disney/wdpro/facilityui/adapters/NavigationAdapter;", "getRecycleViewAdapter", "()Lcom/disney/wdpro/facilityui/adapters/NavigationAdapter;", "setRecycleViewAdapter", "(Lcom/disney/wdpro/facilityui/adapters/NavigationAdapter;)V", "fragmentNavigationSelect", "Landroidx/appcompat/widget/LinearLayoutCompat;", "locationSelectEnd", "Lcom/disney/wdpro/facilityui/views/TrackeableEditText;", "locationSelectStart", "selectCloseBtn", "Landroid/widget/ImageView;", "selectTitle", "Landroid/widget/TextView;", "initStart", "", "initEnd", "keyboardUtil", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "isKeyboardShowing", "", "locationSelectLayout", "selectRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "onStop", "onDestroy", "getAnalyticsPageName", "initUIComponents", "initView", "observeLiveData", "initSearchData", "showSoftInput", "editText", "Landroid/widget/EditText;", "hideKeyboard", "showSelectToast", "text", "closeKeyboard", "showLocationPermissionDialog", "initTextChangedListener", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSelectFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public FacilityNavigationManager facilityNavigationManager;
    private LinearLayoutCompat fragmentNavigationSelect;
    private String initEnd;
    private String initStart;
    private boolean isKeyboardShowing;
    private KeyboardUtil keyboardUtil;
    private TrackeableEditText locationSelectEnd;
    private LinearLayoutCompat locationSelectLayout;
    private TrackeableEditText locationSelectStart;

    @Inject
    public FinderNaviAnalyticsTracker naviAnalyticsTracker;
    public NavigationViewModel navigationViewModel;
    public NavigationAdapter recycleViewAdapter;
    private ImageView selectCloseBtn;
    private RecyclerView selectRecycleView;
    private TextView selectTitle;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectFragment;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NavigationSelectFragment newInstance() {
            return new NavigationSelectFragment();
        }
    }

    private final void closeKeyboard() {
        Context context = getContext();
        if (context != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            TrackeableEditText trackeableEditText = this.locationSelectStart;
            if (trackeableEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                trackeableEditText = null;
            }
            inputMethodManager.hideSoftInputFromWindow(trackeableEditText.getWindowToken(), 0);
        }
    }

    private final void hideKeyboard() {
        LinearLayoutCompat linearLayoutCompat = this.fragmentNavigationSelect;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentNavigationSelect");
            linearLayoutCompat = null;
        }
        KeyboardUtil.hideKeyboard(linearLayoutCompat);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    private final void initSearchData() {
        NavigationSelectBean startSelectBean;
        NavigationSelectBean startSelectBean2;
        String name;
        Spanned spannedFromHtml;
        String string;
        FinderItem finderItem;
        NavigationLocationItem suggestionItem;
        String string2;
        FinderItem finderItem2;
        NavigationSelectBean startSelectBean3;
        Object value = getNavigationViewModel().getInputState().getValue();
        Intrinsics.checkNotNull(value);
        NavigationInputState navigationInputState = (NavigationInputState) value;
        NavigationSelectBean startSelectBean4 = navigationInputState.getStartSelectBean();
        TrackeableEditText trackeableEditText = null;
        String str = "";
        if ((startSelectBean4 != null ? startSelectBean4.getSuggestionItem() : null) != null) {
            startSelectBean = navigationInputState.getStartSelectBean();
            if (startSelectBean != null || (suggestionItem = startSelectBean.getSuggestionItem()) == null || (string = suggestionItem.getName()) == null) {
                startSelectBean2 = navigationInputState.getStartSelectBean();
                if (startSelectBean2 != null || (finderItem = startSelectBean2.getFinderItem()) == null) {
                    name = null;
                } else {
                    name = finderItem.getName();
                }
                spannedFromHtml = Html.fromHtml(name);
                if (spannedFromHtml != null) {
                    string = spannedFromHtml.toString();
                } else {
                    string = "";
                }
            }
        } else {
            NavigationSelectBean startSelectBean5 = navigationInputState.getStartSelectBean();
            if ((startSelectBean5 != null ? startSelectBean5.getFinderItem() : null) != null) {
                startSelectBean = navigationInputState.getStartSelectBean();
                if (startSelectBean != null) {
                    startSelectBean2 = navigationInputState.getStartSelectBean();
                    if (startSelectBean2 != null) {
                        name = null;
                    } else {
                        name = null;
                    }
                    spannedFromHtml = Html.fromHtml(name);
                    if (spannedFromHtml != null) {
                        string = spannedFromHtml.toString();
                    } else {
                        string = "";
                    }
                } else {
                    startSelectBean2 = navigationInputState.getStartSelectBean();
                    if (startSelectBean2 != null) {
                        name = null;
                    } else {
                        name = null;
                    }
                    spannedFromHtml = Html.fromHtml(name);
                    if (spannedFromHtml != null) {
                        string = spannedFromHtml.toString();
                    } else {
                        string = "";
                    }
                }
            } else {
                NavigationInputState navigationInputState2 = (NavigationInputState) getNavigationViewModel().getInputState().getValue();
                if (((navigationInputState2 == null || (startSelectBean3 = navigationInputState2.getStartSelectBean()) == null) ? null : startSelectBean3.getMyLocationItem()) != null) {
                    string = getString(R.string.navigation_map_location_my_location);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = "";
                }
            }
        }
        this.initStart = string;
        NavigationSelectBean endSelectBean = navigationInputState.getEndSelectBean();
        Spanned spannedFromHtml2 = Html.fromHtml((endSelectBean == null || (finderItem2 = endSelectBean.getFinderItem()) == null) ? null : finderItem2.getName());
        if (spannedFromHtml2 != null && (string2 = spannedFromHtml2.toString()) != null) {
            str = string2;
        }
        this.initEnd = str;
        TrackeableEditText trackeableEditText2 = this.locationSelectStart;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText2 = null;
        }
        String str2 = this.initStart;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initStart");
            str2 = null;
        }
        trackeableEditText2.setText(str2);
        TrackeableEditText trackeableEditText3 = this.locationSelectEnd;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
            trackeableEditText3 = null;
        }
        String str3 = this.initEnd;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initEnd");
            str3 = null;
        }
        trackeableEditText3.setText(str3);
        if (getNavigationViewModel().getSelectType() == NavigationSelectTypeEnum.START) {
            TrackeableEditText trackeableEditText4 = this.locationSelectStart;
            if (trackeableEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            } else {
                trackeableEditText = trackeableEditText4;
            }
            showSoftInput(trackeableEditText);
            return;
        }
        TrackeableEditText trackeableEditText5 = this.locationSelectEnd;
        if (trackeableEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
        } else {
            trackeableEditText = trackeableEditText5;
        }
        showSoftInput(trackeableEditText);
    }

    private final void initTextChangedListener() {
        TextWatcher textWatcher = new TextWatcher() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.initTextChangedListener.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                TrackeableEditText trackeableEditText = NavigationSelectFragment.this.locationSelectStart;
                if (trackeableEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    trackeableEditText = null;
                }
                NavigationSelectFragment.this.getNavigationViewModel().onStartKeywordChange(StringsKt.trim(String.valueOf(trackeableEditText.getText())).toString());
            }
        };
        TrackeableEditText trackeableEditText = this.locationSelectStart;
        TrackeableEditText trackeableEditText2 = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText = null;
        }
        trackeableEditText.addTextChangedListener(textWatcher);
        TextWatcher textWatcher2 = new TextWatcher() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.initTextChangedListener.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                TrackeableEditText trackeableEditText3 = NavigationSelectFragment.this.locationSelectEnd;
                if (trackeableEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                    trackeableEditText3 = null;
                }
                NavigationSelectFragment.this.getNavigationViewModel().onEndKeywordChange(StringsKt.trim(String.valueOf(trackeableEditText3.getText())).toString());
            }
        };
        TrackeableEditText trackeableEditText3 = this.locationSelectEnd;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
            trackeableEditText3 = null;
        }
        trackeableEditText3.addTextChangedListener(textWatcher2);
        TrackeableEditText trackeableEditText4 = this.locationSelectStart;
        if (trackeableEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText4 = null;
        }
        trackeableEditText4.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.initTextChangedListener.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getAction() != 0) {
                    return false;
                }
                TrackeableEditText trackeableEditText5 = NavigationSelectFragment.this.locationSelectEnd;
                TrackeableEditText trackeableEditText6 = null;
                if (trackeableEditText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                    trackeableEditText5 = null;
                }
                String strValueOf = String.valueOf(trackeableEditText5.getText());
                String str = NavigationSelectFragment.this.initEnd;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("initEnd");
                    str = null;
                }
                if (Intrinsics.areEqual(strValueOf, str)) {
                    return false;
                }
                String string = NavigationSelectFragment.this.getString(R.string.navigation_select_end_first);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                LinearLayoutCompat linearLayoutCompat = NavigationSelectFragment.this.locationSelectLayout;
                if (linearLayoutCompat != null) {
                    linearLayoutCompat.setBackgroundResource(R.drawable.corner_8_red_border_bg);
                }
                TrackeableEditText trackeableEditText7 = NavigationSelectFragment.this.locationSelectEnd;
                if (trackeableEditText7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                } else {
                    trackeableEditText6 = trackeableEditText7;
                }
                trackeableEditText6.setTextColor(NavigationSelectFragment.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_red));
                NavigationSelectFragment.this.showSelectToast(string);
                NavigationSelectFragment.this.getNaviAnalyticsTracker().trackMapRouteAlertView(FinderAnalyticsConstants.FINDER_NAVI_VALUE_ALERT_SELECT_DESTINATION_FIRST);
                return true;
            }
        });
        TrackeableEditText trackeableEditText5 = this.locationSelectEnd;
        if (trackeableEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
            trackeableEditText5 = null;
        }
        trackeableEditText5.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.initTextChangedListener.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getAction() != 0) {
                    return false;
                }
                TrackeableEditText trackeableEditText6 = NavigationSelectFragment.this.locationSelectStart;
                TrackeableEditText trackeableEditText7 = null;
                if (trackeableEditText6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    trackeableEditText6 = null;
                }
                String strValueOf = String.valueOf(trackeableEditText6.getText());
                String str = NavigationSelectFragment.this.initStart;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("initStart");
                    str = null;
                }
                if (Intrinsics.areEqual(strValueOf, str)) {
                    return false;
                }
                String string = NavigationSelectFragment.this.getString(R.string.navigation_select_start_first);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                LinearLayoutCompat linearLayoutCompat = NavigationSelectFragment.this.locationSelectLayout;
                if (linearLayoutCompat != null) {
                    linearLayoutCompat.setBackgroundResource(R.drawable.corner_8_red_border_bg);
                }
                TrackeableEditText trackeableEditText8 = NavigationSelectFragment.this.locationSelectStart;
                if (trackeableEditText8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                } else {
                    trackeableEditText7 = trackeableEditText8;
                }
                trackeableEditText7.setTextColor(NavigationSelectFragment.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_red));
                NavigationSelectFragment.this.showSelectToast(string);
                NavigationSelectFragment.this.getNaviAnalyticsTracker().trackMapRouteAlertView(FinderAnalyticsConstants.FINDER_NAVI_VALUE_ALERT_SELECT_START_FIRST);
                return true;
            }
        });
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.initTextChangedListener.7
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean hasFocus) {
                if (hasFocus) {
                    LinearLayoutCompat linearLayoutCompat = NavigationSelectFragment.this.locationSelectLayout;
                    if (linearLayoutCompat != null) {
                        linearLayoutCompat.setBackgroundResource(R.drawable.corner_8_blue_border_gray_two_bg);
                    }
                    TrackeableEditText trackeableEditText6 = NavigationSelectFragment.this.locationSelectEnd;
                    TrackeableEditText trackeableEditText7 = null;
                    if (trackeableEditText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                        trackeableEditText6 = null;
                    }
                    trackeableEditText6.setTextColor(NavigationSelectFragment.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
                    TrackeableEditText trackeableEditText8 = NavigationSelectFragment.this.locationSelectStart;
                    if (trackeableEditText8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText8 = null;
                    }
                    trackeableEditText8.setTextColor(NavigationSelectFragment.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
                    TrackeableEditText trackeableEditText9 = NavigationSelectFragment.this.locationSelectStart;
                    if (trackeableEditText9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    } else {
                        trackeableEditText7 = trackeableEditText9;
                    }
                    if (Intrinsics.areEqual(view, trackeableEditText7)) {
                        NavigationSelectFragment.this.getNavigationViewModel().setSelectType(NavigationSelectTypeEnum.START);
                        NavigationSelectFragment.this.getNavigationViewModel().onStartInit();
                    } else {
                        NavigationSelectFragment.this.getNavigationViewModel().setSelectType(NavigationSelectTypeEnum.END);
                        NavigationSelectFragment.this.getNavigationViewModel().onEndInit();
                    }
                }
            }
        };
        TrackeableEditText trackeableEditText6 = this.locationSelectStart;
        if (trackeableEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText6 = null;
        }
        trackeableEditText6.setOnFocusChangeListener(onFocusChangeListener);
        TrackeableEditText trackeableEditText7 = this.locationSelectEnd;
        if (trackeableEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
            trackeableEditText7 = null;
        }
        trackeableEditText7.setOnFocusChangeListener(onFocusChangeListener);
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.initTextChangedListener.9
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView view, int actionId, KeyEvent event) {
                if (actionId != 3) {
                    return false;
                }
                TrackeableEditText trackeableEditText8 = null;
                if (NavigationSelectFragment.this.getNavigationViewModel().getSelectType() == NavigationSelectTypeEnum.START) {
                    NavigationViewModel navigationViewModel = NavigationSelectFragment.this.getNavigationViewModel();
                    TrackeableEditText trackeableEditText9 = NavigationSelectFragment.this.locationSelectStart;
                    if (trackeableEditText9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText9 = null;
                    }
                    navigationViewModel.onSearchStart(String.valueOf(trackeableEditText9.getText()));
                    FinderNaviAnalyticsTracker naviAnalyticsTracker = NavigationSelectFragment.this.getNaviAnalyticsTracker();
                    TrackeableEditText trackeableEditText10 = NavigationSelectFragment.this.locationSelectStart;
                    if (trackeableEditText10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                        trackeableEditText10 = null;
                    }
                    naviAnalyticsTracker.trackMapRouteSearchClick(String.valueOf(trackeableEditText10.getText()));
                } else {
                    NavigationViewModel navigationViewModel2 = NavigationSelectFragment.this.getNavigationViewModel();
                    TrackeableEditText trackeableEditText11 = NavigationSelectFragment.this.locationSelectEnd;
                    if (trackeableEditText11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                        trackeableEditText11 = null;
                    }
                    navigationViewModel2.onEndKeywordChange(String.valueOf(trackeableEditText11.getText()));
                    FinderNaviAnalyticsTracker naviAnalyticsTracker2 = NavigationSelectFragment.this.getNaviAnalyticsTracker();
                    TrackeableEditText trackeableEditText12 = NavigationSelectFragment.this.locationSelectEnd;
                    if (trackeableEditText12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                        trackeableEditText12 = null;
                    }
                    naviAnalyticsTracker2.trackMapRouteSearchClick(String.valueOf(trackeableEditText12.getText()));
                }
                TrackeableEditText trackeableEditText13 = NavigationSelectFragment.this.locationSelectStart;
                if (trackeableEditText13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
                    trackeableEditText13 = null;
                }
                trackeableEditText13.clearFocus();
                TrackeableEditText trackeableEditText14 = NavigationSelectFragment.this.locationSelectEnd;
                if (trackeableEditText14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
                } else {
                    trackeableEditText8 = trackeableEditText14;
                }
                trackeableEditText8.clearFocus();
                NavigationSelectFragment.this.getNavigationViewModel().navigateTo(NavigationPage.SelectList);
                return false;
            }
        };
        TrackeableEditText trackeableEditText8 = this.locationSelectStart;
        if (trackeableEditText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText8 = null;
        }
        trackeableEditText8.setOnEditorActionListener(onEditorActionListener);
        TrackeableEditText trackeableEditText9 = this.locationSelectEnd;
        if (trackeableEditText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
        } else {
            trackeableEditText2 = trackeableEditText9;
        }
        trackeableEditText2.setOnEditorActionListener(onEditorActionListener);
    }

    private final void initUIComponents() {
        initView();
        observeLiveData();
        initSearchData();
        initTextChangedListener();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void initView() {
        setRecycleViewAdapter(new NavigationSelectAdapter(getNavigationViewModel(), new Function1() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationSelectFragment.initView$lambda$2(this.f$0, (NavigationRecycleViewData) obj);
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return NavigationSelectFragment.initView$lambda$3(this.f$0);
            }
        }));
        RecyclerView recyclerView = this.selectRecycleView;
        ImageView imageView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecycleView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.selectRecycleView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecycleView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(getRecycleViewAdapter());
        RecyclerView recyclerView3 = this.selectRecycleView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectRecycleView");
            recyclerView3 = null;
        }
        recyclerView3.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return NavigationSelectFragment.initView$lambda$4(this.f$0, view, motionEvent);
            }
        });
        TextView textView = this.selectTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTitle");
            textView = null;
        }
        textView.setText(getString(R.string.navigation_select_title));
        ImageView imageView2 = this.selectCloseBtn;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectCloseBtn");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationSelectFragment.initView$lambda$5(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(NavigationSelectFragment navigationSelectFragment, NavigationRecycleViewData it) {
        NavigationInputState navigationInputStateCopy$default;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof NavigationRecycleViewData.MyLocationData) && !((NavigationRecycleViewData.MyLocationData) it).isInPark()) {
            return Unit.INSTANCE;
        }
        navigationSelectFragment.hideKeyboard();
        NavigationSelectBean navigationSelectBean = NavigationRecycleViewDataKt.toNavigationSelectBean(it);
        Object value = navigationSelectFragment.getNavigationViewModel().getInputState().getValue();
        Intrinsics.checkNotNull(value);
        NavigationInputState navigationInputState = (NavigationInputState) value;
        if (navigationSelectFragment.getNavigationViewModel().getSelectType() == NavigationSelectTypeEnum.START) {
            navigationInputStateCopy$default = navigationSelectBean.getMyLocationItem() != null ? NavigationInputState.copy$default(navigationInputState, new NavigationSelectBean(navigationSelectFragment.getFacilityNavigationManager().getCurrentLocation(), null, null, 6, null), null, 2, null) : NavigationInputState.copy$default(navigationInputState, navigationSelectBean, null, 2, null);
        } else {
            navigationInputStateCopy$default = NavigationInputState.copy$default(navigationInputState, null, navigationSelectBean, 1, null);
        }
        navigationSelectFragment.getNavigationViewModel().onNewInputNavigationSelect(navigationInputStateCopy$default);
        navigationSelectFragment.getNavigationViewModel().navigateTo(NavigationPage.Map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(NavigationSelectFragment navigationSelectFragment) {
        if (FinderDistanceUtil.isLocationPermissionGranted(navigationSelectFragment.requireContext())) {
            navigationSelectFragment.getNavigationViewModel().onMyPositionRefresh();
        } else {
            navigationSelectFragment.closeKeyboard();
            navigationSelectFragment.showLocationPermissionDialog();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$4(NavigationSelectFragment navigationSelectFragment, View view, MotionEvent motionEvent) {
        if (!navigationSelectFragment.isKeyboardShowing || motionEvent.getAction() != 2) {
            return false;
        }
        navigationSelectFragment.hideKeyboard();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$5(NavigationSelectFragment navigationSelectFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        navigationSelectFragment.hideKeyboard();
        navigationSelectFragment.getNavigationViewModel().navigateTo(NavigationPage.Map);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void observeLiveData() {
        getNavigationViewModel().getRecycleViewData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NavigationSelectFragment.observeLiveData$lambda$7(this.f$0, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observeLiveData$lambda$7(final NavigationSelectFragment navigationSelectFragment, List list) {
        NavigationAdapter recycleViewAdapter = navigationSelectFragment.getRecycleViewAdapter();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        recycleViewAdapter.submitList(list, new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NavigationSelectFragment.observeLiveData$lambda$7$lambda$6(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$7$lambda$6(NavigationSelectFragment navigationSelectFragment) {
        List<Object> currentList = navigationSelectFragment.getRecycleViewAdapter().getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        if (currentList.isEmpty()) {
            return;
        }
        try {
            RecyclerView recyclerView = navigationSelectFragment.selectRecycleView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectRecycleView");
                recyclerView = null;
            }
            recyclerView.scrollToPosition(0);
        } catch (Exception unused) {
        }
    }

    private final void showLocationPermissionDialog() {
        SpannableString spannableString = new SpannableString(Html.fromHtml(requireContext().getString(R.string.location_permission_des), 0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new MulanBottomDialog.Builder(contextRequireContext).setMulanTitle(requireContext().getString(R.string.location_permission_title)).setMulanSpanMessage(spannableString).setCloseButtonVisibility(0).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setPositiveButton(requireContext().getString(R.string.location_permission_positive)).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment.showLocationPermissionDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCloseButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                Utils.goToSettingPage(NavigationSelectFragment.this.requireActivity());
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSelectToast(String text) {
        TrackeableEditText trackeableEditText = this.locationSelectStart;
        TrackeableEditText trackeableEditText2 = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectStart");
            trackeableEditText = null;
        }
        trackeableEditText.clearFocus();
        TrackeableEditText trackeableEditText3 = this.locationSelectEnd;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationSelectEnd");
        } else {
            trackeableEditText2 = trackeableEditText3;
        }
        trackeableEditText2.clearFocus();
        hideKeyboard();
        MulanBanner.from(text, requireActivity()).setAutoCancelTime(2000).show();
    }

    private final void showSoftInput(final EditText editText) {
        editText.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                NavigationSelectFragment.showSoftInput$lambda$8(editText);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSoftInput$lambda$8(EditText editText) {
        editText.requestFocus();
        KeyboardUtil.showKeyboard(editText);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityNavigationManager getFacilityNavigationManager() {
        FacilityNavigationManager facilityNavigationManager = this.facilityNavigationManager;
        if (facilityNavigationManager != null) {
            return facilityNavigationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityNavigationManager");
        return null;
    }

    public final FinderNaviAnalyticsTracker getNaviAnalyticsTracker() {
        FinderNaviAnalyticsTracker finderNaviAnalyticsTracker = this.naviAnalyticsTracker;
        if (finderNaviAnalyticsTracker != null) {
            return finderNaviAnalyticsTracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("naviAnalyticsTracker");
        return null;
    }

    public final NavigationViewModel getNavigationViewModel() {
        NavigationViewModel navigationViewModel = this.navigationViewModel;
        if (navigationViewModel != null) {
            return navigationViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
        return null;
    }

    public final NavigationAdapter getRecycleViewAdapter() {
        NavigationAdapter navigationAdapter = this.recycleViewAdapter;
        if (navigationAdapter != null) {
            return navigationAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdapter");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
        setNavigationViewModel((NavigationViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(NavigationViewModel.class));
        KeyboardUtil keyboardUtil = new KeyboardUtil(requireActivity(), new KeyboardUtil.OnKeyboardVisibilityChangedListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectFragment$$ExternalSyntheticLambda3
            @Override // com.disney.wdpro.support.util.KeyboardUtil.OnKeyboardVisibilityChangedListener
            public final void onKeyboardVisibilityChanged(boolean z) {
                this.f$0.isKeyboardShowing = z;
            }
        });
        this.keyboardUtil = keyboardUtil;
        keyboardUtil.register();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_navigation_select, container, false);
        this.selectTitle = (TextView) viewInflate.findViewById(R.id.selectTitle);
        this.selectCloseBtn = (ImageView) viewInflate.findViewById(R.id.selectCloseBtn);
        this.locationSelectStart = (TrackeableEditText) viewInflate.findViewById(R.id.locationSelectStart);
        this.locationSelectEnd = (TrackeableEditText) viewInflate.findViewById(R.id.locationSelectEnd);
        this.fragmentNavigationSelect = (LinearLayoutCompat) viewInflate.findViewById(R.id.fragmentNavigationSelect);
        this.selectRecycleView = (RecyclerView) viewInflate.findViewById(R.id.selectRecycleView);
        this.locationSelectLayout = (LinearLayoutCompat) viewInflate.findViewById(R.id.locationSelectLayout);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        KeyboardUtil keyboardUtil = this.keyboardUtil;
        if (keyboardUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
            keyboardUtil = null;
        }
        keyboardUtil.unregister();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        getNaviAnalyticsTracker().trackMapRoutePageView(FinderAnalyticsConstants.FINDER_NAVI_CONTENT_SELECT_FRAGMENT);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        hideKeyboard();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUIComponents();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacilityNavigationManager(FacilityNavigationManager facilityNavigationManager) {
        Intrinsics.checkNotNullParameter(facilityNavigationManager, "<set-?>");
        this.facilityNavigationManager = facilityNavigationManager;
    }

    public final void setNaviAnalyticsTracker(FinderNaviAnalyticsTracker finderNaviAnalyticsTracker) {
        Intrinsics.checkNotNullParameter(finderNaviAnalyticsTracker, "<set-?>");
        this.naviAnalyticsTracker = finderNaviAnalyticsTracker;
    }

    public final void setNavigationViewModel(NavigationViewModel navigationViewModel) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "<set-?>");
        this.navigationViewModel = navigationViewModel;
    }

    public final void setRecycleViewAdapter(NavigationAdapter navigationAdapter) {
        Intrinsics.checkNotNullParameter(navigationAdapter, "<set-?>");
        this.recycleViewAdapter = navigationAdapter;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
