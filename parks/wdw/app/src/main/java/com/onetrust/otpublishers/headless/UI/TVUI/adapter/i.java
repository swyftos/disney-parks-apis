package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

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
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.q0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends RecyclerView.h<a> {
    public final androidx.fragment.app.r a;
    public final q0 b;
    public final JSONArray c;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c d = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
    public int e;

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final LinearLayout b;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.tv_grp_name);
            this.b = (LinearLayout) view.findViewById(mi0.d.tv_grp_layout);
        }
    }

    public i(androidx.fragment.app.r rVar, JSONArray jSONArray, q0 q0Var) {
        this.c = jSONArray;
        this.b = q0Var;
        this.a = rVar;
    }

    public final void b0(final a aVar) {
        try {
            final com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.d.j.Q;
            int adapterPosition = aVar.getAdapterPosition();
            ((RecyclerView.g0) aVar).itemView.setFocusable(true);
            final JSONObject jSONObject = this.c.getJSONObject(adapterPosition);
            aVar.a.setTextColor(Color.parseColor(this.d.j.Q.b));
            aVar.b.setBackgroundColor(Color.parseColor(sVar.a));
            com.onetrust.otpublishers.headless.UI.Helper.m.z(aVar.b.getContext(), aVar.a, !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("GroupNameOTT")) ? jSONObject.optString("GroupNameOTT") : jSONObject.optString("GroupName"));
            ((RecyclerView.g0) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.e
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.e0(aVar, jSONObject, sVar, view, z);
                }
            });
            ((RecyclerView.g0) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.f
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return this.a.g0(aVar, sVar, view, i, keyEvent);
                }
            });
            h0(aVar);
        } catch (StringIndexOutOfBoundsException e) {
            OTLogger.a("OneTrust", 6, "TV PC: error in rendering groups due to corrupted data,  " + e);
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("TV PC: error in rendering groups "), 6, "OneTrust");
        }
    }

    public final /* synthetic */ void c0(a aVar, int i, JSONObject jSONObject) {
        if (((RecyclerView.g0) aVar).itemView.isAttachedToWindow()) {
            d0(aVar, ((RecyclerView.g0) aVar).itemView.getParent(), i, jSONObject);
        }
    }

    public final void d0(a aVar, ViewParent viewParent, final int i, final JSONObject jSONObject) {
        if (viewParent instanceof RecyclerView) {
            ((RecyclerView) viewParent).smoothScrollToPosition(i);
            ((RecyclerView.g0) aVar).itemView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f0(jSONObject, i);
                }
            }, 50L);
            return;
        }
        q0 q0Var = this.b;
        q0Var.m0(jSONObject);
        if (i != -1) {
            i iVar = q0Var.s;
            if (i != iVar.e) {
                iVar.e = i;
                q0Var.w = i;
            }
        }
    }

    public final void e0(a aVar, JSONObject jSONObject, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar, View view, boolean z) {
        if (!z) {
            aVar.b.setBackgroundColor(Color.parseColor(sVar.a));
            aVar.a.setTextColor(Color.parseColor(sVar.b));
        } else {
            i0(aVar, aVar.getAdapterPosition(), jSONObject);
            aVar.b.setBackgroundColor(Color.parseColor(sVar.c));
            aVar.a.setTextColor(Color.parseColor(sVar.d));
        }
    }

    public final void f0(JSONObject jSONObject, int i) {
        q0 q0Var = this.b;
        q0Var.m0(jSONObject);
        if (i != -1) {
            i iVar = q0Var.s;
            if (i != iVar.e) {
                iVar.e = i;
                q0Var.w = i;
            }
        }
    }

    public final boolean g0(a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            int adapterPosition = aVar.getAdapterPosition();
            this.e = adapterPosition;
            this.b.a(adapterPosition);
            aVar.b.setBackgroundColor(Color.parseColor(sVar.e));
            aVar.a.setTextColor(Color.parseColor(sVar.f));
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.b.s.notifyDataSetChanged();
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 23) {
            this.b.c.a(23);
            return true;
        }
        if (aVar.getAdapterPosition() != this.c.length() - 1 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.g0) aVar).itemView.requestFocus();
        return true;
    }

    public final int getItemCount() {
        return this.c.length();
    }

    public final void h0(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusRightId(mi0.d.accessibility_focus_bridge_right);
        }
        if (aVar.getAdapterPosition() == 0) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusUpId(mi0.d.ot_pc_tv_back);
        }
    }

    public final void i0(final a aVar, final int i, final JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.accessibility.d.a(this.a) != null) {
            if (i != -1) {
                ((RecyclerView.g0) aVar).itemView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.c0(aVar, i, jSONObject);
                    }
                });
                return;
            }
            return;
        }
        q0 q0Var = this.b;
        q0Var.m0(jSONObject);
        if (i != -1) {
            i iVar = q0Var.s;
            if (i != iVar.e) {
                iVar.e = i;
                q0Var.w = i;
            }
        }
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        b0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_pc_list_item_tv_wcag, viewGroup, false));
    }

    public final void onViewAttachedToWindow(RecyclerView.g0 g0Var) {
        a aVar = (a) g0Var;
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.e) {
            ((RecyclerView.g0) aVar).itemView.requestFocus();
        }
    }
}
