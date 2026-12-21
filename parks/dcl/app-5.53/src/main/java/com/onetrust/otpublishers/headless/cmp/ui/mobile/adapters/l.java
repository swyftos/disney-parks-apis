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
import androidx.viewbinding.ViewBindings;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.y;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class l extends ListAdapter<com.onetrust.otpublishers.headless.cmp.ui.datamodels.l, a> {
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o a;
    public final OTConfiguration b;
    public final x c;
    public final y d;
    public LayoutInflater e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, OTConfiguration oTConfiguration, x xVar, y yVar) {
        super(new n());
        Intrinsics.checkNotNullParameter(oVar, "vendorListData");
        Intrinsics.checkNotNullParameter(xVar, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(yVar, "onItemClicked");
        this.a = oVar;
        this.b = oTConfiguration;
        this.c = xVar;
        this.d = yVar;
    }

    public final int getItemCount() {
        return getCurrentList().size() + 1;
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
        aVar.a((com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) CollectionsKt.getOrNull(currentList, i), i == getCurrentList().size());
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        SwitchCompat switchCompatFindChildViewById;
        View viewFindChildViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        LayoutInflater layoutInflater = this.e;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(R$layout.ot_vendors_list_item, viewGroup, false);
        int i2 = R$id.legit_int_switchButton;
        SwitchCompat switchCompatFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, i2);
        if (switchCompatFindChildViewById2 != null) {
            i2 = R$id.show_more;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i2);
            if (imageView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R$id.switchButton))) != null) {
                i2 = R$id.vendor_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                if (textView != null) {
                    i2 = R$id.vendors_privacy_notice;
                    if (((TextView) ViewBindings.findChildViewById(viewInflate, i2)) != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R$id.view3))) != null) {
                        i2 = R$id.view_powered_by_logo;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                        if (textView2 != null) {
                            i2 = R$id.vl_items;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i2);
                            if (relativeLayout != null) {
                                com.onetrust.otpublishers.headless.databinding.h hVar = new com.onetrust.otpublishers.headless.databinding.h((RelativeLayout) viewInflate, switchCompatFindChildViewById2, imageView, switchCompatFindChildViewById, textView, viewFindChildViewById, textView2, relativeLayout);
                                Intrinsics.checkNotNullExpressionValue(hVar, "inflate(...)");
                                return new a(hVar, this.a, this.b, this.c, this.d);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    @SourceDebugExtension({"SMAP\nOTVendorAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTVendorAdapter$VendorViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,152:1\n262#2,2:153\n262#2,2:155\n262#2,2:157\n262#2,2:159\n262#2,2:161\n262#2,2:163\n262#2,2:165\n262#2,2:167\n*S KotlinDebug\n*F\n+ 1 OTVendorAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTVendorAdapter$VendorViewHolder\n*L\n65#1:153,2\n66#1:155,2\n67#1:157,2\n68#1:159,2\n69#1:161,2\n78#1:163,2\n94#1:165,2\n126#1:167,2\n*E\n"})
    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.h a;
        public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o b;
        public final OTConfiguration c;
        public final x d;
        public final y e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.h hVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, OTConfiguration oTConfiguration, x xVar, y yVar) {
            super(hVar.a);
            Intrinsics.checkNotNullParameter(hVar, "binding");
            Intrinsics.checkNotNullParameter(oVar, "vendorListData");
            Intrinsics.checkNotNullParameter(xVar, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(yVar, "onItemClicked");
            this.a = hVar;
            this.b = oVar;
            this.c = oTConfiguration;
            this.d = xVar;
            this.e = yVar;
        }

        public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, boolean z) {
            u uVar;
            u uVar2;
            com.onetrust.otpublishers.headless.databinding.h hVar = this.a;
            RelativeLayout relativeLayout = hVar.h;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "vlItems");
            relativeLayout.setVisibility(!z ? 0 : 8);
            View view = hVar.f;
            Intrinsics.checkNotNullExpressionValue(view, "view3");
            view.setVisibility(!z ? 0 : 8);
            SwitchCompat switchCompat = hVar.d;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "switchButton");
            switchCompat.setVisibility(!z ? 0 : 8);
            SwitchCompat switchCompat2 = hVar.b;
            Intrinsics.checkNotNullExpressionValue(switchCompat2, "legitIntSwitchButton");
            switchCompat2.setVisibility(!z ? 0 : 8);
            TextView textView = hVar.g;
            Intrinsics.checkNotNullExpressionValue(textView, "viewPoweredByLogo");
            textView.setVisibility(z ? 0 : 8);
            if (z || lVar == null) {
                TextView textView2 = this.a.g;
                u uVar3 = this.b.w;
                if (uVar3 == null || !uVar3.i) {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
                C c = uVar3.y;
                Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
                textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, c.c));
                Intrinsics.checkNotNull(textView2);
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.d(textView2, c.a.b);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
                Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView2, iVar, this.c);
                textView2.setTextAlignment(com.onetrust.otpublishers.headless.Internal.Helper.k.a(textView2.getContext()) ? 6 : 4);
                return;
            }
            hVar.e.setText(lVar.b);
            hVar.e.setLabelFor(R$id.switchButton);
            SwitchCompat switchCompat3 = hVar.b;
            Intrinsics.checkNotNullExpressionValue(switchCompat3, "legitIntSwitchButton");
            switchCompat3.setVisibility(8);
            String str = null;
            hVar.h.setOnClickListener(null);
            hVar.h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.l$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    l.a.a(this.f$0, lVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar = this.b;
            String str2 = (oVar == null || (uVar2 = oVar.w) == null) ? null : uVar2.w;
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout2 = hVar.h;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar2 = this.b;
                if (oVar2 != null && (uVar = oVar2.w) != null) {
                    str = uVar.w;
                }
                ViewCompat.setAccessibilityDelegate(relativeLayout2, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
            }
            com.onetrust.otpublishers.headless.databinding.h hVar2 = this.a;
            C c2 = this.b.k;
            TextView textView3 = hVar2.e;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView3, c2, null, oTConfiguration, false, 2);
            ImageView imageView = hVar2.c;
            Intrinsics.checkNotNullExpressionValue(imageView, "showMore");
            String str3 = this.b.x;
            Intrinsics.checkNotNullParameter(imageView, "<this>");
            if (str3 != null && str3.length() != 0) {
                imageView.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
            View view2 = hVar2.f;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(view2, this.b.e);
            a(lVar);
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            aVar.e.invoke(lVar.a);
        }

        public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar) {
            SwitchCompat switchCompat = this.a.d;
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
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.l$a$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    l.a.a(this.f$0, lVar, compoundButton, z);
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
            SwitchCompat switchCompat = this.a.d;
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
