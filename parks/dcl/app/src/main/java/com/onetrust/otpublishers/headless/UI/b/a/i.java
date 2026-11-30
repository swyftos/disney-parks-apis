package com.onetrust.otpublishers.headless.UI.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.b.c.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class i extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public JSONObject a;
    public final com.onetrust.otpublishers.headless.UI.b.b.d b = com.onetrust.otpublishers.headless.UI.b.b.d.b();
    public c c;

    public static class a extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public TextView c;
        public TextView d;
        public TextView e;
        public TextView f;
        public TextView g;
        public TextView h;
        public TextView i;
        public RecyclerView j;
        public LinearLayout k;
        public LinearLayout l;
        public LinearLayout m;
        public LinearLayout n;
        public LinearLayout o;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.disclosure_id_label);
            this.b = (TextView) view.findViewById(R$id.disclosure_type_label);
            this.c = (TextView) view.findViewById(R$id.disclosure_ls_label);
            this.d = (TextView) view.findViewById(R$id.disclosure_domain_label);
            this.e = (TextView) view.findViewById(R$id.disclosure_purpose_label);
            this.f = (TextView) view.findViewById(R$id.disclosure_id_val);
            this.g = (TextView) view.findViewById(R$id.disclosure_type_val);
            this.h = (TextView) view.findViewById(R$id.disclosure_ls_val);
            this.i = (TextView) view.findViewById(R$id.disclosure_domain_val);
            this.j = (RecyclerView) view.findViewById(R$id.disclosure_purpose_listview);
            this.k = (LinearLayout) view.findViewById(R$id.disclosure_id_lyt);
            this.l = (LinearLayout) view.findViewById(R$id.disclosure_type_lyt);
            this.m = (LinearLayout) view.findViewById(R$id.disclosure_ls_lyt);
            this.n = (LinearLayout) view.findViewById(R$id.disclosure_domain_lyt);
            this.o = (LinearLayout) view.findViewById(R$id.disclosure_purpose_lyt);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public TextView c;
        public TextView d;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.domain_label);
            this.b = (TextView) view.findViewById(R$id.domain_value);
            this.c = (TextView) view.findViewById(R$id.used_label);
            this.d = (TextView) view.findViewById(R$id.used_val);
        }
    }

    public interface c {
    }

    public static class d extends RecyclerView.ViewHolder {
        public TextView a;

        public d(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.tv_vd_purpose_item);
        }
    }

    public static class e extends RecyclerView.ViewHolder {
        public TextView a;

        public e(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.tv_vd_purpose_title);
        }
    }

    public i(JSONObject jSONObject, c cVar) {
        this.a = jSONObject;
        this.c = cVar;
    }

    public static void a(TextView textView, String str, TextView textView2, String str2, LinearLayout linearLayout) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            linearLayout.setVisibility(8);
        } else {
            textView.setText(str);
            textView2.setText(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(a aVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) != 24) {
            return false;
        }
        ((l) this.c).b();
        aVar.itemView.setFocusable(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(b bVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) != 24) {
            return false;
        }
        ((l) this.c).b();
        bVar.itemView.setFocusable(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(d dVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) != 24) {
            return false;
        }
        ((l) this.c).b();
        dVar.itemView.setFocusable(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(e eVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) != 24) {
            return false;
        }
        ((l) this.c).b();
        eVar.itemView.setFocusable(false);
        return true;
    }

    public final void a(final b bVar, int i) {
        JSONArray jSONArrayNames = this.a.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jSONArrayNames.optString(i));
            com.onetrust.otpublishers.headless.UI.b.b.e eVarA = com.onetrust.otpublishers.headless.UI.b.b.e.a();
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                if (!jSONObject.has("domain") || com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("domain"))) {
                    bVar.a.setVisibility(8);
                    bVar.b.setVisibility(8);
                } else {
                    a(bVar.a, eVarA.u);
                    a(bVar.b, jSONObject.optString("domain"));
                }
                if (!jSONObject.has("use") || com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.optString("use"))) {
                    bVar.c.setVisibility(8);
                    bVar.d.setVisibility(8);
                } else {
                    a(bVar.c, eVarA.x);
                    a(bVar.d, jSONObject.optString("use"));
                }
            }
            bVar.itemView.setFocusable(true);
            bVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.i$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return this.f$0.a(bVar, view, i2, keyEvent);
                }
            });
        } catch (Exception e2) {
            OTLogger.a(6, "OneTrust", "Error on populating disclosures, err : " + e2.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        try {
            JSONArray jSONArrayNames = this.a.names();
            if (jSONArrayNames != null) {
                return this.a.getInt(jSONArrayNames.get(i).toString());
            }
            return 0;
        } catch (Exception e2) {
            OTLogger.a(6, "OneTrust", "error while getting view type " + e2.getMessage());
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == 1) {
            a((e) viewHolder, i);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                a((a) viewHolder, i);
                return;
            } else if (itemViewType == 4) {
                a((b) viewHolder, i);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        a((d) viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_purpose_title_item, viewGroup, false));
        }
        if (i == 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_purpose_item, viewGroup, false));
        }
        if (i == 3) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_disclosure_item, viewGroup, false));
        }
        if (i == 4) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_domains_used_item, viewGroup, false));
        }
        if (i == 5) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_standard_retention_item, viewGroup, false));
        }
        throw new RuntimeException("Invalid view type found");
    }

    public final void a(final e eVar, int i) {
        JSONArray jSONArrayNames = this.a.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.a.setText(jSONArrayNames.optString(i));
        eVar.a.setTextColor(Color.parseColor(this.b.b));
        eVar.itemView.setFocusable(true);
        eVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.i$$ExternalSyntheticLambda3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.f$0.a(eVar, view, i2, keyEvent);
            }
        });
    }

    public final void a(final a aVar, int i) {
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        JSONArray jSONArrayNames = this.a.names();
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString = jSONArrayNames.optString(i);
        com.onetrust.otpublishers.headless.UI.b.b.e eVarA = com.onetrust.otpublishers.headless.UI.b.b.e.a();
        String str = this.b.b;
        aVar.itemView.setFocusable(true);
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            long jOptLong = jSONObject.optLong("maxAgeSeconds");
            Context context = aVar.j.getContext();
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                fVar = null;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            String string = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                aVar.o.setVisibility(8);
            } else {
                JSONObject jSONObject2 = new JSONObject(string);
                JSONObject jSONObject3 = jSONObject2.has("purposes") ? jSONObject2.getJSONObject("purposes") : null;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        jSONArray.put(jSONObject3.getJSONObject(jSONArrayOptJSONArray.get(i2).toString()));
                    }
                    h hVar = new h(jSONArray, str);
                    aVar.e.setText(eVarA.v);
                    aVar.e.setTextColor(Color.parseColor(str));
                    RecyclerView recyclerView = aVar.j;
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    aVar.j.setAdapter(hVar);
                }
            }
            a(aVar.a, eVarA.r, aVar.f, (jSONObject.has("identifier") || jSONObject.has("name")) ? jSONObject.optString("identifier").isEmpty() ? jSONObject.optString("name") : jSONObject.optString("identifier") : "", aVar.k);
            a(aVar.b, eVarA.s, aVar.g, jSONObject.optString("type"), aVar.l);
            a(aVar.d, eVarA.u, aVar.i, jSONObject.optString("domain"), aVar.n);
            a(aVar.c, eVarA.t, aVar.h, new com.onetrust.otpublishers.headless.UI.Helper.f().a(jOptLong, this.b.a(aVar.itemView.getContext())), aVar.m);
            aVar.e.setTextColor(Color.parseColor(str));
            aVar.a.setTextColor(Color.parseColor(str));
            aVar.d.setTextColor(Color.parseColor(str));
            aVar.c.setTextColor(Color.parseColor(str));
            aVar.b.setTextColor(Color.parseColor(str));
            aVar.f.setTextColor(Color.parseColor(str));
            aVar.i.setTextColor(Color.parseColor(str));
            aVar.h.setTextColor(Color.parseColor(str));
            aVar.g.setTextColor(Color.parseColor(str));
            aVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.i$$ExternalSyntheticLambda2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return this.f$0.a(aVar, view, i3, keyEvent);
                }
            });
        } catch (JSONException e2) {
            OTLogger.a(6, "OneTrust", "exception thrown while populating disclosure items, err : " + e2.toString());
        }
    }

    public final void a(final d dVar, int i) {
        JSONArray jSONArrayNames = this.a.names();
        if (jSONArrayNames == null) {
            return;
        }
        dVar.a.setText(jSONArrayNames.optString(i));
        dVar.a.setTextColor(Color.parseColor(this.b.b));
        com.onetrust.otpublishers.headless.UI.Helper.d.a(dVar.a, this.b.b);
        dVar.itemView.setFocusable(true);
        dVar.itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.i$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.f$0.a(dVar, view, i2, keyEvent);
            }
        });
    }

    public final void a(TextView textView, String str) {
        String str2 = this.b.b;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(str2));
    }
}
