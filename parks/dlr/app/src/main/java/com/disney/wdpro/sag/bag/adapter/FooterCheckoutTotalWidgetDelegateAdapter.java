package com.disney.wdpro.sag.bag.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.bag.adapter.FooterCheckoutTotalWidgetDelegateAdapter;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.custom.FooterScanCheckoutView;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.FooterScanCheckoutItemBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$StoreSelectionViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;", "footerCheckoutClickListener", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$StoreSelectionViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$StoreSelectionViewHolder;Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;", "Companion", "FooterCheckoutClickListener", "Model", "StoreSelectionViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FooterCheckoutTotalWidgetDelegateAdapter implements c<StoreSelectionViewHolder, Model> {
    public static final int VIEW_TYPE = 4202;

    @NotNull
    private final FooterCheckoutClickListener footerCheckoutClickListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;", "", "onCheckoutButtonClicked", "", "onScanButtonClicked", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface FooterCheckoutClickListener {
        void onCheckoutButtonClicked();

        void onScanButtonClicked();
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0014J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "subtotal", "", "isCheckoutEnabled", "", "subtotalLabel", "", "scanCTA", "btnCheckout", "<init>", "(FZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubtotal", "()F", "()Z", "getSubtotalLabel", "()Ljava/lang/String;", "getScanCTA", "getBtnCheckout", "getViewType", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {

        @NotNull
        private final String btnCheckout;
        private final boolean isCheckoutEnabled;

        @NotNull
        private final String scanCTA;
        private final float subtotal;

        @NotNull
        private final String subtotalLabel;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel.readFloat(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        public Model(float f, boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "subtotalLabel");
            Intrinsics.checkNotNullParameter(str2, "scanCTA");
            Intrinsics.checkNotNullParameter(str3, "btnCheckout");
            this.subtotal = f;
            this.isCheckoutEnabled = z;
            this.subtotalLabel = str;
            this.scanCTA = str2;
            this.btnCheckout = str3;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        public final String getBtnCheckout() {
            return this.btnCheckout;
        }

        @NotNull
        public final String getScanCTA() {
            return this.scanCTA;
        }

        public final float getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final String getSubtotalLabel() {
            return this.subtotalLabel;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4202;
        }

        /* JADX INFO: renamed from: isCheckoutEnabled, reason: from getter */
        public final boolean getIsCheckoutEnabled() {
            return this.isCheckoutEnabled;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeFloat(this.subtotal);
            dest.writeInt(this.isCheckoutEnabled ? 1 : 0);
            dest.writeString(this.subtotalLabel);
            dest.writeString(this.scanCTA);
            dest.writeString(this.btnCheckout);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$StoreSelectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;", "footerCheckoutClickListener", "Lcom/disney/wdpro/sag/databinding/FooterScanCheckoutItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;Lcom/disney/wdpro/sag/databinding/FooterScanCheckoutItemBinding;)V", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/bag/adapter/FooterCheckoutTotalWidgetDelegateAdapter$FooterCheckoutClickListener;", "Lcom/disney/wdpro/sag/databinding/FooterScanCheckoutItemBinding;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreSelectionViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final FooterScanCheckoutItemBinding binding;

        @NotNull
        private final FooterCheckoutClickListener footerCheckoutClickListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreSelectionViewHolder(@NotNull FooterCheckoutClickListener footerCheckoutClickListener, @NotNull FooterScanCheckoutItemBinding footerScanCheckoutItemBinding) {
            super(footerScanCheckoutItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(footerCheckoutClickListener, "footerCheckoutClickListener");
            Intrinsics.checkNotNullParameter(footerScanCheckoutItemBinding, "binding");
            this.footerCheckoutClickListener = footerCheckoutClickListener;
            this.binding = footerScanCheckoutItemBinding;
            FooterScanCheckoutView footerScanCheckoutView = footerScanCheckoutItemBinding.footerScanCheckoutItemView;
            footerScanCheckoutView.setOnCheckoutClickListener(new Function1() { // from class: g60.f
                public final Object invoke(Object obj) {
                    return FooterCheckoutTotalWidgetDelegateAdapter.StoreSelectionViewHolder.c(this.a, (View) obj);
                }
            });
            footerScanCheckoutView.setOnScanClickListener(new Function1() { // from class: g60.g
                public final Object invoke(Object obj) {
                    return FooterCheckoutTotalWidgetDelegateAdapter.StoreSelectionViewHolder.d(this.a, (View) obj);
                }
            });
        }

        public static Unit c(StoreSelectionViewHolder storeSelectionViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            storeSelectionViewHolder.footerCheckoutClickListener.onCheckoutButtonClicked();
            return Unit.INSTANCE;
        }

        public static Unit d(StoreSelectionViewHolder storeSelectionViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            storeSelectionViewHolder.footerCheckoutClickListener.onScanButtonClicked();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ((RecyclerView.g0) this).itemView.setPadding(0, 0, 0, 0);
            this.binding.footerScanCheckoutItemView.setData(model.getSubtotal(), model.getIsCheckoutEnabled(), model.getSubtotalLabel(), model.getScanCTA(), model.getBtnCheckout());
        }
    }

    public FooterCheckoutTotalWidgetDelegateAdapter(@NotNull FooterCheckoutClickListener footerCheckoutClickListener) {
        Intrinsics.checkNotNullParameter(footerCheckoutClickListener, "footerCheckoutClickListener");
        this.footerCheckoutClickListener = footerCheckoutClickListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public StoreSelectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FooterCheckoutClickListener footerCheckoutClickListener = this.footerCheckoutClickListener;
        FooterScanCheckoutItemBinding footerScanCheckoutItemBindingInflate = FooterScanCheckoutItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(footerScanCheckoutItemBindingInflate, "inflate(...)");
        return new StoreSelectionViewHolder(footerCheckoutClickListener, footerScanCheckoutItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull StoreSelectionViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
