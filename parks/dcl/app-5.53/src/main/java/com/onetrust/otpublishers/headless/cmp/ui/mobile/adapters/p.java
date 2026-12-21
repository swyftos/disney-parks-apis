package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.A;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.z;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class p extends ListAdapter<com.onetrust.otpublishers.headless.cmp.ui.datamodels.l, a> {
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o a;
    public final OTConfiguration b;
    public final z c;
    public final A d;
    public LayoutInflater e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, OTConfiguration oTConfiguration, z zVar, A a2) {
        super(new n());
        Intrinsics.checkNotNullParameter(oVar, "vendorListData");
        Intrinsics.checkNotNullParameter(zVar, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(a2, "onItemClicked");
        this.a = oVar;
        this.b = oTConfiguration;
        this.c = zVar;
        this.d = a2;
    }

    public final int getItemCount() {
        return super.getItemCount() + 1;
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.Adapter*/.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.e = layoutInflaterFrom;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        aVar.a((com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) CollectionsKt.getOrNull(currentList, i), i == super.getItemCount());
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        LayoutInflater layoutInflater = this.e;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        com.onetrust.otpublishers.headless.databinding.e eVarA = com.onetrust.otpublishers.headless.databinding.e.a(layoutInflater, viewGroup);
        Intrinsics.checkNotNullExpressionValue(eVarA, "inflate(...)");
        return new a(eVarA, this.a, this.b, this.c, this.d);
    }

    @SourceDebugExtension({"SMAP\nOTVendorGoogleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorGoogleAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTVendorGoogleAdapter$VendorViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,149:1\n262#2,2:150\n262#2,2:152\n262#2,2:154\n262#2,2:156\n262#2,2:158\n262#2,2:160\n*S KotlinDebug\n*F\n+ 1 OTVendorGoogleAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTVendorGoogleAdapter$VendorViewHolder\n*L\n65#1:150,2\n66#1:152,2\n67#1:154,2\n68#1:156,2\n73#1:158,2\n93#1:160,2\n*E\n"})
    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.e a;
        public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o b;
        public final OTConfiguration c;
        public final z d;
        public final A e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.e eVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, OTConfiguration oTConfiguration, z zVar, A a) {
            super(eVar.a);
            Intrinsics.checkNotNullParameter(eVar, "binding");
            Intrinsics.checkNotNullParameter(oVar, "vendorListData");
            Intrinsics.checkNotNullParameter(zVar, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(a, "onItemClicked");
            this.a = eVar;
            this.b = oVar;
            this.c = oTConfiguration;
            this.d = zVar;
            this.e = a;
        }

        public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, boolean z) {
            u uVar;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar2;
            u uVar2;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar3;
            com.onetrust.otpublishers.headless.databinding.e eVar = this.a;
            RelativeLayout relativeLayout = eVar.g;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "vlItems");
            relativeLayout.setVisibility(!z ? 0 : 8);
            View view = eVar.e;
            Intrinsics.checkNotNullExpressionValue(view, "view3");
            view.setVisibility(!z ? 0 : 8);
            SwitchCompat switchCompat = eVar.c;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "switchButton");
            switchCompat.setVisibility(!z ? 0 : 8);
            TextView textView = eVar.f;
            Intrinsics.checkNotNullExpressionValue(textView, "viewPoweredByLogo");
            textView.setVisibility(z ? 0 : 8);
            if (z || lVar == null) {
                TextView textView2 = this.a.f;
                u uVar3 = this.b.w;
                if (uVar3 == null || !uVar3.i) {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
                C c = uVar3.y;
                Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
                textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
                Intrinsics.checkNotNull(textView2);
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.d(textView2, c.a.b);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
                Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView2, iVar, this.c);
                textView2.setTextAlignment(com.onetrust.otpublishers.headless.Internal.Helper.k.a(textView2.getContext()) ? 6 : 4);
                return;
            }
            ImageView imageView = eVar.b;
            Intrinsics.checkNotNullExpressionValue(imageView, "gvShowMore");
            imageView.setVisibility(0);
            eVar.d.setText(lVar.b);
            eVar.d.setLabelFor(R$id.switchButton);
            String strA = null;
            eVar.g.setOnClickListener(null);
            eVar.g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.p$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    p.a.a(this.f$0, lVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar = this.b;
            String strA2 = (oVar == null || (uVar2 = oVar.w) == null || (lVar3 = uVar2.Q) == null) ? null : lVar3.a();
            if (strA2 != null && strA2.length() != 0) {
                RelativeLayout relativeLayout2 = eVar.g;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar2 = this.b;
                if (oVar2 != null && (uVar = oVar2.w) != null && (lVar2 = uVar.Q) != null) {
                    strA = lVar2.a();
                }
                ViewCompat.setAccessibilityDelegate(relativeLayout2, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(strA));
            }
            com.onetrust.otpublishers.headless.databinding.e eVar2 = this.a;
            C c2 = this.b.k;
            TextView textView3 = eVar2.d;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView3, c2, null, oTConfiguration, false, 2);
            ImageView imageView2 = eVar2.b;
            Intrinsics.checkNotNullExpressionValue(imageView2, "gvShowMore");
            String str = this.b.x;
            Intrinsics.checkNotNullParameter(imageView2, "<this>");
            if (str != null && str.length() != 0) {
                imageView2.setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
            }
            View view2 = eVar2.e;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(view2, this.b.e);
            a(lVar);
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            aVar.e.invoke(lVar.a);
        }

        public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar) {
            SwitchCompat switchCompat = this.a.c;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = lVar.c.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                a(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                a(false);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.p$a$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    p.a.a(this.f$0, lVar, compoundButton, z);
                }
            });
            switchCompat.setContentDescription(this.b.r);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(lVar, "$item");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            aVar.d.invoke(lVar.a, Boolean.valueOf(z));
            aVar.a(z);
        }

        public final void a(boolean z) {
            String str;
            SwitchCompat switchCompat = this.a.c;
            if (z) {
                str = this.b.g;
            } else {
                str = this.b.h;
            }
            Intrinsics.checkNotNull(switchCompat);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.l.a(switchCompat, this.b.f, str);
        }
    }
}
