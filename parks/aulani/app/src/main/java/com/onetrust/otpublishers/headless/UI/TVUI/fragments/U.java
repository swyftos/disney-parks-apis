package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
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
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class U extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public ImageButton A;
    public Button B;
    public View C;
    public View D;
    public View E;
    public View F;
    public View G;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.a I;
    public FragmentActivity a;
    public A b;
    public RecyclerView c;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c d;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.d e;
    public RelativeLayout f;
    public LinearLayout g;
    public ImageButton h;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.h j;
    public TextView k;
    public N l;
    public Button m;
    public Button n;
    public Button o;
    public Button p;
    public Button q;
    public Button r;
    public Button s;
    public ImageButton t;
    public ArrayList<String> u;
    public String v;
    public OTPublishersHeadlessSDK w;
    public com.onetrust.otpublishers.headless.Internal.Event.a x;
    public boolean y;
    public TextView z;
    public ArrayList i = new ArrayList();
    public int H = 0;

    public class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i == 16) {
                U.this.dismiss();
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
    }

    public final void b(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from Button section.");
            this.y = true;
            this.l.a();
        }
    }

    public final /* synthetic */ void c() {
        this.h.setImportantForAccessibility(1);
    }

    public final void d(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item in filter section.");
            e();
        }
    }

    public final void e() {
        final Button button;
        if (this.v.equals("A_F")) {
            button = this.p;
        } else if (this.v.equals("G_L")) {
            button = this.q;
        } else if (this.v.equals("M_R")) {
            button = this.r;
        } else {
            button = this.v.equals("S_Z") ? this.s : null;
        }
        if (button != null) {
            ViewCompat.setImportantForAccessibility(button, 1);
            button.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    U.b(button);
                }
            }, 300L);
        }
    }

    public final void f() {
        this.c.scrollToPosition(this.H);
        this.c.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        }, 500L);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.a = getActivity();
        this.d = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
        this.I = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
        this.u = new ArrayList<>();
        this.v = "A_F";
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity fragmentActivity = this.a;
        int i = R.layout.ot_sdk_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_sdk_list);
        this.c = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f = (RelativeLayout) viewInflate.findViewById(R.id.tv_sdk_main_lyt);
        this.g = (LinearLayout) viewInflate.findViewById(R.id.tv_btn_sdk_layout);
        this.h = (ImageButton) viewInflate.findViewById(R.id.ot_sdk_back);
        this.k = (TextView) viewInflate.findViewById(R.id.tv_sdk_title);
        this.m = (Button) viewInflate.findViewById(R.id.tv_btn_sdk_confirm);
        this.n = (Button) viewInflate.findViewById(R.id.tv_btn_sdk_accept);
        this.o = (Button) viewInflate.findViewById(R.id.tv_btn_sdk_reject);
        this.t = (ImageButton) viewInflate.findViewById(R.id.ot_sdk_tv_filter);
        this.p = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_a_f_sdk);
        this.q = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_g_l_sdk);
        this.r = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_m_r_sdk);
        this.s = (Button) viewInflate.findViewById(R.id.ot_tv_alphabet_s_z_sdk);
        this.C = viewInflate.findViewById(R.id.ot_sdk_button_div);
        this.B = (Button) viewInflate.findViewById(R.id.ot_tv_sdk_close_button);
        this.A = (ImageButton) viewInflate.findViewById(R.id.ot_tv_sdk_close);
        this.z = (TextView) viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        this.D = viewInflate.findViewById(R.id.sdk_list_focus_redirector);
        this.E = viewInflate.findViewById(R.id.sdk_list_accessibility_focus_bridge_right);
        this.F = viewInflate.findViewById(R.id.sdk_list_accessibility_focus_bridge_left);
        this.G = viewInflate.findViewById(R.id.sdk_list_filter_accessibility_focus_bridge);
        b();
        String strA = this.d.a();
        String strC = this.d.c();
        C0202c c0202c = this.d.j.N;
        String str = c0202c.b;
        String strE = c0202c.e();
        com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, this.m);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.d.j.L, this.n);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.d.j.M, this.o);
        this.f.setBackgroundColor(Color.parseColor(strA));
        this.g.setBackgroundColor(Color.parseColor(strA));
        this.c.setBackgroundColor(Color.parseColor(this.d.j.Q.a));
        this.k.setTextColor(Color.parseColor(strC));
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.d.j.N.d)) {
            a(str, strE, this.p);
            a(str, strE, this.q);
            a(str, strE, this.r);
            a(str, strE, this.s);
            a(str, strE, this.t);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.p, this.d, false);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.q, this.d, false);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.r, this.d, false);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) this.s, this.d, false);
            ImageButton imageButton = this.t;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) imageButton, this.d, a(imageButton));
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) this.h, this.d.c());
        this.C.setBackgroundColor(Color.parseColor(strC));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.d;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = cVar.q;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) this.A, cVar.c());
        this.A.setVisibility(cVar2.o);
        this.z.setVisibility(cVar2.o);
        if (cVar2.o == 0 && !com.onetrust.otpublishers.headless.Internal.d.d(cVar2.d())) {
            this.A.setContentDescription(cVar2.d());
            this.z.setText(cVar2.d());
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar2.d())) {
            this.B.setText(cVar2.d());
            if (com.onetrust.otpublishers.headless.Internal.b.b(cVar2.r.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(cVar2.r, this.B);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(this.B, cVar2.e(), this.d.a());
            }
        }
        this.B.setVisibility(cVar2.s);
        this.h.setContentDescription(this.d.r);
        this.z.setTextColor(Color.parseColor(this.d.c()));
        this.k.setVisibility(0);
        this.k.setText(this.e.e);
        this.h.setNextFocusUpId(R.id.ot_sdk_back);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.h(getContext(), this, this.i);
        this.j = hVar;
        List<JSONObject> listA = hVar.a();
        this.c.setAdapter(this.j);
        if (8 == this.e.g.l) {
            this.t.setVisibility(8);
        } else {
            this.t.setVisibility(0);
        }
        if (listA != null) {
            ArrayList arrayList = (ArrayList) listA;
            if (!arrayList.isEmpty()) {
                JSONObject jSONObject = (JSONObject) arrayList.get(0);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.x;
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.w;
                N n = new N();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
                n.setArguments(bundle2);
                n.n = this;
                n.j = jSONObject;
                n.r = aVar;
                n.s = oTPublishersHeadlessSDK;
                this.l = n;
                a(n);
            }
        }
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_btn_sdk_confirm) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.m, this.d.j.N);
        }
        if (view.getId() == R.id.tv_btn_sdk_reject) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.o, this.d.j.M);
        }
        if (view.getId() == R.id.tv_btn_sdk_accept) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.n, this.d.j.L);
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f_sdk) {
            a(z, this.p, this.d.j.N);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l_sdk) {
            a(z, this.q, this.d.j.N);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r_sdk) {
            a(z, this.r, this.d.j.N);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z_sdk) {
            a(z, this.s, this.d.j.N);
        }
        if (view.getId() == R.id.ot_sdk_tv_filter) {
            a(z, this.t, this.d.j.N);
        }
        if (view.getId() == R.id.ot_sdk_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.d;
            C0202c c0202c = cVar.j.N;
            ImageButton imageButton = this.h;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, cVar.c());
        }
        if (view.getId() == R.id.ot_tv_sdk_close_button) {
            C0202c c0202c2 = this.d.q.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(c0202c2.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.B, c0202c2);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, this.B, c0202c2, this.d.q.e(), this.d.a());
            }
        }
        if (view.getId() == R.id.ot_tv_sdk_close) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.d;
            C0202c c0202c3 = cVar2.j.N;
            ImageButton imageButton2 = this.A;
            boolean z3 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c3, imageButton2, cVar2.c());
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            return true;
        }
        if (view.getId() == R.id.ot_sdk_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            ArrayList arrayList = this.i;
            new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a((arrayList == null || arrayList.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a(this.a) : this.i, this.w);
            this.h.setImportantForAccessibility(2);
            dismiss();
        }
        if (view.getId() == R.id.tv_btn_sdk_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            ArrayList arrayList2 = this.i;
            new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a((arrayList2 == null || arrayList2.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a(this.a) : this.i, this.w);
            a(43, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
        if ((view.getId() == R.id.tv_btn_sdk_accept || view.getId() == R.id.tv_btn_sdk_reject || view.getId() == R.id.tv_btn_sdk_confirm) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            if (this.y) {
                N n = this.l;
                if (n.g.getVisibility() == 0) {
                    n.g.requestFocus();
                } else {
                    n.d.setFocusableInTouchMode(true);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(n.d.getText().toString())) {
                        n.d.requestFocus();
                    }
                }
            } else {
                this.j.notifyDataSetChanged();
            }
            return true;
        }
        if (view.getId() == R.id.tv_btn_sdk_accept && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a(41, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (view.getId() == R.id.tv_btn_sdk_reject && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a(12, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (view.getId() == R.id.ot_sdk_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            ArrayList arrayList3 = this.i;
            O o = new O();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
            o.setArguments(bundle);
            o.g = arrayList3;
            o.c = this;
            o.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("A_F", this.p);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("G_L", this.q);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("M_R", this.r);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a("S_Z", this.s);
        }
        if (view.getId() == R.id.ot_tv_sdk_close_button && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.w, this.x, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, this.d);
            return true;
        }
        if (view.getId() != R.id.ot_tv_sdk_close || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.w, this.x, OTConsentInteractionType.SDK_LIST_CLOSE, this.d);
        return true;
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
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(this.d.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) this.a) == null) {
            return;
        }
        ViewCompat.setAccessibilityHeading(this.k, true);
        boolean zD = com.onetrust.otpublishers.headless.accessibility.a.d(this.a);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.d.j;
        String str = uVar.q;
        String str2 = uVar.x;
        Button button = this.p;
        button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "A_F", zD, button.isFocused(), a(this.p), str2));
        Button button2 = this.q;
        button2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "G_L", zD, button2.isFocused(), a(this.q), str2));
        Button button3 = this.r;
        button3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "M_R", zD, button3.isFocused(), a(this.r), str2));
        Button button4 = this.s;
        button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "S_Z", zD, button4.isFocused(), a(this.s), str2));
        a();
        ImageButton imageButton = this.t;
        imageButton.setSelected(a(imageButton));
        ImageButton imageButton2 = this.t;
        imageButton2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.I.f.v, zD, imageButton2.isFocused(), a(this.t), str2));
        this.n.setAccessibilityDelegate(new V(this));
        this.o.setAccessibilityDelegate(new W(this));
        this.m.setAccessibilityDelegate(new X(this));
        this.B.setAccessibilityDelegate(new Y(this));
        this.A.setAccessibilityDelegate(new Z(this));
        this.p.setAccessibilityDelegate(new C0173a0(this));
        this.q.setAccessibilityDelegate(new b0(this));
        this.r.setAccessibilityDelegate(new c0(this));
        this.s.setAccessibilityDelegate(new d0(this));
        this.t.setAccessibilityDelegate(new T(this));
        FragmentActivity fragmentActivity = this.a;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Object systemService = fragmentActivity.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
        if (((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            FragmentActivity fragmentActivity2 = this.a;
            Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
            Object systemService2 = fragmentActivity2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService2;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager == null) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            ViewCompat.setAccessibilityHeading(this.k, true);
            sb.append(this.k.getText()).append(". ").append(this.I.f.u);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public final void c(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from RV item section.");
            this.y = true;
            this.l.a();
        }
    }

    public final /* synthetic */ void d() {
        View viewFindViewByPosition = this.c.getLayoutManager().findViewByPosition(this.H);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final void b() {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            this.D.setVisibility(0);
            this.E.setVisibility(0);
            this.F.setVisibility(0);
            this.G.setVisibility(0);
            this.m.setNextFocusLeftId(R.id.sdk_list_accessibility_focus_bridge_right);
            this.n.setNextFocusLeftId(R.id.sdk_list_accessibility_focus_bridge_right);
            this.o.setNextFocusLeftId(R.id.sdk_list_accessibility_focus_bridge_right);
        }
        this.h.setOnKeyListener(this);
        this.o.setOnKeyListener(this);
        this.n.setOnKeyListener(this);
        this.m.setOnKeyListener(this);
        this.t.setOnKeyListener(this);
        this.p.setOnKeyListener(this);
        this.q.setOnKeyListener(this);
        this.r.setOnKeyListener(this);
        this.s.setOnKeyListener(this);
        this.h.setOnFocusChangeListener(this);
        this.o.setOnFocusChangeListener(this);
        this.n.setOnFocusChangeListener(this);
        this.m.setOnFocusChangeListener(this);
        this.t.setOnFocusChangeListener(this);
        this.p.setOnFocusChangeListener(this);
        this.q.setOnFocusChangeListener(this);
        this.r.setOnFocusChangeListener(this);
        this.s.setOnFocusChangeListener(this);
        this.B.setOnFocusChangeListener(this);
        this.B.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.A.setOnFocusChangeListener(this);
        this.D.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.a(view, z);
            }
        });
        this.E.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.b(view, z);
            }
        });
        this.F.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.c(view, z);
            }
        });
        this.G.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.d(view, z);
            }
        });
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        this.h.setImportantForAccessibility(2);
        dismiss();
        return true;
    }

    public final void a() {
        this.h.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
        this.h.setContentDescription(this.d.r);
        this.h.setAccessibilityDelegate(new a());
    }

    public final void a(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            f();
        }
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
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.d.j.Q;
                str2 = nVar.f;
                view.getBackground().setTint(Color.parseColor(nVar.e));
            }
            ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(Color.parseColor(str2)));
        }
    }

    public final void a(int i, String str) {
        A a2 = this.b;
        if (a2 != null) {
            a2.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.w, this.x, str, this.d);
        }
    }

    public final void a(String str, Button button) {
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            this.u.remove(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.d.j;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = uVar.Q;
            String str2 = nVar.e;
            String str3 = nVar.f;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(uVar.N.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button, this.d, false);
            } else {
                a(str2, str3, button);
            }
            if (this.u.size() == 0) {
                this.v = "A_F";
            } else if (!this.u.contains(this.v)) {
                ArrayList<String> arrayList = this.u;
                this.v = arrayList.get(arrayList.size() - 1);
            }
        } else {
            this.v = str;
            this.u.add(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.d.j;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = uVar2.Q;
            String str4 = nVar2.e;
            String str5 = nVar2.f;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(uVar2.N.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button, this.d, true);
            } else {
                a(str4, str5, button);
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar = this.j;
        hVar.g = this.u;
        ArrayList arrayList2 = (ArrayList) hVar.a();
        if (arrayList2.isEmpty()) {
            a((List<JSONObject>) arrayList2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar2 = this.j;
        hVar2.e = 0;
        hVar2.notifyDataSetChanged();
        if (arrayList2.isEmpty()) {
            return;
        }
        JSONObject jSONObject = (JSONObject) arrayList2.get(0);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.x;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.w;
        N n = new N();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        n.setArguments(bundle);
        n.n = this;
        n.j = jSONObject;
        n.r = aVar;
        n.s = oTPublishersHeadlessSDK;
        this.l = n;
        a(n);
    }

    public static /* synthetic */ void b(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void a(N n) {
        getChildFragmentManager().beginTransaction().replace(R.id.ot_sdk_detail_container, n).addToBackStack((String) null).commit();
        n.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.U$$ExternalSyntheticLambda1
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                this.f$0.a(lifecycleOwner, event);
            }
        });
    }

    public final /* synthetic */ void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.o.clearFocus();
            this.n.clearFocus();
            this.m.clearFocus();
        }
    }

    public final void a(ArrayList arrayList) {
        this.i = arrayList;
        this.j.d = arrayList;
        a(false, this.t, this.d.j.N);
        ArrayList arrayList2 = (ArrayList) this.j.a();
        if (arrayList2.isEmpty()) {
            a((List<JSONObject>) arrayList2);
        } else {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar = this.j;
            hVar.e = 0;
            hVar.notifyDataSetChanged();
            if (!arrayList2.isEmpty()) {
                JSONObject jSONObject = (JSONObject) arrayList2.get(0);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.x;
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.w;
                N n = new N();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
                n.setArguments(bundle);
                n.n = this;
                n.j = jSONObject;
                n.r = aVar;
                n.s = oTPublishersHeadlessSDK;
                this.l = n;
                a(n);
            }
        }
        View view = this.t;
        view.setSelected(a(view));
        if (com.onetrust.otpublishers.headless.accessibility.a.b(this.a)) {
            ImageButton imageButton = this.t;
            imageButton.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.I.f.v, true, imageButton.isFocused(), a(this.t), this.d.j.x));
        }
    }

    public final void a(List<JSONObject> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Name", com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().u);
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            C0164n.a("JSONException : ", e, 3, "TvSDKListFilter");
        }
        list.add(jSONObject);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar = this.j;
        hVar.e = 0;
        hVar.notifyDataSetChanged();
    }

    public final void a(boolean z, View view, C0202c c0202c) {
        boolean z2;
        if (!com.onetrust.otpublishers.headless.accessibility.a.b(this.a)) {
            z2 = z;
        } else if (view instanceof Button) {
            z2 = z;
            view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.d.j.q, ((Button) view).getText().toString(), true, z2, a(view), this.d.j.x));
        } else {
            z2 = z;
            if (view instanceof ImageButton) {
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(this.I.f.v, true, z2, a(this.t), this.d.j.x));
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(true, view, this.d, false);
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
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, this.d, true);
                return;
            }
            view.getBackground().setTint(Color.parseColor(this.d.j.Q.e));
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(this.d.j.Q.f));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageButton) view, ColorStateList.valueOf(Color.parseColor(this.d.j.Q.f)));
                    return;
                }
                return;
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, this.d, false);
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
            ArrayList arrayList = this.i;
            return (arrayList == null || arrayList.isEmpty()) ? false : true;
        }
        Button button = (Button) view;
        return a(button, "A_F", "A") || a(button, "G_L", ErrorCodeUtils.ERROR_CODE_G) || a(button, "M_R", "M") || a(button, "S_Z", "S");
    }

    public final boolean a(Button button, String str, String str2) {
        return this.u.contains(str) && button.getText().toString().startsWith(str2);
    }
}
