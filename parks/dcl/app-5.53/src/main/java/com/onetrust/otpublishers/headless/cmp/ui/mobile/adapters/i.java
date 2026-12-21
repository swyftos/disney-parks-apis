package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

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
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class i extends ListAdapter<com.onetrust.otpublishers.headless.cmp.ui.datamodels.h, a> {
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.j a;
    public final OTConfiguration b;
    public final String c;
    public final String d;
    public final String e;
    public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o f;
    public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.p g;
    public LayoutInflater h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar, OTConfiguration oTConfiguration, String str, String str2, String str3, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o oVar, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.p pVar) {
        super(new j());
        Intrinsics.checkNotNullParameter(jVar, "sdkListData");
        Intrinsics.checkNotNullParameter(oVar, "onItemCheckedChange");
        Intrinsics.checkNotNullParameter(pVar, "isAlwaysActiveGroup");
        this.a = jVar;
        this.b = oTConfiguration;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = oVar;
        this.g = pVar;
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
        aVar.a((com.onetrust.otpublishers.headless.cmp.ui.datamodels.h) CollectionsKt.getOrNull(currentList, i), i == getCurrentList().size());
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
        View viewInflate = layoutInflater.inflate(R$layout.ot_sdk_list_item, viewGroup, false);
        int i2 = R$id.alwaysActiveTextSdk;
        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
        if (textView != null) {
            i2 = R$id.item_layout;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i2);
            if (relativeLayout != null) {
                i2 = R$id.ot_sdk_list_user_choice;
                if (((FrameLayout) ViewBindings.findChildViewById(viewInflate, i2)) != null) {
                    i2 = R$id.sdk_description;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                    if (textView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate;
                        i2 = R$id.sdk_name;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
                        if (textView3 != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R$id.switchButton))) != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i2 = R$id.view3))) != null) {
                            i2 = R$id.view_powered_by_logo;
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

    @SourceDebugExtension({"SMAP\nOTSDKAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTSDKAdapter$SDKViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,213:1\n262#2,2:214\n262#2,2:216\n262#2,2:218\n262#2,2:220\n262#2,2:222\n262#2,2:224\n262#2,2:226\n262#2,2:228\n262#2,2:230\n262#2,2:232\n262#2,2:234\n262#2,2:236\n262#2,2:238\n262#2,2:240\n262#2,2:242\n*S KotlinDebug\n*F\n+ 1 OTSDKAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTSDKAdapter$SDKViewHolder\n*L\n75#1:214,2\n76#1:216,2\n77#1:218,2\n79#1:220,2\n80#1:222,2\n93#1:224,2\n98#1:226,2\n99#1:228,2\n127#1:230,2\n129#1:232,2\n149#1:234,2\n154#1:236,2\n155#1:238,2\n171#1:240,2\n194#1:242,2\n*E\n"})
    public static final class a extends RecyclerView.ViewHolder {
        public final com.onetrust.otpublishers.headless.databinding.f a;
        public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.j b;
        public final OTConfiguration c;
        public final String d;
        public final String e;
        public final String f;
        public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o g;
        public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.p h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.onetrust.otpublishers.headless.databinding.f fVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar, OTConfiguration oTConfiguration, String str, String str2, String str3, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o oVar, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.p pVar) {
            super(fVar.a);
            Intrinsics.checkNotNullParameter(fVar, "binding");
            Intrinsics.checkNotNullParameter(jVar, "sdkListData");
            Intrinsics.checkNotNullParameter(oVar, "onItemCheckedChange");
            Intrinsics.checkNotNullParameter(pVar, "isAlwaysActiveGroup");
            this.a = fVar;
            this.b = jVar;
            this.c = oTConfiguration;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = oVar;
            this.h = pVar;
        }

        public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar, boolean z) {
            int i;
            com.onetrust.otpublishers.headless.databinding.f fVar = this.a;
            RelativeLayout relativeLayout = fVar.c;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "itemLayout");
            relativeLayout.setVisibility(!z ? 0 : 8);
            TextView textView = fVar.h;
            Intrinsics.checkNotNullExpressionValue(textView, "viewPoweredByLogo");
            textView.setVisibility(z ? 0 : 8);
            View view = fVar.g;
            Intrinsics.checkNotNullExpressionValue(view, "view3");
            view.setVisibility(!z ? 0 : 8);
            if (z || hVar == null) {
                SwitchCompat switchCompat = fVar.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat, "switchButton");
                switchCompat.setVisibility(!z ? 0 : 8);
                TextView textView2 = fVar.b;
                Intrinsics.checkNotNullExpressionValue(textView2, "alwaysActiveTextSdk");
                textView2.setVisibility(z ? 8 : 0);
                TextView textView3 = this.a.h;
                u uVar = this.b.p;
                if (uVar == null || !uVar.i) {
                    Intrinsics.checkNotNull(textView3);
                    textView3.setVisibility(8);
                    return;
                }
                C c = uVar.y;
                Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
                textView3.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
                Intrinsics.checkNotNull(textView3);
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.d(textView3, c.a.b);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
                Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView3, iVar, this.c);
                textView3.setTextAlignment(com.onetrust.otpublishers.headless.Internal.Helper.k.a(textView3.getContext()) ? 6 : 4);
                return;
            }
            TextView textView4 = this.a.e;
            textView4.setText(hVar.b);
            C c2 = this.b.k;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView4);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView4, c2, null, oTConfiguration, false, 2);
            TextView textView5 = this.a.d;
            Intrinsics.checkNotNull(textView5);
            String str = hVar.c;
            if (str == null || str.length() == 0 || !this.b.a || Intrinsics.areEqual(SafeJsonPrimitive.NULL_STRING, hVar.c)) {
                i = 8;
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView5, hVar.c);
                i = 0;
            }
            textView5.setVisibility(i);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView5, this.b.l, null, this.c, false, 2);
            a(hVar);
            fVar.e.setLabelFor(R$id.switchButton);
            View view2 = fVar.g;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(view2, this.b.f);
            SwitchCompat switchCompat2 = fVar.f;
            Intrinsics.checkNotNullExpressionValue(switchCompat2, "switchButton");
            switchCompat2.setVisibility(0);
            if (!Boolean.parseBoolean(this.d)) {
                SwitchCompat switchCompat3 = fVar.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat3, "switchButton");
                switchCompat3.setVisibility(8);
                TextView textView6 = fVar.b;
                Intrinsics.checkNotNullExpressionValue(textView6, "alwaysActiveTextSdk");
                textView6.setVisibility(8);
                return;
            }
            com.onetrust.otpublishers.headless.databinding.f fVar2 = this.a;
            String strA = new com.onetrust.otpublishers.headless.Internal.Helper.l(fVar2.a.getContext()).a(hVar.a);
            if (strA == null) {
                return;
            }
            Intrinsics.checkNotNull(strA);
            if (((Boolean) this.h.invoke(strA)).booleanValue()) {
                SwitchCompat switchCompat4 = fVar2.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat4, "switchButton");
                switchCompat4.setVisibility(8);
                TextView textView7 = fVar2.b;
                Intrinsics.checkNotNullExpressionValue(textView7, "alwaysActiveTextSdk");
                textView7.setVisibility(0);
                fVar2.b.setText(this.e);
                C c3 = this.b.k;
                TextView textView8 = fVar2.b;
                OTConfiguration oTConfiguration2 = this.c;
                Intrinsics.checkNotNull(textView8);
                com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView8, c3, null, oTConfiguration2, false, 2);
                String str2 = this.f;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                fVar2.b.setTextColor(Color.parseColor(this.f));
                return;
            }
            TextView textView9 = fVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView9, "alwaysActiveTextSdk");
            textView9.setVisibility(8);
            if (hVar.e == com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.NoToggle) {
                SwitchCompat switchCompat5 = fVar2.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat5, "switchButton");
                switchCompat5.setVisibility(8);
                return;
            }
            int iOrdinal = hVar.d.ordinal();
            if (iOrdinal == 0) {
                fVar2.f.setChecked(true);
                SwitchCompat switchCompat6 = fVar2.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat6, "switchButton");
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar = this.b;
                com.onetrust.otpublishers.headless.cmp.ui.extensions.l.a(switchCompat6, jVar.i, jVar.g);
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                SwitchCompat switchCompat7 = fVar2.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat7, "switchButton");
                switchCompat7.setVisibility(8);
                return;
            }
            fVar2.f.setChecked(false);
            SwitchCompat switchCompat8 = fVar2.f;
            Intrinsics.checkNotNullExpressionValue(switchCompat8, "switchButton");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar2 = this.b;
            com.onetrust.otpublishers.headless.cmp.ui.extensions.l.a(switchCompat8, jVar2.i, jVar2.h);
        }

        public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar) {
            com.onetrust.otpublishers.headless.databinding.f fVar = this.a;
            fVar.f.setOnCheckedChangeListener(null);
            fVar.f.setContentDescription(this.b.j);
            fVar.f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.i$a$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    i.a.a(this.f$0, hVar, compoundButton, z);
                }
            });
        }

        public static final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar, CompoundButton compoundButton, boolean z) {
            String str;
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(hVar, "$item");
            aVar.g.invoke(hVar.a, Boolean.valueOf(z));
            SwitchCompat switchCompat = aVar.a.f;
            if (z) {
                str = aVar.b.g;
            } else {
                str = aVar.b.h;
            }
            Intrinsics.checkNotNull(switchCompat);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.l.a(switchCompat, aVar.b.i, str);
        }
    }
}
