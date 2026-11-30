package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnFocusChangeListenerC0186l extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d, View.OnFocusChangeListener {
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public Context d;
    public JSONObject e;
    public LinearLayout f;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c g;
    public ImageButton h;

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a() {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i, boolean z, boolean z2) {
    }

    public final /* synthetic */ void b(View view) {
        dismiss();
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setStyle(0, R.style.OTRightSlideSheetStyle);
        this.d = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.d;
        int i = R.layout.ot_pc_illustration_detail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        a(viewInflate);
        b();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_illustration_sub_grp_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.g;
            C0202c c0202c = cVar.j.N;
            ImageButton imageButton = this.h;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, cVar.c());
        }
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = getResources().getDimensionPixelSize(R.dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(this.g.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.d;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            this.b.setFocusable(true);
            this.b.setFocusableInTouchMode(true);
        }
    }

    public final void b() {
        JSONArray jSONArray;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.g = cVarB;
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.d, this.a, cVarB.p);
        ViewCompat.setAccessibilityHeading(this.a, true);
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.d, this.b, com.onetrust.otpublishers.headless.UI.Helper.i.a(this.e));
        ViewCompat.setAccessibilityHeading(this.b, true);
        this.h.setVisibility(0);
        this.h.setContentDescription(this.g.r);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.g;
        String strC = cVar.c();
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = cVar.j;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c = uVar.z;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = uVar.H;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            this.a.setTextSize(Float.parseFloat(c.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c2.a.b)) {
            this.b.setTextSize(Float.parseFloat(c2.a.b));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            this.a.setTextColor(Color.parseColor(strC));
        } else {
            this.a.setTextColor(Color.parseColor(c.c));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(c2.c)) {
            this.b.setTextColor(Color.parseColor(strC));
        } else {
            this.b.setTextColor(Color.parseColor(c2.c));
        }
        this.f.setBackgroundColor(Color.parseColor(cVar.a()));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, cVar.j.N, (ImageView) this.h, cVar.c());
        this.h.setNextFocusDownId(R.id.tv_category_desc);
        if (this.e.has("IabIllustrations")) {
            try {
                jSONArray = this.e.getJSONArray("IabIllustrations");
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing iab illustrations. Error = "), 6, "TVIllustration");
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null || com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
            return;
        }
        String strC2 = this.g.c();
        this.b.setTextColor(Color.parseColor(strC2));
        this.c.setAdapter(new com.onetrust.otpublishers.headless.UI.TVUI.adapter.b(this.d, strC2, jSONArray));
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void a(View view) {
        this.a = (TextView) view.findViewById(R.id.tv_category_title);
        this.b = (TextView) view.findViewById(R.id.subgroup_list_title);
        this.c = view.findViewById(R.id.tv_subgroup_list);
        this.f = (LinearLayout) view.findViewById(R.id.tv_grp_detail_lyt);
        this.h = (ImageButton) view.findViewById(R.id.tv_illustration_sub_grp_back);
        this.c.setHasFixedSize(true);
        this.c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.h.setOnFocusChangeListener(this);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.b(view2);
            }
        });
    }
}
