package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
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
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVPCSubGroupAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVPCSubGroupAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVPCSubGroupAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
public final class c extends RecyclerView.Adapter<C0074c> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final JSONArray a;
    public final Context b;
    public final OTPublishersHeadlessSDK c;
    public final Fragment d;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.f e;
    public final int f;
    public final boolean g;
    public final String h;

    public interface a {
        void a();

        void a(int i);

        void a(int i, boolean z, boolean z2);
    }

    public static final class b {
        public static final void a(C0074c c0074c, String str, String str2) {
            int i = c.$r8$clinit;
            c0074c.e.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str2));
            c0074c.b.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            c0074c.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            c0074c.c.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            c0074c.d.getDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c$c, reason: collision with other inner class name */
    public static final class C0074c extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final ImageView d;
        public final LinearLayout e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0074c(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.b = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.always_active_textview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.c = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.group_status_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.a = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.group_show_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (LinearLayout) viewFindViewById5;
        }

        public final TextView a() {
            return this.c;
        }

        public final TextView b() {
            return this.b;
        }

        public final ImageView c() {
            return this.d;
        }

        public final TextView d() {
            return this.a;
        }
    }

    public static final class d {
        public d() {
        }
    }

    public static final class e implements LifecycleEventObserver {
        public final /* synthetic */ A b;

        public e(A a) {
            this.b = a;
        }

        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(event, "activityEvent");
            c cVar = c.this;
            A a = this.b;
            cVar.getClass();
            if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
                a.g();
                a.getLifecycle().removeObserver(this);
            }
        }
    }

    public static final class f extends View.AccessibilityDelegate {
        public final /* synthetic */ C0074c b;

        public f(C0074c c0074c) {
            this.b = c0074c;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            c.this.a(this.b);
            return true;
        }
    }

    public static final void a(C0074c c0074c, c cVar, String str, String str2, View view, boolean z) {
        Intrinsics.checkNotNullParameter(c0074c, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(str2, "$bgColor");
        if (!z) {
            if (str == null) {
                str = "#696969";
            }
            b.a(c0074c, str, str2);
        } else {
            String str3 = cVar.e.k.L.j;
            Intrinsics.checkNotNull(str3);
            String str4 = cVar.e.k.L.i;
            Intrinsics.checkNotNull(str4);
            b.a(c0074c, str3, str4);
        }
    }

    public final void b(final C0074c c0074c) {
        if (com.onetrust.otpublishers.headless.accessibility.a.d(this.b)) {
            if (this.g) {
                View view = ((RecyclerView.ViewHolder) c0074c).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, ((RecyclerView.ViewHolder) c0074c).itemView.getId());
            } else {
                View view2 = ((RecyclerView.ViewHolder) c0074c).itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                int i = this.f;
                if (i == -1) {
                    i = R$id.tv_btn_confirm;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, i);
            }
            View view3 = ((RecyclerView.ViewHolder) c0074c).itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view3, R$id.pc_focus_redirector);
            if (c0074c.getAdapterPosition() == this.a.length() - 1) {
                if (this.g) {
                    View view4 = ((RecyclerView.ViewHolder) c0074c).itemView;
                    int i2 = this.f;
                    if (i2 == -1) {
                        i2 = R$id.tv_btn_confirm;
                    }
                    view4.setNextFocusDownId(i2);
                } else {
                    View view5 = ((RecyclerView.ViewHolder) c0074c).itemView;
                    view5.setNextFocusDownId(view5.getId());
                }
                View view6 = ((RecyclerView.ViewHolder) c0074c).itemView;
                view6.setNextFocusForwardId(view6.getId());
            } else {
                ((RecyclerView.ViewHolder) c0074c).itemView.setNextFocusDownId(-1);
            }
        }
        ((RecyclerView.ViewHolder) c0074c).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view7, int i3, KeyEvent keyEvent) {
                return c.a(c0074c, this, view7, i3, keyEvent);
            }
        });
        ((RecyclerView.ViewHolder) c0074c).itemView.setAccessibilityDelegate(new f(c0074c));
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.b).inflate(R$layout.ot_pc_groupitem_tv, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0074c(viewInflate);
    }

    public c(JSONArray jSONArray, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar, int i, boolean z, int i2) {
        i = (i2 & 32) != 0 ? -1 : i;
        Intrinsics.checkNotNullParameter(jSONArray, "subGroups");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(aVar, "actionListener");
        Intrinsics.checkNotNullParameter(fVar, "pcData");
        Intrinsics.checkNotNullParameter("OTPCSubGroupTVAdapter", "LOG_TAG");
        this.a = jSONArray;
        this.b = context;
        this.c = oTPublishersHeadlessSDK;
        this.d = (Fragment) aVar;
        this.e = fVar;
        this.f = i;
        this.g = z;
        this.h = "OTPCSubGroupTVAdapter";
    }

    public final void onBindViewHolder(final C0074c c0074c, int i) {
        C cB;
        String strG;
        Intrinsics.checkNotNullParameter(c0074c, "holder");
        try {
            String strOptString = this.a.getJSONObject(c0074c.getAdapterPosition()).optString(AnalyticsAttribute.TYPE_ATTRIBUTE);
            String str = null;
            if (this.a.getJSONObject(c0074c.getAdapterPosition()).optInt("consentToggleStatus") == 2 || com.onetrust.otpublishers.headless.Internal.d.c(strOptString) || com.onetrust.otpublishers.headless.Internal.d.b(strOptString)) {
                c0074c.a().setVisibility(0);
                TextView textViewA = c0074c.a();
                t tVarA = this.e.a();
                textViewA.setText((tVarA == null || (cB = tVarA.b()) == null) ? null : cB.b());
                c0074c.d().setVisibility(8);
            } else {
                c0074c.a().setVisibility(8);
                c0074c.d().setVisibility(0);
            }
            if (this.a.getJSONObject(c0074c.getAdapterPosition()).optInt("consentToggleStatus") == -1) {
                c0074c.d().setVisibility(8);
                c0074c.a().setVisibility(8);
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(this.b, c0074c.b(), this.a.getJSONObject(c0074c.getAdapterPosition()).optString("groupName"), com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.b));
            c0074c.c().setVisibility(0);
            if (this.c.getPurposeConsentLocal(this.a.getJSONObject(i).optString("groupId", "")) == 1) {
                t tVarA2 = this.e.a();
                strG = tVarA2 != null ? tVarA2.a() : null;
                Intrinsics.checkNotNull(strG);
            } else {
                t tVarA3 = this.e.a();
                strG = tVarA3 != null ? tVarA3.g() : null;
                Intrinsics.checkNotNull(strG);
            }
            c0074c.d().setText(strG);
            String strD = this.e.b().d();
            if (strD != null && strD.length() != 0) {
                str = strD;
            }
            if (str == null) {
                str = "#FFFFFF";
            }
            final String strA = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str);
            Intrinsics.checkNotNullExpressionValue(strA, "getLighterColor(...)");
            String strC = this.e.b().E().c();
            String str2 = "#696969";
            final String strC2 = (strC == null || strC.length() == 0) ? "#696969" : this.e.b().E().c();
            if (strC2 != null) {
                str2 = strC2;
            }
            b.a(c0074c, str2, strA);
            ((RecyclerView.ViewHolder) c0074c).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    c.a(c0074c, this, strC2, strA, view, z);
                }
            });
        } catch (JSONException e2) {
            OTLogger.c(this.h, "Error while rendering subgroup " + e2.getMessage());
        }
        b(c0074c);
    }

    public static final boolean a(C0074c c0074c, c cVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(c0074c, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 26 && c0074c.getAdapterPosition() == cVar.a.length() - 1) {
            if (cVar.g) {
                cVar.d.a(26);
            } else {
                ((RecyclerView.ViewHolder) c0074c).itemView.requestFocus();
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 22) {
            cVar.d.a(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21 && cVar.a(c0074c)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 23) {
            return false;
        }
        cVar.d.a();
        return false;
    }

    public final boolean a(C0074c c0074c) {
        try {
            FragmentActivity fragmentActivity = this.b;
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("right_docked_dialog");
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
                return true;
            }
            A a2 = new A();
            a2.a(this.e);
            a2.h();
            JSONObject jSONObject = this.a.getJSONObject(c0074c.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            a2.a(jSONObject);
            a2.a(this.c);
            a2.b(this.g);
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(a2, supportFragmentManager, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            a2.getLifecycle().addObserver(new e(a2));
            a2.a(new d());
            return true;
        } catch (Exception e2) {
            OTLogger.c(this.h, "Error in navigating to subgroups : " + e2.getMessage());
            return false;
        }
    }
}
