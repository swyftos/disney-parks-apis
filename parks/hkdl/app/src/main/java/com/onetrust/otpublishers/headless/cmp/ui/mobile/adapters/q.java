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
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class q extends RecyclerView.h<a> {
    public final JSONArray a;
    public final e0 b;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;
    public final OTConfiguration d;

    public static final class a extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.z1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.A1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.h7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(nh0.d.i7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView f() {
            return this.a;
        }

        public final TextView g() {
            return this.b;
        }

        public final TextView h() {
            return this.c;
        }

        public final TextView i() {
            return this.d;
        }
    }

    public q(JSONArray jSONArray, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, e0 e0Var, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(jSONArray, "domainsUsedArray");
        Intrinsics.checkNotNullParameter(cVar, "vendorDetailData");
        Intrinsics.checkNotNullParameter(e0Var, "detailsUIProperty");
        this.a = jSONArray;
        this.b = e0Var;
        this.c = cVar;
        this.d = oTConfiguration;
    }

    public final void I(TextView textView, String str) {
        Typeface otTypeFaceMap;
        String str2;
        e0 e0Var = this.b;
        if (e0Var == null) {
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = e0Var.g;
        Intrinsics.checkNotNullExpressionValue(cVar, "getDetailsSummaryDescriptionTextProperty(...)");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            textView.setText(str);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            textView.setTextColor(Color.parseColor(cVar.c));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b) && (str2 = cVar.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.d;
        String str3 = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public final void J(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        try {
            JSONObject jSONObject = this.a.getJSONObject(aVar.getAdapterPosition());
            if (this.c == null || com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                return;
            }
            if (!jSONObject.has("domain") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("domain"))) {
                aVar.f().setVisibility(8);
                aVar.g().setVisibility(8);
            } else {
                I(aVar.f(), this.c.s());
                I(aVar.g(), jSONObject.optString("domain"));
            }
            if (!jSONObject.has("use") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("use"))) {
                aVar.h().setVisibility(8);
                aVar.i().setVisibility(8);
            } else {
                I(aVar.h(), this.c.g());
                I(aVar.i(), jSONObject.optString("use"));
            }
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "Error on populating disclosures, err : " + e.getMessage());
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

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        J((a) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.X, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
