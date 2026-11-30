package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0161k;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.A0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class m extends RecyclerView.Adapter<b> {
    public final FragmentActivity a;
    public final A0 b;
    public final OTPublishersHeadlessSDK c;
    public final OTVendorUtils d;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
    public boolean f;
    public HashMap g;
    public int h;
    public JSONObject i;
    public ArrayList j;
    public ArrayList<String> k;

    public class a implements Comparator<JSONObject> {
        @Override // java.util.Comparator
        public final int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            String lowerCase;
            JSONObject jSONObject3 = jSONObject2;
            String lowerCase2 = "";
            try {
                String string = jSONObject.getString("name");
                Locale locale = Locale.ENGLISH;
                lowerCase = string.toLowerCase(locale);
                try {
                    lowerCase2 = jSONObject3.getString("name").toLowerCase(locale);
                } catch (JSONException e) {
                    e = e;
                    C0161k.a(e, new StringBuilder("error while sorting VL json object lists,err : "), 6, "TVVendorlist");
                }
            } catch (JSONException e2) {
                e = e2;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_grp_name);
            this.b = (LinearLayout) view.findViewById(R.id.tv_grp_layout);
        }
    }

    public m(OTVendorUtils oTVendorUtils, A0 a0, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, HashMap map, FragmentActivity fragmentActivity) {
        this.g = new HashMap();
        this.d = oTVendorUtils;
        this.b = a0;
        this.c = oTPublishersHeadlessSDK;
        this.f = z;
        this.g = map;
        this.a = fragmentActivity;
        oTVendorUtils.refreshList(OTVendorListMode.IAB);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, a(), false);
    }

    public final void a(ArrayList arrayList, JSONObject jSONObject) {
        String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
        if (this.k.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f).*")) {
            arrayList.add(jSONObject);
        }
        if (this.k.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l).*")) {
            arrayList.add(jSONObject);
        }
        if (this.k.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r).*")) {
            arrayList.add(jSONObject);
        }
        if (this.k.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z).*")) {
            arrayList.add(jSONObject);
        }
    }

    public final List<JSONObject> b() {
        this.d.setVendorsListObject(OTVendorListMode.IAB, a(), false);
        this.i = new JSONObject();
        this.i = this.d.getVendorsListObject(OTVendorListMode.IAB);
        this.j = new ArrayList();
        if (this.k == null) {
            this.k = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(this.i)) {
            OTLogger.a("TVVendorlist", 6, "setVendorListObject: Empty data found for Vendors");
            return this.j;
        }
        JSONArray jSONArrayNames = this.i.names();
        if (jSONArrayNames == null) {
            OTLogger.a("TVVendorlist", 6, "setVendorListObject: Vendor data is empty");
            return this.j;
        }
        for (int i = 0; i < this.i.length(); i++) {
            try {
                JSONObject jSONObject = this.i.getJSONObject(jSONArrayNames.get(i).toString());
                if (this.k.isEmpty()) {
                    this.j.add(jSONObject);
                } else {
                    a(this.j, jSONObject);
                }
            } catch (JSONException e) {
                C0161k.a(e, new StringBuilder("error while constructing VL json object lists,err : "), 6, "TVVendorlist");
            }
        }
        Collections.sort(this.j, new a());
        return this.j;
    }

    public final int getItemCount() {
        return this.j.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false));
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        b bVar = (b) viewHolder;
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.h) {
            ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
        }
    }

    public final void a(final b bVar) {
        final int adapterPosition = bVar.getAdapterPosition();
        OTLogger.a("TVVendorlist", 2, "filtered vendors count " + this.j.size());
        final String strOptString = "";
        if (this.i.names() != null) {
            try {
                bVar.setIsRecyclable(false);
                JSONObject jSONObject = (JSONObject) this.j.get(adapterPosition);
                strOptString = jSONObject.optString("id");
                bVar.a.setText(jSONObject.getString("name"));
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("exception thrown when rendering vendors, err : "), 6, "OneTrust");
            }
        }
        bVar.a.setTextColor(Color.parseColor(this.e.j.Q.b));
        bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.a));
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusRightId(R.id.vl_accessibility_focus_bridge_left);
            if (bVar.getAdapterPosition() == this.j.size() - 1) {
                View view = ((RecyclerView.ViewHolder) bVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.ViewHolder) bVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusUpId(R.id.vl_list_filter_accessibility_focus_bridge);
            }
        }
        ((RecyclerView.ViewHolder) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.m$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                this.f$0.a(strOptString, adapterPosition, bVar, view3, z);
            }
        });
        ((RecyclerView.ViewHolder) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.m$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                return this.f$0.a(bVar, view3, i, keyEvent);
            }
        });
    }

    public final void a(String str, int i, b bVar, View view, boolean z) {
        if (z) {
            A0 a0 = this.b;
            a0.G = false;
            a0.a(i, str);
            bVar.a.setTextColor(Color.parseColor(this.e.j.Q.d));
            bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.c));
            if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == this.h) {
                return;
            }
            this.h = bVar.getAdapterPosition();
            return;
        }
        bVar.a.setTextColor(Color.parseColor(this.e.j.Q.b));
        bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.a));
    }

    public final boolean a(b bVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.h = bVar.getAdapterPosition();
            this.b.h();
            bVar.a.setTextColor(Color.parseColor(this.e.j.Q.f));
            bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.e));
            return true;
        }
        if (bVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 25) {
            this.b.f();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 23) {
            this.b.getClass();
            return true;
        }
        if (bVar.getAdapterPosition() != this.j.size() - 1 || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
        return true;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        if (this.f) {
            JSONObject vendorsByPurpose = this.d.getVendorsByPurpose(this.g, this.c.getVendorListUI(OTVendorListMode.IAB));
            OTLogger.a("TVVendorlist", 3, "Total vendors count with filtered purpose : " + vendorsByPurpose.length());
            return vendorsByPurpose;
        }
        JSONObject vendorListUI = this.c.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a("TVVendorlist", 3, "Total IAB vendors count without filter : " + jSONObject.length());
        return jSONObject;
    }
}
