package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class l extends RecyclerView.h<e> {
    public final Fragment a;
    public final JSONArray b;
    public final Context c;
    public final OTPublishersHeadlessSDK d;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.b e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();

    public class a extends View.AccessibilityDelegate {
        public final /* synthetic */ e a;

        public a(e eVar) {
            this.a = eVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            l.this.K(this.a);
            return true;
        }
    }

    public class b implements androidx.lifecycle.b0 {
        public final /* synthetic */ com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0 a;

        public b(com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0 i0Var) {
            this.a = i0Var;
        }

        public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
            l lVar = l.this;
            com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0 i0Var = this.a;
            lVar.getClass();
            if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
                i0Var.F2();
                i0Var.getLifecycle().d(this);
            }
        }
    }

    public class c {
        public c() {
        }
    }

    public interface d {
        void a();

        void a(int i);

        void s(int i, boolean z, boolean z2);
    }

    public static class e extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final ImageView d;
        public final LinearLayout e;

        public e(View view) {
            super(view);
            this.b = (TextView) view.findViewById(nh0.d.q6);
            this.c = (TextView) view.findViewById(nh0.d.O);
            this.a = (TextView) view.findViewById(nh0.d.c2);
            this.d = (ImageView) view.findViewById(nh0.d.Z1);
            this.e = (LinearLayout) view.findViewById(nh0.d.o6);
        }
    }

    public l(JSONArray jSONArray, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, d dVar) {
        this.c = context;
        this.b = jSONArray;
        this.d = oTPublishersHeadlessSDK;
        this.a = (Fragment) dVar;
    }

    public static void J(e eVar, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2) && com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        eVar.e.setBackgroundColor(Color.parseColor(str2));
        eVar.b.setTextColor(Color.parseColor(str));
        eVar.a.setTextColor(Color.parseColor(str));
        eVar.c.setTextColor(Color.parseColor(str));
        eVar.d.getDrawable().setTint(Color.parseColor(str));
    }

    public final void I(e eVar, String str, View view, boolean z) {
        if (!z) {
            J(eVar, this.f.l(), str);
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.f.j.N;
            J(eVar, hVar.j, hVar.i);
        }
    }

    public final boolean K(e eVar) {
        try {
            FragmentManager supportFragmentManager = this.c.getSupportFragmentManager();
            Fragment fragmentO0 = supportFragmentManager.o0("right_docked_dialog");
            if (fragmentO0 == null || !fragmentO0.isAdded()) {
                com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0 i0Var = new com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0();
                JSONObject jSONObject = this.b.getJSONObject(eVar.getAdapterPosition());
                boolean z = i0Var.j != null;
                i0Var.j = jSONObject;
                if (z) {
                    i0Var.C2();
                }
                i0Var.i = this.d;
                i0Var.show(supportFragmentManager, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                i0Var.getLifecycle().a(new b(i0Var));
                i0Var.l = new c();
            }
            return true;
        } catch (Exception e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e2, new StringBuilder("Error in navigating to subgroups : "), 6, "OneTrust");
            return false;
        }
    }

    public final /* synthetic */ boolean L(e eVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26 && eVar.getAdapterPosition() == getItemCount() - 1) {
            ((RecyclerView.f0) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.a.a(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && !com.onetrust.otpublishers.headless.accessibility.d.m(this.c) && K(eVar)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        this.a.a();
        return false;
    }

    public final void M(final e eVar) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.c)) {
            ((RecyclerView.f0) eVar).itemView.setNextFocusRightId(nh0.d.J5);
            ((RecyclerView.f0) eVar).itemView.setNextFocusLeftId(nh0.d.v4);
            if (eVar.getAdapterPosition() == getItemCount() - 1) {
                View view = ((RecyclerView.f0) eVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.f0) eVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            } else {
                ((RecyclerView.f0) eVar).itemView.setNextFocusDownId(-1);
            }
        }
        ((RecyclerView.f0) eVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.k
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                return this.a.L(eVar, view3, i, keyEvent);
            }
        });
        ((RecyclerView.f0) eVar).itemView.setAccessibilityDelegate(new a(eVar));
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final e eVar, int i) {
        try {
            String strOptString = this.b.getJSONObject(eVar.getAdapterPosition()).optString("Type");
            if (this.b.getJSONObject(eVar.getAdapterPosition()).optString("Status").contains("always") || com.onetrust.otpublishers.headless.Internal.d.B(strOptString) || com.onetrust.otpublishers.headless.Internal.d.z(strOptString)) {
                eVar.c.setVisibility(0);
                TextView textView = eVar.c;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                String str = cVarH.j.J.e;
                if (str == null) {
                    str = cVarH.b;
                }
                textView.setText(str);
                eVar.a.setVisibility(8);
            } else {
                eVar.c.setVisibility(8);
                eVar.a.setVisibility(0);
            }
            JSONObject jSONObject = this.b.getJSONObject(eVar.getAdapterPosition());
            com.onetrust.otpublishers.headless.UI.Helper.m.z(this.c, eVar.b, !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("GroupNameOTT")) ? jSONObject.optString("GroupNameOTT") : jSONObject.optString("GroupName"));
            eVar.d.setVisibility(0);
            eVar.a.setText(this.d.getPurposeConsentLocal(this.b.getJSONObject(i).optString("CustomGroupId", "")) == 1 ? this.e.b : this.e.c);
            final String strL = com.onetrust.otpublishers.headless.UI.Helper.j.l(this.f.a());
            J(eVar, this.f.l(), strL);
            ((RecyclerView.f0) eVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.j
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.I(eVar, strL, view, z);
                }
            });
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("Error while rendering subgroup "), 6, "OneTrust");
        }
        M(eVar);
    }

    public final int getItemCount() {
        JSONArray jSONArray = this.b;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new e(LayoutInflater.from(this.c).inflate(nh0.e.t, viewGroup, false));
    }
}
