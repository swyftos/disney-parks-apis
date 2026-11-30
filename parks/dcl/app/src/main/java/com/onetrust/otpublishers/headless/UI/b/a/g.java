package com.onetrust.otpublishers.headless.UI.b.a;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.b.c.m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class g extends RecyclerView.Adapter<b> {
    public final a a;
    public JSONArray b;
    public String c;
    public Map<String, String> d;

    public interface a {
    }

    public static class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final LinearLayout c;
        public CardView d;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.ot_tv_filter_purpose);
            this.b = (CheckBox) view.findViewById(R$id.ot_tv_filter_item_cb);
            this.c = (LinearLayout) view.findViewById(R$id.ot_tv_filter_item_layout);
            this.d = (CardView) view.findViewById(R$id.ot_tv_filter_item_card);
        }
    }

    public g(JSONArray jSONArray, String str, Map<String, String> map, a aVar) {
        this.d = new HashMap();
        this.b = jSONArray;
        this.c = str;
        this.a = aVar;
        this.d = new HashMap(map);
    }

    public Map<String, String> a() {
        OTLogger.a(4, "OneTrust", "Purposes to pass on apply filters : " + this.d);
        return this.d;
    }

    public void a(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b) viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_purpose_filter_item, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar, com.onetrust.otpublishers.headless.UI.b.b.c cVar, String str, View view, boolean z) {
        if (z) {
            bVar.c.setBackgroundColor(Color.parseColor(cVar.k.y.i));
            bVar.a.setTextColor(Color.parseColor(cVar.k.y.j));
            a(bVar.b, Color.parseColor(cVar.k.y.j));
            bVar.d.setCardElevation(6.0f);
            return;
        }
        bVar.c.setBackgroundColor(Color.parseColor(str));
        bVar.a.setTextColor(Color.parseColor(this.c));
        a(bVar.b, Color.parseColor(this.c));
        bVar.d.setCardElevation(1.0f);
    }

    public static /* synthetic */ boolean a(b bVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = bVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar, String str, String str2, CompoundButton compoundButton, boolean z) {
        String str3;
        if (!bVar.b.isChecked()) {
            this.d.remove(str);
            ((m) this.a).g = this.d;
            str3 = "Purposes Removed : " + str;
        } else {
            if (this.d.containsKey(str)) {
                return;
            }
            this.d.put(str, str2);
            ((m) this.a).g = this.d;
            str3 = "Purposes Added : " + str;
        }
        OTLogger.a(4, "OneTrust", str3);
    }

    public void a(final b bVar) {
        bVar.setIsRecyclable(false);
        try {
            final com.onetrust.otpublishers.headless.UI.b.b.c cVarC = com.onetrust.otpublishers.headless.UI.b.b.c.c();
            JSONObject jSONObject = this.b.getJSONObject(bVar.getAdapterPosition());
            bVar.a.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            bVar.b.setChecked(a() != null ? a().containsKey(strOptString) : false);
            final String strA = new com.onetrust.otpublishers.headless.UI.Helper.d().a(cVarC.b());
            bVar.c.setBackgroundColor(Color.parseColor(strA));
            bVar.a.setTextColor(Color.parseColor(this.c));
            a(bVar.b, Color.parseColor(this.c));
            bVar.d.setCardElevation(1.0f);
            bVar.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.g$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.a(bVar, cVarC, strA, view, z);
                }
            });
            bVar.d.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.g$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return g.a(bVar, view, i, keyEvent);
                }
            });
            final String string = jSONObject.getString("Type");
            bVar.b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.b.a.g$$ExternalSyntheticLambda2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.f$0.a(bVar, strOptString, string, compoundButton, z);
                }
            });
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e.getMessage());
        }
    }
}
