package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class i extends RecyclerView.Adapter<b> {
    public final OTConfiguration a;
    public JSONArray b;
    public List<String> c;
    public v d;
    public a e;

    public interface a {
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView a;
        public CheckBox b;
        public View c;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.category_name);
            this.b = (CheckBox) view.findViewById(R$id.category_select);
            this.c = view.findViewById(R$id.sdk_name_divider);
        }
    }

    public i(JSONArray jSONArray, List<String> list, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar, a aVar) {
        this.b = jSONArray;
        this.d = eVar.a();
        this.a = oTConfiguration;
        this.e = aVar;
        a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar, String str, String str2, String str3, View view) {
        String str4;
        boolean zIsChecked = bVar.b.isChecked();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(bVar.b, Color.parseColor(str), Color.parseColor(str2));
        if (!zIsChecked) {
            boolean zRemove = this.c.remove(str3);
            a aVar = this.e;
            List<String> list = this.c;
            com.onetrust.otpublishers.headless.UI.fragment.k kVar = (com.onetrust.otpublishers.headless.UI.fragment.k) aVar;
            kVar.getClass();
            kVar.l = Collections.unmodifiableList(list);
            str4 = "onClick remove:" + str3 + ", status : " + zRemove;
        } else {
            if (this.c.contains(str3)) {
                return;
            }
            this.c.add(str3);
            a aVar2 = this.e;
            List<String> list2 = this.c;
            com.onetrust.otpublishers.headless.UI.fragment.k kVar2 = (com.onetrust.otpublishers.headless.UI.fragment.k) aVar2;
            kVar2.getClass();
            kVar2.l = Collections.unmodifiableList(list2);
            str4 = "onClick add:" + str3;
        }
        OTLogger.a(4, "OTPurposeListAdapter", str4);
    }

    public final void a(List<String> list) {
        this.c = new ArrayList(list);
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
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_sdk_list_filter_item, viewGroup, false));
    }

    public void a(final b bVar) {
        boolean z = false;
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.b.getJSONObject(bVar.getAdapterPosition());
            String string = jSONObject.getString("GroupName");
            bVar.a.setText(string);
            if (this.d == null) {
                return;
            }
            bVar.a.setLabelFor(R$id.category_select);
            v vVar = this.d;
            final String str = vVar.j;
            final String str2 = vVar.l.c;
            final String string2 = jSONObject.getString("CustomGroupId");
            for (int i = 0; i < this.c.size(); i++) {
                if (this.c.get(i).trim().equals(string2)) {
                    z = true;
                    break;
                }
            }
            OTLogger.a(3, "OTPurposeListAdapter", "CategoryName : " + string + ", purpose status : " + z);
            bVar.b.setChecked(z);
            a(bVar.a, this.d.l);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(bVar.b, Color.parseColor(str), Color.parseColor(str2));
            String str3 = this.d.b;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(bVar.c, str3);
            if (bVar.getAdapterPosition() == 0) {
                OTLogger.a(3, "OT_Automation", "setLineBreakColor SDK Filter List: " + str3);
            }
            bVar.b.setContentDescription("Filter");
            bVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.i$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.a(bVar, str, str2, string2, view);
                }
            });
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e.getMessage());
        }
    }

    public final void a(TextView textView, b0 b0Var) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = b0Var.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int style = iVar.c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            textView.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(textView.getTypeface(), style));
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c)) {
            textView.setTextColor(Color.parseColor(b0Var.c));
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.f.a(textView, Integer.parseInt(b0Var.b));
    }
}
