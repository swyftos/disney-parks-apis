package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.k2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends RecyclerView.h<a> {

    @NotNull
    public final androidx.fragment.app.r a;

    @NotNull
    public final JSONArray b;

    @NotNull
    public final k2 c;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z d;
    public int e;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (LinearLayout) viewFindViewById2;
        }

        @NotNull
        public final TextView c() {
            return this.a;
        }

        @NotNull
        public final LinearLayout d() {
            return this.b;
        }
    }

    public h(@NotNull androidx.fragment.app.r rVar, @NotNull JSONArray jSONArray, @NotNull k2 k2Var, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        Intrinsics.checkNotNullParameter(rVar, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "groupMap");
        Intrinsics.checkNotNullParameter(k2Var, "mListener");
        Intrinsics.checkNotNullParameter(zVar, "otPCUIProperty");
        this.a = rVar;
        this.b = jSONArray;
        this.c = k2Var;
        this.d = zVar;
    }

    public static final void e0(a aVar, h hVar, int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        if (((RecyclerView.g0) aVar).itemView.isAttachedToWindow()) {
            hVar.d0(aVar, ((RecyclerView.g0) aVar).itemView.getParent(), i, jSONObject);
        }
    }

    public static final void f0(a aVar, h hVar, JSONObject jSONObject, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        Intrinsics.checkNotNullParameter(sVar, "$menuProperty");
        if (z) {
            hVar.c0(aVar, aVar.getAdapterPosition(), jSONObject);
            aVar.b.setBackgroundColor(Color.parseColor(sVar.c));
            aVar.a.setTextColor(Color.parseColor(sVar.d));
        } else {
            hVar.getClass();
            aVar.b.setBackgroundColor(Color.parseColor(sVar.a));
            aVar.a.setTextColor(Color.parseColor(sVar.b));
        }
    }

    public static final void g0(h hVar, JSONObject jSONObject, int i) {
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        hVar.c.s0(jSONObject, i);
    }

    public static final boolean h0(h hVar, a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar, View view, int i, KeyEvent keyEvent) {
        h hVar2;
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(sVar, "$menuProperty");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            hVar.getClass();
            int adapterPosition = aVar.getAdapterPosition();
            hVar.e = adapterPosition;
            hVar.c.a(adapterPosition);
            aVar.b.setBackgroundColor(Color.parseColor(sVar.e));
            aVar.a.setTextColor(Color.parseColor(sVar.f));
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24 && (hVar2 = hVar.c.r) != null) {
            hVar2.notifyDataSetChanged();
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 23) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t tVar = hVar.c.c;
            if (tVar != null) {
                tVar.a(23);
            }
            return true;
        }
        if (aVar.getAdapterPosition() != hVar.b.length() - 1 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.g0) aVar).itemView.requestFocus();
        return true;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void b0(@NotNull final a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        try {
            final com.onetrust.otpublishers.headless.UI.UIProperty.s sVarF = this.d.F();
            Intrinsics.checkNotNullExpressionValue(sVarF, "getMenuProperty(...)");
            int adapterPosition = aVar.getAdapterPosition();
            ((RecyclerView.g0) aVar).itemView.setFocusable(true);
            final JSONObject jSONObject = this.b.getJSONObject(adapterPosition);
            aVar.c().setTextColor(Color.parseColor(sVarF.b()));
            aVar.d().setBackgroundColor(Color.parseColor(sVarF.a()));
            com.onetrust.otpublishers.headless.UI.Helper.m.z(aVar.d().getContext(), aVar.c(), jSONObject.getString("groupName"));
            ((RecyclerView.g0) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    h.f0(aVar, this, jSONObject, sVarF, view, z);
                }
            });
            ((RecyclerView.g0) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.e
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return h.h0(this.a, aVar, sVarF, view, i, keyEvent);
                }
            });
            i0(aVar);
        } catch (StringIndexOutOfBoundsException e) {
            OTLogger.g("OneTrust", "TV PC: error in rendering groups due to corrupted data,  " + e);
        } catch (JSONException e2) {
            OTLogger.g("OneTrust", "TV PC: error in rendering groups " + e2.getMessage());
        }
    }

    public final void c0(final a aVar, final int i, final JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.accessibility.d.a(this.a) == null) {
            this.c.s0(jSONObject, i);
        } else if (i != -1) {
            ((RecyclerView.g0) aVar).itemView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f
                @Override // java.lang.Runnable
                public final void run() {
                    h.e0(aVar, this, i, jSONObject);
                }
            });
        }
    }

    public final void d0(a aVar, ViewParent viewParent, final int i, final JSONObject jSONObject) {
        if (!(viewParent instanceof RecyclerView)) {
            this.c.s0(jSONObject, i);
        } else {
            ((RecyclerView) viewParent).smoothScrollToPosition(i);
            ((RecyclerView.g0) aVar).itemView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.g0(this.a, jSONObject, i);
                }
            }, 50L);
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void i0(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusRightId(mi0.d.accessibility_focus_bridge_right);
        }
        if (aVar.getAdapterPosition() == 0) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusUpId(mi0.d.ot_pc_tv_back);
        }
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        b0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.g0 g0Var) {
        a aVar = (a) g0Var;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.e) {
            ((RecyclerView.g0) aVar).itemView.requestFocus();
        }
    }
}
