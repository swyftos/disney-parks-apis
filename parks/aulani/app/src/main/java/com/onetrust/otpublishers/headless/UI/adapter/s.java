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
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.fragment.A;
import com.onetrust.otpublishers.headless.UI.fragment.B;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class s extends ListAdapter<com.onetrust.otpublishers.headless.UI.DataModels.j, a> {
    public final com.onetrust.otpublishers.headless.UI.DataModels.m a;
    public final OTConfiguration b;
    public final boolean c;
    public final A d;
    public final B e;
    public LayoutInflater f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(com.onetrust.otpublishers.headless.UI.DataModels.m mVar, OTConfiguration oTConfiguration, boolean z, A a2, B b) {
        super(new p());
        Intrinsics.checkNotNullParameter(mVar, "vendorListData");
        Intrinsics.checkNotNullParameter(a2, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(b, "onItemClicked");
        this.a = mVar;
        this.b = oTConfiguration;
        this.c = z;
        this.d = a2;
        this.e = b;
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
        aVar.a((com.onetrust.otpublishers.headless.UI.DataModels.j) CollectionsKt.getOrNull(currentList, i), i == super.getItemCount());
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

    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.e a;
        public final com.onetrust.otpublishers.headless.UI.DataModels.m b;
        public final OTConfiguration c;
        public final boolean d;
        public final A e;
        public final B f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.e eVar, com.onetrust.otpublishers.headless.UI.DataModels.m mVar, OTConfiguration oTConfiguration, boolean z, A a, B b) {
            super(eVar.a);
            Intrinsics.checkNotNullParameter(eVar, "binding");
            Intrinsics.checkNotNullParameter(mVar, "vendorListData");
            Intrinsics.checkNotNullParameter(a, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(b, "onItemClicked");
            this.a = eVar;
            this.b = mVar;
            this.c = oTConfiguration;
            this.d = z;
            this.e = a;
            this.f = b;
        }

        public final void a(final com.onetrust.otpublishers.headless.UI.DataModels.j jVar, boolean z) {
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
            if (z || jVar == null) {
                TextView textView2 = this.a.f;
                u uVar3 = this.b.w;
                if (uVar3 == null || !uVar3.j) {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
                C c = uVar3.A;
                Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
                textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
                Intrinsics.checkNotNull(textView2);
                com.onetrust.otpublishers.headless.UI.extensions.m.d(textView2, c.a.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
                Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.extensions.m.a(textView2, iVar, this.c);
                textView2.setTextAlignment(I.b(textView2.getContext()) ? 6 : 4);
                return;
            }
            ImageView imageView = eVar.b;
            Intrinsics.checkNotNullExpressionValue(imageView, "gvShowMore");
            imageView.setVisibility(0);
            eVar.d.setText(jVar.b);
            eVar.d.setLabelFor(R.id.switchButton);
            String str = null;
            eVar.g.setOnClickListener(null);
            eVar.g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.s$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    s.a.a(this.f$0, jVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar = this.b;
            String str2 = (mVar == null || (uVar2 = mVar.w) == null) ? null : uVar2.y;
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout2 = eVar.g;
                com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = this.b;
                if (mVar2 != null && (uVar = mVar2.w) != null) {
                    str = uVar.y;
                }
                ViewCompat.setAccessibilityDelegate(relativeLayout2, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
            }
            com.onetrust.otpublishers.headless.databinding.e eVar2 = this.a;
            C c2 = this.b.k;
            TextView textView3 = eVar2.d;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView3, c2, null, oTConfiguration, false, 2);
            ImageView imageView2 = eVar2.b;
            Intrinsics.checkNotNullExpressionValue(imageView2, "gvShowMore");
            String str3 = this.b.x;
            Intrinsics.checkNotNullParameter(imageView2, "<this>");
            if (str3 != null && str3.length() != 0) {
                imageView2.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
            View view2 = eVar2.e;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.UI.extensions.n.a(this.b.e, view2);
            a(jVar);
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.j jVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            aVar.f.invoke(jVar.a);
        }

        public final void a(final com.onetrust.otpublishers.headless.UI.DataModels.j jVar) {
            SwitchCompat switchCompat = this.a.c;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = jVar.c.ordinal();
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
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.s$a$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    s.a.a(this.f$0, jVar, compoundButton, z);
                }
            });
            switchCompat.setContentDescription(this.b.r);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final void a(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.j jVar, CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(jVar, "$item");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            aVar.e.invoke(jVar.a, Boolean.valueOf(z));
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
            com.onetrust.otpublishers.headless.UI.extensions.l.a(switchCompat, this.b.f, str);
        }
    }
}
