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
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVPCSubGroupAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVPCSubGroupAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVPCSubGroupAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public final class k extends RecyclerView.h<c> {
    public static final /* synthetic */ int g = 0;

    @NotNull
    public final JSONArray a;

    @NotNull
    public final Context b;

    @NotNull
    public final OTPublishersHeadlessSDK c;

    @NotNull
    public final Fragment d;

    @NotNull
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a e;

    @NotNull
    public final String f;

    public interface a {
        void a();

        void a(int i);

        void a(int i, boolean z, boolean z2);
    }

    public static final class b {
        public static final void a(c cVar, String str, String str2) {
            int i = k.g;
            cVar.e.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
            cVar.b.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
            cVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
            cVar.c.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
            cVar.d.getDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
        }
    }

    public static final class c extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final TextView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final ImageView d;

        @NotNull
        public final LinearLayout e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.b = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.always_active_textview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.c = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.group_status_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.a = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.group_show_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(mi0.d.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (LinearLayout) viewFindViewById5;
        }

        @NotNull
        public final TextView c() {
            return this.c;
        }

        @NotNull
        public final TextView d() {
            return this.b;
        }

        @NotNull
        public final ImageView e() {
            return this.d;
        }

        @NotNull
        public final TextView f() {
            return this.a;
        }
    }

    public static final class d {
        public d() {
        }
    }

    public static final class e implements androidx.lifecycle.b0 {
        public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p b;

        public e(com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p pVar) {
            this.b = pVar;
        }

        public final void onStateChanged(@NotNull androidx.lifecycle.e0 e0Var, @NotNull androidx.lifecycle.u.a aVar) {
            Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(aVar, "activityEvent");
            k kVar = k.this;
            com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p pVar = this.b;
            kVar.getClass();
            if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
                pVar.K0();
                pVar.getLifecycle().d(this);
            }
        }
    }

    public static final class f extends View.AccessibilityDelegate {
        public final /* synthetic */ c b;

        public f(c cVar) {
            this.b = cVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            k.this.c0(this.b);
            return true;
        }
    }

    public k(JSONArray jSONArray, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2) {
        Intrinsics.checkNotNullParameter(jSONArray, "subGroups");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(aVar, "actionListener");
        Intrinsics.checkNotNullParameter(aVar2, "pcData");
        Intrinsics.checkNotNullParameter("OTPCSubGroupTVAdapter", "LOG_TAG");
        this.a = jSONArray;
        this.b = context;
        this.c = oTPublishersHeadlessSDK;
        this.d = (Fragment) aVar;
        this.e = aVar2;
        this.f = "OTPCSubGroupTVAdapter";
    }

    public static final void b0(c cVar, k kVar, String str, String str2, View view, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "$holder");
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Intrinsics.checkNotNullParameter(str2, "$bgColor");
        if (!z) {
            if (str == null) {
                str = "#E8E8E8";
            }
            b.a(cVar, str, str2);
        } else {
            String str3 = kVar.e.k.N.j;
            Intrinsics.checkNotNull(str3);
            String str4 = kVar.e.k.N.i;
            Intrinsics.checkNotNull(str4);
            b.a(cVar, str3, str4);
        }
    }

    public static final boolean d0(c cVar, k kVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(cVar, "$holder");
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26 && cVar.getAdapterPosition() == kVar.a.length() - 1) {
            ((RecyclerView.g0) cVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            kVar.d.a(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && kVar.c0(cVar)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        kVar.d.a();
        return false;
    }

    public final boolean c0(c cVar) {
        try {
            androidx.fragment.app.r rVar = this.b;
            Intrinsics.checkNotNull(rVar, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentP0 = supportFragmentManager.p0("right_docked_dialog");
            if (fragmentP0 != null && fragmentP0.isAdded()) {
                return true;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p pVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p();
            pVar.m0(this.e);
            pVar.L0();
            JSONObject jSONObject = this.a.getJSONObject(cVar.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            pVar.v0(jSONObject);
            pVar.k0(this.c);
            pVar.show(supportFragmentManager, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            pVar.getLifecycle().a(new e(pVar));
            pVar.o0(new d());
            return true;
        } catch (Exception e2) {
            OTLogger.g(this.f, "Error in navigating to subgroups : " + e2.getMessage());
            return false;
        }
    }

    public final void e0(final c cVar) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.b)) {
            ((RecyclerView.g0) cVar).itemView.setNextFocusRightId(mi0.d.tv_btn_confirm);
            ((RecyclerView.g0) cVar).itemView.setNextFocusLeftId(mi0.d.pc_focus_redirector);
            if (cVar.getAdapterPosition() == this.a.length() - 1) {
                View view = ((RecyclerView.g0) cVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.g0) cVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            } else {
                ((RecyclerView.g0) cVar).itemView.setNextFocusDownId(-1);
            }
        }
        ((RecyclerView.g0) cVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                return k.d0(cVar, this, view3, i, keyEvent);
            }
        });
        ((RecyclerView.g0) cVar).itemView.setAccessibilityDelegate(new f(cVar));
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull final c cVar, int i) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB;
        String strG;
        Intrinsics.checkNotNullParameter(cVar, "holder");
        try {
            String strOptString = this.a.getJSONObject(cVar.getAdapterPosition()).optString("type");
            String str = null;
            if (this.a.getJSONObject(cVar.getAdapterPosition()).optInt("consentToggleStatus") == 2 || com.onetrust.otpublishers.headless.Internal.d.B(strOptString) || com.onetrust.otpublishers.headless.Internal.d.z(strOptString)) {
                cVar.c().setVisibility(0);
                TextView textViewC = cVar.c();
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA = this.e.a();
                textViewC.setText((yVarA == null || (cVarB = yVarA.b()) == null) ? null : cVarB.c());
                cVar.f().setVisibility(8);
            } else {
                cVar.c().setVisibility(8);
                cVar.f().setVisibility(0);
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(this.b, cVar.d(), this.a.getJSONObject(cVar.getAdapterPosition()).optString("groupName"));
            cVar.e().setVisibility(0);
            if (this.c.getPurposeConsentLocal(this.a.getJSONObject(i).optString("groupId", "")) == 1) {
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA2 = this.e.a();
                strG = yVarA2 != null ? yVarA2.a() : null;
                Intrinsics.checkNotNull(strG);
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA3 = this.e.a();
                strG = yVarA3 != null ? yVarA3.g() : null;
                Intrinsics.checkNotNull(strG);
            }
            cVar.f().setText(strG);
            String strQ = this.e.b().q();
            if (strQ != null && strQ.length() != 0) {
                str = strQ;
            }
            if (str == null) {
                str = "#FFFFFF";
            }
            final String strL = com.onetrust.otpublishers.headless.UI.Helper.j.l(str);
            Intrinsics.checkNotNullExpressionValue(strL, "getLighterColor(...)");
            String strE = this.e.b().d().e();
            String str2 = "#E8E8E8";
            final String strE2 = (strE == null || strE.length() == 0) ? "#E8E8E8" : this.e.b().d().e();
            if (strE2 != null) {
                str2 = strE2;
            }
            b.a(cVar, str2, strL);
            ((RecyclerView.g0) cVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    k.b0(cVar, this, strE2, strL, view, z);
                }
            });
        } catch (JSONException e2) {
            OTLogger.g(this.f, "Error while rendering subgroup " + e2.getMessage());
        }
        e0(cVar);
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.b).inflate(mi0.e.ot_pc_groupitem_tv, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new c(viewInflate);
    }
}
