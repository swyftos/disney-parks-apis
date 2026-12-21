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
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.B;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class o extends ListAdapter<com.onetrust.otpublishers.headless.cmp.ui.datamodels.l, a> {
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o a;
    public final OTConfiguration b;
    public final boolean c;
    public final B d;
    public final C e;
    public LayoutInflater f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, OTConfiguration oTConfiguration, boolean z, B b, C c) {
        super(new n());
        Intrinsics.checkNotNullParameter(oVar, "vendorListData");
        Intrinsics.checkNotNullParameter(b, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(c, "onItemClicked");
        this.a = oVar;
        this.b = oTConfiguration;
        this.c = z;
        this.d = b;
        this.e = c;
    }

    public final int getItemCount() {
        return super.getItemCount() + 1;
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.Adapter*/.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.f = layoutInflaterFrom;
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
        LayoutInflater layoutInflater = this.f;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        com.onetrust.otpublishers.headless.databinding.e eVarA = com.onetrust.otpublishers.headless.databinding.e.a(layoutInflater, viewGroup);
        Intrinsics.checkNotNullExpressionValue(eVarA, "inflate(...)");
        return new a(eVarA, this.a, this.b, this.c, this.d, this.e);
    }

    @SourceDebugExtension({"SMAP\nOTVendorGeneralAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorGeneralAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTVendorGeneralAdapter$VendorViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,157:1\n262#2,2:158\n262#2,2:160\n262#2,2:162\n262#2,2:164\n262#2,2:166\n262#2,2:168\n262#2,2:170\n*S KotlinDebug\n*F\n+ 1 OTVendorGeneralAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTVendorGeneralAdapter$VendorViewHolder\n*L\n68#1:158,2\n69#1:160,2\n70#1:162,2\n71#1:164,2\n76#1:166,2\n96#1:168,2\n130#1:170,2\n*E\n"})
    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.e a;
        public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o b;
        public final OTConfiguration c;
        public final boolean d;
        public final B e;
        public final C f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.e eVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, OTConfiguration oTConfiguration, boolean z, B b, C c) {
            super(eVar.a);
            Intrinsics.checkNotNullParameter(eVar, "binding");
            Intrinsics.checkNotNullParameter(oVar, "vendorListData");
            Intrinsics.checkNotNullParameter(b, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(c, "onItemClicked");
            this.a = eVar;
            this.b = oVar;
            this.c = oTConfiguration;
            this.d = z;
            this.e = b;
            this.f = c;
        }

        public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, boolean z) {
            u uVar;
            u uVar2;
            com.onetrust.otpublishers.headless.databinding.e eVar = this.a;
            RelativeLayout relativeLayout = eVar.g;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "vlItems");
            relativeLayout.setVisibility(!z ? 0 : 8);
            View view = eVar.e;
            Intrinsics.checkNotNullExpressionValue(view, "view3");
            view.setVisibility(!z ? 0 : 8);
            SwitchCompat switchCompat = eVar.c;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "switchButton");
            switchCompat.setVisibility((z || !this.d) ? 8 : 0);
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = uVar3.y;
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
            String str = null;
            eVar.g.setOnClickListener(null);
            eVar.g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    o.a.a(this.f$0, lVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar = this.b;
            String str2 = (oVar == null || (uVar2 = oVar.w) == null) ? null : uVar2.w;
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout2 = eVar.g;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar2 = this.b;
                if (oVar2 != null && (uVar = oVar2.w) != null) {
                    str = uVar.w;
                }
                ViewCompat.setAccessibilityDelegate(relativeLayout2, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
            }
            com.onetrust.otpublishers.headless.databinding.e eVar2 = this.a;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2 = this.b.k;
            TextView textView3 = eVar2.d;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView3, c2, null, oTConfiguration, false, 2);
            ImageView imageView2 = eVar2.b;
            Intrinsics.checkNotNullExpressionValue(imageView2, "gvShowMore");
            String str3 = this.b.x;
            Intrinsics.checkNotNullParameter(imageView2, "<this>");
            if (str3 != null && str3.length() != 0) {
                imageView2.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
            View view2 = eVar2.e;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(view2, this.b.e);
            a(lVar);
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            aVar.f.invoke(lVar.a);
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
            } else if (iOrdinal == 2) {
                Intrinsics.checkNotNull(switchCompat);
                switchCompat.setVisibility(8);
            } else if (iOrdinal == 3) {
                switchCompat.setChecked(true);
                a(true);
                switchCompat.setEnabled(false);
                switchCompat.setAlpha(0.5f);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o$a$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    o.a.a(this.f$0, lVar, compoundButton, z);
                }
            });
            switchCompat.setContentDescription(this.b.r);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(lVar, "$item");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            aVar.e.invoke(lVar.a, Boolean.valueOf(z));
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
