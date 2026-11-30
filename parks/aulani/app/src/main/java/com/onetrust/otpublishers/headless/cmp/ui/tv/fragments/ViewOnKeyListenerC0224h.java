package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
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
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00022\u00020\u0002:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/h;", "Landroidx/fragment/app/Fragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "b", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ViewOnKeyListenerC0224h extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> A = CollectionsKt.emptyList();
    public Trace _nr_trace;
    public FragmentActivity a;
    public OTPublishersHeadlessSDK b;
    public I c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public Button e;
    public Button f;
    public Button g;
    public Button h;
    public RecyclerView i;
    public RelativeLayout j;
    public LinearLayout k;
    public View l;
    public TextView m;
    public ImageButton n;
    public ImageButton o;
    public boolean p;
    public TextView q;
    public ViewOnKeyListenerC0248z r;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b s;
    public View t;
    public View u;
    public View v;
    public int w;
    public com.onetrust.otpublishers.headless.UI.UIProperty.u x;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a y;
    public LinearLayout z;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$c */
    public static final class c implements OTCallback {
        public final /* synthetic */ View b;

        public c(View view) {
            this.b = view;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "e");
            LinearLayout linearLayout = ViewOnKeyListenerC0224h.this.z;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            a aVar = ViewOnKeyListenerC0224h.this.c;
            if (aVar != null) {
                ((I) aVar).a(23);
            }
            OTLogger.c("TVPreferenceCenter", "Failed to fetch PC Data : " + oTResponse);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0076  */
        /* JADX WARN: Code duplicated, block: B:15:0x007a  */
        /* JADX WARN: Code duplicated, block: B:16:0x0080  */
        /* JADX WARN: Code duplicated, block: B:19:0x0091  */
        /* JADX WARN: Code duplicated, block: B:20:0x009e  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(OTResponse oTResponse) {
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            LinearLayout linearLayout = ViewOnKeyListenerC0224h.this.z;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout = ViewOnKeyListenerC0224h.this.j;
            Intrinsics.checkNotNull(relativeLayout);
            relativeLayout.setVisibility(0);
            FragmentActivity fragmentActivity = ViewOnKeyListenerC0224h.this.a;
            Intrinsics.checkNotNull(fragmentActivity);
            SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
            boolean z2 = true;
            if (z) {
                if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar = null;
                        z2 = false;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    aVar = null;
                    z2 = false;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
            editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false);
            editorEdit.apply();
            ViewOnKeyListenerC0224h.this.a(this.b);
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$d */
    public static final class d extends Lambda implements Function0<Boolean> {
        public d() {
            super(0);
        }

        public final Object invoke() {
            I i = ViewOnKeyListenerC0224h.this.c;
            if (i != null) {
                i.a(21);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$e */
    public static final class e extends Lambda implements Function0<Boolean> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            I i = ViewOnKeyListenerC0224h.this.c;
            if (i != null) {
                i.a(22);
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
            I i = ViewOnKeyListenerC0224h.this.c;
            if (i != null) {
                i.a(14);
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
            FragmentActivity activity = ViewOnKeyListenerC0224h.this.getActivity();
            if (activity != null) {
                ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = ViewOnKeyListenerC0224h.this;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, viewOnKeyListenerC0224h.b, viewOnKeyListenerC0224h.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$h, reason: collision with other inner class name */
    public static final class C0038h extends Lambda implements Function0<Boolean> {
        public C0038h() {
            super(0);
        }

        public final Object invoke() {
            FragmentActivity activity = ViewOnKeyListenerC0224h.this.getActivity();
            if (activity != null) {
                ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = ViewOnKeyListenerC0224h.this;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, viewOnKeyListenerC0224h.b, viewOnKeyListenerC0224h.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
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
            I i = ViewOnKeyListenerC0224h.this.c;
            if (i != null) {
                i.a(23);
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$j */
    public static final class j extends View.AccessibilityDelegate {
        public final /* synthetic */ Lambda a;

        public j(Function0<Boolean> function0) {
            this.a = (Lambda) function0;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            return i == 16 ? ((Boolean) this.a.invoke()).booleanValue() : super.performAccessibilityAction(view, i, bundle);
        }
    }

    public final void d() {
        RecyclerView recyclerView = this.i;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.scrollToPosition(this.w);
        RecyclerView recyclerView2 = this.i;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnKeyListenerC0224h.d(this.f$0);
            }
        }, 500L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final void e() {
        AccessibilityManager accessibilityManager;
        TextView textView;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            Object systemService = fragmentActivity.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            accessibilityManager = (AccessibilityManager) systemService;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
        } else {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && (textView = this.q) != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            ViewCompat.setAccessibilityHeading(textView, true);
            StringBuilder sbAppend = sb.append(textView.getText()).append(". ");
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.x;
            sbAppend.append(uVar != null ? uVar.u : null);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        FragmentActivity fragmentActivity2 = this.a;
        if (fragmentActivity2 == null || !com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity2)) {
            return;
        }
        a(this.f, new d());
        a(this.g, new e());
        a(this.e, new f());
        a(this.h, new g());
        a(this.o, new C0038h());
        a(this.n, new i());
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("h");
        try {
            TraceMachine.enterMethod(this._nr_trace, "h#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "h#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.a = getActivity();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "h#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "h#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.a;
        Intrinsics.checkNotNull(fragmentActivity);
        int i2 = R.layout.fragment_ot_tv_pc;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i2, viewGroup, false) : layoutInflater.inflate(i2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_grp_list);
        this.i = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(activity));
            }
        }
        this.e = (Button) viewInflate.findViewById(R.id.tv_btn_confirm);
        this.f = (Button) viewInflate.findViewById(R.id.tv_btn_accept_pc);
        this.g = (Button) viewInflate.findViewById(R.id.tv_btn_reject_pc);
        this.h = (Button) viewInflate.findViewById(R.id.ot_tv_pc_close_button);
        this.j = (RelativeLayout) viewInflate.findViewById(R.id.ot_pc_main);
        this.k = (LinearLayout) viewInflate.findViewById(R.id.tv_btn_layout);
        this.o = (ImageButton) viewInflate.findViewById(R.id.ot_tv_pc_close);
        this.m = (TextView) viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        this.n = (ImageButton) viewInflate.findViewById(R.id.ot_pc_tv_back);
        this.q = (TextView) viewInflate.findViewById(R.id.ot_tv_pc_navigation_layer_title);
        this.l = viewInflate.findViewById(R.id.ot_pc_button_div);
        this.t = viewInflate.findViewById(R.id.pc_focus_redirector);
        this.u = viewInflate.findViewById(R.id.accessibility_focus_bridge_right);
        this.v = viewInflate.findViewById(R.id.accessibility_focus_bridge_left);
        View viewFindViewById = viewInflate.findViewById(R.id.ot_progress_pc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.z = (LinearLayout) viewFindViewById;
        ImageButton imageButton = this.n;
        if (imageButton != null) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton, R.id.ot_pc_tv_back);
        }
        ImageButton imageButton2 = this.o;
        if (imageButton2 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.k.b(imageButton2, R.id.ot_tv_pc_close);
        }
        b();
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        C0203d c0203d;
        C0203d c0203d2;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() == R.id.tv_btn_confirm) {
            Button button = this.e;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.x;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, uVar != null ? uVar.N : null);
        }
        if (view.getId() == R.id.tv_btn_reject_pc) {
            Button button2 = this.g;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.x;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, uVar2 != null ? uVar2.M : null);
        }
        if (view.getId() == R.id.tv_btn_accept_pc) {
            Button button3 = this.f;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.x;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button3, uVar3 != null ? uVar3.L : null);
        }
        if (view.getId() == R.id.ot_tv_pc_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = this.x;
            C0202c c0202c = (uVar4 == null || (c0203d2 = uVar4.O) == null) ? null : c0203d2.i;
            if (uVar4 == null || (c0203d = uVar4.O) == null || !c0203d.g) {
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.h, c0202c);
            } else if (c0202c != null) {
                Button button4 = this.h;
                Intrinsics.checkNotNull(button4);
                String strE = c0202c.e();
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = this.x;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, button4, c0202c, strE, uVar5 != null ? uVar5.a : null);
            }
        }
        if (view.getId() == R.id.ot_tv_pc_close) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = this.x;
            C0202c c0202c2 = uVar6 != null ? uVar6.N : null;
            if (c0202c2 != null) {
                ImageButton imageButton = this.o;
                Intrinsics.checkNotNull(imageButton);
                a(imageButton, z, c0202c2);
            }
        }
        if (view.getId() == R.id.ot_pc_tv_back) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7 = this.x;
            C0202c c0202c3 = uVar7 != null ? uVar7.N : null;
            if (c0202c3 != null) {
                ImageButton imageButton2 = this.n;
                Intrinsics.checkNotNull(imageButton2);
                a(imageButton2, z, c0202c3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:122:0x0204  */
    /* JADX WARN: Code duplicated, block: B:83:0x0187  */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        boolean z;
        ImageButton imageButton;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        I i3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() == R.id.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 21) {
            I i4 = this.c;
            Intrinsics.checkNotNull(i4);
            i4.a(14);
        }
        if (view.getId() == R.id.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 24) {
            ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = this.r;
            Intrinsics.checkNotNull(viewOnKeyListenerC0248z);
            viewOnKeyListenerC0248z.f();
            return true;
        }
        if (view.getId() == R.id.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 24) {
            ViewOnKeyListenerC0248z viewOnKeyListenerC0248z2 = this.r;
            Intrinsics.checkNotNull(viewOnKeyListenerC0248z2);
            viewOnKeyListenerC0248z2.f();
            return true;
        }
        if (view.getId() == R.id.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 24) {
            ViewOnKeyListenerC0248z viewOnKeyListenerC0248z3 = this.r;
            Intrinsics.checkNotNull(viewOnKeyListenerC0248z3);
            viewOnKeyListenerC0248z3.f();
            return true;
        }
        if (view.getId() == R.id.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 21) {
            I i5 = this.c;
            Intrinsics.checkNotNull(i5);
            i5.a(21);
        }
        if (view.getId() == R.id.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 21) {
            I i6 = this.c;
            Intrinsics.checkNotNull(i6);
            i6.a(22);
        }
        if (i2 == 4 && keyEvent.getAction() == 1 && (i3 = this.c) != null) {
            i3.a(23);
        }
        if (view.getId() == R.id.ot_tv_pc_close && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
        }
        if (view.getId() == R.id.ot_tv_pc_close_button && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
        }
        if (view.getId() == R.id.ot_pc_tv_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 21) {
            I i7 = this.c;
            Intrinsics.checkNotNull(i7);
            i7.a(23);
        }
        if ((view.getId() == R.id.ot_tv_pc_close || view.getId() == R.id.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(this.A);
            return true;
        }
        if ((view.getId() == R.id.ot_tv_pc_close || view.getId() == R.id.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 24) {
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity != null) {
                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                Object systemService = fragmentActivity.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                if (!accessibilityManager.isEnabled()) {
                    accessibilityManager = null;
                }
                if (accessibilityManager != null) {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                    Object systemService2 = fragmentActivity.getSystemService("uimode");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
                    if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                z = !z2;
            } else {
                z = false;
            }
            if (z) {
                if (this.p && (imageButton = this.n) != null && imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = this.n;
                    Intrinsics.checkNotNull(imageButton2);
                    imageButton2.requestFocus();
                }
                return true;
            }
        }
        if ((view.getId() == R.id.ot_pc_tv_back) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            FragmentActivity fragmentActivity2 = this.a;
            if (fragmentActivity2 != null) {
                Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                Object systemService3 = fragmentActivity2.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService3;
                if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null) {
                    Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                    Object systemService4 = fragmentActivity2.getSystemService("uimode");
                    Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.app.UiModeManager");
                    if (((UiModeManager) systemService4).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                z4 = !z5;
            } else {
                z4 = false;
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (!z3) {
            if (!((view.getId() == R.id.ot_pc_tv_back) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26)) {
                return false;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = this.s;
            Intrinsics.checkNotNull(bVar);
            bVar.notifyDataSetChanged();
            return true;
        }
        ImageButton imageButton3 = this.o;
        if (imageButton3 == null || imageButton3.getVisibility() != 0) {
            Button button = this.h;
            if (button == null || button.getVisibility() != 0) {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(this.A);
            } else {
                Button button2 = this.h;
                Intrinsics.checkNotNull(button2);
                button2.requestFocus();
            }
        } else {
            ImageButton imageButton4 = this.o;
            Intrinsics.checkNotNull(imageButton4);
            imageButton4.requestFocus();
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, (Context) this.a);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LinearLayout linearLayout = null;
        if (com.onetrust.otpublishers.headless.cmp.g.i(contextRequireContext)) {
            c cVar = new c(view);
            LinearLayout linearLayout2 = this.z;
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
            com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(contextRequireContext2);
            String str = com.onetrust.otpublishers.headless.cmp.g.b;
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            Intrinsics.checkNotNullParameter(cVar, "callback");
            Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            aVar.a(contextRequireContext2, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar, str, oTPublishersHeadlessSDK, cVar));
        } else {
            LinearLayout linearLayout3 = this.z;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout2 = this.j;
            Intrinsics.checkNotNull(relativeLayout2);
            relativeLayout2.setVisibility(0);
            a(view);
        }
        super.onViewCreated(view, bundle);
        a();
    }

    public static final void c(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from RV item section.");
            viewOnKeyListenerC0224h.b(viewOnKeyListenerC0224h.w);
        }
    }

    public final View a(View view) {
        LinearLayout linearLayout = this.z;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) this.a, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(contextRequireContext);
            this.y = aVarA;
            this.x = aVarA != null ? aVarA.k : null;
            Context applicationContext = requireContext().getApplicationContext();
            if (applicationContext != null && this.b == null) {
                this.b = new OTPublishersHeadlessSDK(applicationContext);
            }
            c();
        }
        return view;
    }

    public static final void b(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from Button section.");
            viewOnKeyListenerC0224h.b(viewOnKeyListenerC0224h.w);
        }
    }

    public static final void d(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        RecyclerView recyclerView = viewOnKeyListenerC0224h.i;
        Intrinsics.checkNotNull(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        View viewFindViewByPosition = layoutManager.findViewByPosition(viewOnKeyListenerC0224h.w);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public static final void c(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        ImageButton imageButton = viewOnKeyListenerC0224h.n;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setImportantForAccessibility(1);
    }

    public final void b() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null && com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity)) {
            View view = this.t;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.u;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.v;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            Button button = this.f;
            if (button != null) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(button, R.id.accessibility_focus_bridge_right);
            }
            Button button2 = this.g;
            if (button2 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(button2, R.id.accessibility_focus_bridge_right);
            }
            Button button3 = this.e;
            if (button3 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(button3, R.id.accessibility_focus_bridge_right);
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
        View view4 = this.t;
        if (view4 != null) {
            view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view5, boolean z) {
                    ViewOnKeyListenerC0224h.a(this.f$0, view5, z);
                }
            });
        }
        View view5 = this.u;
        if (view5 != null) {
            view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view6, boolean z) {
                    ViewOnKeyListenerC0224h.b(this.f$0, view6, z);
                }
            });
        }
        View view6 = this.v;
        if (view6 != null) {
            view6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view7, boolean z) {
                    ViewOnKeyListenerC0224h.c(this.f$0, view7, z);
                }
            });
        }
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            Intrinsics.checkNotNullParameter(recyclerView, "<this>");
            recyclerView.addOnScrollListener(new com.onetrust.otpublishers.headless.UI.Helper.j());
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02f4  */
    public final void c() {
        String strD;
        String strC;
        View view;
        TextView textView;
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cD;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cD2;
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVarB;
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVarC;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVarS;
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.x;
            if (uVar == null || (strD = uVar.d()) == null) {
                strD = "#FFFFFF";
            }
            RelativeLayout relativeLayout = this.j;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundColor(Color.parseColor(strD));
            }
            LinearLayout linearLayout = this.k;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(Color.parseColor(strD));
            }
            RecyclerView recyclerView = this.i;
            String strM = null;
            if (recyclerView != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.x;
                recyclerView.setBackgroundColor(Color.parseColor((uVar2 == null || (nVarS = uVar2.s()) == null) ? null : nVarS.a()));
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.x;
            Intrinsics.checkNotNull(uVar3);
            C0202c c0202cF = uVar3.f();
            Intrinsics.checkNotNullExpressionValue(c0202cF, "getConfirmMyChoiceProperty(...)");
            Button button = this.e;
            Intrinsics.checkNotNull(button);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202cF, button);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = this.x;
            Intrinsics.checkNotNull(uVar4);
            C0202c c0202cA = uVar4.a();
            Intrinsics.checkNotNullExpressionValue(c0202cA, "getAcceptAllButtonProperty(...)");
            Button button2 = this.f;
            Intrinsics.checkNotNull(button2);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202cA, button2);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = this.x;
            Intrinsics.checkNotNull(uVar5);
            C0202c c0202cZ = uVar5.z();
            Intrinsics.checkNotNullExpressionValue(c0202cZ, "getRejectAllButtonProperty(...)");
            Button button3 = this.g;
            Intrinsics.checkNotNull(button3);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202cZ, button3);
            ImageButton imageButton = this.n;
            Intrinsics.checkNotNull(imageButton);
            a((ImageView) imageButton, false, c0202cF);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = this.x;
            C0203d c0203dE = uVar6 != null ? uVar6.e() : null;
            ImageButton imageButton2 = this.o;
            Intrinsics.checkNotNull(imageButton2);
            a((ImageView) imageButton2, false, c0202cF);
            ImageButton imageButton3 = this.n;
            Intrinsics.checkNotNull(imageButton3);
            imageButton3.setVisibility(this.p ? 0 : 8);
            TextView textView2 = this.q;
            ViewGroup.LayoutParams layoutParams = textView2 != null ? textView2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                ImageButton imageButton4 = this.n;
                layoutParams2.setMarginStart((imageButton4 == null || imageButton4.getVisibility() != 0) ? 0 : getResources().getDimensionPixelSize(R.dimen.ot_margin_small));
                TextView textView3 = this.q;
                if (textView3 != null) {
                    textView3.setLayoutParams(layoutParams2);
                }
            }
            ImageButton imageButton5 = this.n;
            Intrinsics.checkNotNull(imageButton5);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7 = this.x;
            imageButton5.setContentDescription((uVar7 == null || (jVarC = uVar7.c()) == null) ? null : jVarC.b());
            ImageButton imageButton6 = this.o;
            Intrinsics.checkNotNull(imageButton6);
            Integer numValueOf = (c0203dE == null || (jVarB = c0203dE.b()) == null) ? null : Integer.valueOf(jVarB.c());
            Intrinsics.checkNotNull(numValueOf);
            imageButton6.setVisibility(numValueOf.intValue());
            TextView textView4 = this.m;
            Intrinsics.checkNotNull(textView4);
            com.onetrust.otpublishers.headless.UI.UIProperty.j jVarB2 = c0203dE.b();
            Integer numValueOf2 = jVarB2 != null ? Integer.valueOf(jVarB2.c()) : null;
            Intrinsics.checkNotNull(numValueOf2);
            textView4.setVisibility(numValueOf2.intValue());
            com.onetrust.otpublishers.headless.UI.UIProperty.j jVarB3 = c0203dE.b();
            String strB = jVarB3 != null ? jVarB3.b() : null;
            ImageButton imageButton7 = this.o;
            Intrinsics.checkNotNull(imageButton7);
            if (imageButton7.getVisibility() == 0 && !com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                ImageButton imageButton8 = this.o;
                Intrinsics.checkNotNull(imageButton8);
                imageButton8.setContentDescription(strB);
                TextView textView5 = this.m;
                Intrinsics.checkNotNull(textView5);
                textView5.setText(strB);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar8 = this.x;
            String strC2 = (uVar8 == null || (cD2 = uVar8.D()) == null) ? null : cD2.c();
            if (strC2 != null && strC2.length() != 0) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar9 = this.x;
                strC = (uVar9 == null || (cD = uVar9.D()) == null) ? null : cD.c();
            } else {
                strC = "#808080";
            }
            TextView textView6 = this.m;
            Intrinsics.checkNotNull(textView6);
            textView6.setTextColor(Color.parseColor(strC));
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar10 = this.x;
            if (com.onetrust.otpublishers.headless.Internal.d.d(uVar10 != null ? uVar10.M() : null)) {
                strM = "Preference Center - Categories";
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar11 = this.x;
                if (uVar11 != null) {
                    strM = uVar11.M();
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strM)) {
                TextView textView7 = this.q;
                Intrinsics.checkNotNull(textView7);
                textView7.setTextColor(Color.parseColor(strC));
                TextView textView8 = this.q;
                Intrinsics.checkNotNull(textView8);
                textView8.setVisibility(0);
                TextView textView9 = this.q;
                Intrinsics.checkNotNull(textView9);
                textView9.setText(strM);
            }
            String strD2 = c0203dE.a().d();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strD2)) {
                Button button4 = this.h;
                Intrinsics.checkNotNull(button4);
                button4.setText(strD2);
                Button button5 = this.h;
                Intrinsics.checkNotNull(button5);
                button5.setVisibility(0);
                if (!c0203dE.e()) {
                    C0202c c0202cA2 = c0203dE.a();
                    Button button6 = this.h;
                    Intrinsics.checkNotNull(button6);
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202cA2, button6);
                } else {
                    String strE = c0203dE.a().e();
                    Button button7 = this.h;
                    Intrinsics.checkNotNull(button7);
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(button7, strE, strD);
                }
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            boolean z = com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext) != null;
            ImageButton imageButton9 = this.o;
            if (imageButton9 == null || imageButton9.getVisibility() != 0) {
                Button button8 = this.h;
                if (button8 == null || button8.getVisibility() != 0) {
                    view = (z && (textView = this.q) != null && textView.getVisibility() == 0) ? this.q : this.o;
                } else {
                    view = this.h;
                }
            } else {
                view = this.o;
            }
            View view2 = view;
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            LinearLayout linearLayout2 = this.k;
            Intrinsics.checkNotNull(linearLayout2);
            Button button9 = this.e;
            Intrinsics.checkNotNull(button9);
            Button button10 = this.f;
            Intrinsics.checkNotNull(button10);
            Button button11 = this.g;
            Intrinsics.checkNotNull(button11);
            Intrinsics.checkNotNull(view2);
            View view3 = this.l;
            Intrinsics.checkNotNull(view3);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar12 = this.x;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            this.A = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout2, button9, button10, button11, view2, view3, uVar12, resources, null);
            Button button12 = this.e;
            Intrinsics.checkNotNull(button12);
            Button button13 = this.f;
            Intrinsics.checkNotNull(button13);
            Button button14 = this.g;
            Intrinsics.checkNotNull(button14);
            a(button12, button13, button14);
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity != null) {
                JSONArray jSONArrayA = a(new com.onetrust.otpublishers.headless.cmp.a(fragmentActivity).d());
                if (jSONArrayA.length() > 0) {
                    Bundle arguments = getArguments();
                    int i2 = (arguments == null || !arguments.containsKey("OT_FOCUSED_PC_LIST_ITEM")) ? 0 : arguments.getInt("OT_FOCUSED_PC_LIST_ITEM");
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar13 = this.x;
                    Intrinsics.checkNotNull(uVar13);
                    viewOnKeyListenerC0224h = this;
                    com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b(fragmentActivity, jSONArrayA, viewOnKeyListenerC0224h, uVar13, this.p);
                    viewOnKeyListenerC0224h.s = bVar;
                    viewOnKeyListenerC0224h.w = i2;
                    bVar.a(i2);
                    RecyclerView recyclerView2 = viewOnKeyListenerC0224h.i;
                    if (recyclerView2 != null) {
                        recyclerView2.setAdapter(viewOnKeyListenerC0224h.s);
                    }
                    if (jSONArrayA.length() > 0) {
                        viewOnKeyListenerC0224h.a(jSONArrayA.getJSONObject(0));
                    }
                } else {
                    viewOnKeyListenerC0224h = this;
                }
            } else {
                viewOnKeyListenerC0224h = this;
            }
            viewOnKeyListenerC0224h.e();
        } catch (IndexOutOfBoundsException e2) {
            OTLogger.c("TVPreferenceCenter", "error while populating PC list" + e2.getMessage());
        } catch (JSONException e3) {
            OTLogger.c("TVPreferenceCenter", "JSON error while populating PC fields" + e3.getMessage());
        }
    }

    public static final void a(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            viewOnKeyListenerC0224h.d();
        }
    }

    public final void a() {
        ImageButton imageButton = this.n;
        Intrinsics.checkNotNull(imageButton);
        imageButton.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnKeyListenerC0224h.c(this.f$0);
            }
        });
    }

    public final void a(Button button, Button button2, Button button3) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        if (button.getVisibility() == 0 && (button2.getVisibility() == 0 || button3.getVisibility() == 0)) {
            View view = this.l;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.l;
            if (view2 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.x;
                view2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, (uVar == null || (c2 = uVar.A) == null) ? null : c2.c));
                return;
            }
            return;
        }
        View view3 = this.l;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    public final JSONArray a(JSONArray jSONArray) {
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarK;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.x;
            Intrinsics.checkNotNull(uVar);
            String strB = uVar.E().b();
            if (strB == null) {
                strB = "";
            }
            jSONObject.put("groupName", strB);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.x;
            Intrinsics.checkNotNull(uVar2);
            jSONObject.put("groupDescription", uVar2.D().b());
            jSONObject.put("isAlertNotice", true);
            jSONArray2.put(jSONObject);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.y;
            Intrinsics.checkNotNull(aVar);
            if (aVar.d()) {
                JSONObject jSONObject2 = new JSONObject();
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.x;
                jSONObject2.put("groupName", (uVar3 == null || (lVarK = uVar3.K()) == null || (cB = lVarK.b()) == null) ? null : cB.b());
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

    public final void a(ImageView imageView, boolean z, C0202c c0202c) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c3;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.x;
        String str = null;
        String str2 = (uVar == null || (c3 = uVar.A) == null) ? null : c3.c;
        if (str2 != null && str2.length() != 0) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.x;
            if (uVar2 != null && (c2 = uVar2.A) != null) {
                str = c2.c;
            }
        } else {
            str = "#808080";
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageView, str);
    }

    public static final void a(View view, Function0<Boolean> function0) {
        if (view == null) {
            return;
        }
        view.setAccessibilityDelegate(new j(function0));
    }

    public final void a(JSONObject jSONObject, int i2) {
        a(jSONObject);
        if (i2 != -1) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = this.s;
            Intrinsics.checkNotNull(bVar);
            if (i2 != bVar.f) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar2 = this.s;
                Intrinsics.checkNotNull(bVar2);
                bVar2.f = i2;
                this.w = i2;
            }
        }
    }

    public final void a(int i2) {
        Lifecycle lifecycle;
        ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = this.r;
        if (viewOnKeyListenerC0248z != null && (lifecycle = viewOnKeyListenerC0248z.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda2
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    ViewOnKeyListenerC0224h.a(this.f$0, lifecycleOwner, event);
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i2);
        setArguments(bundle);
    }

    public static final void a(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = viewOnKeyListenerC0224h.r;
            Intrinsics.checkNotNull(viewOnKeyListenerC0248z);
            viewOnKeyListenerC0248z.f();
        }
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            Intrinsics.checkNotNull(aVar);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.y;
            Intrinsics.checkNotNullParameter("GroupDetails", "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar, "otEventListenerSetter");
            Intrinsics.checkNotNullParameter(jSONObject, "groupData");
            Intrinsics.checkNotNullParameter(this, "actionListener");
            ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = new ViewOnKeyListenerC0248z();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            viewOnKeyListenerC0248z.setArguments(bundle);
            Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
            boolean z = viewOnKeyListenerC0248z.u != null;
            viewOnKeyListenerC0248z.u = jSONObject;
            if (z) {
                viewOnKeyListenerC0248z.c();
            }
            viewOnKeyListenerC0248z.w = aVar;
            Intrinsics.checkNotNullParameter(this, "actionListener");
            viewOnKeyListenerC0248z.x = this;
            viewOnKeyListenerC0248z.k = oTPublishersHeadlessSDK;
            viewOnKeyListenerC0248z.d0 = aVar2;
            viewOnKeyListenerC0248z.e0 = aVar2 != null ? aVar2.k : null;
            this.r = viewOnKeyListenerC0248z;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            int i2 = R.id.ot_pc_detail_container;
            ViewOnKeyListenerC0248z viewOnKeyListenerC0248z2 = this.r;
            Intrinsics.checkNotNull(viewOnKeyListenerC0248z2);
            fragmentTransactionBeginTransaction.replace(i2, viewOnKeyListenerC0248z2).addToBackStack((String) null).commit();
        }
    }

    public final void b(int i2) {
        Lifecycle lifecycle;
        ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = this.r;
        if (viewOnKeyListenerC0248z != null && (lifecycle = viewOnKeyListenerC0248z.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h$$ExternalSyntheticLambda0
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    ViewOnKeyListenerC0224h.b(this.f$0, lifecycleOwner, event);
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i2);
        setArguments(bundle);
    }

    public static final void b(ViewOnKeyListenerC0224h viewOnKeyListenerC0224h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        ViewOnKeyListenerC0248z viewOnKeyListenerC0248z;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) != 0 || (viewOnKeyListenerC0248z = viewOnKeyListenerC0224h.r) == null) {
            return;
        }
        viewOnKeyListenerC0248z.g();
    }

    public final void c(int i2) {
        if (i2 == 24) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b bVar = this.s;
            Intrinsics.checkNotNull(bVar);
            bVar.notifyDataSetChanged();
        }
        if (i2 == 22) {
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(this.A);
        }
        if (18 == i2) {
            I i3 = this.c;
            Intrinsics.checkNotNull(i3);
            i3.a(18);
        }
        if (17 == i2) {
            I i4 = this.c;
            Intrinsics.checkNotNull(i4);
            i4.a(17);
        }
    }
}
