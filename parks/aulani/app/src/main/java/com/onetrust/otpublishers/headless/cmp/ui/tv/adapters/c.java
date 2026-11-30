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
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends RecyclerView.Adapter<C0036c> {
    public static final /* synthetic */ int h = 0;
    public final JSONArray a;
    public final Context b;
    public final OTPublishersHeadlessSDK c;
    public final Fragment d;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a e;
    public final int f;
    public final String g;

    public interface a {
        void a();

        void a(int i);

        void a(int i, boolean z, boolean z2);
    }

    public static final class b {
        public static final void a(C0036c c0036c, String str, String str2) {
            int i = c.h;
            c0036c.e.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
            c0036c.b.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
            c0036c.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
            c0036c.c.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
            c0036c.d.getDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c$c, reason: collision with other inner class name */
    public static final class C0036c extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final ImageView d;
        public final LinearLayout e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0036c(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.b = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.always_active_textview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.c = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.group_status_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.a = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.group_show_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.tv_grp_layout);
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
        public final /* synthetic */ H b;

        public e(H h) {
            this.b = h;
        }

        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(event, "activityEvent");
            c cVar = c.this;
            H h = this.b;
            cVar.getClass();
            if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
                h.g();
                h.getLifecycle().removeObserver(this);
            }
        }
    }

    public static final class f extends View.AccessibilityDelegate {
        public final /* synthetic */ C0036c b;

        public f(C0036c c0036c) {
            this.b = c0036c;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            c.this.a(this.b);
            return true;
        }
    }

    public static final void a(C0036c c0036c, c cVar, String str, String str2, View view, boolean z) {
        Intrinsics.checkNotNullParameter(c0036c, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(str2, "$bgColor");
        if (!z) {
            if (str == null) {
                str = "#E8E8E8";
            }
            b.a(c0036c, str, str2);
        } else {
            String str3 = cVar.e.k.N.j;
            Intrinsics.checkNotNull(str3);
            String str4 = cVar.e.k.N.i;
            Intrinsics.checkNotNull(str4);
            b.a(c0036c, str3, str4);
        }
    }

    public final void b(final C0036c c0036c) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.b)) {
            View view = ((RecyclerView.ViewHolder) c0036c).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            int i = this.f;
            if (i == -1) {
                i = R.id.tv_btn_confirm;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, i);
            View view2 = ((RecyclerView.ViewHolder) c0036c).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.a(view2, R.id.pc_focus_redirector);
            if (c0036c.getAdapterPosition() == this.a.length() - 1) {
                View view3 = ((RecyclerView.ViewHolder) c0036c).itemView;
                view3.setNextFocusDownId(view3.getId());
                View view4 = ((RecyclerView.ViewHolder) c0036c).itemView;
                view4.setNextFocusForwardId(view4.getId());
            } else {
                ((RecyclerView.ViewHolder) c0036c).itemView.setNextFocusDownId(-1);
            }
        }
        ((RecyclerView.ViewHolder) c0036c).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view5, int i2, KeyEvent keyEvent) {
                return c.a(c0036c, this, view5, i2, keyEvent);
            }
        });
        ((RecyclerView.ViewHolder) c0036c).itemView.setAccessibilityDelegate(new f(c0036c));
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.b).inflate(R.layout.ot_pc_groupitem_tv, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0036c(viewInflate);
    }

    public c(JSONArray jSONArray, Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2, int i, int i2) {
        i = (i2 & 32) != 0 ? -1 : i;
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
        this.f = i;
        this.g = "OTPCSubGroupTVAdapter";
    }

    public final void onBindViewHolder(final C0036c c0036c, int i) {
        C cB;
        String strG;
        Intrinsics.checkNotNullParameter(c0036c, "holder");
        try {
            String strOptString = this.a.getJSONObject(c0036c.getAdapterPosition()).optString("type");
            String str = null;
            if (this.a.getJSONObject(c0036c.getAdapterPosition()).optInt("consentToggleStatus") == 2 || com.onetrust.otpublishers.headless.Internal.d.g(strOptString) || com.onetrust.otpublishers.headless.Internal.d.f(strOptString)) {
                c0036c.a().setVisibility(0);
                TextView textViewA = c0036c.a();
                t tVarA = this.e.a();
                textViewA.setText((tVarA == null || (cB = tVarA.b()) == null) ? null : cB.b());
                c0036c.d().setVisibility(8);
            } else {
                c0036c.a().setVisibility(8);
                c0036c.d().setVisibility(0);
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(this.b, c0036c.b(), this.a.getJSONObject(c0036c.getAdapterPosition()).optString("groupName"), I.b(this.b));
            c0036c.c().setVisibility(0);
            if (this.c.getPurposeConsentLocal(this.a.getJSONObject(i).optString("groupId", "")) == 1) {
                t tVarA2 = this.e.a();
                strG = tVarA2 != null ? tVarA2.a() : null;
                Intrinsics.checkNotNull(strG);
            } else {
                t tVarA3 = this.e.a();
                strG = tVarA3 != null ? tVarA3.g() : null;
                Intrinsics.checkNotNull(strG);
            }
            c0036c.d().setText(strG);
            String strD = this.e.b().d();
            if (strD != null && strD.length() != 0) {
                str = strD;
            }
            if (str == null) {
                str = "#FFFFFF";
            }
            final String strB = com.onetrust.otpublishers.headless.UI.Helper.i.b(str);
            Intrinsics.checkNotNullExpressionValue(strB, "getLighterColor(...)");
            String strC = this.e.b().D().c();
            String str2 = "#E8E8E8";
            final String strC2 = (strC == null || strC.length() == 0) ? "#E8E8E8" : this.e.b().D().c();
            if (strC2 != null) {
                str2 = strC2;
            }
            b.a(c0036c, str2, strB);
            ((RecyclerView.ViewHolder) c0036c).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    c.a(c0036c, this, strC2, strB, view, z);
                }
            });
        } catch (JSONException e2) {
            OTLogger.c(this.g, "Error while rendering subgroup " + e2.getMessage());
        }
        b(c0036c);
    }

    public static final boolean a(C0036c c0036c, c cVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(c0036c, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26 && c0036c.getAdapterPosition() == cVar.a.length() - 1) {
            ((RecyclerView.ViewHolder) c0036c).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            cVar.d.a(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && cVar.a(c0036c)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        cVar.d.a();
        return false;
    }

    public final boolean a(C0036c c0036c) {
        try {
            FragmentActivity fragmentActivity = this.b;
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("right_docked_dialog");
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
                return true;
            }
            H h2 = new H();
            h2.a(this.e);
            h2.h();
            JSONObject jSONObject = this.a.getJSONObject(c0036c.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            h2.a(jSONObject);
            h2.a(this.c);
            h2.show(supportFragmentManager, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            h2.getLifecycle().addObserver(new e(h2));
            h2.a(new d());
            return true;
        } catch (Exception e2) {
            OTLogger.c(this.g, "Error in navigating to subgroups : " + e2.getMessage());
            return false;
        }
    }
}
