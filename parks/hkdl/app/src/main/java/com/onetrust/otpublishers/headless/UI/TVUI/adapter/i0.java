package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class i0 extends RecyclerView.h<b> {
    public final androidx.fragment.app.r a;
    public final com.onetrust.otpublishers.headless.UI.TVUI.fragments.r b;
    public final OTPublishersHeadlessSDK c;
    public final OTVendorUtils d;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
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
                    com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while sorting VL json object lists,err : "), 6, "TVVendorlist");
                }
            } catch (JSONException e2) {
                e = e2;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    public static class b extends RecyclerView.f0 {
        public final TextView a;
        public final LinearLayout b;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(nh0.d.q6);
            this.b = (LinearLayout) view.findViewById(nh0.d.o6);
        }
    }

    public i0(OTVendorUtils oTVendorUtils, com.onetrust.otpublishers.headless.UI.TVUI.fragments.r rVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, HashMap map, androidx.fragment.app.r rVar2) {
        this.g = new HashMap();
        this.d = oTVendorUtils;
        this.b = rVar;
        this.c = oTPublishersHeadlessSDK;
        this.f = z;
        this.g = map;
        this.a = rVar2;
        oTVendorUtils.refreshList(OTVendorListMode.IAB);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, I(), false);
    }

    public final JSONObject I() {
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

    public final void J(final b bVar) {
        final int adapterPosition = bVar.getAdapterPosition();
        OTLogger.a("TVVendorlist", 2, "filtered vendors count " + this.j.size());
        final String strOptString = "";
        if (this.i.names() != null) {
            try {
                bVar.setIsRecyclable(false);
                JSONObject jSONObject = (JSONObject) this.j.get(adapterPosition);
                strOptString = jSONObject.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                bVar.a.setText(jSONObject.getString("name"));
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("exception thrown when rendering vendors, err : "), 6, "OneTrust");
            }
        }
        bVar.a.setTextColor(Color.parseColor(this.e.j.Q.b));
        bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.a));
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            ((RecyclerView.f0) bVar).itemView.setNextFocusRightId(nh0.d.V7);
            if (bVar.getAdapterPosition() == this.j.size() - 1) {
                View view = ((RecyclerView.f0) bVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.f0) bVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                ((RecyclerView.f0) bVar).itemView.setNextFocusUpId(nh0.d.Z7);
            }
        }
        ((RecyclerView.f0) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.g0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                this.a.K(strOptString, adapterPosition, bVar, view3, z);
            }
        });
        ((RecyclerView.f0) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.h0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                return this.a.M(bVar, view3, i, keyEvent);
            }
        });
    }

    public final void K(String str, int i, b bVar, View view, boolean z) {
        if (!z) {
            bVar.a.setTextColor(Color.parseColor(this.e.j.Q.b));
            bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.a));
            return;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.fragments.r rVar = this.b;
        rVar.G = false;
        rVar.q2(i, str);
        bVar.a.setTextColor(Color.parseColor(this.e.j.Q.d));
        bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.c));
        if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == this.h) {
            return;
        }
        this.h = bVar.getAdapterPosition();
    }

    public final void L(ArrayList arrayList, JSONObject jSONObject) {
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

    public final boolean M(b bVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.h = bVar.getAdapterPosition();
            this.b.S2();
            bVar.a.setTextColor(Color.parseColor(this.e.j.Q.f));
            bVar.b.setBackgroundColor(Color.parseColor(this.e.j.Q.e));
            return true;
        }
        if (bVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 25) {
            this.b.Q2();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 23) {
            this.b.getClass();
            return true;
        }
        if (bVar.getAdapterPosition() != this.j.size() - 1 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.f0) bVar).itemView.requestFocus();
        return true;
    }

    public final List<JSONObject> N() {
        this.d.setVendorsListObject(OTVendorListMode.IAB, I(), false);
        this.i = new JSONObject();
        this.i = this.d.getVendorsListObject(OTVendorListMode.IAB);
        this.j = new ArrayList();
        if (this.k == null) {
            this.k = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.d(this.i)) {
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
                    L(this.j, jSONObject);
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while constructing VL json object lists,err : "), 6, "TVVendorlist");
            }
        }
        Collections.sort(this.j, new a());
        return this.j;
    }

    public final int getItemCount() {
        return this.j.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        J((b) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.v, viewGroup, false));
    }

    public final void onViewAttachedToWindow(RecyclerView.f0 f0Var) {
        b bVar = (b) f0Var;
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.h) {
            ((RecyclerView.f0) bVar).itemView.requestFocus();
        }
    }
}
