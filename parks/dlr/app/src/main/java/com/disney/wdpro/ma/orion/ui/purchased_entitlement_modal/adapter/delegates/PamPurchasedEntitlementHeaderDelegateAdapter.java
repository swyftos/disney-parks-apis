package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.orion.ui.databinding.PamPurchasedEntitlementHeaderBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$PamPurchasedEntitlementHeaderViewType;", "Lcom/disney/wdpro/commons/x;", "currentTime", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/time/LocalDate;", "startDate", "", "todayLabel", "getDateText", "(Ljava/time/LocalDate;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$PamPurchasedEntitlementHeaderViewType;)V", "Lcom/disney/wdpro/commons/x;", "Companion", "ViewHolder", "PamPurchasedEntitlementHeaderViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementHeaderDelegateAdapter implements c<ViewHolder, PamPurchasedEntitlementHeaderViewType> {
    public static final int VIEW_TYPE = 1011;

    @NotNull
    private final x currentTime;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementHeaderBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$PamPurchasedEntitlementHeaderViewType;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$PamPurchasedEntitlementHeaderViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementHeaderBinding;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "headerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "dateTextView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 implements MAViewGroupExtensions {

        @NotNull
        private final PamPurchasedEntitlementHeaderBinding binding;

        @NotNull
        private final TextView dateTextView;

        @NotNull
        private final ConstraintLayout headerView;
        final /* synthetic */ PamPurchasedEntitlementHeaderDelegateAdapter this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedEntitlementHeaderDelegateAdapter pamPurchasedEntitlementHeaderDelegateAdapter, PamPurchasedEntitlementHeaderBinding pamPurchasedEntitlementHeaderBinding) {
            super(pamPurchasedEntitlementHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(pamPurchasedEntitlementHeaderBinding, "binding");
            this.this$0 = pamPurchasedEntitlementHeaderDelegateAdapter;
            this.binding = pamPurchasedEntitlementHeaderBinding;
            ConstraintLayout constraintLayout = pamPurchasedEntitlementHeaderBinding.pamPurchasedEntitlementHeader;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "pamPurchasedEntitlementHeader");
            this.headerView = constraintLayout;
            TextView textView = pamPurchasedEntitlementHeaderBinding.tvExperienceTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "tvExperienceTitle");
            this.titleTextView = textView;
            TextView textView2 = pamPurchasedEntitlementHeaderBinding.tvExperienceDate;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvExperienceDate");
            this.dateTextView = textView2;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull PamPurchasedEntitlementHeaderViewType model) {
            Intrinsics.checkNotNullParameter(model, "model");
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(model.getAccessibilityRole(), this.headerView);
            applyContainerConfig(this.headerView, model.getContainerConfig());
            this.titleTextView.setText(model.getTitle().getText());
            if (model.getStartDate() == null) {
                this.dateTextView.setVisibility(8);
            } else {
                this.dateTextView.setVisibility(0);
                this.dateTextView.setText(this.this$0.getDateText(model.getStartDate(), model.getOperationalDateToday()));
            }
        }

        @NotNull
        public final PamPurchasedEntitlementHeaderBinding getBinding() {
            return this.binding;
        }
    }

    public PamPurchasedEntitlementHeaderDelegateAdapter(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "currentTime");
        this.currentTime = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDateText(LocalDate startDate, String todayLabel) {
        boolean zAreEqual = Intrinsics.areEqual(startDate, TimeExtensionsKt.toLocalDate(this.currentTime));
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
        PamPurchasedEntitlementHeaderBinding pamPurchasedEntitlementHeaderBindingInflate = PamPurchasedEntitlementHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(pamPurchasedEntitlementHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(this, pamPurchasedEntitlementHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PamPurchasedEntitlementHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J=\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u001cHÖ\u0001J\t\u0010'\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$PamPurchasedEntitlementHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "startDate", "Ljava/time/LocalDate;", "operationalDateToday", "", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/time/LocalDate;Ljava/lang/String;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getContainerConfig", "()Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStartDate", "()Ljava/time/LocalDate;", "getOperationalDateToday", "()Ljava/lang/String;", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedEntitlementHeaderViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAccessibleViewType accessibilityRole;

        @NotNull
        private final MAContainerConfig containerConfig;

        @NotNull
        private final String operationalDateToday;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final TextWithAccessibility title;

        public PamPurchasedEntitlementHeaderViewType(@NotNull MAContainerConfig mAContainerConfig, @NotNull TextWithAccessibility textWithAccessibility, @Nullable LocalDate localDate, @NotNull String str, @NotNull MAAccessibleViewType mAAccessibleViewType) {
            Intrinsics.checkNotNullParameter(mAContainerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(str, "operationalDateToday");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "accessibilityRole");
            this.containerConfig = mAContainerConfig;
            this.title = textWithAccessibility;
            this.startDate = localDate;
            this.operationalDateToday = str;
            this.accessibilityRole = mAAccessibleViewType;
        }

        public static /* synthetic */ PamPurchasedEntitlementHeaderViewType copy$default(PamPurchasedEntitlementHeaderViewType pamPurchasedEntitlementHeaderViewType, MAContainerConfig mAContainerConfig, TextWithAccessibility textWithAccessibility, LocalDate localDate, String str, MAAccessibleViewType mAAccessibleViewType, int i, Object obj) {
            if ((i & 1) != 0) {
                mAContainerConfig = pamPurchasedEntitlementHeaderViewType.containerConfig;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = pamPurchasedEntitlementHeaderViewType.title;
            }
            if ((i & 4) != 0) {
                localDate = pamPurchasedEntitlementHeaderViewType.startDate;
            }
            if ((i & 8) != 0) {
                str = pamPurchasedEntitlementHeaderViewType.operationalDateToday;
            }
            if ((i & 16) != 0) {
                mAAccessibleViewType = pamPurchasedEntitlementHeaderViewType.accessibilityRole;
            }
            MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
            LocalDate localDate2 = localDate;
            return pamPurchasedEntitlementHeaderViewType.copy(mAContainerConfig, textWithAccessibility, localDate2, str, mAAccessibleViewType2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof PamPurchasedEntitlementHeaderViewType)) {
                return false;
            }
            PamPurchasedEntitlementHeaderViewType pamPurchasedEntitlementHeaderViewType = (PamPurchasedEntitlementHeaderViewType) other;
            return Intrinsics.areEqual(this.title, pamPurchasedEntitlementHeaderViewType.title) && Intrinsics.areEqual(this.startDate, pamPurchasedEntitlementHeaderViewType.startDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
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
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @NotNull
        public final PamPurchasedEntitlementHeaderViewType copy(@NotNull MAContainerConfig containerConfig, @NotNull TextWithAccessibility title, @Nullable LocalDate startDate, @NotNull String operationalDateToday, @NotNull MAAccessibleViewType accessibilityRole) {
            Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
            Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
            return new PamPurchasedEntitlementHeaderViewType(containerConfig, title, startDate, operationalDateToday, accessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedEntitlementHeaderViewType)) {
                return false;
            }
            PamPurchasedEntitlementHeaderViewType pamPurchasedEntitlementHeaderViewType = (PamPurchasedEntitlementHeaderViewType) other;
            return Intrinsics.areEqual(this.containerConfig, pamPurchasedEntitlementHeaderViewType.containerConfig) && Intrinsics.areEqual(this.title, pamPurchasedEntitlementHeaderViewType.title) && Intrinsics.areEqual(this.startDate, pamPurchasedEntitlementHeaderViewType.startDate) && Intrinsics.areEqual(this.operationalDateToday, pamPurchasedEntitlementHeaderViewType.operationalDateToday) && Intrinsics.areEqual(this.accessibilityRole, pamPurchasedEntitlementHeaderViewType.accessibilityRole);
        }

        @NotNull
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @NotNull
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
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
            return 1011;
        }

        public int hashCode() {
            int iHashCode = ((this.containerConfig.hashCode() * 31) + this.title.hashCode()) * 31;
            LocalDate localDate = this.startDate;
            return ((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.operationalDateToday.hashCode()) * 31) + this.accessibilityRole.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof PamPurchasedEntitlementHeaderViewType;
        }

        @NotNull
        public String toString() {
            return "PamPurchasedEntitlementHeaderViewType(containerConfig=" + this.containerConfig + ", title=" + this.title + ", startDate=" + this.startDate + ", operationalDateToday=" + this.operationalDateToday + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public /* synthetic */ PamPurchasedEntitlementHeaderViewType(MAContainerConfig mAContainerConfig, TextWithAccessibility textWithAccessibility, LocalDate localDate, String str, MAAccessibleViewType mAAccessibleViewType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAContainerConfig, textWithAccessibility, localDate, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? MAAccessibleViewType.Header.INSTANCE : mAAccessibleViewType);
        }
    }
}
