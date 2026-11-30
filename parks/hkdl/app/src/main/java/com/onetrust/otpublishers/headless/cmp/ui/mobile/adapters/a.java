package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPGeneralVendorDetailPurposeListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPGeneralVendorDetailPurposeListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTCMPGeneralVendorDetailPurposeListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
public final class a extends RecyclerView.h<b> {
    public static final /* synthetic */ int i = 0;
    public final Context a;
    public final JSONArray b;
    public final String c;
    public final e0 d;
    public final OTConfiguration e;
    public final String f;
    public final e0 g;
    public final String h;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a$a, reason: collision with other inner class name */
    public static final class C0006a {
        public static final void a(TextView textView, String str) {
            int i = a.i;
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
            for (Drawable drawable : compoundDrawablesRelative) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
        }
    }

    public static final class b extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.r7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.N1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.U1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(nh0.d.U7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView f() {
            return this.d;
        }

        public final TextView g() {
            return this.c;
        }

        public final TextView h() {
            return this.b;
        }

        public final TextView i() {
            return this.a;
        }
    }

    public a(Context context, JSONArray jSONArray, String str, e0 e0Var, OTConfiguration oTConfiguration, String str2, e0 e0Var2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "vendorMode");
        Intrinsics.checkNotNullParameter(e0Var2, "uiProperty");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = e0Var;
        this.e = oTConfiguration;
        this.f = str2;
        this.g = e0Var2;
        this.h = str3;
    }

    public static void I(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Float floatOrNull;
        String str = cVar.a.b;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null || (floatOrNull = StringsKt.toFloatOrNull(str)) == null) {
                return;
            }
            textView.setTextSize(floatOrNull.floatValue());
        }
    }

    public final void J(b bVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Typeface otTypeFaceMap;
        e0 e0Var = this.d;
        if (e0Var == null || (cVar = e0Var.g) == null) {
            return;
        }
        I(bVar.a, cVar);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.a, cVar.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        TextView textView = bVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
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

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(b bVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            if (i2 == this.b.length() + 2) {
                bVar.i().setVisibility(8);
                bVar.g().setVisibility(8);
                bVar.h().setVisibility(8);
                return;
            }
            if (i2 > 1) {
                bVar.i().setText(this.b.getString(i2 - 2));
                bVar.i().setTextColor(Color.parseColor(this.c));
                C0006a.a(bVar.i(), this.c);
                if (this.d != null) {
                    J(bVar);
                    return;
                }
                return;
            }
            if (i2 == 0) {
                bVar.i().setVisibility(8);
                bVar.g().setVisibility(8);
                bVar.f().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.h)) {
                    bVar.h().setVisibility(8);
                    return;
                }
                bVar.h().setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.a, bVar.h(), this.h);
                bVar.h().setTextColor(Color.parseColor(this.c));
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.h(), nVarA, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getDetailsSummaryDescriptionTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.h(), cVarD.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD2, "getDetailsSummaryDescriptionTextProperty(...)");
                I(bVar.h(), cVarD2);
                return;
            }
            if (i2 == 1) {
                bVar.i().setVisibility(8);
                bVar.h().setVisibility(8);
                bVar.f().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f)) {
                    bVar.g().setVisibility(8);
                    return;
                }
                bVar.g().setVisibility(0);
                bVar.g().setText(this.f);
                String str = this.c;
                if (str != null && str.length() != 0) {
                    bVar.g().setTextColor(Color.parseColor(this.c));
                }
                q0.m0(bVar.g(), true);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(nVarA2, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.g(), nVarA2, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE, "getDetailsSummaryTitleTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.g(), cVarE.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE2, "getDetailsSummaryTitleTextProperty(...)");
                I(bVar.g(), cVarE2);
            }
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.m, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}
