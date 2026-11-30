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
import androidx.viewbinding.ViewBindings;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.fragment.w;
import com.onetrust.otpublishers.headless.UI.fragment.x;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class n extends ListAdapter<com.onetrust.otpublishers.headless.UI.DataModels.j, a> {
    public final com.onetrust.otpublishers.headless.UI.DataModels.m a;
    public final OTConfiguration b;
    public final w c;
    public final x d;
    public LayoutInflater e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(com.onetrust.otpublishers.headless.UI.DataModels.m mVar, OTConfiguration oTConfiguration, w wVar, x xVar) {
        super(new p());
        Intrinsics.checkNotNullParameter(mVar, "vendorListData");
        Intrinsics.checkNotNullParameter(wVar, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(xVar, "onItemClicked");
        this.a = mVar;
        this.b = oTConfiguration;
        this.c = wVar;
        this.d = xVar;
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
        aVar.a((com.onetrust.otpublishers.headless.UI.DataModels.j) CollectionsKt.getOrNull(currentList, i), i == getCurrentList().size());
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
        View viewInflate = layoutInflater.inflate(R.layout.ot_vendors_list_item, viewGroup, false);
        int i2 = R.id.legit_int_switchButton;
        SwitchCompat switchCompatFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, i2);
        if (switchCompatFindChildViewById2 != null) {
            i2 = R.id.show_more;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i2);
            if (imageView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R.id.switchButton))) != null) {
                i2 = R.id.vendor_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                if (textView != null) {
                    i2 = R.id.vendors_privacy_notice;
                    if (((TextView) ViewBindings.findChildViewById(viewInflate, i2)) != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R.id.view3))) != null) {
                        i2 = R.id.view_powered_by_logo;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                        if (textView2 != null) {
                            i2 = R.id.vl_items;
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

    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.h a;
        public final com.onetrust.otpublishers.headless.UI.DataModels.m b;
        public final OTConfiguration c;
        public final w d;
        public final x e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.h hVar, com.onetrust.otpublishers.headless.UI.DataModels.m mVar, OTConfiguration oTConfiguration, w wVar, x xVar) {
            super(hVar.a);
            Intrinsics.checkNotNullParameter(hVar, "binding");
            Intrinsics.checkNotNullParameter(mVar, "vendorListData");
            Intrinsics.checkNotNullParameter(wVar, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(xVar, "onItemClicked");
            this.a = hVar;
            this.b = mVar;
            this.c = oTConfiguration;
            this.d = wVar;
            this.e = xVar;
        }

        public final void a(final com.onetrust.otpublishers.headless.UI.DataModels.j jVar, boolean z) {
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
            if (z || jVar == null) {
                TextView textView2 = this.a.g;
                u uVar3 = this.b.w;
                if (uVar3 == null || !uVar3.j) {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
                C c = uVar3.A;
                Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
                textView2.setTextColor(Color.parseColor(c.c));
                Intrinsics.checkNotNull(textView2);
                com.onetrust.otpublishers.headless.UI.extensions.m.d(textView2, c.a.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
                Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.extensions.m.a(textView2, iVar, this.c);
                textView2.setTextAlignment(I.b(textView2.getContext()) ? 6 : 4);
                return;
            }
            hVar.e.setText(jVar.b);
            hVar.e.setLabelFor(R.id.switchButton);
            SwitchCompat switchCompat3 = hVar.b;
            Intrinsics.checkNotNullExpressionValue(switchCompat3, "legitIntSwitchButton");
            switchCompat3.setVisibility(8);
            String str = null;
            hVar.h.setOnClickListener(null);
            hVar.h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.n$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    n.a.a(this.f$0, jVar, view2);
                }
            });
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar = this.b;
            String str2 = (mVar == null || (uVar2 = mVar.w) == null) ? null : uVar2.y;
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout2 = hVar.h;
                com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = this.b;
                if (mVar2 != null && (uVar = mVar2.w) != null) {
                    str = uVar.y;
                }
                ViewCompat.setAccessibilityDelegate(relativeLayout2, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
            }
            com.onetrust.otpublishers.headless.databinding.h hVar2 = this.a;
            C c2 = this.b.k;
            TextView textView3 = hVar2.e;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView3);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView3, c2, null, oTConfiguration, false, 2);
            ImageView imageView = hVar2.c;
            Intrinsics.checkNotNullExpressionValue(imageView, "showMore");
            String str3 = this.b.x;
            Intrinsics.checkNotNullParameter(imageView, "<this>");
            if (str3 != null && str3.length() != 0) {
                imageView.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
            View view2 = hVar2.f;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.UI.extensions.n.a(this.b.e, view2);
            a(jVar);
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.j jVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            aVar.e.invoke(jVar.a);
        }

        public final void a(final com.onetrust.otpublishers.headless.UI.DataModels.j jVar) {
            SwitchCompat switchCompat = this.a.d;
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
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.n$a$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
                    n.a.a(this.f$0, jVar, compoundButton, z);
                }
            });
            switchCompat.setContentDescription(this.b.r);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final void a(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.j jVar, CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(jVar, "$item");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            aVar.d.invoke(jVar.a, Boolean.valueOf(z));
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
            com.onetrust.otpublishers.headless.UI.extensions.l.a(switchCompat, this.b.f, str);
        }
    }
}
