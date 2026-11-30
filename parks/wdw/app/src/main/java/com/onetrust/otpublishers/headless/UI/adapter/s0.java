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
import com.onetrust.otpublishers.headless.UI.fragment.a3;
import com.onetrust.otpublishers.headless.UI.fragment.z2;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends androidx.recyclerview.widget.r<com.onetrust.otpublishers.headless.UI.DataModels.j, a> {

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.DataModels.m a;

    @Nullable
    public final OTConfiguration b;

    @NotNull
    public final z2 c;

    @NotNull
    public final a3 d;
    public LayoutInflater e;

    @SourceDebugExtension({"SMAP\nOTVendorGoogleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorGoogleAdapter.kt\ncom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter$VendorViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,144:1\n262#2,2:145\n262#2,2:147\n262#2,2:149\n262#2,2:151\n262#2,2:153\n262#2,2:155\n*S KotlinDebug\n*F\n+ 1 OTVendorGoogleAdapter.kt\ncom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter$VendorViewHolder\n*L\n60#1:145,2\n61#1:147,2\n62#1:149,2\n63#1:151,2\n68#1:153,2\n88#1:155,2\n*E\n"})
    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final com.onetrust.otpublishers.headless.databinding.e a;

        @NotNull
        public final com.onetrust.otpublishers.headless.UI.DataModels.m b;

        @Nullable
        public final OTConfiguration c;

        @NotNull
        public final z2 d;

        @NotNull
        public final a3 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull com.onetrust.otpublishers.headless.databinding.e eVar, @NotNull com.onetrust.otpublishers.headless.UI.DataModels.m mVar, @Nullable OTConfiguration oTConfiguration, @NotNull z2 z2Var, @NotNull a3 a3Var) {
            super(eVar.a);
            Intrinsics.checkNotNullParameter(eVar, "binding");
            Intrinsics.checkNotNullParameter(mVar, "vendorListData");
            Intrinsics.checkNotNullParameter(z2Var, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(a3Var, "onItemClicked");
            this.a = eVar;
            this.b = mVar;
            this.c = oTConfiguration;
            this.d = z2Var;
            this.e = a3Var;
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
            SwitchCompat switchCompat = this.a.c;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = jVar.c.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                g(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                g(false);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.r0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    s0.a.f(this.a, jVar, compoundButton, z);
                }
            });
            switchCompat.setContentDescription(this.b.r);
        }

        public final void d(@Nullable final com.onetrust.otpublishers.headless.UI.DataModels.j jVar, boolean z) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
            com.onetrust.otpublishers.headless.UI.UIProperty.q qVar;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2;
            com.onetrust.otpublishers.headless.UI.UIProperty.q qVar2;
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
            if (z || jVar == null) {
                TextView textView2 = this.a.f;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.b.w;
                if (zVar3 == null || !zVar3.j) {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar3.A;
                Intrinsics.checkNotNullExpressionValue(cVar, "getSummaryTitleDescriptionTextProperty(...)");
                textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, cVar.c));
                Intrinsics.checkNotNull(textView2);
                com.onetrust.otpublishers.headless.UI.extensions.n.j(textView2, cVar.a.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
                Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.extensions.n.d(textView2, nVar, this.c);
                textView2.setTextAlignment(com.onetrust.otpublishers.headless.Internal.Helper.j.e(textView2.getContext()) ? 6 : 4);
                return;
            }
            ImageView imageView = eVar.b;
            Intrinsics.checkNotNullExpressionValue(imageView, "gvShowMore");
            imageView.setVisibility(0);
            eVar.d.setText(jVar.b);
            eVar.d.setLabelFor(mi0.d.switchButton);
            String strA = null;
            eVar.g.setOnClickListener(null);
            eVar.g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    s0.a.e(this.a, jVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar = this.b;
            String strA2 = (mVar == null || (zVar2 = mVar.w) == null || (qVar2 = zVar2.S) == null) ? null : qVar2.a();
            if (strA2 != null && strA2.length() != 0) {
                RelativeLayout relativeLayout2 = eVar.g;
                com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = this.b;
                if (mVar2 != null && (zVar = mVar2.w) != null && (qVar = zVar.S) != null) {
                    strA = qVar.a();
                }
                androidx.core.view.r0.n0(relativeLayout2, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(strA));
            }
            com.onetrust.otpublishers.headless.databinding.e eVar2 = this.a;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.b.k;
            TextView textView3 = eVar2.d;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.UI.extensions.n.b(textView3, cVar2, null, oTConfiguration, false, 2);
            ImageView imageView2 = eVar2.b;
            Intrinsics.checkNotNullExpressionValue(imageView2, "gvShowMore");
            String str = this.b.x;
            Intrinsics.checkNotNullParameter(imageView2, "<this>");
            if (str != null && str.length() != 0) {
                imageView2.setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
            }
            View view2 = eVar2.e;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.UI.extensions.o.a(this.b.e, view2);
            c(jVar);
        }

        public final void g(boolean z) {
            SwitchCompat switchCompat = this.a.c;
            String str = z ? this.b.g : this.b.h;
            Intrinsics.checkNotNull(switchCompat);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(switchCompat, this.b.f, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull com.onetrust.otpublishers.headless.UI.DataModels.m mVar, @Nullable OTConfiguration oTConfiguration, @NotNull z2 z2Var, @NotNull a3 a3Var) {
        super(new k0());
        Intrinsics.checkNotNullParameter(mVar, "vendorListData");
        Intrinsics.checkNotNullParameter(z2Var, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(a3Var, "onItemClicked");
        this.a = mVar;
        this.b = oTConfiguration;
        this.c = z2Var;
        this.d = a3Var;
    }

    public final int getItemCount() {
        return super.getItemCount() + 1;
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
        aVar.d((com.onetrust.otpublishers.headless.UI.DataModels.j) CollectionsKt.getOrNull(currentList, i), i == super.getItemCount());
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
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
}
