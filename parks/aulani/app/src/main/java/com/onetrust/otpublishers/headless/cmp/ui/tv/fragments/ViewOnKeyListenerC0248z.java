package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.CompoundButtonCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.C0180h;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/z;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/c$a;", "", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ViewOnKeyListenerC0248z extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a, TraceFieldInterface {
    public static final /* synthetic */ int k0 = 0;
    public LinearLayout A;
    public LinearLayout B;
    public LinearLayout C;
    public LinearLayout D;
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public Button H;
    public Button I;
    public Button J;
    public LinearLayout K;
    public ImageView L;
    public ImageView M;
    public ImageView N;
    public ImageView O;
    public ImageView P;
    public TextView Q;
    public CheckBox R;
    public CheckBox S;
    public CheckBox T;
    public CheckBox U;
    public String V;
    public ImageView W;
    public LinearLayout X;
    public TextView Y;
    public View Z;
    public Trace _nr_trace;
    public TextView a0;
    public NestedScrollView b0;
    public TextView c;
    public TextView d;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a d0;
    public TextView e;
    public com.onetrust.otpublishers.headless.UI.UIProperty.u e0;
    public TextView f;
    public com.onetrust.otpublishers.headless.UI.UIProperty.t f0;
    public TextView g;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b g0;
    public RecyclerView h;
    public Context i;
    public View i0;
    public TextView j;
    public boolean j0;
    public OTPublishersHeadlessSDK k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public View q;
    public Button r;
    public Button s;
    public TextView t;
    public JSONObject u;
    public LinearLayout v;
    public com.onetrust.otpublishers.headless.Internal.Event.a w;
    public ViewOnKeyListenerC0224h x;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c y;
    public View z;
    public final String a = "TVPCDetail";
    public final String b = "pcTvDownFocusLockedView";
    public final ArrayList<View> c0 = new ArrayList<>();
    public boolean h0 = true;

    public static final void d(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public static void e(View view) {
        List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
        int iB = com.onetrust.otpublishers.headless.cmp.ui.tv.a.b();
        if (iB == -1) {
            iB = R.id.tv_btn_confirm;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(view, iB);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    public final boolean a(View view) {
        TextView textView;
        View view2;
        TextView textView2;
        TextView textView3;
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        View view3 = null;
        if (com.onetrust.otpublishers.headless.accessibility.a.a(context) != null) {
            Context context2 = this.i;
            Intrinsics.checkNotNull(context2);
            if (!com.onetrust.otpublishers.headless.accessibility.a.b(context2)) {
                Context context3 = this.i;
                Intrinsics.checkNotNull(context3);
                if (!com.onetrust.otpublishers.headless.accessibility.a.d(context3)) {
                    View view4 = this.i0;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                    } else {
                        view3 = view4;
                    }
                    view3.setVisibility(8);
                    if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if ((textView4.getId() == R.id.tv_category_desc || textView4.getId() == R.id.ot_iab_legal_desc_tv) && (textView3 = this.d) != null) {
                            textView3.setNextFocusDownId(R.id.tv_category_desc);
                        }
                    }
                }
            } else if (view instanceof TextView) {
                textView = (TextView) view;
                if (textView.getId() != R.id.tv_category_desc || textView.getId() == R.id.ot_iab_legal_desc_tv) {
                    OTLogger.a(this.b, this.a + "Skipping focus lock because content is scrollable");
                    view2 = this.i0;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
                    } else {
                        view3 = view2;
                    }
                    view3.setVisibility(0);
                    textView2 = this.d;
                    if (textView2 != null) {
                        textView2.setNextFocusDownId(R.id.pc_groupdetail_bottom_spacer);
                    }
                    return true;
                }
            }
        } else if (view instanceof TextView) {
            textView = (TextView) view;
            if (textView.getId() != R.id.tv_category_desc) {
            }
            OTLogger.a(this.b, this.a + "Skipping focus lock because content is scrollable");
            view2 = this.i0;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
            } else {
                view3 = view2;
            }
            view3.setVisibility(0);
            textView2 = this.d;
            if (textView2 != null) {
                textView2.setNextFocusDownId(R.id.pc_groupdetail_bottom_spacer);
            }
            return true;
        }
        return (view instanceof RecyclerView) || c(view);
    }

    public final void b() {
        NestedScrollView nestedScrollView = this.b0;
        if (nestedScrollView != null && nestedScrollView.canScrollVertically(1)) {
            OTLogger.a(this.b, this.a + "Skipping focus lock because content is scrollable");
            return;
        }
        for (int size = this.c0.size(); size > 0; size--) {
            View view = this.c0.get(size - 1);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            View view2 = view;
            if (view2.getVisibility() == 0 && view2.isFocusable()) {
                OTLogger.a(this.b, this.a + "Locking the Focus to the last visible item " + size);
                OTLogger.a(this.b, this.a + "Locking the Focus to the last visible item " + view2.getClass().getName());
                if (a(view2)) {
                    return;
                }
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

    public final void f() {
        RecyclerView recyclerView;
        Sequence children;
        View view;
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
            if (((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) C0180h.a(contextRequireContext, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) && (button = this.r) != null) {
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
            if (((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) == null || ((UiModeManager) C0180h.a(contextRequireContext2, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) && (linearLayout2 = this.A) != null) {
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
            if (((accessibilityManager3.isEnabled() ? accessibilityManager3 : null) == null || ((UiModeManager) C0180h.a(contextRequireContext3, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) && (linearLayout = this.B) != null) {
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
        if (textView.getVisibility() != 0) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.g0;
            if (bVar == null || !bVar.e || (recyclerView = this.h) == null || (children = ViewGroupKt.getChildren(recyclerView)) == null || (view = (View) SequencesKt.first(children)) == null) {
                return;
            }
            view.requestFocus();
            return;
        }
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
        Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
        Object systemService4 = contextRequireContext4.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager4 = (AccessibilityManager) systemService4;
        if ((accessibilityManager4.isEnabled() ? accessibilityManager4 : null) == null || ((UiModeManager) C0180h.a(contextRequireContext4, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setNextFocusUpId(R.id.tv_category_title);
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setFocusableInTouchMode(true);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setNextFocusUpId(R.id.tv_category_title);
            }
        }
        TextView textView5 = this.d;
        Intrinsics.checkNotNull(textView5);
        textView5.requestFocus();
    }

    public final void g() {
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
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.z$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0248z.d(view);
                }
            }, 1000L);
        }
    }

    public final boolean h() {
        if (this.h0) {
            CheckBox checkBox = this.R;
            Intrinsics.checkNotNull(checkBox);
            boolean z = !checkBox.isChecked();
            CheckBox checkBox2 = this.R;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(z);
            OTLogger.a(this.a, "updateStatusForConsentCheckBox: " + z);
            d(z);
            return z;
        }
        CheckBox checkBox3 = this.T;
        Intrinsics.checkNotNull(checkBox3);
        if (checkBox3.isChecked()) {
            return false;
        }
        d(true);
        CheckBox checkBox4 = this.T;
        Intrinsics.checkNotNull(checkBox4);
        checkBox4.setChecked(true);
        CheckBox checkBox5 = this.U;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setChecked(false);
        return true;
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("z");
        try {
            TraceMachine.enterMethod(this._nr_trace, "z#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "z#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.i = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        C0203d c0203d;
        TextView textView;
        try {
            TraceMachine.enterMethod(this._nr_trace, "z#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "z#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context contextRequireContext = requireContext();
        int i = R.layout.ot_pc_groupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(contextRequireContext) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        b(viewInflate);
        this.j0 = com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext());
        c();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.d0;
        if (aVar != null && (uVar = aVar.k) != null && (c0203d = uVar.O) != null && c0203d.f == 8 && !c0203d.g && c0203d.h.c == 8 && (textView = this.c) != null) {
            textView.setNextFocusUpId(R.id.tv_category_title);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h;
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h2;
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h3;
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h4;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            ViewOnKeyListenerC0224h viewOnKeyListenerC0224h5 = this.x;
            if (viewOnKeyListenerC0224h5 != null) {
                viewOnKeyListenerC0224h5.c(22);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            ViewOnKeyListenerC0224h viewOnKeyListenerC0224h6 = this.x;
            if (viewOnKeyListenerC0224h6 != null) {
                viewOnKeyListenerC0224h6.c(24);
            }
            return true;
        }
        if (this.h0) {
            if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.R;
                Intrinsics.checkNotNull(checkBox);
                boolean z = !checkBox.isChecked();
                CheckBox checkBox2 = this.R;
                if (checkBox2 != null) {
                    checkBox2.setChecked(z);
                }
                d(z);
                TextView textView = this.f;
                Intrinsics.checkNotNull(textView);
                ViewCompat.setAccessibilityDelegate(textView, new C0244v(z));
            } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                CheckBox checkBox3 = this.S;
                if (checkBox3 != null) {
                    Intrinsics.checkNotNull(checkBox3);
                    checkBox3.setChecked(!checkBox3.isChecked());
                }
                TextView textView2 = this.g;
                Intrinsics.checkNotNull(textView2);
                ViewCompat.setAccessibilityDelegate(textView2, new C0245w(this));
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.sendAccessibilityEvent(2048);
            }
        } else {
            if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                CheckBox checkBox4 = this.T;
                Intrinsics.checkNotNull(checkBox4);
                if (!checkBox4.isChecked()) {
                    d(true);
                    CheckBox checkBox5 = this.T;
                    if (checkBox5 != null) {
                        checkBox5.setChecked(true);
                    }
                    CheckBox checkBox6 = this.U;
                    if (checkBox6 != null) {
                        checkBox6.setChecked(false);
                    }
                }
            } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                CheckBox checkBox7 = this.U;
                Intrinsics.checkNotNull(checkBox7);
                if (!checkBox7.isChecked()) {
                    d(false);
                    CheckBox checkBox8 = this.T;
                    if (checkBox8 != null) {
                        checkBox8.setChecked(false);
                    }
                    CheckBox checkBox9 = this.U;
                    if (checkBox9 != null) {
                        checkBox9.setChecked(true);
                    }
                }
            }
            TextView textView4 = this.f;
            Intrinsics.checkNotNull(textView4);
            ViewCompat.setAccessibilityDelegate(textView4, new C0246x(this));
            TextView textView5 = this.g;
            Intrinsics.checkNotNull(textView5);
            ViewCompat.setAccessibilityDelegate(textView5, new C0247y(this));
            TextView textView6 = this.f;
            Intrinsics.checkNotNull(textView6);
            textView6.sendAccessibilityEvent(2048);
        }
        if (view.getId() == R.id.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            e();
        }
        if (view.getId() == R.id.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                ViewOnFocusChangeListenerC0235l viewOnFocusChangeListenerC0235l = new ViewOnFocusChangeListenerC0235l();
                viewOnFocusChangeListenerC0235l.g = this.d0;
                JSONObject jSONObject = this.u;
                if (jSONObject != null) {
                    Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                    boolean z2 = viewOnFocusChangeListenerC0235l.f != null;
                    viewOnFocusChangeListenerC0235l.f = jSONObject;
                    if (z2) {
                        viewOnFocusChangeListenerC0235l.b();
                    }
                }
                viewOnFocusChangeListenerC0235l.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            }
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            ViewOnKeyListenerC0224h viewOnKeyListenerC0224h7 = this.x;
            if (viewOnKeyListenerC0224h7 != null) {
                viewOnKeyListenerC0224h7.c(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            ViewOnKeyListenerC0224h viewOnKeyListenerC0224h8 = this.x;
            if (viewOnKeyListenerC0224h8 != null) {
                viewOnKeyListenerC0224h8.c(24);
            }
            return true;
        }
        if (view.getId() == R.id.ot_iab_legal_desc_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24 && (viewOnKeyListenerC0224h4 = this.x) != null) {
            viewOnKeyListenerC0224h4.c(24);
        }
        if (view.getId() == R.id.tv_category_desc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            ViewOnKeyListenerC0224h viewOnKeyListenerC0224h9 = this.x;
            if (viewOnKeyListenerC0224h9 != null) {
                viewOnKeyListenerC0224h9.c(24);
            }
            return true;
        }
        if (view.getId() == R.id.tv_category_title && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24 && (viewOnKeyListenerC0224h3 = this.x) != null) {
            viewOnKeyListenerC0224h3.c(24);
        }
        if (view.getId() == R.id.tv_btn_google_vendor && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (viewOnKeyListenerC0224h2 = this.x) != null) {
            viewOnKeyListenerC0224h2.c(18);
        }
        if (view.getId() == R.id.tv_btn_iab_vendor && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (viewOnKeyListenerC0224h = this.x) != null) {
            viewOnKeyListenerC0224h.c(17);
        }
        if (view.getId() == R.id.list_of_sdks_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            d();
        }
        return false;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, this.i);
        b();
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
            ViewCompat.setAccessibilityDelegate(textView6, new C0240q(this));
        }
        Button button = this.I;
        if (button != null) {
            button.setAccessibilityDelegate(new r(this));
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && (textView = this.g) != null) {
            ViewCompat.setAccessibilityDelegate(textView, new C0241s(this));
        }
        Button button2 = this.H;
        if (button2 != null) {
            button2.setAccessibilityDelegate(new C0242t(this));
        }
        Button button3 = this.J;
        if (button3 != null) {
            button3.setAccessibilityDelegate(new C0243u(this));
        }
        Button button4 = this.r;
        if (button4 != null) {
            button4.setAccessibilityDelegate(new C0236m(this));
        }
        Button button5 = this.s;
        if (button5 != null) {
            button5.setAccessibilityDelegate(new C0237n(this));
        }
        LinearLayout linearLayout2 = this.A;
        if (linearLayout2 != null) {
            linearLayout2.setAccessibilityDelegate(new C0238o(this));
        }
        LinearLayout linearLayout3 = this.B;
        if (linearLayout3 != null) {
            linearLayout3.setAccessibilityDelegate(new C0239p(this));
        }
        Context context = this.i;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService2 = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService2;
            if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null && ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4) {
                StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
            }
            for (TextView textView7 : CollectionsKt.listOf(new TextView[]{this.l, this.m, this.n, this.o, this.p, this.Q, this.j, this.c, this.t})) {
                if (textView7 != null) {
                    textView7.setFocusableInTouchMode(true);
                    textView7.setFocusable(true);
                }
            }
            TextView textView8 = this.Q;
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

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        C0202c c0202c;
        C0202c c0202c2;
        C0202c c0202c3;
        C0202c c0202c4;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.e0;
        if (uVar == null || (c = uVar.A) == null || (str2 = c.c) == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.e0;
            str = (uVar2 == null || (c2 = uVar2.A) == null) ? null : c2.c;
            Intrinsics.checkNotNull(str);
        }
        if (view.getId() == R.id.tv_sg_card_on) {
            if (z) {
                CheckBox checkBox = this.T;
                if (checkBox != null) {
                    checkBox.setImportantForAccessibility(1);
                }
                CheckBox checkBox2 = this.R;
                if (checkBox2 != null) {
                    checkBox2.setImportantForAccessibility(1);
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.e0;
                String str3 = (uVar3 == null || (c0202c4 = uVar3.N) == null) ? null : c0202c4.j;
                Intrinsics.checkNotNull(str3);
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = this.e0;
                String str4 = (uVar4 == null || (c0202c3 = uVar4.N) == null) ? null : c0202c3.i;
                Intrinsics.checkNotNull(str4);
                a(str3, str4);
            } else {
                CheckBox checkBox3 = this.T;
                if (checkBox3 != null) {
                    checkBox3.setImportantForAccessibility(2);
                }
                CheckBox checkBox4 = this.R;
                if (checkBox4 != null) {
                    checkBox4.setImportantForAccessibility(2);
                }
                a(str, this.V);
            }
        }
        if (view.getId() == R.id.tv_sg_card_off) {
            if (z) {
                CheckBox checkBox5 = this.U;
                if (checkBox5 != null) {
                    checkBox5.setImportantForAccessibility(1);
                }
                CheckBox checkBox6 = this.S;
                if (checkBox6 != null) {
                    checkBox6.setImportantForAccessibility(1);
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = this.e0;
                String str5 = (uVar5 == null || (c0202c2 = uVar5.N) == null) ? null : c0202c2.j;
                Intrinsics.checkNotNull(str5);
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = this.e0;
                String str6 = (uVar6 == null || (c0202c = uVar6.N) == null) ? null : c0202c.i;
                Intrinsics.checkNotNull(str6);
                b(str5, str6);
            } else {
                CheckBox checkBox7 = this.U;
                if (checkBox7 != null) {
                    checkBox7.setImportantForAccessibility(2);
                }
                CheckBox checkBox8 = this.S;
                if (checkBox8 != null) {
                    checkBox8.setImportantForAccessibility(2);
                }
                b(str, this.V);
            }
        }
        if (view.getId() == R.id.list_of_partners_tv) {
            Button button = this.H;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7 = this.e0;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, uVar7 != null ? uVar7.N : null);
        }
        if (view.getId() == R.id.list_of_policy_link_tv) {
            Button button2 = this.I;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar8 = this.e0;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, uVar8 != null ? uVar8.N : null);
        }
        if (view.getId() == R.id.list_of_sdks_tv) {
            Button button3 = this.J;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar9 = this.e0;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button3, uVar9 != null ? uVar9.N : null);
        }
        if (view.getId() == R.id.tv_btn_google_vendor) {
            Button button4 = this.s;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar10 = this.e0;
            C0202c c0202c5 = uVar10 != null ? uVar10.N : null;
            Intrinsics.checkNotNull(c0202c5);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button4, c0202c5);
        }
        if (view.getId() == R.id.tv_btn_iab_vendor) {
            Button button5 = this.r;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar11 = this.e0;
            C0202c c0202c6 = uVar11 != null ? uVar11.N : null;
            Intrinsics.checkNotNull(c0202c6);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button5, c0202c6);
        }
    }

    public final void e() {
        I i;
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
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject.optBoolean("isIabPurpose")) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("groupId");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = jSONObjectOptJSONObject.optString("type");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    map.put(strOptString3, strOptString4);
                }
            }
        }
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = this.x;
        if (viewOnKeyListenerC0224h == null || (i = viewOnKeyListenerC0224h.c) == null) {
            return;
        }
        i.i = 4;
        i.b(1);
        i.a(map, true, false);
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
                new com.onetrust.otpublishers.headless.Internal.Helper.K(context).a(oTPublishersHeadlessSDK, strOptString, z);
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

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    public final void c() {
        boolean z;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA;
        JSONObject jSONObject;
        String strOptString;
        String str;
        String strOptString2;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        CheckBox checkBox;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar;
        ViewOnKeyListenerC0248z viewOnKeyListenerC0248z;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar;
        TextView textView;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarF;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarP;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarF2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB3;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarP2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB4;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cN;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.onetrust.otpublishers.headless.cmp.ui.tv.d.b(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.d0;
        Intrinsics.checkNotNull(aVar);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(contextRequireContext2, jSONObject2, aVar);
        String strL = null;
        this.f0 = aVarA != null ? aVarA.a() : null;
        JSONObject jSONObject3 = this.u;
        this.g0 = jSONObject3 != null ? com.onetrust.otpublishers.headless.cmp.f.a(jSONObject3) : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.d0;
        if (aVar2 == null || !aVar2.d()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.d0;
            String strH = (aVar3 == null || (tVarA = aVar3.a()) == null) ? null : tVarA.h();
            if (strH == null || strH.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        this.h0 = z;
        Context contextRequireContext3 = requireContext();
        TextView textView2 = this.c;
        Intrinsics.checkNotNull(textView2);
        JSONObject jSONObject4 = this.u;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(contextRequireContext3, textView2, jSONObject4 != null ? jSONObject4.optString("groupName") : null, this.j0);
        try {
            JSONObject jSONObject5 = this.u;
            String strOptString3 = jSONObject5 != null ? jSONObject5.optString("vendorsLinkedInfo") : null;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                Context contextRequireContext4 = requireContext();
                TextView textView3 = this.a0;
                Intrinsics.checkNotNull(textView3);
                com.onetrust.otpublishers.headless.UI.Helper.i.a(contextRequireContext4, textView3, strOptString3, this.j0);
                TextView textView4 = this.a0;
                Intrinsics.checkNotNull(textView4);
                textView4.setVisibility(0);
                TextView textView5 = this.a0;
                Intrinsics.checkNotNull(textView5);
                com.onetrust.otpublishers.headless.UI.UIProperty.t tVar2 = this.f0;
                textView5.setTextColor(Color.parseColor((tVar2 == null || (cN = tVar2.n()) == null) ? null : cN.c()));
            } else {
                TextView textView6 = this.a0;
                Intrinsics.checkNotNull(textView6);
                textView6.setVisibility(8);
            }
        } catch (JSONException e) {
            OTLogger.c(this.a, "json exception on vendor count calculation" + e.getMessage());
        }
        TextView textView7 = this.f;
        Intrinsics.checkNotNull(textView7);
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar3 = this.f0;
        textView7.setText(tVar3 != null ? tVar3.a() : null);
        TextView textView8 = this.g;
        Intrinsics.checkNotNull(textView8);
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar4 = this.f0;
        textView8.setText(tVar4 != null ? tVar4.g() : null);
        TextView textView9 = this.j;
        Intrinsics.checkNotNull(textView9);
        textView9.setVisibility(8);
        TextView textView10 = this.d;
        Intrinsics.checkNotNull(textView10);
        textView10.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.g0;
        Boolean boolValueOf = bVar != null ? Boolean.valueOf(bVar.g()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject jSONObject6 = this.u;
            Intrinsics.checkNotNull(jSONObject6);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject6.optString("descriptionLegal"))) {
                TextView textView11 = this.j;
                Intrinsics.checkNotNull(textView11);
                textView11.setVisibility(0);
                Context contextRequireContext5 = requireContext();
                TextView textView12 = this.j;
                Intrinsics.checkNotNull(textView12);
                JSONObject jSONObject7 = this.u;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(contextRequireContext5, textView12, jSONObject7 != null ? jSONObject7.optString("descriptionLegal") : null, this.j0);
            } else {
                jSONObject = this.u;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("groupDescription");
                } else {
                    strOptString = null;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    TextView textView13 = this.d;
                    Intrinsics.checkNotNull(textView13);
                    textView13.setVisibility(0);
                }
                Context contextRequireContext6 = requireContext();
                TextView textView14 = this.d;
                Intrinsics.checkNotNull(textView14);
                com.onetrust.otpublishers.headless.UI.Helper.i.a(contextRequireContext6, textView14, strOptString, this.j0);
            }
        } else {
            jSONObject = this.u;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("groupDescription");
            } else {
                strOptString = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                TextView textView15 = this.d;
                Intrinsics.checkNotNull(textView15);
                textView15.setVisibility(0);
            }
            Context contextRequireContext7 = requireContext();
            TextView textView16 = this.d;
            Intrinsics.checkNotNull(textView16);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(contextRequireContext7, textView16, strOptString, this.j0);
        }
        Button button = this.H;
        Intrinsics.checkNotNull(button);
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar5 = this.f0;
        button.setText((tVar5 == null || (lVarP2 = tVar5.p()) == null || (cB4 = lVarP2.b()) == null) ? null : cB4.b());
        Button button2 = this.I;
        Intrinsics.checkNotNull(button2);
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar6 = this.f0;
        button2.setText((tVar6 == null || (lVarF2 = tVar6.f()) == null || (cB3 = lVarF2.b()) == null) ? null : cB3.b());
        LinearLayout linearLayout = this.C;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.D;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.g0;
        Boolean boolValueOf2 = bVar2 != null ? Boolean.valueOf(bVar2.g()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar7 = this.f0;
            String strB = (tVar7 == null || (lVarP = tVar7.p()) == null || (cB2 = lVarP.b()) == null) ? null : cB2.b();
            if (strB != null && strB.length() != 0) {
                LinearLayout linearLayout3 = this.C;
                Intrinsics.checkNotNull(linearLayout3);
                linearLayout3.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.g0;
        Boolean boolValueOf3 = bVar3 != null ? Boolean.valueOf(bVar3.b()) : null;
        Intrinsics.checkNotNull(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar8 = this.f0;
            String strB2 = (tVar8 == null || (lVarF = tVar8.f()) == null || (cB = lVarF.b()) == null) ? null : cB.b();
            if (strB2 != null && strB2.length() != 0) {
                LinearLayout linearLayout4 = this.D;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.e0;
        Intrinsics.checkNotNull(uVar);
        String str3 = uVar.a;
        Intrinsics.checkNotNull(str3);
        this.V = com.onetrust.otpublishers.headless.UI.Helper.i.b(str3);
        String str4 = uVar.A.c;
        if (str4 != null && str4.length() > 0) {
            str = uVar.A.c;
            Intrinsics.checkNotNull(str);
        } else {
            str = "#696969";
        }
        TextView textView17 = this.d;
        if (textView17 != null) {
            textView17.setTextColor(Color.parseColor(str));
        }
        TextView textView18 = this.c;
        if (textView18 != null) {
            textView18.setTextColor(Color.parseColor(str));
        }
        LinearLayout linearLayout5 = this.v;
        if (linearLayout5 != null) {
            linearLayout5.setBackgroundColor(Color.parseColor(this.V));
        }
        View view = this.z;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor(str));
        }
        TextView textView19 = this.e;
        if (textView19 != null) {
            textView19.setTextColor(Color.parseColor(str));
        }
        TextView textView20 = this.j;
        if (textView20 != null) {
            textView20.setTextColor(Color.parseColor(str));
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.H, uVar.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.I, uVar.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.J, uVar.N);
        a(str, this.V);
        b(str, this.V);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.k;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        JSONObject jSONObject8 = this.u;
        Intrinsics.checkNotNull(jSONObject8);
        if (oTPublishersHeadlessSDK2.getPurposeConsentLocal(jSONObject8.optString("groupId")) == 1) {
            CheckBox checkBox2 = this.T;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.U;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
        } else {
            CheckBox checkBox4 = this.U;
            Intrinsics.checkNotNull(checkBox4);
            checkBox4.setChecked(true);
            CheckBox checkBox5 = this.T;
            Intrinsics.checkNotNull(checkBox5);
            checkBox5.setChecked(false);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.g0;
        Intrinsics.checkNotNull(bVar4);
        a(bVar4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.g0;
        Intrinsics.checkNotNull(bVar5);
        if (bVar5.f()) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.e0;
            Intrinsics.checkNotNull(uVar2);
            LinearLayout linearLayout6 = this.A;
            Intrinsics.checkNotNull(linearLayout6);
            linearLayout6.setVisibility(8);
            LinearLayout linearLayout7 = this.B;
            Intrinsics.checkNotNull(linearLayout7);
            linearLayout7.setVisibility(8);
            String str5 = uVar2.J.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                TextView textView21 = this.Q;
                if (textView21 != null) {
                    textView21.setVisibility(0);
                }
                TextView textView22 = this.Q;
                if (textView22 != null) {
                    textView22.setText(str5);
                }
                TextView textView23 = this.Q;
                if (textView23 != null) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.t tVar9 = this.f0;
                    textView23.setTextColor(Color.parseColor((tVar9 == null || (c = tVar9.m) == null) ? null : c.c));
                }
                TextView textView24 = this.Q;
                if (textView24 != null) {
                    textView24.setFocusableInTouchMode(true);
                }
                TextView textView25 = this.Q;
                if (textView25 != null) {
                    textView25.setFocusable(true);
                }
                TextView textView26 = this.Q;
                if (textView26 != null) {
                    textView26.setImportantForAccessibility(1);
                }
            }
        } else {
            Intrinsics.checkNotNull(this.g0);
            JSONObject jSONObject9 = this.u;
            boolean zOptBoolean = jSONObject9 != null ? jSONObject9.optBoolean("isAlertNotice") : false;
            if (this.h0 && !zOptBoolean) {
                OTLogger.a(this.a, 3, "Showing Consent Toggle UI");
                CheckBox checkBox6 = this.T;
                if (checkBox6 != null) {
                    checkBox6.setVisibility(8);
                }
                CheckBox checkBox7 = this.U;
                if (checkBox7 != null) {
                    checkBox7.setVisibility(8);
                }
                TextView textView27 = this.f;
                if (textView27 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = this.d0;
                    if (aVar4 != null && aVar4.b) {
                        str2 = aVar4.c;
                    } else {
                        str2 = (aVar4 == null || (tVar = aVar4.l) == null) ? null : tVar.h;
                    }
                    textView27.setText(str2);
                }
                TextView textView28 = this.g;
                if (textView28 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = this.d0;
                    textView28.setText(aVar5 != null ? aVar5.d : null);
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
                CheckBox checkBox8 = this.S;
                if (checkBox8 != null) {
                    checkBox8.setVisibility(i);
                }
                CheckBox checkBox9 = this.R;
                if (checkBox9 != null) {
                    checkBox9.setVisibility(0);
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (i == 0 && (checkBox = this.S) != null) {
                        checkBox.setChecked(iIntValue == 1);
                    }
                    JSONObject jSONObject12 = this.u;
                    if (jSONObject12 != null && (strOptString2 = jSONObject12.optString("groupId")) != null && (oTPublishersHeadlessSDK = this.k) != null) {
                        int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(strOptString2);
                        CheckBox checkBox10 = this.R;
                        if (checkBox10 != null) {
                            checkBox10.setChecked(purposeConsentLocal == 1);
                        }
                    }
                }
            }
        }
        TextView textView29 = this.e;
        if (textView29 != null) {
            textView29.setVisibility(8);
        }
        View view2 = this.z;
        Intrinsics.checkNotNull(view2);
        LinearLayout linearLayout9 = this.C;
        Integer numValueOf2 = linearLayout9 != null ? Integer.valueOf(linearLayout9.getVisibility()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        view2.setVisibility(numValueOf2.intValue());
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.g0;
        Intrinsics.checkNotNull(bVar6);
        if (bVar6.d()) {
            JSONObject jSONObject13 = this.u;
            Intrinsics.checkNotNull(jSONObject13);
            JSONArray jSONArrayOptJSONArray = jSONObject13.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                Context contextRequireContext8 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.k;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK4);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = this.d0;
                Intrinsics.checkNotNull(aVar6);
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                viewOnKeyListenerC0248z = this;
                cVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c(jSONArrayOptJSONArray, contextRequireContext8, oTPublishersHeadlessSDK4, viewOnKeyListenerC0248z, aVar6, com.onetrust.otpublishers.headless.cmp.ui.tv.a.b(), 64);
            } else {
                viewOnKeyListenerC0248z = this;
                cVar = null;
            }
            viewOnKeyListenerC0248z.y = cVar;
            RecyclerView recyclerView = viewOnKeyListenerC0248z.h;
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setAdapter(viewOnKeyListenerC0248z.y);
            TextView textView30 = viewOnKeyListenerC0248z.e;
            Intrinsics.checkNotNull(textView30);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = viewOnKeyListenerC0248z.d0;
            if (aVar7 != null && (tVarA2 = aVar7.a()) != null) {
                strL = tVarA2.l();
            }
            textView30.setText(strL);
            if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(viewOnKeyListenerC0248z.requireContext()) && (textView = viewOnKeyListenerC0248z.e) != null) {
                textView.setTextAlignment(5);
            }
            TextView textView31 = viewOnKeyListenerC0248z.e;
            Intrinsics.checkNotNull(textView31);
            textView31.setVisibility(0);
            View view3 = viewOnKeyListenerC0248z.z;
            Intrinsics.checkNotNull(view3);
            view3.setVisibility(0);
            return;
        }
        View view4 = this.z;
        Intrinsics.checkNotNull(view4);
        view4.setVisibility(8);
        RecyclerView recyclerView2 = this.h;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    public final void d() {
        JSONArray jSONArrayOptJSONArray;
        Z z;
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
        boolean z2 = false;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (!jSONObjectOptJSONObject.optBoolean("isIabPurpose") && jSONObjectOptJSONObject.optBoolean("showSDKListLink")) {
                    arrayList.add(jSONObjectOptJSONObject.optString("groupId"));
                }
            }
        }
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = this.x;
        if (viewOnKeyListenerC0224h != null) {
            Intrinsics.checkNotNullParameter(arrayList, "purposeMap");
            I i2 = viewOnKeyListenerC0224h.c;
            if (i2 != null) {
                i2.i = 6;
                i2.b(1);
                if (i2.h != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(25), i2.f);
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = i2.e;
                if (oTPublishersHeadlessSDK != null) {
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar = i2.f;
                    Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
                    Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                    z = new Z();
                    Bundle bundle = new Bundle();
                    bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                    z.setArguments(bundle);
                    z.b = i2;
                    z.g = arrayList;
                    z.u = oTPublishersHeadlessSDK;
                    z.v = aVar;
                } else {
                    z = null;
                }
                FragmentActivity fragmentActivity = i2.d;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = fragmentActivity != null ? com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(fragmentActivity) : null;
                Z.H = aVarA != null ? aVarA.k : null;
                if (aVarA != null && aVarA.b) {
                    z2 = true;
                }
                Z.I = z2;
                if (z != null) {
                    z.show(i2.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                }
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar) {
        String strC;
        String strY;
        int i;
        TextView textView;
        boolean z;
        TextView textView2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cD;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cD2;
        JSONObject jSONObject = this.u;
        Intrinsics.checkNotNullParameter(bVar, "purposeData");
        if (bVar.e && jSONObject != null) {
            jSONObject.optJSONArray("children");
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.e0;
        strReplace$default = null;
        String strReplace$default = null;
        String strC2 = (uVar == null || (cD2 = uVar.D()) == null) ? null : cD2.c();
        if (strC2 != null && strC2.length() != 0) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.e0;
            strC = (uVar2 == null || (cD = uVar2.D()) == null) ? null : cD.c();
        } else {
            strC = "#E8E8E8";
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
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.e0;
            button.setText(uVar3 != null ? uVar3.o() : null);
            TextView textView3 = this.a0;
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(8);
            LinearLayout linearLayout5 = this.X;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.t;
            Intrinsics.checkNotNull(textView5);
            textView5.setTextColor(Color.parseColor(strC));
            ImageView imageView = this.L;
            Intrinsics.checkNotNull(imageView);
            imageView.getDrawable().setTint(Color.parseColor(strC));
            ImageView imageView2 = this.M;
            Intrinsics.checkNotNull(imageView2);
            imageView2.getDrawable().setTint(Color.parseColor(strC));
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = this.e0;
            String strM = uVar4 != null ? uVar4.m() : null;
            if (strM != null && strM.length() != 0) {
                Button button2 = this.s;
                Intrinsics.checkNotNull(button2);
                button2.setVisibility(0);
                Button button3 = this.s;
                Intrinsics.checkNotNull(button3);
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = this.e0;
                button3.setText(uVar5 != null ? uVar5.m() : null);
                LinearLayout linearLayout6 = this.K;
                Intrinsics.checkNotNull(linearLayout6);
                linearLayout6.setVisibility(0);
            } else {
                LinearLayout linearLayout7 = this.K;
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
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = this.e0;
            C0202c c0202cF = uVar6 != null ? uVar6.f() : null;
            Intrinsics.checkNotNull(c0202cF);
            Button button5 = this.r;
            Intrinsics.checkNotNull(button5);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(c0202cF, button5);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7 = this.e0;
            C0202c c0202cF2 = uVar7 != null ? uVar7.f() : null;
            Intrinsics.checkNotNull(c0202cF2);
            Button button6 = this.s;
            Intrinsics.checkNotNull(button6);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(c0202cF2, button6);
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
            LinearLayout linearLayout10 = this.F;
            Intrinsics.checkNotNull(linearLayout10);
            linearLayout10.setVisibility(8);
            JSONObject jSONObject4 = this.u;
            int i2 = (jSONObject4 == null || jSONObject4.optInt("consentToggleStatus") != -1) ? 0 : 8;
            if (!this.h0 && !bVar.f()) {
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
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray.optJSONObject(i3).optJSONArray("firstPartyCookies"))) {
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
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = this.f0;
            Intrinsics.checkNotNull(tVar);
            button7.setText(tVar.k().b().b());
            TextView textView7 = this.a0;
            Intrinsics.checkNotNull(textView7);
            textView7.setVisibility(8);
            JSONObject jSONObject6 = this.u;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject6 != null ? jSONObject6.optString("vendorsLinkedInfo") : null) && (textView = this.a0) != null) {
                textView.setVisibility(0);
            }
            ImageView imageView3 = this.N;
            Intrinsics.checkNotNull(imageView3);
            imageView3.getDrawable().setTint(Color.parseColor(strC));
            ImageView imageView4 = this.P;
            Intrinsics.checkNotNull(imageView4);
            imageView4.getDrawable().setTint(Color.parseColor(strC));
            ImageView imageView5 = this.O;
            Intrinsics.checkNotNull(imageView5);
            imageView5.getDrawable().setTint(Color.parseColor(strC));
            return;
        }
        LinearLayout linearLayout17 = this.A;
        Intrinsics.checkNotNull(linearLayout17);
        linearLayout17.setVisibility(8);
        LinearLayout linearLayout18 = this.B;
        Intrinsics.checkNotNull(linearLayout18);
        linearLayout18.setVisibility(8);
        TextView textView8 = this.a0;
        Intrinsics.checkNotNull(textView8);
        textView8.setVisibility(8);
        LinearLayout linearLayout19 = this.E;
        Intrinsics.checkNotNull(linearLayout19);
        linearLayout19.setVisibility(8);
        if (strC == null || strC.length() <= 0) {
            strC = "#696969";
        } else {
            Intrinsics.checkNotNull(strC);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar8 = this.e0;
        Intrinsics.checkNotNull(uVar8);
        if (com.onetrust.otpublishers.headless.Internal.b.a(uVar8.i())) {
            TextView textView9 = this.l;
            Intrinsics.checkNotNull(textView9);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar9 = this.e0;
            Intrinsics.checkNotNull(uVar9);
            com.onetrust.otpublishers.headless.UI.UIProperty.C cK = uVar9.k();
            Intrinsics.checkNotNullExpressionValue(cK, "getDsIdTitleTextProperty(...)");
            a(textView9, cK);
            TextView textView10 = this.m;
            Intrinsics.checkNotNull(textView10);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar10 = this.e0;
            Intrinsics.checkNotNull(uVar10);
            com.onetrust.otpublishers.headless.UI.UIProperty.C cJ = uVar10.j();
            Intrinsics.checkNotNullExpressionValue(cJ, "getDsIdTextProperty(...)");
            a(textView10, cJ);
            TextView textView11 = this.n;
            Intrinsics.checkNotNull(textView11);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar11 = this.e0;
            Intrinsics.checkNotNull(uVar11);
            com.onetrust.otpublishers.headless.UI.UIProperty.C cG = uVar11.G();
            Intrinsics.checkNotNullExpressionValue(cG, "getTimeStampTitleTextProperty(...)");
            a(textView11, cG);
            TextView textView12 = this.o;
            Intrinsics.checkNotNull(textView12);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar12 = this.e0;
            Intrinsics.checkNotNull(uVar12);
            com.onetrust.otpublishers.headless.UI.UIProperty.C cF = uVar12.F();
            Intrinsics.checkNotNullExpressionValue(cF, "getTimeStampTextProperty(...)");
            a(textView12, cF);
            TextView textView13 = this.p;
            Intrinsics.checkNotNull(textView13);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar13 = this.e0;
            Intrinsics.checkNotNull(uVar13);
            com.onetrust.otpublishers.headless.UI.UIProperty.C cH = uVar13.h();
            Intrinsics.checkNotNullExpressionValue(cH, "getDsIdDescriptionTextProperty(...)");
            a(textView13, cH);
            View view = this.q;
            Intrinsics.checkNotNull(view);
            view.setBackgroundColor(Color.parseColor(strC));
        } else {
            LinearLayout linearLayout20 = this.F;
            Intrinsics.checkNotNull(linearLayout20);
            linearLayout20.setVisibility(8);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar14 = this.e0;
        Intrinsics.checkNotNull(uVar14);
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarV = uVar14.v();
        Intrinsics.checkNotNullExpressionValue(lVarV, "getPolicyLinkProperty(...)");
        String strD = lVarV.d();
        String strB = lVarV.b().b();
        if (com.onetrust.otpublishers.headless.Internal.b.b(lVarV.c()) && !com.onetrust.otpublishers.headless.Internal.d.d(strD) && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
            LinearLayout linearLayout21 = this.X;
            Intrinsics.checkNotNull(linearLayout21);
            linearLayout21.setVisibility(0);
            try {
                Intrinsics.checkNotNull(strD);
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                com.onetrust.otpublishers.headless.UI.UIProperty.t tVar2 = this.f0;
                OTQRCodeUtils.a(strD, fragmentActivityRequireActivity, tVar2 != null ? tVar2.d() : null, strC, this.W);
                Context context = this.i;
                Intrinsics.checkNotNull(context);
                TextView textView14 = this.Y;
                Intrinsics.checkNotNull(textView14);
                com.onetrust.otpublishers.headless.UI.Helper.i.a(context, textView14, strB, this.j0);
                TextView textView15 = this.Y;
                Intrinsics.checkNotNull(textView15);
                textView15.setTextColor(Color.parseColor(strC));
                View view2 = this.Z;
                Intrinsics.checkNotNull(view2);
                view2.setBackgroundColor(Color.parseColor(strC));
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar15 = this.e0;
                if (uVar15 != null && (strY = uVar15.y()) != null) {
                    TextView textView16 = this.Y;
                    strReplace$default = StringsKt.replace$default(strY, "<X>", String.valueOf(textView16 != null ? textView16.getText() : null), false, 4, (Object) null);
                }
                LinearLayout linearLayout22 = this.X;
                Intrinsics.checkNotNull(linearLayout22);
                linearLayout22.setContentDescription(strReplace$default);
                return;
            } catch (Exception e) {
                OTLogger.c(this.a, "Exception while rendering QR code," + e);
                return;
            }
        }
        LinearLayout linearLayout23 = this.X;
        Intrinsics.checkNotNull(linearLayout23);
        linearLayout23.setVisibility(8);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar16 = this.e0;
        Intrinsics.checkNotNull(uVar16);
        if (uVar16.L.f() == 0) {
            TextView textView17 = this.d;
            Intrinsics.checkNotNull(textView17);
            textView17.setNextFocusDownId(R.id.tv_btn_accept_pc);
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar17 = this.e0;
            Intrinsics.checkNotNull(uVar17);
            if (uVar17.M.f() == 0) {
                TextView textView18 = this.d;
                Intrinsics.checkNotNull(textView18);
                textView18.setNextFocusDownId(R.id.tv_btn_reject_pc);
            } else {
                TextView textView19 = this.d;
                Intrinsics.checkNotNull(textView19);
                textView19.setNextFocusDownId(R.id.tv_btn_confirm);
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Object systemService = contextRequireContext.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if ((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) C0180h.a(contextRequireContext, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4) {
            return;
        }
        StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
    }

    public final void c(boolean z) {
        JSONObject jSONObject = this.u;
        if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject != null ? jSONObject.optString("groupId") : null)) {
            return;
        }
        JSONObject jSONObject2 = this.u;
        Intrinsics.checkNotNull(jSONObject2);
        String strOptString = jSONObject2.optString("groupId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        a(strOptString, z);
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c3;
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(context, textView, c.e, this.j0);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.e0;
        if (uVar != null && (c2 = uVar.A) != null && (str2 = c2.c) != null && str2.length() > 0) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.e0;
            str = (uVar2 == null || (c3 = uVar2.A) == null) ? null : c3.c;
            Intrinsics.checkNotNull(str);
        } else {
            str = "#696969";
        }
        textView.setTextColor(Color.parseColor(str));
        textView.setVisibility(8);
        if (c.f == 0) {
            textView.setVisibility(0);
        }
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.R;
        Intrinsics.checkNotNull(checkBox);
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.T;
        Intrinsics.checkNotNull(checkBox2);
        CompoundButtonCompat.setButtonTintList(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.Q;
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(textView3, str);
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i) {
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = this.x;
        if (viewOnKeyListenerC0224h != null) {
            viewOnKeyListenerC0224h.c(22);
        }
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i, boolean z, boolean z2) {
        if (i == 1) {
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
        if (i == 2) {
            c(z2);
            return;
        }
        if (i != 3) {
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

    public static final void a(ViewOnKeyListenerC0248z viewOnKeyListenerC0248z, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0248z, "this$0");
        JSONObject jSONObject = viewOnKeyListenerC0248z.u;
        Intrinsics.checkNotNull(jSONObject);
        String strOptString = jSONObject.optString("groupId");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnKeyListenerC0248z.k;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(strOptString, z);
        }
        Intrinsics.checkNotNull(strOptString);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = strOptString;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = viewOnKeyListenerC0248z.w;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        JSONObject jSONObject2 = viewOnKeyListenerC0248z.u;
        Intrinsics.checkNotNull(jSONObject2);
        if (jSONObject2.has("children")) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = viewOnKeyListenerC0248z.k;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
            JSONObject jSONObject3 = viewOnKeyListenerC0248z.u;
            Intrinsics.checkNotNull(jSONObject3);
            viewOnKeyListenerC0248z.a(oTPublishersHeadlessSDK2, jSONObject3, z);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = viewOnKeyListenerC0248z.y;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        try {
            int length = jSONObject.getJSONArray("children").length();
            for (int i = 0; i < length; i++) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("children").getJSONObject(i).optString("groupId"), z);
            }
        } catch (Exception e) {
            OTLogger.c(this.a, "error while updating subgroup LI status on TV, err : " + e.getMessage());
        }
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a() {
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = this.x;
        if (viewOnKeyListenerC0224h != null) {
            viewOnKeyListenerC0224h.c(24);
        }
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
            } catch (JSONException e) {
                OTLogger.c(this.a, "error while updating parent LI status on TV, err: " + e.getMessage());
            }
        }
        CheckBox checkBox = this.S;
        if (checkBox != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
            if (oTPublishersHeadlessSDK3 != null && oTPublishersHeadlessSDK3.getPurposeLegitInterestLocal(str) == 1) {
                z2 = true;
            }
            checkBox.setChecked(z2);
        }
    }

    public final void b(View view) {
        this.b0 = view.findViewById(R.id.grp_detail_scrollview);
        this.F = (LinearLayout) view.findViewById(R.id.tv_dsid_layout);
        this.l = (TextView) view.findViewById(R.id.tv_dsid_title);
        this.m = (TextView) view.findViewById(R.id.tv_dsid);
        this.n = (TextView) view.findViewById(R.id.tv_timestamp_title);
        this.o = (TextView) view.findViewById(R.id.tv_timestamp);
        this.p = (TextView) view.findViewById(R.id.tv_dsid_description);
        this.q = view.findViewById(R.id.tv_dsid_divider);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tv_grp_detail_lyt);
        this.v = linearLayout;
        ArrayList<View> arrayList = this.c0;
        Intrinsics.checkNotNull(linearLayout);
        arrayList.add(linearLayout);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.ot_tv_pc_detail_parent_lyt);
        ArrayList<View> arrayList2 = this.c0;
        Intrinsics.checkNotNull(relativeLayout);
        arrayList2.add(relativeLayout);
        TextView textView = (TextView) view.findViewById(R.id.tv_category_title);
        this.c = textView;
        ArrayList<View> arrayList3 = this.c0;
        Intrinsics.checkNotNull(textView);
        arrayList3.add(textView);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_vendor_count);
        this.a0 = textView2;
        ArrayList<View> arrayList4 = this.c0;
        Intrinsics.checkNotNull(textView2);
        arrayList4.add(textView2);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.tv_partners_layout);
        this.G = linearLayout2;
        ArrayList<View> arrayList5 = this.c0;
        Intrinsics.checkNotNull(linearLayout2);
        arrayList5.add(linearLayout2);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_vl_desc);
        this.t = textView3;
        ArrayList<View> arrayList6 = this.c0;
        Intrinsics.checkNotNull(textView3);
        arrayList6.add(textView3);
        Button button = (Button) view.findViewById(R.id.tv_btn_iab_vendor);
        this.r = button;
        ArrayList<View> arrayList7 = this.c0;
        Intrinsics.checkNotNull(button);
        arrayList7.add(button);
        ImageView imageView = (ImageView) view.findViewById(R.id.ot_iab_vendor_arrow_right);
        this.L = imageView;
        ArrayList<View> arrayList8 = this.c0;
        Intrinsics.checkNotNull(imageView);
        arrayList8.add(imageView);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.ot_google_vendor_layout);
        this.K = linearLayout3;
        ArrayList<View> arrayList9 = this.c0;
        Intrinsics.checkNotNull(linearLayout3);
        arrayList9.add(linearLayout3);
        Button button2 = (Button) view.findViewById(R.id.tv_btn_google_vendor);
        this.s = button2;
        ArrayList<View> arrayList10 = this.c0;
        Intrinsics.checkNotNull(button2);
        arrayList10.add(button2);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.tv_btn_google_vendor_arrow);
        this.M = imageView2;
        ArrayList<View> arrayList11 = this.c0;
        Intrinsics.checkNotNull(imageView2);
        arrayList11.add(imageView2);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.tv_sg_card_on);
        this.A = linearLayout4;
        ArrayList<View> arrayList12 = this.c0;
        Intrinsics.checkNotNull(linearLayout4);
        arrayList12.add(linearLayout4);
        TextView textView4 = (TextView) view.findViewById(R.id.group_status_on_tv);
        this.f = textView4;
        ArrayList<View> arrayList13 = this.c0;
        Intrinsics.checkNotNull(textView4);
        arrayList13.add(textView4);
        TextView textView5 = (TextView) view.findViewById(R.id.always_active_status_iab);
        this.Q = textView5;
        ArrayList<View> arrayList14 = this.c0;
        Intrinsics.checkNotNull(textView5);
        arrayList14.add(textView5);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.tv_consent_cb);
        this.R = checkBox;
        ArrayList<View> arrayList15 = this.c0;
        Intrinsics.checkNotNull(checkBox);
        arrayList15.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.tv_consent_on_cb);
        this.T = checkBox2;
        ArrayList<View> arrayList16 = this.c0;
        Intrinsics.checkNotNull(checkBox2);
        arrayList16.add(checkBox2);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.tv_sg_card_off);
        this.B = linearLayout5;
        ArrayList<View> arrayList17 = this.c0;
        Intrinsics.checkNotNull(linearLayout5);
        arrayList17.add(linearLayout5);
        TextView textView6 = (TextView) view.findViewById(R.id.group_status_off_tv);
        this.g = textView6;
        ArrayList<View> arrayList18 = this.c0;
        Intrinsics.checkNotNull(textView6);
        arrayList18.add(textView6);
        CheckBox checkBox3 = (CheckBox) view.findViewById(R.id.tv_li_cb);
        this.S = checkBox3;
        ArrayList<View> arrayList19 = this.c0;
        Intrinsics.checkNotNull(checkBox3);
        arrayList19.add(checkBox3);
        CheckBox checkBox4 = (CheckBox) view.findViewById(R.id.tv_consent_off_cb);
        this.U = checkBox4;
        ArrayList<View> arrayList20 = this.c0;
        Intrinsics.checkNotNull(checkBox4);
        arrayList20.add(checkBox4);
        TextView textView7 = (TextView) view.findViewById(R.id.tv_category_desc);
        this.d = textView7;
        ArrayList<View> arrayList21 = this.c0;
        Intrinsics.checkNotNull(textView7);
        arrayList21.add(textView7);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.tv_qr_code);
        this.X = linearLayout6;
        ArrayList<View> arrayList22 = this.c0;
        Intrinsics.checkNotNull(linearLayout6);
        arrayList22.add(linearLayout6);
        View viewFindViewById = view.findViewById(R.id.ot_qr_code_tv_div);
        this.Z = viewFindViewById;
        ArrayList<View> arrayList23 = this.c0;
        Intrinsics.checkNotNull(viewFindViewById);
        arrayList23.add(viewFindViewById);
        TextView textView8 = (TextView) view.findViewById(R.id.tv_qr_code_text);
        this.Y = textView8;
        ArrayList<View> arrayList24 = this.c0;
        Intrinsics.checkNotNull(textView8);
        arrayList24.add(textView8);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.qrcode_img_tv);
        this.W = imageView3;
        ArrayList<View> arrayList25 = this.c0;
        Intrinsics.checkNotNull(imageView3);
        arrayList25.add(imageView3);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(R.id.card_list_of_partners);
        this.C = linearLayout7;
        ArrayList<View> arrayList26 = this.c0;
        Intrinsics.checkNotNull(linearLayout7);
        arrayList26.add(linearLayout7);
        Button button3 = (Button) view.findViewById(R.id.list_of_partners_tv);
        this.H = button3;
        ArrayList<View> arrayList27 = this.c0;
        Intrinsics.checkNotNull(button3);
        arrayList27.add(button3);
        ImageView imageView4 = (ImageView) view.findViewById(R.id.ot_list_of_partners_arrow);
        this.N = imageView4;
        ArrayList<View> arrayList28 = this.c0;
        Intrinsics.checkNotNull(imageView4);
        arrayList28.add(imageView4);
        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(R.id.card_list_of_policy_link);
        this.D = linearLayout8;
        ArrayList<View> arrayList29 = this.c0;
        Intrinsics.checkNotNull(linearLayout8);
        arrayList29.add(linearLayout8);
        Button button4 = (Button) view.findViewById(R.id.list_of_policy_link_tv);
        this.I = button4;
        ArrayList<View> arrayList30 = this.c0;
        Intrinsics.checkNotNull(button4);
        arrayList30.add(button4);
        ImageView imageView5 = (ImageView) view.findViewById(R.id.ot_list_of_policy_arrow);
        this.O = imageView5;
        ArrayList<View> arrayList31 = this.c0;
        Intrinsics.checkNotNull(imageView5);
        arrayList31.add(imageView5);
        LinearLayout linearLayout9 = (LinearLayout) view.findViewById(R.id.card_list_of_sdks);
        this.E = linearLayout9;
        ArrayList<View> arrayList32 = this.c0;
        Intrinsics.checkNotNull(linearLayout9);
        arrayList32.add(linearLayout9);
        Button button5 = (Button) view.findViewById(R.id.list_of_sdks_tv);
        this.J = button5;
        ArrayList<View> arrayList33 = this.c0;
        Intrinsics.checkNotNull(button5);
        arrayList33.add(button5);
        ImageView imageView6 = (ImageView) view.findViewById(R.id.ot_sdk_list_arrow);
        this.P = imageView6;
        ArrayList<View> arrayList34 = this.c0;
        Intrinsics.checkNotNull(imageView6);
        arrayList34.add(imageView6);
        View viewFindViewById2 = view.findViewById(R.id.ot_grp_dtl_sg_div);
        this.z = viewFindViewById2;
        ArrayList<View> arrayList35 = this.c0;
        Intrinsics.checkNotNull(viewFindViewById2);
        arrayList35.add(viewFindViewById2);
        TextView textView9 = (TextView) view.findViewById(R.id.subgroup_list_title);
        this.e = textView9;
        ArrayList<View> arrayList36 = this.c0;
        Intrinsics.checkNotNull(textView9);
        arrayList36.add(textView9);
        View view2 = (RecyclerView) view.findViewById(R.id.tv_subgroup_list);
        this.h = view2;
        ArrayList<View> arrayList37 = this.c0;
        Intrinsics.checkNotNull(view2);
        arrayList37.add(view2);
        TextView textView10 = (TextView) view.findViewById(R.id.ot_iab_legal_desc_tv);
        this.j = textView10;
        ArrayList<View> arrayList38 = this.c0;
        Intrinsics.checkNotNull(textView10);
        arrayList38.add(textView10);
        View viewFindViewById3 = view.findViewById(R.id.pc_groupdetail_bottom_spacer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i0 = viewFindViewById3;
        ArrayList<View> arrayList39 = this.c0;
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
        CheckBox checkBox5 = this.S;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.z$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ViewOnKeyListenerC0248z.a(this.f$0, compoundButton, z);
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
        LinearLayout linearLayout15 = this.X;
        Intrinsics.checkNotNull(linearLayout15);
        linearLayout15.setOnKeyListener(this);
        TextView textView17 = this.a0;
        Intrinsics.checkNotNull(textView17);
        textView17.setOnKeyListener(this);
        View view4 = this.i0;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descDummyFocusView");
        } else {
            view3 = view4;
        }
        view3.setOnKeyListener(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (com.onetrust.otpublishers.headless.accessibility.a.c(contextRequireContext)) {
            for (View view5 : this.c0) {
                Intrinsics.checkNotNull(view5);
                e(view5);
            }
            for (View view6 : this.c0) {
                Intrinsics.checkNotNull(view6);
                com.onetrust.otpublishers.headless.UI.Helper.k.a(view6, R.id.pc_focus_redirector);
            }
            LinearLayout linearLayout16 = this.F;
            Intrinsics.checkNotNull(linearLayout16);
            e(linearLayout16);
            LinearLayout linearLayout17 = this.F;
            Intrinsics.checkNotNull(linearLayout17);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(linearLayout17, R.id.pc_focus_redirector);
            TextView textView18 = this.l;
            Intrinsics.checkNotNull(textView18);
            e(textView18);
            TextView textView19 = this.l;
            Intrinsics.checkNotNull(textView19);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView19, R.id.pc_focus_redirector);
            TextView textView20 = this.m;
            Intrinsics.checkNotNull(textView20);
            e(textView20);
            TextView textView21 = this.m;
            Intrinsics.checkNotNull(textView21);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView21, R.id.pc_focus_redirector);
            TextView textView22 = this.n;
            Intrinsics.checkNotNull(textView22);
            e(textView22);
            TextView textView23 = this.n;
            Intrinsics.checkNotNull(textView23);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView23, R.id.pc_focus_redirector);
            TextView textView24 = this.o;
            Intrinsics.checkNotNull(textView24);
            e(textView24);
            TextView textView25 = this.o;
            Intrinsics.checkNotNull(textView25);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView25, R.id.pc_focus_redirector);
            View view7 = this.q;
            Intrinsics.checkNotNull(view7);
            e(view7);
            View view8 = this.q;
            Intrinsics.checkNotNull(view8);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(view8, R.id.pc_focus_redirector);
            TextView textView26 = this.p;
            Intrinsics.checkNotNull(textView26);
            e(textView26);
            TextView textView27 = this.p;
            Intrinsics.checkNotNull(textView27);
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView27, R.id.pc_focus_redirector);
        }
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.S;
        Intrinsics.checkNotNull(checkBox);
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.U;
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(textView2, str);
    }

    public final void b(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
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
                    new com.onetrust.otpublishers.headless.Internal.Helper.K(context).a(oTPublishersHeadlessSDK2, strOptString, z);
                }
            }
        } catch (Exception e) {
            OTLogger.c(this.a, "error while updating subgroup status on TV, err : " + e.getMessage());
        }
    }

    public final void b(boolean z) {
        JSONObject jSONObject = this.u;
        if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject != null ? jSONObject.optString("groupId") : null)) {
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
            } catch (JSONException e) {
                OTLogger.c(this.a, "error while updating parent category status on TV, err: " + e.getMessage());
            }
        }
        if (this.h0) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.k;
            if (oTPublishersHeadlessSDK3 != null && oTPublishersHeadlessSDK3.getPurposeConsentLocal(str) == 1) {
                z2 = true;
            }
            CheckBox checkBox = this.R;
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
            CheckBox checkBox2 = this.T;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
            CheckBox checkBox3 = this.U;
            Intrinsics.checkNotNull(checkBox3);
            checkBox3.setChecked(false);
            return;
        }
        CheckBox checkBox4 = this.U;
        Intrinsics.checkNotNull(checkBox4);
        checkBox4.setChecked(true);
        CheckBox checkBox5 = this.T;
        Intrinsics.checkNotNull(checkBox5);
        checkBox5.setChecked(false);
    }
}
