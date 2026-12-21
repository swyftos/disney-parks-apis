package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class b extends RecyclerView.Adapter<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;
    public final z d;
    public final OTConfiguration e;
    public final String f;
    public final z g;
    public final String h;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.f i;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;
        public final TextView d;
        public final TextView e;
        public final TextView f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.iab_illustration_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.iab_illustration_item_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RelativeLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.iab_illustration_purpose_item_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.general_vendor_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.general_vendor_sdk_list_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R$id.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
        }

        public final TextView a() {
            return this.a;
        }

        public final View b() {
            return this.c;
        }

        public final RelativeLayout c() {
            return this.b;
        }

        public final TextView d() {
            return this.f;
        }

        public final TextView e() {
            return this.e;
        }

        public final TextView f() {
            return this.d;
        }
    }

    public b(Context context, JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, z zVar2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(zVar2, "uiProperty");
        Intrinsics.checkNotNullParameter(fVar, "pcData");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = zVar;
        this.e = oTConfiguration;
        this.f = "";
        this.g = zVar2;
        this.h = "";
        this.i = fVar;
    }

    public static void a(TextView textView, C c) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(c.a.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.constants.a.a(c.a.b, "uiProperty.fontProperty.fontSize");
        String str = c.a.b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
    }

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_iab_illustration_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onBindViewHolder(a aVar, int i) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            if (i == this.b.length() + 2) {
                aVar.a().setVisibility(8);
                aVar.e().setVisibility(8);
                aVar.f().setVisibility(8);
                com.onetrust.otpublishers.headless.cmp.ui.a.a(aVar.d(), this.e, this.i.b());
                return;
            }
            if (i > 1) {
                if (i == 2) {
                    aVar.b().setVisibility(8);
                }
                aVar.c().setVisibility(0);
                Context context = this.a;
                TextView textViewA = aVar.a();
                String string = this.b.getString(i - 2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(context, textViewA, string);
                aVar.a().setTextColor(Color.parseColor(this.c));
                if (this.d != null) {
                    a(aVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                aVar.a().setVisibility(8);
                aVar.e().setVisibility(8);
                aVar.d().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.a(this.h)) {
                    aVar.f().setVisibility(8);
                    return;
                }
                aVar.f().setVisibility(0);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(this.a, aVar.f(), this.h);
                aVar.f().setTextColor(Color.parseColor(this.c));
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(aVar.f(), iVarA, this.e);
                C cD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD, "getDetailsSummaryDescriptionTextProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(aVar.f(), cD.b);
                C cD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD2, "getDetailsSummaryDescriptionTextProperty(...)");
                a(aVar.f(), cD2);
                return;
            }
            if (i == 1) {
                aVar.a().setVisibility(8);
                aVar.f().setVisibility(8);
                aVar.d().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.a(this.f)) {
                    aVar.e().setVisibility(8);
                    return;
                }
                aVar.e().setVisibility(0);
                aVar.e().setText(this.f);
                aVar.e().setTextColor(0);
                ViewCompat.setAccessibilityHeading(aVar.e(), true);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(iVarA2, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(aVar.e(), iVarA2, this.e);
                C cE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getDetailsSummaryTitleTextProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(aVar.e(), cE.b);
                C cE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE2, "getDetailsSummaryTitleTextProperty(...)");
                a(aVar.e(), cE2);
            }
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Illustrations screen " + e.getMessage());
        }
    }

    public final void a(a aVar) {
        C c;
        Typeface otTypeFaceMap;
        C c2;
        String str;
        C c3;
        com.onetrust.otpublishers.headless.cmp.constants.a.a(this.d, "vendorDetailsUIProperty");
        z zVar = this.d;
        if (zVar != null && (c3 = zVar.g) != null) {
            a(aVar.a, c3);
        }
        z zVar2 = this.d;
        if (zVar2 != null && (c2 = zVar2.g) != null && (str = c2.b) != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(aVar.a, str);
        }
        z zVar3 = this.d;
        if (zVar3 == null || (c = zVar3.g) == null) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        TextView textView = aVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str2 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
        }
    }
}
