package com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.PamPurchasedPartyHeaderBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$PamPurchasedPartyHeaderViewType;", "<init>", "()V", "Ljava/time/LocalDate;", "startDate", "", "todayLabel", "getDateText", "(Ljava/time/LocalDate;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$PamPurchasedPartyHeaderViewType;)V", "Companion", "ViewHolder", "PamPurchasedPartyHeaderViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyHeaderDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, PamPurchasedPartyHeaderViewType> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1014;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedPartyHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedPartyHeaderBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$PamPurchasedPartyHeaderViewType;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$PamPurchasedPartyHeaderViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedPartyHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedPartyHeaderBinding;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "dateTextView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 implements MAViewGroupExtensions {

        @NotNull
        private final PamPurchasedPartyHeaderBinding binding;

        @NotNull
        private final TextView dateTextView;
        final /* synthetic */ PamPurchasedPartyHeaderDelegateAdapter this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedPartyHeaderDelegateAdapter pamPurchasedPartyHeaderDelegateAdapter, PamPurchasedPartyHeaderBinding pamPurchasedPartyHeaderBinding) {
            super(pamPurchasedPartyHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(pamPurchasedPartyHeaderBinding, "binding");
            this.this$0 = pamPurchasedPartyHeaderDelegateAdapter;
            this.binding = pamPurchasedPartyHeaderBinding;
            TextView textView = pamPurchasedPartyHeaderBinding.tvExperienceTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "tvExperienceTitle");
            this.titleTextView = textView;
            TextView textView2 = pamPurchasedPartyHeaderBinding.tvExperienceDate;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvExperienceDate");
            this.dateTextView = textView2;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull PamPurchasedPartyHeaderViewType model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.titleTextView.setText(model.getTitle().getText());
            if (model.getStartDate() == null) {
                this.dateTextView.setVisibility(8);
            } else {
                this.dateTextView.setVisibility(0);
                this.dateTextView.setText(this.this$0.getDateText(model.getStartDate(), model.getOperationalDateToday()));
            }
        }

        @NotNull
        public final PamPurchasedPartyHeaderBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDateText(LocalDate startDate, String todayLabel) {
        boolean zAreEqual = Intrinsics.areEqual(startDate, LocalDate.now());
        String str = startDate.format(DateTimeFormatter.ofPattern("MMM d"));
        if (!zAreEqual || StringsKt.isBlank(todayLabel)) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        return todayLabel + ", " + str;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PamPurchasedPartyHeaderBinding pamPurchasedPartyHeaderBindingInflate = PamPurchasedPartyHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(pamPurchasedPartyHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(this, pamPurchasedPartyHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PamPurchasedPartyHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J)\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeaderDelegateAdapter$PamPurchasedPartyHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "startDate", "Ljava/time/LocalDate;", "operationalDateToday", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/time/LocalDate;Ljava/lang/String;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStartDate", "()Ljava/time/LocalDate;", "getOperationalDateToday", "()Ljava/lang/String;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedPartyHeaderViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final String operationalDateToday;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final TextWithAccessibility title;

        public PamPurchasedPartyHeaderViewType(@NotNull TextWithAccessibility textWithAccessibility, @Nullable LocalDate localDate, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(str, "operationalDateToday");
            this.title = textWithAccessibility;
            this.startDate = localDate;
            this.operationalDateToday = str;
        }

        public static /* synthetic */ PamPurchasedPartyHeaderViewType copy$default(PamPurchasedPartyHeaderViewType pamPurchasedPartyHeaderViewType, TextWithAccessibility textWithAccessibility, LocalDate localDate, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = pamPurchasedPartyHeaderViewType.title;
            }
            if ((i & 2) != 0) {
                localDate = pamPurchasedPartyHeaderViewType.startDate;
            }
            if ((i & 4) != 0) {
                str = pamPurchasedPartyHeaderViewType.operationalDateToday;
            }
            return pamPurchasedPartyHeaderViewType.copy(textWithAccessibility, localDate, str);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof PamPurchasedPartyHeaderViewType)) {
                return false;
            }
            PamPurchasedPartyHeaderViewType pamPurchasedPartyHeaderViewType = (PamPurchasedPartyHeaderViewType) other;
            return Intrinsics.areEqual(this.title, pamPurchasedPartyHeaderViewType.title) && Intrinsics.areEqual(this.startDate, pamPurchasedPartyHeaderViewType.startDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @NotNull
        public final PamPurchasedPartyHeaderViewType copy(@NotNull TextWithAccessibility title, @Nullable LocalDate startDate, @NotNull String operationalDateToday) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
            return new PamPurchasedPartyHeaderViewType(title, startDate, operationalDateToday);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedPartyHeaderViewType)) {
                return false;
            }
            PamPurchasedPartyHeaderViewType pamPurchasedPartyHeaderViewType = (PamPurchasedPartyHeaderViewType) other;
            return Intrinsics.areEqual(this.title, pamPurchasedPartyHeaderViewType.title) && Intrinsics.areEqual(this.startDate, pamPurchasedPartyHeaderViewType.startDate) && Intrinsics.areEqual(this.operationalDateToday, pamPurchasedPartyHeaderViewType.operationalDateToday);
        }

        @NotNull
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @Nullable
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 1014;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            LocalDate localDate = this.startDate;
            return ((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.operationalDateToday.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof PamPurchasedPartyHeaderViewType;
        }

        @NotNull
        public String toString() {
            return "PamPurchasedPartyHeaderViewType(title=" + this.title + ", startDate=" + this.startDate + ", operationalDateToday=" + this.operationalDateToday + ")";
        }

        public /* synthetic */ PamPurchasedPartyHeaderViewType(TextWithAccessibility textWithAccessibility, LocalDate localDate, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, localDate, (i & 4) != 0 ? "" : str);
        }
    }
}
