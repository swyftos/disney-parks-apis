package com.onetrust.otpublishers.headless.UI.adapter;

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
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.fragment.x2;
import com.onetrust.otpublishers.headless.UI.fragment.y2;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends androidx.recyclerview.widget.r<com.onetrust.otpublishers.headless.UI.DataModels.j, a> {

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.DataModels.m a;

    @Nullable
    public final OTConfiguration b;

    @NotNull
    public final x2 c;

    @NotNull
    public final y2 d;
    public LayoutInflater e;

    @SourceDebugExtension({"SMAP\nOTVendorAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorAdapter.kt\ncom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,146:1\n262#2,2:147\n262#2,2:149\n262#2,2:151\n262#2,2:153\n262#2,2:155\n262#2,2:157\n262#2,2:159\n262#2,2:161\n*S KotlinDebug\n*F\n+ 1 OTVendorAdapter.kt\ncom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder\n*L\n59#1:147,2\n60#1:149,2\n61#1:151,2\n62#1:153,2\n63#1:155,2\n72#1:157,2\n88#1:159,2\n120#1:161,2\n*E\n"})
    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final com.onetrust.otpublishers.headless.databinding.h a;

        @NotNull
        public final com.onetrust.otpublishers.headless.UI.DataModels.m b;

        @Nullable
        public final OTConfiguration c;

        @NotNull
        public final x2 d;

        @NotNull
        public final y2 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull com.onetrust.otpublishers.headless.databinding.h hVar, @NotNull com.onetrust.otpublishers.headless.UI.DataModels.m mVar, @Nullable OTConfiguration oTConfiguration, @NotNull x2 x2Var, @NotNull y2 y2Var) {
            super(hVar.a);
            Intrinsics.checkNotNullParameter(hVar, "binding");
            Intrinsics.checkNotNullParameter(mVar, "vendorListData");
            Intrinsics.checkNotNullParameter(x2Var, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(y2Var, "onItemClicked");
            this.a = hVar;
            this.b = mVar;
            this.c = oTConfiguration;
            this.d = x2Var;
            this.e = y2Var;
        }

        public static final void e(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.j jVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            aVar.e.invoke(jVar.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final void f(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.j jVar, CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(jVar, "$item");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            aVar.d.invoke(jVar.a, Boolean.valueOf(z));
            aVar.g(z);
        }

        public final void c(final com.onetrust.otpublishers.headless.UI.DataModels.j jVar) {
            SwitchCompat switchCompat = this.a.d;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = jVar.c.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                g(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                g(false);
            } else if (iOrdinal == 2) {
                Intrinsics.checkNotNull(switchCompat);
                switchCompat.setVisibility(8);
            } else if (iOrdinal == 3) {
                switchCompat.setChecked(true);
                g(true);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.h0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    i0.a.f(this.a, jVar, compoundButton, z);
                }
            });
            switchCompat.setContentDescription(this.b.r);
        }

        public final void d(@Nullable final com.onetrust.otpublishers.headless.UI.DataModels.j jVar, boolean z) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2;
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
            if (z || jVar == null) {
                TextView textView2 = this.a.g;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.b.w;
                if (zVar3 == null || !zVar3.j) {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar3.A;
                Intrinsics.checkNotNullExpressionValue(cVar, "getSummaryTitleDescriptionTextProperty(...)");
                textView2.setTextColor(Color.parseColor(cVar.c));
                Intrinsics.checkNotNull(textView2);
                com.onetrust.otpublishers.headless.UI.extensions.n.j(textView2, cVar.a.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
                Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.extensions.n.d(textView2, nVar, this.c);
                textView2.setTextAlignment(com.onetrust.otpublishers.headless.Internal.Helper.j.e(textView2.getContext()) ? 6 : 4);
                return;
            }
            hVar.e.setText(jVar.b);
            hVar.e.setLabelFor(mi0.d.switchButton);
            SwitchCompat switchCompat3 = hVar.b;
            Intrinsics.checkNotNullExpressionValue(switchCompat3, "legitIntSwitchButton");
            switchCompat3.setVisibility(8);
            String str = null;
            hVar.h.setOnClickListener(null);
            hVar.h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    i0.a.e(this.a, jVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar = this.b;
            String str2 = (mVar == null || (zVar2 = mVar.w) == null) ? null : zVar2.y;
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout2 = hVar.h;
                com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = this.b;
                if (mVar2 != null && (zVar = mVar2.w) != null) {
                    str = zVar.y;
                }
                androidx.core.view.r0.n0(relativeLayout2, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
            }
            com.onetrust.otpublishers.headless.databinding.h hVar2 = this.a;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.b.k;
            TextView textView3 = hVar2.e;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.UI.extensions.n.b(textView3, cVar2, null, oTConfiguration, false, 2);
            ImageView imageView = hVar2.c;
            Intrinsics.checkNotNullExpressionValue(imageView, "showMore");
            String str3 = this.b.x;
            Intrinsics.checkNotNullParameter(imageView, "<this>");
            if (str3 != null && str3.length() != 0) {
                imageView.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
            View view2 = hVar2.f;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.UI.extensions.o.a(this.b.e, view2);
            c(jVar);
        }

        public final void g(boolean z) {
            SwitchCompat switchCompat = this.a.d;
            String str = z ? this.b.g : this.b.h;
            Intrinsics.checkNotNull(switchCompat);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(switchCompat, this.b.f, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(@NotNull com.onetrust.otpublishers.headless.UI.DataModels.m mVar, @Nullable OTConfiguration oTConfiguration, @NotNull x2 x2Var, @NotNull y2 y2Var) {
        super(new k0());
        Intrinsics.checkNotNullParameter(mVar, "vendorListData");
        Intrinsics.checkNotNullParameter(x2Var, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(y2Var, "onItemClicked");
        this.a = mVar;
        this.b = oTConfiguration;
        this.c = x2Var;
        this.d = y2Var;
    }

    public final int getItemCount() {
        return getCurrentList().size() + 1;
    }

    public final void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.e = layoutInflaterFrom;
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar = (a) g0Var;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        aVar.d((com.onetrust.otpublishers.headless.UI.DataModels.j) CollectionsKt.getOrNull(currentList, i), i == getCurrentList().size());
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        SwitchCompat switchCompatA;
        View viewA;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        LayoutInflater layoutInflater = this.e;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(mi0.e.ot_vendors_list_item, viewGroup, false);
        int i2 = mi0.d.legit_int_switchButton;
        SwitchCompat switchCompatA2 = z9.b.a(viewInflate, i2);
        if (switchCompatA2 != null) {
            i2 = mi0.d.show_more;
            ImageView imageView = (ImageView) z9.b.a(viewInflate, i2);
            if (imageView != null && (switchCompatA = z9.b.a(viewInflate, (i2 = mi0.d.switchButton))) != null) {
                i2 = mi0.d.vendor_name;
                TextView textView = (TextView) z9.b.a(viewInflate, i2);
                if (textView != null) {
                    i2 = mi0.d.vendors_privacy_notice;
                    if (((TextView) z9.b.a(viewInflate, i2)) != null && (viewA = z9.b.a(viewInflate, (i2 = mi0.d.view3))) != null) {
                        i2 = mi0.d.view_powered_by_logo;
                        TextView textView2 = (TextView) z9.b.a(viewInflate, i2);
                        if (textView2 != null) {
                            i2 = mi0.d.vl_items;
                            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(viewInflate, i2);
                            if (relativeLayout != null) {
                                com.onetrust.otpublishers.headless.databinding.h hVar = new com.onetrust.otpublishers.headless.databinding.h((RelativeLayout) viewInflate, switchCompatA2, imageView, switchCompatA, textView, viewA, textView2, relativeLayout);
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
}
