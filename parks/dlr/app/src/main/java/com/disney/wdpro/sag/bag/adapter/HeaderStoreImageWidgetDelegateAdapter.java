package com.disney.wdpro.sag.bag.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.LayoutScanngoMyBagStoreHeaderBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$StoreSelectionViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$StoreSelectionViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$StoreSelectionViewHolder;Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;)V", "Companion", "Model", "StoreSelectionViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class HeaderStoreImageWidgetDelegateAdapter implements c<StoreSelectionViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 4204;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "storeName", "", "storeAncestorLand", "storePark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStoreName", "()Ljava/lang/String;", "getStoreAncestorLand", "getStorePark", "getViewType", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {

        @NotNull
        private final String storeAncestorLand;

        @NotNull
        private final String storeName;

        @NotNull
        private final String storePark;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "storeName");
            Intrinsics.checkNotNullParameter(str2, "storeAncestorLand");
            Intrinsics.checkNotNullParameter(str3, "storePark");
            this.storeName = str;
            this.storeAncestorLand = str2;
            this.storePark = str3;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        public final String getStoreAncestorLand() {
            return this.storeAncestorLand;
        }

        @NotNull
        public final String getStoreName() {
            return this.storeName;
        }

        @NotNull
        public final String getStorePark() {
            return this.storePark;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4204;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.storeName);
            dest.writeString(this.storeAncestorLand);
            dest.writeString(this.storePark);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$StoreSelectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/databinding/LayoutScanngoMyBagStoreHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/sag/databinding/LayoutScanngoMyBagStoreHeaderBinding;)V", "Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/HeaderStoreImageWidgetDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/databinding/LayoutScanngoMyBagStoreHeaderBinding;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreSelectionViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final LayoutScanngoMyBagStoreHeaderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreSelectionViewHolder(@NotNull LayoutScanngoMyBagStoreHeaderBinding layoutScanngoMyBagStoreHeaderBinding) {
            super(layoutScanngoMyBagStoreHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(layoutScanngoMyBagStoreHeaderBinding, "binding");
            this.binding = layoutScanngoMyBagStoreHeaderBinding;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.binding.storeName.setText(model.getStoreName());
            LayoutScanngoMyBagStoreHeaderBinding layoutScanngoMyBagStoreHeaderBinding = this.binding;
            layoutScanngoMyBagStoreHeaderBinding.storeLocation.setText(layoutScanngoMyBagStoreHeaderBinding.getRoot().getResources().getString(R.string.scanngo_store_location, model.getStoreAncestorLand(), model.getStorePark()));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public StoreSelectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutScanngoMyBagStoreHeaderBinding layoutScanngoMyBagStoreHeaderBindingInflate = LayoutScanngoMyBagStoreHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(layoutScanngoMyBagStoreHeaderBindingInflate, "inflate(...)");
        return new StoreSelectionViewHolder(layoutScanngoMyBagStoreHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull StoreSelectionViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
