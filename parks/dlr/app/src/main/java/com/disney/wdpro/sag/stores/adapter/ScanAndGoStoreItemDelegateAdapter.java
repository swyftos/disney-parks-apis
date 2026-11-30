package com.disney.wdpro.sag.stores.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.ext.ViewGroupExtensionsKt;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.picasso.v;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$StoreItemViewHolder;", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;", "storeSelectionListener", "<init>", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$StoreItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$StoreItemViewHolder;Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;", "Companion", "OnStoreSelectedListener", "Model", "StoreItemViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoStoreItemDelegateAdapter implements c<StoreItemViewHolder, Model> {

    @NotNull
    public static final String LOCK_ICON = "\ue145";
    public static final int VIEW_TYPE = 4205;

    @NotNull
    private final OnStoreSelectedListener storeSelectionListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0018\u0010\u000eR\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "indexInSection", "", "sectionTitle", "storeId", "storeName", "storeLocation", "imageUrl", "total", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "I", "getIndexInSection", "Ljava/lang/String;", "getSectionTitle", "()Ljava/lang/String;", "getStoreId", "getStoreName", "getStoreLocation", "getImageUrl", "getTotal", "indexInList", "getIndexInList", "setIndexInList", "(I)V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 8;

        @NotNull
        private final String imageUrl;
        private int indexInList;
        private final int indexInSection;

        @NotNull
        private final String sectionTitle;

        @NotNull
        private final String storeId;

        @NotNull
        private final String storeLocation;

        @NotNull
        private final String storeName;
        private final int total;

        public Model(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i2) {
            Intrinsics.checkNotNullParameter(str, "sectionTitle");
            Intrinsics.checkNotNullParameter(str2, "storeId");
            Intrinsics.checkNotNullParameter(str3, "storeName");
            Intrinsics.checkNotNullParameter(str4, "storeLocation");
            Intrinsics.checkNotNullParameter(str5, "imageUrl");
            this.indexInSection = i;
            this.sectionTitle = str;
            this.storeId = str2;
            this.storeName = str3;
            this.storeLocation = str4;
            this.imageUrl = str5;
            this.total = i2;
            this.indexInList = -1;
        }

        @NotNull
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final int getIndexInList() {
            return this.indexInList;
        }

        public final int getIndexInSection() {
            return this.indexInSection;
        }

        @NotNull
        public final String getSectionTitle() {
            return this.sectionTitle;
        }

        @NotNull
        public final String getStoreId() {
            return this.storeId;
        }

        @NotNull
        public final String getStoreLocation() {
            return this.storeLocation;
        }

        @NotNull
        public final String getStoreName() {
            return this.storeName;
        }

        public final int getTotal() {
            return this.total;
        }

        public int getViewType() {
            return 4205;
        }

        public final void setIndexInList(int i) {
            this.indexInList = i;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;", "", "onStoreSelected", "", "model", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface OnStoreSelectedListener {
        void onStoreSelected(@NotNull Model model);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$StoreItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;", "onStoreSelectedListener", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$OnStoreSelectedListener;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "storeTitle", "Landroid/widget/TextView;", "locationDescription", "Landroid/widget/ImageView;", "iconImage", "Landroid/widget/ImageView;", "defaultImage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;
        private final TextView defaultImage;
        private final ImageView iconImage;
        private final TextView locationDescription;

        @NotNull
        private final OnStoreSelectedListener onStoreSelectedListener;
        private final TextView storeTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreItemViewHolder(@NotNull OnStoreSelectedListener onStoreSelectedListener, @NotNull ViewGroup viewGroup) {
            super(ViewGroupExtensionsKt.inflate(viewGroup, R.layout.cell_finder_list));
            Intrinsics.checkNotNullParameter(onStoreSelectedListener, "onStoreSelectedListener");
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.onStoreSelectedListener = onStoreSelectedListener;
            this.storeTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_title);
            this.locationDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_location);
            this.iconImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image);
            this.defaultImage = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.default_image);
            View view = ((RecyclerView.g0) this).itemView;
            ((TextView) view.findViewById(R.id.txt_wait_time)).setVisibility(8);
            view.findViewById(R.id.facility_flag).setVisibility(8);
            view.findViewById(R.id.fastpass_info).setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(StoreItemViewHolder storeItemViewHolder, Model model, View view) {
            storeItemViewHolder.onStoreSelectedListener.onStoreSelected(model);
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            view.setOnClickListener(new View.OnClickListener() { // from class: x60.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ScanAndGoStoreItemDelegateAdapter.StoreItemViewHolder.bind$lambda$0$0(this.a, model, view2);
                }
            });
            this.storeTitle.setText(model.getStoreName());
            this.locationDescription.setText(model.getStoreLocation());
            String imageUrl = model.getImageUrl();
            if (imageUrl == null || imageUrl.length() == 0) {
                ImageView imageView = this.iconImage;
                Intrinsics.checkNotNullExpressionValue(imageView, "iconImage");
                ViewExtensionsKt.makeGone(imageView);
                TextView textView = this.defaultImage;
                Intrinsics.checkNotNullExpressionValue(textView, "defaultImage");
                ViewExtensionsKt.makeVisible(textView);
                this.defaultImage.setText(ScanAndGoStoreItemDelegateAdapter.LOCK_ICON);
            } else {
                ImageView imageView2 = this.iconImage;
                Intrinsics.checkNotNullExpressionValue(imageView2, "iconImage");
                ViewExtensionsKt.makeVisible(imageView2);
                TextView textView2 = this.defaultImage;
                Intrinsics.checkNotNullExpressionValue(textView2, "defaultImage");
                ViewExtensionsKt.makeGone(textView2);
                v.h().l(imageUrl).d(R.drawable.icon_emptybag).j(this.iconImage);
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = view.getResources().getString(R.string.scanngo_accessibility_store_list_item);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{model.getStoreName(), model.getStoreLocation(), Integer.valueOf(model.getIndexInSection() + 1), Integer.valueOf(model.getTotal())}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            view.setContentDescription(str);
        }
    }

    public ScanAndGoStoreItemDelegateAdapter(@NotNull OnStoreSelectedListener onStoreSelectedListener) {
        Intrinsics.checkNotNullParameter(onStoreSelectedListener, "storeSelectionListener");
        this.storeSelectionListener = onStoreSelectedListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public StoreItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new StoreItemViewHolder(this.storeSelectionListener, parent);
    }

    public void onBindViewHolder(@NotNull StoreItemViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
