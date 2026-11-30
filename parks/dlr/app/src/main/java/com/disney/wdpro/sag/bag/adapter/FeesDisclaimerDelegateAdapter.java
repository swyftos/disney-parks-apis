package com.disney.wdpro.sag.bag.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.ext.ViewGroupExtensionsKt;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$FeesDisclaimerViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$FeesDisclaimerViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$FeesDisclaimerViewHolder;Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$Model;)V", "Companion", "FeesDisclaimerViewHolder", "Model", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FeesDisclaimerDelegateAdapter implements c<FeesDisclaimerViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 4211;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$FeesDisclaimerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$Model;", ScanAndGoApiPathConstants.PATH_ITEM, "", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$Model;)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "warningText", "Landroid/widget/TextView;", "Landroid/view/View;", "divider", "Landroid/view/View;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class FeesDisclaimerViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;
        private final View divider;
        private final TextView warningText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeesDisclaimerViewHolder(@NotNull ViewGroup viewGroup) {
            super(ViewGroupExtensionsKt.inflate(viewGroup, R.layout.item_scanandgo_prop_65_warning));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.warningText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.prop65_warning_cta);
            this.divider = ((RecyclerView.g0) this).itemView.findViewById(R.id.prop65_warning_divider);
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            String text = item.getText();
            if (text == null || text.length() <= 0) {
                TextView textView = this.warningText;
                Intrinsics.checkNotNullExpressionValue(textView, "warningText");
                ViewExtensionsKt.makeGone(textView);
            } else {
                this.warningText.setText(item.getText());
            }
            View view = this.divider;
            Intrinsics.checkNotNullExpressionValue(view, "divider");
            ViewExtensionsKt.makeGone(view);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FeesDisclaimerDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getViewType", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {

        @Nullable
        private final String text;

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

        public Model(@Nullable String str) {
            this.text = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4211;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.text);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public FeesDisclaimerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new FeesDisclaimerViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull FeesDisclaimerViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
