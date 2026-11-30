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
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.itinerary_cache.BuildConfig;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.fragment.s1;
import com.onetrust.otpublishers.headless.UI.fragment.t1;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends androidx.recyclerview.widget.r<com.onetrust.otpublishers.headless.UI.DataModels.f, a> {

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.DataModels.h a;

    @Nullable
    public final OTConfiguration b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @NotNull
    public final s1 f;

    @NotNull
    public final t1 g;
    public LayoutInflater h;

    @SourceDebugExtension({"SMAP\nOTSDKAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKAdapter.kt\ncom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,202:1\n262#2,2:203\n262#2,2:205\n262#2,2:207\n262#2,2:209\n262#2,2:211\n262#2,2:213\n262#2,2:215\n262#2,2:217\n262#2,2:219\n262#2,2:221\n262#2,2:223\n262#2,2:225\n262#2,2:227\n262#2,2:229\n*S KotlinDebug\n*F\n+ 1 OTSDKAdapter.kt\ncom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder\n*L\n70#1:203,2\n71#1:205,2\n72#1:207,2\n74#1:209,2\n75#1:211,2\n88#1:213,2\n93#1:215,2\n94#1:217,2\n122#1:219,2\n139#1:221,2\n143#1:223,2\n144#1:225,2\n160#1:227,2\n183#1:229,2\n*E\n"})
    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final com.onetrust.otpublishers.headless.databinding.f a;

        @NotNull
        public final com.onetrust.otpublishers.headless.UI.DataModels.h b;

        @Nullable
        public final OTConfiguration c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        @Nullable
        public final String f;

        @NotNull
        public final s1 g;

        @NotNull
        public final t1 h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull com.onetrust.otpublishers.headless.databinding.f fVar, @NotNull com.onetrust.otpublishers.headless.UI.DataModels.h hVar, @Nullable OTConfiguration oTConfiguration, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull s1 s1Var, @NotNull t1 t1Var) {
            super(fVar.a);
            Intrinsics.checkNotNullParameter(fVar, "binding");
            Intrinsics.checkNotNullParameter(hVar, "sdkListData");
            Intrinsics.checkNotNullParameter(s1Var, "onItemCheckedChange");
            Intrinsics.checkNotNullParameter(t1Var, "isAlwaysActiveGroup");
            this.a = fVar;
            this.b = hVar;
            this.c = oTConfiguration;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = s1Var;
            this.h = t1Var;
        }

        public static final void e(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.f fVar, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(aVar, "this$0");
            Intrinsics.checkNotNullParameter(fVar, "$item");
            aVar.g.invoke(fVar.a, Boolean.valueOf(z));
            SwitchCompat switchCompat = aVar.a.f;
            String str = z ? aVar.b.g : aVar.b.h;
            Intrinsics.checkNotNull(switchCompat);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(switchCompat, aVar.b.i, str);
        }

        public final void c(final com.onetrust.otpublishers.headless.UI.DataModels.f fVar) {
            com.onetrust.otpublishers.headless.databinding.f fVar2 = this.a;
            fVar2.f.setOnCheckedChangeListener(null);
            fVar2.f.setContentDescription(this.b.j);
            fVar2.f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.q
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    r.a.e(this.a, fVar, compoundButton, z);
                }
            });
        }

        public final void d(@Nullable com.onetrust.otpublishers.headless.UI.DataModels.f fVar, boolean z) {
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
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.b.p;
                if (zVar == null || !zVar.j) {
                    Intrinsics.checkNotNull(textView3);
                    textView3.setVisibility(8);
                    return;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar.A;
                Intrinsics.checkNotNullExpressionValue(cVar, "getSummaryTitleDescriptionTextProperty(...)");
                textView3.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, cVar.c));
                Intrinsics.checkNotNull(textView3);
                com.onetrust.otpublishers.headless.UI.extensions.n.j(textView3, cVar.a.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
                Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.extensions.n.d(textView3, nVar, this.c);
                textView3.setTextAlignment(com.onetrust.otpublishers.headless.Internal.Helper.j.e(textView3.getContext()) ? 6 : 4);
                return;
            }
            TextView textView4 = this.a.e;
            textView4.setText(fVar.b);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.b.k;
            OTConfiguration oTConfiguration = this.c;
            Intrinsics.checkNotNull(textView4);
            com.onetrust.otpublishers.headless.UI.extensions.n.b(textView4, cVar2, null, oTConfiguration, false, 2);
            TextView textView5 = this.a.d;
            Intrinsics.checkNotNull(textView5);
            String str = fVar.c;
            if (str == null || str.length() == 0 || !this.b.a || Intrinsics.areEqual(BuildConfig.VERSION_NAME, fVar.c)) {
                i = 8;
            } else {
                com.onetrust.otpublishers.headless.UI.extensions.n.g(textView5, fVar.c);
                i = 0;
            }
            textView5.setVisibility(i);
            com.onetrust.otpublishers.headless.UI.extensions.n.b(textView5, this.b.l, null, this.c, false, 2);
            c(fVar);
            fVar2.e.setLabelFor(mi0.d.switchButton);
            View view2 = fVar2.g;
            Intrinsics.checkNotNullExpressionValue(view2, "view3");
            com.onetrust.otpublishers.headless.UI.extensions.o.a(this.b.f, view2);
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
            String strC = new com.onetrust.otpublishers.headless.Internal.Helper.l(fVar3.a.getContext()).c(fVar.a);
            if (strC == null) {
                return;
            }
            Intrinsics.checkNotNull(strC);
            if (((Boolean) this.h.invoke(strC)).booleanValue()) {
                SwitchCompat switchCompat4 = fVar3.f;
                Intrinsics.checkNotNullExpressionValue(switchCompat4, "switchButton");
                switchCompat4.setVisibility(8);
                TextView textView7 = fVar3.b;
                Intrinsics.checkNotNullExpressionValue(textView7, "alwaysActiveTextSdk");
                textView7.setVisibility(0);
                fVar3.b.setText(this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = this.b.k;
                TextView textView8 = fVar3.b;
                OTConfiguration oTConfiguration2 = this.c;
                Intrinsics.checkNotNull(textView8);
                com.onetrust.otpublishers.headless.UI.extensions.n.b(textView8, cVar3, null, oTConfiguration2, false, 2);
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
                com.onetrust.otpublishers.headless.UI.extensions.m.a(switchCompat5, hVar.i, hVar.g);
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
            com.onetrust.otpublishers.headless.UI.extensions.m.a(switchCompat7, hVar2.i, hVar2.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull com.onetrust.otpublishers.headless.UI.DataModels.h hVar, @Nullable OTConfiguration oTConfiguration, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull s1 s1Var, @NotNull t1 t1Var) {
        super(new s());
        Intrinsics.checkNotNullParameter(hVar, "sdkListData");
        Intrinsics.checkNotNullParameter(s1Var, "onItemCheckedChange");
        Intrinsics.checkNotNullParameter(t1Var, "isAlwaysActiveGroup");
        this.a = hVar;
        this.b = oTConfiguration;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = s1Var;
        this.g = t1Var;
    }

    public final int getItemCount() {
        return getCurrentList().size() + 1;
    }

    public final void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.h = layoutInflaterFrom;
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar = (a) g0Var;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        aVar.d((com.onetrust.otpublishers.headless.UI.DataModels.f) CollectionsKt.getOrNull(currentList, i), i == getCurrentList().size());
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        SwitchCompat switchCompatA;
        View viewA;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        LayoutInflater layoutInflater = this.h;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(mi0.e.ot_sdk_list_item, viewGroup, false);
        int i2 = mi0.d.alwaysActiveTextSdk;
        TextView textView = (TextView) z9.b.a(viewInflate, i2);
        if (textView != null) {
            i2 = mi0.d.item_layout;
            RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(viewInflate, i2);
            if (relativeLayout != null) {
                i2 = mi0.d.ot_sdk_list_user_choice;
                if (((FrameLayout) z9.b.a(viewInflate, i2)) != null) {
                    i2 = mi0.d.sdk_description;
                    TextView textView2 = (TextView) z9.b.a(viewInflate, i2);
                    if (textView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate;
                        i2 = mi0.d.sdk_name;
                        TextView textView3 = (TextView) z9.b.a(viewInflate, i2);
                        if (textView3 != null && (switchCompatA = z9.b.a(viewInflate, (i2 = mi0.d.switchButton))) != null && (viewA = z9.b.a(viewInflate, (i2 = mi0.d.view3))) != null) {
                            i2 = mi0.d.view_powered_by_logo;
                            TextView textView4 = (TextView) z9.b.a(viewInflate, i2);
                            if (textView4 != null) {
                                com.onetrust.otpublishers.headless.databinding.f fVar = new com.onetrust.otpublishers.headless.databinding.f(relativeLayout2, textView, relativeLayout, textView2, textView3, switchCompatA, viewA, textView4);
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
}
