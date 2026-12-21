package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00022\u00020\u0002:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/h;", "Landroidx/fragment/app/Fragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "c", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPPCTVFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPPCTVFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1462:1\n1#2:1463\n*E\n"})
public final class ViewOnKeyListenerC0119h extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public OTConfiguration A;
    public View B;
    public View C;
    public View D;
    public View E;
    public int F;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u G;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f H;
    public LinearLayout I;
    public boolean K;
    public View L;
    public View M;
    public AccessibilityManager N;
    public Trace _nr_trace;
    public FragmentActivity a;
    public OTPublishersHeadlessSDK b;
    public B c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public Button e;
    public Button f;
    public Button g;
    public Button h;
    public RecyclerView i;
    public RelativeLayout j;
    public LinearLayout k;
    public LinearLayout l;
    public FrameLayout m;
    public View n;
    public View o;
    public TextView p;
    public ImageButton q;
    public ImageButton r;
    public ImageView s;
    public RelativeLayout t;
    public boolean u;
    public TextView v;
    public ViewOnKeyListenerC0135m w;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b x;
    public boolean y;
    public c z = c.OTHER;
    public List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> J = CollectionsKt.emptyList();
    public final com.onetrust.otpublishers.headless.accessibility.a O = new com.onetrust.otpublishers.headless.accessibility.a();
    public final AccessibilityManager.AccessibilityStateChangeListener P = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda1
        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public final void onAccessibilityStateChanged(boolean z) {
            ViewOnKeyListenerC0119h.a(this.f$0, z);
        }
    };

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$a */
    public interface a {
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$c[], still in use, count: 1, list:
  (r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$c[]) from 0x001a: INVOKE (r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$c[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$c */
    public static final class c {
        BUTTONS,
        OTHER;

        static {
            EnumEntriesKt.enumEntries(cVarArr);
        }

        public c() {
            super(str, i);
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) c.clone();
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$d */
    @SourceDebugExtension({"SMAP\nOTCMPPCTVFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPPCTVFragment$onViewCreated$callback$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,1462:1\n39#2,12:1463\n*S KotlinDebug\n*F\n+ 1 OTCMPPCTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPPCTVFragment$onViewCreated$callback$1\n*L\n189#1:1463,12\n*E\n"})
    public static final class d implements OTCallback {
        public final /* synthetic */ View b;

        public d(View view) {
            this.b = view;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(OTResponse oTResponse) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(oTResponse, "e");
            if (!ViewOnKeyListenerC0119h.this.isAdded() || (activity = ViewOnKeyListenerC0119h.this.getActivity()) == null || activity.isFinishing()) {
                OTLogger.a("OTCMP", "OTCMPPCTVFragment: Fragment not attached, skipping error handling");
                return;
            }
            if (this.b != null) {
                LinearLayout linearLayout = ViewOnKeyListenerC0119h.this.I;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    linearLayout = null;
                }
                linearLayout.setVisibility(8);
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ViewOnKeyListenerC0119h.this.b;
            JSONObject preferenceCenterData = oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getPreferenceCenterData() : null;
            if (preferenceCenterData != null && preferenceCenterData.length() > 0) {
                OTLogger.a("TVPreferenceCenter", "OTCMPPCTVFragment: Network failed, but cached data found. Rendering UI.");
                RelativeLayout relativeLayout = ViewOnKeyListenerC0119h.this.j;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                ViewOnKeyListenerC0119h.this.a(this.b);
                return;
            }
            a aVar = ViewOnKeyListenerC0119h.this.c;
            if (aVar != null) {
                ((B) aVar).a(23);
            }
            OTLogger.c("TVPreferenceCenter", "Failed to fetch PC Data : " + oTResponse);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x008e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0092  */
        /* JADX WARN: Code duplicated, block: B:30:0x0098  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(OTResponse oTResponse) {
            FragmentActivity activity;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            if (!ViewOnKeyListenerC0119h.this.isAdded() || this.b == null || (activity = ViewOnKeyListenerC0119h.this.getActivity()) == null || activity.isFinishing()) {
                OTLogger.a("OTCMP", 3, "OTCMPPCTVFragment: Fragment not attached, skipping UI update");
                return;
            }
            LinearLayout linearLayout = ViewOnKeyListenerC0119h.this.I;
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout = ViewOnKeyListenerC0119h.this.j;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            FragmentActivity fragmentActivity = ViewOnKeyListenerC0119h.this.a;
            if (fragmentActivity != null) {
                SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
                boolean z2 = true;
                if (z) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar = null;
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        } else {
                            aVar = null;
                            z2 = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar = null;
                        z2 = false;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = gVar;
                }
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
                editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false);
                editorEdit.apply();
            }
            ViewOnKeyListenerC0119h.this.a(this.b);
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$e */
    public static final class e extends Lambda implements Function0<Boolean> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            B b = ViewOnKeyListenerC0119h.this.c;
            if (b != null) {
                b.a(21);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$f */
    public static final class f extends Lambda implements Function0<Boolean> {
        public f() {
            super(0);
        }

        public final Object invoke() {
            B b = ViewOnKeyListenerC0119h.this.c;
            if (b != null) {
                b.a(22);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$g */
    public static final class g extends Lambda implements Function0<Boolean> {
        public g() {
            super(0);
        }

        public final Object invoke() {
            B b = ViewOnKeyListenerC0119h.this.c;
            if (b != null) {
                b.a(14);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$h, reason: collision with other inner class name */
    public static final class C0076h extends Lambda implements Function0<Boolean> {
        public C0076h() {
            super(0);
        }

        public final Object invoke() {
            FragmentActivity activity = ViewOnKeyListenerC0119h.this.getActivity();
            if (activity != null) {
                ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = ViewOnKeyListenerC0119h.this;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(activity, viewOnKeyListenerC0119h.b, viewOnKeyListenerC0119h.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$i */
    public static final class i extends Lambda implements Function0<Boolean> {
        public i() {
            super(0);
        }

        public final Object invoke() {
            FragmentActivity activity = ViewOnKeyListenerC0119h.this.getActivity();
            if (activity != null) {
                ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = ViewOnKeyListenerC0119h.this;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(activity, viewOnKeyListenerC0119h.b, viewOnKeyListenerC0119h.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$j */
    public static final class j extends Lambda implements Function0<Boolean> {
        public j() {
            super(0);
        }

        public final Object invoke() {
            B b = ViewOnKeyListenerC0119h.this.c;
            if (b != null) {
                b.a(23);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$k */
    public static final class k extends View.AccessibilityDelegate {
        public final /* synthetic */ Lambda b;

        public k(Function0<Boolean> function0) {
            this.b = (Lambda) function0;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i == 1 || i == 64) {
                ViewOnKeyListenerC0119h.this.d();
            }
            return i == 16 ? ((Boolean) this.b.invoke()).booleanValue() : super.performAccessibilityAction(view, i, bundle);
        }
    }

    public final void e() {
        String strD;
        String strC;
        String strN;
        LinearLayout linearLayout;
        View view;
        TextView textView;
        int i2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE;
        LinearLayout linearLayout2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVarB;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVarC;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVarT;
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
            if (uVar == null || (strD = uVar.d()) == null) {
                strD = "#FFFFFF";
            }
            RelativeLayout relativeLayout = this.j;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundColor(Color.parseColor(strD));
                Unit unit = Unit.INSTANCE;
            }
            LinearLayout linearLayout3 = this.k;
            if (linearLayout3 != null) {
                linearLayout3.setBackgroundColor(Color.parseColor(strD));
                Unit unit2 = Unit.INSTANCE;
            }
            LinearLayout linearLayout4 = this.l;
            if (linearLayout4 != null) {
                linearLayout4.setBackgroundColor(Color.parseColor(strD));
                Unit unit3 = Unit.INSTANCE;
            }
            RecyclerView recyclerView = this.i;
            if (recyclerView != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
                recyclerView.setBackgroundColor(Color.parseColor((uVar2 == null || (nVarT = uVar2.t()) == null) ? null : nVarT.a()));
                Unit unit4 = Unit.INSTANCE;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.G;
            Intrinsics.checkNotNull(uVar3);
            C0150c c0150cF = uVar3.f();
            Intrinsics.checkNotNullExpressionValue(c0150cF, "getConfirmMyChoiceProperty(...)");
            Button button = this.e;
            Intrinsics.checkNotNull(button);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150cF, button);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.G;
            Intrinsics.checkNotNull(uVar4);
            C0150c c0150cA = uVar4.a();
            Intrinsics.checkNotNullExpressionValue(c0150cA, "getAcceptAllButtonProperty(...)");
            Button button2 = this.f;
            Intrinsics.checkNotNull(button2);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150cA, button2);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.G;
            Intrinsics.checkNotNull(uVar5);
            C0150c c0150cA2 = uVar5.A();
            Intrinsics.checkNotNullExpressionValue(c0150cA2, "getRejectAllButtonProperty(...)");
            Button button3 = this.g;
            Intrinsics.checkNotNull(button3);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150cA2, button3);
            ImageButton imageButton = this.q;
            Intrinsics.checkNotNull(imageButton);
            a((ImageView) imageButton, false, c0150cF);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = this.G;
            C0151d c0151dE = uVar6 != null ? uVar6.e() : null;
            ImageButton imageButton2 = this.r;
            Intrinsics.checkNotNull(imageButton2);
            a((ImageView) imageButton2, false, c0150cF);
            ImageButton imageButton3 = this.q;
            Intrinsics.checkNotNull(imageButton3);
            imageButton3.setVisibility(this.u ? 0 : 8);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = this.G;
            Intrinsics.checkNotNull(uVar7);
            a(uVar7);
            ImageView imageView = this.s;
            ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                ImageButton imageButton4 = this.q;
                if (imageButton4 == null || imageButton4.getVisibility() != 8) {
                    layoutParams2.removeRule(20);
                    layoutParams2.removeRule(8);
                    layoutParams2.removeRule(10);
                    layoutParams2.removeRule(13);
                    layoutParams2.addRule(17, R$id.ot_pc_tv_back);
                    layoutParams2.addRule(15);
                    layoutParams2.topMargin = 0;
                    ImageView imageView2 = this.s;
                    if (imageView2 != null) {
                        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                } else {
                    layoutParams2.removeRule(17);
                    layoutParams2.removeRule(8);
                    layoutParams2.removeRule(6);
                    layoutParams2.removeRule(10);
                    layoutParams2.addRule(20);
                    layoutParams2.addRule(15);
                    layoutParams2.topMargin = 0;
                    layoutParams2.setMarginStart(0);
                    ImageView imageView3 = this.s;
                    if (imageView3 != null) {
                        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                }
                ImageView imageView4 = this.s;
                if (imageView4 != null) {
                    imageView4.setLayoutParams(layoutParams2);
                }
                Unit unit5 = Unit.INSTANCE;
            }
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.ot_margin_small);
            getResources().getDimensionPixelSize(R$dimen.ot_margin_small);
            ImageView imageView5 = this.s;
            if (imageView5 == null || imageView5.getVisibility() != 0) {
                RelativeLayout relativeLayout2 = this.t;
                ViewGroup.LayoutParams layoutParams3 = relativeLayout2 != null ? relativeLayout2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.weight = 0.0f;
                    layoutParams4.width = -2;
                    RelativeLayout relativeLayout3 = this.t;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setLayoutParams(layoutParams4);
                    }
                    Unit unit6 = Unit.INSTANCE;
                }
                TextView textView2 = this.v;
                ViewGroup.LayoutParams layoutParams5 = textView2 != null ? textView2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.weight = 77.0f;
                    if (this.u) {
                        layoutParams6.setMarginStart((int) (10 * getResources().getDisplayMetrics().density));
                    } else {
                        layoutParams6.setMarginStart(0);
                    }
                    layoutParams6.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_margin_small));
                    TextView textView3 = this.v;
                    if (textView3 != null) {
                        textView3.setLayoutParams(layoutParams6);
                    }
                    Unit unit7 = Unit.INSTANCE;
                }
            } else {
                RelativeLayout relativeLayout4 = this.t;
                ViewGroup.LayoutParams layoutParams7 = relativeLayout4 != null ? relativeLayout4.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
                if (layoutParams8 != null) {
                    layoutParams8.weight = 26.0f;
                    RelativeLayout relativeLayout5 = this.t;
                    if (relativeLayout5 != null) {
                        relativeLayout5.setLayoutParams(layoutParams8);
                    }
                    Unit unit8 = Unit.INSTANCE;
                }
                TextView textView4 = this.v;
                ViewGroup.LayoutParams layoutParams9 = textView4 != null ? textView4.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
                if (layoutParams10 != null) {
                    layoutParams10.weight = 50.0f;
                    layoutParams10.setMarginStart(0);
                    layoutParams10.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_medium));
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary);
                    TextView textView5 = this.v;
                    if (textView5 != null) {
                        textView5.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize, 0);
                        Unit unit9 = Unit.INSTANCE;
                    }
                    TextView textView6 = this.v;
                    if (textView6 != null) {
                        textView6.setLayoutParams(layoutParams10);
                    }
                    Unit unit10 = Unit.INSTANCE;
                }
            }
            ImageButton imageButton5 = this.q;
            Intrinsics.checkNotNull(imageButton5);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = this.G;
            imageButton5.setContentDescription((uVar8 == null || (jVarC = uVar8.c()) == null) ? null : jVarC.b());
            ImageButton imageButton6 = this.r;
            Intrinsics.checkNotNull(imageButton6);
            Integer numValueOf = (c0151dE == null || (jVarB = c0151dE.b()) == null) ? null : Integer.valueOf(jVarB.c());
            Intrinsics.checkNotNull(numValueOf);
            imageButton6.setVisibility(numValueOf.intValue());
            TextView textView7 = this.p;
            Intrinsics.checkNotNull(textView7);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVarB2 = c0151dE.b();
            Integer numValueOf2 = jVarB2 != null ? Integer.valueOf(jVarB2.c()) : null;
            Intrinsics.checkNotNull(numValueOf2);
            textView7.setVisibility(numValueOf2.intValue());
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVarB3 = c0151dE.b();
            String strB = jVarB3 != null ? jVarB3.b() : null;
            ImageButton imageButton7 = this.r;
            Intrinsics.checkNotNull(imageButton7);
            if (imageButton7.getVisibility() == 0 && !com.onetrust.otpublishers.headless.Internal.d.a(strB)) {
                ImageButton imageButton8 = this.r;
                Intrinsics.checkNotNull(imageButton8);
                imageButton8.setContentDescription(strB);
                TextView textView8 = this.p;
                Intrinsics.checkNotNull(textView8);
                textView8.setText(strB);
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = this.G;
            String strC2 = (uVar9 == null || (cE3 = uVar9.E()) == null) ? null : cE3.c();
            if (strC2 == null || strC2.length() == 0) {
                strC = "#808080";
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar10 = this.G;
                strC = (uVar10 == null || (cE2 = uVar10.E()) == null) ? null : cE2.c();
            }
            TextView textView9 = this.p;
            Intrinsics.checkNotNull(textView9);
            textView9.setTextColor(Color.parseColor(strC));
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar11 = this.G;
            if (com.onetrust.otpublishers.headless.Internal.d.a(uVar11 != null ? uVar11.N() : null)) {
                strN = "";
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar12 = this.G;
                strN = uVar12 != null ? uVar12.N() : null;
            }
            float f2 = 75.0f;
            if (com.onetrust.otpublishers.headless.Internal.d.a(strN)) {
                TextView textView10 = this.v;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
                TextView textView11 = this.v;
                if (textView11 != null) {
                    textView11.setText("");
                }
                RelativeLayout relativeLayout6 = this.t;
                ViewGroup.LayoutParams layoutParams11 = relativeLayout6 != null ? relativeLayout6.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
                if (layoutParams12 != null) {
                    layoutParams12.weight = 25.0f;
                    layoutParams12.width = 0;
                    RelativeLayout relativeLayout7 = this.t;
                    if (relativeLayout7 != null) {
                        relativeLayout7.setLayoutParams(layoutParams12);
                    }
                    Unit unit11 = Unit.INSTANCE;
                }
                View view2 = getView();
                View childAt = (view2 == null || (linearLayout = (LinearLayout) view2.findViewById(R$id.ot_tv_pc_navigation_layer)) == null) ? null : linearLayout.getChildAt(2);
                RelativeLayout relativeLayout8 = childAt instanceof RelativeLayout ? (RelativeLayout) childAt : null;
                if (relativeLayout8 != null) {
                    ViewGroup.LayoutParams layoutParams13 = relativeLayout8.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams14 = layoutParams13 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams13 : null;
                    if (layoutParams14 != null) {
                        layoutParams14.weight = 75.0f;
                        relativeLayout8.setLayoutParams(layoutParams14);
                        Unit unit12 = Unit.INSTANCE;
                    }
                }
            } else {
                TextView textView12 = this.v;
                Intrinsics.checkNotNull(textView12);
                textView12.setTextColor(Color.parseColor(strC));
                TextView textView13 = this.v;
                Intrinsics.checkNotNull(textView13);
                textView13.setVisibility(0);
                TextView textView14 = this.v;
                Intrinsics.checkNotNull(textView14);
                textView14.setText(strN);
                ImageView imageView6 = this.s;
                if (imageView6 == null || imageView6.getVisibility() != 0) {
                    RelativeLayout relativeLayout9 = this.t;
                    ViewGroup.LayoutParams layoutParams15 = relativeLayout9 != null ? relativeLayout9.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams16 = layoutParams15 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams15 : null;
                    if (layoutParams16 != null) {
                        layoutParams16.weight = 0.0f;
                        layoutParams16.width = -2;
                        RelativeLayout relativeLayout10 = this.t;
                        if (relativeLayout10 != null) {
                            relativeLayout10.setLayoutParams(layoutParams16);
                        }
                        Unit unit13 = Unit.INSTANCE;
                    }
                    TextView textView15 = this.v;
                    ViewGroup.LayoutParams layoutParams17 = textView15 != null ? textView15.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams18 = layoutParams17 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams17 : null;
                    if (layoutParams18 != null) {
                        layoutParams18.weight = 75.0f;
                        TextView textView16 = this.v;
                        if (textView16 != null) {
                            textView16.setLayoutParams(layoutParams18);
                        }
                        Unit unit14 = Unit.INSTANCE;
                    }
                    View view3 = getView();
                    View childAt2 = (view3 == null || (linearLayout2 = (LinearLayout) view3.findViewById(R$id.ot_tv_pc_navigation_layer)) == null) ? null : linearLayout2.getChildAt(2);
                    RelativeLayout relativeLayout11 = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
                    if (relativeLayout11 != null) {
                        ViewGroup.LayoutParams layoutParams19 = relativeLayout11.getLayoutParams();
                        LinearLayout.LayoutParams layoutParams20 = layoutParams19 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams19 : null;
                        if (layoutParams20 != null) {
                            layoutParams20.weight = 25.0f;
                            relativeLayout11.setLayoutParams(layoutParams20);
                            Unit unit15 = Unit.INSTANCE;
                        }
                    }
                    ImageButton imageButton9 = this.r;
                    ViewGroup.LayoutParams layoutParams21 = imageButton9 != null ? imageButton9.getLayoutParams() : null;
                    RelativeLayout.LayoutParams layoutParams22 = layoutParams21 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams21 : null;
                    if (layoutParams22 != null) {
                        layoutParams22.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_margin_very_small));
                        ImageButton imageButton10 = this.r;
                        if (imageButton10 != null) {
                            imageButton10.setLayoutParams(layoutParams22);
                        }
                        Unit unit16 = Unit.INSTANCE;
                    }
                    int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.ot_tv_icon_padding);
                    ImageButton imageButton11 = this.r;
                    if (imageButton11 != null) {
                        imageButton11.setPaddingRelative(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
                        Unit unit17 = Unit.INSTANCE;
                    }
                }
            }
            String strC3 = c0151dE.a().c();
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strC3)) {
                Button button4 = this.h;
                if (button4 != null) {
                    button4.setText(strC3);
                }
                Button button5 = this.h;
                if (button5 != null) {
                    button5.setVisibility(0);
                }
                if (c0151dE.e()) {
                    String strD2 = c0151dE.a().d();
                    Button button6 = this.h;
                    Intrinsics.checkNotNull(button6);
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button6, strD2, strD);
                } else {
                    C0150c c0150cA3 = c0151dE.a();
                    Button button7 = this.h;
                    Intrinsics.checkNotNull(button7);
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150cA3, button7);
                }
            }
            boolean z = this.K;
            LinearLayout linearLayout5 = z ? this.l : this.k;
            LinearLayout linearLayout6 = this.k;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(z ? 8 : 0);
            }
            LinearLayout linearLayout7 = this.l;
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(this.K ? 0 : 8);
            }
            View view4 = this.n;
            if (view4 != null) {
                view4.setVisibility(this.K ? 0 : 8);
            }
            View view5 = this.n;
            if (view5 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar13 = this.G;
                view5.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, (uVar13 == null || (cE = uVar13.E()) == null) ? null : cE.c()));
                Unit unit18 = Unit.INSTANCE;
            }
            FrameLayout frameLayout = this.m;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams23 = frameLayout.getLayoutParams();
                LinearLayout.LayoutParams layoutParams24 = layoutParams23 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams23 : null;
                if (layoutParams24 != null) {
                    if (!this.K) {
                        f2 = 53.0f;
                    }
                    layoutParams24.weight = f2;
                }
                frameLayout.setLayoutParams(layoutParams24);
                Unit unit19 = Unit.INSTANCE;
            }
            LinearLayout linearLayout8 = this.k;
            if (linearLayout8 != null) {
                linearLayout8.removeView(this.e);
                Unit unit20 = Unit.INSTANCE;
            }
            LinearLayout linearLayout9 = this.k;
            if (linearLayout9 != null) {
                linearLayout9.removeView(this.f);
                Unit unit21 = Unit.INSTANCE;
            }
            LinearLayout linearLayout10 = this.k;
            if (linearLayout10 != null) {
                linearLayout10.removeView(this.g);
                Unit unit22 = Unit.INSTANCE;
            }
            LinearLayout linearLayout11 = this.l;
            if (linearLayout11 != null) {
                linearLayout11.removeView(this.e);
                Unit unit23 = Unit.INSTANCE;
            }
            LinearLayout linearLayout12 = this.l;
            if (linearLayout12 != null) {
                linearLayout12.removeView(this.f);
                Unit unit24 = Unit.INSTANCE;
            }
            LinearLayout linearLayout13 = this.l;
            if (linearLayout13 != null) {
                linearLayout13.removeView(this.g);
                Unit unit25 = Unit.INSTANCE;
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            boolean z2 = com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext) != null;
            ImageButton imageButton12 = this.r;
            if (imageButton12 == null || imageButton12.getVisibility() != 0) {
                Button button8 = this.h;
                if (button8 == null || button8.getVisibility() != 0) {
                    view = (z2 && (textView = this.v) != null && textView.getVisibility() == 0) ? this.v : this.r;
                } else {
                    view = this.h;
                }
            } else {
                view = this.r;
            }
            View view6 = view;
            if (this.K) {
                View view7 = this.o;
                if (view7 != null) {
                    view7.setVisibility(8);
                }
                if (linearLayout5 != null) {
                    List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                    Button button9 = this.e;
                    Intrinsics.checkNotNull(button9);
                    Button button10 = this.f;
                    Intrinsics.checkNotNull(button10);
                    Button button11 = this.g;
                    Intrinsics.checkNotNull(button11);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar14 = this.G;
                    Resources resources = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    this.J = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout5, button9, button10, button11, uVar14, resources);
                    Unit unit26 = Unit.INSTANCE;
                }
            } else {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                Intrinsics.checkNotNull(linearLayout5);
                Button button12 = this.e;
                Intrinsics.checkNotNull(button12);
                Button button13 = this.f;
                Intrinsics.checkNotNull(button13);
                Button button14 = this.g;
                Intrinsics.checkNotNull(button14);
                Intrinsics.checkNotNull(view6);
                View view8 = this.o;
                Intrinsics.checkNotNull(view8);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar15 = this.G;
                Resources resources2 = getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                this.J = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout5, button12, button13, button14, view6, view8, uVar15, resources2);
                Button button15 = this.e;
                Intrinsics.checkNotNull(button15);
                Button button16 = this.f;
                Intrinsics.checkNotNull(button16);
                Button button17 = this.g;
                Intrinsics.checkNotNull(button17);
                a(button15, button16, button17);
            }
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity != null) {
                JSONArray jSONArrayA = a(new com.onetrust.otpublishers.headless.cmp.b(fragmentActivity).g());
                if (jSONArrayA.length() > 0) {
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        int i3 = arguments.containsKey("OT_FOCUSED_PC_LIST_ITEM") ? arguments.getInt("OT_FOCUSED_PC_LIST_ITEM") : 0;
                        Unit unit27 = Unit.INSTANCE;
                        i2 = i3;
                    } else {
                        i2 = 0;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar16 = this.G;
                    Intrinsics.checkNotNull(uVar16);
                    com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b(fragmentActivity, jSONArrayA, this, uVar16, this.u, this.K);
                    this.x = bVar;
                    this.F = i2;
                    bVar.a(i2);
                    RecyclerView recyclerView2 = this.i;
                    if (recyclerView2 != null) {
                        recyclerView2.setAdapter(this.x);
                    }
                    if (jSONArrayA.length() > 0) {
                        a(jSONArrayA.getJSONObject(0));
                    }
                }
                Unit unit28 = Unit.INSTANCE;
            }
            h();
        } catch (IndexOutOfBoundsException e2) {
            OTLogger.c("TVPreferenceCenter", "error while populating PC list" + e2.getMessage());
        } catch (JSONException e3) {
            OTLogger.c("TVPreferenceCenter", "JSON error while populating PC fields" + e3.getMessage());
        }
    }

    public final void f() {
        this.z = c.OTHER;
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(this.F);
        }
        RecyclerView recyclerView2 = this.i;
        if (recyclerView2 != null) {
            recyclerView2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0119h.g(this.f$0);
                }
            }, 500L);
        }
    }

    public final void g() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            this.O.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.d(fragmentActivity)) {
                View view = this.B;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.C;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.D;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                if (!this.K) {
                    Button button = this.f;
                    if (button != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button, R$id.accessibility_focus_bridge_right);
                    }
                    Button button2 = this.g;
                    if (button2 != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button2, R$id.accessibility_focus_bridge_right);
                    }
                    Button button3 = this.e;
                    if (button3 == null) {
                        return;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button3, R$id.accessibility_focus_bridge_right);
                    return;
                }
                View view4 = this.E;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                Button button4 = this.f;
                if (button4 != null) {
                    button4.setNextFocusUpId(R$id.accessibility_focus_bridge_right);
                }
                Button button5 = this.g;
                if (button5 != null) {
                    button5.setNextFocusUpId(R$id.accessibility_focus_bridge_right);
                }
                Button button6 = this.e;
                if (button6 == null) {
                    return;
                }
                button6.setNextFocusUpId(R$id.accessibility_focus_bridge_right);
            }
        }
    }

    public final void h() {
        a();
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null || !com.onetrust.otpublishers.headless.accessibility.a.d(fragmentActivity)) {
            return;
        }
        a(this, this.f, new e());
        a(this, this.g, new f());
        a(this, this.e, new g());
        a(this, this.h, new C0076h());
        a(this, this.r, new i());
        a(this, this.q, new j());
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("h");
        try {
            TraceMachine.enterMethod(this._nr_trace, "h#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "h#onCreate", null);
        }
        super.onCreate(bundle);
        this.a = getActivity();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "h#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "h#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.a;
        Intrinsics.checkNotNull(fragmentActivity);
        int i2 = R$layout.fragment_ot_tv_pc;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c((Context) fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i2, viewGroup, false) : layoutInflater.inflate(i2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        this.M = viewInflate;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.tv_grp_list);
        this.i = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(activity));
            }
        }
        this.e = (Button) viewInflate.findViewById(R$id.tv_btn_confirm);
        this.f = (Button) viewInflate.findViewById(R$id.tv_btn_accept_pc);
        this.g = (Button) viewInflate.findViewById(R$id.tv_btn_reject_pc);
        this.h = (Button) viewInflate.findViewById(R$id.ot_tv_pc_close_button);
        this.j = (RelativeLayout) viewInflate.findViewById(R$id.ot_pc_main);
        this.k = (LinearLayout) viewInflate.findViewById(R$id.tv_btn_layout);
        this.l = (LinearLayout) viewInflate.findViewById(R$id.tv_btn_layout_bottom);
        this.n = viewInflate.findViewById(R$id.button_layout_bottom_divider);
        this.m = (FrameLayout) viewInflate.findViewById(R$id.ot_pc_detail_container);
        this.r = (ImageButton) viewInflate.findViewById(R$id.ot_tv_pc_close);
        this.p = (TextView) viewInflate.findViewById(R$id.ot_tv_close_icon_text);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R$id.ot_pc_tv_back);
        this.q = imageButton;
        ViewParent parent = imageButton != null ? imageButton.getParent() : null;
        this.t = parent instanceof RelativeLayout ? (RelativeLayout) parent : null;
        this.s = (ImageView) viewInflate.findViewById(R$id.ot_tv_pc_logo);
        this.v = (TextView) viewInflate.findViewById(R$id.ot_tv_pc_navigation_layer_title);
        this.o = viewInflate.findViewById(R$id.ot_pc_button_div);
        this.B = viewInflate.findViewById(R$id.pc_focus_redirector);
        this.C = viewInflate.findViewById(R$id.accessibility_focus_bridge_right);
        this.D = viewInflate.findViewById(R$id.accessibility_focus_bridge_left);
        this.E = viewInflate.findViewById(R$id.accessibility_focus_bridge_down);
        View viewFindViewById = viewInflate.findViewById(R$id.ot_progress_pc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.I = (LinearLayout) viewFindViewById;
        ImageButton imageButton2 = this.q;
        if (imageButton2 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton2, R$id.ot_pc_tv_back);
        }
        ImageButton imageButton3 = this.r;
        if (imageButton3 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton3, R$id.ot_tv_pc_close);
        }
        c();
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public final void onDestroyView() {
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.O;
        AccessibilityManager accessibilityManager = this.N;
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.P;
        aVar.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a(accessibilityManager, accessibilityStateChangeListener);
        this.N = null;
        this.M = null;
        super.onDestroyView();
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        C0151d c0151d;
        C0151d c0151d2;
        Intrinsics.checkNotNullParameter(view, "v");
        if (z && (view.getId() == R$id.tv_btn_confirm || view.getId() == R$id.tv_btn_accept_pc || view.getId() == R$id.tv_btn_reject_pc || view.getId() == R$id.ot_tv_pc_close_button || view.getId() == R$id.ot_tv_pc_close || view.getId() == R$id.ot_pc_tv_back)) {
            this.z = c.BUTTONS;
        }
        if (view.getId() == R$id.tv_btn_confirm) {
            Button button = this.e;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, uVar != null ? uVar.L : null);
        }
        if (view.getId() == R$id.tv_btn_reject_pc) {
            Button button2 = this.g;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button2, uVar2 != null ? uVar2.K : null);
        }
        if (view.getId() == R$id.tv_btn_accept_pc) {
            Button button3 = this.f;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.G;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button3, uVar3 != null ? uVar3.J : null);
        }
        if (view.getId() == R$id.ot_tv_pc_close_button) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.G;
            C0150c c0150c = (uVar4 == null || (c0151d2 = uVar4.M) == null) ? null : c0151d2.i;
            if (uVar4 == null || (c0151d = uVar4.M) == null || !c0151d.g) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, this.h, c0150c);
            } else if (c0150c != null) {
                Button button4 = this.h;
                int paddingStart = button4 != null ? button4.getPaddingStart() : 5;
                Button button5 = this.h;
                int paddingTop = button5 != null ? button5.getPaddingTop() : 5;
                Button button6 = this.h;
                int paddingEnd = button6 != null ? button6.getPaddingEnd() : 5;
                Button button7 = this.h;
                int paddingBottom = button7 != null ? button7.getPaddingBottom() : 5;
                Button button8 = this.h;
                ViewGroup.LayoutParams layoutParams = button8 != null ? button8.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                int marginStart = layoutParams2 != null ? layoutParams2.getMarginStart() : 0;
                Button button9 = this.h;
                ViewGroup.LayoutParams layoutParams3 = button9 != null ? button9.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
                int i2 = layoutParams4 != null ? layoutParams4.topMargin : 0;
                Button button10 = this.h;
                ViewGroup.LayoutParams layoutParams5 = button10 != null ? button10.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                int marginEnd = layoutParams6 != null ? layoutParams6.getMarginEnd() : 0;
                Button button11 = this.h;
                ViewGroup.LayoutParams layoutParams7 = button11 != null ? button11.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams8 = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
                int i3 = layoutParams8 != null ? layoutParams8.bottomMargin : 0;
                Button button12 = this.h;
                Intrinsics.checkNotNull(button12);
                String str = c0150c.c;
                String str2 = uVar4.a;
                if (z) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(true, button12, c0150c);
                    button12.setPaintFlags(button12.getPaintFlags() | 8);
                } else {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button12, str, str2);
                }
                Button button13 = this.h;
                if (button13 != null) {
                    button13.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
                }
                Button button14 = this.h;
                ViewGroup.LayoutParams layoutParams9 = button14 != null ? button14.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams10 = layoutParams9 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams9 : null;
                if (layoutParams10 != null) {
                    layoutParams10.setMargins(marginStart, i2, marginEnd, i3);
                    Button button15 = this.h;
                    if (button15 != null) {
                        button15.setLayoutParams(layoutParams10);
                    }
                }
            }
            if (z && (imageView3 = this.s) != null) {
                imageView3.setImportantForAccessibility(1);
            }
        }
        if (view.getId() == R$id.ot_tv_pc_close) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.G;
            C0150c c0150c2 = uVar5 != null ? uVar5.L : null;
            if (c0150c2 != null) {
                ImageButton imageButton = this.r;
                Intrinsics.checkNotNull(imageButton);
                a(imageButton, z, c0150c2);
            }
            if (z && (imageView2 = this.s) != null) {
                imageView2.setImportantForAccessibility(1);
            }
        }
        if (view.getId() == R$id.ot_pc_tv_back) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = this.G;
            C0150c c0150c3 = uVar6 != null ? uVar6.L : null;
            if (c0150c3 != null) {
                ImageButton imageButton2 = this.q;
                Intrinsics.checkNotNull(imageButton2);
                a(imageButton2, z, c0150c3);
            }
            if (!z || (imageView = this.s) == null) {
                return;
            }
            imageView.setImportantForAccessibility(1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        boolean z;
        boolean z2;
        ImageButton imageButton;
        B b;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() == R$id.tv_btn_confirm && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            B b2 = this.c;
            Intrinsics.checkNotNull(b2);
            b2.a(14);
        }
        if ((view.getId() == R$id.tv_btn_confirm || view.getId() == R$id.tv_btn_accept_pc || view.getId() == R$id.tv_btn_reject_pc) && ((com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24 && !this.K) || (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 25 && this.K))) {
            if (this.y) {
                View view2 = this.L;
                if (view2 != null) {
                    view2.requestFocus();
                    this.L = null;
                } else {
                    ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = this.w;
                    if (viewOnKeyListenerC0135m != null) {
                        viewOnKeyListenerC0135m.h();
                    }
                }
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = this.x;
                if (bVar != null) {
                    bVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == R$id.tv_btn_accept_pc && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            B b3 = this.c;
            Intrinsics.checkNotNull(b3);
            b3.a(21);
        }
        if (view.getId() == R$id.tv_btn_reject_pc && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            B b4 = this.c;
            Intrinsics.checkNotNull(b4);
            b4.a(22);
        }
        if (i2 == 4 && keyEvent.getAction() == 1 && (b = this.c) != null) {
            b.a(23);
        }
        if (view.getId() == R$id.ot_tv_pc_close && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
        }
        if (view.getId() == R$id.ot_tv_pc_close_button && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
        }
        if (view.getId() == R$id.ot_pc_tv_back && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 21) {
            B b5 = this.c;
            Intrinsics.checkNotNull(b5);
            b5.a(23);
        }
        if ((view.getId() == R$id.ot_tv_pc_close || view.getId() == R$id.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 26) {
            if (this.K) {
                View view3 = this.L;
                if (view3 != null) {
                    view3.requestFocus();
                    this.L = null;
                } else {
                    ViewOnKeyListenerC0135m viewOnKeyListenerC0135m2 = this.w;
                    if (viewOnKeyListenerC0135m2 != null) {
                        viewOnKeyListenerC0135m2.h();
                    }
                }
            } else {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(this.J);
                this.z = c.BUTTONS;
            }
            return true;
        }
        if ((view.getId() == R$id.ot_tv_pc_close || view.getId() == R$id.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 24) {
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity != null ? !com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity) : false) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            if (this.u && (imageButton = this.q) != null && imageButton.getVisibility() == 0) {
                ImageButton imageButton2 = this.q;
                Intrinsics.checkNotNull(imageButton2);
                imageButton2.requestFocus();
            }
            return true;
        }
        if ((view.getId() == R$id.ot_pc_tv_back) && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 22) {
            FragmentActivity fragmentActivity2 = this.a;
            if (fragmentActivity2 != null ? !com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity2) : false) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            if (!((view.getId() == R$id.ot_pc_tv_back) && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 26)) {
                return false;
            }
            this.y = false;
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar2 = this.x;
            Intrinsics.checkNotNull(bVar2);
            bVar2.notifyDataSetChanged();
            return true;
        }
        ImageButton imageButton3 = this.r;
        if (imageButton3 == null || imageButton3.getVisibility() != 0) {
            Button button = this.h;
            if (button != null && button.getVisibility() == 0) {
                Button button2 = this.h;
                Intrinsics.checkNotNull(button2);
                button2.requestFocus();
            } else if (!this.K) {
                this.y = this.y;
                d();
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(this.J);
                this.z = c.BUTTONS;
            }
        } else {
            ImageButton imageButton4 = this.r;
            Intrinsics.checkNotNull(imageButton4);
            imageButton4.requestFocus();
        }
        return true;
    }

    public final void onResume() {
        super.onResume();
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        LinearLayout linearLayout = this.I;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0 || com.onetrust.otpublishers.headless.cmp.h.i(fragmentActivity)) {
            return;
        }
        OTLogger.a("TVPreferenceCenter", 3, "OTCMPPCTVFragment: Recovering from background - data available, hiding progress bar");
        LinearLayout linearLayout3 = this.I;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.setVisibility(8);
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        View view = getView();
        if (view != null) {
            a(view);
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    public final void onViewCreated(View view, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, (Context) this.a);
        Context context = this.a;
        if (context == null) {
            OTLogger.a("TVPreferenceCenter", 6, "OTCMPPCTVFragment: Context is null in onViewCreated");
            return;
        }
        LinearLayout linearLayout = null;
        if (com.onetrust.otpublishers.headless.cmp.h.i(context)) {
            d dVar = new d(view);
            LinearLayout linearLayout2 = this.I;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
            RelativeLayout relativeLayout = this.j;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(context);
            String str = com.onetrust.otpublishers.headless.cmp.h.b;
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            Intrinsics.checkNotNullParameter(dVar, "callback");
            Intrinsics.checkNotNullParameter(str, "environment");
            aVar2.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar2, str, oTPublishersHeadlessSDK, dVar));
        } else {
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    gVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        gVar = null;
                        z = false;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    gVar = null;
                    z = false;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            Intrinsics.checkNotNull(sharedPreferences);
            String string3 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
            JSONObject jSONObject = (string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3);
            String string4 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
            String str2 = string4 != null ? string4 : "";
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) || str2.length() == 0) {
                OTLogger.a("TVPreferenceCenter", 5, "OTCMPPCTVFragment: No PC/Vendor data available. Dismissing UI.");
                LinearLayout linearLayout3 = this.I;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    linearLayout = linearLayout3;
                }
                linearLayout.setVisibility(8);
                B b = this.c;
                if (b != null) {
                    b.a(23);
                }
            } else {
                OTLogger.a("TVPreferenceCenter", 3, "OTCMPPCTVFragment: PC data available. Rendering UI.");
                LinearLayout linearLayout4 = this.I;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    linearLayout = linearLayout4;
                }
                linearLayout.setVisibility(8);
                RelativeLayout relativeLayout2 = this.j;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
                a(view);
            }
        }
        super.onViewCreated(view, bundle);
        b();
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar3 = this.O;
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.P;
        aVar3.getClass();
        this.N = com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, accessibilityStateChangeListener);
        this.O.getClass();
        if (!com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity)) {
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = this.w;
            if (viewOnKeyListenerC0135m != null) {
                viewOnKeyListenerC0135m.e(false);
                return;
            }
            return;
        }
        g();
        ViewOnKeyListenerC0135m viewOnKeyListenerC0135m2 = this.w;
        if (viewOnKeyListenerC0135m2 != null) {
            viewOnKeyListenerC0135m2.e(true);
        }
        h();
        b();
    }

    public static final void b(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, boolean z) {
        FragmentActivity activity;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        if (!viewOnKeyListenerC0119h.isAdded() || (activity = viewOnKeyListenerC0119h.getActivity()) == null || activity.isFinishing() || (activity2 = viewOnKeyListenerC0119h.getActivity()) == null || activity2.isDestroyed()) {
            return;
        }
        if (!z) {
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = viewOnKeyListenerC0119h.w;
            if (viewOnKeyListenerC0135m != null) {
                viewOnKeyListenerC0135m.e(false);
                return;
            }
            return;
        }
        viewOnKeyListenerC0119h.g();
        ViewOnKeyListenerC0135m viewOnKeyListenerC0135m2 = viewOnKeyListenerC0119h.w;
        if (viewOnKeyListenerC0135m2 != null) {
            viewOnKeyListenerC0135m2.e(true);
        }
        viewOnKeyListenerC0119h.h();
        viewOnKeyListenerC0119h.b();
    }

    public final void c() {
        g();
        Button button = this.e;
        Intrinsics.checkNotNull(button);
        button.setOnKeyListener(this);
        Button button2 = this.f;
        Intrinsics.checkNotNull(button2);
        button2.setOnKeyListener(this);
        Button button3 = this.g;
        Intrinsics.checkNotNull(button3);
        button3.setOnKeyListener(this);
        Button button4 = this.h;
        Intrinsics.checkNotNull(button4);
        button4.setOnKeyListener(this);
        ImageButton imageButton = this.r;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setOnKeyListener(this);
        ImageButton imageButton2 = this.q;
        Intrinsics.checkNotNull(imageButton2);
        imageButton2.setOnKeyListener(this);
        Button button5 = this.e;
        Intrinsics.checkNotNull(button5);
        button5.setOnFocusChangeListener(this);
        Button button6 = this.f;
        Intrinsics.checkNotNull(button6);
        button6.setOnFocusChangeListener(this);
        Button button7 = this.g;
        Intrinsics.checkNotNull(button7);
        button7.setOnFocusChangeListener(this);
        Button button8 = this.h;
        Intrinsics.checkNotNull(button8);
        button8.setOnFocusChangeListener(this);
        ImageButton imageButton3 = this.r;
        Intrinsics.checkNotNull(imageButton3);
        imageButton3.setOnFocusChangeListener(this);
        ImageButton imageButton4 = this.q;
        Intrinsics.checkNotNull(imageButton4);
        imageButton4.setOnFocusChangeListener(this);
        View view = this.B;
        if (view != null) {
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    ViewOnKeyListenerC0119h.b(this.f$0, view2, z);
                }
            });
        }
        View view2 = this.C;
        if (view2 != null) {
            view2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z) {
                    ViewOnKeyListenerC0119h.c(this.f$0, view3, z);
                }
            });
        }
        View view3 = this.D;
        if (view3 != null) {
            view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z) {
                    ViewOnKeyListenerC0119h.d(this.f$0, view4, z);
                }
            });
        }
        View view4 = this.E;
        if (view4 != null) {
            view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda6
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view5, boolean z) {
                    ViewOnKeyListenerC0119h.a(this.f$0, view5, z);
                }
            });
        }
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            Intrinsics.checkNotNullParameter(recyclerView, "<this>");
            recyclerView.addOnScrollListener(new com.onetrust.otpublishers.headless.cmp.ui.helper.i());
        }
    }

    public static final void a(final ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, final boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        View view = viewOnKeyListenerC0119h.M;
        if (view != null) {
            view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0119h.b(this.f$0, z);
                }
            });
        }
    }

    public static final void d(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from RV item section.");
            viewOnKeyListenerC0119h.b(viewOnKeyListenerC0119h.F);
        }
    }

    public final View a(View view) {
        LinearLayout linearLayout = this.I;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) this.a, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(contextRequireContext);
            this.H = fVarA;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB = fVarA != null ? fVarA.b() : null;
            this.G = uVarB;
            if (Intrinsics.areEqual(uVarB != null ? uVarB.p() : null, "bottom")) {
                this.K = true;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
            OTLogger.a("TVPreferenceCenter", "Layout type: " + (uVar != null ? uVar.p() : null));
            OTLogger.a("TVPreferenceCenter", "isBottomLayout: " + this.K);
            Context applicationContext = requireContext().getApplicationContext();
            if (applicationContext != null && this.b == null) {
                this.b = new OTPublishersHeadlessSDK(applicationContext);
            }
            Button button = this.f;
            if (button != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button, -1);
            }
            Button button2 = this.g;
            if (button2 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button2, -1);
            }
            Button button3 = this.e;
            if (button3 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button3, -1);
            }
            View view2 = this.E;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            Button button4 = this.f;
            if (button4 != null) {
                button4.setNextFocusUpId(R$id.accessibility_focus_bridge_right);
            }
            Button button5 = this.g;
            if (button5 != null) {
                button5.setNextFocusUpId(R$id.accessibility_focus_bridge_right);
            }
            Button button6 = this.e;
            if (button6 != null) {
                button6.setNextFocusUpId(R$id.accessibility_focus_bridge_right);
            }
            e();
        }
        return view;
    }

    public static final void f(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        ImageButton imageButton = viewOnKeyListenerC0119h.q;
        if (imageButton == null) {
            return;
        }
        imageButton.setImportantForAccessibility(1);
    }

    public final void d() {
        View view;
        ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = this.w;
        View viewFindFocus = (viewOnKeyListenerC0135m == null || (view = viewOnKeyListenerC0135m.getView()) == null) ? null : view.findFocus();
        if (viewFindFocus != null) {
            this.L = viewFindFocus;
        }
    }

    public static final void b(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            viewOnKeyListenerC0119h.f();
        }
    }

    public final void b() {
        ImageButton imageButton = this.q;
        if (imageButton != null) {
            imageButton.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0119h.f(this.f$0);
                }
            });
        }
        ImageButton imageButton2 = this.q;
        if (imageButton2 != null && imageButton2.getVisibility() == 0) {
            ImageView imageView = this.s;
            if (imageView == null) {
                return;
            }
            imageView.setImportantForAccessibility(2);
            return;
        }
        ImageView imageView2 = this.s;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImportantForAccessibility(1);
    }

    public static final void g(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        RecyclerView recyclerView = viewOnKeyListenerC0119h.i;
        View viewFindViewByPosition = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(viewOnKeyListenerC0119h.F);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final void b(int i2) {
        Lifecycle lifecycle;
        this.y = true;
        ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = this.w;
        if (viewOnKeyListenerC0135m != null && (lifecycle = viewOnKeyListenerC0135m.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda8
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    ViewOnKeyListenerC0119h.b(this.f$0, lifecycleOwner, event);
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i2);
        setArguments(bundle);
    }

    public static final void a(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, View view, boolean z) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        if (z) {
            if (viewOnKeyListenerC0119h.K) {
                viewOnKeyListenerC0119h.y = false;
                viewOnKeyListenerC0119h.d();
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(viewOnKeyListenerC0119h.J);
                viewOnKeyListenerC0119h.z = c.BUTTONS;
                return;
            }
            RecyclerView recyclerView = viewOnKeyListenerC0119h.i;
            View viewFindViewByPosition = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(viewOnKeyListenerC0119h.F);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.requestFocus();
                viewFindViewByPosition.sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public final void a() {
        AccessibilityManager accessibilityManager;
        TextView textView;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            Object systemService = fragmentActivity.getSystemService("accessibility");
            accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
        } else {
            accessibilityManager = null;
        }
        if (accessibilityManager == null || (textView = this.v) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(16384);
        StringBuilder sb = new StringBuilder();
        ViewCompat.setAccessibilityHeading(textView, true);
        sb.append(textView.getText());
        sb.append(". ");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
        sb.append(uVar != null ? uVar.s : null);
        accessibilityEventObtain.setContentDescription(sb);
        accessibilityEventObtain.getText().add(sb);
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        TextView textView2 = this.v;
        if (textView2 != null) {
            textView2.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0119h.e(this.f$0);
                }
            });
        }
    }

    public static final void b(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            View view = viewOnKeyListenerC0119h.L;
            if (view != null) {
                view.requestFocus();
                View view2 = viewOnKeyListenerC0119h.L;
                if (view2 != null) {
                    view2.sendAccessibilityEvent(8);
                }
                viewOnKeyListenerC0119h.L = null;
                return;
            }
            viewOnKeyListenerC0119h.L = null;
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = viewOnKeyListenerC0119h.w;
            if (viewOnKeyListenerC0135m != null) {
                viewOnKeyListenerC0135m.i();
            }
        }
    }

    public final void a(Button button, Button button2, Button button3) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        if (button.getVisibility() == 0 && (button2.getVisibility() == 0 || button3.getVisibility() == 0)) {
            View view = this.o;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.o;
            if (view2 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
                view2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, (uVar == null || (c2 = uVar.y) == null) ? null : c2.c));
                return;
            }
            return;
        }
        View view3 = this.o;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    public final JSONArray a(JSONArray jSONArray) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarL;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
            Intrinsics.checkNotNull(uVar);
            String strB = uVar.F().b();
            if (strB == null) {
                strB = "";
            }
            jSONObject.put("groupName", strB);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
            Intrinsics.checkNotNull(uVar2);
            jSONObject.put("groupDescription", uVar2.E().b());
            jSONObject.put("isAlertNotice", true);
            jSONArray2.put(jSONObject);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.H;
            Intrinsics.checkNotNull(fVar);
            if (fVar.d()) {
                JSONObject jSONObject2 = new JSONObject();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.G;
                jSONObject2.put("groupName", (uVar3 == null || (lVarL = uVar3.L()) == null || (cB = lVarL.b()) == null) ? null : cB.b());
                jSONObject2.put("groupDescription", "");
                jSONObject2.put("IS_PARTNERS_LINK", true);
                jSONArray2.put(jSONObject2);
            }
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                jSONArray2.put(jSONArray.getJSONObject(i2));
            }
            return jSONArray2;
        } catch (JSONException e2) {
            OTLogger.c("OneTrust", "Exception while setting alert notice text, err : " + e2);
            return jSONArray;
        }
    }

    public final void a(ImageView imageView, boolean z, C0150c c0150c) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
        String str = null;
        String str2 = (uVar == null || (c3 = uVar.y) == null) ? null : c3.c;
        if (str2 != null && str2.length() != 0) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
            if (uVar2 != null && (c2 = uVar2.y) != null) {
                str = c2.c;
            }
        } else {
            str = "#808080";
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageView, str);
    }

    public static final void c(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from Button section.");
            if (!viewOnKeyListenerC0119h.y && viewOnKeyListenerC0119h.z == c.BUTTONS) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = viewOnKeyListenerC0119h.x;
                if (bVar != null) {
                    bVar.notifyDataSetChanged();
                    return;
                }
                return;
            }
            viewOnKeyListenerC0119h.b(viewOnKeyListenerC0119h.F);
        }
    }

    public static final void a(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, View view, Function0<Boolean> function0) {
        if (view == null) {
            return;
        }
        view.setAccessibilityDelegate(viewOnKeyListenerC0119h.new k(function0));
    }

    public final void c(int i2) {
        if (i2 == 24) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = this.x;
            Intrinsics.checkNotNull(bVar);
            bVar.notifyDataSetChanged();
        }
        if ((i2 == 22 && !this.K) || (this.K && i2 == 26)) {
            this.y = true;
            d();
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(this.J);
        }
        if (18 == i2) {
            B b = this.c;
            Intrinsics.checkNotNull(b);
            b.a(18);
        }
        if (17 == i2) {
            B b2 = this.c;
            Intrinsics.checkNotNull(b2);
            b2.a(17);
        }
    }

    public final void a(int i2, JSONObject jSONObject) {
        this.z = c.OTHER;
        a(jSONObject);
        if (i2 != -1) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = this.x;
            Intrinsics.checkNotNull(bVar);
            if (i2 != bVar.g) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar2 = this.x;
                Intrinsics.checkNotNull(bVar2);
                bVar2.g = i2;
                this.F = i2;
                this.y = false;
            }
        }
        ImageButton imageButton = this.q;
        if (imageButton != null && imageButton.getVisibility() == 0) {
            ImageView imageView = this.s;
            if (imageView == null) {
                return;
            }
            imageView.setImportantForAccessibility(2);
            return;
        }
        ImageView imageView2 = this.s;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImportantForAccessibility(1);
    }

    public final void a(int i2) {
        Lifecycle lifecycle;
        this.z = c.OTHER;
        this.y = true;
        ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = this.w;
        if (viewOnKeyListenerC0135m != null && (lifecycle = viewOnKeyListenerC0135m.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda9
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    ViewOnKeyListenerC0119h.a(this.f$0, lifecycleOwner, event);
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i2);
        setArguments(bundle);
    }

    public static final void a(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            viewOnKeyListenerC0119h.L = null;
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = viewOnKeyListenerC0119h.w;
            Intrinsics.checkNotNull(viewOnKeyListenerC0135m);
            viewOnKeyListenerC0135m.h();
        }
    }

    public final void a(JSONObject jSONObject) {
        Button button;
        if (jSONObject != null) {
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list2 = this.J;
            Intrinsics.checkNotNullParameter(list2, OTUXParamsKeys.OT_UX_BUTTONS);
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a = list2;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            Intrinsics.checkNotNull(aVar);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.H;
            boolean z = this.K;
            Intrinsics.checkNotNullParameter("GroupDetails", "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar, "otEventListenerSetter");
            Intrinsics.checkNotNullParameter(jSONObject, "groupData");
            Intrinsics.checkNotNullParameter(this, "actionListener");
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m = new ViewOnKeyListenerC0135m();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            viewOnKeyListenerC0135m.setArguments(bundle);
            Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
            boolean z2 = viewOnKeyListenerC0135m.u != null;
            viewOnKeyListenerC0135m.u = jSONObject;
            if (z2) {
                viewOnKeyListenerC0135m.e();
            }
            viewOnKeyListenerC0135m.w = aVar;
            Intrinsics.checkNotNullParameter(this, "actionListener");
            viewOnKeyListenerC0135m.x = this;
            viewOnKeyListenerC0135m.k = oTPublishersHeadlessSDK;
            viewOnKeyListenerC0135m.e0 = fVar;
            Integer numValueOf = null;
            viewOnKeyListenerC0135m.f0 = fVar != null ? fVar.k : null;
            viewOnKeyListenerC0135m.m0 = z;
            this.w = viewOnKeyListenerC0135m;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            int i2 = R$id.ot_pc_detail_container;
            ViewOnKeyListenerC0135m viewOnKeyListenerC0135m2 = this.w;
            Intrinsics.checkNotNull(viewOnKeyListenerC0135m2);
            fragmentTransactionBeginTransaction.replace(i2, viewOnKeyListenerC0135m2).addToBackStack((String) null);
            if (!getChildFragmentManager().isStateSaved()) {
                fragmentTransactionBeginTransaction.commit();
            }
            if (this.K) {
                ImageButton imageButton = this.r;
                if (imageButton == null || imageButton.getVisibility() != 0) {
                    Button button2 = this.h;
                    if (button2 != null && button2.getVisibility() == 0 && (button = this.h) != null) {
                        numValueOf = Integer.valueOf(button.getId());
                    }
                } else {
                    ImageButton imageButton2 = this.r;
                    if (imageButton2 != null) {
                        numValueOf = Integer.valueOf(imageButton2.getId());
                    }
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    ViewOnKeyListenerC0135m viewOnKeyListenerC0135m3 = this.w;
                    if (viewOnKeyListenerC0135m3 != null) {
                        viewOnKeyListenerC0135m3.a(Integer.valueOf(iIntValue));
                    }
                }
            }
        }
    }

    public static final void e(ViewOnKeyListenerC0119h viewOnKeyListenerC0119h) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0119h, "this$0");
        TextView textView = viewOnKeyListenerC0119h.v;
        if (textView == null) {
            return;
        }
        textView.setImportantForAccessibility(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar) {
        if (uVar.s().d()) {
            FragmentActivity fragmentActivity = this.a;
            Intrinsics.checkNotNull(fragmentActivity);
            Object proxyDomainURLString = null;
            if (com.onetrust.otpublishers.headless.Internal.Network.b.a(fragmentActivity)) {
                String strB = uVar.s().b();
                try {
                    proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strB)));
                } catch (MalformedURLException e2) {
                    OTLogger.c("TV_PC", "Error while fetching PC Logo using proxy: " + e2.getMessage());
                }
                String str = proxyDomainURLString;
                ImageView imageView = this.s;
                if (imageView != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ot, 10000, imageView, str, strB, "Preference Center");
                }
                ImageView imageView2 = this.s;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                ImageView imageView3 = this.s;
                if (imageView3 == null) {
                    return;
                }
                imageView3.setContentDescription(uVar.s().a());
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.Network.c.a((Context) this.a) || com.onetrust.otpublishers.headless.Internal.Network.c.b(this.a)) {
                OTConfiguration oTConfiguration = this.A;
                if ((oTConfiguration != null ? oTConfiguration.getPcLogo() : null) != null) {
                    OTLogger.a("TV_PC", "Device offline. Loading offline logo for PC.");
                    ImageView imageView4 = this.s;
                    if (imageView4 != null) {
                        OTConfiguration oTConfiguration2 = this.A;
                        Intrinsics.checkNotNull(oTConfiguration2);
                        imageView4.setImageDrawable(oTConfiguration2.getPcLogo());
                    }
                    ImageView imageView5 = this.s;
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                    }
                    ImageView imageView6 = this.s;
                    if (imageView6 == null) {
                        return;
                    }
                    imageView6.setContentDescription(uVar.s().a());
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView7 = this.s;
        if (imageView7 == null) {
            return;
        }
        imageView7.setVisibility(8);
    }
}
