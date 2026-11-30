package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00022\u00020\u0002:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/k2;", "Landroidx/fragment/app/Fragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPPCTVFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPPCTVFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,957:1\n1#2:958\n*E\n"})
public final class k2 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {

    @Nullable
    public androidx.fragment.app.r a;

    @Nullable
    public OTPublishersHeadlessSDK b;

    @Nullable
    public t c;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a d;

    @Nullable
    public Button e;

    @Nullable
    public Button f;

    @Nullable
    public Button g;

    @Nullable
    public Button h;

    @Nullable
    public RecyclerView i;

    @Nullable
    public RelativeLayout j;

    @Nullable
    public RelativeLayout k;

    @Nullable
    public View l;

    @Nullable
    public TextView m;

    @Nullable
    public ImageButton n;

    @Nullable
    public ImageButton o;

    @Nullable
    public TextView p;

    @Nullable
    public j4 q;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h r;

    @Nullable
    public View s;

    @Nullable
    public View t;

    @Nullable
    public View u;
    public int v;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.z w;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a x;
    public LinearLayout y;
    public Trace z;

    public interface a {
    }

    @SourceDebugExtension({"SMAP\nOTCMPPCTVFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPPCTVFragment$onViewCreated$callback$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,957:1\n39#2,12:958\n*S KotlinDebug\n*F\n+ 1 OTCMPPCTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPPCTVFragment$onViewCreated$callback$1\n*L\n144#1:958,12\n*E\n"})
    public static final class b implements OTCallback {
        public final /* synthetic */ View b;

        public b(View view) {
            this.b = view;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(@NotNull OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "e");
            LinearLayout linearLayout = k2.this.y;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            a aVar = k2.this.c;
            if (aVar != null) {
                ((t) aVar).a(23);
            }
            OTLogger.g("TVPreferenceCenter", "Failed to fetch PC Data : " + oTResponse);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0075  */
        /* JADX WARN: Code duplicated, block: B:15:0x0079  */
        /* JADX WARN: Code duplicated, block: B:16:0x007f  */
        /* JADX WARN: Code duplicated, block: B:19:0x0090  */
        /* JADX WARN: Code duplicated, block: B:20:0x009d  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(@NotNull OTResponse oTResponse) {
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            LinearLayout linearLayout = k2.this.y;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout = k2.this.j;
            Intrinsics.checkNotNull(relativeLayout);
            relativeLayout.setVisibility(0);
            androidx.fragment.app.r rVar = k2.this.a;
            Intrinsics.checkNotNull(rVar);
            SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
            boolean z2 = true;
            if (z) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar = null;
                        z2 = false;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                    z2 = false;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
            editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false);
            editorEdit.apply();
            k2.this.h0(this.b);
        }
    }

    public static final class c extends Lambda implements Function0<Boolean> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            t tVar = k2.this.c;
            if (tVar != null) {
                tVar.a(21);
            }
            return Boolean.TRUE;
        }
    }

    public static final class d extends Lambda implements Function0<Boolean> {
        public d() {
            super(0);
        }

        public final Object invoke() {
            t tVar = k2.this.c;
            if (tVar != null) {
                tVar.a(22);
            }
            return Boolean.TRUE;
        }
    }

    public static final class e extends Lambda implements Function0<Boolean> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            t tVar = k2.this.c;
            if (tVar != null) {
                tVar.a(14);
            }
            return Boolean.TRUE;
        }
    }

    public static final class f extends Lambda implements Function0<Boolean> {
        public f() {
            super(0);
        }

        public final Object invoke() {
            androidx.fragment.app.r activity = k2.this.getActivity();
            if (activity != null) {
                k2 k2Var = k2.this;
                com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, k2Var.b, k2Var.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
            }
            return Boolean.TRUE;
        }
    }

    public static final class g extends Lambda implements Function0<Boolean> {
        public g() {
            super(0);
        }

        public final Object invoke() {
            androidx.fragment.app.r activity = k2.this.getActivity();
            if (activity != null) {
                k2 k2Var = k2.this;
                com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, k2Var.b, k2Var.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
            }
            return Boolean.TRUE;
        }
    }

    public static final class h extends Lambda implements Function0<Boolean> {
        public h() {
            super(0);
        }

        public final Object invoke() {
            t tVar = k2.this.c;
            if (tVar != null) {
                tVar.a(23);
            }
            return Boolean.TRUE;
        }
    }

    public static final class i extends View.AccessibilityDelegate {
        public final /* synthetic */ Lambda a;

        public i(Function0<Boolean> function0) {
            this.a = (Lambda) function0;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            return i == 16 ? ((Boolean) this.a.invoke()).booleanValue() : super.performAccessibilityAction(view, i, bundle);
        }
    }

    public static final void A0(k2 k2Var) {
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        ImageButton imageButton = k2Var.n;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setImportantForAccessibility(1);
    }

    public static final void B0(k2 k2Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from RV item section.");
            k2Var.v0(k2Var.v);
        }
    }

    public static final void D0(k2 k2Var) {
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        RecyclerView recyclerView = k2Var.i;
        Intrinsics.checkNotNull(recyclerView);
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        View viewFindViewByPosition = layoutManager.findViewByPosition(k2Var.v);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public static final void l0(View view, Function0<Boolean> function0) {
        if (view == null) {
            return;
        }
        view.setAccessibilityDelegate(new i(function0));
    }

    public static final void p0(k2 k2Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            k2Var.C0();
        }
    }

    public static final void q0(k2 k2Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            j4 j4Var = k2Var.q;
            Intrinsics.checkNotNull(j4Var);
            j4Var.E0();
        }
    }

    public static final void w0(k2 k2Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from Button section.");
            k2Var.v0(k2Var.v);
        }
    }

    public static final void x0(k2 k2Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        j4 j4Var;
        Intrinsics.checkNotNullParameter(k2Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) != 0 || (j4Var = k2Var.q) == null) {
            return;
        }
        j4Var.F0();
    }

    public final void C0() {
        RecyclerView recyclerView = this.i;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.scrollToPosition(this.v);
        RecyclerView recyclerView2 = this.i;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.i2
            @Override // java.lang.Runnable
            public final void run() {
                k2.D0(this.a);
            }
        }, 500L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final void E0() {
        AccessibilityManager accessibilityManager;
        TextView textView;
        androidx.fragment.app.r rVar = this.a;
        if (rVar != null) {
            Intrinsics.checkNotNullParameter(rVar, "context");
            Object systemService = rVar.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            accessibilityManager = (AccessibilityManager) systemService;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
        } else {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && (textView = this.p) != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            androidx.core.view.r0.o0(textView, true);
            sb.append(textView.getText());
            sb.append(". ");
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.w;
            sb.append(zVar != null ? zVar.u : null);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        androidx.fragment.app.r rVar2 = this.a;
        if (rVar2 == null || !com.onetrust.otpublishers.headless.accessibility.d.m(rVar2)) {
            return;
        }
        l0(this.f, new c());
        l0(this.g, new d());
        l0(this.e, new e());
        l0(this.h, new f());
        l0(this.o, new g());
        l0(this.n, new h());
    }

    public final void a() {
        ImageButton imageButton = this.n;
        Intrinsics.checkNotNull(imageButton);
        imageButton.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.d2
            @Override // java.lang.Runnable
            public final void run() {
                k2.A0(this.a);
            }
        });
    }

    public final View h0(View view) {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(this.a, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(contextRequireContext);
            this.x = aVarA;
            this.w = aVarA != null ? aVarA.k : null;
            Context applicationContext = requireContext().getApplicationContext();
            if (applicationContext != null && this.b == null) {
                this.b = new OTPublishersHeadlessSDK(applicationContext);
            }
            y0();
        }
        return view;
    }

    public final JSONArray k0(JSONArray jSONArray) {
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarK;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.w;
            Intrinsics.checkNotNull(zVar);
            jSONObject.put("groupName", zVar.e().c());
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.w;
            Intrinsics.checkNotNull(zVar2);
            jSONObject.put("groupDescription", zVar2.d().c());
            jSONObject.put("isAlertNotice", true);
            jSONArray2.put(jSONObject);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.x;
            Intrinsics.checkNotNull(aVar);
            if (aVar.d()) {
                JSONObject jSONObject2 = new JSONObject();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.w;
                jSONObject2.put("groupName", (zVar3 == null || (qVarK = zVar3.k()) == null || (cVarB = qVarK.b()) == null) ? null : cVarB.c());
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
            OTLogger.g("OneTrust", "Exception while setting alert notice text, err : " + e2);
            return jSONArray;
        }
    }

    public final void m0(Button button, Button button2, Button button3) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        if (button.getVisibility() != 0 || (button2.getVisibility() != 0 && button3.getVisibility() != 0)) {
            View view = this.l;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.l;
        if (view3 != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.w;
            view3.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, (zVar == null || (cVar = zVar.A) == null) ? null : cVar.c));
        }
    }

    public final void o0(ImageView imageView, boolean z, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.w;
        String str = null;
        String str2 = (zVar == null || (cVar2 = zVar.A) == null) ? null : cVar2.c;
        if (str2 == null || str2.length() == 0) {
            str = "#808080";
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.w;
            if (zVar2 != null && (cVar = zVar2.A) != null) {
                str = cVar.c;
            }
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageView, str);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("h");
        try {
            TraceMachine.enterMethod(this.z, "h#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "h#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.a = getActivity();
        TraceMachine.exitMethod();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.z, "h#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "h#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        androidx.fragment.app.r rVar = this.a;
        Intrinsics.checkNotNull(rVar);
        int i2 = mi0.e.fragment_ot_tv_pc;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i2, viewGroup, false) : layoutInflater.inflate(i2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.tv_grp_list);
        this.i = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(activity));
            }
        }
        this.e = (Button) viewInflate.findViewById(mi0.d.tv_btn_confirm);
        this.f = (Button) viewInflate.findViewById(mi0.d.tv_btn_accept_pc);
        this.g = (Button) viewInflate.findViewById(mi0.d.tv_btn_reject_pc);
        this.h = (Button) viewInflate.findViewById(mi0.d.ot_tv_pc_close_button);
        this.j = (RelativeLayout) viewInflate.findViewById(mi0.d.ot_pc_main);
        this.k = (RelativeLayout) viewInflate.findViewById(mi0.d.tv_btn_layout);
        this.o = (ImageButton) viewInflate.findViewById(mi0.d.ot_tv_pc_close);
        this.m = (TextView) viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        this.n = (ImageButton) viewInflate.findViewById(mi0.d.ot_pc_tv_back);
        this.p = (TextView) viewInflate.findViewById(mi0.d.ot_tv_pc_navigation_layer_title);
        this.l = viewInflate.findViewById(mi0.d.ot_pc_button_div);
        this.s = viewInflate.findViewById(mi0.d.pc_focus_redirector);
        this.t = viewInflate.findViewById(mi0.d.accessibility_focus_bridge_right);
        this.u = viewInflate.findViewById(mi0.d.accessibility_focus_bridge_left);
        View viewFindViewById = viewInflate.findViewById(mi0.d.ot_progress_pc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.y = (LinearLayout) viewFindViewById;
        u0();
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() == mi0.d.tv_btn_confirm) {
            Button button = this.e;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.w;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, zVar != null ? zVar.N : null);
        }
        if (view.getId() == mi0.d.tv_btn_reject_pc) {
            Button button2 = this.g;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.w;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button2, zVar2 != null ? zVar2.M : null);
        }
        if (view.getId() == mi0.d.tv_btn_accept_pc) {
            Button button3 = this.f;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.w;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button3, zVar3 != null ? zVar3.L : null);
        }
        if (view.getId() == mi0.d.ot_tv_pc_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.w;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = (zVar4 == null || (iVar2 = zVar4.O) == null) ? null : iVar2.i;
            if (zVar4 == null || (iVar = zVar4.O) == null || !iVar.g) {
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.h, hVar);
            } else if (hVar != null) {
                Button button4 = this.h;
                Intrinsics.checkNotNull(button4);
                String strF = hVar.f();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = this.w;
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, button4, hVar, strF, zVar5 != null ? zVar5.a : null);
            }
        }
        if (view.getId() == mi0.d.ot_tv_pc_close) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6 = this.w;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = zVar6 != null ? zVar6.N : null;
            if (hVar2 != null) {
                ImageButton imageButton = this.o;
                Intrinsics.checkNotNull(imageButton);
                o0(imageButton, z, hVar2);
            }
        }
        if (view.getId() == mi0.d.ot_pc_tv_back) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7 = this.w;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = zVar7 != null ? zVar7.N : null;
            if (hVar3 != null) {
                ImageButton imageButton2 = this.n;
                Intrinsics.checkNotNull(imageButton2);
                o0(imageButton2, z, hVar3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0186  */
    /* JADX WARN: Code duplicated, block: B:88:0x0190  */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i2, @NotNull KeyEvent keyEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        t tVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() == mi0.d.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 21) {
            t tVar2 = this.c;
            Intrinsics.checkNotNull(tVar2);
            tVar2.a(14);
        }
        if (view.getId() == mi0.d.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 24) {
            j4 j4Var = this.q;
            Intrinsics.checkNotNull(j4Var);
            j4Var.E0();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 24) {
            j4 j4Var2 = this.q;
            Intrinsics.checkNotNull(j4Var2);
            j4Var2.E0();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 24) {
            j4 j4Var3 = this.q;
            Intrinsics.checkNotNull(j4Var3);
            j4Var3.E0();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 21) {
            t tVar3 = this.c;
            Intrinsics.checkNotNull(tVar3);
            tVar3.a(21);
        }
        if (view.getId() == mi0.d.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 21) {
            t tVar4 = this.c;
            Intrinsics.checkNotNull(tVar4);
            tVar4.a(22);
        }
        if (i2 == 4 && keyEvent.getAction() == 1 && (tVar = this.c) != null) {
            tVar.a(23);
        }
        if (view.getId() == mi0.d.ot_tv_pc_close && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
        }
        if (view.getId() == mi0.d.ot_tv_pc_close_button && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
        }
        if (view.getId() == mi0.d.ot_pc_tv_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 21) {
            t tVar5 = this.c;
            Intrinsics.checkNotNull(tVar5);
            tVar5.a(23);
        }
        if ((view.getId() == mi0.d.ot_tv_pc_close || view.getId() == mi0.d.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            Button button = this.e;
            Intrinsics.checkNotNull(button);
            button.requestFocus();
            return true;
        }
        if ((view.getId() == mi0.d.ot_tv_pc_close || view.getId() == mi0.d.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 24) {
            androidx.fragment.app.r rVar = this.a;
            if (rVar != null) {
                Intrinsics.checkNotNullParameter(rVar, "context");
                Intrinsics.checkNotNullParameter(rVar, "context");
                Object systemService = rVar.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                if (!accessibilityManager.isEnabled()) {
                    accessibilityManager = null;
                }
                if (accessibilityManager != null) {
                    Intrinsics.checkNotNullParameter(rVar, "context");
                    Object systemService2 = rVar.getSystemService("uimode");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
                    if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                z = !z3;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            ImageButton imageButton = this.n;
            Intrinsics.checkNotNull(imageButton);
            imageButton.requestFocus();
            return true;
        }
        if ((view.getId() == mi0.d.ot_pc_tv_back) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            androidx.fragment.app.r rVar2 = this.a;
            if (rVar2 != null) {
                Intrinsics.checkNotNullParameter(rVar2, "context");
                Intrinsics.checkNotNullParameter(rVar2, "context");
                Object systemService3 = rVar2.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService3;
                if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null) {
                    Intrinsics.checkNotNullParameter(rVar2, "context");
                    Object systemService4 = rVar2.getSystemService("uimode");
                    Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.app.UiModeManager");
                    if (((UiModeManager) systemService4).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                z5 = !z6;
            } else {
                z5 = false;
            }
            if (z5) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        if (!z4) {
            if (!((view.getId() == mi0.d.ot_pc_tv_back) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26)) {
                return false;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h hVar = this.r;
            Intrinsics.checkNotNull(hVar);
            hVar.notifyDataSetChanged();
            return true;
        }
        ImageButton imageButton2 = this.o;
        if (imageButton2 == null || imageButton2.getVisibility() != 0) {
            Button button2 = this.h;
            if (button2 == null || button2.getVisibility() != 0) {
                Button button3 = this.e;
                Intrinsics.checkNotNull(button3);
                button3.requestFocus();
            } else {
                Button button4 = this.h;
                Intrinsics.checkNotNull(button4);
                button4.requestFocus();
            }
        } else {
            ImageButton imageButton3 = this.o;
            Intrinsics.checkNotNull(imageButton3);
            imageButton3.requestFocus();
        }
        return true;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LinearLayout linearLayout = null;
        if (com.onetrust.otpublishers.headless.cmp.h.v(contextRequireContext)) {
            b bVar = new b(view);
            LinearLayout linearLayout2 = this.y;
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
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            com.onetrust.otpublishers.headless.cmp.api.b bVar2 = new com.onetrust.otpublishers.headless.cmp.api.b(contextRequireContext2);
            String str = com.onetrust.otpublishers.headless.cmp.h.b;
            androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            Intrinsics.checkNotNullParameter(bVar, "callback");
            Intrinsics.checkNotNullParameter(str, "environment");
            bVar2.e(contextRequireContext2, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.j(bVar2, str, oTPublishersHeadlessSDK, bVar));
        } else {
            LinearLayout linearLayout3 = this.y;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout2 = this.j;
            Intrinsics.checkNotNull(relativeLayout2);
            relativeLayout2.setVisibility(0);
            h0(view);
        }
        super.onViewCreated(view, bundle);
        a();
    }

    public final void r0(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            Intrinsics.checkNotNull(aVar);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.x;
            Intrinsics.checkNotNullParameter("GroupDetails", "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar, "otEventListenerSetter");
            Intrinsics.checkNotNullParameter(jSONObject, "groupData");
            Intrinsics.checkNotNullParameter(this, "actionListener");
            j4 j4Var = new j4();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            j4Var.setArguments(bundle);
            Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
            boolean z = j4Var.u != null;
            j4Var.u = jSONObject;
            if (z) {
                j4Var.x0();
            }
            j4Var.w = aVar;
            Intrinsics.checkNotNullParameter(this, "actionListener");
            j4Var.x = this;
            j4Var.k = oTPublishersHeadlessSDK;
            j4Var.q0 = aVar2;
            j4Var.r0 = aVar2 != null ? aVar2.k : null;
            this.q = j4Var;
            androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
            Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
            int i2 = mi0.d.ot_pc_detail_container;
            j4 j4Var2 = this.q;
            Intrinsics.checkNotNull(j4Var2);
            n0VarR.v(i2, j4Var2).i((String) null).k();
        }
    }

    public final void s0(@Nullable JSONObject jSONObject, int i2) {
        r0(jSONObject);
        if (i2 != -1) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h hVar = this.r;
            Intrinsics.checkNotNull(hVar);
            if (i2 != hVar.e) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h hVar2 = this.r;
                Intrinsics.checkNotNull(hVar2);
                hVar2.e = i2;
                this.v = i2;
            }
        }
    }

    public final void u0() {
        androidx.fragment.app.r rVar = this.a;
        if (rVar != null && com.onetrust.otpublishers.headless.accessibility.d.m(rVar)) {
            View view = this.s;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.t;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.u;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            Button button = this.f;
            if (button != null) {
                button.setNextFocusLeftId(mi0.d.accessibility_focus_bridge_right);
            }
            Button button2 = this.g;
            if (button2 != null) {
                button2.setNextFocusLeftId(mi0.d.accessibility_focus_bridge_right);
            }
            Button button3 = this.e;
            if (button3 != null) {
                button3.setNextFocusLeftId(mi0.d.accessibility_focus_bridge_right);
            }
        }
        Button button4 = this.e;
        Intrinsics.checkNotNull(button4);
        button4.setOnKeyListener(this);
        Button button5 = this.f;
        Intrinsics.checkNotNull(button5);
        button5.setOnKeyListener(this);
        Button button6 = this.g;
        Intrinsics.checkNotNull(button6);
        button6.setOnKeyListener(this);
        Button button7 = this.h;
        Intrinsics.checkNotNull(button7);
        button7.setOnKeyListener(this);
        ImageButton imageButton = this.o;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setOnKeyListener(this);
        ImageButton imageButton2 = this.n;
        Intrinsics.checkNotNull(imageButton2);
        imageButton2.setOnKeyListener(this);
        Button button8 = this.e;
        Intrinsics.checkNotNull(button8);
        button8.setOnFocusChangeListener(this);
        Button button9 = this.f;
        Intrinsics.checkNotNull(button9);
        button9.setOnFocusChangeListener(this);
        Button button10 = this.g;
        Intrinsics.checkNotNull(button10);
        button10.setOnFocusChangeListener(this);
        Button button11 = this.h;
        Intrinsics.checkNotNull(button11);
        button11.setOnFocusChangeListener(this);
        ImageButton imageButton3 = this.o;
        Intrinsics.checkNotNull(imageButton3);
        imageButton3.setOnFocusChangeListener(this);
        ImageButton imageButton4 = this.n;
        Intrinsics.checkNotNull(imageButton4);
        imageButton4.setOnFocusChangeListener(this);
        View view4 = this.s;
        if (view4 != null) {
            view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.e2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view5, boolean z) {
                    k2.p0(this.a, view5, z);
                }
            });
        }
        View view5 = this.t;
        if (view5 != null) {
            view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.f2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view6, boolean z) {
                    k2.w0(this.a, view6, z);
                }
            });
        }
        View view6 = this.u;
        if (view6 == null) {
            return;
        }
        view6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.g2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view7, boolean z) {
                k2.B0(this.a, view7, z);
            }
        });
    }

    public final void v0(int i2) {
        androidx.lifecycle.u lifecycle;
        j4 j4Var = this.q;
        if (j4Var != null && (lifecycle = j4Var.getLifecycle()) != null) {
            lifecycle.a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h2
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    k2.x0(this.a, e0Var, aVar);
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i2);
        setArguments(bundle);
    }

    public final void y0() {
        String strQ;
        String strE;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD2;
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVarB;
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVarP;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVarF;
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.w;
            if (zVar == null || (strQ = zVar.q()) == null) {
                strQ = "#FFFFFF";
            }
            RelativeLayout relativeLayout = this.j;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundColor(Color.parseColor(strQ));
            }
            RelativeLayout relativeLayout2 = this.k;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundColor(Color.parseColor(strQ));
            }
            RecyclerView recyclerView = this.i;
            String strM = null;
            if (recyclerView != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.w;
                recyclerView.setBackgroundColor(Color.parseColor((zVar2 == null || (sVarF = zVar2.F()) == null) ? null : sVarF.a()));
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.w;
            Intrinsics.checkNotNull(zVar3);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS = zVar3.s();
            Intrinsics.checkNotNullExpressionValue(hVarS, "getConfirmMyChoiceProperty(...)");
            Button button = this.e;
            Intrinsics.checkNotNull(button);
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVarS, button);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.w;
            Intrinsics.checkNotNull(zVar4);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarN = zVar4.n();
            Intrinsics.checkNotNullExpressionValue(hVarN, "getAcceptAllButtonProperty(...)");
            Button button2 = this.f;
            Intrinsics.checkNotNull(button2);
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVarN, button2);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = this.w;
            Intrinsics.checkNotNull(zVar5);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarM = zVar5.M();
            Intrinsics.checkNotNullExpressionValue(hVarM, "getRejectAllButtonProperty(...)");
            Button button3 = this.g;
            Intrinsics.checkNotNull(button3);
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVarM, button3);
            Button button4 = this.e;
            Intrinsics.checkNotNull(button4);
            Button button5 = this.f;
            Intrinsics.checkNotNull(button5);
            Button button6 = this.g;
            Intrinsics.checkNotNull(button6);
            m0(button4, button5, button6);
            ImageButton imageButton = this.n;
            Intrinsics.checkNotNull(imageButton);
            o0(imageButton, false, hVarS);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6 = this.w;
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVarR = zVar6 != null ? zVar6.r() : null;
            ImageButton imageButton2 = this.o;
            Intrinsics.checkNotNull(imageButton2);
            o0(imageButton2, false, hVarS);
            ImageButton imageButton3 = this.n;
            Intrinsics.checkNotNull(imageButton3);
            imageButton3.setVisibility(0);
            ImageButton imageButton4 = this.n;
            Intrinsics.checkNotNull(imageButton4);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7 = this.w;
            imageButton4.setContentDescription((zVar7 == null || (oVarP = zVar7.p()) == null) ? null : oVarP.b());
            ImageButton imageButton5 = this.o;
            Intrinsics.checkNotNull(imageButton5);
            Integer numValueOf = (iVarR == null || (oVarB = iVarR.b()) == null) ? null : Integer.valueOf(oVarB.c());
            Intrinsics.checkNotNull(numValueOf);
            imageButton5.setVisibility(numValueOf.intValue());
            TextView textView = this.m;
            Intrinsics.checkNotNull(textView);
            com.onetrust.otpublishers.headless.UI.UIProperty.o oVarB2 = iVarR.b();
            Integer numValueOf2 = oVarB2 != null ? Integer.valueOf(oVarB2.c()) : null;
            Intrinsics.checkNotNull(numValueOf2);
            textView.setVisibility(numValueOf2.intValue());
            com.onetrust.otpublishers.headless.UI.UIProperty.o oVarB3 = iVarR.b();
            String strB = oVarB3 != null ? oVarB3.b() : null;
            ImageButton imageButton6 = this.o;
            Intrinsics.checkNotNull(imageButton6);
            if (imageButton6.getVisibility() == 0 && !com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                ImageButton imageButton7 = this.o;
                Intrinsics.checkNotNull(imageButton7);
                imageButton7.setContentDescription(strB);
                TextView textView2 = this.m;
                Intrinsics.checkNotNull(textView2);
                textView2.setText(strB);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar8 = this.w;
            String strE2 = (zVar8 == null || (cVarD2 = zVar8.d()) == null) ? null : cVarD2.e();
            if (strE2 == null || strE2.length() == 0) {
                strE = "#808080";
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar9 = this.w;
                strE = (zVar9 == null || (cVarD = zVar9.d()) == null) ? null : cVarD.e();
            }
            TextView textView3 = this.m;
            Intrinsics.checkNotNull(textView3);
            textView3.setTextColor(Color.parseColor(strE));
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar10 = this.w;
            if (com.onetrust.otpublishers.headless.Internal.d.v(zVar10 != null ? zVar10.m() : null)) {
                strM = "Preference Center - Categories";
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar11 = this.w;
                if (zVar11 != null) {
                    strM = zVar11.m();
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strM)) {
                TextView textView4 = this.p;
                Intrinsics.checkNotNull(textView4);
                textView4.setTextColor(Color.parseColor(strE));
                TextView textView5 = this.p;
                Intrinsics.checkNotNull(textView5);
                textView5.setVisibility(0);
                TextView textView6 = this.p;
                Intrinsics.checkNotNull(textView6);
                textView6.setText(strM);
            }
            String strE3 = iVarR.a().e();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strE3)) {
                Button button7 = this.h;
                Intrinsics.checkNotNull(button7);
                button7.setText(strE3);
                Button button8 = this.h;
                Intrinsics.checkNotNull(button8);
                button8.setVisibility(0);
                if (iVarR.e()) {
                    String strF = iVarR.a().f();
                    Button button9 = this.h;
                    Intrinsics.checkNotNull(button9);
                    com.onetrust.otpublishers.headless.UI.Helper.j.c(button9, strF, strQ);
                } else {
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVarA = iVarR.a();
                    Button button10 = this.h;
                    Intrinsics.checkNotNull(button10);
                    com.onetrust.otpublishers.headless.UI.Helper.j.f(hVarA, button10);
                }
            }
            androidx.fragment.app.r rVar = this.a;
            if (rVar != null) {
                JSONArray jSONArrayK0 = k0(new com.onetrust.otpublishers.headless.cmp.a(rVar).t());
                if (jSONArrayK0.length() > 0) {
                    Bundle arguments = getArguments();
                    int i2 = (arguments == null || !arguments.containsKey("OT_FOCUSED_PC_LIST_ITEM")) ? 0 : arguments.getInt("OT_FOCUSED_PC_LIST_ITEM");
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar12 = this.w;
                    Intrinsics.checkNotNull(zVar12);
                    com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h hVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h(rVar, jSONArrayK0, this, zVar12);
                    this.r = hVar;
                    this.v = i2;
                    hVar.a(i2);
                    RecyclerView recyclerView2 = this.i;
                    if (recyclerView2 != null) {
                        recyclerView2.setAdapter(this.r);
                    }
                    if (jSONArrayK0.length() > 0) {
                        r0(jSONArrayK0.getJSONObject(0));
                    }
                }
            }
            E0();
        } catch (IndexOutOfBoundsException e2) {
            OTLogger.g("TVPreferenceCenter", "error while populating PC list" + e2.getMessage());
        } catch (JSONException e3) {
            OTLogger.g("TVPreferenceCenter", "JSON error while populating PC fields" + e3.getMessage());
        }
    }

    public final void z0(int i2) {
        if (i2 == 24) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.h hVar = this.r;
            Intrinsics.checkNotNull(hVar);
            hVar.notifyDataSetChanged();
        }
        if (i2 == 22) {
            Button button = this.e;
            Intrinsics.checkNotNull(button);
            button.requestFocus();
        }
        if (18 == i2) {
            t tVar = this.c;
            Intrinsics.checkNotNull(tVar);
            tVar.a(18);
        }
        if (17 == i2) {
            t tVar2 = this.c;
            Intrinsics.checkNotNull(tVar2);
            tVar2.a(17);
        }
    }

    public final void a(int i2) {
        androidx.lifecycle.u lifecycle;
        j4 j4Var = this.q;
        if (j4Var != null && (lifecycle = j4Var.getLifecycle()) != null) {
            lifecycle.a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.j2
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    k2.q0(this.a, e0Var, aVar);
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i2);
        setArguments(bundle);
    }
}
