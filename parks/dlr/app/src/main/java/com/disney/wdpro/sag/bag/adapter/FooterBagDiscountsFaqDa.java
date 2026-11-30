package com.disney.wdpro.sag.bag.adapter;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.FooterBagDiscountsFaqDa;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.ext.ViewGroupExtensionsKt;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$ViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;", "listener", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$ViewHolder;Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;)V", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;", "Companion", "FooterDiscountsFaqDaListener", "ViewHolder", "Model", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FooterBagDiscountsFaqDa implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 4209;

    @NotNull
    private final FooterDiscountsFaqDaListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;", "", "onDiscountsFaqClicked", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface FooterDiscountsFaqDaListener {
        void onDiscountsFaqClicked();
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\f\u001a\u00020\tJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\tHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "cta", "", "<init>", "(Ljava/lang/String;)V", "getCta", "()Ljava/lang/String;", "getViewType", "", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Model implements ScanAndGoParcelableViewType {

        @NotNull
        private final String cta;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Model() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ Model copy$default(Model model, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.cta;
            }
            return model.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        @NotNull
        public final Model copy(@NotNull String cta) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new Model(cta);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.cta, ((Model) other).cta);
        }

        @NotNull
        public final String getCta() {
            return this.cta;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4209;
        }

        public int hashCode() {
            return this.cta.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(cta=" + this.cta + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.cta);
        }

        public Model(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "cta");
            this.cta = str;
        }

        public /* synthetic */ Model(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;", "listener", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;)V", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;)V", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$FooterDiscountsFaqDaListener;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "cta", "Landroid/widget/TextView;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;
        private final TextView cta;

        @NotNull
        private final FooterDiscountsFaqDaListener listener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ViewGroup viewGroup, @NotNull FooterDiscountsFaqDaListener footerDiscountsFaqDaListener) {
            super(ViewGroupExtensionsKt.inflate(viewGroup, R.layout.footer_scanngo_discount_faq));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            Intrinsics.checkNotNullParameter(footerDiscountsFaqDaListener, "listener");
            this.listener = footerDiscountsFaqDaListener;
            this.cta = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.scanngo_discount_faq_cta);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(ViewHolder viewHolder, View view) {
            viewHolder.listener.onDiscountsFaqClicked();
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            String cta = model.getCta();
            TextView textView = this.cta;
            if (cta.length() > 0) {
                textView.setText(cta);
            }
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            int i = R.string.scanngo_accessibility_link;
            if (cta.length() == 0) {
                cta = ((RecyclerView.g0) this).itemView.getResources().getString(R.string.checkout_where_is_my_discount_title);
                Intrinsics.checkNotNullExpressionValue(cta, "getString(...)");
            }
            textView.setContentDescription(resources.getString(i, cta));
            textView.setOnClickListener(new View.OnClickListener() { // from class: g60.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FooterBagDiscountsFaqDa.ViewHolder.bind$lambda$0$1(this.a, view);
                }
            });
        }
    }

    public FooterBagDiscountsFaqDa(@NotNull FooterDiscountsFaqDaListener footerDiscountsFaqDaListener) {
        Intrinsics.checkNotNullParameter(footerDiscountsFaqDaListener, "listener");
        this.listener = footerDiscountsFaqDaListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent, this.listener);
    }

    public void onBindViewHolder(@Nullable ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        if (holder != null) {
            holder.bind(item);
        }
    }
}
