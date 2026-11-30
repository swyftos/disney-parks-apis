package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.fragment.C0216l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f extends ListAdapter<com.onetrust.otpublishers.headless.UI.DataModels.f, a> {
    public final com.onetrust.otpublishers.headless.UI.DataModels.h a;
    public final OTConfiguration b;
    public final String c;
    public final String d;
    public final String e;
    public final C0216l f;
    public final com.onetrust.otpublishers.headless.UI.fragment.m g;
    public LayoutInflater h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.onetrust.otpublishers.headless.UI.DataModels.h hVar, OTConfiguration oTConfiguration, String str, String str2, String str3, C0216l c0216l, com.onetrust.otpublishers.headless.UI.fragment.m mVar) {
        super(new g());
        Intrinsics.checkNotNullParameter(hVar, "sdkListData");
        Intrinsics.checkNotNullParameter(c0216l, "onItemCheckedChange");
        Intrinsics.checkNotNullParameter(mVar, "isAlwaysActiveGroup");
        this.a = hVar;
        this.b = oTConfiguration;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = c0216l;
        this.g = mVar;
    }

    public final int getItemCount() {
        return getCurrentList().size() + 1;
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.Adapter*/.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.h = layoutInflaterFrom;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        aVar.a((com.onetrust.otpublishers.headless.UI.DataModels.f) CollectionsKt.getOrNull(currentList, i), i == getCurrentList().size());
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        SwitchCompat switchCompatFindChildViewById;
        View viewFindChildViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        LayoutInflater layoutInflater = this.h;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.ot_sdk_list_item, viewGroup, false);
        int i2 = R.id.alwaysActiveTextSdk;
        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
        if (textView != null) {
            i2 = R.id.item_layout;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i2);
            if (relativeLayout != null) {
                i2 = R.id.ot_sdk_list_user_choice;
                if (((FrameLayout) ViewBindings.findChildViewById(viewInflate, i2)) != null) {
                    i2 = R.id.sdk_description;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                    if (textView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate;
                        i2 = R.id.sdk_name;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                        if (textView3 != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R.id.switchButton))) != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R.id.view3))) != null) {
                            i2 = R.id.view_powered_by_logo;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                            if (textView4 != null) {
                                com.onetrust.otpublishers.headless.databinding.f fVar = new com.onetrust.otpublishers.headless.databinding.f(relativeLayout2, textView, relativeLayout, textView2, textView3, switchCompatFindChildViewById, viewFindChildViewById, textView4);
                                Intrinsics.checkNotNullExpressionValue(fVar, "inflate(...)");
                                return new a(fVar, this.a, this.b, this.c, this.d, this.e, this.f, this.g);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.f a;
        public final com.onetrust.otpublishers.headless.UI.DataModels.h b;
        public final OTConfiguration c;
        public final String d;
        public final String e;
        public final String f;
        public final C0216l g;
        public final com.onetrust.otpublishers.headless.UI.fragment.m h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.f fVar, com.onetrust.otpublishers.headless.UI.DataModels.h hVar, OTConfiguration oTConfiguration, String str, String str2, String str3, C0216l c0216l, com.onetrust.otpublishers.headless.UI.fragment.m mVar) {
            super(fVar.a);
            Intrinsics.checkNotNullParameter(fVar, "binding");
            Intrinsics.checkNotNullParameter(hVar, "sdkListData");
            Intrinsics.checkNotNullParameter(c0216l, "onItemCheckedChange");
            Intrinsics.checkNotNullParameter(mVar, "isAlwaysActiveGroup");
            this.a = fVar;
            this.b = hVar;
            this.c = oTConfiguration;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = c0216l;
            this.h = mVar;
        }

        public final void a(com.onetrust.otpublishers.headless.UI.DataModels.f fVar, boolean z) {
            int i;
            com.onetrust.otpublishers.headless.databinding.f fVar2 = this.a;
            RelativeLayout relativeLayout = fVar2.c;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "itemLayout");
            relativeLayout.setVisibility(!z ? 0 : 8);
            TextView textView = fVar2.h;
            Intrinsics.checkNotNullExpressionValue(textView, "viewPoweredByLogo");
            textView.setVisibility(z ? 0 : 8);
            View view = fVar2.g;
            Intrinsics.checkNotNullExpressionValue(view, "view3");
            view.setVisibility(!z ? 0 : 8);
            if (z || fVar == null) {
                SwitchCompat switchCompat = fVar2.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat, "switchButton");
                switchCompat.setVisibility(!z ? 0 : 8);
                TextView textView2 = fVar2.b;
                Intrinsics.checkNotNullExpressionValue(textView2, "alwaysActiveTextSdk");
                textView2.setVisibility(z ? 8 : 0);
                TextView textView3 = this.a.h;
                u uVar = this.b.p;
                if (uVar == null || !uVar.j) {
                    Intrinsics.checkNotNull(textView3);
                    textView3.setVisibility(8);
                    return;
                }
                C c = uVar.A;
                Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
                textView3.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
                Intrinsics.checkNotNull(textView3);
                com.onetrust.otpublishers.headless.UI.extensions.m.d(textView3, c.a.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
                Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.extensions.m.a(textView3, iVar, this.c);
                textView3.setTextAlignment(I.b(textView3.getContext()) ? 6 : 4);
                return;
            }
            TextView textView4 = this.a.e;
            textView4.setText(fVar.b);
            C c2 = this.b.k;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView4);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView4, c2, null, oTConfiguration, false, 2);
            TextView textView5 = this.a.d;
            Intrinsics.checkNotNull(textView5);
            String str = fVar.c;
            if (str == null || str.length() == 0 || !this.b.a || Intrinsics.areEqual(NewRelicUtils.NULL_STRING, fVar.c)) {
                i = 8;
            } else {
                com.onetrust.otpublishers.headless.UI.extensions.m.a(textView5, fVar.c);
                i = 0;
            }
            textView5.setVisibility(i);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView5, this.b.l, null, this.c, false, 2);
            a(fVar);
            fVar2.e.setLabelFor(R.id.switchButton);
            View view2 = fVar2.g;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.UI.extensions.n.a(this.b.f, view2);
            SwitchCompat switchCompat2 = fVar2.f;
            Intrinsics.checkNotNullExpressionValue(switchCompat2, "switchButton");
            switchCompat2.setVisibility(0);
            if (!Boolean.parseBoolean(this.d)) {
                SwitchCompat switchCompat3 = fVar2.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat3, "switchButton");
                switchCompat3.setVisibility(8);
                TextView textView6 = fVar2.b;
                Intrinsics.checkNotNullExpressionValue(textView6, "alwaysActiveTextSdk");
                textView6.setVisibility(8);
                return;
            }
            com.onetrust.otpublishers.headless.databinding.f fVar3 = this.a;
            String strA = new K(fVar3.a.getContext()).a(fVar.a);
            if (strA == null) {
                return;
            }
            Intrinsics.checkNotNull(strA);
            if (((Boolean) this.h.invoke(strA)).booleanValue()) {
                SwitchCompat switchCompat4 = fVar3.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat4, "switchButton");
                switchCompat4.setVisibility(8);
                TextView textView7 = fVar3.b;
                Intrinsics.checkNotNullExpressionValue(textView7, "alwaysActiveTextSdk");
                textView7.setVisibility(0);
                fVar3.b.setText(this.e);
                C c3 = this.b.k;
                TextView textView8 = fVar3.b;
                OTConfiguration oTConfiguration2 = this.c;
                Intrinsics.checkNotNull(textView8);
                com.onetrust.otpublishers.headless.UI.extensions.m.a(textView8, c3, null, oTConfiguration2, false, 2);
                String str2 = this.f;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                fVar3.b.setTextColor(Color.parseColor(this.f));
                return;
            }
            TextView textView9 = fVar3.b;
            Intrinsics.checkNotNullExpressionValue(textView9, "alwaysActiveTextSdk");
            textView9.setVisibility(8);
            int iOrdinal = fVar.d.ordinal();
            if (iOrdinal == 0) {
                fVar3.f.setChecked(true);
                SwitchCompat switchCompat5 = fVar3.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat5, "switchButton");
                com.onetrust.otpublishers.headless.UI.DataModels.h hVar = this.b;
                com.onetrust.otpublishers.headless.UI.extensions.l.a(switchCompat5, hVar.i, hVar.g);
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                SwitchCompat switchCompat6 = fVar3.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat6, "switchButton");
                switchCompat6.setVisibility(8);
                return;
            }
            fVar3.f.setChecked(false);
            SwitchCompat switchCompat7 = fVar3.f;
            Intrinsics.checkNotNullExpressionValue(switchCompat7, "switchButton");
            com.onetrust.otpublishers.headless.UI.DataModels.h hVar2 = this.b;
            com.onetrust.otpublishers.headless.UI.extensions.l.a(switchCompat7, hVar2.i, hVar2.h);
        }

        public final void a(final com.onetrust.otpublishers.headless.UI.DataModels.f fVar) {
            com.onetrust.otpublishers.headless.databinding.f fVar2 = this.a;
            fVar2.f.setOnCheckedChangeListener(null);
            fVar2.f.setContentDescription(this.b.j);
            fVar2.f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.f$a$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    f.a.a(this.f$0, fVar, compoundButton, z);
                }
            });
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.f fVar, CompoundButton compoundButton, boolean z) {
            String str;
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(fVar, "$item");
            aVar.g.invoke(fVar.a, Boolean.valueOf(z));
            SwitchCompat switchCompat = aVar.a.f;
            if (z) {
                str = aVar.b.g;
            } else {
                str = aVar.b.h;
            }
            Intrinsics.checkNotNull(switchCompat);
            com.onetrust.otpublishers.headless.UI.extensions.l.a(switchCompat, aVar.b.i, str);
        }
    }
}
