package com.disney.wdpro.ma.orion.ui.pam_party_model;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContent;
import com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyModalNavData;
import com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyType;
import com.disney.wdpro.ma.orion.ui.pam_party_model.navigation.PamPurchasedPartyModelScreenNavigator;
import com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory.PamPurchasedPartyModalViewItemsFactory;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchaseAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDate;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u000234BI\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001e\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0016\u0010%\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u001f0-8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\"0-8F¢\u0006\u0006\u001a\u0004\b1\u0010/¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/navigation/PamPurchasedPartyModelScreenNavigator;", "pamPurchasedPartyModelScreenNavigator", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "orionCmsDynamicData", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory;Lcom/disney/wdpro/ma/orion/ui/pam_party_model/navigation/PamPurchasedPartyModelScreenNavigator;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyModalNavData;", "navData", "", "initialize", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyModalNavData;)V", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyModalViewItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/navigation/PamPurchasedPartyModelScreenNavigator;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState;", "_screenState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyNavState;", "_navState", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyModalNavData;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "getPartyHeading", "partyHeading", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "getNavState", "navState", "PamPurchasedPartyNavState", "PamPurchasedPartyModalScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyModalViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<PamPurchasedPartyNavState> _navState;

    @NotNull
    private r0<PamPurchasedPartyModalScreenState> _screenState;

    @NotNull
    private final MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent> contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;
    private PamPurchasedPartyModalNavData navData;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> orionCmsDynamicData;

    @NotNull
    private PamPurchasedPartyModelScreenNavigator pamPurchasedPartyModelScreenNavigator;
    private PamPurchasedPartyModalScreenContent screenContent;

    @NotNull
    private final PamPurchasedPartyModalViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState;", "", "<init>", "()V", "Loading", "DisplayOptions", "ScreenContentError", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState$DisplayOptions;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState$ScreenContentError;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PamPurchasedPartyModalScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState$DisplayOptions;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState;", "options", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayOptions extends PamPurchasedPartyModalScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> options;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayOptions(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "options");
                this.options = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = displayOptions.options;
                }
                return displayOptions.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.options;
            }

            @NotNull
            public final DisplayOptions copy(@NotNull List<? extends MADiffUtilAdapterItem> options) {
                Intrinsics.checkNotNullParameter(options, "options");
                return new DisplayOptions(options);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisplayOptions) && Intrinsics.areEqual(this.options, ((DisplayOptions) other).options);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getOptions() {
                return this.options;
            }

            public int hashCode() {
                return this.options.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayOptions(options=" + this.options + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends PamPurchasedPartyModalScreenState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.message = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.message;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Loading(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.message, ((Loading) other).message);
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(message=" + this.message + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState$ScreenContentError;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyModalScreenState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ScreenContentError extends PamPurchasedPartyModalScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final ScreenContentError INSTANCE = new ScreenContentError();

            private ScreenContentError() {
                super(null);
            }
        }

        public /* synthetic */ PamPurchasedPartyModalScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PamPurchasedPartyModalScreenState() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyNavState;", "", "<init>", "()V", "NavigateToPurchaseAnotherFlow", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyNavState$NavigateToPurchaseAnotherFlow;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PamPurchasedPartyNavState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyNavState$NavigateToPurchaseAnotherFlow;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModalViewModel$PamPurchasedPartyNavState;", "purchaseAnother", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;)V", "getPurchaseAnother", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToPurchaseAnotherFlow extends PamPurchasedPartyNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamPurchaseAnotherCTAData purchaseAnother;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToPurchaseAnotherFlow(@NotNull PamPurchaseAnotherCTAData pamPurchaseAnotherCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(pamPurchaseAnotherCTAData, "purchaseAnother");
                this.purchaseAnother = pamPurchaseAnotherCTAData;
            }

            @NotNull
            public final PamPurchaseAnotherCTAData getPurchaseAnother() {
                return this.purchaseAnother;
            }
        }

        public /* synthetic */ PamPurchasedPartyNavState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PamPurchasedPartyNavState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam_party_model.PamPurchasedPartyModalViewModel$initialize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam_party_model.PamPurchasedPartyModalViewModel$initialize$1", f = "PamPurchasedPartyModalViewModel.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PamPurchasedPartyModalNavData $navData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PamPurchasedPartyModalNavData pamPurchasedPartyModalNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = pamPurchasedPartyModalNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PamPurchasedPartyModalViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object displayOptions;
            String operationalDateToday;
            CommonContent common;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PamPurchasedPartyModalViewModel.this._screenState.setValue(new PamPurchasedPartyModalScreenState.Loading(PamPurchasedPartyModalViewModel.this.getLoaderText()));
                r0 r0Var2 = PamPurchasedPartyModalViewModel.this._screenState;
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = PamPurchasedPartyModalViewModel.this.contentRepository;
                this.L$0 = r0Var2;
                this.label = 1;
                Object screenContent = mAScreenContentSuspendRepository.getScreenContent(this);
                if (screenContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = screenContent;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                if (!(this.$navData.getExperienceType() instanceof PamPurchasedPartyType.Bundle)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Success success2 = success;
                PamPurchasedPartyModalViewModel.this.screenContent = (PamPurchasedPartyModalScreenContent) success2.getData();
                PamPurchasedPartyModalViewItemsFactory pamPurchasedPartyModalViewItemsFactory = PamPurchasedPartyModalViewModel.this.viewItemsFactory;
                PamPurchasedPartyModalScreenContent pamPurchasedPartyModalScreenContent = (PamPurchasedPartyModalScreenContent) success2.getData();
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(((PamPurchasedPartyType.Bundle) this.$navData.getExperienceType()).getTitleText(), ((PamPurchasedPartyType.Bundle) this.$navData.getExperienceType()).getTitleAccessibility());
                LocalDate startDate = ((PamPurchasedPartyType.Bundle) this.$navData.getExperienceType()).getStartDate();
                List<ShowPartyGuests> showPartyGuests = ((PamPurchasedPartyType.Bundle) this.$navData.getExperienceType()).getShowPartyGuests();
                TextWithAccessibility partyHeading = PamPurchasedPartyModalViewModel.this.getPartyHeading();
                OrionCMSDocument orionCMSDocument = (OrionCMSDocument) PamPurchasedPartyModalViewModel.this.orionCmsDynamicData.getDocument();
                if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateToday = common.getOperationalDateToday()) == null) {
                    operationalDateToday = "";
                }
                displayOptions = new PamPurchasedPartyModalScreenState.DisplayOptions(pamPurchasedPartyModalViewItemsFactory.getViewItems(pamPurchasedPartyModalScreenContent, new PamPurchasedPartyModalViewItemsFactory.PamPurchasedPartyModalData(textWithAccessibility, startDate, showPartyGuests, partyHeading, operationalDateToday)));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                displayOptions = PamPurchasedPartyModalScreenState.ScreenContentError.INSTANCE;
            }
            r0Var.setValue(displayOptions);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PamPurchasedPartyModalViewModel(@NotNull MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent> mAScreenContentSuspendRepository, @NotNull PamPurchasedPartyModalViewItemsFactory pamPurchasedPartyModalViewItemsFactory, @NotNull PamPurchasedPartyModelScreenNavigator pamPurchasedPartyModelScreenNavigator, @NotNull o oVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(pamPurchasedPartyModalViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(pamPurchasedPartyModelScreenNavigator, "pamPurchasedPartyModelScreenNavigator");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "orionCmsDynamicData");
        this.contentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = pamPurchasedPartyModalViewItemsFactory;
        this.pamPurchasedPartyModelScreenNavigator = pamPurchasedPartyModelScreenNavigator;
        this.crashHelper = oVar;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.orionCmsDynamicData = magicAccessDynamicData;
        this._screenState = new r0<>();
        this._navState = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextWithAccessibility getLoaderText() {
        String text;
        String textAccessibility;
        CommonContent common;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.orionCmsDynamicData.getDocument();
        CommonContent.LoaderDocument loader = (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null) ? null : common.getLoader();
        if (loader == null || (text = loader.getText()) == null) {
            text = "Loading ...";
        }
        if (loader == null || (textAccessibility = loader.getTextAccessibility()) == null) {
            textAccessibility = "Loading";
        }
        return new TextWithAccessibility(text, textAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextWithAccessibility getPartyHeading() {
        String strReplace$default;
        CommonContent common;
        String selectedPartyTitle;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.orionCmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (selectedPartyTitle = common.getSelectedPartyTitle()) == null || (strReplace$default = StringsKt.replace$default(selectedPartyTitle, " ({party})", "", false, 4, (Object) null)) == null) {
            strReplace$default = "Your Party";
        }
        return new TextWithAccessibility(strReplace$default, (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final m0<PamPurchasedPartyNavState> getNavState() {
        return this._navState;
    }

    @NotNull
    public final m0<PamPurchasedPartyModalScreenState> getScreenState() {
        return this._screenState;
    }

    public final void initialize(@NotNull PamPurchasedPartyModalNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }
}
