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
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c extends RecyclerView.h<b> {
    public final androidx.fragment.app.r a;
    public final com.onetrust.otpublishers.headless.UI.TVUI.fragments.r b;
    public final OTPublishersHeadlessSDK c;
    public final OTVendorUtils d;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
    public int f;
    public JSONObject g;
    public ArrayList h;
    public ArrayList<String> i;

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
                    com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while sorting VL json object lists,err : "), 6, "TVGoogleVendors");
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

    public c(OTVendorUtils oTVendorUtils, com.onetrust.otpublishers.headless.UI.TVUI.fragments.r rVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, androidx.fragment.app.r rVar2) {
        this.d = oTVendorUtils;
        this.b = rVar;
        this.c = oTPublishersHeadlessSDK;
        this.a = rVar2;
        oTVendorUtils.refreshList(OTVendorListMode.GOOGLE);
        JSONObject jSONObject = new JSONObject();
        JSONObject vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GOOGLE);
        jSONObject = vendorListUI != null ? vendorListUI : jSONObject;
        OTLogger.a("TVGoogleVendors", 3, "Total Google vendors count: " + jSONObject.length());
        oTVendorUtils.setVendorsListObject(OTVendorListMode.GOOGLE, jSONObject, false);
    }

    public final List<JSONObject> I() {
        OTVendorUtils oTVendorUtils = this.d;
        JSONObject jSONObject = new JSONObject();
        JSONObject vendorListUI = this.c.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a("TVGoogleVendors", 3, "Total Google vendors count: " + jSONObject.length());
        oTVendorUtils.setVendorsListObject(OTVendorListMode.GOOGLE, jSONObject, false);
        this.g = new JSONObject();
        this.g = this.d.getVendorsListObject(OTVendorListMode.GOOGLE);
        this.h = new ArrayList();
        if (this.i == null) {
            this.i = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.d(this.g)) {
            OTLogger.a("TVGoogleVendors", 6, "setVendorListObject: Empty data found for Vendors");
            return this.h;
        }
        JSONArray jSONArrayNames = this.g.names();
        if (jSONArrayNames == null) {
            OTLogger.a("TVGoogleVendors", 6, "setVendorListObject: Vendor data is empty");
            return this.h;
        }
        for (int i = 0; i < this.g.length(); i++) {
            try {
                JSONObject jSONObject2 = this.g.getJSONObject(jSONArrayNames.get(i).toString());
                if (this.i.isEmpty()) {
                    this.h.add(jSONObject2);
                } else {
                    L(this.h, jSONObject2);
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while constructing VL json object lists,err : "), 6, "TVGoogleVendors");
            }
        }
        Collections.sort(this.h, new a());
        return this.h;
    }

    public final void J(final b bVar) {
        final int adapterPosition = bVar.getAdapterPosition();
        final String strOptString = "";
        if (this.g.names() != null) {
            try {
                bVar.setIsRecyclable(false);
                JSONObject jSONObject = (JSONObject) this.h.get(adapterPosition);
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
            if (bVar.getAdapterPosition() == this.h.size() - 1) {
                View view = ((RecyclerView.f0) bVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.f0) bVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                ((RecyclerView.f0) bVar).itemView.setNextFocusUpId(nh0.d.Z7);
            }
        }
        ((RecyclerView.f0) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                this.a.K(strOptString, adapterPosition, bVar, view3, z);
            }
        });
        ((RecyclerView.f0) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.b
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
        if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == this.f) {
            return;
        }
        this.f = bVar.getAdapterPosition();
    }

    public final void L(ArrayList arrayList, JSONObject jSONObject) {
        String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
        if (this.i.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f]).*")) {
            arrayList.add(jSONObject);
        }
        if (this.i.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l]).*")) {
            arrayList.add(jSONObject);
        }
        if (this.i.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r]).*")) {
            arrayList.add(jSONObject);
        }
        if (this.i.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z]).*")) {
            arrayList.add(jSONObject);
        }
    }

    public final boolean M(b bVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.f = bVar.getAdapterPosition();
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
        if (bVar.getAdapterPosition() != this.h.size() - 1 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.f0) bVar).itemView.requestFocus();
        return true;
    }

    public final int getItemCount() {
        return this.h.size();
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
        if (bVar.getAdapterPosition() == this.f) {
            ((RecyclerView.f0) bVar).itemView.requestFocus();
        }
    }
}
