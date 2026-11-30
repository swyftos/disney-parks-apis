package com.disney.wdpro.sag.bag.adapter;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.DvicBannerDelegateAdapter;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.ScanAndGoDvicBannerBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0016\u0017\u0018\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$DvicBannerViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "accessibilityItemListener", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$DvicBannerViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$DvicBannerViewHolder;Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;", "Companion", "Listener", "DvicBannerViewHolder", "Model", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DvicBannerDelegateAdapter implements c<DvicBannerViewHolder, Model> {
    public static final int $stable = 0;

    @NotNull
    private static final String PIN_AND_PAYMENT_METHODS_PEPTASIA = "E106";
    public static final int VIEW_TYPE = 4210;

    @NotNull
    private final OnAccessibilityItemFocusedEvent accessibilityItemListener;

    @NotNull
    private final Listener listener;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$DvicBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/databinding/ScanAndGoDvicBannerBinding;", "binding", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "accessibilityItemListener", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/sag/databinding/ScanAndGoDvicBannerBinding;Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;)V", "", "analytics", "url", "", "launchDvicDeeplink", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "model", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/databinding/ScanAndGoDvicBannerBinding;", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DvicBannerViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final OnAccessibilityItemFocusedEvent accessibilityItemListener;

        @NotNull
        private final ScanAndGoDvicBannerBinding binding;

        @NotNull
        private final Listener listener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DvicBannerViewHolder(@NotNull ScanAndGoDvicBannerBinding scanAndGoDvicBannerBinding, @NotNull OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent, @NotNull Listener listener) {
            super(scanAndGoDvicBannerBinding.getRoot());
            Intrinsics.checkNotNullParameter(scanAndGoDvicBannerBinding, "binding");
            Intrinsics.checkNotNullParameter(onAccessibilityItemFocusedEvent, "accessibilityItemListener");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.binding = scanAndGoDvicBannerBinding;
            this.accessibilityItemListener = onAccessibilityItemFocusedEvent;
            this.listener = listener;
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ScanAndGoUtilsKt.onAccessibilityDelegateFocusedEvent(view, new Function1() { // from class: g60.b
                public final Object invoke(Object obj) {
                    return DvicBannerDelegateAdapter.DvicBannerViewHolder._init_$lambda$0(this.a, (View) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(DvicBannerViewHolder dvicBannerViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent = dvicBannerViewHolder.accessibilityItemListener;
            View view2 = ((RecyclerView.g0) dvicBannerViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            onAccessibilityItemFocusedEvent.onAccessibilityFocused(view2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(DvicBannerViewHolder dvicBannerViewHolder, Model model, View view) {
            dvicBannerViewHolder.launchDvicDeeplink(dvicBannerViewHolder.binding.dvicDisclaimerText.getText().toString(), model.getUrl());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1$0(DvicBannerViewHolder dvicBannerViewHolder, Model model, View view) {
            dvicBannerViewHolder.launchDvicDeeplink(dvicBannerViewHolder.binding.dvicDisclaimerText.getText().toString(), model.getUrl());
        }

        private final void launchDvicDeeplink(String analytics, String url) {
            this.listener.onDvicBannerClick(analytics, url);
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            Resources resources = this.binding.getRoot().getResources();
            TextView textView = this.binding.dvicDisclaimerText;
            String promoText = model.getPromoText();
            if (promoText == null) {
                promoText = resources.getString(R.string.scanngo_dvic_banner_promo_text);
                Intrinsics.checkNotNullExpressionValue(promoText, "getString(...)");
            }
            textView.setText(y.m(promoText));
            TextView textView2 = this.binding.dvicPeptasiaIcon;
            Intrinsics.checkNotNullExpressionValue(textView2, "dvicPeptasiaIcon");
            String iconCode = model.getIconCode();
            if (iconCode == null) {
                iconCode = DvicBannerDelegateAdapter.PIN_AND_PAYMENT_METHODS_PEPTASIA;
            }
            ViewExtKt.s(textView2, iconCode, DvicBannerDelegateAdapter.PIN_AND_PAYMENT_METHODS_PEPTASIA);
            this.binding.containerView.setOnClickListener(new View.OnClickListener() { // from class: g60.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DvicBannerDelegateAdapter.DvicBannerViewHolder.bind$lambda$0(this.a, model, view);
                }
            });
            TextView textView3 = this.binding.dvicDisclaimerCta;
            String disclaimerText = model.getDisclaimerText();
            if (disclaimerText == null) {
                disclaimerText = resources.getString(R.string.scanngo_dvic_banner_disclaimer_text);
                Intrinsics.checkNotNullExpressionValue(disclaimerText, "getString(...)");
            }
            String linkText = model.getLinkText();
            if (linkText == null) {
                linkText = resources.getString(R.string.scanngo_dvic_banner_link_text);
                Intrinsics.checkNotNullExpressionValue(linkText, "getString(...)");
            }
            textView3.setText(TextUtils.concat(" ", disclaimerText, " ", y.o(linkText)));
            textView3.setContentDescription(resources.getString(R.string.scanngo_accessibility_link, textView3.getText().toString()));
            textView3.setOnClickListener(new View.OnClickListener() { // from class: g60.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DvicBannerDelegateAdapter.DvicBannerViewHolder.bind$lambda$1$0(this.a, model, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Listener;", "", "onDvicBannerClick", "", "analytics", "", "url", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface Listener {
        void onDvicBannerClick(@NotNull String analytics, @Nullable String url);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0013J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "iconCode", "", "promoText", "disclaimerText", "linkText", "analytics", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconCode", "()Ljava/lang/String;", "getPromoText", "getDisclaimerText", "getLinkText", "getAnalytics", "getUrl", "getViewType", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {

        @Nullable
        private final String analytics;

        @Nullable
        private final String disclaimerText;

        @Nullable
        private final String iconCode;

        @Nullable
        private final String linkText;

        @Nullable
        private final String promoText;

        @Nullable
        private final String url;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        public Model(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.iconCode = str;
            this.promoText = str2;
            this.disclaimerText = str3;
            this.linkText = str4;
            this.analytics = str5;
            this.url = str6;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Nullable
        public final String getAnalytics() {
            return this.analytics;
        }

        @Nullable
        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        @Nullable
        public final String getIconCode() {
            return this.iconCode;
        }

        @Nullable
        public final String getLinkText() {
            return this.linkText;
        }

        @Nullable
        public final String getPromoText() {
            return this.promoText;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4210;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.iconCode);
            dest.writeString(this.promoText);
            dest.writeString(this.disclaimerText);
            dest.writeString(this.linkText);
            dest.writeString(this.analytics);
            dest.writeString(this.url);
        }
    }

    @Inject
    public DvicBannerDelegateAdapter(@NotNull OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent, @NotNull Listener listener) {
        Intrinsics.checkNotNullParameter(onAccessibilityItemFocusedEvent, "accessibilityItemListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.accessibilityItemListener = onAccessibilityItemFocusedEvent;
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public DvicBannerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ScanAndGoDvicBannerBinding scanAndGoDvicBannerBindingInflate = ScanAndGoDvicBannerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(scanAndGoDvicBannerBindingInflate, "inflate(...)");
        return new DvicBannerViewHolder(scanAndGoDvicBannerBindingInflate, this.accessibilityItemListener, this.listener);
    }

    public void onBindViewHolder(@NotNull DvicBannerViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
