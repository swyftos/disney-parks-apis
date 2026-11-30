package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.support.review_selection.databinding.MaReviewSelectionPlansExpandedListBinding;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0004!\"#$B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u001a\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionPlansExpandedListBinding;", "closedIcon", "", "openIcon", "latestPlanState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "plansHeaderContainer", "setupView", "", "config", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;", "setAccessibilityFocusToHeader", "updateWarningViewConfigIfAccessibilityIsOn", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "warningConfig", "updateContainerStateUI", "containerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "plansState", "updateAccessibility", "ContainerState", "PlansState", "Config", "Companion", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAReviewSelectionExpandedPlansListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReviewSelectionExpandedPlansListView.kt\ncom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n1#2:193\n*E\n"})
public final class MAReviewSelectionExpandedPlansListView extends ConstraintLayout {
    private static final int DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS = 50;

    @NotNull
    private final AccessibilityManager accessibilityManager;

    @NotNull
    private final MaReviewSelectionPlansExpandedListBinding binding;

    @NotNull
    private final String closedIcon;

    @Nullable
    private PlansState latestPlanState;

    @NotNull
    private final String openIcon;

    @NotNull
    private final ConstraintLayout plansHeaderContainer;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;", "", "plansState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "onContainerStateChange", "Lkotlin/Function0;", "", "onGetContainerState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "<init>", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getPlansState", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "getOnContainerStateChange", "()Lkotlin/jvm/functions/Function0;", "getOnGetContainerState", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {

        @NotNull
        private final Function0<Unit> onContainerStateChange;

        @NotNull
        private final Function0<ContainerState> onGetContainerState;

        @NotNull
        private final PlansState plansState;

        /* JADX WARN: Multi-variable type inference failed */
        public Config(@NotNull PlansState plansState, @NotNull Function0<Unit> function0, @NotNull Function0<? extends ContainerState> function1) {
            Intrinsics.checkNotNullParameter(plansState, "plansState");
            Intrinsics.checkNotNullParameter(function0, "onContainerStateChange");
            Intrinsics.checkNotNullParameter(function1, "onGetContainerState");
            this.plansState = plansState;
            this.onContainerStateChange = function0;
            this.onGetContainerState = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config config, PlansState plansState, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                plansState = config.plansState;
            }
            if ((i & 2) != 0) {
                function0 = config.onContainerStateChange;
            }
            if ((i & 4) != 0) {
                function1 = config.onGetContainerState;
            }
            return config.copy(plansState, function0, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PlansState getPlansState() {
            return this.plansState;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.onContainerStateChange;
        }

        @NotNull
        public final Function0<ContainerState> component3() {
            return this.onGetContainerState;
        }

        @NotNull
        public final Config copy(@NotNull PlansState plansState, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function0<? extends ContainerState> onGetContainerState) {
            Intrinsics.checkNotNullParameter(plansState, "plansState");
            Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
            Intrinsics.checkNotNullParameter(onGetContainerState, "onGetContainerState");
            return new Config(plansState, onContainerStateChange, onGetContainerState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.plansState, config.plansState) && Intrinsics.areEqual(this.onContainerStateChange, config.onContainerStateChange) && Intrinsics.areEqual(this.onGetContainerState, config.onGetContainerState);
        }

        @NotNull
        public final Function0<Unit> getOnContainerStateChange() {
            return this.onContainerStateChange;
        }

        @NotNull
        public final Function0<ContainerState> getOnGetContainerState() {
            return this.onGetContainerState;
        }

        @NotNull
        public final PlansState getPlansState() {
            return this.plansState;
        }

        public int hashCode() {
            return (((this.plansState.hashCode() * 31) + this.onContainerStateChange.hashCode()) * 31) + this.onGetContainerState.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(plansState=" + this.plansState + ", onContainerStateChange=" + this.onContainerStateChange + ", onGetContainerState=" + this.onGetContainerState + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", "", "isExpanded", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "Opened", "Closed", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ContainerState {
        Opened(true),
        Closed(false);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final boolean isExpanded;

        ContainerState(boolean z) {
            this.isExpanded = z;
        }

        @NotNull
        public static EnumEntries<ContainerState> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: isExpanded, reason: from getter */
        public final boolean getIsExpanded() {
            return this.isExpanded;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Loading", "PlansRetrieved", "NoPlansFound", "Failure", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$Failure;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$Loading;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$NoPlansFound;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$PlansRetrieved;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PlansState {

        @NotNull
        private final TextWithAccessibility headerText;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$Failure;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "warningViewConfig", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "retryCTA", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;Lkotlin/jvm/functions/Function0;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getWarningViewConfig", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getRetryCTA", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends PlansState {

            @NotNull
            private final TextWithAccessibility headerText;

            @NotNull
            private final Function0<Unit> retryCTA;

            @NotNull
            private final MAWarningView.Config warningViewConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAWarningView.Config config, @NotNull Function0<Unit> function0) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
                Intrinsics.checkNotNullParameter(config, "warningViewConfig");
                Intrinsics.checkNotNullParameter(function0, "retryCTA");
                this.headerText = textWithAccessibility;
                this.warningViewConfig = config;
                this.retryCTA = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Failure copy$default(Failure failure, TextWithAccessibility textWithAccessibility, MAWarningView.Config config, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = failure.headerText;
                }
                if ((i & 2) != 0) {
                    config = failure.warningViewConfig;
                }
                if ((i & 4) != 0) {
                    function0 = failure.retryCTA;
                }
                return failure.copy(textWithAccessibility, config, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAWarningView.Config getWarningViewConfig() {
                return this.warningViewConfig;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.retryCTA;
            }

            @NotNull
            public final Failure copy(@NotNull TextWithAccessibility headerText, @NotNull MAWarningView.Config warningViewConfig, @NotNull Function0<Unit> retryCTA) {
                Intrinsics.checkNotNullParameter(headerText, "headerText");
                Intrinsics.checkNotNullParameter(warningViewConfig, "warningViewConfig");
                Intrinsics.checkNotNullParameter(retryCTA, "retryCTA");
                return new Failure(headerText, warningViewConfig, retryCTA);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.headerText, failure.headerText) && Intrinsics.areEqual(this.warningViewConfig, failure.warningViewConfig) && Intrinsics.areEqual(this.retryCTA, failure.retryCTA);
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView.PlansState
            @NotNull
            public TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            public final Function0<Unit> getRetryCTA() {
                return this.retryCTA;
            }

            @NotNull
            public final MAWarningView.Config getWarningViewConfig() {
                return this.warningViewConfig;
            }

            public int hashCode() {
                return (((this.headerText.hashCode() * 31) + this.warningViewConfig.hashCode()) * 31) + this.retryCTA.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(headerText=" + this.headerText + ", warningViewConfig=" + this.warningViewConfig + ", retryCTA=" + this.retryCTA + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$Loading;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends PlansState {

            @NotNull
            private final TextWithAccessibility headerText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
                this.headerText = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.headerText;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility headerText) {
                Intrinsics.checkNotNullParameter(headerText, "headerText");
                return new Loading(headerText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.headerText, ((Loading) other).headerText);
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView.PlansState
            @NotNull
            public TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            public int hashCode() {
                return this.headerText.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(headerText=" + this.headerText + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$NoPlansFound;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "noPlansText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getNoPlansText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NoPlansFound extends PlansState {

            @NotNull
            private final TextWithAccessibility headerText;

            @NotNull
            private final TextWithAccessibility noPlansText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NoPlansFound(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "noPlansText");
                this.headerText = textWithAccessibility;
                this.noPlansText = textWithAccessibility2;
            }

            public static /* synthetic */ NoPlansFound copy$default(NoPlansFound noPlansFound, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = noPlansFound.headerText;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = noPlansFound.noPlansText;
                }
                return noPlansFound.copy(textWithAccessibility, textWithAccessibility2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getNoPlansText() {
                return this.noPlansText;
            }

            @NotNull
            public final NoPlansFound copy(@NotNull TextWithAccessibility headerText, @NotNull TextWithAccessibility noPlansText) {
                Intrinsics.checkNotNullParameter(headerText, "headerText");
                Intrinsics.checkNotNullParameter(noPlansText, "noPlansText");
                return new NoPlansFound(headerText, noPlansText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoPlansFound)) {
                    return false;
                }
                NoPlansFound noPlansFound = (NoPlansFound) other;
                return Intrinsics.areEqual(this.headerText, noPlansFound.headerText) && Intrinsics.areEqual(this.noPlansText, noPlansFound.noPlansText);
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView.PlansState
            @NotNull
            public TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            public final TextWithAccessibility getNoPlansText() {
                return this.noPlansText;
            }

            public int hashCode() {
                return (this.headerText.hashCode() * 31) + this.noPlansText.hashCode();
            }

            @NotNull
            public String toString() {
                return "NoPlansFound(headerText=" + this.headerText + ", noPlansText=" + this.noPlansText + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState$PlansRetrieved;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$PlansState;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "plansDuringThisTime", "", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPlansDuringThisTime", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PlansRetrieved extends PlansState {

            @NotNull
            private final TextWithAccessibility headerText;

            @NotNull
            private final List<String> plansDuringThisTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PlansRetrieved(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<String> list) {
                super(textWithAccessibility, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
                Intrinsics.checkNotNullParameter(list, "plansDuringThisTime");
                this.headerText = textWithAccessibility;
                this.plansDuringThisTime = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PlansRetrieved copy$default(PlansRetrieved plansRetrieved, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = plansRetrieved.headerText;
                }
                if ((i & 2) != 0) {
                    list = plansRetrieved.plansDuringThisTime;
                }
                return plansRetrieved.copy(textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            public final List<String> component2() {
                return this.plansDuringThisTime;
            }

            @NotNull
            public final PlansRetrieved copy(@NotNull TextWithAccessibility headerText, @NotNull List<String> plansDuringThisTime) {
                Intrinsics.checkNotNullParameter(headerText, "headerText");
                Intrinsics.checkNotNullParameter(plansDuringThisTime, "plansDuringThisTime");
                return new PlansRetrieved(headerText, plansDuringThisTime);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlansRetrieved)) {
                    return false;
                }
                PlansRetrieved plansRetrieved = (PlansRetrieved) other;
                return Intrinsics.areEqual(this.headerText, plansRetrieved.headerText) && Intrinsics.areEqual(this.plansDuringThisTime, plansRetrieved.plansDuringThisTime);
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView.PlansState
            @NotNull
            public TextWithAccessibility getHeaderText() {
                return this.headerText;
            }

            @NotNull
            public final List<String> getPlansDuringThisTime() {
                return this.plansDuringThisTime;
            }

            public int hashCode() {
                return (this.headerText.hashCode() * 31) + this.plansDuringThisTime.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlansRetrieved(headerText=" + this.headerText + ", plansDuringThisTime=" + this.plansDuringThisTime + ")";
            }
        }

        public /* synthetic */ PlansState(TextWithAccessibility textWithAccessibility, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility);
        }

        @NotNull
        public TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        private PlansState(TextWithAccessibility textWithAccessibility) {
            this.headerText = textWithAccessibility;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContainerState.values().length];
            try {
                iArr[ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContainerState.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAReviewSelectionExpandedPlansListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit setupView$lambda$0(MAReviewSelectionExpandedPlansListView mAReviewSelectionExpandedPlansListView, Config config) throws NoWhenBranchMatchedException {
        TextWithAccessibility headerText;
        PlansState plansState = mAReviewSelectionExpandedPlansListView.latestPlanState;
        if (plansState instanceof PlansState.Loading) {
            mAReviewSelectionExpandedPlansListView.announceForAccessibility((plansState == null || (headerText = plansState.getHeaderText()) == null) ? null : headerText.getAccessibilityText());
        }
        config.getOnContainerStateChange().invoke();
        mAReviewSelectionExpandedPlansListView.updateContainerStateUI((ContainerState) config.getOnGetContainerState().invoke(), mAReviewSelectionExpandedPlansListView.latestPlanState);
        return Unit.INSTANCE;
    }

    private final void updateAccessibility(final ContainerState containerState, PlansState plansState) {
        String text;
        ConstraintLayout constraintLayout = this.binding.clMaReviewSelectionPlansHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clMaReviewSelectionPlansHeaderContainer");
        if (plansState instanceof PlansState.Loading) {
            text = ((PlansState.Loading) plansState).getHeaderText().getText();
        } else {
            String accessibilityText = plansState.getHeaderText().getAccessibilityText();
            AccessibilityManagerExtensionsKt.announceMessage$default(this.accessibilityManager, accessibilityText, 0, 2, (Object) null);
            text = accessibilityText;
        }
        constraintLayout.setContentDescription(text);
        r0.n0(constraintLayout, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView.updateAccessibility.2
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
                if (containerState.getIsExpanded()) {
                    info.b(j.a.x);
                    info.h0(j.a.w);
                } else {
                    info.b(j.a.w);
                    info.h0(j.a.x);
                }
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateContainerStateUI(ContainerState containerState, PlansState plansState) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[containerState.ordinal()];
        if (i == 1) {
            this.binding.tvMaReviewSelectionPlansHeaderIcon.setText(this.openIcon);
            this.binding.planContainer.setVisibility(0);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.tvMaReviewSelectionPlansHeaderIcon.setText(this.closedIcon);
            this.binding.planContainer.setVisibility(8);
        }
        if (plansState != null) {
            updateAccessibility(containerState, plansState);
        }
    }

    private final MAWarningView.Config updateWarningViewConfigIfAccessibilityIsOn(MAWarningView.Config warningConfig) {
        if (!AccessibilityManagerExtensionsKt.isScreenReaderOn(this.accessibilityManager)) {
            return warningConfig;
        }
        final MAWarningView.RetryAction retryAction = warningConfig.getRetryAction();
        return MAWarningView.Config.copy$default(warningConfig, (MAAssetType) null, 0, 0, (TextWithAccessibility) null, (MAAssetTypeRendererFactory) null, (ViewMargins) null, false, 0, false, retryAction != null ? MAWarningView.RetryAction.copy$default(retryAction, (TextWithAccessibility) null, new Function0() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.b
            public final Object invoke() {
                return MAReviewSelectionExpandedPlansListView.updateWarningViewConfigIfAccessibilityIsOn$lambda$0(this.a, retryAction);
            }
        }, 1, (Object) null) : null, 511, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateWarningViewConfigIfAccessibilityIsOn$lambda$0(MAReviewSelectionExpandedPlansListView mAReviewSelectionExpandedPlansListView, MAWarningView.RetryAction retryAction) {
        mAReviewSelectionExpandedPlansListView.plansHeaderContainer.sendAccessibilityEvent(8);
        retryAction.getRetryCTA().invoke();
        return Unit.INSTANCE;
    }

    public final void setAccessibilityFocusToHeader() {
        this.plansHeaderContainer.requestFocus();
        this.plansHeaderContainer.sendAccessibilityEvent(8);
        this.plansHeaderContainer.sendAccessibilityEvent(32768);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setupView(@NotNull final Config config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        this.latestPlanState = config.getPlansState();
        this.binding.tvMaReviewSelectionPlansHeaderIcon.setText(this.closedIcon);
        this.binding.tvMaReviewSelectionPlansHeaderIcon.setVisibility(0);
        this.binding.tvMaReviewSelectionPlansHeaderText.setText(config.getPlansState().getHeaderText().getText());
        ConstraintLayout constraintLayout = this.binding.clMaReviewSelectionPlansHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clMaReviewSelectionPlansHeaderContainer");
        ViewExtensionsKt.setOnDebouncedClickListener(constraintLayout, DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS, new Function0() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.a
            public final Object invoke() {
                return MAReviewSelectionExpandedPlansListView.setupView$lambda$0(this.a, config);
            }
        });
        PlansState plansState = config.getPlansState();
        if (plansState instanceof PlansState.Loading) {
            this.binding.plansLoader.setVisibility(0);
            this.binding.warningView.setVisibility(8);
            this.binding.lvMaReviewSelectionPlansList.setVisibility(8);
            this.binding.warningView.setVisibility(8);
            this.binding.tvNoPlansFound.setVisibility(8);
        } else if (plansState instanceof PlansState.PlansRetrieved) {
            this.binding.plansLoader.setVisibility(8);
            this.binding.lvMaReviewSelectionPlansList.setVisibility(0);
            MAReviewSelectionPlansDuringThisTimeAdapter mAReviewSelectionPlansDuringThisTimeAdapter = new MAReviewSelectionPlansDuringThisTimeAdapter(((PlansState.PlansRetrieved) plansState).getPlansDuringThisTime());
            this.binding.lvMaReviewSelectionPlansList.setHasFixedSize(true);
            this.binding.lvMaReviewSelectionPlansList.setAdapter(mAReviewSelectionPlansDuringThisTimeAdapter);
            this.binding.lvMaReviewSelectionPlansList.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
            mAReviewSelectionPlansDuringThisTimeAdapter.notifyDataSetChanged();
        } else if (plansState instanceof PlansState.Failure) {
            this.binding.plansLoader.setVisibility(8);
            this.binding.warningView.setVisibility(0);
            this.binding.warningView.setConfig(updateWarningViewConfigIfAccessibilityIsOn(((PlansState.Failure) plansState).getWarningViewConfig()));
        } else {
            if (!(plansState instanceof PlansState.NoPlansFound)) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.plansLoader.setVisibility(8);
            this.binding.tvNoPlansFound.setVisibility(0);
            this.binding.tvNoPlansFound.setText(((PlansState.NoPlansFound) plansState).getNoPlansText().getText());
        }
        updateContainerStateUI((ContainerState) config.getOnGetContainerState().invoke(), this.latestPlanState);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAReviewSelectionExpandedPlansListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAReviewSelectionExpandedPlansListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.icon_norgie_closed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.closedIcon = string;
        String string2 = context.getString(R.string.icon_norgie_opened);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.openIcon = string2;
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        MaReviewSelectionPlansExpandedListBinding maReviewSelectionPlansExpandedListBindingInflate = MaReviewSelectionPlansExpandedListBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maReviewSelectionPlansExpandedListBindingInflate, "inflate(...)");
        this.binding = maReviewSelectionPlansExpandedListBindingInflate;
        setImportantForAccessibility(2);
        ConstraintLayout constraintLayout = maReviewSelectionPlansExpandedListBindingInflate.clMaReviewSelectionPlansHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clMaReviewSelectionPlansHeaderContainer");
        this.plansHeaderContainer = constraintLayout;
    }

    public /* synthetic */ MAReviewSelectionExpandedPlansListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
