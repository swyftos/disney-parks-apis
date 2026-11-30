package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.itinerary_cache.BuildConfig;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.r4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/c0;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVSDKDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVSDKDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,669:1\n1#2:670\n*E\n"})
public final class c0 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {

    @Nullable
    public static com.onetrust.otpublishers.headless.UI.UIProperty.z v;

    @Nullable
    public static com.onetrust.otpublishers.headless.UI.UIProperty.b0 w;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RelativeLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public CheckBox i;
    public CheckBox j;
    public CheckBox k;

    @Nullable
    public Context l;

    @Nullable
    public JSONObject m;

    @Nullable
    public a1 n;

    @Nullable
    public String o;

    @Nullable
    public String p;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a q;

    @Nullable
    public OTPublishersHeadlessSDK r;

    @NotNull
    public final ArrayList<View> s = new ArrayList<>();
    public final boolean t = true;
    public Trace u;

    public static final void h0(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void a() {
        for (int size = this.s.size(); size > 0; size--) {
            View view = this.s.get(size - 1);
            if (view != null && view.getVisibility() == 0 && view.isFocusable()) {
                OTLogger.c("pcTvDownFocusLockedView", "TVSDKListLocking the Focus to the last visible item " + size);
                OTLogger.c("pcTvDownFocusLockedView", "TVSDKListLocking the Focus to the last visible item " + view.getClass().getName());
                if (r4.m0(view)) {
                    return;
                }
            }
        }
    }

    public final void j0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str)};
        CheckBox checkBox = this.i;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            checkBox = null;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, checkBox);
        CheckBox checkBox2 = this.j;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
            checkBox2 = null;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, checkBox2);
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
            textView2 = null;
        }
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
    }

    public final void k0(boolean z) {
        String str = this.p;
        if (str != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.r;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updateSDKConsentStatus(str, z);
            }
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(24);
            bVar.b = str;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.q;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void l0() {
        LinearLayout linearLayout = this.g;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            } else {
                view = linearLayout2;
            }
            view.requestFocus();
            return;
        }
        TextView textView = this.d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView = null;
        }
        textView.setFocusableInTouchMode(true);
        TextView textView2 = this.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView2 = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(textView2.getText().toString())) {
            return;
        }
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
        } else {
            view = textView3;
        }
        view.requestFocus();
    }

    public final void m0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str)};
        CheckBox checkBox = this.k;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox = null;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, checkBox);
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offToggleLabel");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
            textView2 = null;
        }
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str2));
    }

    public final void o0(boolean z) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.p)) {
            OTLogger.c("TVSDKList", "setSavedStatus: empty sdkId");
            return;
        }
        OTLogger.c("TVSDKList", "setSavedStatus: SDK- " + this.p + ", status- " + z);
        CheckBox checkBox = null;
        if (this.t) {
            CheckBox checkBox2 = this.i;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            } else {
                checkBox = checkBox2;
            }
            checkBox.setChecked(z);
            return;
        }
        if (z) {
            CheckBox checkBox3 = this.j;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                checkBox3 = null;
            }
            checkBox3.setChecked(true);
            CheckBox checkBox4 = this.k;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            } else {
                checkBox = checkBox4;
            }
            checkBox.setChecked(false);
            return;
        }
        CheckBox checkBox5 = this.k;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox5 = null;
        }
        checkBox5.setChecked(true);
        CheckBox checkBox6 = this.j;
        if (checkBox6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
        } else {
            checkBox = checkBox6;
        }
        checkBox.setChecked(false);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("M");
        try {
            TraceMachine.enterMethod(this.u, "M#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "M#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.l = getContext();
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0356  */
    /* JADX WARN: Code duplicated, block: B:173:0x0359  */
    /* JADX WARN: Code duplicated, block: B:178:0x0363  */
    /* JADX WARN: Code duplicated, block: B:185:0x0377  */
    /* JADX WARN: Code duplicated, block: B:193:0x0390  */
    /* JADX WARN: Code duplicated, block: B:196:0x039f  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b3  */
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View view;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        String str;
        String str2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        RelativeLayout relativeLayout;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        try {
            TraceMachine.enterMethod(this.u, "M#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "M#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.l;
        if (context == null) {
            View viewInflate = layoutInflater.inflate(mi0.e.ot_sdk_details_tv_fragment, viewGroup, false);
            TraceMachine.exitMethod();
            return viewInflate;
        }
        int i = mi0.e.ot_sdk_details_tv_fragment;
        View viewInflate2 = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "getOTView(...)");
        View viewFindViewById = viewInflate2.findViewById(mi0.d.sdk_linearLyt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout2 = (RelativeLayout) viewFindViewById;
        this.f = relativeLayout2;
        ArrayList<View> arrayList = this.s;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDetailLyt");
            relativeLayout2 = null;
        }
        arrayList.add(relativeLayout2);
        View viewFindViewById2 = viewInflate2.findViewById(mi0.d.sdk_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById2;
        this.a = textView5;
        ArrayList<View> arrayList2 = this.s;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
            textView5 = null;
        }
        arrayList2.add(textView5);
        View viewFindViewById3 = viewInflate2.findViewById(mi0.d.bg_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View view2 = (NestedScrollView) viewFindViewById3;
        ArrayList<View> arrayList3 = this.s;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view2 = null;
        }
        arrayList3.add(view2);
        View viewFindViewById4 = viewInflate2.findViewById(mi0.d.tv_sdk_always_active);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById4;
        this.e = textView6;
        ArrayList<View> arrayList4 = this.s;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
            textView6 = null;
        }
        arrayList4.add(textView6);
        View viewFindViewById5 = viewInflate2.findViewById(mi0.d.tv_sdk_card_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById5;
        this.g = linearLayout;
        ArrayList<View> arrayList5 = this.s;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        arrayList5.add(linearLayout);
        View viewFindViewById6 = viewInflate2.findViewById(mi0.d.sdk_consent_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById6;
        this.b = textView7;
        ArrayList<View> arrayList6 = this.s;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
            textView7 = null;
        }
        arrayList6.add(textView7);
        View viewFindViewById7 = viewInflate2.findViewById(mi0.d.tv_sdk_consent_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById7;
        this.i = checkBox;
        ArrayList<View> arrayList7 = this.s;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            checkBox = null;
        }
        arrayList7.add(checkBox);
        View viewFindViewById8 = viewInflate2.findViewById(mi0.d.tv_sdk_on_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        CheckBox checkBox2 = (CheckBox) viewFindViewById8;
        this.j = checkBox2;
        ArrayList<View> arrayList8 = this.s;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
            checkBox2 = null;
        }
        arrayList8.add(checkBox2);
        View viewFindViewById9 = viewInflate2.findViewById(mi0.d.tv_sdk_card_off);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById9;
        this.h = linearLayout2;
        ArrayList<View> arrayList9 = this.s;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout2 = null;
        }
        arrayList9.add(linearLayout2);
        View viewFindViewById10 = viewInflate2.findViewById(mi0.d.sdk_off_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        TextView textView8 = (TextView) viewFindViewById10;
        this.c = textView8;
        ArrayList<View> arrayList10 = this.s;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offToggleLabel");
            textView8 = null;
        }
        arrayList10.add(textView8);
        View viewFindViewById11 = viewInflate2.findViewById(mi0.d.sdk_off_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        CheckBox checkBox3 = (CheckBox) viewFindViewById11;
        this.k = checkBox3;
        ArrayList<View> arrayList11 = this.s;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox3 = null;
        }
        arrayList11.add(checkBox3);
        View viewFindViewById12 = viewInflate2.findViewById(mi0.d.sdk_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        TextView textView9 = (TextView) viewFindViewById12;
        this.d = textView9;
        ArrayList<View> arrayList12 = this.s;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView9 = null;
        }
        arrayList12.add(textView9);
        TextView textView10 = this.d;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView10 = null;
        }
        textView10.setOnKeyListener(this);
        LinearLayout linearLayout3 = this.g;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout3 = null;
        }
        linearLayout3.setOnKeyListener(this);
        LinearLayout linearLayout4 = this.h;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout4 = null;
        }
        linearLayout4.setOnKeyListener(this);
        LinearLayout linearLayout5 = this.g;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout5 = null;
        }
        linearLayout5.setOnFocusChangeListener(this);
        LinearLayout linearLayout6 = this.h;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout6 = null;
        }
        linearLayout6.setOnFocusChangeListener(this);
        Context context2 = this.l;
        if (context2 != null && com.onetrust.otpublishers.headless.accessibility.d.m(context2)) {
            for (View view3 : this.s) {
                if (view3 != null) {
                    view3.setNextFocusRightId(mi0.d.tv_btn_sdk_confirm);
                }
            }
            for (View view4 : this.s) {
                if (view4 != null) {
                    view4.setNextFocusLeftId(mi0.d.sdk_list_focus_redirector);
                }
            }
        }
        JSONObject jSONObject = this.m;
        this.p = jSONObject != null ? jSONObject.optString("SdkId") : null;
        q0();
        JSONObject jSONObject2 = this.m;
        if (jSONObject2 == null || !jSONObject2.has("IS_EMPTY_OBJECT")) {
            Context contextRequireContext = requireContext();
            TextView textView11 = this.a;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView11 = null;
            }
            JSONObject jSONObject3 = this.m;
            com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext, textView11, jSONObject3 != null ? jSONObject3.optString("Name") : null);
        } else {
            TextView textView12 = this.a;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView12 = null;
            }
            textView12.setText("");
        }
        JSONObject jSONObject4 = this.m;
        String strOptString = jSONObject4 != null ? jSONObject4.optString(OTUXParamsKeys.OT_UX_DESCRIPTION) : null;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            view = viewInflate2;
            if (!StringsKt.equals(BuildConfig.VERSION_NAME, strOptString, true)) {
                Context contextRequireContext2 = requireContext();
                TextView textView13 = this.d;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                    textView13 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext2, textView13, strOptString);
                LinearLayout linearLayout7 = this.g;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                    linearLayout7 = null;
                }
                if (linearLayout7.getVisibility() == 0) {
                    TextView textView14 = this.d;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                        textView14 = null;
                    }
                    textView14.setNextFocusUpId(mi0.d.tv_sdk_card_consent);
                } else {
                    Context context3 = this.l;
                    if (context3 != null) {
                        Intrinsics.checkNotNullParameter(context3, "context");
                        Intrinsics.checkNotNullParameter(context3, "context");
                        Object systemService = context3.getSystemService("accessibility");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                        if (!accessibilityManager.isEnabled()) {
                            accessibilityManager = null;
                        }
                        if (accessibilityManager == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(context3, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                            TextView textView15 = this.d;
                            if (textView15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                                textView15 = null;
                            }
                            textView15.setNextFocusUpId(mi0.d.sdk_desc_tv);
                        }
                    }
                }
            }
            zVar = v;
            if (zVar != null) {
                str = zVar.a;
            } else {
                str = null;
            }
            if (zVar != null || (cVar = zVar.A) == null) {
                str2 = null;
            } else {
                str2 = cVar.c;
            }
            if (str != null && str.length() != 0) {
                this.o = com.onetrust.otpublishers.headless.UI.Helper.j.l(str);
                relativeLayout = this.f;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDetailLyt");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str));
            }
            if (str2 != null && str2.length() != 0) {
                textView = this.a;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                    textView = null;
                }
                textView.setTextColor(Color.parseColor(str2));
                textView2 = this.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                    textView2 = null;
                }
                textView2.setTextColor(Color.parseColor(str2));
                textView3 = this.e;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                    textView4 = null;
                } else {
                    textView4 = textView3;
                }
                textView4.setTextColor(Color.parseColor(str2));
            }
            j0(str2, this.o);
            m0(str2, this.o);
            TraceMachine.exitMethod();
            return view;
        }
        view = viewInflate2;
        TextView textView16 = this.d;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView16 = null;
        }
        textView16.setVisibility(8);
        Context context4 = this.l;
        if (context4 != null) {
            Intrinsics.checkNotNullParameter(context4, "context");
            Intrinsics.checkNotNullParameter(context4, "context");
            Object systemService2 = context4.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService2;
            if (!accessibilityManager2.isEnabled()) {
                accessibilityManager2 = null;
            }
            if (accessibilityManager2 == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(context4, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                LinearLayout linearLayout8 = this.g;
                if (linearLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                    linearLayout8 = null;
                }
                linearLayout8.setNextFocusUpId(mi0.d.tv_sdk_card_consent);
            }
        }
        LinearLayout linearLayout9 = this.h;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout9 = null;
        }
        if (linearLayout9.getVisibility() == 0) {
            LinearLayout linearLayout10 = this.g;
            if (linearLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                linearLayout10 = null;
            }
            linearLayout10.setNextFocusDownId(mi0.d.tv_sdk_card_off);
            LinearLayout linearLayout11 = this.h;
            if (linearLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCard");
                linearLayout11 = null;
            }
            linearLayout11.setNextFocusDownId(mi0.d.tv_sdk_card_off);
        } else {
            LinearLayout linearLayout12 = this.g;
            if (linearLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                linearLayout12 = null;
            }
            linearLayout12.setNextFocusDownId(mi0.d.tv_sdk_card_consent);
        }
        zVar = v;
        if (zVar != null) {
            str = zVar.a;
        } else {
            str = null;
        }
        if (zVar != null) {
            str2 = null;
        } else {
            str2 = null;
        }
        if (str != null) {
            this.o = com.onetrust.otpublishers.headless.UI.Helper.j.l(str);
            relativeLayout = this.f;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDetailLyt");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str));
        }
        if (str2 != null) {
            textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView = null;
            }
            textView.setTextColor(Color.parseColor(str2));
            textView2 = this.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView2 = null;
            }
            textView2.setTextColor(Color.parseColor(str2));
            textView3 = this.e;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                textView4 = null;
            } else {
                textView4 = textView3;
            }
            textView4.setTextColor(Color.parseColor(str2));
        }
        j0(str2, this.o);
        m0(str2, this.o);
        TraceMachine.exitMethod();
        return view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = v;
        String str = null;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar != null ? zVar.N : null;
        if (view.getId() == mi0.d.tv_sdk_card_consent) {
            if (z) {
                CheckBox checkBox = this.i;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                    checkBox = null;
                }
                checkBox.setImportantForAccessibility(1);
                CheckBox checkBox2 = this.j;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox2 = null;
                }
                checkBox2.setImportantForAccessibility(1);
                j0(hVar != null ? hVar.j : null, hVar != null ? hVar.i : null);
            } else {
                CheckBox checkBox3 = this.i;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                    checkBox3 = null;
                }
                checkBox3.setImportantForAccessibility(2);
                CheckBox checkBox4 = this.j;
                if (checkBox4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox4 = null;
                }
                checkBox4.setImportantForAccessibility(2);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = v;
                j0((zVar2 == null || (cVar2 = zVar2.A) == null) ? null : cVar2.c, this.o);
            }
        }
        if (view.getId() == mi0.d.tv_sdk_card_off) {
            if (z) {
                CheckBox checkBox5 = this.k;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                    checkBox5 = null;
                }
                checkBox5.setImportantForAccessibility(1);
                m0(hVar != null ? hVar.j : null, hVar != null ? hVar.i : null);
                return;
            }
            CheckBox checkBox6 = this.k;
            if (checkBox6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                checkBox6 = null;
            }
            checkBox6.setImportantForAccessibility(2);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = v;
            if (zVar3 != null && (cVar = zVar3.A) != null) {
                str = cVar.c;
            }
            m0(str, this.o);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 1) {
            a1 a1Var = this.n;
            Intrinsics.checkNotNull(a1Var);
            a1Var.a(24);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            a1 a1Var2 = this.n;
            Intrinsics.checkNotNull(a1Var2);
            a1Var2.a(24);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            a1 a1Var3 = this.n;
            Intrinsics.checkNotNull(a1Var3);
            a1Var3.a(22);
            return true;
        }
        CheckBox checkBox = null;
        if (this.t) {
            if (view.getId() == mi0.d.tv_sdk_card_consent && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox2 = this.i;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                    checkBox2 = null;
                }
                boolean z = !checkBox2.isChecked();
                CheckBox checkBox3 = this.i;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                } else {
                    checkBox = checkBox3;
                }
                checkBox.setChecked(z);
                k0(z);
            }
        } else if (view.getId() == mi0.d.tv_sdk_card_consent && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            CheckBox checkBox4 = this.j;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                checkBox4 = null;
            }
            if (!checkBox4.isChecked()) {
                k0(true);
                CheckBox checkBox5 = this.j;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox5 = null;
                }
                checkBox5.setChecked(true);
                CheckBox checkBox6 = this.k;
                if (checkBox6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                } else {
                    checkBox = checkBox6;
                }
                checkBox.setChecked(false);
            }
        } else if (view.getId() == mi0.d.tv_sdk_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            CheckBox checkBox7 = this.k;
            if (checkBox7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                checkBox7 = null;
            }
            if (!checkBox7.isChecked()) {
                k0(false);
                CheckBox checkBox8 = this.j;
                if (checkBox8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox8 = null;
                }
                checkBox8.setChecked(false);
                CheckBox checkBox9 = this.k;
                if (checkBox9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                } else {
                    checkBox = checkBox9;
                }
                checkBox.setChecked(true);
            }
        }
        return false;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        a();
        TextView textView = this.a;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
            textView = null;
        }
        androidx.core.view.r0.o0(textView, true);
        LinearLayout linearLayout = this.g;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        linearLayout.setAccessibilityDelegate(new z(this));
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout2 = null;
        }
        linearLayout2.setAccessibilityDelegate(new a0(this));
        Context context = this.l;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager != null && ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                TextView textView3 = this.e;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                    textView3 = null;
                }
                textView3.setFocusable(true);
                TextView textView4 = this.e;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                    textView4 = null;
                }
                textView4.setFocusableInTouchMode(true);
                TextView textView5 = this.a;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                    textView5 = null;
                }
                textView5.setFocusable(true);
                TextView textView6 = this.a;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                    textView6 = null;
                }
                textView6.setFocusableInTouchMode(true);
                TextView textView7 = this.a;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                    textView7 = null;
                }
                TextView textView8 = this.a;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                    textView8 = null;
                }
                textView7.setNextFocusUpId(textView8.getId());
                TextView textView9 = this.a;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                } else {
                    textView2 = textView9;
                }
                textView2.setOnKeyListener(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a A[PHI: r4
  0x001a: PHI (r4v2 android.view.View) = (r4v1 android.view.View), (r4v4 android.view.View) binds: [B:20:0x0041, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    public final void p0() {
        View view;
        LinearLayout linearLayout = this.g;
        final View view2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            view = this.g;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            } else {
                view2 = view;
            }
        } else {
            TextView textView = this.d;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(textView.getText().toString())) {
                TextView textView2 = this.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                    textView2 = null;
                }
                textView2.setFocusableInTouchMode(true);
                view = this.d;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                } else {
                    view2 = view;
                }
            }
        }
        if (view2 != null) {
            androidx.core.view.r0.v0(view2, 1);
            view2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.b0
                @Override // java.lang.Runnable
                public final void run() {
                    c0.h0(view2);
                }
            }, 1000L);
        }
    }

    public final void q0() {
        Boolean boolValueOf;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        LinearLayout linearLayout = this.h;
        String str2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        JSONObject jSONObject = this.m;
        if (jSONObject == null || !jSONObject.has("IS_EMPTY_OBJECT")) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = v;
            boolean zB = com.onetrust.otpublishers.headless.Internal.b.b(zVar != null ? zVar.b() : null);
            OTLogger.c("TVSDKList", "setToggleVisibility: " + zB);
            String str3 = this.p;
            Integer numValueOf = (str3 == null || (oTPublishersHeadlessSDK = this.r) == null) ? null : Integer.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(str3));
            OTLogger.c("TVSDKList", "setToggleVisibility: status " + numValueOf + ": sdkId " + this.p);
            boolean z = numValueOf != null && numValueOf.intValue() == 1;
            Context context = this.l;
            String strC = (context == null || (str = this.p) == null) ? null : new com.onetrust.otpublishers.headless.Internal.Helper.l(context).c(str);
            Context context2 = this.l;
            if (context2 != null) {
                com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2);
                if (strC == null) {
                    strC = "";
                }
                boolValueOf = Boolean.valueOf(gVar.l(strC));
            } else {
                boolValueOf = null;
            }
            if (zB) {
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    LinearLayout linearLayout3 = this.g;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout3 = null;
                    }
                    linearLayout3.setVisibility(8);
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = v;
                    String str4 = (zVar2 == null || (cVar2 = zVar2.J) == null) ? null : cVar2.e;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                        return;
                    }
                    TextView textView = this.e;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                        textView = null;
                    }
                    textView.setVisibility(0);
                    TextView textView2 = this.e;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                        textView2 = null;
                    }
                    textView2.setText(str4);
                    TextView textView3 = this.e;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                        textView3 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = v;
                    if (zVar3 != null && (cVar = zVar3.A) != null) {
                        str2 = cVar.c;
                    }
                    textView3.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str2));
                    return;
                }
                if (this.t) {
                    CheckBox checkBox = this.j;
                    if (checkBox == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                        checkBox = null;
                    }
                    checkBox.setVisibility(8);
                    LinearLayout linearLayout4 = this.g;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout4 = null;
                    }
                    linearLayout4.setVisibility(0);
                    TextView textView4 = this.b;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
                        textView4 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = w;
                    textView4.setText(b0Var != null ? b0Var.g : null);
                } else {
                    LinearLayout linearLayout5 = this.g;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout5 = null;
                    }
                    linearLayout5.setVisibility(0);
                    LinearLayout linearLayout6 = this.h;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("offCard");
                        linearLayout6 = null;
                    }
                    linearLayout6.setVisibility(0);
                    CheckBox checkBox2 = this.i;
                    if (checkBox2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                        checkBox2 = null;
                    }
                    checkBox2.setVisibility(8);
                    TextView textView5 = this.b;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
                        textView5 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var2 = w;
                    textView5.setText(b0Var2 != null ? b0Var2.h : null);
                    TextView textView6 = this.c;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("offToggleLabel");
                        textView6 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var3 = w;
                    textView6.setText(b0Var3 != null ? b0Var3.i : null);
                }
                o0(z);
            }
        }
    }
}
