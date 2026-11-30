package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.models.MAAccessibilityInfoUIModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewType;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaHexToIconMapper", "Lkotlin/Function0;", "", "ctaListener", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewType;)V", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "Lkotlin/jvm/functions/Function0;", "Companion", "MADetailsAccessibilityOtherInfoViewHolder", "MADetailsAccessibilityOtherInfoViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsAccessibilityOtherInfoDelegateAdapter implements c<MADetailsAccessibilityOtherInfoViewHolder, MADetailsAccessibilityOtherInfoViewType> {
    public static final int VIEW_TYPE = 705;

    @Nullable
    private final Function0<Unit> ctaListener;

    @NotNull
    private final MAImageLoader imageLoader;

    @NotNull
    private final MAPeptasiaHexToPeptasiaIconMapper peptasiaHexToIconMapper;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailAccessibilityAndOtherInformationView;", "accessibiltyOtherInfoView", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailAccessibilityAndOtherInformationView;", "getAccessibiltyOtherInfoView", "()Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailAccessibilityAndOtherInformationView;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class MADetailsAccessibilityOtherInfoViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MADetailAccessibilityAndOtherInformationView accessibiltyOtherInfoView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADetailsAccessibilityOtherInfoViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Object objFindViewById = view.findViewById(R.id.accessibilityOtherInfoCustomView);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.accessibiltyOtherInfoView = (MADetailAccessibilityAndOtherInformationView) objFindViewById;
        }

        @NotNull
        public final MADetailAccessibilityAndOtherInformationView getAccessibiltyOtherInfoView() {
            return this.accessibiltyOtherInfoView;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0001H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0001H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JK\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u001bHÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityOtherInfoHeaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "accessibilityHeaderText", "accessibilityItems", "", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAAccessibilityInfoUIModel;", "hasHealthConcerns", "", "warningHeading", "warningMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAccessibilityOtherInfoHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAccessibilityHeaderText", "getAccessibilityItems", "()Ljava/util/List;", "getHasHealthConcerns", "()Z", "getWarningHeading", "getWarningMessage", "compareContentTo", MADetailCMSLabelInfo.OTHER, "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "hashCode", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class MADetailsAccessibilityOtherInfoViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility accessibilityHeaderText;

        @NotNull
        private final List<MAAccessibilityInfoUIModel> accessibilityItems;

        @NotNull
        private final TextWithAccessibility accessibilityOtherInfoHeaderText;
        private final boolean hasHealthConcerns;

        @NotNull
        private final TextWithAccessibility warningHeading;

        @NotNull
        private final TextWithAccessibility warningMessage;

        public MADetailsAccessibilityOtherInfoViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<MAAccessibilityInfoUIModel> list, boolean z, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "accessibilityOtherInfoHeaderText");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "accessibilityHeaderText");
            Intrinsics.checkNotNullParameter(list, "accessibilityItems");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "warningHeading");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "warningMessage");
            this.accessibilityOtherInfoHeaderText = textWithAccessibility;
            this.accessibilityHeaderText = textWithAccessibility2;
            this.accessibilityItems = list;
            this.hasHealthConcerns = z;
            this.warningHeading = textWithAccessibility3;
            this.warningMessage = textWithAccessibility4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MADetailsAccessibilityOtherInfoViewType copy$default(MADetailsAccessibilityOtherInfoViewType mADetailsAccessibilityOtherInfoViewType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, boolean z, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = mADetailsAccessibilityOtherInfoViewType.accessibilityOtherInfoHeaderText;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = mADetailsAccessibilityOtherInfoViewType.accessibilityHeaderText;
            }
            if ((i & 4) != 0) {
                list = mADetailsAccessibilityOtherInfoViewType.accessibilityItems;
            }
            if ((i & 8) != 0) {
                z = mADetailsAccessibilityOtherInfoViewType.hasHealthConcerns;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = mADetailsAccessibilityOtherInfoViewType.warningHeading;
            }
            if ((i & 32) != 0) {
                textWithAccessibility4 = mADetailsAccessibilityOtherInfoViewType.warningMessage;
            }
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
            TextWithAccessibility textWithAccessibility6 = textWithAccessibility4;
            return mADetailsAccessibilityOtherInfoViewType.copy(textWithAccessibility, textWithAccessibility2, list, z, textWithAccessibility5, textWithAccessibility6);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getAccessibilityOtherInfoHeaderText() {
            return this.accessibilityOtherInfoHeaderText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getAccessibilityHeaderText() {
            return this.accessibilityHeaderText;
        }

        @NotNull
        public final List<MAAccessibilityInfoUIModel> component3() {
            return this.accessibilityItems;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHasHealthConcerns() {
            return this.hasHealthConcerns;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getWarningHeading() {
            return this.warningHeading;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getWarningMessage() {
            return this.warningMessage;
        }

        @NotNull
        public final MADetailsAccessibilityOtherInfoViewType copy(@NotNull TextWithAccessibility accessibilityOtherInfoHeaderText, @NotNull TextWithAccessibility accessibilityHeaderText, @NotNull List<MAAccessibilityInfoUIModel> accessibilityItems, boolean hasHealthConcerns, @NotNull TextWithAccessibility warningHeading, @NotNull TextWithAccessibility warningMessage) {
            Intrinsics.checkNotNullParameter(accessibilityOtherInfoHeaderText, "accessibilityOtherInfoHeaderText");
            Intrinsics.checkNotNullParameter(accessibilityHeaderText, "accessibilityHeaderText");
            Intrinsics.checkNotNullParameter(accessibilityItems, "accessibilityItems");
            Intrinsics.checkNotNullParameter(warningHeading, "warningHeading");
            Intrinsics.checkNotNullParameter(warningMessage, "warningMessage");
            return new MADetailsAccessibilityOtherInfoViewType(accessibilityOtherInfoHeaderText, accessibilityHeaderText, accessibilityItems, hasHealthConcerns, warningHeading, warningMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MADetailsAccessibilityOtherInfoViewType)) {
                return false;
            }
            MADetailsAccessibilityOtherInfoViewType mADetailsAccessibilityOtherInfoViewType = (MADetailsAccessibilityOtherInfoViewType) other;
            return Intrinsics.areEqual(this.accessibilityOtherInfoHeaderText, mADetailsAccessibilityOtherInfoViewType.accessibilityOtherInfoHeaderText) && Intrinsics.areEqual(this.accessibilityHeaderText, mADetailsAccessibilityOtherInfoViewType.accessibilityHeaderText) && Intrinsics.areEqual(this.accessibilityItems, mADetailsAccessibilityOtherInfoViewType.accessibilityItems) && this.hasHealthConcerns == mADetailsAccessibilityOtherInfoViewType.hasHealthConcerns && Intrinsics.areEqual(this.warningHeading, mADetailsAccessibilityOtherInfoViewType.warningHeading) && Intrinsics.areEqual(this.warningMessage, mADetailsAccessibilityOtherInfoViewType.warningMessage);
        }

        @NotNull
        public final TextWithAccessibility getAccessibilityHeaderText() {
            return this.accessibilityHeaderText;
        }

        @NotNull
        public final List<MAAccessibilityInfoUIModel> getAccessibilityItems() {
            return this.accessibilityItems;
        }

        @NotNull
        public final TextWithAccessibility getAccessibilityOtherInfoHeaderText() {
            return this.accessibilityOtherInfoHeaderText;
        }

        public final boolean getHasHealthConcerns() {
            return this.hasHealthConcerns;
        }

        public int getViewType() {
            return 705;
        }

        @NotNull
        public final TextWithAccessibility getWarningHeading() {
            return this.warningHeading;
        }

        @NotNull
        public final TextWithAccessibility getWarningMessage() {
            return this.warningMessage;
        }

        public int hashCode() {
            return (((((((((this.accessibilityOtherInfoHeaderText.hashCode() * 31) + this.accessibilityHeaderText.hashCode()) * 31) + this.accessibilityItems.hashCode()) * 31) + Boolean.hashCode(this.hasHealthConcerns)) * 31) + this.warningHeading.hashCode()) * 31) + this.warningMessage.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            if (!(other instanceof MADetailsAccessibilityOtherInfoViewType)) {
                return false;
            }
            MADetailsAccessibilityOtherInfoViewType mADetailsAccessibilityOtherInfoViewType = (MADetailsAccessibilityOtherInfoViewType) other;
            return Intrinsics.areEqual(this.accessibilityItems, mADetailsAccessibilityOtherInfoViewType.accessibilityItems) && Intrinsics.areEqual(this.warningMessage, mADetailsAccessibilityOtherInfoViewType.warningMessage);
        }

        @NotNull
        public String toString() {
            return "MADetailsAccessibilityOtherInfoViewType(accessibilityOtherInfoHeaderText=" + this.accessibilityOtherInfoHeaderText + ", accessibilityHeaderText=" + this.accessibilityHeaderText + ", accessibilityItems=" + this.accessibilityItems + ", hasHealthConcerns=" + this.hasHealthConcerns + ", warningHeading=" + this.warningHeading + ", warningMessage=" + this.warningMessage + ")";
        }
    }

    public MADetailsAccessibilityOtherInfoDelegateAdapter(@NotNull MAImageLoader mAImageLoader, @NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "peptasiaHexToIconMapper");
        this.imageLoader = mAImageLoader;
        this.peptasiaHexToIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
        this.ctaListener = function0;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MADetailsAccessibilityOtherInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MADetailsAccessibilityOtherInfoViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_accessibility_other_info_custom_view, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MADetailsAccessibilityOtherInfoViewHolder holder, @NotNull MADetailsAccessibilityOtherInfoViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getAccessibiltyOtherInfoView().setupView(this.imageLoader, this.peptasiaHexToIconMapper, item.getAccessibilityOtherInfoHeaderText(), item.getAccessibilityHeaderText(), item.getAccessibilityItems(), item.getHasHealthConcerns(), item.getWarningHeading(), item.getWarningMessage(), this.ctaListener);
    }

    public /* synthetic */ MADetailsAccessibilityOtherInfoDelegateAdapter(MAImageLoader mAImageLoader, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAImageLoader, mAPeptasiaHexToPeptasiaIconMapper, (i & 4) != 0 ? null : function0);
    }
}
