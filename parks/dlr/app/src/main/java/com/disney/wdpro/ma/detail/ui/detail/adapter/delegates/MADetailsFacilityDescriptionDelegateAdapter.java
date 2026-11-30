package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewType;)V", "Companion", "PassDetailsFacilityDescriptionViewHolder", "PassDetailsFacilityDescriptionViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMADetailsFacilityDescriptionDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADetailsFacilityDescriptionDelegateAdapter.kt\ncom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,56:1\n106#2:57\n78#2,22:58\n*S KotlinDebug\n*F\n+ 1 MADetailsFacilityDescriptionDelegateAdapter.kt\ncom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter\n*L\n28#1:57\n28#1:58,22\n*E\n"})
public final class MADetailsFacilityDescriptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PassDetailsFacilityDescriptionViewHolder, PassDetailsFacilityDescriptionViewType> {
    public static final int VIEW_TYPE = 706;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "descriptionView", "Landroid/widget/TextView;", "getDescriptionView", "()Landroid/widget/TextView;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class PassDetailsFacilityDescriptionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView descriptionView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsFacilityDescriptionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.facility_detail_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.descriptionView = (TextView) viewFindViewById;
        }

        @NotNull
        public final TextView getDescriptionView() {
            return this.descriptionView;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsFacilityDescriptionDelegateAdapter$PassDetailsFacilityDescriptionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "getViewType", "", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsFacilityDescriptionViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final String description;

        public PassDetailsFacilityDescriptionViewType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "description");
            this.description = str;
        }

        public static /* synthetic */ PassDetailsFacilityDescriptionViewType copy$default(PassDetailsFacilityDescriptionViewType passDetailsFacilityDescriptionViewType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = passDetailsFacilityDescriptionViewType.description;
            }
            return passDetailsFacilityDescriptionViewType.copy(str);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final PassDetailsFacilityDescriptionViewType copy(@NotNull String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            return new PassDetailsFacilityDescriptionViewType(description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PassDetailsFacilityDescriptionViewType) && Intrinsics.areEqual(this.description, ((PassDetailsFacilityDescriptionViewType) other).description);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public int getViewType() {
            return 706;
        }

        public int hashCode() {
            return this.description.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return (other instanceof PassDetailsFacilityDescriptionViewType) && Intrinsics.areEqual(this.description, ((PassDetailsFacilityDescriptionViewType) other).description);
        }

        @NotNull
        public String toString() {
            return "PassDetailsFacilityDescriptionViewType(description=" + this.description + ")";
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PassDetailsFacilityDescriptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsFacilityDescriptionViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_facility_description, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull PassDetailsFacilityDescriptionViewHolder holder, @NotNull PassDetailsFacilityDescriptionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Spanned spannedFromHtml = Html.fromHtml(item.getDescription(), 0);
        String string = spannedFromHtml.toString();
        int length = string.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(string.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        holder.getDescriptionView().setText(spannedFromHtml.subSequence(0, StringsKt.replace$default(StringsKt.replace$default(new Regex("[.][—]").replace(string.subSequence(i, length + 1).toString(), ". —"), "<li>", "<br/>&#8226;&nbsp;&nbsp;", false, 4, (Object) null), "</li>", "", false, 4, (Object) null).length()));
        holder.getDescriptionView().setMovementMethod(LinkMovementMethod.getInstance());
    }
}
