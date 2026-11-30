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
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b extends RecyclerView.Adapter<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;
    public final z d;
    public final OTConfiguration e;
    public final String f;
    public final z g;
    public final String h;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a i;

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
            View viewFindViewById = view.findViewById(R.id.iab_illustration_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.iab_illustration_item_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RelativeLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.iab_illustration_purpose_item_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.general_vendor_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.general_vendor_sdk_list_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.view_powered_by_logo);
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

    public b(Context context, JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, z zVar2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(zVar2, "uiProperty");
        Intrinsics.checkNotNullParameter(aVar, "pcData");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = zVar;
        this.e = oTConfiguration;
        this.f = "";
        this.g = zVar2;
        this.h = "";
        this.i = aVar;
    }

    public static void a(TextView textView, C c) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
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
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_iab_illustration_details_purpose_item, viewGroup, false);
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
                n.b(context, textViewA, string);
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.h)) {
                    aVar.f().setVisibility(8);
                    return;
                }
                aVar.f().setVisibility(0);
                n.b(this.a, aVar.f(), this.h);
                aVar.f().setTextColor(Color.parseColor(this.c));
                i iVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
                n.a(aVar.f(), iVarA, this.e);
                C cD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD, "getDetailsSummaryDescriptionTextProperty(...)");
                n.a(aVar.f(), cD.b);
                C cD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD2, "getDetailsSummaryDescriptionTextProperty(...)");
                a(aVar.f(), cD2);
                return;
            }
            if (i == 1) {
                aVar.a().setVisibility(8);
                aVar.f().setVisibility(8);
                aVar.d().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.f)) {
                    aVar.e().setVisibility(8);
                    return;
                }
                aVar.e().setVisibility(0);
                aVar.e().setText(this.f);
                aVar.e().setTextColor(0);
                ViewCompat.setAccessibilityHeading(aVar.e(), true);
                i iVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(iVarA2, "getFontProperty(...)");
                n.a(aVar.e(), iVarA2, this.e);
                C cE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getDetailsSummaryTitleTextProperty(...)");
                n.a(aVar.e(), cE.b);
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
            n.a(aVar.a, str);
        }
        z zVar3 = this.d;
        if (zVar3 == null || (c = zVar3.g) == null) {
            return;
        }
        i iVar = c.a;
        TextView textView = aVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str2 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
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
