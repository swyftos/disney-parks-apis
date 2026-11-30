package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0161k;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class k0 extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public TextView a;
    public FragmentActivity b;
    public A0 c;
    public RecyclerView d;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.d f;
    public HashMap g = new HashMap();
    public Button h;
    public Button i;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.j j;
    public ImageButton k;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            k0.this.d.removeOnLayoutChangeListener(this);
            if (k0.this.d.getChildCount() > 0) {
                k0.this.d.getChildAt(0).requestFocus();
            }
        }
    }

    public final void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        bottomSheetDialog.setTitle(this.f.f.n);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.b = getActivity();
        setStyle(0, R.style.OTRightSlideSheetStyle);
        this.e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k0$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k0$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity fragmentActivity = this.b;
        int i = R.layout.ot_tv_purpose_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(R.id.ot_tv_filter_title);
        this.d = viewInflate.findViewById(R.id.ot_tv_filter_list);
        this.i = (Button) viewInflate.findViewById(R.id.ot_tv_filter_clear);
        this.h = (Button) viewInflate.findViewById(R.id.ot_tv_filter_apply);
        ((LinearLayout) viewInflate.findViewById(R.id.ot_tv_filter_layout)).setBackgroundColor(Color.parseColor(this.e.a()));
        this.a.requestFocus();
        this.k = (ImageButton) viewInflate.findViewById(R.id.tv_vl_filter_back);
        this.h.setOnKeyListener(this);
        this.i.setOnKeyListener(this);
        this.h.setOnFocusChangeListener(this);
        this.i.setOnFocusChangeListener(this);
        this.k.setOnKeyListener(this);
        this.k.setOnFocusChangeListener(this);
        String strC = this.e.c();
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.h, this.e.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.i, this.e.j.N);
        this.a.setTextColor(Color.parseColor(strC));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.e;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, cVar.j.N, (ImageView) this.k, cVar.c());
        try {
            this.i.setText(this.f.d);
            this.h.setText(this.f.c);
            JSONObject jSONObjectB = this.e.b(this.b);
            this.a.setText(this.f.f.n);
            if (this.g == null) {
                this.g = new HashMap();
            }
            if (jSONObjectB != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("Groups");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                this.j = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.j(com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONArrayOptJSONArray), this.e.c(), this.g, this);
                this.d.setLayoutManager(new LinearLayoutManager(this.b));
                this.d.setAdapter(this.j);
            }
            return viewInflate;
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while populating VL fields"), 6, "TVVendorListFilter");
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.ot_tv_filter_clear) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.i, this.e.j.N);
        }
        if (view.getId() == R.id.ot_tv_filter_apply) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.h, this.e.j.N);
        }
        if (view.getId() == R.id.tv_vl_filter_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.e;
            C0202c c0202c = cVar.j.N;
            ImageButton imageButton = this.k;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, cVar.c());
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.b)) {
            return true;
        }
        if (view.getId() == R.id.ot_tv_filter_clear && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.j jVar = this.j;
            HashMap map = new HashMap();
            jVar.getClass();
            jVar.d = new HashMap(map);
            this.j.notifyDataSetChanged();
            this.g = new HashMap();
            com.onetrust.otpublishers.headless.accessibility.a.a(this.b, this.e.j.r);
            return true;
        }
        if (view.getId() == R.id.ot_tv_filter_apply && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a();
            return true;
        }
        if (view.getId() != R.id.tv_vl_filter_back || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        dismiss();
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
        attributes.width = getResources().getDimensionPixelSize(R.dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(this.e.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) this.b) != null) {
            ViewCompat.setAccessibilityHeading(this.a, true);
            this.h.setAccessibilityDelegate(new l0(this));
            this.i.setAccessibilityDelegate(new m0(this));
            this.k.setContentDescription(this.e.r);
            this.k.setAccessibilityDelegate(new n0(this));
            if (com.onetrust.otpublishers.headless.accessibility.a.d(this.b)) {
                com.onetrust.otpublishers.headless.accessibility.a.a((Context) this.b, this.a.getText().toString() + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().f.u);
            }
        }
        this.d.addOnLayoutChangeListener(new a());
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void a() {
        A0 a0 = this.c;
        HashMap map = this.g;
        a0.getClass();
        a0.l = !map.isEmpty();
        a0.k = map;
        a0.a(false, (View) a0.C, a0.f.j.N);
        a0.n.f = !map.isEmpty();
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar = a0.n;
        mVar.g = map;
        mVar.b();
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m mVar2 = a0.n;
        mVar2.h = 0;
        mVar2.notifyDataSetChanged();
        ImageButton imageButton = a0.C;
        imageButton.setSelected(a0.a(imageButton));
        try {
            a0.j();
        } catch (JSONException e) {
            C0161k.a(e, new StringBuilder("error while setting first vendor detail,err "), 6, "TVVendorList");
        }
        dismiss();
    }
}
