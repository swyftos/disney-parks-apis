package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/j4;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/k$a;", "", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVPCGroupDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVPCGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCGroupDetailFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1638:1\n260#2:1639\n1#3:1640\n1855#4,2:1641\n*S KotlinDebug\n*F\n+ 1 OTCMPTVPCGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCGroupDetailFragment\n*L\n186#1:1639\n365#1:1641,2\n*E\n"})
public final class j4 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a, TraceFieldInterface {
    public static final /* synthetic */ int x0 = 0;

    @Nullable
    public LinearLayout A;

    @Nullable
    public LinearLayout B;

    @Nullable
    public LinearLayout C;

    @Nullable
    public LinearLayout D;

    @Nullable
    public LinearLayout E;

    @Nullable
    public LinearLayout F;

    @Nullable
    public LinearLayout G;

    @Nullable
    public Button H;

    @Nullable
    public Button I;

    @Nullable
    public Button J;

    @Nullable
    public LinearLayout K;

    @Nullable
    public ImageView L;

    @Nullable
    public ImageView M;

    @Nullable
    public ImageView N;

    @Nullable
    public ImageView O;

    @Nullable
    public ImageView Q;

    @Nullable
    public TextView R;

    @Nullable
    public CheckBox S;

    @Nullable
    public CheckBox T;

    @Nullable
    public CheckBox V;

    @Nullable
    public CheckBox W;

    @Nullable
    public String X;

    @Nullable
    public ImageView Y;

    @Nullable
    public LinearLayout Z;

    @Nullable
    public TextView c;

    @Nullable
    public TextView d;

    @Nullable
    public TextView e;

    @Nullable
    public TextView f;

    @Nullable
    public TextView g;

    @Nullable
    public RecyclerView h;

    @Nullable
    public TextView h0;

    @Nullable
    public Context i;

    @Nullable
    public TextView j;

    @Nullable
    public OTPublishersHeadlessSDK k;

    @Nullable
    public TextView l;

    @Nullable
    public TextView m;

    @Nullable
    public View m0;

    @Nullable
    public TextView n;

    @Nullable
    public TextView n0;

    @Nullable
    public TextView o;

    @Nullable
    public NestedScrollView o0;

    @Nullable
    public TextView p;

    @Nullable
    public View q;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a q0;

    @Nullable
    public Button r;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.z r0;

    @Nullable
    public Button s;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.y s0;

    @Nullable
    public TextView t;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b t0;

    @Nullable
    public JSONObject u;

    @Nullable
    public LinearLayout v;
    public View v0;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a w;
    public Trace w0;

    @Nullable
    public k2 x;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k y;

    @Nullable
    public View z;

    @NotNull
    public final String a = "TVPCDetail";

    @NotNull
    public final String b = "pcTvDownFocusLockedView";

    @NotNull
    public final ArrayList<View> p0 = new ArrayList<>();
    public boolean u0 = true;

    public static final void B0(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public static final void l0(j4 j4Var, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(j4Var, "this$0");
        JSONObject jSONObject = j4Var.u;
        Intrinsics.checkNotNull(jSONObject);
        String strOptString = jSONObject.optString("groupId");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = j4Var.k;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(strOptString, z);
        }
        Intrinsics.checkNotNull(strOptString);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = strOptString;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = j4Var.w;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        JSONObject jSONObject2 = j4Var.u;
        Intrinsics.checkNotNull(jSONObject2);
        if (jSONObject2.has("children")) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = j4Var.k;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
            JSONObject jSONObject3 = j4Var.u;
            Intrinsics.checkNotNull(jSONObject3);
            j4Var.j0(oTPublishersHeadlessSDK2, jSONObject3, z);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = j4Var.y;
        if (kVar != null) {
            kVar.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    public final void A0() {
        JSONArray jSONArrayOptJSONArray;
        a1 a1Var;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNull(jSONObject);
        if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("firstPartyCookies"))) {
            JSONObject jSONObject2 = this.u;
            Intrinsics.checkNotNull(jSONObject2);
            arrayList.add(jSONObject2.optString("groupId"));
        }
        JSONObject jSONObject3 = this.u;
        if ((jSONObject3 != null ? jSONObject3.optJSONArray("children") : null) != null) {
            JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("children");
            Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
            if (jSONArrayOptJSONArray2.length() > 0) {
                jSONArrayOptJSONArray = jSONObject3.optJSONArray("children");
            } else {
                jSONArrayOptJSONArray = null;
            }
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (!jSONObjectOptJSONObject.optBoolean("isIabPurpose") && jSONObjectOptJSONObject.optBoolean("showSDKListLink")) {
                    arrayList.add(jSONObjectOptJSONObject.optString("groupId"));
                }
            }
        }
        k2 k2Var = this.x;
        if (k2Var != null) {
            Intrinsics.checkNotNullParameter(arrayList, "purposeMap");
            t tVar = k2Var.c;
            if (tVar != null) {
                tVar.i = 6;
                tVar.s0(1);
                if (tVar.h != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(25), tVar.f);
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = tVar.e;
                if (oTPublishersHeadlessSDK != null) {
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar = tVar.f;
                    Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
                    Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                    a1Var = new a1();
                    Bundle bundle = new Bundle();
                    bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                    a1Var.setArguments(bundle);
                    a1Var.b = tVar;
                    a1Var.g = arrayList;
                    a1Var.u = oTPublishersHeadlessSDK;
                    a1Var.v = aVar;
                } else {
                    a1Var = null;
                }
                androidx.fragment.app.r rVar = tVar.d;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = rVar != null ? com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(rVar) : null;
                a1.H = aVarA != null ? aVarA.k : null;
                if (a1Var != null) {
                    a1Var.show(tVar.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                }
            }
        }
    }

    public final void C0(boolean z) {
        Context context;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        JSONObject jSONObject = this.u;
        String strOptString = jSONObject != null ? jSONObject.optString("groupId") : null;
        if (strOptString != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.updatePurposeConsent(strOptString, z);
            }
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.b = strOptString;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.w;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            JSONObject jSONObject2 = this.u;
            if ((jSONObject2 == null || !jSONObject2.optBoolean("isIabPurpose")) && (context = this.i) != null && (oTPublishersHeadlessSDK = this.k) != null) {
                new com.onetrust.otpublishers.headless.Internal.Helper.l(context).d(oTPublishersHeadlessSDK, strOptString, z);
            }
            JSONObject jSONObject3 = this.u;
            Intrinsics.checkNotNull(jSONObject3);
            if (jSONObject3.has("children")) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK3);
                JSONObject jSONObject4 = this.u;
                Intrinsics.checkNotNull(jSONObject4);
                t0(oTPublishersHeadlessSDK3, jSONObject4, z);
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = this.y;
            if (kVar != null) {
                kVar.notifyDataSetChanged();
            }
        }
    }

    public final void D0() {
        t tVar;
        HashMap map = new HashMap();
        JSONObject jSONObject = this.u;
        JSONArray jSONArrayOptJSONArray = null;
        if (!Intrinsics.areEqual(jSONObject != null ? jSONObject.optString("type") : null, "IAB2_STACK")) {
            JSONObject jSONObject2 = this.u;
            if (!Intrinsics.areEqual(jSONObject2 != null ? jSONObject2.optString("type") : null, "IAB2V2_STACK")) {
                JSONObject jSONObject3 = this.u;
                Intrinsics.checkNotNull(jSONObject3);
                String strOptString = jSONObject3.optString("groupId");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                JSONObject jSONObject4 = this.u;
                Intrinsics.checkNotNull(jSONObject4);
                String strOptString2 = jSONObject4.optString("type");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                map.put(strOptString, strOptString2);
            }
        }
        JSONObject jSONObject5 = this.u;
        if ((jSONObject5 != null ? jSONObject5.optJSONArray("children") : null) != null) {
            JSONArray jSONArrayOptJSONArray2 = jSONObject5.optJSONArray("children");
            Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
            if (jSONArrayOptJSONArray2.length() > 0) {
                jSONArrayOptJSONArray = jSONObject5.optJSONArray("children");
            }
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject.optBoolean("isIabPurpose")) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("groupId");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = jSONObjectOptJSONObject.optString("type");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    map.put(strOptString3, strOptString4);
                }
            }
        }
        k2 k2Var = this.x;
        if (k2Var == null || (tVar = k2Var.c) == null) {
            return;
        }
        tVar.i = 4;
        tVar.s0(1);
        tVar.p0(map, true, false);
    }

    public final void E0() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Button button;
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNull(jSONObject);
        if (jSONObject.optBoolean("IS_PARTNERS_LINK")) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext, "context");
            Intrinsics.checkNotNullParameter(contextRequireContext, "context");
            Object systemService = contextRequireContext.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) && (button = this.r) != null) {
                button.setNextFocusUpId(button.getId());
            }
            Button button2 = this.r;
            if (button2 != null) {
                button2.requestFocus();
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.A;
        Intrinsics.checkNotNull(linearLayout3);
        if (linearLayout3.getVisibility() == 0) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
            Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
            Object systemService2 = contextRequireContext2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService2;
            if (((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext2, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) && (linearLayout2 = this.A) != null) {
                linearLayout2.setNextFocusUpId(linearLayout2.getId());
            }
            LinearLayout linearLayout4 = this.A;
            if (linearLayout4 != null) {
                linearLayout4.requestFocus();
                return;
            }
            return;
        }
        LinearLayout linearLayout5 = this.B;
        Intrinsics.checkNotNull(linearLayout5);
        if (linearLayout5.getVisibility() == 0) {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext3, "context");
            Intrinsics.checkNotNullParameter(contextRequireContext3, "context");
            Object systemService3 = contextRequireContext3.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager3 = (AccessibilityManager) systemService3;
            if (((accessibilityManager3.isEnabled() ? accessibilityManager3 : null) == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext3, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) && (linearLayout = this.B) != null) {
                linearLayout.setNextFocusUpId(linearLayout.getId());
            }
            LinearLayout linearLayout6 = this.B;
            if (linearLayout6 != null) {
                linearLayout6.requestFocus();
                return;
            }
            return;
        }
        TextView textView = this.d;
        Intrinsics.checkNotNull(textView);
        if (textView.getVisibility() == 0) {
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
            Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
            Object systemService4 = contextRequireContext4.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager4 = (AccessibilityManager) systemService4;
            if ((accessibilityManager4.isEnabled() ? accessibilityManager4 : null) == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext4, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                TextView textView2 = this.c;
                if (textView2 != null) {
                    textView2.setNextFocusUpId(mi0.d.tv_category_title);
                }
                TextView textView3 = this.c;
                if (textView3 != null) {
                    textView3.setFocusableInTouchMode(true);
                }
                TextView textView4 = this.d;
                if (textView4 != null) {
                    textView4.setNextFocusUpId(mi0.d.tv_category_title);
                }
            }
            TextView textView5 = this.d;
            Intrinsics.checkNotNull(textView5);
            textView5.requestFocus();
        }
    }

    public final void F0() {
        final View view;
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNull(jSONObject);
        if (jSONObject.optBoolean("IS_PARTNERS_LINK")) {
            view = this.r;
        } else {
            LinearLayout linearLayout = this.A;
            Intrinsics.checkNotNull(linearLayout);
            if (linearLayout.getVisibility() == 0) {
                view = this.A;
            } else {
                LinearLayout linearLayout2 = this.B;
                Intrinsics.checkNotNull(linearLayout2);
                if (linearLayout2.getVisibility() == 0) {
                    view = this.B;
                } else {
                    TextView textView = this.d;
                    Intrinsics.checkNotNull(textView);
                    view = textView.getVisibility() == 0 ? this.d : null;
                }
            }
        }
        if (view != null) {
            androidx.core.view.r0.v0(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.i4
                @Override // java.lang.Runnable
                public final void run() {
                    j4.B0(view);
                }
            }, 1000L);
        }
    }

    public final boolean G0() {
        if (!this.u0) {
            CheckBox checkBox = this.V;
            Intrinsics.checkNotNull(checkBox);
            if (checkBox.isChecked()) {
                return false;
            }
            C0(true);
            CheckBox checkBox2 = this.V;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.W;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
            return true;
        }
        CheckBox checkBox4 = this.S;
        Intrinsics.checkNotNull(checkBox4);
        boolean z = !checkBox4.isChecked();
        CheckBox checkBox5 = this.S;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setChecked(z);
        OTLogger.c(this.a, "updateStatusForConsentCheckBox: " + z);
        C0(z);
        return z;
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a
    public final void a(int i) {
        k2 k2Var = this.x;
        if (k2Var != null) {
            k2Var.z0(22);
        }
    }

    public final void h0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        textView.setText(cVar.e);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.r0;
        if (zVar == null || (cVar2 = zVar.A) == null || (str2 = cVar2.c) == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.r0;
            str = (zVar2 == null || (cVar3 = zVar2.A) == null) ? null : cVar3.c;
            Intrinsics.checkNotNull(str);
        }
        textView.setTextColor(Color.parseColor(str));
        textView.setVisibility(8);
        if (cVar.f == 0) {
            textView.setVisibility(0);
        }
    }

    public final void j0(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        try {
            int length = jSONObject.getJSONArray("children").length();
            for (int i = 0; i < length; i++) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("children").getJSONObject(i).optString("groupId"), z);
            }
        } catch (Exception e) {
            OTLogger.g(this.a, "error while updating subgroup LI status on TV, err : " + e.getMessage());
        }
    }

    public final void k0(com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar) {
        String strE;
        String strL;
        int i;
        boolean z;
        TextView textView;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD2;
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNullParameter(bVar, "purposeData");
        if (bVar.e && jSONObject != null) {
            jSONObject.optJSONArray("children");
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.r0;
        strReplace$default = null;
        String strReplace$default = null;
        String strE2 = (zVar == null || (cVarD2 = zVar.d()) == null) ? null : cVarD2.e();
        if (strE2 == null || strE2.length() == 0) {
            strE = "#E8E8E8";
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.r0;
            strE = (zVar2 == null || (cVarD = zVar2.d()) == null) ? null : cVarD.e();
        }
        JSONObject jSONObject2 = this.u;
        if (jSONObject2 != null && jSONObject2.optBoolean("IS_PARTNERS_LINK")) {
            LinearLayout linearLayout = this.A;
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.B;
            Intrinsics.checkNotNull(linearLayout2);
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.F;
            Intrinsics.checkNotNull(linearLayout3);
            linearLayout3.setVisibility(8);
            LinearLayout linearLayout4 = this.G;
            Intrinsics.checkNotNull(linearLayout4);
            linearLayout4.setVisibility(0);
            Button button = this.r;
            Intrinsics.checkNotNull(button);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.r0;
            button.setText(zVar3 != null ? zVar3.B() : null);
            TextView textView2 = this.n0;
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(8);
            LinearLayout linearLayout5 = this.Z;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.t;
            Intrinsics.checkNotNull(textView4);
            textView4.setTextColor(Color.parseColor(strE));
            ImageView imageView = this.L;
            Intrinsics.checkNotNull(imageView);
            imageView.getDrawable().setTint(Color.parseColor(strE));
            ImageView imageView2 = this.M;
            Intrinsics.checkNotNull(imageView2);
            imageView2.getDrawable().setTint(Color.parseColor(strE));
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.r0;
            String strZ = zVar4 != null ? zVar4.z() : null;
            if (strZ == null || strZ.length() == 0) {
                LinearLayout linearLayout6 = this.K;
                Intrinsics.checkNotNull(linearLayout6);
                linearLayout6.setVisibility(8);
                Button button2 = this.s;
                Intrinsics.checkNotNull(button2);
                button2.setVisibility(8);
            } else {
                Button button3 = this.s;
                Intrinsics.checkNotNull(button3);
                button3.setVisibility(0);
                Button button4 = this.s;
                Intrinsics.checkNotNull(button4);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = this.r0;
                button4.setText(zVar5 != null ? zVar5.z() : null);
                LinearLayout linearLayout7 = this.K;
                Intrinsics.checkNotNull(linearLayout7);
                linearLayout7.setVisibility(0);
            }
            LinearLayout linearLayout8 = this.D;
            Intrinsics.checkNotNull(linearLayout8);
            linearLayout8.setVisibility(8);
            LinearLayout linearLayout9 = this.E;
            Intrinsics.checkNotNull(linearLayout9);
            linearLayout9.setVisibility(8);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6 = this.r0;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS = zVar6 != null ? zVar6.s() : null;
            Intrinsics.checkNotNull(hVarS);
            Button button5 = this.r;
            Intrinsics.checkNotNull(button5);
            com.onetrust.otpublishers.headless.UI.Helper.j.m(hVarS, button5);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7 = this.r0;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS2 = zVar7 != null ? zVar7.s() : null;
            Intrinsics.checkNotNull(hVarS2);
            Button button6 = this.s;
            Intrinsics.checkNotNull(button6);
            com.onetrust.otpublishers.headless.UI.Helper.j.m(hVarS2, button6);
            TextView textView5 = this.t;
            CharSequence text = textView5 != null ? textView5.getText() : null;
            if ((text == null || text.length() == 0) && (textView = this.t) != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        JSONObject jSONObject3 = this.u;
        Intrinsics.checkNotNull(jSONObject3);
        if (!jSONObject3.optBoolean("isAlertNotice")) {
            LinearLayout linearLayout10 = this.F;
            Intrinsics.checkNotNull(linearLayout10);
            linearLayout10.setVisibility(8);
            JSONObject jSONObject4 = this.u;
            int i2 = (jSONObject4 == null || jSONObject4.optInt("consentToggleStatus") != -1) ? 0 : 8;
            if (!this.u0 && !bVar.f()) {
                LinearLayout linearLayout11 = this.A;
                Intrinsics.checkNotNull(linearLayout11);
                linearLayout11.setVisibility(i2);
                LinearLayout linearLayout12 = this.B;
                Intrinsics.checkNotNull(linearLayout12);
                linearLayout12.setVisibility(i2);
            }
            if (bVar.f() || bVar.a()) {
                LinearLayout linearLayout13 = this.A;
                Intrinsics.checkNotNull(linearLayout13);
                linearLayout13.setVisibility(0);
            }
            if (bVar.f) {
                if (bVar.d) {
                    LinearLayout linearLayout14 = this.A;
                    Intrinsics.checkNotNull(linearLayout14);
                    linearLayout14.setVisibility(0);
                }
                if (bVar.c) {
                    LinearLayout linearLayout15 = this.B;
                    Intrinsics.checkNotNull(linearLayout15);
                    linearLayout15.setVisibility(0);
                }
            }
            LinearLayout linearLayout16 = this.E;
            Intrinsics.checkNotNull(linearLayout16);
            JSONObject jSONObject5 = this.u;
            Intrinsics.checkNotNull(jSONObject5);
            Intrinsics.checkNotNullParameter(jSONObject5, "groupDetails");
            Intrinsics.checkNotNullParameter(bVar, "purposeData");
            if (bVar.i && (z = bVar.m)) {
                if (!z) {
                    if (bVar.e) {
                        JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray("children");
                        Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                        int length = jSONArrayOptJSONArray.length();
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray.optJSONObject(i3).optJSONArray("firstPartyCookies"))) {
                                    i3++;
                                }
                            }
                        }
                    }
                    i = 8;
                }
                i = 0;
            } else {
                i = 8;
            }
            linearLayout16.setVisibility(i);
            Button button7 = this.J;
            Intrinsics.checkNotNull(button7);
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.s0;
            Intrinsics.checkNotNull(yVar);
            button7.setText(yVar.k().b().c());
            TextView textView6 = this.n0;
            Intrinsics.checkNotNull(textView6);
            textView6.setVisibility(8);
            JSONObject jSONObject6 = this.u;
            Intrinsics.checkNotNull(jSONObject6);
            if (jSONObject6.optBoolean("isIabPurpose")) {
                TextView textView7 = this.n0;
                Intrinsics.checkNotNull(textView7);
                textView7.setVisibility(0);
            }
            ImageView imageView3 = this.N;
            Intrinsics.checkNotNull(imageView3);
            imageView3.getDrawable().setTint(Color.parseColor(strE));
            ImageView imageView4 = this.Q;
            Intrinsics.checkNotNull(imageView4);
            imageView4.getDrawable().setTint(Color.parseColor(strE));
            ImageView imageView5 = this.O;
            Intrinsics.checkNotNull(imageView5);
            imageView5.getDrawable().setTint(Color.parseColor(strE));
            return;
        }
        LinearLayout linearLayout17 = this.A;
        Intrinsics.checkNotNull(linearLayout17);
        linearLayout17.setVisibility(8);
        LinearLayout linearLayout18 = this.B;
        Intrinsics.checkNotNull(linearLayout18);
        linearLayout18.setVisibility(8);
        TextView textView8 = this.n0;
        Intrinsics.checkNotNull(textView8);
        textView8.setVisibility(8);
        LinearLayout linearLayout19 = this.E;
        Intrinsics.checkNotNull(linearLayout19);
        linearLayout19.setVisibility(8);
        if (strE == null || strE.length() <= 0) {
            strE = "#696969";
        } else {
            Intrinsics.checkNotNull(strE);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar8 = this.r0;
        Intrinsics.checkNotNull(zVar8);
        if (com.onetrust.otpublishers.headless.Internal.b.a(zVar8.v())) {
            TextView textView9 = this.l;
            Intrinsics.checkNotNull(textView9);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar9 = this.r0;
            Intrinsics.checkNotNull(zVar9);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarX = zVar9.x();
            Intrinsics.checkNotNullExpressionValue(cVarX, "getDsIdTitleTextProperty(...)");
            h0(textView9, cVarX);
            TextView textView10 = this.m;
            Intrinsics.checkNotNull(textView10);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar10 = this.r0;
            Intrinsics.checkNotNull(zVar10);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarW = zVar10.w();
            Intrinsics.checkNotNullExpressionValue(cVarW, "getDsIdTextProperty(...)");
            h0(textView10, cVarW);
            TextView textView11 = this.n;
            Intrinsics.checkNotNull(textView11);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar11 = this.r0;
            Intrinsics.checkNotNull(zVar11);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarG = zVar11.g();
            Intrinsics.checkNotNullExpressionValue(cVarG, "getTimeStampTitleTextProperty(...)");
            h0(textView11, cVarG);
            TextView textView12 = this.o;
            Intrinsics.checkNotNull(textView12);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar12 = this.r0;
            Intrinsics.checkNotNull(zVar12);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarF = zVar12.f();
            Intrinsics.checkNotNullExpressionValue(cVarF, "getTimeStampTextProperty(...)");
            h0(textView12, cVarF);
            TextView textView13 = this.p;
            Intrinsics.checkNotNull(textView13);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar13 = this.r0;
            Intrinsics.checkNotNull(zVar13);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarU = zVar13.u();
            Intrinsics.checkNotNullExpressionValue(cVarU, "getDsIdDescriptionTextProperty(...)");
            h0(textView13, cVarU);
            View view = this.q;
            Intrinsics.checkNotNull(view);
            view.setBackgroundColor(Color.parseColor(strE));
        } else {
            LinearLayout linearLayout20 = this.F;
            Intrinsics.checkNotNull(linearLayout20);
            linearLayout20.setVisibility(8);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar14 = this.r0;
        Intrinsics.checkNotNull(zVar14);
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarI = zVar14.I();
        Intrinsics.checkNotNullExpressionValue(qVarI, "getPolicyLinkProperty(...)");
        String strD = qVarI.d();
        String strC = qVarI.b().c();
        if (!com.onetrust.otpublishers.headless.Internal.b.b(qVarI.c()) || com.onetrust.otpublishers.headless.Internal.d.v(strD) || !com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
            LinearLayout linearLayout21 = this.Z;
            Intrinsics.checkNotNull(linearLayout21);
            linearLayout21.setVisibility(8);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar15 = this.r0;
            Intrinsics.checkNotNull(zVar15);
            if (zVar15.L.g() == 0) {
                TextView textView14 = this.d;
                Intrinsics.checkNotNull(textView14);
                textView14.setNextFocusDownId(mi0.d.tv_btn_accept_pc);
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar16 = this.r0;
                Intrinsics.checkNotNull(zVar16);
                if (zVar16.M.g() == 0) {
                    TextView textView15 = this.d;
                    Intrinsics.checkNotNull(textView15);
                    textView15.setNextFocusDownId(mi0.d.tv_btn_reject_pc);
                } else {
                    TextView textView16 = this.d;
                    Intrinsics.checkNotNull(textView16);
                    textView16.setNextFocusDownId(mi0.d.tv_btn_confirm);
                }
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext, "context");
            Intrinsics.checkNotNullParameter(contextRequireContext, "context");
            Object systemService = contextRequireContext.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if ((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4) {
                return;
            }
            StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
            return;
        }
        LinearLayout linearLayout22 = this.Z;
        Intrinsics.checkNotNull(linearLayout22);
        linearLayout22.setVisibility(0);
        try {
            Intrinsics.checkNotNull(strD);
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.s0;
            OTQRCodeUtils.b(strD, rVarRequireActivity, yVar2 != null ? yVar2.d() : null, strE, this.Y);
            TextView textView17 = this.h0;
            Intrinsics.checkNotNull(textView17);
            textView17.setText(strC);
            TextView textView18 = this.h0;
            Intrinsics.checkNotNull(textView18);
            textView18.setTextColor(Color.parseColor(strE));
            View view2 = this.m0;
            Intrinsics.checkNotNull(view2);
            view2.setBackgroundColor(Color.parseColor(strE));
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar17 = this.r0;
            if (zVar17 != null && (strL = zVar17.L()) != null) {
                TextView textView19 = this.h0;
                strReplace$default = StringsKt.replace$default(strL, "<X>", String.valueOf(textView19 != null ? textView19.getText() : null), false, 4, (Object) null);
            }
            LinearLayout linearLayout23 = this.Z;
            Intrinsics.checkNotNull(linearLayout23);
            linearLayout23.setContentDescription(strReplace$default);
        } catch (Exception e) {
            OTLogger.g(this.a, "Exception while rendering QR code," + e);
        }
    }

    public final void m0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.S;
        Intrinsics.checkNotNull(checkBox);
        androidx.core.widget.c.d(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.V;
        Intrinsics.checkNotNull(checkBox2);
        androidx.core.widget.c.d(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.R;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(Color.parseColor(str));
        TextView textView2 = this.f;
        Intrinsics.checkNotNull(textView2);
        textView2.setTextColor(Color.parseColor(str));
        LinearLayout linearLayout = this.A;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundColor(Color.parseColor(str2));
        TextView textView3 = this.f;
        Intrinsics.checkNotNull(textView3);
        com.onetrust.otpublishers.headless.UI.Helper.j.d(textView3, str);
    }

    public final void o0(String str, boolean z) {
        boolean z2 = false;
        if (z) {
            try {
                if (q0(true)) {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.k;
                    Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, true);
                }
            } catch (JSONException e) {
                OTLogger.g(this.a, "error while updating parent LI status on TV, err: " + e.getMessage());
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.updatePurposeLegitInterest(str, false);
            }
        }
        CheckBox checkBox = this.T;
        if (checkBox != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
            if (oTPublishersHeadlessSDK3 != null && oTPublishersHeadlessSDK3.getPurposeLegitInterestLocal(str) == 1) {
                z2 = true;
            }
            checkBox.setChecked(z2);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("z");
        try {
            TraceMachine.enterMethod(this.w0, "z#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "z#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.i = getContext();
        TraceMachine.exitMethod();
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        TextView textView;
        try {
            TraceMachine.enterMethod(this.w0, "z#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "z#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context contextRequireContext = requireContext();
        int i = mi0.e.ot_pc_groupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(contextRequireContext) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(contextRequireContext, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        s0(viewInflate);
        x0();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.q0;
        if (aVar != null && (zVar = aVar.k) != null && (iVar = zVar.O) != null && iVar.f == 8 && !iVar.g && iVar.h.c == 8 && (textView = this.c) != null) {
            textView.setNextFocusUpId(mi0.d.tv_category_title);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.r0;
        if (zVar == null || (cVar = zVar.A) == null || (str2 = cVar.c) == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.r0;
            str = (zVar2 == null || (cVar2 = zVar2.A) == null) ? null : cVar2.c;
            Intrinsics.checkNotNull(str);
        }
        if (view.getId() == mi0.d.tv_sg_card_on) {
            if (z) {
                CheckBox checkBox = this.V;
                if (checkBox != null) {
                    checkBox.setImportantForAccessibility(1);
                }
                CheckBox checkBox2 = this.S;
                if (checkBox2 != null) {
                    checkBox2.setImportantForAccessibility(1);
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.r0;
                String str3 = (zVar3 == null || (hVar4 = zVar3.N) == null) ? null : hVar4.j;
                Intrinsics.checkNotNull(str3);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.r0;
                String str4 = (zVar4 == null || (hVar3 = zVar4.N) == null) ? null : hVar3.i;
                Intrinsics.checkNotNull(str4);
                m0(str3, str4);
            } else {
                CheckBox checkBox3 = this.V;
                if (checkBox3 != null) {
                    checkBox3.setImportantForAccessibility(2);
                }
                CheckBox checkBox4 = this.S;
                if (checkBox4 != null) {
                    checkBox4.setImportantForAccessibility(2);
                }
                m0(str, this.X);
            }
        }
        if (view.getId() == mi0.d.tv_sg_card_off) {
            if (z) {
                CheckBox checkBox5 = this.W;
                if (checkBox5 != null) {
                    checkBox5.setImportantForAccessibility(1);
                }
                CheckBox checkBox6 = this.T;
                if (checkBox6 != null) {
                    checkBox6.setImportantForAccessibility(1);
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = this.r0;
                String str5 = (zVar5 == null || (hVar2 = zVar5.N) == null) ? null : hVar2.j;
                Intrinsics.checkNotNull(str5);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6 = this.r0;
                String str6 = (zVar6 == null || (hVar = zVar6.N) == null) ? null : hVar.i;
                Intrinsics.checkNotNull(str6);
                u0(str5, str6);
            } else {
                CheckBox checkBox7 = this.W;
                if (checkBox7 != null) {
                    checkBox7.setImportantForAccessibility(2);
                }
                CheckBox checkBox8 = this.T;
                if (checkBox8 != null) {
                    checkBox8.setImportantForAccessibility(2);
                }
                u0(str, this.X);
            }
        }
        if (view.getId() == mi0.d.list_of_partners_tv) {
            Button button = this.H;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7 = this.r0;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, zVar7 != null ? zVar7.N : null);
        }
        if (view.getId() == mi0.d.list_of_policy_link_tv) {
            Button button2 = this.I;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar8 = this.r0;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button2, zVar8 != null ? zVar8.N : null);
        }
        if (view.getId() == mi0.d.list_of_sdks_tv) {
            Button button3 = this.J;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar9 = this.r0;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button3, zVar9 != null ? zVar9.N : null);
        }
        if (view.getId() == mi0.d.tv_btn_google_vendor) {
            Button button4 = this.s;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar10 = this.r0;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar5 = zVar10 != null ? zVar10.N : null;
            Intrinsics.checkNotNull(hVar5);
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button4, hVar5);
        }
        if (view.getId() == mi0.d.tv_btn_iab_vendor) {
            Button button5 = this.r;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar11 = this.r0;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar6 = zVar11 != null ? zVar11.N : null;
            Intrinsics.checkNotNull(hVar6);
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button5, hVar6);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        k2 k2Var;
        k2 k2Var2;
        k2 k2Var3;
        k2 k2Var4;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            k2 k2Var5 = this.x;
            if (k2Var5 != null) {
                k2Var5.z0(22);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            k2 k2Var6 = this.x;
            if (k2Var6 != null) {
                k2Var6.z0(24);
            }
            return true;
        }
        if (this.u0) {
            if (view.getId() == mi0.d.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.S;
                Intrinsics.checkNotNull(checkBox);
                boolean z = !checkBox.isChecked();
                CheckBox checkBox2 = this.S;
                if (checkBox2 != null) {
                    checkBox2.setChecked(z);
                }
                C0(z);
                TextView textView = this.f;
                Intrinsics.checkNotNull(textView);
                androidx.core.view.r0.n0(textView, new d4(z));
            } else if (view.getId() == mi0.d.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox3 = this.T;
                if (checkBox3 != null) {
                    Intrinsics.checkNotNull(checkBox3);
                    checkBox3.setChecked(!checkBox3.isChecked());
                }
                TextView textView2 = this.g;
                Intrinsics.checkNotNull(textView2);
                androidx.core.view.r0.n0(textView2, new e4(this));
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.sendAccessibilityEvent(2048);
            }
        } else {
            if (view.getId() == mi0.d.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox4 = this.V;
                Intrinsics.checkNotNull(checkBox4);
                if (!checkBox4.isChecked()) {
                    C0(true);
                    CheckBox checkBox5 = this.V;
                    if (checkBox5 != null) {
                        checkBox5.setChecked(true);
                    }
                    CheckBox checkBox6 = this.W;
                    if (checkBox6 != null) {
                        checkBox6.setChecked(false);
                    }
                }
            } else if (view.getId() == mi0.d.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox7 = this.W;
                Intrinsics.checkNotNull(checkBox7);
                if (!checkBox7.isChecked()) {
                    C0(false);
                    CheckBox checkBox8 = this.V;
                    if (checkBox8 != null) {
                        checkBox8.setChecked(false);
                    }
                    CheckBox checkBox9 = this.W;
                    if (checkBox9 != null) {
                        checkBox9.setChecked(true);
                    }
                }
            }
            TextView textView4 = this.f;
            Intrinsics.checkNotNull(textView4);
            androidx.core.view.r0.n0(textView4, new f4(this));
            TextView textView5 = this.g;
            Intrinsics.checkNotNull(textView5);
            androidx.core.view.r0.n0(textView5, new g4(this));
            TextView textView6 = this.f;
            Intrinsics.checkNotNull(textView6);
            textView6.sendAccessibilityEvent(2048);
        }
        if (view.getId() == mi0.d.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            D0();
        }
        if (view.getId() == mi0.d.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Fragment fragmentP0 = childFragmentManager.p0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentP0 == null || !fragmentP0.isAdded()) {
                y2 y2Var = new y2();
                y2Var.g = this.q0;
                JSONObject jSONObject = this.u;
                if (jSONObject != null) {
                    Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                    boolean z2 = y2Var.f != null;
                    y2Var.f = jSONObject;
                    if (z2) {
                        y2Var.m0();
                    }
                }
                y2Var.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            }
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            k2 k2Var7 = this.x;
            if (k2Var7 != null) {
                k2Var7.z0(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            k2 k2Var8 = this.x;
            if (k2Var8 != null) {
                k2Var8.z0(24);
            }
            return true;
        }
        if (view.getId() == mi0.d.ot_iab_legal_desc_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24 && (k2Var4 = this.x) != null) {
            k2Var4.z0(24);
        }
        if (view.getId() == mi0.d.tv_category_desc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            k2 k2Var9 = this.x;
            if (k2Var9 != null) {
                k2Var9.z0(24);
            }
            return true;
        }
        if (view.getId() == mi0.d.tv_category_title && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24 && (k2Var3 = this.x) != null) {
            k2Var3.z0(24);
        }
        if (view.getId() == mi0.d.tv_btn_google_vendor && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (k2Var2 = this.x) != null) {
            k2Var2.z0(18);
        }
        if (view.getId() == mi0.d.tv_btn_iab_vendor && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (k2Var = this.x) != null) {
            k2Var.z0(17);
        }
        if (view.getId() == mi0.d.list_of_sdks_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            A0();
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
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        r0();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Object systemService = contextRequireContext.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            androidx.core.view.r0.o0(textView2, true);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            androidx.core.view.r0.o0(textView3, true);
        }
        TextView textView4 = this.l;
        if (textView4 != null) {
            androidx.core.view.r0.o0(textView4, true);
        }
        TextView textView5 = this.n;
        if (textView5 != null) {
            androidx.core.view.r0.o0(textView5, true);
        }
        TextView textView6 = this.f;
        if (textView6 != null) {
            androidx.core.view.r0.n0(textView6, new i3(this));
        }
        Button button = this.I;
        if (button != null) {
            button.setAccessibilityDelegate(new k3(this));
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && (textView = this.g) != null) {
            androidx.core.view.r0.n0(textView, new a4(this));
        }
        Button button2 = this.H;
        if (button2 != null) {
            button2.setAccessibilityDelegate(new b4(this));
        }
        Button button3 = this.J;
        if (button3 != null) {
            button3.setAccessibilityDelegate(new c4(this));
        }
        Button button4 = this.r;
        if (button4 != null) {
            button4.setAccessibilityDelegate(new a3(this));
        }
        Button button5 = this.s;
        if (button5 != null) {
            button5.setAccessibilityDelegate(new c3(this));
        }
        LinearLayout linearLayout2 = this.A;
        if (linearLayout2 != null) {
            linearLayout2.setAccessibilityDelegate(new e3(this));
        }
        LinearLayout linearLayout3 = this.B;
        if (linearLayout3 != null) {
            linearLayout3.setAccessibilityDelegate(new g3(this));
        }
        Context context = this.i;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService2 = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService2;
            if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null && ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4) {
                StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
            }
            for (TextView textView7 : CollectionsKt.listOf(new TextView[]{this.l, this.m, this.n, this.o, this.p, this.R, this.j, this.c, this.t})) {
                if (textView7 != null) {
                    textView7.setFocusableInTouchMode(true);
                    textView7.setFocusable(true);
                }
            }
            TextView textView8 = this.R;
            if (textView8 != null) {
                textView8.setImportantForAccessibility(1);
            }
            TextView textView9 = this.c;
            if (textView9 == null) {
                return;
            }
            textView9.setNextFocusUpId(textView9.getId());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    public final boolean p0(View view) {
        TextView textView;
        View view2;
        TextView textView2;
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        View view3 = null;
        if (com.onetrust.otpublishers.headless.accessibility.d.a(context) != null) {
            Context context2 = this.i;
            Intrinsics.checkNotNull(context2);
            if (!com.onetrust.otpublishers.headless.accessibility.d.k(context2)) {
                Context context3 = this.i;
                Intrinsics.checkNotNull(context3);
                if (!com.onetrust.otpublishers.headless.accessibility.d.n(context3)) {
                    View view4 = this.v0;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                    } else {
                        view3 = view4;
                    }
                    view3.setVisibility(8);
                    TextView textView3 = this.d;
                    if (textView3 != null) {
                        textView3.setNextFocusDownId(mi0.d.tv_category_desc);
                    }
                }
            } else if (view instanceof TextView) {
                textView = (TextView) view;
                if (textView.getId() != mi0.d.tv_category_desc || textView.getId() == mi0.d.ot_iab_legal_desc_tv) {
                    OTLogger.c(this.b, this.a + "Skipping focus lock because content is scrollable");
                    view2 = this.v0;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                    } else {
                        view3 = view2;
                    }
                    view3.setVisibility(0);
                    textView2 = this.d;
                    if (textView2 != null) {
                        textView2.setNextFocusDownId(mi0.d.pc_groupdetail_bottom_spacer);
                    }
                    return true;
                }
            }
        } else if (view instanceof TextView) {
            textView = (TextView) view;
            if (textView.getId() != mi0.d.tv_category_desc) {
            }
            OTLogger.c(this.b, this.a + "Skipping focus lock because content is scrollable");
            view2 = this.v0;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
            } else {
                view3 = view2;
            }
            view3.setVisibility(0);
            textView2 = this.d;
            if (textView2 != null) {
                textView2.setNextFocusDownId(mi0.d.pc_groupdetail_bottom_spacer);
            }
            return true;
        }
        return (view instanceof RecyclerView) || z0(view);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    public final boolean q0(boolean z) throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject = this.u;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("children") : null;
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArrayOptJSONArray.getJSONObject(i).getString("groupId");
            if (z) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.k;
                if (oTPublishersHeadlessSDK != null) {
                    numValueOf = Integer.valueOf(oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string));
                } else {
                    numValueOf = null;
                }
            } else {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
                if (oTPublishersHeadlessSDK2 != null) {
                    numValueOf = Integer.valueOf(oTPublishersHeadlessSDK2.getPurposeConsentLocal(string));
                } else {
                    numValueOf = null;
                }
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return false;
            }
        }
        return true;
    }

    public final void r0() {
        NestedScrollView nestedScrollView = this.o0;
        if (nestedScrollView != null && nestedScrollView.canScrollVertically(1)) {
            OTLogger.c(this.b, this.a + "Skipping focus lock because content is scrollable");
            return;
        }
        for (int size = this.p0.size(); size > 0; size--) {
            View view = this.p0.get(size - 1);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            View view2 = view;
            if (view2.getVisibility() == 0 && view2.isFocusable()) {
                OTLogger.c(this.b, this.a + "Locking the Focus to the last visible item " + size);
                OTLogger.c(this.b, this.a + "Locking the Focus to the last visible item " + view2.getClass().getName());
                if (p0(view2)) {
                    return;
                }
            }
        }
    }

    public final void s0(View view) {
        this.o0 = view.findViewById(mi0.d.grp_detail_scrollview);
        this.F = (LinearLayout) view.findViewById(mi0.d.tv_dsid_layout);
        this.l = (TextView) view.findViewById(mi0.d.tv_dsid_title);
        this.m = (TextView) view.findViewById(mi0.d.tv_dsid);
        this.n = (TextView) view.findViewById(mi0.d.tv_timestamp_title);
        this.o = (TextView) view.findViewById(mi0.d.tv_timestamp);
        this.p = (TextView) view.findViewById(mi0.d.tv_dsid_description);
        this.q = view.findViewById(mi0.d.tv_dsid_divider);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(mi0.d.tv_grp_detail_lyt);
        this.v = linearLayout;
        ArrayList<View> arrayList = this.p0;
        Intrinsics.checkNotNull(linearLayout);
        arrayList.add(linearLayout);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(mi0.d.ot_tv_pc_detail_parent_lyt);
        ArrayList<View> arrayList2 = this.p0;
        Intrinsics.checkNotNull(relativeLayout);
        arrayList2.add(relativeLayout);
        TextView textView = (TextView) view.findViewById(mi0.d.tv_category_title);
        this.c = textView;
        ArrayList<View> arrayList3 = this.p0;
        Intrinsics.checkNotNull(textView);
        arrayList3.add(textView);
        TextView textView2 = (TextView) view.findViewById(mi0.d.tv_vendor_count);
        this.n0 = textView2;
        ArrayList<View> arrayList4 = this.p0;
        Intrinsics.checkNotNull(textView2);
        arrayList4.add(textView2);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(mi0.d.tv_partners_layout);
        this.G = linearLayout2;
        ArrayList<View> arrayList5 = this.p0;
        Intrinsics.checkNotNull(linearLayout2);
        arrayList5.add(linearLayout2);
        TextView textView3 = (TextView) view.findViewById(mi0.d.tv_vl_desc);
        this.t = textView3;
        ArrayList<View> arrayList6 = this.p0;
        Intrinsics.checkNotNull(textView3);
        arrayList6.add(textView3);
        Button button = (Button) view.findViewById(mi0.d.tv_btn_iab_vendor);
        this.r = button;
        ArrayList<View> arrayList7 = this.p0;
        Intrinsics.checkNotNull(button);
        arrayList7.add(button);
        ImageView imageView = (ImageView) view.findViewById(mi0.d.ot_iab_vendor_arrow_right);
        this.L = imageView;
        ArrayList<View> arrayList8 = this.p0;
        Intrinsics.checkNotNull(imageView);
        arrayList8.add(imageView);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(mi0.d.ot_google_vendor_layout);
        this.K = linearLayout3;
        ArrayList<View> arrayList9 = this.p0;
        Intrinsics.checkNotNull(linearLayout3);
        arrayList9.add(linearLayout3);
        Button button2 = (Button) view.findViewById(mi0.d.tv_btn_google_vendor);
        this.s = button2;
        ArrayList<View> arrayList10 = this.p0;
        Intrinsics.checkNotNull(button2);
        arrayList10.add(button2);
        ImageView imageView2 = (ImageView) view.findViewById(mi0.d.tv_btn_google_vendor_arrow);
        this.M = imageView2;
        ArrayList<View> arrayList11 = this.p0;
        Intrinsics.checkNotNull(imageView2);
        arrayList11.add(imageView2);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(mi0.d.tv_sg_card_on);
        this.A = linearLayout4;
        ArrayList<View> arrayList12 = this.p0;
        Intrinsics.checkNotNull(linearLayout4);
        arrayList12.add(linearLayout4);
        TextView textView4 = (TextView) view.findViewById(mi0.d.group_status_on_tv);
        this.f = textView4;
        ArrayList<View> arrayList13 = this.p0;
        Intrinsics.checkNotNull(textView4);
        arrayList13.add(textView4);
        TextView textView5 = (TextView) view.findViewById(mi0.d.always_active_status_iab);
        this.R = textView5;
        ArrayList<View> arrayList14 = this.p0;
        Intrinsics.checkNotNull(textView5);
        arrayList14.add(textView5);
        CheckBox checkBox = (CheckBox) view.findViewById(mi0.d.tv_consent_cb);
        this.S = checkBox;
        ArrayList<View> arrayList15 = this.p0;
        Intrinsics.checkNotNull(checkBox);
        arrayList15.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(mi0.d.tv_consent_on_cb);
        this.V = checkBox2;
        ArrayList<View> arrayList16 = this.p0;
        Intrinsics.checkNotNull(checkBox2);
        arrayList16.add(checkBox2);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(mi0.d.tv_sg_card_off);
        this.B = linearLayout5;
        ArrayList<View> arrayList17 = this.p0;
        Intrinsics.checkNotNull(linearLayout5);
        arrayList17.add(linearLayout5);
        TextView textView6 = (TextView) view.findViewById(mi0.d.group_status_off_tv);
        this.g = textView6;
        ArrayList<View> arrayList18 = this.p0;
        Intrinsics.checkNotNull(textView6);
        arrayList18.add(textView6);
        CheckBox checkBox3 = (CheckBox) view.findViewById(mi0.d.tv_li_cb);
        this.T = checkBox3;
        ArrayList<View> arrayList19 = this.p0;
        Intrinsics.checkNotNull(checkBox3);
        arrayList19.add(checkBox3);
        CheckBox checkBox4 = (CheckBox) view.findViewById(mi0.d.tv_consent_off_cb);
        this.W = checkBox4;
        ArrayList<View> arrayList20 = this.p0;
        Intrinsics.checkNotNull(checkBox4);
        arrayList20.add(checkBox4);
        TextView textView7 = (TextView) view.findViewById(mi0.d.tv_category_desc);
        this.d = textView7;
        ArrayList<View> arrayList21 = this.p0;
        Intrinsics.checkNotNull(textView7);
        arrayList21.add(textView7);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(mi0.d.tv_qr_code);
        this.Z = linearLayout6;
        ArrayList<View> arrayList22 = this.p0;
        Intrinsics.checkNotNull(linearLayout6);
        arrayList22.add(linearLayout6);
        View viewFindViewById = view.findViewById(mi0.d.ot_qr_code_tv_div);
        this.m0 = viewFindViewById;
        ArrayList<View> arrayList23 = this.p0;
        Intrinsics.checkNotNull(viewFindViewById);
        arrayList23.add(viewFindViewById);
        TextView textView8 = (TextView) view.findViewById(mi0.d.tv_qr_code_text);
        this.h0 = textView8;
        ArrayList<View> arrayList24 = this.p0;
        Intrinsics.checkNotNull(textView8);
        arrayList24.add(textView8);
        ImageView imageView3 = (ImageView) view.findViewById(mi0.d.qrcode_img_tv);
        this.Y = imageView3;
        ArrayList<View> arrayList25 = this.p0;
        Intrinsics.checkNotNull(imageView3);
        arrayList25.add(imageView3);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(mi0.d.card_list_of_partners);
        this.C = linearLayout7;
        ArrayList<View> arrayList26 = this.p0;
        Intrinsics.checkNotNull(linearLayout7);
        arrayList26.add(linearLayout7);
        Button button3 = (Button) view.findViewById(mi0.d.list_of_partners_tv);
        this.H = button3;
        ArrayList<View> arrayList27 = this.p0;
        Intrinsics.checkNotNull(button3);
        arrayList27.add(button3);
        ImageView imageView4 = (ImageView) view.findViewById(mi0.d.ot_list_of_partners_arrow);
        this.N = imageView4;
        ArrayList<View> arrayList28 = this.p0;
        Intrinsics.checkNotNull(imageView4);
        arrayList28.add(imageView4);
        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(mi0.d.card_list_of_policy_link);
        this.D = linearLayout8;
        ArrayList<View> arrayList29 = this.p0;
        Intrinsics.checkNotNull(linearLayout8);
        arrayList29.add(linearLayout8);
        Button button4 = (Button) view.findViewById(mi0.d.list_of_policy_link_tv);
        this.I = button4;
        ArrayList<View> arrayList30 = this.p0;
        Intrinsics.checkNotNull(button4);
        arrayList30.add(button4);
        ImageView imageView5 = (ImageView) view.findViewById(mi0.d.ot_list_of_policy_arrow);
        this.O = imageView5;
        ArrayList<View> arrayList31 = this.p0;
        Intrinsics.checkNotNull(imageView5);
        arrayList31.add(imageView5);
        LinearLayout linearLayout9 = (LinearLayout) view.findViewById(mi0.d.card_list_of_sdks);
        this.E = linearLayout9;
        ArrayList<View> arrayList32 = this.p0;
        Intrinsics.checkNotNull(linearLayout9);
        arrayList32.add(linearLayout9);
        Button button5 = (Button) view.findViewById(mi0.d.list_of_sdks_tv);
        this.J = button5;
        ArrayList<View> arrayList33 = this.p0;
        Intrinsics.checkNotNull(button5);
        arrayList33.add(button5);
        ImageView imageView6 = (ImageView) view.findViewById(mi0.d.ot_sdk_list_arrow);
        this.Q = imageView6;
        ArrayList<View> arrayList34 = this.p0;
        Intrinsics.checkNotNull(imageView6);
        arrayList34.add(imageView6);
        View viewFindViewById2 = view.findViewById(mi0.d.ot_grp_dtl_sg_div);
        this.z = viewFindViewById2;
        ArrayList<View> arrayList35 = this.p0;
        Intrinsics.checkNotNull(viewFindViewById2);
        arrayList35.add(viewFindViewById2);
        TextView textView9 = (TextView) view.findViewById(mi0.d.subgroup_list_title);
        this.e = textView9;
        ArrayList<View> arrayList36 = this.p0;
        Intrinsics.checkNotNull(textView9);
        arrayList36.add(textView9);
        View view2 = (RecyclerView) view.findViewById(mi0.d.tv_subgroup_list);
        this.h = view2;
        ArrayList<View> arrayList37 = this.p0;
        Intrinsics.checkNotNull(view2);
        arrayList37.add(view2);
        TextView textView10 = (TextView) view.findViewById(mi0.d.ot_iab_legal_desc_tv);
        this.j = textView10;
        ArrayList<View> arrayList38 = this.p0;
        Intrinsics.checkNotNull(textView10);
        arrayList38.add(textView10);
        View viewFindViewById3 = view.findViewById(mi0.d.pc_groupdetail_bottom_spacer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.v0 = viewFindViewById3;
        ArrayList<View> arrayList39 = this.p0;
        View view3 = null;
        if (viewFindViewById3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
            viewFindViewById3 = null;
        }
        arrayList39.add(viewFindViewById3);
        RecyclerView recyclerView = this.h;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.h;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        CheckBox checkBox5 = this.T;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                j4.l0(this.a, compoundButton, z);
            }
        });
        LinearLayout linearLayout10 = this.A;
        Intrinsics.checkNotNull(linearLayout10);
        linearLayout10.setOnKeyListener(this);
        LinearLayout linearLayout11 = this.B;
        Intrinsics.checkNotNull(linearLayout11);
        linearLayout11.setOnKeyListener(this);
        LinearLayout linearLayout12 = this.A;
        Intrinsics.checkNotNull(linearLayout12);
        linearLayout12.setOnFocusChangeListener(this);
        LinearLayout linearLayout13 = this.B;
        Intrinsics.checkNotNull(linearLayout13);
        linearLayout13.setOnFocusChangeListener(this);
        Button button6 = this.H;
        Intrinsics.checkNotNull(button6);
        button6.setOnKeyListener(this);
        Button button7 = this.H;
        Intrinsics.checkNotNull(button7);
        button7.setOnFocusChangeListener(this);
        Button button8 = this.I;
        Intrinsics.checkNotNull(button8);
        button8.setOnKeyListener(this);
        Button button9 = this.I;
        Intrinsics.checkNotNull(button9);
        button9.setOnFocusChangeListener(this);
        Button button10 = this.J;
        Intrinsics.checkNotNull(button10);
        button10.setOnKeyListener(this);
        Button button11 = this.J;
        Intrinsics.checkNotNull(button11);
        button11.setOnFocusChangeListener(this);
        TextView textView11 = this.j;
        Intrinsics.checkNotNull(textView11);
        textView11.setOnKeyListener(this);
        TextView textView12 = this.d;
        Intrinsics.checkNotNull(textView12);
        textView12.setOnKeyListener(this);
        TextView textView13 = this.c;
        Intrinsics.checkNotNull(textView13);
        textView13.setOnKeyListener(this);
        TextView textView14 = this.c;
        Intrinsics.checkNotNull(textView14);
        textView14.setOnFocusChangeListener(this);
        Button button12 = this.r;
        Intrinsics.checkNotNull(button12);
        button12.setOnKeyListener(this);
        Button button13 = this.r;
        Intrinsics.checkNotNull(button13);
        button13.setOnFocusChangeListener(this);
        Button button14 = this.s;
        Intrinsics.checkNotNull(button14);
        button14.setOnFocusChangeListener(this);
        Button button15 = this.s;
        Intrinsics.checkNotNull(button15);
        button15.setOnKeyListener(this);
        TextView textView15 = this.t;
        Intrinsics.checkNotNull(textView15);
        textView15.setOnKeyListener(this);
        LinearLayout linearLayout14 = this.v;
        Intrinsics.checkNotNull(linearLayout14);
        linearLayout14.setOnKeyListener(this);
        TextView textView16 = this.t;
        Intrinsics.checkNotNull(textView16);
        textView16.setOnFocusChangeListener(this);
        LinearLayout linearLayout15 = this.Z;
        Intrinsics.checkNotNull(linearLayout15);
        linearLayout15.setOnKeyListener(this);
        TextView textView17 = this.n0;
        Intrinsics.checkNotNull(textView17);
        textView17.setOnKeyListener(this);
        View view4 = this.v0;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
        } else {
            view3 = view4;
        }
        view3.setOnKeyListener(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (com.onetrust.otpublishers.headless.accessibility.d.m(contextRequireContext)) {
            for (View view5 : this.p0) {
                Intrinsics.checkNotNull(view5);
                view5.setNextFocusRightId(mi0.d.tv_btn_confirm);
            }
            for (View view6 : this.p0) {
                Intrinsics.checkNotNull(view6);
                view6.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            }
            LinearLayout linearLayout16 = this.F;
            Intrinsics.checkNotNull(linearLayout16);
            linearLayout16.setNextFocusRightId(mi0.d.tv_btn_confirm);
            LinearLayout linearLayout17 = this.F;
            Intrinsics.checkNotNull(linearLayout17);
            linearLayout17.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            TextView textView18 = this.l;
            Intrinsics.checkNotNull(textView18);
            textView18.setNextFocusRightId(mi0.d.tv_btn_confirm);
            TextView textView19 = this.l;
            Intrinsics.checkNotNull(textView19);
            textView19.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            TextView textView20 = this.m;
            Intrinsics.checkNotNull(textView20);
            textView20.setNextFocusRightId(mi0.d.tv_btn_confirm);
            TextView textView21 = this.m;
            Intrinsics.checkNotNull(textView21);
            textView21.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            TextView textView22 = this.n;
            Intrinsics.checkNotNull(textView22);
            textView22.setNextFocusRightId(mi0.d.tv_btn_confirm);
            TextView textView23 = this.n;
            Intrinsics.checkNotNull(textView23);
            textView23.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            TextView textView24 = this.o;
            Intrinsics.checkNotNull(textView24);
            textView24.setNextFocusRightId(mi0.d.tv_btn_confirm);
            TextView textView25 = this.o;
            Intrinsics.checkNotNull(textView25);
            textView25.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            View view7 = this.q;
            Intrinsics.checkNotNull(view7);
            view7.setNextFocusRightId(mi0.d.tv_btn_confirm);
            View view8 = this.q;
            Intrinsics.checkNotNull(view8);
            view8.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            TextView textView26 = this.p;
            Intrinsics.checkNotNull(textView26);
            textView26.setNextFocusRightId(mi0.d.tv_btn_confirm);
            TextView textView27 = this.p;
            Intrinsics.checkNotNull(textView27);
            textView27.setNextFocusLeftId(mi0.d.pc_focus_redirector);
        }
    }

    public final void t0(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        Context context;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("children");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.getJSONObject(i).optString("groupId");
                oTPublishersHeadlessSDK.updatePurposeConsent(strOptString, z);
                Intrinsics.checkNotNull(strOptString);
                JSONObject jSONObject2 = this.u;
                if ((jSONObject2 == null || !jSONObject2.optBoolean("isIabPurpose")) && (context = this.i) != null && (oTPublishersHeadlessSDK2 = this.k) != null) {
                    new com.onetrust.otpublishers.headless.Internal.Helper.l(context).d(oTPublishersHeadlessSDK2, strOptString, z);
                }
            }
        } catch (Exception e) {
            OTLogger.g(this.a, "error while updating subgroup status on TV, err : " + e.getMessage());
        }
    }

    public final void u0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.T;
        Intrinsics.checkNotNull(checkBox);
        androidx.core.widget.c.d(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.W;
        Intrinsics.checkNotNull(checkBox2);
        androidx.core.widget.c.d(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.g;
        if (textView != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(Color.parseColor(str2));
        }
        TextView textView2 = this.g;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.Helper.j.d(textView2, str);
    }

    public final void v0(String str, boolean z) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        boolean z2 = false;
        if (z) {
            try {
                if (q0(false) && (oTPublishersHeadlessSDK = this.k) != null) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(str, true);
                }
            } catch (JSONException e) {
                OTLogger.g(this.a, "error while updating parent category status on TV, err: " + e.getMessage());
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.updatePurposeConsent(str, false);
            }
        }
        if (this.u0) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
            if (oTPublishersHeadlessSDK3 != null && oTPublishersHeadlessSDK3.getPurposeConsentLocal(str) == 1) {
                z2 = true;
            }
            CheckBox checkBox = this.S;
            if (checkBox != null) {
                checkBox.setChecked(z2);
                return;
            }
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.k;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK4);
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNull(jSONObject);
        if (oTPublishersHeadlessSDK4.getPurposeConsentLocal(jSONObject.optString("groupId")) == 1) {
            CheckBox checkBox2 = this.V;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.W;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
            return;
        }
        CheckBox checkBox4 = this.W;
        Intrinsics.checkNotNull(checkBox4);
        checkBox4.setChecked(true);
        CheckBox checkBox5 = this.V;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setChecked(false);
    }

    public final void w0(boolean z) {
        JSONObject jSONObject = this.u;
        if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject != null ? jSONObject.optString("groupId") : null)) {
            return;
        }
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        String strOptString = jSONObject2.optString("groupId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        v0(strOptString, z);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x017b  */
    public final void x0() {
        boolean z;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA;
        JSONObject jSONObject;
        String strOptString;
        String str;
        String strOptString2;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        CheckBox checkBox;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar;
        j4 j4Var;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarF;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarP;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarF2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB3;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarP2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB4;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarN;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.onetrust.otpublishers.headless.cmp.ui.tv.a.c(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.q0;
        Intrinsics.checkNotNull(aVar);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarB = com.onetrust.otpublishers.headless.cmp.ui.tv.a.b(contextRequireContext2, jSONObject2, aVar);
        String strL = null;
        this.s0 = aVarB != null ? aVarB.a() : null;
        JSONObject jSONObject3 = this.u;
        this.t0 = jSONObject3 != null ? com.onetrust.otpublishers.headless.cmp.f.a(jSONObject3) : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.q0;
        if (aVar2 == null || !aVar2.d()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.q0;
            String strH = (aVar3 == null || (yVarA = aVar3.a()) == null) ? null : yVarA.h();
            if (strH == null || strH.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        this.u0 = z;
        Context contextRequireContext3 = requireContext();
        TextView textView = this.c;
        Intrinsics.checkNotNull(textView);
        JSONObject jSONObject4 = this.u;
        Intrinsics.checkNotNull(jSONObject4);
        com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext3, textView, jSONObject4.optString("groupName"));
        try {
            JSONObject jSONObject5 = this.u;
            String strOptString3 = jSONObject5 != null ? jSONObject5.optString("vendorsLinkedInfo") : null;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                TextView textView2 = this.n0;
                Intrinsics.checkNotNull(textView2);
                textView2.setVisibility(8);
            } else {
                Context contextRequireContext4 = requireContext();
                TextView textView3 = this.n0;
                Intrinsics.checkNotNull(textView3);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext4, textView3, strOptString3);
                TextView textView4 = this.n0;
                Intrinsics.checkNotNull(textView4);
                textView4.setVisibility(0);
                TextView textView5 = this.n0;
                Intrinsics.checkNotNull(textView5);
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.s0;
                textView5.setTextColor(Color.parseColor((yVar2 == null || (cVarN = yVar2.n()) == null) ? null : cVarN.e()));
            }
        } catch (JSONException e) {
            OTLogger.g(this.a, "json exception on vendor count calculation" + e.getMessage());
        }
        TextView textView6 = this.f;
        Intrinsics.checkNotNull(textView6);
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar3 = this.s0;
        textView6.setText(yVar3 != null ? yVar3.a() : null);
        TextView textView7 = this.g;
        Intrinsics.checkNotNull(textView7);
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar4 = this.s0;
        textView7.setText(yVar4 != null ? yVar4.g() : null);
        TextView textView8 = this.j;
        Intrinsics.checkNotNull(textView8);
        textView8.setVisibility(8);
        TextView textView9 = this.d;
        Intrinsics.checkNotNull(textView9);
        textView9.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.t0;
        Boolean boolValueOf = bVar != null ? Boolean.valueOf(bVar.g()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject jSONObject6 = this.u;
            Intrinsics.checkNotNull(jSONObject6);
            if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject6.optString("descriptionLegal"))) {
                TextView textView10 = this.d;
                Intrinsics.checkNotNull(textView10);
                textView10.setVisibility(0);
                Context contextRequireContext5 = requireContext();
                TextView textView11 = this.d;
                Intrinsics.checkNotNull(textView11);
                jSONObject = this.u;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("groupDescription");
                } else {
                    strOptString = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext5, textView11, strOptString);
            } else {
                TextView textView12 = this.j;
                Intrinsics.checkNotNull(textView12);
                textView12.setVisibility(0);
                Context contextRequireContext6 = requireContext();
                TextView textView13 = this.j;
                Intrinsics.checkNotNull(textView13);
                JSONObject jSONObject7 = this.u;
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext6, textView13, jSONObject7 != null ? jSONObject7.optString("descriptionLegal") : null);
            }
        } else {
            TextView textView14 = this.d;
            Intrinsics.checkNotNull(textView14);
            textView14.setVisibility(0);
            Context contextRequireContext7 = requireContext();
            TextView textView15 = this.d;
            Intrinsics.checkNotNull(textView15);
            jSONObject = this.u;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("groupDescription");
            } else {
                strOptString = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext7, textView15, strOptString);
        }
        Button button = this.H;
        Intrinsics.checkNotNull(button);
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar5 = this.s0;
        button.setText((yVar5 == null || (qVarP2 = yVar5.p()) == null || (cVarB4 = qVarP2.b()) == null) ? null : cVarB4.c());
        Button button2 = this.I;
        Intrinsics.checkNotNull(button2);
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar6 = this.s0;
        button2.setText((yVar6 == null || (qVarF2 = yVar6.f()) == null || (cVarB3 = qVarF2.b()) == null) ? null : cVarB3.c());
        LinearLayout linearLayout = this.C;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.D;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.t0;
        Boolean boolValueOf2 = bVar2 != null ? Boolean.valueOf(bVar2.g()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar7 = this.s0;
            String strC = (yVar7 == null || (qVarP = yVar7.p()) == null || (cVarB2 = qVarP.b()) == null) ? null : cVarB2.c();
            if (strC != null && strC.length() != 0) {
                LinearLayout linearLayout3 = this.C;
                Intrinsics.checkNotNull(linearLayout3);
                linearLayout3.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.t0;
        Boolean boolValueOf3 = bVar3 != null ? Boolean.valueOf(bVar3.b()) : null;
        Intrinsics.checkNotNull(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar8 = this.s0;
            String strC2 = (yVar8 == null || (qVarF = yVar8.f()) == null || (cVarB = qVarF.b()) == null) ? null : cVarB.c();
            if (strC2 != null && strC2.length() != 0) {
                LinearLayout linearLayout4 = this.D;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.r0;
        Intrinsics.checkNotNull(zVar);
        String str3 = zVar.a;
        Intrinsics.checkNotNull(str3);
        this.X = com.onetrust.otpublishers.headless.UI.Helper.j.l(str3);
        String str4 = zVar.A.c;
        if (str4 == null || str4.length() <= 0) {
            str = "#696969";
        } else {
            str = zVar.A.c;
            Intrinsics.checkNotNull(str);
        }
        TextView textView16 = this.d;
        if (textView16 != null) {
            textView16.setTextColor(Color.parseColor(str));
        }
        TextView textView17 = this.c;
        if (textView17 != null) {
            textView17.setTextColor(Color.parseColor(str));
        }
        LinearLayout linearLayout5 = this.v;
        if (linearLayout5 != null) {
            linearLayout5.setBackgroundColor(Color.parseColor(this.X));
        }
        View view = this.z;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor(str));
        }
        TextView textView18 = this.e;
        if (textView18 != null) {
            textView18.setTextColor(Color.parseColor(str));
        }
        TextView textView19 = this.j;
        if (textView19 != null) {
            textView19.setTextColor(Color.parseColor(str));
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.H, zVar.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.I, zVar.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.J, zVar.N);
        m0(str, this.X);
        u0(str, this.X);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        JSONObject jSONObject8 = this.u;
        Intrinsics.checkNotNull(jSONObject8);
        if (oTPublishersHeadlessSDK2.getPurposeConsentLocal(jSONObject8.optString("groupId")) == 1) {
            CheckBox checkBox2 = this.V;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.W;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
        } else {
            CheckBox checkBox4 = this.W;
            Intrinsics.checkNotNull(checkBox4);
            checkBox4.setChecked(true);
            CheckBox checkBox5 = this.V;
            Intrinsics.checkNotNull(checkBox5);
            checkBox5.setChecked(false);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.t0;
        Intrinsics.checkNotNull(bVar4);
        k0(bVar4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.t0;
        Intrinsics.checkNotNull(bVar5);
        if (bVar5.f()) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.r0;
            Intrinsics.checkNotNull(zVar2);
            LinearLayout linearLayout6 = this.A;
            Intrinsics.checkNotNull(linearLayout6);
            linearLayout6.setVisibility(8);
            LinearLayout linearLayout7 = this.B;
            Intrinsics.checkNotNull(linearLayout7);
            linearLayout7.setVisibility(8);
            String str5 = zVar2.J.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                TextView textView20 = this.R;
                if (textView20 != null) {
                    textView20.setVisibility(0);
                }
                TextView textView21 = this.R;
                if (textView21 != null) {
                    textView21.setText(str5);
                }
                TextView textView22 = this.R;
                if (textView22 != null) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.y yVar9 = this.s0;
                    textView22.setTextColor(Color.parseColor((yVar9 == null || (cVar = yVar9.m) == null) ? null : cVar.c));
                }
                TextView textView23 = this.R;
                if (textView23 != null) {
                    textView23.setFocusableInTouchMode(true);
                }
                TextView textView24 = this.R;
                if (textView24 != null) {
                    textView24.setFocusable(true);
                }
                TextView textView25 = this.R;
                if (textView25 != null) {
                    textView25.setImportantForAccessibility(1);
                }
            }
        } else {
            Intrinsics.checkNotNull(this.t0);
            JSONObject jSONObject9 = this.u;
            boolean zOptBoolean = jSONObject9 != null ? jSONObject9.optBoolean("isAlertNotice") : false;
            if (this.u0 && !zOptBoolean) {
                OTLogger.a(this.a, 3, "Showing Consent Toggle UI");
                CheckBox checkBox6 = this.V;
                if (checkBox6 != null) {
                    checkBox6.setVisibility(8);
                }
                CheckBox checkBox7 = this.W;
                if (checkBox7 != null) {
                    checkBox7.setVisibility(8);
                }
                TextView textView26 = this.f;
                if (textView26 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = this.q0;
                    if (aVar4 == null || !aVar4.b) {
                        str2 = (aVar4 == null || (yVar = aVar4.l) == null) ? null : yVar.h;
                    } else {
                        str2 = aVar4.c;
                    }
                    textView26.setText(str2);
                }
                TextView textView27 = this.g;
                if (textView27 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = this.q0;
                    textView27.setText(aVar5 != null ? aVar5.d : null);
                }
                JSONObject jSONObject10 = this.u;
                String strOptString4 = jSONObject10 != null ? jSONObject10.optString("groupId") : null;
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
                Integer numValueOf = oTPublishersHeadlessSDK3 != null ? Integer.valueOf(oTPublishersHeadlessSDK3.getPurposeLegitInterestLocal(strOptString4)) : null;
                JSONObject jSONObject11 = this.u;
                int i = (jSONObject11 == null || !jSONObject11.has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) || jSONObject11.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1) <= -1) ? 8 : 0;
                LinearLayout linearLayout8 = this.B;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(i);
                }
                CheckBox checkBox8 = this.T;
                if (checkBox8 != null) {
                    checkBox8.setVisibility(i);
                }
                CheckBox checkBox9 = this.S;
                if (checkBox9 != null) {
                    checkBox9.setVisibility(0);
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (i == 0 && (checkBox = this.T) != null) {
                        checkBox.setChecked(iIntValue == 1);
                    }
                    JSONObject jSONObject12 = this.u;
                    if (jSONObject12 != null && (strOptString2 = jSONObject12.optString("groupId")) != null && (oTPublishersHeadlessSDK = this.k) != null) {
                        int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(strOptString2);
                        CheckBox checkBox10 = this.S;
                        if (checkBox10 != null) {
                            checkBox10.setChecked(purposeConsentLocal == 1);
                        }
                    }
                }
            }
        }
        TextView textView28 = this.e;
        if (textView28 != null) {
            textView28.setVisibility(8);
        }
        View view2 = this.z;
        Intrinsics.checkNotNull(view2);
        LinearLayout linearLayout9 = this.C;
        Integer numValueOf2 = linearLayout9 != null ? Integer.valueOf(linearLayout9.getVisibility()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        view2.setVisibility(numValueOf2.intValue());
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.t0;
        Intrinsics.checkNotNull(bVar6);
        if (!bVar6.d()) {
            View view3 = this.z;
            Intrinsics.checkNotNull(view3);
            view3.setVisibility(8);
            RecyclerView recyclerView = this.h;
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setVisibility(8);
            return;
        }
        JSONObject jSONObject13 = this.u;
        Intrinsics.checkNotNull(jSONObject13);
        JSONArray jSONArrayOptJSONArray = jSONObject13.optJSONArray("children");
        if (jSONArrayOptJSONArray != null) {
            Context contextRequireContext8 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.k;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK4);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = this.q0;
            Intrinsics.checkNotNull(aVar6);
            j4Var = this;
            kVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k(jSONArrayOptJSONArray, contextRequireContext8, oTPublishersHeadlessSDK4, j4Var, aVar6);
        } else {
            j4Var = this;
            kVar = null;
        }
        j4Var.y = kVar;
        RecyclerView recyclerView2 = j4Var.h;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setAdapter(j4Var.y);
        TextView textView29 = j4Var.e;
        Intrinsics.checkNotNull(textView29);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = j4Var.q0;
        if (aVar7 != null && (yVarA2 = aVar7.a()) != null) {
            strL = yVarA2.l();
        }
        textView29.setText(strL);
        TextView textView30 = j4Var.e;
        Intrinsics.checkNotNull(textView30);
        textView30.setVisibility(0);
        View view4 = j4Var.z;
        Intrinsics.checkNotNull(view4);
        view4.setVisibility(0);
    }

    public final void y0(boolean z) {
        JSONObject jSONObject = this.u;
        if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject != null ? jSONObject.optString("groupId") : null)) {
            return;
        }
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        String strOptString = jSONObject2.optString("groupId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        o0(strOptString, z);
    }

    public final boolean z0(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.c(this.b, this.a + "Locked the Focus to the last visible item confirmed , view : " + view.getClass().getName());
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a
    public final void a(int i, boolean z, boolean z2) {
        if (i == 1) {
            w0(z);
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = this.y;
            if (kVar != null) {
                int length = kVar.a.length();
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar2 = this.y;
                if (kVar2 != null) {
                    kVar2.notifyItemRangeChanged(0, length);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            y0(z2);
            return;
        }
        if (i != 3) {
            return;
        }
        w0(z);
        y0(z2);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar3 = this.y;
        if (kVar3 != null) {
            int length2 = kVar3.a.length();
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar4 = this.y;
            if (kVar4 != null) {
                kVar4.notifyItemRangeChanged(0, length2);
            }
        }
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a
    public final void a() {
        k2 k2Var = this.x;
        if (k2Var != null) {
            k2Var.z0(24);
        }
    }
}
