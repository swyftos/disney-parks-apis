package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.J;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends RecyclerView.Adapter<a> {
    public final FragmentActivity a;
    public final J b;
    public final JSONArray c;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c d = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
    public int e;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_grp_name);
            this.b = (LinearLayout) view.findViewById(R.id.tv_grp_layout);
        }
    }

    public c(FragmentActivity fragmentActivity, JSONArray jSONArray, J j) {
        this.c = jSONArray;
        this.b = j;
        this.a = fragmentActivity;
    }

    public final void a(final a aVar) {
        try {
            final n nVar = this.d.j.Q;
            int adapterPosition = aVar.getAdapterPosition();
            ((RecyclerView.ViewHolder) aVar).itemView.setFocusable(true);
            final JSONObject jSONObject = this.c.getJSONObject(adapterPosition);
            aVar.a.setTextColor(Color.parseColor(this.d.j.Q.b));
            aVar.b.setBackgroundColor(Color.parseColor(nVar.a));
            com.onetrust.otpublishers.headless.UI.Helper.n.b(aVar.b.getContext(), aVar.a, com.onetrust.otpublishers.headless.UI.Helper.i.a(jSONObject));
            ((RecyclerView.ViewHolder) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.c$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.a(aVar, jSONObject, nVar, view, z);
                }
            });
            ((RecyclerView.ViewHolder) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.c$$ExternalSyntheticLambda2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return this.f$0.a(aVar, nVar, view, i, keyEvent);
                }
            });
            b(aVar);
        } catch (StringIndexOutOfBoundsException e) {
            OTLogger.a("OneTrust", 6, "TV PC: error in rendering groups due to corrupted data,  " + e);
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("TV PC: error in rendering groups "), 6, "OneTrust");
        }
    }

    public final void b(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusRightId(R.id.accessibility_focus_bridge_right);
        }
        if (aVar.getAdapterPosition() == 0) {
            ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusUpId(R.id.ot_pc_tv_back);
        }
    }

    public final int getItemCount() {
        return this.c.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false));
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a aVar = (a) viewHolder;
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.e) {
            ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        }
    }

    public final void b(final a aVar, final int i, final JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) this.a) != null) {
            if (i != -1) {
                ((RecyclerView.ViewHolder) aVar).itemView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.c$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(aVar, i, jSONObject);
                    }
                });
                return;
            }
            return;
        }
        J j = this.b;
        j.a(jSONObject);
        if (i != -1) {
            c cVar = j.s;
            if (i != cVar.e) {
                cVar.e = i;
                j.w = i;
            }
        }
    }

    public final void a(a aVar, JSONObject jSONObject, n nVar, View view, boolean z) {
        if (z) {
            b(aVar, aVar.getAdapterPosition(), jSONObject);
            aVar.b.setBackgroundColor(Color.parseColor(nVar.c));
            aVar.a.setTextColor(Color.parseColor(nVar.d));
        } else {
            aVar.b.setBackgroundColor(Color.parseColor(nVar.a));
            aVar.a.setTextColor(Color.parseColor(nVar.b));
        }
    }

    public final boolean a(a aVar, n nVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            int adapterPosition = aVar.getAdapterPosition();
            this.e = adapterPosition;
            this.b.a(adapterPosition);
            aVar.b.setBackgroundColor(Color.parseColor(nVar.e));
            aVar.a.setTextColor(Color.parseColor(nVar.f));
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.b.s.notifyDataSetChanged();
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 23) {
            this.b.c.a(23);
            return true;
        }
        if (aVar.getAdapterPosition() != this.c.length() - 1 || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        return true;
    }

    public final /* synthetic */ void a(a aVar, int i, JSONObject jSONObject) {
        if (((RecyclerView.ViewHolder) aVar).itemView.isAttachedToWindow()) {
            a(aVar, ((RecyclerView.ViewHolder) aVar).itemView.getParent(), i, jSONObject);
        }
    }

    public final void a(a aVar, ViewParent viewParent, final int i, final JSONObject jSONObject) {
        if (viewParent instanceof RecyclerView) {
            ((RecyclerView) viewParent).smoothScrollToPosition(i);
            ((RecyclerView.ViewHolder) aVar).itemView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.c$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(jSONObject, i);
                }
            }, 50L);
            return;
        }
        J j = this.b;
        j.a(jSONObject);
        if (i != -1) {
            c cVar = j.s;
            if (i != cVar.e) {
                cVar.e = i;
                j.w = i;
            }
        }
    }

    public final void a(JSONObject jSONObject, int i) {
        J j = this.b;
        j.a(jSONObject);
        if (i != -1) {
            c cVar = j.s;
            if (i != cVar.e) {
                cVar.e = i;
                j.w = i;
            }
        }
    }
}
