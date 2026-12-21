package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/m;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/c$a;", "", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVPCGroupDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVPCGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCGroupDetailFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1911:1\n260#2:1912\n1#3:1913\n1855#4,2:1914\n6442#5:1916\n6523#5:1917\n*S KotlinDebug\n*F\n+ 1 OTCMPTVPCGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCGroupDetailFragment\n*L\n234#1:1912\n442#1:1914,2\n1605#1:1916\n1631#1:1917\n*E\n"})
public final class ViewOnKeyListenerC0135m extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a, TraceFieldInterface {
    public static final /* synthetic */ int $r8$clinit = 0;
    public LinearLayout A;
    public LinearLayout B;
    public LinearLayout C;
    public LinearLayout D;
    public LinearLayout E;
    public View F;
    public LinearLayout G;
    public LinearLayout H;
    public Button I;
    public Button J;
    public Button K;
    public LinearLayout L;
    public ImageView M;
    public ImageView N;
    public ImageView O;
    public ImageView P;
    public ImageView Q;
    public TextView R;
    public CheckBox S;
    public CheckBox T;
    public CheckBox U;
    public CheckBox V;
    public String W;
    public ImageView X;
    public LinearLayout Y;
    public TextView Z;
    public Trace _nr_trace;
    public View a0;
    public TextView b0;
    public TextView c;
    public NestedScrollView c0;
    public TextView d;
    public TextView e;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f e0;
    public TextView f;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u f0;
    public TextView g;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t g0;
    public RecyclerView h;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.g h0;
    public Context i;
    public TextView j;
    public View j0;
    public OTPublishersHeadlessSDK k;
    public boolean k0;
    public TextView l;
    public View l0;
    public TextView m;
    public boolean m0;
    public TextView n;
    public Integer n0;
    public TextView o;
    public boolean o0;
    public TextView p;
    public boolean p0;
    public View q;
    public Button r;
    public Button s;
    public TextView t;
    public JSONObject u;
    public LinearLayout v;
    public com.onetrust.otpublishers.headless.Internal.Event.a w;
    public ViewOnKeyListenerC0119h x;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c y;
    public View z;
    public final String a = "TVPCDetail";
    public final String b = "pcTvDownFocusLockedView";
    public final ArrayList<View> d0 = new ArrayList<>();
    public boolean i0 = true;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$a */
    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = ViewOnKeyListenerC0135m.this;
            int i2 = ViewOnKeyListenerC0135m.$r8$clinit;
            viewOnKeyListenerC0135m.f();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$b */
    public static final class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = ViewOnKeyListenerC0135m.this.x;
            Intrinsics.checkNotNull(viewOnKeyListenerC0119h);
            viewOnKeyListenerC0119h.c(17);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$c */
    public static final class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = ViewOnKeyListenerC0135m.this.x;
            Intrinsics.checkNotNull(viewOnKeyListenerC0119h);
            viewOnKeyListenerC0119h.c(18);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$d */
    public static final class d extends View.AccessibilityDelegate {
        public d() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = ViewOnKeyListenerC0135m.this;
            int i2 = ViewOnKeyListenerC0135m.$r8$clinit;
            viewOnKeyListenerC0135m.k();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$e */
    public static final class e extends View.AccessibilityDelegate {
        public e() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = ViewOnKeyListenerC0135m.this;
            if (viewOnKeyListenerC0135m.i0) {
                CheckBox checkBox = viewOnKeyListenerC0135m.T;
                Intrinsics.checkNotNull(checkBox);
                CheckBox checkBox2 = viewOnKeyListenerC0135m.T;
                Intrinsics.checkNotNull(checkBox2);
                checkBox.setChecked(!checkBox2.isChecked());
            } else {
                CheckBox checkBox3 = viewOnKeyListenerC0135m.V;
                Intrinsics.checkNotNull(checkBox3);
                if (!checkBox3.isChecked()) {
                    viewOnKeyListenerC0135m.d(false);
                    CheckBox checkBox4 = viewOnKeyListenerC0135m.U;
                    Intrinsics.checkNotNull(checkBox4);
                    checkBox4.setChecked(false);
                    CheckBox checkBox5 = viewOnKeyListenerC0135m.V;
                    Intrinsics.checkNotNull(checkBox5);
                    checkBox5.setChecked(true);
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$f */
    public static final class f extends AccessibilityDelegateCompat {
        public f() {
        }

        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCheckable(true);
            CheckBox checkBox = ViewOnKeyListenerC0135m.this.S;
            accessibilityNodeInfoCompat.setChecked(checkBox != null && checkBox.isChecked());
            accessibilityNodeInfoCompat.setClassName("android.widget.CheckBox");
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$g */
    public static final class g extends View.AccessibilityDelegate {
        public g() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = ViewOnKeyListenerC0135m.this;
            int i2 = ViewOnKeyListenerC0135m.$r8$clinit;
            FragmentManager childFragmentManager = viewOnKeyListenerC0135m.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                ViewOnFocusChangeListenerC0134l viewOnFocusChangeListenerC0134l = new ViewOnFocusChangeListenerC0134l();
                viewOnFocusChangeListenerC0134l.g = viewOnKeyListenerC0135m.e0;
                JSONObject jSONObject = viewOnKeyListenerC0135m.u;
                if (jSONObject != null) {
                    Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                    boolean z = viewOnFocusChangeListenerC0134l.f != null;
                    viewOnFocusChangeListenerC0134l.f = jSONObject;
                    if (z) {
                        viewOnFocusChangeListenerC0134l.a();
                    }
                }
                viewOnFocusChangeListenerC0134l.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$h */
    public static final class h extends AccessibilityDelegateCompat {
        public h() {
        }

        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCheckable(true);
            CheckBox checkBox = ViewOnKeyListenerC0135m.this.V;
            accessibilityNodeInfoCompat.setChecked(checkBox != null && checkBox.isChecked());
            accessibilityNodeInfoCompat.setClassName("android.widget.CheckBox");
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$i */
    public static final class i extends View.AccessibilityDelegate {
        public i() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = ViewOnKeyListenerC0135m.this;
            int i2 = ViewOnKeyListenerC0135m.$r8$clinit;
            viewOnKeyListenerC0135m.g();
            return true;
        }
    }

    public final void a(Integer num) {
        this.n0 = num;
        OTLogger.a(this.a, "setCloseViewForUpFocus: closeViewId=" + num);
        if (this.d0.isEmpty()) {
            return;
        }
        b();
    }

    public final void b() {
        Integer num = this.n0;
        if (num == null) {
            OTLogger.a(this.a, 3, "applyUpFocusToFirstElement: closeViewIdForUpFocus is null");
            return;
        }
        int iIntValue = num.intValue();
        if (!this.m0 || this.d0.isEmpty()) {
            return;
        }
        for (View view : this.d0) {
            if (view.isFocusable() && view.getVisibility() == 0) {
                view.setNextFocusUpId(iIntValue);
                return;
            }
        }
    }

    public final boolean c(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.a(this.b, this.a + "Locked the Focus to the last visible item confirmed , view : " + view.getClass().getName());
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    public final void d() {
        NestedScrollView nestedScrollView = this.c0;
        if (nestedScrollView != null && nestedScrollView.canScrollVertically(1)) {
            OTLogger.a(this.b, this.a + "Skipping focus lock because content is scrollable");
            return;
        }
        for (int size = this.d0.size(); size > 0; size--) {
            View view = this.d0.get(size - 1);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            View view2 = view;
            if (view2.getVisibility() == 0 && view2.isFocusable()) {
                OTLogger.a(this.b, this.a + "Locking the Focus to the last visible item " + size);
                OTLogger.a(this.b, this.a + "Locking the Focus to the last visible item " + view2.getClass().getName());
                this.l0 = view2;
                if (a(view2)) {
                    return;
                }
            }
        }
    }

    public final void e(View view) {
        if (this.m0) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, view.getId());
            return;
        }
        int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
        if (iC == -1) {
            iC = R$id.tv_btn_confirm;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, iC);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    public final void f() {
        JSONArray jSONArrayOptJSONArray;
        H h2;
        if (this.p0) {
            OTLogger.a(this.a, 3, "SDK list launch already in progress, ignoring duplicate request");
            return;
        }
        this.p0 = true;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNull(jSONObject);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("firstPartyCookies"))) {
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
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (!jSONObjectOptJSONObject.optBoolean("isIabPurpose") && jSONObjectOptJSONObject.optBoolean("showSDKListLink")) {
                    arrayList.add(jSONObjectOptJSONObject.optString("groupId"));
                }
            }
        }
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = this.x;
        if (viewOnKeyListenerC0119h != null) {
            Intrinsics.checkNotNullParameter(arrayList, "purposeMap");
            B b2 = viewOnKeyListenerC0119h.c;
            if (b2 != null) {
                b2.i = 6;
                b2.b(1);
                Fragment fragmentFindFragmentByTag = b2.getChildFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                    if (b2.h != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(25), b2.f);
                    }
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = b2.e;
                    if (oTPublishersHeadlessSDK != null) {
                        com.onetrust.otpublishers.headless.Internal.Event.a aVar = b2.f;
                        OTConfiguration oTConfiguration = b2.l;
                        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
                        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                        h2 = new H();
                        Bundle bundle = new Bundle();
                        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                        h2.setArguments(bundle);
                        h2.b = b2;
                        h2.j = arrayList;
                        h2.x = oTPublishersHeadlessSDK;
                        h2.y = aVar;
                        h2.B = oTConfiguration;
                    } else {
                        h2 = null;
                    }
                    FragmentActivity fragmentActivity = b2.d;
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = fragmentActivity != null ? com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(fragmentActivity) : null;
                    H.V = fVarA != null ? fVarA.k : null;
                    H.W = fVarA != null && fVarA.b;
                    H.X = fVarA;
                    if (h2 != null) {
                        h2.show(b2.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                    }
                } else {
                    OTLogger.a("OTCMP", 3, "SDK list fragment already showing, ignoring duplicate request");
                }
            }
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0135m.a(this.f$0);
                }
            }, 500L);
        }
    }

    public final void g() {
        B b2;
        if (this.o0) {
            OTLogger.a(this.a, 3, "Vendor list launch already in progress, ignoring duplicate request");
            return;
        }
        this.o0 = true;
        HashMap map = new HashMap();
        JSONObject jSONObject = this.u;
        JSONArray jSONArrayOptJSONArray = null;
        if (!Intrinsics.areEqual(jSONObject != null ? jSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE) : null, "IAB2_STACK")) {
            JSONObject jSONObject2 = this.u;
            if (!Intrinsics.areEqual(jSONObject2 != null ? jSONObject2.optString(AnalyticsAttribute.TYPE_ATTRIBUTE) : null, "IAB2V2_STACK")) {
                JSONObject jSONObject3 = this.u;
                Intrinsics.checkNotNull(jSONObject3);
                String strOptString = jSONObject3.optString("groupId");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                JSONObject jSONObject4 = this.u;
                Intrinsics.checkNotNull(jSONObject4);
                String strOptString2 = jSONObject4.optString(AnalyticsAttribute.TYPE_ATTRIBUTE);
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
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject.optBoolean("isIabPurpose")) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("groupId");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = jSONObjectOptJSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    map.put(strOptString3, strOptString4);
                }
            }
        }
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = this.x;
        if (viewOnKeyListenerC0119h != null && (b2 = viewOnKeyListenerC0119h.c) != null) {
            b2.i = 4;
            b2.b(1);
            b2.a(map, true, false);
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0135m.b(this.f$0);
                }
            }, 500L);
        }
    }

    public final void h() {
        RecyclerView recyclerView;
        Sequence children;
        View view;
        int iIntValue;
        Integer num;
        LinearLayout linearLayout;
        int id;
        Integer num2;
        LinearLayout linearLayout2;
        int id2;
        Integer num3;
        Button button;
        int id3;
        Integer num4;
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNull(jSONObject);
        if (jSONObject.optBoolean("IS_PARTNERS_LINK")) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (!com.onetrust.otpublishers.headless.accessibility.a.c(contextRequireContext) && (button = this.r) != null) {
                if (!this.m0 || (num4 = this.n0) == null) {
                    id3 = button.getId();
                } else {
                    Intrinsics.checkNotNull(num4);
                    id3 = num4.intValue();
                }
                button.setNextFocusUpId(id3);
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
            if (!com.onetrust.otpublishers.headless.accessibility.a.c(contextRequireContext2) && (linearLayout2 = this.A) != null) {
                if (!this.m0 || (num3 = this.n0) == null) {
                    id2 = linearLayout2.getId();
                } else {
                    Intrinsics.checkNotNull(num3);
                    id2 = num3.intValue();
                }
                linearLayout2.setNextFocusUpId(id2);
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
            if (!com.onetrust.otpublishers.headless.accessibility.a.c(contextRequireContext3) && (linearLayout = this.B) != null) {
                if (!this.m0 || (num2 = this.n0) == null) {
                    id = linearLayout.getId();
                } else {
                    Intrinsics.checkNotNull(num2);
                    id = num2.intValue();
                }
                linearLayout.setNextFocusUpId(id);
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
        if (textView.getVisibility() != 0) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.h0;
            if (gVar == null || !gVar.e || (recyclerView = this.h) == null || (children = ViewGroupKt.getChildren(recyclerView)) == null || (view = (View) SequencesKt.first(children)) == null) {
                return;
            }
            view.requestFocus();
            return;
        }
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(contextRequireContext4)) {
            if (!this.m0 || (num = this.n0) == null) {
                iIntValue = R$id.tv_category_title;
            } else {
                Intrinsics.checkNotNull(num);
                iIntValue = num.intValue();
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setNextFocusUpId(iIntValue);
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setFocusableInTouchMode(true);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setNextFocusUpId(iIntValue);
            }
        }
        TextView textView5 = this.d;
        Intrinsics.checkNotNull(textView5);
        textView5.requestFocus();
    }

    public final void i() {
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
            ViewCompat.setImportantForAccessibility(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0135m.d(view);
                }
            }, 1000L);
        }
    }

    public final void j() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3 = this.C;
        boolean z = (linearLayout3 != null && linearLayout3.getVisibility() == 0) || ((linearLayout = this.D) != null && linearLayout.getVisibility() == 0) || ((linearLayout2 = this.E) != null && linearLayout2.getVisibility() == 0);
        View view = this.F;
        if (view == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    public final boolean k() {
        if (!this.i0) {
            CheckBox checkBox = this.U;
            Intrinsics.checkNotNull(checkBox);
            if (checkBox.isChecked()) {
                return false;
            }
            d(true);
            CheckBox checkBox2 = this.U;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.V;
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
        OTLogger.a(this.a, "updateStatusForConsentCheckBox: " + z);
        d(z);
        return z;
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("m");
        try {
            TraceMachine.enterMethod(this._nr_trace, "m#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "m#onCreate", null);
        }
        super.onCreate(bundle);
        this.i = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        C0151d c0151d;
        TextView textView;
        View view;
        TextView textView2;
        View viewFindViewById = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "m#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "m#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context contextRequireContext = requireContext();
        int i2 = R$layout.ot_pc_groupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(contextRequireContext) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i2, viewGroup, false) : layoutInflater.inflate(i2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        b(viewInflate);
        this.k0 = com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext());
        e();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.e0;
        if (fVar != null && (uVar = fVar.k) != null && (c0151d = uVar.M) != null) {
            if (c0151d.f == 8 && !c0151d.g && c0151d.h.c == 8 && (textView2 = this.c) != null) {
                textView2.setNextFocusUpId(R$id.tv_category_title);
            }
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext2) != null) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment != null && (view = parentFragment.getView()) != null) {
                    viewFindViewById = view.findViewById(R$id.ot_tv_pc_navigation_layer_title);
                }
                if (viewFindViewById != null && viewFindViewById.getVisibility() == 0 && (textView = this.c) != null) {
                    textView.setNextFocusUpId(R$id.ot_tv_pc_navigation_layer_title);
                }
                e(true);
            } else {
                e(false);
            }
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        View viewFindViewById;
        int top;
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h;
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h2;
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h3;
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h4;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if ((view.getId() == R$id.tv_category_desc || view.getId() == R$id.ot_iab_legal_desc_tv) && i2 == 20) {
            if (keyEvent.getAction() == 0) {
                TextView textView = (TextView) view;
                NestedScrollView nestedScrollView = this.c0;
                if (nestedScrollView == null) {
                    return false;
                }
                CharSequence text = textView.getText();
                if (text instanceof Spannable) {
                    Spannable spannable = (Spannable) text;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(0, text.length(), ClickableSpan.class);
                    Intrinsics.checkNotNull(clickableSpanArr);
                    if (clickableSpanArr.length != 0) {
                        List<ClickableSpan> listSortedWith = ArraysKt.sortedWith(clickableSpanArr, new C0136n(spannable));
                        int selectionEnd = Selection.getSelectionEnd(text);
                        for (ClickableSpan clickableSpan : listSortedWith) {
                            int spanStart = spannable.getSpanStart(clickableSpan);
                            if (selectionEnd < 0 || spanStart > selectionEnd) {
                                Selection.setSelection(spannable, spanStart, spannable.getSpanEnd(clickableSpan));
                                Layout layout = textView.getLayout();
                                if (layout != null) {
                                    int top2 = textView.getTop() + layout.getLineBottom(layout.getLineForOffset(spanStart));
                                    NestedScrollView nestedScrollView2 = this.c0;
                                    if (nestedScrollView2 != null) {
                                        if (top2 > nestedScrollView2.getHeight() + nestedScrollView2.getScrollY()) {
                                            nestedScrollView2.smoothScrollBy(0, (top2 - (nestedScrollView2.getHeight() + nestedScrollView2.getScrollY())) + 20);
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
                int bottom = textView.getBottom();
                int height = nestedScrollView.getHeight() + nestedScrollView.getScrollY();
                if (bottom > height + 2) {
                    nestedScrollView.smoothScrollBy(0, RangesKt.coerceAtMost(nestedScrollView.getHeight() / 2, bottom - height));
                    return true;
                }
                int size = this.d0.size();
                for (int iIndexOf = this.d0.indexOf(textView) + 1; iIndexOf < size; iIndexOf++) {
                    View view2 = this.d0.get(iIndexOf);
                    Intrinsics.checkNotNullExpressionValue(view2, "get(...)");
                    View view3 = view2;
                    View view4 = this.j0;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                        view4 = null;
                    }
                    if (!Intrinsics.areEqual(view3, view4) && view3.getVisibility() == 0 && view3.isFocusable()) {
                        ViewParent parent = view3.getParent();
                        if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getVisibility() == 0) {
                            view3.requestFocus();
                            return true;
                        }
                    }
                }
                if (this.m0) {
                    ViewOnKeyListenerC0119h viewOnKeyListenerC0119h5 = this.x;
                    if (viewOnKeyListenerC0119h5 != null) {
                        viewOnKeyListenerC0119h5.d();
                    }
                    int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                    if (iC == -1) {
                        iC = R$id.tv_btn_confirm;
                    }
                    View rootView = textView.getRootView();
                    if (rootView != null && (viewFindViewById = rootView.findViewById(iC)) != null && viewFindViewById.getVisibility() == 0) {
                        viewFindViewById.requestFocus();
                        return true;
                    }
                }
                textView.setNextFocusDownId(textView.getId());
            }
            return true;
        }
        if ((view.getId() == R$id.tv_category_desc || view.getId() == R$id.ot_iab_legal_desc_tv) && i2 == 19) {
            if (keyEvent.getAction() != 0) {
                return true;
            }
            TextView textView2 = (TextView) view;
            CharSequence text2 = textView2.getText();
            if (text2 instanceof Spannable) {
                Spannable spannable2 = (Spannable) text2;
                ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannable2.getSpans(0, text2.length(), ClickableSpan.class);
                Intrinsics.checkNotNull(clickableSpanArr2);
                if (clickableSpanArr2.length != 0) {
                    List<ClickableSpan> listSortedWith2 = ArraysKt.sortedWith(clickableSpanArr2, new C0137o(spannable2));
                    int selectionStart = Selection.getSelectionStart(text2);
                    if (selectionStart > 0) {
                        for (ClickableSpan clickableSpan2 : listSortedWith2) {
                            int spanStart2 = spannable2.getSpanStart(clickableSpan2);
                            if (spanStart2 < selectionStart) {
                                Selection.setSelection(spannable2, spanStart2, spannable2.getSpanEnd(clickableSpan2));
                                Layout layout2 = textView2.getLayout();
                                if (layout2 != null) {
                                    int top3 = textView2.getTop() + layout2.getLineTop(layout2.getLineForOffset(spanStart2));
                                    NestedScrollView nestedScrollView3 = this.c0;
                                    if (nestedScrollView3 != null && top3 < nestedScrollView3.getScrollY()) {
                                        nestedScrollView3.smoothScrollBy(0, (top3 - nestedScrollView3.getScrollY()) - 20);
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
            NestedScrollView nestedScrollView4 = this.c0;
            if (nestedScrollView4 == null || (top = textView2.getTop()) >= nestedScrollView4.getScrollY()) {
                return false;
            }
            nestedScrollView4.smoothScrollBy(0, -RangesKt.coerceAtMost(nestedScrollView4.getHeight() / 2, nestedScrollView4.getScrollY() - top));
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 22) {
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h6 = this.x;
            if (viewOnKeyListenerC0119h6 != null) {
                viewOnKeyListenerC0119h6.c(22);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24) {
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h7 = this.x;
            if (viewOnKeyListenerC0119h7 != null) {
                viewOnKeyListenerC0119h7.c(24);
            }
            return true;
        }
        if (this.i0) {
            if (view.getId() == R$id.tv_sg_card_on && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
                CheckBox checkBox = this.S;
                Intrinsics.checkNotNull(checkBox);
                boolean z = !checkBox.isChecked();
                CheckBox checkBox2 = this.S;
                if (checkBox2 != null) {
                    checkBox2.setChecked(z);
                }
                d(z);
                TextView textView3 = this.f;
                Intrinsics.checkNotNull(textView3);
                ViewCompat.setAccessibilityDelegate(textView3, new C0138p(z));
            } else if (view.getId() == R$id.tv_sg_card_off && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
                CheckBox checkBox3 = this.T;
                if (checkBox3 != null) {
                    Intrinsics.checkNotNull(checkBox3);
                    checkBox3.setChecked(!checkBox3.isChecked());
                }
                TextView textView4 = this.g;
                Intrinsics.checkNotNull(textView4);
                ViewCompat.setAccessibilityDelegate(textView4, new C0139q(this));
            }
            TextView textView5 = this.f;
            if (textView5 != null) {
                textView5.sendAccessibilityEvent(2048);
            }
        } else {
            if (view.getId() == R$id.tv_sg_card_on && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
                CheckBox checkBox4 = this.U;
                Intrinsics.checkNotNull(checkBox4);
                if (!checkBox4.isChecked()) {
                    d(true);
                    CheckBox checkBox5 = this.U;
                    if (checkBox5 != null) {
                        checkBox5.setChecked(true);
                    }
                    CheckBox checkBox6 = this.V;
                    if (checkBox6 != null) {
                        checkBox6.setChecked(false);
                    }
                }
            } else if (view.getId() == R$id.tv_sg_card_off && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
                CheckBox checkBox7 = this.V;
                Intrinsics.checkNotNull(checkBox7);
                if (!checkBox7.isChecked()) {
                    d(false);
                    CheckBox checkBox8 = this.U;
                    if (checkBox8 != null) {
                        checkBox8.setChecked(false);
                    }
                    CheckBox checkBox9 = this.V;
                    if (checkBox9 != null) {
                        checkBox9.setChecked(true);
                    }
                }
            }
            TextView textView6 = this.f;
            Intrinsics.checkNotNull(textView6);
            ViewCompat.setAccessibilityDelegate(textView6, new r(this));
            TextView textView7 = this.g;
            Intrinsics.checkNotNull(textView7);
            ViewCompat.setAccessibilityDelegate(textView7, new C0140s(this));
            TextView textView8 = this.f;
            Intrinsics.checkNotNull(textView8);
            textView8.sendAccessibilityEvent(2048);
        }
        if (view.getId() == R$id.list_of_partners_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            g();
        }
        if (view.getId() == R$id.list_of_policy_link_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                ViewOnFocusChangeListenerC0134l viewOnFocusChangeListenerC0134l = new ViewOnFocusChangeListenerC0134l();
                viewOnFocusChangeListenerC0134l.g = this.e0;
                JSONObject jSONObject = this.u;
                if (jSONObject != null) {
                    Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                    boolean z2 = viewOnFocusChangeListenerC0134l.f != null;
                    viewOnFocusChangeListenerC0134l.f = jSONObject;
                    if (z2) {
                        viewOnFocusChangeListenerC0134l.a();
                    }
                }
                viewOnFocusChangeListenerC0134l.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            }
            return true;
        }
        if (i2 == 4 && keyEvent.getAction() == 1) {
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h8 = this.x;
            if (viewOnKeyListenerC0119h8 != null) {
                viewOnKeyListenerC0119h8.c(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24) {
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h9 = this.x;
            if (viewOnKeyListenerC0119h9 != null) {
                viewOnKeyListenerC0119h9.c(24);
            }
            return true;
        }
        if (view.getId() == R$id.ot_iab_legal_desc_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24 && (viewOnKeyListenerC0119h4 = this.x) != null) {
            viewOnKeyListenerC0119h4.c(24);
        }
        if (view.getId() == R$id.tv_category_desc && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24) {
            ViewOnKeyListenerC0119h viewOnKeyListenerC0119h10 = this.x;
            if (viewOnKeyListenerC0119h10 != null) {
                viewOnKeyListenerC0119h10.c(24);
            }
            return true;
        }
        if (view.getId() == R$id.tv_category_title && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24 && (viewOnKeyListenerC0119h3 = this.x) != null) {
            viewOnKeyListenerC0119h3.c(24);
        }
        if (view.getId() == R$id.tv_btn_google_vendor && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21 && (viewOnKeyListenerC0119h2 = this.x) != null) {
            viewOnKeyListenerC0119h2.c(18);
        }
        if (view.getId() == R$id.tv_btn_iab_vendor && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21 && (viewOnKeyListenerC0119h = this.x) != null) {
            viewOnKeyListenerC0119h.c(17);
        }
        if (view.getId() == R$id.list_of_sdks_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            f();
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 26 || !Intrinsics.areEqual(view, this.l0)) {
            return false;
        }
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h11 = this.x;
        if (viewOnKeyListenerC0119h11 != null) {
            viewOnKeyListenerC0119h11.c(26);
        }
        return true;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, this.i);
        d();
        c();
        if (this.m0) {
            int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
            View view2 = this.l0;
            if (view2 == null) {
                return;
            }
            if (iC == -1) {
                iC = R$id.tv_btn_confirm;
            }
            view2.setNextFocusDownId(iC);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        C0150c c0150c;
        C0150c c0150c2;
        C0150c c0150c3;
        C0150c c0150c4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.f0;
        if (uVar == null || (c2 = uVar.y) == null || (str2 = c2.c) == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.f0;
            str = (uVar2 == null || (c3 = uVar2.y) == null) ? null : c3.c;
            Intrinsics.checkNotNull(str);
        }
        if (view.getId() == R$id.tv_sg_card_on) {
            if (z) {
                CheckBox checkBox = this.U;
                if (checkBox != null) {
                    checkBox.setImportantForAccessibility(1);
                }
                CheckBox checkBox2 = this.S;
                if (checkBox2 != null) {
                    checkBox2.setImportantForAccessibility(1);
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.f0;
                String str3 = (uVar3 == null || (c0150c4 = uVar3.L) == null) ? null : c0150c4.j;
                Intrinsics.checkNotNull(str3);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.f0;
                String str4 = (uVar4 == null || (c0150c3 = uVar4.L) == null) ? null : c0150c3.i;
                Intrinsics.checkNotNull(str4);
                a(str3, str4);
            } else {
                CheckBox checkBox3 = this.U;
                if (checkBox3 != null) {
                    checkBox3.setImportantForAccessibility(2);
                }
                CheckBox checkBox4 = this.S;
                if (checkBox4 != null) {
                    checkBox4.setImportantForAccessibility(2);
                }
                a(str, this.W);
            }
        }
        if (view.getId() == R$id.tv_sg_card_off) {
            if (z) {
                CheckBox checkBox5 = this.V;
                if (checkBox5 != null) {
                    checkBox5.setImportantForAccessibility(1);
                }
                CheckBox checkBox6 = this.T;
                if (checkBox6 != null) {
                    checkBox6.setImportantForAccessibility(1);
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.f0;
                String str5 = (uVar5 == null || (c0150c2 = uVar5.L) == null) ? null : c0150c2.j;
                Intrinsics.checkNotNull(str5);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = this.f0;
                String str6 = (uVar6 == null || (c0150c = uVar6.L) == null) ? null : c0150c.i;
                Intrinsics.checkNotNull(str6);
                b(str5, str6);
            } else {
                CheckBox checkBox7 = this.V;
                if (checkBox7 != null) {
                    checkBox7.setImportantForAccessibility(2);
                }
                CheckBox checkBox8 = this.T;
                if (checkBox8 != null) {
                    checkBox8.setImportantForAccessibility(2);
                }
                b(str, this.W);
            }
        }
        if (view.getId() == R$id.list_of_partners_tv) {
            Button button = this.I;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = this.f0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, uVar7 != null ? uVar7.L : null);
        }
        if (view.getId() == R$id.list_of_policy_link_tv) {
            Button button2 = this.J;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = this.f0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button2, uVar8 != null ? uVar8.L : null);
        }
        if (view.getId() == R$id.list_of_sdks_tv) {
            Button button3 = this.K;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = this.f0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button3, uVar9 != null ? uVar9.L : null);
        }
        if (view.getId() == R$id.tv_btn_google_vendor) {
            Button button4 = this.s;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar10 = this.f0;
            C0150c c0150c5 = uVar10 != null ? uVar10.L : null;
            Intrinsics.checkNotNull(c0150c5);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button4, c0150c5);
        }
        if (view.getId() == R$id.tv_btn_iab_vendor) {
            Button button5 = this.r;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar11 = this.f0;
            C0150c c0150c6 = uVar11 != null ? uVar11.L : null;
            Intrinsics.checkNotNull(c0150c6);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button5, c0150c6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    public final boolean a(View view) {
        TextView textView;
        View view2;
        TextView textView2;
        TextView textView3;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        View view3 = null;
        if (com.onetrust.otpublishers.headless.accessibility.a.a(context) != null) {
            Context context2 = this.i;
            Intrinsics.checkNotNull(context2);
            if (!com.onetrust.otpublishers.headless.accessibility.a.c(context2)) {
                Context context3 = this.i;
                Intrinsics.checkNotNull(context3);
                if (!com.onetrust.otpublishers.headless.accessibility.a.e(context3)) {
                    View view4 = this.j0;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                    } else {
                        view3 = view4;
                    }
                    view3.setVisibility(8);
                    if ((view instanceof TextView) && !this.m0) {
                        TextView textView4 = (TextView) view;
                        if ((textView4.getId() == R$id.tv_category_desc || textView4.getId() == R$id.ot_iab_legal_desc_tv) && (textView3 = this.d) != null) {
                            textView3.setNextFocusDownId(R$id.tv_category_desc);
                        }
                    }
                }
            } else if (view instanceof TextView) {
                textView = (TextView) view;
                if (textView.getId() != R$id.tv_category_desc || textView.getId() == R$id.ot_iab_legal_desc_tv) {
                    OTLogger.a(this.b, this.a + "Skipping focus lock because content is scrollable");
                    view2 = this.j0;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                    } else {
                        view3 = view2;
                    }
                    view3.setVisibility(0);
                    textView2 = this.d;
                    if (textView2 != null) {
                        textView2.setNextFocusDownId(R$id.pc_groupdetail_bottom_spacer);
                    }
                    return true;
                }
            }
        } else if (view instanceof TextView) {
            textView = (TextView) view;
            if (textView.getId() != R$id.tv_category_desc) {
            }
            OTLogger.a(this.b, this.a + "Skipping focus lock because content is scrollable");
            view2 = this.j0;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
            } else {
                view3 = view2;
            }
            view3.setVisibility(0);
            textView2 = this.d;
            if (textView2 != null) {
                textView2.setNextFocusDownId(R$id.pc_groupdetail_bottom_spacer);
            }
            return true;
        }
        return (view instanceof RecyclerView) || c(view);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0167  */
    /* JADX WARN: Code duplicated, block: B:73:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:77:0x0179  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    public final void e() {
        boolean z;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA;
        JSONObject jSONObject;
        String strOptString;
        TextView textView;
        String str;
        String strOptString2;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        CheckBox checkBox;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar;
        ViewOnKeyListenerC0135m viewOnKeyListenerC0135m;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar;
        TextView textView2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarF;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarP;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarF2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarP2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cN;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.onetrust.otpublishers.headless.cmp.ui.tv.d.b(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.e0;
        Intrinsics.checkNotNull(fVar);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(contextRequireContext2, jSONObject2, fVar);
        String strL = null;
        this.g0 = fVarA != null ? fVarA.a() : null;
        JSONObject jSONObject3 = this.u;
        this.h0 = jSONObject3 != null ? com.onetrust.otpublishers.headless.cmp.g.a(jSONObject3) : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.e0;
        if (fVar2 == null || !fVar2.d()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = this.e0;
            String strH = (fVar3 == null || (tVarA = fVar3.a()) == null) ? null : tVarA.h();
            if (strH == null || strH.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        this.i0 = z;
        Context contextRequireContext3 = requireContext();
        TextView textView3 = this.c;
        Intrinsics.checkNotNull(textView3);
        JSONObject jSONObject4 = this.u;
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(contextRequireContext3, textView3, jSONObject4 != null ? jSONObject4.optString("groupName") : null, this.k0);
        try {
            JSONObject jSONObject5 = this.u;
            String strOptString3 = jSONObject5 != null ? jSONObject5.optString("vendorsLinkedInfo") : null;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                Context contextRequireContext4 = requireContext();
                TextView textView4 = this.b0;
                Intrinsics.checkNotNull(textView4);
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(contextRequireContext4, textView4, strOptString3, this.k0);
                TextView textView5 = this.b0;
                Intrinsics.checkNotNull(textView5);
                textView5.setVisibility(0);
                TextView textView6 = this.b0;
                Intrinsics.checkNotNull(textView6);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2 = this.g0;
                textView6.setTextColor(Color.parseColor((tVar2 == null || (cN = tVar2.n()) == null) ? null : cN.c()));
            } else {
                TextView textView7 = this.b0;
                Intrinsics.checkNotNull(textView7);
                textView7.setVisibility(8);
            }
        } catch (JSONException e2) {
            OTLogger.c(this.a, "json exception on vendor count calculation" + e2.getMessage());
        }
        TextView textView8 = this.f;
        Intrinsics.checkNotNull(textView8);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar3 = this.g0;
        textView8.setText(tVar3 != null ? tVar3.a() : null);
        TextView textView9 = this.g;
        Intrinsics.checkNotNull(textView9);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar4 = this.g0;
        textView9.setText(tVar4 != null ? tVar4.g() : null);
        TextView textView10 = this.j;
        Intrinsics.checkNotNull(textView10);
        textView10.setVisibility(8);
        TextView textView11 = this.d;
        Intrinsics.checkNotNull(textView11);
        textView11.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.h0;
        Boolean boolValueOf = gVar != null ? Boolean.valueOf(gVar.g()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject jSONObject6 = this.u;
            Intrinsics.checkNotNull(jSONObject6);
            if (!com.onetrust.otpublishers.headless.Internal.d.a(jSONObject6.optString("descriptionLegal"))) {
                TextView textView12 = this.j;
                Intrinsics.checkNotNull(textView12);
                textView12.setVisibility(0);
                Context contextRequireContext5 = requireContext();
                TextView textView13 = this.j;
                Intrinsics.checkNotNull(textView13);
                JSONObject jSONObject7 = this.u;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(contextRequireContext5, textView13, jSONObject7 != null ? jSONObject7.optString("descriptionLegal") : null, this.k0);
            } else {
                jSONObject = this.u;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("groupDescription");
                } else {
                    strOptString = null;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                    TextView textView14 = this.d;
                    Intrinsics.checkNotNull(textView14);
                    textView14.setVisibility(0);
                }
                Context contextRequireContext6 = requireContext();
                TextView textView15 = this.d;
                Intrinsics.checkNotNull(textView15);
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(contextRequireContext6, textView15, strOptString, this.k0);
                textView = this.d;
                if (textView != null) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        } else {
            jSONObject = this.u;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("groupDescription");
            } else {
                strOptString = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                TextView textView16 = this.d;
                Intrinsics.checkNotNull(textView16);
                textView16.setVisibility(0);
            }
            Context contextRequireContext7 = requireContext();
            TextView textView17 = this.d;
            Intrinsics.checkNotNull(textView17);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(contextRequireContext7, textView17, strOptString, this.k0);
            textView = this.d;
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        Button button = this.I;
        Intrinsics.checkNotNull(button);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar5 = this.g0;
        button.setText((tVar5 == null || (lVarP2 = tVar5.p()) == null || (cB4 = lVarP2.b()) == null) ? null : cB4.b());
        Button button2 = this.J;
        Intrinsics.checkNotNull(button2);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar6 = this.g0;
        button2.setText((tVar6 == null || (lVarF2 = tVar6.f()) == null || (cB3 = lVarF2.b()) == null) ? null : cB3.b());
        LinearLayout linearLayout = this.C;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.D;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar2 = this.h0;
        Boolean boolValueOf2 = gVar2 != null ? Boolean.valueOf(gVar2.g()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar7 = this.g0;
            String strB = (tVar7 == null || (lVarP = tVar7.p()) == null || (cB2 = lVarP.b()) == null) ? null : cB2.b();
            if (strB != null && strB.length() != 0) {
                LinearLayout linearLayout3 = this.C;
                Intrinsics.checkNotNull(linearLayout3);
                linearLayout3.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar3 = this.h0;
        Boolean boolValueOf3 = gVar3 != null ? Boolean.valueOf(gVar3.b()) : null;
        Intrinsics.checkNotNull(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar8 = this.g0;
            String strB2 = (tVar8 == null || (lVarF = tVar8.f()) == null || (cB = lVarF.b()) == null) ? null : cB.b();
            if (strB2 != null && strB2.length() != 0) {
                LinearLayout linearLayout4 = this.D;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.setVisibility(0);
            }
        }
        j();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.f0;
        Intrinsics.checkNotNull(uVar);
        String str3 = uVar.a;
        Intrinsics.checkNotNull(str3);
        this.W = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str3);
        String str4 = uVar.y.c;
        String str5 = "#696969";
        if (str4 == null || str4.length() <= 0) {
            str = "#696969";
        } else {
            str = uVar.y.c;
            Intrinsics.checkNotNull(str);
        }
        TextView textView18 = this.d;
        if (textView18 != null) {
            textView18.setTextColor(Color.parseColor(str));
        }
        TextView textView19 = this.c;
        if (textView19 != null) {
            textView19.setTextColor(Color.parseColor(str));
        }
        LinearLayout linearLayout5 = this.v;
        if (linearLayout5 != null) {
            linearLayout5.setBackgroundColor(Color.parseColor(this.W));
        }
        View view = this.z;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor(str));
        }
        View view2 = this.F;
        if (view2 != null) {
            view2.setBackgroundColor(Color.parseColor(str));
        }
        TextView textView20 = this.e;
        if (textView20 != null) {
            textView20.setTextColor(Color.parseColor(str));
        }
        TextView textView21 = this.j;
        if (textView21 != null) {
            textView21.setTextColor(Color.parseColor(str));
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, this.I, uVar.L);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, this.J, uVar.L);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, this.K, uVar.L);
        a(str, this.W);
        b(str, this.W);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        JSONObject jSONObject8 = this.u;
        Intrinsics.checkNotNull(jSONObject8);
        if (oTPublishersHeadlessSDK2.getPurposeConsentLocal(jSONObject8.optString("groupId")) == 1) {
            CheckBox checkBox2 = this.U;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.V;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
        } else {
            CheckBox checkBox4 = this.V;
            Intrinsics.checkNotNull(checkBox4);
            checkBox4.setChecked(true);
            CheckBox checkBox5 = this.U;
            Intrinsics.checkNotNull(checkBox5);
            checkBox5.setChecked(false);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar4 = this.h0;
        Intrinsics.checkNotNull(gVar4);
        a(gVar4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar5 = this.h0;
        Intrinsics.checkNotNull(gVar5);
        if (gVar5.f()) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.f0;
            Intrinsics.checkNotNull(uVar2);
            LinearLayout linearLayout6 = this.A;
            Intrinsics.checkNotNull(linearLayout6);
            linearLayout6.setVisibility(8);
            LinearLayout linearLayout7 = this.B;
            Intrinsics.checkNotNull(linearLayout7);
            linearLayout7.setVisibility(8);
            String str6 = uVar2.H.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                TextView textView22 = this.R;
                if (textView22 != null) {
                    textView22.setVisibility(0);
                }
                TextView textView23 = this.R;
                if (textView23 != null) {
                    textView23.setText(str6);
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar9 = this.g0;
                String str7 = (tVar9 == null || (c2 = tVar9.m) == null) ? null : c2.c;
                if (str7 != null && str7.length() != 0) {
                    str5 = str7;
                }
                TextView textView24 = this.R;
                if (textView24 != null) {
                    textView24.setTextColor(Color.parseColor(str5));
                }
                TextView textView25 = this.R;
                if (textView25 != null) {
                    textView25.setFocusableInTouchMode(true);
                }
                TextView textView26 = this.R;
                if (textView26 != null) {
                    textView26.setFocusable(true);
                }
                TextView textView27 = this.R;
                if (textView27 != null) {
                    textView27.setImportantForAccessibility(1);
                }
            }
        } else {
            Intrinsics.checkNotNull(this.h0);
            JSONObject jSONObject9 = this.u;
            boolean zOptBoolean = jSONObject9 != null ? jSONObject9.optBoolean("isAlertNotice") : false;
            if (this.i0 && !zOptBoolean) {
                OTLogger.a(this.a, 3, "Showing Consent Toggle UI");
                CheckBox checkBox6 = this.U;
                if (checkBox6 != null) {
                    checkBox6.setVisibility(8);
                }
                CheckBox checkBox7 = this.V;
                if (checkBox7 != null) {
                    checkBox7.setVisibility(8);
                }
                TextView textView28 = this.f;
                if (textView28 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar4 = this.e0;
                    if (fVar4 != null && fVar4.b) {
                        str2 = fVar4.c;
                    } else {
                        str2 = (fVar4 == null || (tVar = fVar4.l) == null) ? null : tVar.h;
                    }
                    textView28.setText(str2);
                }
                TextView textView29 = this.g;
                if (textView29 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar5 = this.e0;
                    textView29.setText(fVar5 != null ? fVar5.d : null);
                }
                JSONObject jSONObject10 = this.u;
                String strOptString4 = jSONObject10 != null ? jSONObject10.optString("groupId") : null;
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
                Integer numValueOf = oTPublishersHeadlessSDK3 != null ? Integer.valueOf(oTPublishersHeadlessSDK3.getPurposeLegitInterestLocal(strOptString4)) : null;
                JSONObject jSONObject11 = this.u;
                int i2 = (jSONObject11 == null || !jSONObject11.has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) || jSONObject11.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1) <= -1) ? 8 : 0;
                LinearLayout linearLayout8 = this.B;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(i2);
                }
                CheckBox checkBox8 = this.T;
                if (checkBox8 != null) {
                    checkBox8.setVisibility(i2);
                }
                CheckBox checkBox9 = this.S;
                if (checkBox9 != null) {
                    checkBox9.setVisibility(0);
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (i2 == 0 && (checkBox = this.T) != null) {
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
        TextView textView30 = this.e;
        if (textView30 != null) {
            textView30.setVisibility(8);
        }
        View view3 = this.z;
        Intrinsics.checkNotNull(view3);
        LinearLayout linearLayout9 = this.C;
        Integer numValueOf2 = linearLayout9 != null ? Integer.valueOf(linearLayout9.getVisibility()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        view3.setVisibility(numValueOf2.intValue());
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar6 = this.h0;
        Intrinsics.checkNotNull(gVar6);
        if (gVar6.d()) {
            JSONObject jSONObject13 = this.u;
            Intrinsics.checkNotNull(jSONObject13);
            JSONArray jSONArrayOptJSONArray = jSONObject13.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                Context contextRequireContext8 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.k;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK4);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar6 = this.e0;
                Intrinsics.checkNotNull(fVar6);
                viewOnKeyListenerC0135m = this;
                cVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c(jSONArrayOptJSONArray, contextRequireContext8, oTPublishersHeadlessSDK4, viewOnKeyListenerC0135m, fVar6, com.onetrust.otpublishers.headless.cmp.ui.tv.a.c(), this.m0, 128);
            } else {
                viewOnKeyListenerC0135m = this;
                cVar = null;
            }
            viewOnKeyListenerC0135m.y = cVar;
            RecyclerView recyclerView = viewOnKeyListenerC0135m.h;
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setAdapter(viewOnKeyListenerC0135m.y);
            TextView textView31 = viewOnKeyListenerC0135m.e;
            Intrinsics.checkNotNull(textView31);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar7 = viewOnKeyListenerC0135m.e0;
            if (fVar7 != null && (tVarA2 = fVar7.a()) != null) {
                strL = tVarA2.l();
            }
            textView31.setText(strL);
            if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(viewOnKeyListenerC0135m.requireContext()) && (textView2 = viewOnKeyListenerC0135m.e) != null) {
                textView2.setTextAlignment(5);
            }
            TextView textView32 = viewOnKeyListenerC0135m.e;
            Intrinsics.checkNotNull(textView32);
            textView32.setVisibility(0);
            View view4 = viewOnKeyListenerC0135m.z;
            Intrinsics.checkNotNull(view4);
            view4.setVisibility(0);
            return;
        }
        View view5 = this.z;
        Intrinsics.checkNotNull(view5);
        view5.setVisibility(8);
        RecyclerView recyclerView2 = this.h;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setVisibility(8);
    }

    public final void b(View view) {
        this.c0 = view.findViewById(R$id.grp_detail_scrollview);
        this.G = (LinearLayout) view.findViewById(R$id.tv_dsid_layout);
        this.l = (TextView) view.findViewById(R$id.tv_dsid_title);
        this.m = (TextView) view.findViewById(R$id.tv_dsid);
        this.n = (TextView) view.findViewById(R$id.tv_timestamp_title);
        this.o = (TextView) view.findViewById(R$id.tv_timestamp);
        this.p = (TextView) view.findViewById(R$id.tv_dsid_description);
        this.q = view.findViewById(R$id.tv_dsid_divider);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.tv_grp_detail_lyt);
        this.v = linearLayout;
        View view2 = null;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(this.m0 ? 0 : getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary));
            }
            linearLayout.setLayoutParams(marginLayoutParams);
        }
        ArrayList<View> arrayList = this.d0;
        LinearLayout linearLayout2 = this.v;
        Intrinsics.checkNotNull(linearLayout2);
        arrayList.add(linearLayout2);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R$id.ot_tv_pc_detail_parent_lyt);
        ArrayList<View> arrayList2 = this.d0;
        Intrinsics.checkNotNull(relativeLayout);
        arrayList2.add(relativeLayout);
        TextView textView = (TextView) view.findViewById(R$id.tv_category_title);
        this.c = textView;
        ArrayList<View> arrayList3 = this.d0;
        Intrinsics.checkNotNull(textView);
        arrayList3.add(textView);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_vendor_count);
        this.b0 = textView2;
        ArrayList<View> arrayList4 = this.d0;
        Intrinsics.checkNotNull(textView2);
        arrayList4.add(textView2);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R$id.tv_partners_layout);
        this.H = linearLayout3;
        ArrayList<View> arrayList5 = this.d0;
        Intrinsics.checkNotNull(linearLayout3);
        arrayList5.add(linearLayout3);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_vl_desc);
        this.t = textView3;
        ArrayList<View> arrayList6 = this.d0;
        Intrinsics.checkNotNull(textView3);
        arrayList6.add(textView3);
        Button button = (Button) view.findViewById(R$id.tv_btn_iab_vendor);
        this.r = button;
        ArrayList<View> arrayList7 = this.d0;
        Intrinsics.checkNotNull(button);
        arrayList7.add(button);
        ImageView imageView = (ImageView) view.findViewById(R$id.ot_iab_vendor_arrow_right);
        this.M = imageView;
        ArrayList<View> arrayList8 = this.d0;
        Intrinsics.checkNotNull(imageView);
        arrayList8.add(imageView);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R$id.ot_google_vendor_layout);
        this.L = linearLayout4;
        ArrayList<View> arrayList9 = this.d0;
        Intrinsics.checkNotNull(linearLayout4);
        arrayList9.add(linearLayout4);
        Button button2 = (Button) view.findViewById(R$id.tv_btn_google_vendor);
        this.s = button2;
        ArrayList<View> arrayList10 = this.d0;
        Intrinsics.checkNotNull(button2);
        arrayList10.add(button2);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.tv_btn_google_vendor_arrow);
        this.N = imageView2;
        ArrayList<View> arrayList11 = this.d0;
        Intrinsics.checkNotNull(imageView2);
        arrayList11.add(imageView2);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R$id.tv_sg_card_on);
        this.A = linearLayout5;
        ArrayList<View> arrayList12 = this.d0;
        Intrinsics.checkNotNull(linearLayout5);
        arrayList12.add(linearLayout5);
        TextView textView4 = (TextView) view.findViewById(R$id.group_status_on_tv);
        this.f = textView4;
        ArrayList<View> arrayList13 = this.d0;
        Intrinsics.checkNotNull(textView4);
        arrayList13.add(textView4);
        TextView textView5 = (TextView) view.findViewById(R$id.always_active_status_iab);
        this.R = textView5;
        ArrayList<View> arrayList14 = this.d0;
        Intrinsics.checkNotNull(textView5);
        arrayList14.add(textView5);
        CheckBox checkBox = (CheckBox) view.findViewById(R$id.tv_consent_cb);
        this.S = checkBox;
        ArrayList<View> arrayList15 = this.d0;
        Intrinsics.checkNotNull(checkBox);
        arrayList15.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(R$id.tv_consent_on_cb);
        this.U = checkBox2;
        ArrayList<View> arrayList16 = this.d0;
        Intrinsics.checkNotNull(checkBox2);
        arrayList16.add(checkBox2);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R$id.tv_sg_card_off);
        this.B = linearLayout6;
        ArrayList<View> arrayList17 = this.d0;
        Intrinsics.checkNotNull(linearLayout6);
        arrayList17.add(linearLayout6);
        TextView textView6 = (TextView) view.findViewById(R$id.group_status_off_tv);
        this.g = textView6;
        ArrayList<View> arrayList18 = this.d0;
        Intrinsics.checkNotNull(textView6);
        arrayList18.add(textView6);
        CheckBox checkBox3 = (CheckBox) view.findViewById(R$id.tv_li_cb);
        this.T = checkBox3;
        ArrayList<View> arrayList19 = this.d0;
        Intrinsics.checkNotNull(checkBox3);
        arrayList19.add(checkBox3);
        CheckBox checkBox4 = (CheckBox) view.findViewById(R$id.tv_consent_off_cb);
        this.V = checkBox4;
        ArrayList<View> arrayList20 = this.d0;
        Intrinsics.checkNotNull(checkBox4);
        arrayList20.add(checkBox4);
        TextView textView7 = (TextView) view.findViewById(R$id.tv_category_desc);
        this.d = textView7;
        ArrayList<View> arrayList21 = this.d0;
        Intrinsics.checkNotNull(textView7);
        arrayList21.add(textView7);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(R$id.tv_qr_code);
        this.Y = linearLayout7;
        ArrayList<View> arrayList22 = this.d0;
        Intrinsics.checkNotNull(linearLayout7);
        arrayList22.add(linearLayout7);
        View viewFindViewById = view.findViewById(R$id.ot_qr_code_tv_div);
        this.a0 = viewFindViewById;
        ArrayList<View> arrayList23 = this.d0;
        Intrinsics.checkNotNull(viewFindViewById);
        arrayList23.add(viewFindViewById);
        TextView textView8 = (TextView) view.findViewById(R$id.tv_qr_code_text);
        this.Z = textView8;
        ArrayList<View> arrayList24 = this.d0;
        Intrinsics.checkNotNull(textView8);
        arrayList24.add(textView8);
        ImageView imageView3 = (ImageView) view.findViewById(R$id.qrcode_img_tv);
        this.X = imageView3;
        ArrayList<View> arrayList25 = this.d0;
        Intrinsics.checkNotNull(imageView3);
        arrayList25.add(imageView3);
        this.F = view.findViewById(R$id.ot_desc_buttons_divider);
        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(R$id.card_list_of_partners);
        this.C = linearLayout8;
        ArrayList<View> arrayList26 = this.d0;
        Intrinsics.checkNotNull(linearLayout8);
        arrayList26.add(linearLayout8);
        Button button3 = (Button) view.findViewById(R$id.list_of_partners_tv);
        this.I = button3;
        ArrayList<View> arrayList27 = this.d0;
        Intrinsics.checkNotNull(button3);
        arrayList27.add(button3);
        ImageView imageView4 = (ImageView) view.findViewById(R$id.ot_list_of_partners_arrow);
        this.O = imageView4;
        ArrayList<View> arrayList28 = this.d0;
        Intrinsics.checkNotNull(imageView4);
        arrayList28.add(imageView4);
        LinearLayout linearLayout9 = (LinearLayout) view.findViewById(R$id.card_list_of_policy_link);
        this.D = linearLayout9;
        ArrayList<View> arrayList29 = this.d0;
        Intrinsics.checkNotNull(linearLayout9);
        arrayList29.add(linearLayout9);
        Button button4 = (Button) view.findViewById(R$id.list_of_policy_link_tv);
        this.J = button4;
        ArrayList<View> arrayList30 = this.d0;
        Intrinsics.checkNotNull(button4);
        arrayList30.add(button4);
        ImageView imageView5 = (ImageView) view.findViewById(R$id.ot_list_of_policy_arrow);
        this.P = imageView5;
        ArrayList<View> arrayList31 = this.d0;
        Intrinsics.checkNotNull(imageView5);
        arrayList31.add(imageView5);
        LinearLayout linearLayout10 = (LinearLayout) view.findViewById(R$id.card_list_of_sdks);
        this.E = linearLayout10;
        ArrayList<View> arrayList32 = this.d0;
        Intrinsics.checkNotNull(linearLayout10);
        arrayList32.add(linearLayout10);
        Button button5 = (Button) view.findViewById(R$id.list_of_sdks_tv);
        this.K = button5;
        ArrayList<View> arrayList33 = this.d0;
        Intrinsics.checkNotNull(button5);
        arrayList33.add(button5);
        ImageView imageView6 = (ImageView) view.findViewById(R$id.ot_sdk_list_arrow);
        this.Q = imageView6;
        ArrayList<View> arrayList34 = this.d0;
        Intrinsics.checkNotNull(imageView6);
        arrayList34.add(imageView6);
        View viewFindViewById2 = view.findViewById(R$id.ot_grp_dtl_sg_div);
        this.z = viewFindViewById2;
        ArrayList<View> arrayList35 = this.d0;
        Intrinsics.checkNotNull(viewFindViewById2);
        arrayList35.add(viewFindViewById2);
        TextView textView9 = (TextView) view.findViewById(R$id.subgroup_list_title);
        this.e = textView9;
        ArrayList<View> arrayList36 = this.d0;
        Intrinsics.checkNotNull(textView9);
        arrayList36.add(textView9);
        View view3 = (RecyclerView) view.findViewById(R$id.tv_subgroup_list);
        this.h = view3;
        ArrayList<View> arrayList37 = this.d0;
        Intrinsics.checkNotNull(view3);
        arrayList37.add(view3);
        TextView textView10 = (TextView) view.findViewById(R$id.ot_iab_legal_desc_tv);
        this.j = textView10;
        ArrayList<View> arrayList38 = this.d0;
        Intrinsics.checkNotNull(textView10);
        arrayList38.add(textView10);
        View viewFindViewById3 = view.findViewById(R$id.pc_groupdetail_bottom_spacer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.j0 = viewFindViewById3;
        ArrayList<View> arrayList39 = this.d0;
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
        checkBox5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ViewOnKeyListenerC0135m.a(this.f$0, compoundButton, z);
            }
        });
        LinearLayout linearLayout11 = this.A;
        Intrinsics.checkNotNull(linearLayout11);
        linearLayout11.setOnKeyListener(this);
        LinearLayout linearLayout12 = this.B;
        Intrinsics.checkNotNull(linearLayout12);
        linearLayout12.setOnKeyListener(this);
        LinearLayout linearLayout13 = this.A;
        Intrinsics.checkNotNull(linearLayout13);
        linearLayout13.setOnFocusChangeListener(this);
        LinearLayout linearLayout14 = this.B;
        Intrinsics.checkNotNull(linearLayout14);
        linearLayout14.setOnFocusChangeListener(this);
        Button button6 = this.I;
        Intrinsics.checkNotNull(button6);
        button6.setOnKeyListener(this);
        Button button7 = this.I;
        Intrinsics.checkNotNull(button7);
        button7.setOnFocusChangeListener(this);
        Button button8 = this.J;
        Intrinsics.checkNotNull(button8);
        button8.setOnKeyListener(this);
        Button button9 = this.J;
        Intrinsics.checkNotNull(button9);
        button9.setOnFocusChangeListener(this);
        Button button10 = this.K;
        Intrinsics.checkNotNull(button10);
        button10.setOnKeyListener(this);
        Button button11 = this.K;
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
        LinearLayout linearLayout15 = this.v;
        Intrinsics.checkNotNull(linearLayout15);
        linearLayout15.setOnKeyListener(this);
        TextView textView16 = this.t;
        Intrinsics.checkNotNull(textView16);
        textView16.setOnFocusChangeListener(this);
        LinearLayout linearLayout16 = this.Y;
        Intrinsics.checkNotNull(linearLayout16);
        linearLayout16.setOnKeyListener(this);
        TextView textView17 = this.b0;
        Intrinsics.checkNotNull(textView17);
        textView17.setOnKeyListener(this);
        View view4 = this.j0;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
        } else {
            view2 = view4;
        }
        view2.setOnKeyListener(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (com.onetrust.otpublishers.headless.accessibility.a.d(contextRequireContext)) {
            for (View view5 : this.d0) {
                Intrinsics.checkNotNull(view5);
                e(view5);
            }
            for (View view6 : this.d0) {
                Intrinsics.checkNotNull(view6);
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view6, R$id.pc_focus_redirector);
            }
            LinearLayout linearLayout17 = this.G;
            Intrinsics.checkNotNull(linearLayout17);
            e(linearLayout17);
            LinearLayout linearLayout18 = this.G;
            Intrinsics.checkNotNull(linearLayout18);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(linearLayout18, R$id.pc_focus_redirector);
            TextView textView18 = this.l;
            Intrinsics.checkNotNull(textView18);
            e(textView18);
            TextView textView19 = this.l;
            Intrinsics.checkNotNull(textView19);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView19, R$id.pc_focus_redirector);
            TextView textView20 = this.m;
            Intrinsics.checkNotNull(textView20);
            e(textView20);
            TextView textView21 = this.m;
            Intrinsics.checkNotNull(textView21);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView21, R$id.pc_focus_redirector);
            TextView textView22 = this.n;
            Intrinsics.checkNotNull(textView22);
            e(textView22);
            TextView textView23 = this.n;
            Intrinsics.checkNotNull(textView23);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView23, R$id.pc_focus_redirector);
            TextView textView24 = this.o;
            Intrinsics.checkNotNull(textView24);
            e(textView24);
            TextView textView25 = this.o;
            Intrinsics.checkNotNull(textView25);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView25, R$id.pc_focus_redirector);
            View view7 = this.q;
            Intrinsics.checkNotNull(view7);
            e(view7);
            View view8 = this.q;
            Intrinsics.checkNotNull(view8);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view8, R$id.pc_focus_redirector);
            TextView textView26 = this.p;
            Intrinsics.checkNotNull(textView26);
            e(textView26);
            TextView textView27 = this.p;
            Intrinsics.checkNotNull(textView27);
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView27, R$id.pc_focus_redirector);
        }
        b();
    }

    public final void c() {
        TextView textView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Object systemService = contextRequireContext.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = null;
        AccessibilityManager accessibilityManager2 = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager2 != null && accessibilityManager2.isEnabled()) {
            accessibilityManager = accessibilityManager2;
        }
        if (accessibilityManager == null) {
            return;
        }
        NestedScrollView nestedScrollView = this.c0;
        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m$$ExternalSyntheticLambda2
                public final void onScrollChange(NestedScrollView nestedScrollView2, int i2, int i3, int i4, int i5) {
                    ViewOnKeyListenerC0135m.a(this.f$0, nestedScrollView2, i2, i3, i4, i5);
                }
            });
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            ViewCompat.setAccessibilityHeading(textView2, true);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            ViewCompat.setAccessibilityHeading(textView3, true);
        }
        TextView textView4 = this.l;
        if (textView4 != null) {
            ViewCompat.setAccessibilityHeading(textView4, true);
        }
        TextView textView5 = this.n;
        if (textView5 != null) {
            ViewCompat.setAccessibilityHeading(textView5, true);
        }
        TextView textView6 = this.f;
        if (textView6 != null) {
            ViewCompat.setAccessibilityDelegate(textView6, new f());
        }
        Button button = this.J;
        if (button != null) {
            button.setAccessibilityDelegate(new g());
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && (textView = this.g) != null) {
            ViewCompat.setAccessibilityDelegate(textView, new h());
        }
        Button button2 = this.I;
        if (button2 != null) {
            button2.setAccessibilityDelegate(new i());
        }
        Button button3 = this.K;
        if (button3 != null) {
            button3.setAccessibilityDelegate(new a());
        }
        Button button4 = this.r;
        if (button4 != null) {
            button4.setAccessibilityDelegate(new b());
        }
        Button button5 = this.s;
        if (button5 != null) {
            button5.setAccessibilityDelegate(new c());
        }
        LinearLayout linearLayout2 = this.A;
        if (linearLayout2 != null) {
            linearLayout2.setAccessibilityDelegate(new d());
        }
        LinearLayout linearLayout3 = this.B;
        if (linearLayout3 != null) {
            linearLayout3.setAccessibilityDelegate(new e());
        }
        Context context = this.i;
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            return;
        }
        for (TextView textView7 : CollectionsKt.listOf(new TextView[]{this.l, this.m, this.n, this.o, this.p, this.R, this.j, this.c, this.t, this.e})) {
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

    public static final void a(ViewOnKeyListenerC0135m viewOnKeyListenerC0135m, NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        View view;
        TextView textView;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0135m, "this$0");
        Intrinsics.checkNotNullParameter(nestedScrollView, "v");
        if (nestedScrollView.getChildAt(0).getBottom() - (nestedScrollView.getScrollY() + nestedScrollView.getHeight()) == 0) {
            TextView textView2 = viewOnKeyListenerC0135m.d;
            if (textView2 == null || !textView2.hasFocus()) {
                return;
            }
            ArrayList<View> arrayList = viewOnKeyListenerC0135m.d0;
            TextView textView3 = viewOnKeyListenerC0135m.d;
            Intrinsics.checkNotNull(textView3);
            int iIndexOf = arrayList.indexOf(textView3);
            if (iIndexOf < 0 || iIndexOf >= viewOnKeyListenerC0135m.d0.size() - 1) {
                return;
            }
            View view2 = viewOnKeyListenerC0135m.d0.get(iIndexOf + 1);
            Intrinsics.checkNotNullExpressionValue(view2, "get(...)");
            View view3 = view2;
            TextView textView4 = viewOnKeyListenerC0135m.d;
            if (textView4 == null) {
                return;
            }
            textView4.setNextFocusDownId(view3.getId());
            return;
        }
        View view4 = viewOnKeyListenerC0135m.l0;
        if (!(view4 instanceof TextView) || viewOnKeyListenerC0135m.m0) {
            return;
        }
        if (((view4 == null || view4.getId() != R$id.tv_category_desc) && ((view = viewOnKeyListenerC0135m.l0) == null || view.getId() != R$id.ot_iab_legal_desc_tv)) || (textView = viewOnKeyListenerC0135m.d) == null) {
            return;
        }
        textView.setNextFocusDownId(R$id.tv_category_desc);
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar) {
        String strC;
        String strZ;
        int i2;
        TextView textView;
        boolean z;
        TextView textView2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE2;
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNullParameter(gVar, "purposeData");
        if (gVar.e && jSONObject != null) {
            jSONObject.optJSONArray("children");
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.f0;
        String strReplace$default = null;
        strReplace$default = null;
        String strC2 = (uVar == null || (cE2 = uVar.E()) == null) ? null : cE2.c();
        String str = "#696969";
        if (strC2 == null || strC2.length() == 0) {
            strC = "#696969";
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.f0;
            strC = (uVar2 == null || (cE = uVar2.E()) == null) ? null : cE.c();
        }
        JSONObject jSONObject2 = this.u;
        if (jSONObject2 != null && jSONObject2.optBoolean("IS_PARTNERS_LINK")) {
            LinearLayout linearLayout = this.A;
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = this.B;
            Intrinsics.checkNotNull(linearLayout2);
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.G;
            Intrinsics.checkNotNull(linearLayout3);
            linearLayout3.setVisibility(8);
            LinearLayout linearLayout4 = this.H;
            Intrinsics.checkNotNull(linearLayout4);
            linearLayout4.setVisibility(0);
            Button button = this.r;
            Intrinsics.checkNotNull(button);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.f0;
            button.setText(uVar3 != null ? uVar3.o() : null);
            TextView textView3 = this.b0;
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(8);
            LinearLayout linearLayout5 = this.Y;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            View view = this.F;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView5 = this.t;
            Intrinsics.checkNotNull(textView5);
            textView5.setTextColor(Color.parseColor(strC));
            ImageView imageView = this.M;
            Intrinsics.checkNotNull(imageView);
            imageView.getDrawable().setTint(Color.parseColor(strC));
            ImageView imageView2 = this.N;
            Intrinsics.checkNotNull(imageView2);
            imageView2.getDrawable().setTint(Color.parseColor(strC));
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.f0;
            String strM = uVar4 != null ? uVar4.m() : null;
            if (strM != null && strM.length() != 0) {
                Button button2 = this.s;
                Intrinsics.checkNotNull(button2);
                button2.setVisibility(0);
                Button button3 = this.s;
                Intrinsics.checkNotNull(button3);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.f0;
                button3.setText(uVar5 != null ? uVar5.m() : null);
                LinearLayout linearLayout6 = this.L;
                Intrinsics.checkNotNull(linearLayout6);
                linearLayout6.setVisibility(0);
            } else {
                LinearLayout linearLayout7 = this.L;
                Intrinsics.checkNotNull(linearLayout7);
                linearLayout7.setVisibility(8);
                Button button4 = this.s;
                Intrinsics.checkNotNull(button4);
                button4.setVisibility(8);
            }
            LinearLayout linearLayout8 = this.D;
            Intrinsics.checkNotNull(linearLayout8);
            linearLayout8.setVisibility(8);
            LinearLayout linearLayout9 = this.E;
            Intrinsics.checkNotNull(linearLayout9);
            linearLayout9.setVisibility(8);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = this.f0;
            C0150c c0150cF = uVar6 != null ? uVar6.f() : null;
            Intrinsics.checkNotNull(c0150cF);
            Button button5 = this.r;
            Intrinsics.checkNotNull(button5);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(c0150cF, button5);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = this.f0;
            C0150c c0150cF2 = uVar7 != null ? uVar7.f() : null;
            Intrinsics.checkNotNull(c0150cF2);
            Button button6 = this.s;
            Intrinsics.checkNotNull(button6);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(c0150cF2, button6);
            TextView textView6 = this.t;
            CharSequence text = textView6 != null ? textView6.getText() : null;
            if ((text == null || text.length() == 0) && (textView2 = this.t) != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        JSONObject jSONObject3 = this.u;
        Intrinsics.checkNotNull(jSONObject3);
        if (!jSONObject3.optBoolean("isAlertNotice")) {
            LinearLayout linearLayout10 = this.G;
            Intrinsics.checkNotNull(linearLayout10);
            linearLayout10.setVisibility(8);
            JSONObject jSONObject4 = this.u;
            int i3 = (jSONObject4 == null || jSONObject4.optInt("consentToggleStatus") != -1) ? 0 : 8;
            if (!this.i0 && !gVar.f()) {
                LinearLayout linearLayout11 = this.A;
                Intrinsics.checkNotNull(linearLayout11);
                linearLayout11.setVisibility(i3);
                LinearLayout linearLayout12 = this.B;
                Intrinsics.checkNotNull(linearLayout12);
                linearLayout12.setVisibility(i3);
            }
            if (gVar.f() || gVar.a()) {
                LinearLayout linearLayout13 = this.A;
                Intrinsics.checkNotNull(linearLayout13);
                linearLayout13.setVisibility(0);
            }
            if (gVar.f) {
                if (gVar.d) {
                    LinearLayout linearLayout14 = this.A;
                    Intrinsics.checkNotNull(linearLayout14);
                    linearLayout14.setVisibility(0);
                }
                if (gVar.c) {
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
            Intrinsics.checkNotNullParameter(gVar, "purposeData");
            if (gVar.i && (z = gVar.m)) {
                if (!z) {
                    if (gVar.e) {
                        JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray("children");
                        Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                        int length = jSONArrayOptJSONArray.length();
                        int i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray.optJSONObject(i4).optJSONArray("firstPartyCookies"))) {
                                    i4++;
                                }
                            }
                        }
                    }
                    i2 = 8;
                }
                i2 = 0;
            } else {
                i2 = 8;
            }
            linearLayout16.setVisibility(i2);
            Button button7 = this.K;
            Intrinsics.checkNotNull(button7);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.g0;
            Intrinsics.checkNotNull(tVar);
            button7.setText(tVar.k().b().b());
            TextView textView7 = this.b0;
            Intrinsics.checkNotNull(textView7);
            textView7.setVisibility(8);
            JSONObject jSONObject6 = this.u;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(jSONObject6 != null ? jSONObject6.optString("vendorsLinkedInfo") : null) && (textView = this.b0) != null) {
                textView.setVisibility(0);
            }
            ImageView imageView3 = this.O;
            Intrinsics.checkNotNull(imageView3);
            imageView3.getDrawable().setTint(Color.parseColor(strC));
            ImageView imageView4 = this.Q;
            Intrinsics.checkNotNull(imageView4);
            imageView4.getDrawable().setTint(Color.parseColor(strC));
            ImageView imageView5 = this.P;
            Intrinsics.checkNotNull(imageView5);
            imageView5.getDrawable().setTint(Color.parseColor(strC));
            j();
            return;
        }
        LinearLayout linearLayout17 = this.A;
        Intrinsics.checkNotNull(linearLayout17);
        linearLayout17.setVisibility(8);
        LinearLayout linearLayout18 = this.B;
        Intrinsics.checkNotNull(linearLayout18);
        linearLayout18.setVisibility(8);
        TextView textView8 = this.b0;
        Intrinsics.checkNotNull(textView8);
        textView8.setVisibility(8);
        LinearLayout linearLayout19 = this.E;
        Intrinsics.checkNotNull(linearLayout19);
        linearLayout19.setVisibility(8);
        j();
        if (strC != null && strC.length() > 0) {
            Intrinsics.checkNotNull(strC);
            str = strC;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = this.f0;
        Intrinsics.checkNotNull(uVar8);
        if (com.onetrust.otpublishers.headless.Internal.b.a(uVar8.i())) {
            TextView textView9 = this.l;
            Intrinsics.checkNotNull(textView9);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = this.f0;
            Intrinsics.checkNotNull(uVar9);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cK = uVar9.k();
            Intrinsics.checkNotNullExpressionValue(cK, "getDsIdTitleTextProperty(...)");
            a(textView9, cK);
            TextView textView10 = this.m;
            Intrinsics.checkNotNull(textView10);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar10 = this.f0;
            Intrinsics.checkNotNull(uVar10);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cJ = uVar10.j();
            Intrinsics.checkNotNullExpressionValue(cJ, "getDsIdTextProperty(...)");
            a(textView10, cJ);
            TextView textView11 = this.n;
            Intrinsics.checkNotNull(textView11);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar11 = this.f0;
            Intrinsics.checkNotNull(uVar11);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cH = uVar11.H();
            Intrinsics.checkNotNullExpressionValue(cH, "getTimeStampTitleTextProperty(...)");
            a(textView11, cH);
            TextView textView12 = this.o;
            Intrinsics.checkNotNull(textView12);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar12 = this.f0;
            Intrinsics.checkNotNull(uVar12);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cG = uVar12.G();
            Intrinsics.checkNotNullExpressionValue(cG, "getTimeStampTextProperty(...)");
            a(textView12, cG);
            TextView textView13 = this.p;
            Intrinsics.checkNotNull(textView13);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar13 = this.f0;
            Intrinsics.checkNotNull(uVar13);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cH2 = uVar13.h();
            Intrinsics.checkNotNullExpressionValue(cH2, "getDsIdDescriptionTextProperty(...)");
            a(textView13, cH2);
            View view2 = this.q;
            Intrinsics.checkNotNull(view2);
            view2.setBackgroundColor(Color.parseColor(str));
        } else {
            LinearLayout linearLayout20 = this.G;
            Intrinsics.checkNotNull(linearLayout20);
            linearLayout20.setVisibility(8);
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar14 = this.f0;
        Intrinsics.checkNotNull(uVar14);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarW = uVar14.w();
        Intrinsics.checkNotNullExpressionValue(lVarW, "getPolicyLinkProperty(...)");
        String strD = lVarW.d();
        String strB = lVarW.b().b();
        if (com.onetrust.otpublishers.headless.Internal.b.b(lVarW.c()) && !com.onetrust.otpublishers.headless.Internal.d.a(strD) && com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
            LinearLayout linearLayout21 = this.Y;
            Intrinsics.checkNotNull(linearLayout21);
            linearLayout21.setVisibility(0);
            try {
                Intrinsics.checkNotNull(strD);
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2 = this.g0;
                OTQRCodeUtils.a(strD, fragmentActivityRequireActivity, tVar2 != null ? tVar2.d() : null, str, this.X);
                Context context = this.i;
                Intrinsics.checkNotNull(context);
                TextView textView14 = this.Z;
                Intrinsics.checkNotNull(textView14);
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(context, textView14, strB, this.k0);
                TextView textView15 = this.Z;
                Intrinsics.checkNotNull(textView15);
                textView15.setTextColor(Color.parseColor(str));
                View view3 = this.a0;
                Intrinsics.checkNotNull(view3);
                view3.setBackgroundColor(Color.parseColor(str));
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar15 = this.f0;
                if (uVar15 != null && (strZ = uVar15.z()) != null) {
                    TextView textView16 = this.Z;
                    strReplace$default = StringsKt.replace$default(strZ, "<X>", String.valueOf(textView16 != null ? textView16.getText() : null), false, 4, (Object) null);
                }
                LinearLayout linearLayout22 = this.Y;
                Intrinsics.checkNotNull(linearLayout22);
                linearLayout22.setContentDescription(strReplace$default);
                return;
            } catch (Exception e2) {
                OTLogger.c(this.a, "Exception while rendering QR code," + e2);
                return;
            }
        }
        LinearLayout linearLayout23 = this.Y;
        Intrinsics.checkNotNull(linearLayout23);
        linearLayout23.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar16 = this.f0;
        Intrinsics.checkNotNull(uVar16);
        if (uVar16.J.l == 0) {
            TextView textView17 = this.d;
            Intrinsics.checkNotNull(textView17);
            textView17.setNextFocusDownId(R$id.tv_btn_accept_pc);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar17 = this.f0;
            Intrinsics.checkNotNull(uVar17);
            if (uVar17.K.l == 0) {
                TextView textView18 = this.d;
                Intrinsics.checkNotNull(textView18);
                textView18.setNextFocusDownId(R$id.tv_btn_reject_pc);
            } else {
                TextView textView19 = this.d;
                Intrinsics.checkNotNull(textView19);
                textView19.setNextFocusDownId(R$id.tv_btn_confirm);
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.onetrust.otpublishers.headless.accessibility.a.c(contextRequireContext);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.T;
        Intrinsics.checkNotNull(checkBox);
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.V;
        Intrinsics.checkNotNull(checkBox2);
        CompoundButtonCompat.setButtonTintList(checkBox2, new ColorStateList(iArr, iArr2));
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
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(textView2, str);
    }

    public final void b(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        Context context;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("children");
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String strOptString = jSONArray.getJSONObject(i2).optString("groupId");
                oTPublishersHeadlessSDK.updatePurposeConsent(strOptString, z);
                Intrinsics.checkNotNull(strOptString);
                JSONObject jSONObject2 = this.u;
                if ((jSONObject2 == null || !jSONObject2.optBoolean("isIabPurpose")) && (context = this.i) != null && (oTPublishersHeadlessSDK2 = this.k) != null) {
                    new com.onetrust.otpublishers.headless.Internal.Helper.l(context).a(oTPublishersHeadlessSDK2, strOptString, z);
                }
            }
        } catch (Exception e2) {
            OTLogger.c(this.a, "error while updating subgroup status on TV, err : " + e2.getMessage());
        }
    }

    public static final void b(ViewOnKeyListenerC0135m viewOnKeyListenerC0135m) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0135m, "this$0");
        viewOnKeyListenerC0135m.o0 = false;
    }

    public final void b(boolean z) {
        JSONObject jSONObject = this.u;
        if (com.onetrust.otpublishers.headless.Internal.d.a(jSONObject != null ? jSONObject.optString("groupId") : null)) {
            return;
        }
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        String strOptString = jSONObject2.optString("groupId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        b(strOptString, z);
    }

    public final void b(String str, boolean z) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        boolean z2 = false;
        if (!z) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.updatePurposeConsent(str, false);
            }
        } else {
            try {
                if (a(false) && (oTPublishersHeadlessSDK = this.k) != null) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(str, true);
                }
            } catch (JSONException e2) {
                OTLogger.c(this.a, "error while updating parent category status on TV, err: " + e2.getMessage());
            }
        }
        if (this.i0) {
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
            CheckBox checkBox2 = this.U;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.V;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
            return;
        }
        CheckBox checkBox4 = this.V;
        Intrinsics.checkNotNull(checkBox4);
        checkBox4.setChecked(true);
        CheckBox checkBox5 = this.U;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setChecked(false);
    }

    public final void e(boolean z) {
        TextView textView = this.l;
        boolean z2 = false;
        boolean z3 = z && textView != null && textView.getVisibility() == 0;
        if (textView != null) {
            textView.setFocusable(z3);
        }
        if (textView != null) {
            textView.setFocusableInTouchMode(z3);
        }
        TextView textView2 = this.m;
        boolean z4 = z && textView2 != null && textView2.getVisibility() == 0;
        if (textView2 != null) {
            textView2.setFocusable(z4);
        }
        if (textView2 != null) {
            textView2.setFocusableInTouchMode(z4);
        }
        TextView textView3 = this.n;
        boolean z5 = z && textView3 != null && textView3.getVisibility() == 0;
        if (textView3 != null) {
            textView3.setFocusable(z5);
        }
        if (textView3 != null) {
            textView3.setFocusableInTouchMode(z5);
        }
        TextView textView4 = this.o;
        boolean z6 = z && textView4 != null && textView4.getVisibility() == 0;
        if (textView4 != null) {
            textView4.setFocusable(z6);
        }
        if (textView4 != null) {
            textView4.setFocusableInTouchMode(z6);
        }
        TextView textView5 = this.e;
        boolean z7 = z && textView5 != null && textView5.getVisibility() == 0;
        if (textView5 != null) {
            textView5.setFocusable(z7);
        }
        if (textView5 != null) {
            textView5.setFocusableInTouchMode(z7);
        }
        TextView textView6 = this.p;
        if (z && textView6 != null && textView6.getVisibility() == 0) {
            z2 = true;
        }
        if (textView6 != null) {
            textView6.setFocusable(z2);
        }
        if (textView6 == null) {
            return;
        }
        textView6.setFocusableInTouchMode(z2);
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2) {
        String str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4;
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(context, textView, c2.e, this.k0);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.f0;
        if (uVar != null && (c3 = uVar.y) != null && (str2 = c3.c) != null && str2.length() > 0) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.f0;
            str = (uVar2 == null || (c4 = uVar2.y) == null) ? null : c4.c;
            Intrinsics.checkNotNull(str);
        } else {
            str = "#696969";
        }
        textView.setTextColor(Color.parseColor(str));
        textView.setVisibility(8);
        if (c2.f == 0) {
            textView.setVisibility(0);
        }
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.S;
        Intrinsics.checkNotNull(checkBox);
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.U;
        Intrinsics.checkNotNull(checkBox2);
        CompoundButtonCompat.setButtonTintList(checkBox2, new ColorStateList(iArr, iArr2));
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
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(textView3, str);
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i2) {
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = this.x;
        if (viewOnKeyListenerC0119h != null) {
            viewOnKeyListenerC0119h.c(i2);
        }
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i2, boolean z, boolean z2) {
        if (i2 == 1) {
            b(z);
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = this.y;
            if (cVar != null) {
                int length = cVar.a.length();
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar2 = this.y;
                if (cVar2 != null) {
                    cVar2.notifyItemRangeChanged(0, length);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 2) {
            c(z2);
            return;
        }
        if (i2 != 3) {
            return;
        }
        b(z);
        c(z2);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar3 = this.y;
        if (cVar3 != null) {
            int length2 = cVar3.a.length();
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar4 = this.y;
            if (cVar4 != null) {
                cVar4.notifyItemRangeChanged(0, length2);
            }
        }
    }

    public static final void a(ViewOnKeyListenerC0135m viewOnKeyListenerC0135m, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0135m, "this$0");
        JSONObject jSONObject = viewOnKeyListenerC0135m.u;
        Intrinsics.checkNotNull(jSONObject);
        String strOptString = jSONObject.optString("groupId");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnKeyListenerC0135m.k;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(strOptString, z);
        }
        Intrinsics.checkNotNull(strOptString);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = strOptString;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = viewOnKeyListenerC0135m.w;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        JSONObject jSONObject2 = viewOnKeyListenerC0135m.u;
        Intrinsics.checkNotNull(jSONObject2);
        if (jSONObject2.has("children")) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = viewOnKeyListenerC0135m.k;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
            JSONObject jSONObject3 = viewOnKeyListenerC0135m.u;
            Intrinsics.checkNotNull(jSONObject3);
            viewOnKeyListenerC0135m.a(oTPublishersHeadlessSDK2, jSONObject3, z);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = viewOnKeyListenerC0135m.y;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        try {
            int length = jSONObject.getJSONArray("children").length();
            for (int i2 = 0; i2 < length; i2++) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("children").getJSONObject(i2).optString("groupId"), z);
            }
        } catch (Exception e2) {
            OTLogger.c(this.a, "error while updating subgroup LI status on TV, err : " + e2.getMessage());
        }
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a() {
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = this.x;
        if (viewOnKeyListenerC0119h != null) {
            viewOnKeyListenerC0119h.c(24);
        }
    }

    public static final void a(ViewOnKeyListenerC0135m viewOnKeyListenerC0135m) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0135m, "this$0");
        viewOnKeyListenerC0135m.p0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    public final boolean a(boolean z) throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject = this.u;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("children") : null;
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArrayOptJSONArray.getJSONObject(i2).getString("groupId");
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

    public final void a(String str, boolean z) {
        boolean z2 = false;
        if (!z) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.k;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, false);
            }
        } else {
            try {
                if (a(true)) {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
                    Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
                    oTPublishersHeadlessSDK2.updatePurposeLegitInterest(str, true);
                }
            } catch (JSONException e2) {
                OTLogger.c(this.a, "error while updating parent LI status on TV, err: " + e2.getMessage());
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

    public final void c(boolean z) {
        JSONObject jSONObject = this.u;
        if (com.onetrust.otpublishers.headless.Internal.d.a(jSONObject != null ? jSONObject.optString("groupId") : null)) {
            return;
        }
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        String strOptString = jSONObject2.optString("groupId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        a(strOptString, z);
    }

    public static final void d(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    public final void d(boolean z) {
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
                new com.onetrust.otpublishers.headless.Internal.Helper.l(context).a(oTPublishersHeadlessSDK, strOptString, z);
            }
            JSONObject jSONObject3 = this.u;
            Intrinsics.checkNotNull(jSONObject3);
            if (jSONObject3.has("children")) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK3);
                JSONObject jSONObject4 = this.u;
                Intrinsics.checkNotNull(jSONObject4);
                b(oTPublishersHeadlessSDK3, jSONObject4, z);
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = this.y;
            if (cVar != null) {
                cVar.notifyDataSetChanged();
            }
        }
    }
}
