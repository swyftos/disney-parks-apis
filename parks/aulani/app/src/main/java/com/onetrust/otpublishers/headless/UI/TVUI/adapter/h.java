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
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0161k;
import com.onetrust.otpublishers.headless.Internal.Helper.C0163m;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.N;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.U;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class h extends RecyclerView.Adapter<b> {
    public static final Pattern i = Pattern.compile("([a-f]).*");
    public static final Pattern j = Pattern.compile("([g-l]).*");
    public static final Pattern k = Pattern.compile("([m-r]).*");
    public static final Pattern l = Pattern.compile("([s-z]).*");
    public final U a;
    public ArrayList d;
    public int e;
    public ArrayList f;
    public ArrayList<String> g;
    public final Context h;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c c = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
    public final JSONArray b = I.a(com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a);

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
                    C0161k.a(e, new StringBuilder("error while sorting VL json object lists,err : "), 6, "TVSdkList");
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

    public h(Context context, U u, ArrayList arrayList) {
        this.d = new ArrayList();
        this.a = u;
        this.d = arrayList;
        this.h = context;
    }

    public final void a(ArrayList arrayList, JSONObject jSONObject) {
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

    public final int getItemCount() {
        return this.f.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        a((b) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false));
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        b bVar = (b) viewHolder;
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.e) {
            ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
        }
    }

    public final void a(final b bVar) {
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
                    n.b(bVar.b.getContext(), bVar.a, jSONObject.getString("Name"));
                } catch (JSONException e2) {
                    e = e2;
                    C0159i.a(e, new StringBuilder("exception thrown when rendering SDKs, err : "), 6, "OneTrust");
                }
            } catch (JSONException e3) {
                jSONObject = jSONObject2;
                e = e3;
            }
            jSONObject2 = jSONObject;
        }
        bVar.a.setTextColor(Color.parseColor(this.c.j.Q.b));
        bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.a));
        ((RecyclerView.ViewHolder) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.h$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.a(jSONObject2, adapterPosition, bVar, view, z);
            }
        });
        ((RecyclerView.ViewHolder) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.h$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.f$0.a(bVar, view, i2, keyEvent);
            }
        });
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.h)) {
            ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusRightId(R.id.sdk_list_accessibility_focus_bridge_left);
            if (bVar.getAdapterPosition() == this.f.size() - 1) {
                View view = ((RecyclerView.ViewHolder) bVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.ViewHolder) bVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusUpId(R.id.sdk_list_filter_accessibility_focus_bridge);
            }
        }
    }

    public final void a(JSONObject jSONObject, int i2, b bVar, View view, boolean z) {
        if (z) {
            U u = this.a;
            u.H = i2;
            u.y = false;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = u.x;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = u.w;
            N n = new N();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
            n.setArguments(bundle);
            n.n = u;
            n.j = jSONObject;
            n.r = aVar;
            n.s = oTPublishersHeadlessSDK;
            u.l = n;
            u.a(n);
            bVar.a.setTextColor(Color.parseColor(this.c.j.Q.d));
            bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.c));
            if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == this.e) {
                return;
            }
            this.e = bVar.getAdapterPosition();
            return;
        }
        bVar.a.setTextColor(Color.parseColor(this.c.j.Q.b));
        bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.a));
    }

    public final boolean a(b bVar, View view, int i2, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            this.e = bVar.getAdapterPosition();
            U u = this.a;
            u.y = true;
            N n = u.l;
            if (n.g.getVisibility() == 0) {
                n.g.requestFocus();
            } else {
                n.d.setFocusableInTouchMode(true);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(n.d.getText().toString())) {
                    n.d.requestFocus();
                }
            }
            u.o.clearFocus();
            u.n.clearFocus();
            u.m.clearFocus();
            bVar.a.setTextColor(Color.parseColor(this.c.j.Q.f));
            bVar.b.setBackgroundColor(Color.parseColor(this.c.j.Q.e));
            return true;
        }
        if (bVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 25) {
            U u2 = this.a;
            if (u2.v.equals("A_F")) {
                u2.p.requestFocus();
            } else if (u2.v.equals("G_L")) {
                u2.q.requestFocus();
            } else if (u2.v.equals("M_R")) {
                u2.r.requestFocus();
            } else if (u2.v.equals("S_Z")) {
                u2.s.requestFocus();
            }
            return true;
        }
        if (bVar.getAdapterPosition() == this.f.size() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            bVar.b.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 23) {
            return false;
        }
        this.a.getClass();
        return true;
    }

    public final List<JSONObject> a() {
        Context context = this.h;
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        new com.onetrust.otpublishers.headless.Internal.Models.d(context);
        JSONArray jSONArrayA = C0163m.a(this.d, this.b);
        this.f = new ArrayList();
        if (this.g == null) {
            this.g = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayA)) {
            OTLogger.a("TVSdkList", 6, "setSDKListData: Empty data found for SDKs");
            return null;
        }
        for (int i2 = 0; i2 < jSONArrayA.length(); i2++) {
            try {
                JSONObject jSONObject = jSONArrayA.getJSONObject(i2);
                if (this.g.isEmpty()) {
                    this.f.add(jSONObject);
                } else {
                    a(this.f, jSONObject);
                }
            } catch (JSONException e) {
                C0161k.a(e, new StringBuilder("error while constructing SDK List json object lists,err : "), 6, "TVSdkList");
            }
        }
        Collections.sort(this.f, new a());
        return this.f;
    }
}
