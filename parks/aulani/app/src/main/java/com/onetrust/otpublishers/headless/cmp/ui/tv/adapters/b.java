package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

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
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.ViewOnKeyListenerC0224h;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b extends RecyclerView.Adapter<a> {
    public final FragmentActivity a;
    public final JSONArray b;
    public final ViewOnKeyListenerC0224h c;
    public final u d;
    public final boolean e;
    public int f;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (LinearLayout) viewFindViewById2;
        }

        public final TextView a() {
            return this.a;
        }

        public final LinearLayout b() {
            return this.b;
        }
    }

    public b(FragmentActivity fragmentActivity, JSONArray jSONArray, ViewOnKeyListenerC0224h viewOnKeyListenerC0224h, u uVar, boolean z) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "groupMap");
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0224h, "mListener");
        Intrinsics.checkNotNullParameter(uVar, "otPCUIProperty");
        this.a = fragmentActivity;
        this.b = jSONArray;
        this.c = viewOnKeyListenerC0224h;
        this.d = uVar;
        this.e = z;
    }

    public final void a(int i) {
        this.f = i;
    }

    public final void b(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            View view = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, R.id.accessibility_focus_bridge_right);
        }
        if (aVar.getAdapterPosition() == 0) {
            if (this.e) {
                ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusUpId(R.id.ot_pc_tv_back);
            } else {
                ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusUpId(R.id.ot_tv_pc_navigation_layer_title);
            }
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.f) {
            ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        }
    }

    public final void a(final a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        try {
            final n nVarS = this.d.s();
            Intrinsics.checkNotNullExpressionValue(nVarS, "getMenuProperty(...)");
            int adapterPosition = aVar.getAdapterPosition();
            ((RecyclerView.ViewHolder) aVar).itemView.setFocusable(true);
            final JSONObject jSONObject = this.b.getJSONObject(adapterPosition);
            aVar.a().setTextColor(Color.parseColor(nVarS.b()));
            aVar.b().setBackgroundColor(Color.parseColor(nVarS.a()));
            aVar.a().setText("");
            String strOptString = jSONObject.optString("groupName", "");
            com.onetrust.otpublishers.headless.UI.Helper.n.b(aVar.b().getContext(), aVar.a(), strOptString);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() == 0) {
                ((RecyclerView.ViewHolder) aVar).itemView.setContentDescription("\u200b");
            } else {
                ((RecyclerView.ViewHolder) aVar).itemView.setContentDescription(null);
            }
            if (I.b(aVar.b().getContext())) {
                aVar.a().setTextAlignment(5);
            }
            ((RecyclerView.ViewHolder) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b$$ExternalSyntheticLambda2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    b.a(aVar, this, jSONObject, nVarS, view, z);
                }
            });
            ((RecyclerView.ViewHolder) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b$$ExternalSyntheticLambda3
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return b.a(this.f$0, aVar, nVarS, view, i, keyEvent);
                }
            });
            b(aVar);
        } catch (StringIndexOutOfBoundsException e) {
            OTLogger.c("OneTrust", "TV PC: error in rendering groups due to corrupted data,  " + e);
        } catch (JSONException e2) {
            OTLogger.c("OneTrust", "TV PC: error in rendering groups " + e2.getMessage());
        }
    }

    public static final void a(a aVar, b bVar, JSONObject jSONObject, n nVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Intrinsics.checkNotNullParameter(nVar, "$menuProperty");
        if (z) {
            bVar.a(aVar, aVar.getAdapterPosition(), jSONObject);
            aVar.b.setBackgroundColor(Color.parseColor(nVar.c));
            aVar.a.setTextColor(Color.parseColor(nVar.d));
        } else {
            bVar.getClass();
            aVar.b.setBackgroundColor(Color.parseColor(nVar.a));
            aVar.a.setTextColor(Color.parseColor(nVar.b));
        }
    }

    public static final boolean a(b bVar, a aVar, n nVar, View view, int i, KeyEvent keyEvent) {
        b bVar2;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(nVar, "$menuProperty");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            bVar.getClass();
            int adapterPosition = aVar.getAdapterPosition();
            bVar.f = adapterPosition;
            bVar.c.a(adapterPosition);
            aVar.b.setBackgroundColor(Color.parseColor(nVar.e));
            aVar.a.setTextColor(Color.parseColor(nVar.f));
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24 && (bVar2 = bVar.c.s) != null) {
            bVar2.notifyDataSetChanged();
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 23) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I i2 = bVar.c.c;
            if (i2 != null) {
                i2.a(23);
            }
            return true;
        }
        if (aVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 25 && !bVar.e) {
            ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
            return true;
        }
        if (aVar.getAdapterPosition() != bVar.b.length() - 1 || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        return true;
    }

    public final void a(final a aVar, final int i, final JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) this.a) == null) {
            this.c.a(jSONObject, i);
        } else if (i != -1) {
            ((RecyclerView.ViewHolder) aVar).itemView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(aVar, this, i, jSONObject);
                }
            });
        }
    }

    public static final void a(a aVar, b bVar, int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        if (((RecyclerView.ViewHolder) aVar).itemView.isAttachedToWindow()) {
            bVar.a(aVar, ((RecyclerView.ViewHolder) aVar).itemView.getParent(), i, jSONObject);
        }
    }

    public final void a(a aVar, ViewParent viewParent, final int i, final JSONObject jSONObject) {
        if (viewParent instanceof RecyclerView) {
            ((RecyclerView) viewParent).smoothScrollToPosition(i);
            ((RecyclerView.ViewHolder) aVar).itemView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(this.f$0, jSONObject, i);
                }
            }, 50L);
        } else {
            this.c.a(jSONObject, i);
        }
    }

    public static final void a(b bVar, JSONObject jSONObject, int i) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        bVar.c.a(jSONObject, i);
    }
}
