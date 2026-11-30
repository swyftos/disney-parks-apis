package com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.OrionBookedExperienceHeaderBinding;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$OrionBookedExperienceHeaderViewType;", "<init>", "()V", "Ljava/time/LocalDate;", "startDate", "", "todayLabel", "getDateText", "(Ljava/time/LocalDate;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$OrionBookedExperienceHeaderViewType;)V", "Companion", "ViewHolder", "OrionBookedExperienceHeaderViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBookedExperienceHeaderDelegateAdapter implements c<ViewHolder, OrionBookedExperienceHeaderViewType> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1004;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionBookedExperienceHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionBookedExperienceHeaderBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$OrionBookedExperienceHeaderViewType;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$OrionBookedExperienceHeaderViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionBookedExperienceHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionBookedExperienceHeaderBinding;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "dateTextView", "subTitleTextView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 implements MAViewGroupExtensions {

        @NotNull
        private final OrionBookedExperienceHeaderBinding binding;

        @NotNull
        private final TextView dateTextView;

        @NotNull
        private final TextView subTitleTextView;
        final /* synthetic */ OrionBookedExperienceHeaderDelegateAdapter this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionBookedExperienceHeaderDelegateAdapter orionBookedExperienceHeaderDelegateAdapter, OrionBookedExperienceHeaderBinding orionBookedExperienceHeaderBinding) {
            super(orionBookedExperienceHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionBookedExperienceHeaderBinding, "binding");
            this.this$0 = orionBookedExperienceHeaderDelegateAdapter;
            this.binding = orionBookedExperienceHeaderBinding;
            TextView textView = orionBookedExperienceHeaderBinding.tvExperienceTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "tvExperienceTitle");
            this.titleTextView = textView;
            TextView textView2 = orionBookedExperienceHeaderBinding.tvExperienceDate;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvExperienceDate");
            this.dateTextView = textView2;
            TextView textView3 = orionBookedExperienceHeaderBinding.tvExperienceSubtitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvExperienceSubtitle");
            this.subTitleTextView = textView3;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull OrionBookedExperienceHeaderViewType model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.titleTextView.setText(model.getTitle().getText());
            if (model.getStartDate() != null) {
                this.dateTextView.setVisibility(0);
                this.dateTextView.setText(this.this$0.getDateText(model.getStartDate(), model.getOperationalDateToday()));
            } else {
                this.dateTextView.setVisibility(8);
            }
            this.subTitleTextView.setText(model.getSubtitle().getText());
            ((RecyclerView.g0) this).itemView.setContentDescription(model.getTitle().getAccessibilityText() + model.getSubtitle().getAccessibilityText());
        }

        @NotNull
        public final OrionBookedExperienceHeaderBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDateText(LocalDate startDate, String todayLabel) {
        boolean zAreEqual = Intrinsics.areEqual(startDate, LocalDate.now());
        String str = startDate.format(DateTimeFormatter.ofPattern("MMM dd"));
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
        OrionBookedExperienceHeaderBinding orionBookedExperienceHeaderBindingInflate = OrionBookedExperienceHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionBookedExperienceHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(this, orionBookedExperienceHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull OrionBookedExperienceHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J3\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0016HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$OrionBookedExperienceHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "startDate", "Ljava/time/LocalDate;", "operationalDateToday", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/time/LocalDate;Ljava/lang/String;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubtitle", "getStartDate", "()Ljava/time/LocalDate;", "getOperationalDateToday", "()Ljava/lang/String;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBookedExperienceHeaderViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final String operationalDateToday;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final TextWithAccessibility subtitle;

        @NotNull
        private final TextWithAccessibility title;

        public OrionBookedExperienceHeaderViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable LocalDate localDate, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "subtitle");
            Intrinsics.checkNotNullParameter(str, "operationalDateToday");
            this.title = textWithAccessibility;
            this.subtitle = textWithAccessibility2;
            this.startDate = localDate;
            this.operationalDateToday = str;
        }

        public static /* synthetic */ OrionBookedExperienceHeaderViewType copy$default(OrionBookedExperienceHeaderViewType orionBookedExperienceHeaderViewType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, LocalDate localDate, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionBookedExperienceHeaderViewType.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionBookedExperienceHeaderViewType.subtitle;
            }
            if ((i & 4) != 0) {
                localDate = orionBookedExperienceHeaderViewType.startDate;
            }
            if ((i & 8) != 0) {
                str = orionBookedExperienceHeaderViewType.operationalDateToday;
            }
            return orionBookedExperienceHeaderViewType.copy(textWithAccessibility, textWithAccessibility2, localDate, str);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof OrionBookedExperienceHeaderViewType)) {
                return false;
            }
            OrionBookedExperienceHeaderViewType orionBookedExperienceHeaderViewType = (OrionBookedExperienceHeaderViewType) other;
            return Intrinsics.areEqual(this.title, orionBookedExperienceHeaderViewType.title) && Intrinsics.areEqual(this.subtitle, orionBookedExperienceHeaderViewType.subtitle) && Intrinsics.areEqual(this.startDate, orionBookedExperienceHeaderViewType.startDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @NotNull
        public final OrionBookedExperienceHeaderViewType copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility subtitle, @Nullable LocalDate startDate, @NotNull String operationalDateToday) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
            return new OrionBookedExperienceHeaderViewType(title, subtitle, startDate, operationalDateToday);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBookedExperienceHeaderViewType)) {
                return false;
            }
            OrionBookedExperienceHeaderViewType orionBookedExperienceHeaderViewType = (OrionBookedExperienceHeaderViewType) other;
            return Intrinsics.areEqual(this.title, orionBookedExperienceHeaderViewType.title) && Intrinsics.areEqual(this.subtitle, orionBookedExperienceHeaderViewType.subtitle) && Intrinsics.areEqual(this.startDate, orionBookedExperienceHeaderViewType.startDate) && Intrinsics.areEqual(this.operationalDateToday, orionBookedExperienceHeaderViewType.operationalDateToday);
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
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 1004;
        }

        public int hashCode() {
            int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
            LocalDate localDate = this.startDate;
            return ((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.operationalDateToday.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof OrionBookedExperienceHeaderViewType;
        }

        @NotNull
        public String toString() {
            return "OrionBookedExperienceHeaderViewType(title=" + this.title + ", subtitle=" + this.subtitle + ", startDate=" + this.startDate + ", operationalDateToday=" + this.operationalDateToday + ")";
        }

        public /* synthetic */ OrionBookedExperienceHeaderViewType(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, LocalDate localDate, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, textWithAccessibility2, localDate, (i & 8) != 0 ? "" : str);
        }
    }
}
