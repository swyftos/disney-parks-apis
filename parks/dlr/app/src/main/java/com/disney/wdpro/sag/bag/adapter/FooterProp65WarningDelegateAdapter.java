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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Prop65ViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Prop65ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Prop65ViewHolder;Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Model;)V", "Companion", "Prop65ViewHolder", "Model", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FooterProp65WarningDelegateAdapter implements c<Prop65ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 4207;

    @NotNull
    private static final String WARNING_ICON_PLACE_HOLDER = "warning-icon-placeholder";

    @NotNull
    private static final String WARNING_KEYWORD = "WARNING: ";

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0010*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Prop65ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Landroid/view/ViewGroup;)V", "", "text", "getTextWithBoldTags", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Model;", ScanAndGoApiPathConstants.PATH_ITEM, "", "bind", "(Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Model;)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "warningText", "Landroid/widget/TextView;", "Landroid/view/View;", "divider", "Landroid/view/View;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Prop65ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;
        private final View divider;
        private final TextView warningText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Prop65ViewHolder(@NotNull ViewGroup viewGroup) {
            super(ViewGroupExtensionsKt.inflate(viewGroup, R.layout.item_scanandgo_prop_65_warning));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.warningText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.prop65_warning_cta);
            this.divider = ((RecyclerView.g0) this).itemView.findViewById(R.id.prop65_warning_divider);
        }

        private final String getTextWithBoldTags(String text) {
            String string = ((RecyclerView.g0) this).itemView.getResources().getString(R.string.scanngo_bold_text_format, text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public final void bind(@NotNull Model item) {
            String str;
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            if (item.getWarning().length() > 0) {
                String textWithBoldTags = getTextWithBoldTags(item.getAsterisk());
                if (item.getAsterisk().length() == 0) {
                    str = "warning-icon-placeholder " + item.getWarning();
                } else {
                    str = textWithBoldTags + " warning-icon-placeholder " + item.getWarning();
                }
                String strReplace$default = StringsKt.replace$default(str, FooterProp65WarningDelegateAdapter.WARNING_KEYWORD, getTextWithBoldTags(FooterProp65WarningDelegateAdapter.WARNING_KEYWORD), false, 4, (Object) null);
                TextView textView = this.warningText;
                Intrinsics.checkNotNullExpressionValue(textView, "warningText");
                ViewExtensionsKt.textWithFormat(textView, strReplace$default);
                TextView textView2 = this.warningText;
                Intrinsics.checkNotNullExpressionValue(textView2, "warningText");
                ViewExtensionsKt.replacePlaceHolderWithDrawable(textView2, FooterProp65WarningDelegateAdapter.WARNING_ICON_PLACE_HOLDER, R.drawable.scanandgo_icon_warning, ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelOffset(R.dimen.scanngo_prop65_warning_icon_width), ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelOffset(R.dimen.scanngo_prop65_warning_icon_height));
                View view = this.divider;
                Intrinsics.checkNotNullExpressionValue(view, "divider");
                ViewExtensionsKt.makeVisibleElseGone(view, item.getWithDivider());
            }
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/FooterProp65WarningDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "warning", "", "asterisk", "withDivider", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getWarning", "()Ljava/lang/String;", "getAsterisk", "getWithDivider", "()Z", "getViewType", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {

        @NotNull
        private final String asterisk;

        @NotNull
        private final String warning;
        private final boolean withDivider;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        public Model(@NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "warning");
            Intrinsics.checkNotNullParameter(str2, "asterisk");
            this.warning = str;
            this.asterisk = str2;
            this.withDivider = z;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        public final String getAsterisk() {
            return this.asterisk;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4207;
        }

        @NotNull
        public final String getWarning() {
            return this.warning;
        }

        public final boolean getWithDivider() {
            return this.withDivider;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.warning);
            dest.writeString(this.asterisk);
            dest.writeInt(this.withDivider ? 1 : 0);
        }

        public /* synthetic */ Model(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z);
        }
    }

    @NotNull
    public Prop65ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new Prop65ViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull Prop65ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
