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
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPGeneralVendorDetailPurposeListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPGeneralVendorDetailPurposeListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTCMPGeneralVendorDetailPurposeListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class a extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Context a;
    public final JSONArray b;
    public final String c;
    public final z d;
    public final OTConfiguration e;
    public final String f;
    public final z g;
    public final String h;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a$a, reason: collision with other inner class name */
    public static final class C0068a {
        public static final void a(TextView textView, String str) {
            int i = a.$r8$clinit;
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
            for (Drawable drawable : compoundDrawablesRelative) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.general_vendor_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.general_vendor_sdk_list_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView a() {
            return this.d;
        }

        public final TextView b() {
            return this.c;
        }

        public final TextView c() {
            return this.b;
        }

        public final TextView d() {
            return this.a;
        }
    }

    public a(Context context, JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, String str2, z zVar2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "vendorMode");
        Intrinsics.checkNotNullParameter(zVar2, "uiProperty");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = zVar;
        this.e = oTConfiguration;
        this.f = str2;
        this.g = zVar2;
        this.h = str3;
    }

    public static void a(TextView textView, C c) {
        Float floatOrNull;
        String str = c.a.b;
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

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_general_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void onBindViewHolder(b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            if (i == this.b.length() + 2) {
                bVar.d().setVisibility(8);
                bVar.b().setVisibility(8);
                bVar.c().setVisibility(8);
                return;
            }
            if (i > 1) {
                bVar.d().setText(this.b.getString(i - 2));
                bVar.d().setTextColor(Color.parseColor(this.c));
                C0068a.a(bVar.d(), this.c);
                if (this.d != null) {
                    a(bVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                bVar.d().setVisibility(8);
                bVar.b().setVisibility(8);
                bVar.a().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.a(this.h)) {
                    bVar.c().setVisibility(8);
                    return;
                }
                bVar.c().setVisibility(0);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(this.a, bVar.c(), this.h);
                bVar.c().setTextColor(Color.parseColor(this.c));
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.c(), iVarA, this.e);
                C cD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD, "getDetailsSummaryDescriptionTextProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.c(), cD.b);
                C cD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD2, "getDetailsSummaryDescriptionTextProperty(...)");
                a(bVar.c(), cD2);
                return;
            }
            if (i == 1) {
                bVar.d().setVisibility(8);
                bVar.c().setVisibility(8);
                bVar.a().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.a(this.f)) {
                    bVar.b().setVisibility(8);
                    return;
                }
                bVar.b().setVisibility(0);
                bVar.b().setText(this.f);
                String str = this.c;
                if (str != null && str.length() != 0) {
                    bVar.b().setTextColor(Color.parseColor(this.c));
                }
                ViewCompat.setAccessibilityHeading(bVar.b(), true);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(iVarA2, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.b(), iVarA2, this.e);
                C cE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getDetailsSummaryTitleTextProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.b(), cE.b);
                C cE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE2, "getDetailsSummaryTitleTextProperty(...)");
                a(bVar.b(), cE2);
            }
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final void a(b bVar) {
        C c;
        Typeface otTypeFaceMap;
        z zVar = this.d;
        if (zVar == null || (c = zVar.g) == null) {
            return;
        }
        a(bVar.a, c);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.a, c.b);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        TextView textView = bVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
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
