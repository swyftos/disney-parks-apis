package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g extends RecyclerView.Adapter<a> {
    public final JSONArray a;
    public final z b;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;
    public final OTConfiguration d;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.domain_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.used_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.used_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView a() {
            return this.a;
        }

        public final TextView b() {
            return this.b;
        }

        public final TextView c() {
            return this.c;
        }

        public final TextView d() {
            return this.d;
        }
    }

    public g(JSONArray jSONArray, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, z zVar, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(jSONArray, "domainsUsedArray");
        Intrinsics.checkNotNullParameter(cVar, "vendorDetailData");
        Intrinsics.checkNotNullParameter(zVar, "detailsUIProperty");
        this.a = jSONArray;
        this.b = zVar;
        this.c = cVar;
        this.d = oTConfiguration;
    }

    public final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        try {
            JSONObject jSONObject = this.a.getJSONObject(aVar.getAdapterPosition());
            if (this.c == null || com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                return;
            }
            if (!jSONObject.has("domain") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("domain"))) {
                aVar.a().setVisibility(8);
                aVar.b().setVisibility(8);
            } else {
                a(aVar.a(), this.c.t());
                a(aVar.b(), jSONObject.optString("domain"));
            }
            if (!jSONObject.has("use") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("use"))) {
                aVar.c().setVisibility(8);
                aVar.d().setVisibility(8);
            } else {
                a(aVar.c(), this.c.g());
                a(aVar.d(), jSONObject.optString("use"));
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error on populating disclosures, err : " + e.getMessage());
        }
    }

    public final int getItemCount() {
        try {
            return this.a.length();
        } catch (Exception unused) {
            OTLogger.a("OneTrust", 6, "Error on populating domains used");
            return 0;
        }
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_vendor_domains_used_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void a(TextView textView, String str) {
        Typeface otTypeFaceMap;
        String str2;
        z zVar = this.b;
        if (zVar == null) {
            return;
        }
        C c = zVar.g;
        Intrinsics.checkNotNullExpressionValue(c, "getDetailsSummaryDescriptionTextProperty(...)");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            textView.setText(str);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        n.a(textView, c.b);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b) && (str2 = c.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.d;
        String str3 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            l.a(textView, iA);
        }
    }
}
