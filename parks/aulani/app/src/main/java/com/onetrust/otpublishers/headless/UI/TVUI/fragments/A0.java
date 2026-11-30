package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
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
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class A0 extends BottomSheetDialogFragment implements View.OnKeyListener, OTVendorUtils.ItemListener, View.OnFocusChangeListener {
    public Button A;
    public Button B;
    public ImageButton C;
    public ArrayList<String> D;
    public String E;
    public boolean G;
    public TextView H;
    public ImageButton I;
    public Button J;
    public View L;
    public View M;
    public View N;
    public View O;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.a P;
    public FragmentActivity a;
    public OTPublishersHeadlessSDK b;
    public A c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public RecyclerView e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.d g;
    public RelativeLayout h;
    public LinearLayout i;
    public ImageView j;
    public boolean l;
    public OTVendorUtils m;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.m n;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.a o;
    public View p;
    public View q;
    public TextView r;
    public j0 s;
    public ViewOnKeyListenerC0183k t;
    public Button u;
    public Button v;
    public Button w;
    public Button x;
    public Button y;
    public Button z;
    public HashMap k = new HashMap();
    public String F = OTVendorListMode.IAB;
    public int K = 0;

    public static A0 a(com.onetrust.otpublishers.headless.Internal.Event.a aVar, A a, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, HashMap map, boolean z, boolean z2) {
        A0 a0 = new A0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        a0.setArguments(bundle);
        a0.d = aVar;
        a0.c = a;
        a0.b = oTPublishersHeadlessSDK;
        a0.m = oTPublishersHeadlessSDK.getOtVendorUtils();
        a0.l = z;
        a0.k = map;
        a0.F = OTVendorListMode.IAB;
        if (z2) {
            a0.F = OTVendorListMode.GOOGLE;
        }
        return a0;
    }

    public final void b(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from Button section.");
            this.G = true;
            i();
        }
    }

    public final void c() {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            this.N.setVisibility(0);
            this.O.setVisibility(0);
            this.u.setNextFocusLeftId(R.id.vl_accessibility_focus_bridge_right);
            this.v.setNextFocusLeftId(R.id.vl_accessibility_focus_bridge_right);
            this.w.setNextFocusLeftId(R.id.vl_accessibility_focus_bridge_right);
            this.B.setNextFocusLeftId(R.id.vl_accessibility_focus_bridge_right);
        }
        this.j.setOnKeyListener(this);
        this.w.setOnKeyListener(this);
        this.v.setOnKeyListener(this);
        this.u.setOnKeyListener(this);
        this.C.setOnKeyListener(this);
        this.x.setOnKeyListener(this);
        this.y.setOnKeyListener(this);
        this.z.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.B.setOnKeyListener(this);
        this.j.setOnFocusChangeListener(this);
        this.w.setOnFocusChangeListener(this);
        this.v.setOnFocusChangeListener(this);
        this.u.setOnFocusChangeListener(this);
        this.C.setOnFocusChangeListener(this);
        this.x.setOnFocusChangeListener(this);
        this.y.setOnFocusChangeListener(this);
        this.z.setOnFocusChangeListener(this);
        this.A.setOnFocusChangeListener(this);
        this.B.setOnFocusChangeListener(this);
        this.J.setOnFocusChangeListener(this);
        this.J.setOnKeyListener(this);
        this.I.setOnKeyListener(this);
        this.I.setOnFocusChangeListener(this);
        this.L.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda13
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.a(view, z);
            }
        });
        this.M.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.b(view, z);
            }
        });
        this.N.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.c(view, z);
            }
        });
        this.O.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.d(view, z);
            }
        });
    }

    public final void d(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item in filter section.");
            g();
        }
    }

    public final /* synthetic */ void e(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.w.clearFocus();
            this.v.clearFocus();
            this.u.clearFocus();
        }
    }

    public final void f() {
        if (this.E.equals("A_F")) {
            this.x.requestFocus();
            return;
        }
        if (this.E.equals("G_L")) {
            this.y.requestFocus();
        } else if (this.E.equals("M_R")) {
            this.z.requestFocus();
        } else if (this.E.equals("S_Z")) {
            this.A.requestFocus();
        }
    }

    public final void g() {
        final Button button;
        if (this.E.equals("A_F")) {
            button = this.x;
        } else if (this.E.equals("G_L")) {
            button = this.y;
        } else if (this.E.equals("M_R")) {
            button = this.z;
        } else {
            button = this.E.equals("S_Z") ? this.A : null;
        }
        if (button != null) {
            ViewCompat.setImportantForAccessibility(button, 1);
            button.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    A0.b(button);
                }
            }, 300L);
        }
    }

    public final void h() {
        this.G = true;
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            this.s.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda5
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    this.f$0.a(lifecycleOwner, event);
                }
            });
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            this.t.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda6
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    this.f$0.b(lifecycleOwner, event);
                }
            });
        }
        this.w.clearFocus();
        this.v.clearFocus();
        this.u.clearFocus();
    }

    public final void i() {
        this.G = true;
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            this.s.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda11
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    this.f$0.c(lifecycleOwner, event);
                }
            });
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            this.t.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda12
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    this.f$0.d(lifecycleOwner, event);
                }
            });
        }
        this.w.clearFocus();
        this.v.clearFocus();
        this.u.clearFocus();
    }

    public final void j() {
        JSONObject vendorsByPurpose = this.l ? this.m.getVendorsByPurpose(this.k, this.b.getVendorListUI(OTVendorListMode.IAB)) : this.b.getVendorListUI(OTVendorListMode.IAB);
        if (vendorsByPurpose == null || vendorsByPurpose.length() <= 0) {
            return;
        }
        a(0, ((JSONArray) Objects.requireNonNull(vendorsByPurpose.names())).getString(0));
    }

    public final void k() {
        this.e.scrollToPosition(this.K);
        this.e.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        }, 500L);
    }

    public final void l() {
        try {
            if ((this.F.equals(OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE).equalsIgnoreCase(OTVendorListMode.GOOGLE)) {
                this.F = OTVendorListMode.IAB;
                a();
                n();
                com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.B, this.f.j.N);
                C0202c c0202c = this.f.j.N;
                a(c0202c.b, c0202c.e());
                return;
            }
            if ((this.F.equals(OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE).equalsIgnoreCase(OTVendorListMode.IAB)) {
                this.F = OTVendorListMode.GOOGLE;
                a();
                m();
                com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.B, this.f.j.N);
                C0202c c0202c2 = this.f.j.N;
                a(c0202c2.b, c0202c2.e());
            }
        } catch (JSONException e) {
            C0164n.a("onKey: error on setIABVendorData , ", e, 6, "TVVendorList");
        }
    }

    public final void m() {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.a aVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.a(this.m, this, this.b, this.a);
        this.o = aVar;
        aVar.a();
        this.e.setAdapter(this.o);
        this.C.setVisibility(8);
        this.r.setText(this.g.b() + " - " + this.f.l);
        this.B.setText(this.f.k);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.B, this.f.j.N);
        JSONObject vendorListUI = this.b.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        a(0, ((JSONArray) Objects.requireNonNull(vendorListUI.names())).getString(0));
    }

    public final void n() {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.m(this.m, this, this.b, this.l, this.k, this.a);
        this.n = mVar;
        mVar.b();
        this.e.setAdapter(this.n);
        if (8 == this.g.g.l) {
            this.C.setVisibility(8);
        } else {
            this.C.setVisibility(0);
        }
        this.r.setText(this.g.b() + " - " + this.f.k);
        this.B.setText(this.f.l);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.B, this.f.j.N);
        j();
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.a = getActivity();
        this.f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.g = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
        this.P = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
        this.D = new ArrayList<>();
        this.E = "A_F";
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x029b A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x029f A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x02a5 A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x02be A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0337 A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x033b A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0342 A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:60:0x035d A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0373  */
    /* JADX WARN: Code duplicated, block: B:63:0x0374 A[Catch: JSONException -> 0x03d8, TryCatch #0 {JSONException -> 0x03d8, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:24:0x0241, B:28:0x025e, B:30:0x0269, B:32:0x027d, B:42:0x02cd, B:45:0x02d9, B:47:0x02e4, B:49:0x02f8, B:53:0x0324, B:65:0x038a, B:71:0x0396, B:73:0x039f, B:75:0x03b6, B:77:0x03c7, B:78:0x03ca, B:80:0x03d4, B:74:0x03aa, B:52:0x0320, B:46:0x02df, B:54:0x0337, B:56:0x033b, B:58:0x0349, B:60:0x035d, B:64:0x0378, B:63:0x0374, B:57:0x0342, B:29:0x0264, B:33:0x029b, B:35:0x029f, B:37:0x02aa, B:39:0x02be, B:36:0x02a5, B:23:0x023c), top: B:85:0x021f }] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        FragmentActivity fragmentActivity = this.a;
        int i = R.layout.ot_vendor_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_grp_list);
        this.e = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.h = (RelativeLayout) viewInflate.findViewById(R.id.tv_vl_main_lyt);
        this.i = (LinearLayout) viewInflate.findViewById(R.id.tv_btn_vl_layout);
        this.j = (ImageView) viewInflate.findViewById(R.id.ot_vl_back);
        this.r = (TextView) viewInflate.findViewById(R.id.tv_vl_title);
        this.u = (Button) viewInflate.findViewById(R.id.tv_btn_vl_confirm);
        this.v = (Button) viewInflate.findViewById(R.id.tv_btn_vl_accept);
        this.w = (Button) viewInflate.findViewById(R.id.tv_btn_vl_reject);
        this.C = (ImageButton) viewInflate.findViewById(R.id.ot_vl_tv_filter);
        this.x = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_a_f);
        this.y = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_g_l);
        this.z = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_m_r);
        this.A = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_s_z);
        this.B = (Button) viewInflate.findViewById(R.id.tv_iab_tab);
        this.p = viewInflate.findViewById(R.id.ot_vl_button_div);
        this.q = viewInflate.findViewById(R.id.ot_vl_tab_button_div);
        this.J = (Button) viewInflate.findViewById(R.id.ot_tv_vl_close_button);
        this.I = (ImageButton) viewInflate.findViewById(R.id.ot_tv_vl_close);
        this.H = (TextView) viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        this.L = viewInflate.findViewById(R.id.vl_focus_redirector);
        this.N = viewInflate.findViewById(R.id.vl_accessibility_focus_bridge_left);
        this.M = viewInflate.findViewById(R.id.vl_accessibility_focus_bridge_right);
        this.O = viewInflate.findViewById(R.id.vl_list_filter_accessibility_focus_bridge);
        c();
        String strA = this.f.a();
        String strC = this.f.c();
        C0202c c0202c = this.f.j.N;
        String str = c0202c.b;
        String strE = c0202c.e();
        com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, this.u);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.f.j.L, this.v);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.f.j.M, this.w);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, this.B);
        this.h.setBackgroundColor(Color.parseColor(strA));
        this.i.setBackgroundColor(Color.parseColor(strA));
        this.e.setBackgroundColor(Color.parseColor(this.f.j.Q.a));
        this.r.setTextColor(Color.parseColor(strC));
        a(str, strE);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, this.j, this.f.c());
        this.p.setBackgroundColor(Color.parseColor(strC));
        this.q.setBackgroundColor(Color.parseColor(strC));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.f;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = cVar.q;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) this.I, cVar.c());
        this.I.setVisibility(cVar2.o);
        this.H.setVisibility(cVar2.o);
        if (cVar2.o == 0 && !com.onetrust.otpublishers.headless.Internal.d.d(cVar2.d())) {
            this.I.setContentDescription(cVar2.d());
            this.H.setText(cVar2.d());
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar2.d())) {
            this.J.setText(cVar2.d());
            if (com.onetrust.otpublishers.headless.Internal.b.b(cVar2.r.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(cVar2.r, this.J);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(this.J, cVar2.e(), this.f.a());
            }
        }
        this.J.setVisibility(cVar2.s);
        this.H.setTextColor(Color.parseColor(this.f.c()));
        try {
            this.r.setVisibility(0);
            if (this.v.getVisibility() == 8 && this.w.getVisibility() == 8) {
                this.p.setVisibility(8);
            } else {
                this.p.setVisibility(0);
            }
            FragmentActivity fragmentActivity2 = this.a;
            SharedPreferences sharedPreferences = fragmentActivity2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity2, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                    } else {
                        z = false;
                        hVar = null;
                    }
                    aVar = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
            SharedPreferences sharedPreferences2 = fragmentActivity2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity2);
                    String strD2 = dVar2.d(string2);
                    if (strD2 == null) {
                        strD2 = dVar2.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity2.getSharedPreferences(sb.append(strD2).toString(), 0));
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity2);
                        strD = dVar.d(string3);
                        if (strD != null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity2.getSharedPreferences(sb2.append(strD).toString(), 0));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity2);
                    strD = dVar.d(string4);
                    if (strD != null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity2.getSharedPreferences(sb3.append(strD).toString(), 0));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.B.setVisibility(0);
                this.q.setVisibility(0);
            } else {
                this.B.setVisibility(8);
                this.q.setVisibility(8);
            }
            this.j.setNextFocusUpId(R.id.ot_vl_back);
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
                n();
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
                m();
            }
            return viewInflate;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while populating VL fields"), 6, "TVVendorList");
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_btn_vl_confirm) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.u, this.f.j.N);
        }
        if (view.getId() == R.id.tv_btn_vl_reject) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.w, this.f.j.M);
        }
        if (view.getId() == R.id.tv_btn_vl_accept) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.v, this.f.j.L);
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f) {
            a(z, this.x, this.f.j.N);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l) {
            a(z, this.y, this.f.j.N);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r) {
            a(z, this.z, this.f.j.N);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z) {
            a(z, this.A, this.f.j.N);
        }
        if (view.getId() == R.id.tv_iab_tab) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.B, this.f.j.N);
        }
        if (view.getId() == R.id.ot_vl_tv_filter) {
            a(z, this.C, this.f.j.N);
        }
        if (view.getId() == R.id.ot_vl_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.f;
            C0202c c0202c = cVar.j.N;
            ImageView imageView = this.j;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageView, cVar.c());
        }
        if (view.getId() == R.id.ot_tv_vl_close_button) {
            C0202c c0202c2 = this.f.q.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(c0202c2.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.J, c0202c2);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, this.J, c0202c2, this.f.q.e(), this.f.a());
            }
        }
        if (view.getId() == R.id.ot_tv_vl_close) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.f;
            C0202c c0202c3 = cVar2.j.N;
            ImageButton imageButton = this.I;
            boolean z3 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c3, imageButton, cVar2.c());
        }
    }

    @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
    public final void onItemClick(String str, boolean z) {
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.a aVar;
        ViewOnKeyListenerC0183k viewOnKeyListenerC0183k;
        j0 j0Var;
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            return true;
        }
        if (view.getId() == R.id.ot_vl_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.j.setImportantForAccessibility(2);
            dismiss();
            return true;
        }
        if (view.getId() == R.id.tv_btn_vl_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            b(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
            return true;
        }
        if ((view.getId() == R.id.tv_btn_vl_accept || view.getId() == R.id.tv_btn_vl_reject || view.getId() == R.id.tv_btn_vl_confirm) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            if (this.G) {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.F) && (j0Var = this.s) != null) {
                    j0Var.b();
                }
                if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F) && (viewOnKeyListenerC0183k = this.t) != null) {
                    LinearLayout linearLayout = viewOnKeyListenerC0183k.e;
                    if (linearLayout == null || linearLayout.getVisibility() != 0) {
                        Button button = viewOnKeyListenerC0183k.b;
                        if (button != null && !com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) {
                            viewOnKeyListenerC0183k.b.requestFocus();
                        }
                    } else {
                        viewOnKeyListenerC0183k.e.requestFocus();
                    }
                }
            } else {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
                    this.n.notifyDataSetChanged();
                }
                if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F) && (aVar = this.o) != null) {
                    aVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == R.id.tv_btn_vl_accept && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            b(31, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
            return true;
        }
        if (view.getId() == R.id.tv_btn_vl_reject && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            b(32, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
            return true;
        }
        if (view.getId() == R.id.ot_vl_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            HashMap map = this.k;
            k0 k0Var = new k0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            k0Var.setArguments(bundle);
            k0Var.c = this;
            k0Var.g = map;
            k0Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            return true;
        }
        if (view.getId() == R.id.ot_tv_vl_close_button && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, this.f);
            return true;
        }
        if (view.getId() == R.id.ot_tv_vl_close && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CLOSE, this.f);
            return true;
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("A_F", this.x);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("G_L", this.y);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("M_R", this.z);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("S_Z", this.A);
        }
        if (view.getId() != R.id.tv_iab_tab || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        l();
        return false;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(this.f.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) this.a) == null) {
            return;
        }
        ViewCompat.setAccessibilityHeading(this.r, true);
        FragmentActivity fragmentActivity = this.a;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Object systemService = fragmentActivity.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
        boolean z = ((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.f.j;
        String str = uVar.q;
        String str2 = uVar.x;
        Button button = this.x;
        button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "A_F", z, button.isFocused(), a(this.x), str2));
        Button button2 = this.y;
        button2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "G_L", z, button2.isFocused(), a(this.y), str2));
        Button button3 = this.z;
        button3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "M_R", z, button3.isFocused(), a(this.z), str2));
        Button button4 = this.A;
        button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "S_Z", z, button4.isFocused(), a(this.A), str2));
        ImageButton imageButton = this.C;
        imageButton.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.P.f.v, z, imageButton.isFocused(), a(this.C), str2));
        ImageButton imageButton2 = this.C;
        imageButton2.setSelected(a(imageButton2));
        b();
        this.v.setAccessibilityDelegate(new r0(this));
        this.w.setAccessibilityDelegate(new s0(this));
        this.u.setAccessibilityDelegate(new t0(this));
        this.J.setAccessibilityDelegate(new u0(this));
        this.I.setAccessibilityDelegate(new v0(this));
        this.B.setAccessibilityDelegate(new w0(this));
        this.x.setAccessibilityDelegate(new x0(this));
        this.y.setAccessibilityDelegate(new y0(this));
        this.z.setAccessibilityDelegate(new z0(this));
        this.A.setAccessibilityDelegate(new o0(this));
        this.C.setAccessibilityDelegate(new p0(this));
        FragmentActivity fragmentActivity2 = this.a;
        Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
        Object systemService2 = fragmentActivity2.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
        if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            FragmentActivity fragmentActivity3 = this.a;
            Intrinsics.checkNotNullParameter(fragmentActivity3, "context");
            Object systemService3 = fragmentActivity3.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService3;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager == null) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            ViewCompat.setAccessibilityHeading(this.r, true);
            sb.append(this.r.getText()).append(". ").append(this.P.f.u);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public final /* synthetic */ void d(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.t.a();
        }
    }

    public final void b(int i, String str) {
        A a = this.c;
        if (a != null) {
            a.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, str, this.f);
        }
    }

    public final /* synthetic */ void e() {
        View viewFindViewByPosition = this.e.getLayoutManager().findViewByPosition(this.K);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final /* synthetic */ void d() {
        this.j.setImportantForAccessibility(1);
    }

    public final void b(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            ViewOnKeyListenerC0183k viewOnKeyListenerC0183k = this.t;
            LinearLayout linearLayout = viewOnKeyListenerC0183k.e;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                viewOnKeyListenerC0183k.e.requestFocus();
                return;
            }
            Button button = viewOnKeyListenerC0183k.b;
            if (button == null || com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) {
                return;
            }
            viewOnKeyListenerC0183k.b.requestFocus();
        }
    }

    public final void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        bottomSheetDialog.setTitle(this.g.b() + " - " + this.f.k);
    }

    public static /* synthetic */ void b(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void b() {
        this.j.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        });
        this.j.setContentDescription(this.f.r);
        this.j.setAccessibilityDelegate(new q0(this));
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        this.j.setImportantForAccessibility(2);
        dismiss();
        return true;
    }

    public final void a(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            k();
        }
    }

    public final void a(String str, String str2) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.f.j.N.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.x, this.f, false);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.y, this.f, false);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.z, this.f, false);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.A, this.f, false);
            ImageButton imageButton = this.C;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) imageButton, this.f, a(imageButton));
            return;
        }
        a(str, str2, this.x);
        a(str, str2, this.y);
        a(str, str2, this.z);
        a(str, str2, this.A);
        a(str, str2, this.C);
    }

    public final void a(String str, String str2, View view) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(Color.parseColor(str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(Color.parseColor(str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (a(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.f.j.Q;
                str2 = nVar.f;
                view.getBackground().setTint(Color.parseColor(nVar.e));
            }
            ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(Color.parseColor(str2)));
        }
    }

    public final void c(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from RV item section.");
            this.G = true;
            i();
        }
    }

    public final /* synthetic */ void c(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.s.c();
        }
    }

    public final void a() {
        this.D.clear();
        this.A.setSelected(false);
        this.y.setSelected(false);
        this.z.setSelected(false);
        this.x.setSelected(false);
        C0202c c0202c = this.f.j.N;
        a(c0202c.b, c0202c.e(), this.x);
        a(c0202c.b, c0202c.e(), this.y);
        a(c0202c.b, c0202c.e(), this.z);
        a(c0202c.b, c0202c.e(), this.A);
    }

    public final void a(String str, Button button) {
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            this.D.remove(str);
            C0202c c0202c = this.f.j.N;
            String str2 = c0202c.b;
            String strE = c0202c.e();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(this.f.j.N.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button, this.f, false);
            } else {
                a(str2, strE, button);
            }
            if (this.D.isEmpty()) {
                this.E = "A_F";
            } else if (!this.D.contains(this.E)) {
                ArrayList<String> arrayList = this.D;
                this.E = arrayList.get(arrayList.size() - 1);
            }
        } else {
            this.E = str;
            this.D.add(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.f.j;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = uVar.Q;
            String str3 = nVar.e;
            String str4 = nVar.f;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(uVar.N.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button, this.f, true);
            } else {
                a(str3, str4, button);
            }
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar = this.n;
            mVar.k = this.D;
            ArrayList arrayList2 = (ArrayList) mVar.b();
            if (arrayList2.isEmpty()) {
                a(arrayList2);
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar2 = this.n;
                mVar2.h = 0;
                mVar2.notifyDataSetChanged();
                a(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                return;
            }
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar3 = this.n;
            mVar3.h = 0;
            mVar3.notifyDataSetChanged();
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.a aVar = this.o;
            aVar.i = this.D;
            ArrayList arrayList3 = (ArrayList) aVar.a();
            if (arrayList3.isEmpty()) {
                a(arrayList3);
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.a aVar2 = this.o;
                aVar2.f = 0;
                aVar2.notifyDataSetChanged();
                a(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                return;
            }
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.a aVar3 = this.o;
            aVar3.f = 0;
            aVar3.notifyDataSetChanged();
        }
    }

    public static void a(List list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().u);
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            C0164n.a("JSONException : ", e, 3, "TvSDKListFilter");
        }
        list.add(jSONObject);
    }

    public final /* synthetic */ void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.s.b();
        }
    }

    public final void a(int i, String str) {
        this.K = i;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            if (this.b.getVendorDetails(OTVendorListMode.IAB, str) == null) {
                this.b.reInitVendorArray();
            }
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            j0 j0Var = new j0();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            j0Var.setArguments(bundle);
            j0Var.u = this;
            j0Var.s = oTPublishersHeadlessSDK;
            j0Var.t = oTPublishersHeadlessSDK.getVendorDetails(Integer.parseInt(str));
            j0Var.A = aVar;
            this.s = j0Var;
            a(j0Var);
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            if (this.b.getVendorDetails(OTVendorListMode.GOOGLE, str) == null) {
                this.b.reInitVendorArray();
            }
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
            ViewOnKeyListenerC0183k viewOnKeyListenerC0183k = new ViewOnKeyListenerC0183k();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            viewOnKeyListenerC0183k.setArguments(bundle2);
            viewOnKeyListenerC0183k.i = this;
            viewOnKeyListenerC0183k.g = oTPublishersHeadlessSDK2;
            viewOnKeyListenerC0183k.h = oTPublishersHeadlessSDK2.getVendorDetails(OTVendorListMode.GOOGLE, str);
            viewOnKeyListenerC0183k.l = aVar2;
            this.t = viewOnKeyListenerC0183k;
            a(viewOnKeyListenerC0183k);
        }
    }

    public final void a(Fragment fragment) {
        getChildFragmentManager().beginTransaction().replace(R.id.ot_vl_detail_container, fragment).addToBackStack((String) null).commit();
        fragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0$$ExternalSyntheticLambda8
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                this.f$0.e(lifecycleOwner, event);
            }
        });
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.a aVar;
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar;
        if (i == 24) {
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.F) && (mVar = this.n) != null) {
                mVar.notifyDataSetChanged();
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F) && (aVar = this.o) != null) {
                aVar.notifyDataSetChanged();
            }
        }
        if (i == 22) {
            this.u.requestFocus();
        }
    }

    public final void a(boolean z, View view, C0202c c0202c) {
        boolean z2;
        if (!com.onetrust.otpublishers.headless.accessibility.a.b(this.a)) {
            z2 = z;
        } else if (view instanceof Button) {
            z2 = z;
            view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.f.j.q, ((Button) view).getText().toString(), true, z2, a(view), this.f.j.x));
        } else {
            z2 = z;
            if (view instanceof ImageButton) {
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.P.f.v, true, z2, a(this.C), this.f.j.x));
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(true, view, this.f, false);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.i) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.j)) {
                return;
            }
            view.getBackground().setTint(Color.parseColor(c0202c.i));
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(c0202c.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(Color.parseColor(c0202c.j)));
                    return;
                }
                return;
            }
        }
        if (a(view)) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, this.f, true);
                return;
            }
            view.getBackground().setTint(Color.parseColor(this.f.j.Q.e));
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(this.f.j.Q.f));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(Color.parseColor(this.f.j.Q.f)));
                    return;
                }
                return;
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, this.f, false);
            return;
        }
        view.getBackground().setTint(Color.parseColor(c0202c.b));
        if (view instanceof Button) {
            ((Button) view).setTextColor(Color.parseColor(c0202c.e()));
        } else if (view instanceof ImageButton) {
            ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(Color.parseColor(c0202c.e())));
        }
    }

    public final boolean a(View view) {
        if (!(view instanceof Button)) {
            HashMap map = this.k;
            return (map == null || map.isEmpty()) ? false : true;
        }
        Button button = (Button) view;
        return a(button, "A_F", "A") || a(button, "G_L", ErrorCodeUtils.ERROR_CODE_G) || a(button, "M_R", "M") || a(button, "S_Z", "S");
    }

    public final boolean a(Button button, String str, String str2) {
        return this.D.contains(str) && button.getText().toString().startsWith(str2);
    }
}
