package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.r1;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends RecyclerView.h<b> {
    public static final Pattern i = Pattern.compile("([a-f]).*");
    public static final Pattern j = Pattern.compile("([g-l]).*");
    public static final Pattern k = Pattern.compile("([m-r]).*");
    public static final Pattern l = Pattern.compile("([s-z]).*");
    public final r1 a;
    public ArrayList d;
    public int e;
    public ArrayList f;
    public ArrayList<String> g;
    public final Context h;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c c = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
    public final JSONArray b = com.onetrust.otpublishers.headless.Internal.Helper.j.a(com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a);

    public class a implements Comparator<JSONObject> {
        @Override // java.util.Comparator
        public final int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            String lowerCase;
            JSONObject jSONObject3 = jSONObject2;
            String lowerCase2 = "";
            try {
                String string = jSONObject.getString("Name");
                Locale locale = Locale.ENGLISH;
                lowerCase = string.toLowerCase(locale);
                try {
                    lowerCase2 = jSONObject3.getString("Name").toLowerCase(locale);
                } catch (JSONException e) {
                    e = e;
                    com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while sorting VL json object lists,err : "), 6, "TVSdkList");
                }
            } catch (JSONException e2) {
                e = e2;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    public static class b extends RecyclerView.g0 {
        public final TextView a;
        public final LinearLayout b;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.tv_grp_name);
            this.b = (LinearLayout) view.findViewById(mi0.d.tv_grp_layout);
        }
    }

    public u(Context context, r1 r1Var, ArrayList arrayList) {
        this.d = new ArrayList();
        this.a = r1Var;
        this.d = arrayList;
        this.h = context;
    }

    public final List<JSONObject> b0() {
        Context context = this.h;
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        new com.onetrust.otpublishers.headless.Internal.Models.d(context);
        JSONArray jSONArrayA = com.onetrust.otpublishers.headless.Internal.Helper.f0.a(this.d, this.b);
        this.f = new ArrayList();
        if (this.g == null) {
            this.g = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayA)) {
            OTLogger.a("TVSdkList", 6, "setSDKListData: Empty data found for SDKs");
            return null;
        }
        for (int i2 = 0; i2 < jSONArrayA.length(); i2++) {
            try {
                JSONObject jSONObject = jSONArrayA.getJSONObject(i2);
                if (this.g.isEmpty()) {
                    this.f.add(jSONObject);
                } else {
                    d0(this.f, jSONObject);
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while constructing SDK List json object lists,err : "), 6, "TVSdkList");
            }
        }
        Collections.sort(this.f, new a());
        return this.f;
    }

    public final void c0(final b bVar) {
        JSONObject jSONObject;
        JSONException e;
        final int adapterPosition = bVar.getAdapterPosition();
        OTLogger.a("TVSdkList", 2, "filtered sdks count " + this.f.size());
        final JSONObject jSONObject2 = new JSONObject();
        if (this.f != null) {
            try {
                bVar.setIsRecyclable(false);
                jSONObject = (JSONObject) this.f.get(adapterPosition);
                try {
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(bVar.b.getContext(), bVar.a, jSONObject.getString("Name"));
                } catch (JSONException e2) {
                    e = e2;
                    com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("exception thrown when rendering SDKs, err : "), 6, "OneTrust");
                }
            } catch (JSONException e3) {
                jSONObject = jSONObject2;
                e = e3;
            }
            jSONObject2 = jSONObject;
        }
        bVar.a.setTextColor(Color.parseColor(this.c.j.Q.b));
        bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.a));
        ((RecyclerView.g0) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.s
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.e0(jSONObject2, adapterPosition, bVar, view, z);
            }
        });
        ((RecyclerView.g0) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.t
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.a.f0(bVar, view, i2, keyEvent);
            }
        });
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.h)) {
            ((RecyclerView.g0) bVar).itemView.setNextFocusRightId(mi0.d.sdk_list_accessibility_focus_bridge_left);
            if (bVar.getAdapterPosition() == this.f.size() - 1) {
                View view = ((RecyclerView.g0) bVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.g0) bVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                ((RecyclerView.g0) bVar).itemView.setNextFocusUpId(mi0.d.sdk_list_filter_accessibility_focus_bridge);
            }
        }
    }

    public final void d0(ArrayList arrayList, JSONObject jSONObject) {
        String strTrim = jSONObject.getString("Name").toLowerCase(Locale.ENGLISH).trim();
        if (this.g.contains("A_F") && i.matcher(strTrim).matches()) {
            arrayList.add(jSONObject);
        }
        if (this.g.contains("G_L") && j.matcher(strTrim).matches()) {
            arrayList.add(jSONObject);
        }
        if (this.g.contains("M_R") && k.matcher(strTrim).matches()) {
            arrayList.add(jSONObject);
        }
        if (this.g.contains("S_Z") && l.matcher(strTrim).matches()) {
            arrayList.add(jSONObject);
        }
    }

    public final void e0(JSONObject jSONObject, int i2, b bVar, View view, boolean z) {
        if (!z) {
            bVar.a.setTextColor(Color.parseColor(this.c.j.Q.b));
            bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.a));
            return;
        }
        r1 r1Var = this.a;
        r1Var.H = i2;
        r1Var.y = false;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = r1Var.x;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = r1Var.w;
        z0 z0Var = new z0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        z0Var.setArguments(bundle);
        z0Var.n = r1Var;
        z0Var.j = jSONObject;
        z0Var.r = aVar;
        z0Var.s = oTPublishersHeadlessSDK;
        r1Var.l = z0Var;
        r1Var.m0(z0Var);
        bVar.a.setTextColor(Color.parseColor(this.c.j.Q.d));
        bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.c));
        if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == this.e) {
            return;
        }
        this.e = bVar.getAdapterPosition();
    }

    public final boolean f0(b bVar, View view, int i2, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            this.e = bVar.getAdapterPosition();
            r1 r1Var = this.a;
            r1Var.y = true;
            z0 z0Var = r1Var.l;
            if (z0Var.g.getVisibility() == 0) {
                z0Var.g.requestFocus();
            } else {
                z0Var.d.setFocusableInTouchMode(true);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(z0Var.d.getText().toString())) {
                    z0Var.d.requestFocus();
                }
            }
            r1Var.o.clearFocus();
            r1Var.n.clearFocus();
            r1Var.m.clearFocus();
            bVar.a.setTextColor(Color.parseColor(this.c.j.Q.f));
            bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.e));
            return true;
        }
        if (bVar.getAdapterPosition() != 0 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 25) {
            if (bVar.getAdapterPosition() == this.f.size() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
                bVar.b.requestFocus();
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
                return false;
            }
            this.a.getClass();
            return true;
        }
        r1 r1Var2 = this.a;
        if (r1Var2.v.equals("A_F")) {
            r1Var2.p.requestFocus();
        } else if (r1Var2.v.equals("G_L")) {
            r1Var2.q.requestFocus();
        } else if (r1Var2.v.equals("M_R")) {
            r1Var2.r.requestFocus();
        } else if (r1Var2.v.equals("S_Z")) {
            r1Var2.s.requestFocus();
        }
        return true;
    }

    public final int getItemCount() {
        return this.f.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i2) {
        c0((b) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_pc_list_item_tv_wcag, viewGroup, false));
    }

    public final void onViewAttachedToWindow(RecyclerView.g0 g0Var) {
        b bVar = (b) g0Var;
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.e) {
            ((RecyclerView.g0) bVar).itemView.requestFocus();
        }
    }
}
