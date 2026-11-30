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
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.I;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d extends RecyclerView.Adapter<e> {
    public final Fragment a;
    public final JSONArray b;
    public final Context c;
    public final OTPublishersHeadlessSDK d;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.b e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();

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
            d.this.a(this.a);
            return true;
        }
    }

    public class b implements LifecycleEventObserver {
        public final /* synthetic */ I a;

        public b(I i) {
            this.a = i;
        }

        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            d dVar = d.this;
            I i = this.a;
            dVar.getClass();
            if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
                i.h();
                i.getLifecycle().removeObserver(this);
            }
        }
    }

    public class c {
        public c() {
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d$d, reason: collision with other inner class name */
    public interface InterfaceC0023d {
        void a();

        void a(int i);

        void a(int i, boolean z, boolean z2);
    }

    public static class e extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final ImageView d;
        public final LinearLayout e;

        public e(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.tv_grp_name);
            this.c = (TextView) view.findViewById(R.id.always_active_textview);
            this.a = (TextView) view.findViewById(R.id.group_status_text);
            this.d = (ImageView) view.findViewById(R.id.group_show_more);
            this.e = (LinearLayout) view.findViewById(R.id.tv_grp_layout);
        }
    }

    public d(JSONArray jSONArray, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, InterfaceC0023d interfaceC0023d) {
        this.c = context;
        this.b = jSONArray;
        this.d = oTPublishersHeadlessSDK;
        this.a = (Fragment) interfaceC0023d;
    }

    public final void a(e eVar, String str, View view, boolean z) {
        if (!z) {
            a(eVar, this.f.c(), str);
        } else {
            C0202c c0202c = this.f.j.N;
            a(eVar, c0202c.j, c0202c.i);
        }
    }

    public final void b(final e eVar) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.c)) {
            ((RecyclerView.ViewHolder) eVar).itemView.setNextFocusRightId(R.id.tv_btn_confirm);
            ((RecyclerView.ViewHolder) eVar).itemView.setNextFocusLeftId(R.id.pc_focus_redirector);
            if (eVar.getAdapterPosition() == getItemCount() - 1) {
                View view = ((RecyclerView.ViewHolder) eVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.ViewHolder) eVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            } else {
                ((RecyclerView.ViewHolder) eVar).itemView.setNextFocusDownId(-1);
            }
        }
        ((RecyclerView.ViewHolder) eVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                return this.f$0.a(eVar, view3, i, keyEvent);
            }
        });
        ((RecyclerView.ViewHolder) eVar).itemView.setAccessibilityDelegate(new a(eVar));
    }

    public final int getItemCount() {
        JSONArray jSONArray = this.b;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new e(LayoutInflater.from(this.c).inflate(R.layout.ot_pc_groupitem_tv, viewGroup, false));
    }

    public final void onBindViewHolder(final e eVar, int i) {
        try {
            String strOptString = this.b.getJSONObject(eVar.getAdapterPosition()).optString("Type");
            if (this.b.getJSONObject(eVar.getAdapterPosition()).optString("Status").contains("always") || com.onetrust.otpublishers.headless.Internal.d.g(strOptString) || com.onetrust.otpublishers.headless.Internal.d.f(strOptString)) {
                eVar.c.setVisibility(0);
                TextView textView = eVar.c;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                String str = cVarB.j.J.e;
                if (str == null) {
                    str = cVarB.b;
                }
                textView.setText(str);
                eVar.a.setVisibility(8);
            } else {
                eVar.c.setVisibility(8);
                eVar.a.setVisibility(0);
            }
            n.b(this.c, eVar.b, com.onetrust.otpublishers.headless.UI.Helper.i.a(this.b.getJSONObject(eVar.getAdapterPosition())));
            eVar.d.setVisibility(0);
            eVar.a.setText(this.d.getPurposeConsentLocal(this.b.getJSONObject(i).optString("CustomGroupId", "")) == 1 ? this.e.b : this.e.c);
            final String strB = com.onetrust.otpublishers.headless.UI.Helper.i.b(this.f.a());
            a(eVar, this.f.c(), strB);
            ((RecyclerView.ViewHolder) eVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.a(eVar, strB, view, z);
                }
            });
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Error while rendering subgroup "), 6, "OneTrust");
        }
        b(eVar);
    }

    public final /* synthetic */ boolean a(e eVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26 && eVar.getAdapterPosition() == getItemCount() - 1) {
            ((RecyclerView.ViewHolder) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.a.a(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && !com.onetrust.otpublishers.headless.accessibility.a.c(this.c) && a(eVar)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        this.a.a();
        return false;
    }

    public final boolean a(e eVar) {
        try {
            FragmentManager supportFragmentManager = this.c.getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("right_docked_dialog");
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                I i = new I();
                JSONObject jSONObject = this.b.getJSONObject(eVar.getAdapterPosition());
                boolean z = i.j != null;
                i.j = jSONObject;
                if (z) {
                    i.e();
                }
                i.i = this.d;
                i.show(supportFragmentManager, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                i.getLifecycle().addObserver(new b(i));
                i.l = new c();
            }
            return true;
        } catch (Exception e2) {
            C0160j.a(e2, new StringBuilder("Error in navigating to subgroups : "), 6, "OneTrust");
            return false;
        }
    }

    public static void a(e eVar, String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str2) && com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        eVar.e.setBackgroundColor(Color.parseColor(str2));
        eVar.b.setTextColor(Color.parseColor(str));
        eVar.a.setTextColor(Color.parseColor(str));
        eVar.c.setTextColor(Color.parseColor(str));
        eVar.d.getDrawable().setTint(Color.parseColor(str));
    }
}
