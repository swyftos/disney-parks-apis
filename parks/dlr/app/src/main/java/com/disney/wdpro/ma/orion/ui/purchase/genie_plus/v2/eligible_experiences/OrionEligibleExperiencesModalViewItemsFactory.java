package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerStateKt;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionCtaWithListener;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesScreenState;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.UnableToDisplayModelConfig;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.model.EligibleExperienceItem;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessage;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import j3.g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0010\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "dynamicData", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "", "getHeightRequirementTemplate", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$ExperiencesRetrieved;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState$EligibleExperiencesRetrieved;", "toViewState", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$ExperiencesRetrieved;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState$EligibleExperiencesRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$UnableToDisplayExperiencesState;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState$UnableToDisplayExperiences;", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$UnableToDisplayExperiencesState;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState$UnableToDisplayExperiences;", "input", "getUIStateFor", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "loadingErrorMessage", "Lkotlin/Function0;", "", "onCloseCtaClicked", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$ScreenContentError;", "getContentErrorState", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$ScreenContentError;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "EligibleExperiencesRetrievalStates", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionEligibleExperiencesModalViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibleExperiencesModalViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n113#2:179\n113#2:184\n1563#3:180\n1634#3,3:181\n1563#3:185\n1634#3,3:186\n*S KotlinDebug\n*F\n+ 1 OrionEligibleExperiencesModalViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory\n*L\n110#1:179\n150#1:184\n111#1:180\n111#1:181,3\n151#1:185\n151#1:186,3\n*E\n"})
public final class OrionEligibleExperiencesModalViewItemsFactory implements OrionUIStateFactory<EligibleExperiencesRetrievalStates, OrionEligibleExperiencesScreenState> {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicData;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "ExperiencesRetrieved", "UnableToDisplayExperiencesState", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$ExperiencesRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$UnableToDisplayExperiencesState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class EligibleExperiencesRetrievalStates {
        public static final int $stable = 8;

        @NotNull
        private final OrionEligibleExperiencesV2ScreenContent screenContent;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$ExperiencesRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "facilities", "", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;Ljava/util/List;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "getFacilities", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExperiencesRetrieved extends EligibleExperiencesRetrievalStates {
            public static final int $stable = 8;

            @NotNull
            private final List<MAFacility> facilities;

            @NotNull
            private final OrionEligibleExperiencesV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExperiencesRetrieved(@NotNull OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent, @NotNull List<? extends MAFacility> list) {
                super(orionEligibleExperiencesV2ScreenContent, null);
                Intrinsics.checkNotNullParameter(orionEligibleExperiencesV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "facilities");
                this.screenContent = orionEligibleExperiencesV2ScreenContent;
                this.facilities = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ExperiencesRetrieved copy$default(ExperiencesRetrieved experiencesRetrieved, OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionEligibleExperiencesV2ScreenContent = experiencesRetrieved.screenContent;
                }
                if ((i & 2) != 0) {
                    list = experiencesRetrieved.facilities;
                }
                return experiencesRetrieved.copy(orionEligibleExperiencesV2ScreenContent, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionEligibleExperiencesV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<MAFacility> component2() {
                return this.facilities;
            }

            @NotNull
            public final ExperiencesRetrieved copy(@NotNull OrionEligibleExperiencesV2ScreenContent screenContent, @NotNull List<? extends MAFacility> facilities) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(facilities, "facilities");
                return new ExperiencesRetrieved(screenContent, facilities);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExperiencesRetrieved)) {
                    return false;
                }
                ExperiencesRetrieved experiencesRetrieved = (ExperiencesRetrieved) other;
                return Intrinsics.areEqual(this.screenContent, experiencesRetrieved.screenContent) && Intrinsics.areEqual(this.facilities, experiencesRetrieved.facilities);
            }

            @NotNull
            public final List<MAFacility> getFacilities() {
                return this.facilities;
            }

            @Override // com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewItemsFactory.EligibleExperiencesRetrievalStates
            @NotNull
            public OrionEligibleExperiencesV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.facilities.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExperiencesRetrieved(screenContent=" + this.screenContent + ", facilities=" + this.facilities + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates$UnableToDisplayExperiencesState;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory$EligibleExperiencesRetrievalStates;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "retryListener", "Lkotlin/Function0;", "", "closeCtaListener", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "getRetryListener", "()Lkotlin/jvm/functions/Function0;", "getCloseCtaListener", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToDisplayExperiencesState extends EligibleExperiencesRetrievalStates {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> closeCtaListener;

            @NotNull
            private final Function0<Unit> retryListener;

            @NotNull
            private final OrionEligibleExperiencesV2ScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToDisplayExperiencesState(@NotNull OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
                super(orionEligibleExperiencesV2ScreenContent, null);
                Intrinsics.checkNotNullParameter(orionEligibleExperiencesV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "retryListener");
                Intrinsics.checkNotNullParameter(function1, "closeCtaListener");
                this.screenContent = orionEligibleExperiencesV2ScreenContent;
                this.retryListener = function0;
                this.closeCtaListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UnableToDisplayExperiencesState copy$default(UnableToDisplayExperiencesState unableToDisplayExperiencesState, OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent, Function0 function0, Function0 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionEligibleExperiencesV2ScreenContent = unableToDisplayExperiencesState.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = unableToDisplayExperiencesState.retryListener;
                }
                if ((i & 4) != 0) {
                    function1 = unableToDisplayExperiencesState.closeCtaListener;
                }
                return unableToDisplayExperiencesState.copy(orionEligibleExperiencesV2ScreenContent, function0, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionEligibleExperiencesV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.retryListener;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.closeCtaListener;
            }

            @NotNull
            public final UnableToDisplayExperiencesState copy(@NotNull OrionEligibleExperiencesV2ScreenContent screenContent, @NotNull Function0<Unit> retryListener, @NotNull Function0<Unit> closeCtaListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(retryListener, "retryListener");
                Intrinsics.checkNotNullParameter(closeCtaListener, "closeCtaListener");
                return new UnableToDisplayExperiencesState(screenContent, retryListener, closeCtaListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnableToDisplayExperiencesState)) {
                    return false;
                }
                UnableToDisplayExperiencesState unableToDisplayExperiencesState = (UnableToDisplayExperiencesState) other;
                return Intrinsics.areEqual(this.screenContent, unableToDisplayExperiencesState.screenContent) && Intrinsics.areEqual(this.retryListener, unableToDisplayExperiencesState.retryListener) && Intrinsics.areEqual(this.closeCtaListener, unableToDisplayExperiencesState.closeCtaListener);
            }

            @NotNull
            public final Function0<Unit> getCloseCtaListener() {
                return this.closeCtaListener;
            }

            @NotNull
            public final Function0<Unit> getRetryListener() {
                return this.retryListener;
            }

            @Override // com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewItemsFactory.EligibleExperiencesRetrievalStates
            @NotNull
            public OrionEligibleExperiencesV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.retryListener.hashCode()) * 31) + this.closeCtaListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnableToDisplayExperiencesState(screenContent=" + this.screenContent + ", retryListener=" + this.retryListener + ", closeCtaListener=" + this.closeCtaListener + ")";
            }
        }

        public /* synthetic */ EligibleExperiencesRetrievalStates(OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionEligibleExperiencesV2ScreenContent);
        }

        @NotNull
        public OrionEligibleExperiencesV2ScreenContent getScreenContent() {
            return this.screenContent;
        }

        private EligibleExperiencesRetrievalStates(OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent) {
            this.screenContent = orionEligibleExperiencesV2ScreenContent;
        }
    }

    @Inject
    public OrionEligibleExperiencesModalViewItemsFactory(@NotNull o oVar, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.crashHelper = oVar;
        this.dynamicData = magicAccessDynamicData;
    }

    private final String getHeightRequirementTemplate() {
        ReviewOrder reviewOrder;
        String heightRequirementAccessibility;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicData.getDocument();
        return (orionCMSDocument == null || (reviewOrder = orionCMSDocument.getReviewOrder()) == null || (heightRequirementAccessibility = reviewOrder.getHeightRequirementAccessibility()) == null) ? "Guest must be: {height}" : heightRequirementAccessibility;
    }

    private final OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved toViewState(EligibleExperiencesRetrievalStates.ExperiencesRetrieved experiencesRetrieved) {
        EligibleExperienceItem.EligibleExperience eligibleExperience;
        MAAssetType.MAImageAsset mAImageAsset;
        String heightRequirementTemplate = getHeightRequirementTemplate();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(new EligibleExperienceItem.TitleHeader(experiencesRetrieved.getScreenContent().getTitle()));
        String str = null;
        listCreateListBuilder.add(new EligibleExperienceItem.Divider((MAPadding) null, 1, (DefaultConstructorMarker) null));
        listCreateListBuilder.add(new EligibleExperienceItem.Description(experiencesRetrieved.getScreenContent().getDescription()));
        float f = 16;
        listCreateListBuilder.add(new EligibleExperienceItem.Divider(MAPadding.copy-a9UjIt4$default(new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null), 0.0f, 0.0f, h.h(f), h.h(f), 3, (Object) null)));
        List<MAFacility> facilities = experiencesRetrieved.getFacilities();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(facilities, 10));
        Iterator<T> it = facilities.iterator();
        while (it.hasNext()) {
            MAFacility.MAAttraction mAAttraction = (MAFacility) it.next();
            if (mAAttraction instanceof MAFacility.MAAttraction) {
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                MAFacility.MAAttraction mAAttraction2 = mAAttraction;
                TextWithAccessibility accessibilityText = companion.toAccessibilityText(mAAttraction2.getName(), mAAttraction2.getName());
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(mAAttraction2.getParkName(), str, 2, str);
                TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(mAAttraction2.getHeight(), StringsKt.replace$default(heightRequirementTemplate, "{height}", mAAttraction2.getHeight(), false, 4, (Object) null));
                String imageUrl = mAAttraction2.getImageUrl();
                eligibleExperience = new EligibleExperienceItem.EligibleExperience(accessibilityText, textWithAccessibility, accessibilityText2, imageUrl != null ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageUrl, Integer.valueOf(R.drawable.card_placeholder), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : OrionEligibleExperiencesModalViewItemsFactoryKt.facilityFallback);
                str = null;
            } else if (mAAttraction instanceof MAFacility.MAEntertainment) {
                TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                MAFacility.MAEntertainment mAEntertainment = (MAFacility.MAEntertainment) mAAttraction;
                TextWithAccessibility accessibilityText3 = companion2.toAccessibilityText(mAEntertainment.getName(), mAEntertainment.getName());
                TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(mAEntertainment.getParkName(), (String) null, 2, (DefaultConstructorMarker) null);
                TextWithAccessibility textWithAccessibilityEmpty = companion2.empty();
                String imageUrl2 = mAEntertainment.getImageUrl();
                if (imageUrl2 != null) {
                    str = null;
                    mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageUrl2, Integer.valueOf(R.drawable.card_placeholder), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                } else {
                    str = null;
                    mAImageAsset = OrionEligibleExperiencesModalViewItemsFactoryKt.facilityFallback;
                }
                eligibleExperience = new EligibleExperienceItem.EligibleExperience(accessibilityText3, textWithAccessibility2, textWithAccessibilityEmpty, mAImageAsset);
            } else {
                str = null;
                this.crashHelper.recordHandledException(new IllegalStateException("Facility was not an Attraction. ID = " + mAAttraction.getDbId()));
                eligibleExperience = Unit.INSTANCE;
            }
            arrayList.add(eligibleExperience);
        }
        List listIntersperse = ListExtensionsKt.intersperse(arrayList, new EligibleExperienceItem.Divider(MAPadding.copy-a9UjIt4$default(new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null), 0.0f, 0.0f, h.h(f), h.h(f), 3, (Object) null)));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIntersperse, 10));
        for (Object obj : listIntersperse) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.model.EligibleExperienceItem");
            arrayList2.add(Boolean.valueOf(listCreateListBuilder.add((EligibleExperienceItem) obj)));
        }
        return new OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved(CollectionsKt.build(listCreateListBuilder));
    }

    @NotNull
    public final OrionEligibleExperiencesModalViewModel.ScreenContentError getContentErrorState(@NotNull OrionErrorMessage loadingErrorMessage, @NotNull Function0<Unit> onCloseCtaClicked) {
        Intrinsics.checkNotNullParameter(loadingErrorMessage, "loadingErrorMessage");
        Intrinsics.checkNotNullParameter(onCloseCtaClicked, "onCloseCtaClicked");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(loadingErrorMessage.getTitle(), loadingErrorMessage.getTitle());
        g3 bannerTitleTextStyle = BannerStateKt.getBannerTitleTextStyle();
        j.a aVar = j.b;
        return new OrionEligibleExperiencesModalViewModel.ScreenContentError(new MABannerConfig.BannerMessageWithCloseORRetry(new MATextStyleConfig(accessibilityText, aVar.f(), bannerTitleTextStyle, (MAPadding) null, 8, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText(loadingErrorMessage.getMessage(), loadingErrorMessage.getMessage()), aVar.f(), BannerStateKt.getBannerMessageTextStyle(), (MAPadding) null, 8, (DefaultConstructorMarker) null), new Visibility(true), false, onCloseCtaClicked, (Function0) null, onCloseCtaClicked, 40, (DefaultConstructorMarker) null));
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory
    @NotNull
    public OrionEligibleExperiencesScreenState getUIStateFor(@NotNull EligibleExperiencesRetrievalStates input) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input instanceof EligibleExperiencesRetrievalStates.ExperiencesRetrieved) {
            return toViewState((EligibleExperiencesRetrievalStates.ExperiencesRetrieved) input);
        }
        if (input instanceof EligibleExperiencesRetrievalStates.UnableToDisplayExperiencesState) {
            return toViewState((EligibleExperiencesRetrievalStates.UnableToDisplayExperiencesState) input);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final OrionEligibleExperiencesScreenState.UnableToDisplayExperiences toViewState(EligibleExperiencesRetrievalStates.UnableToDisplayExperiencesState unableToDisplayExperiencesState) {
        OrionEligibleExperiencesV2ScreenContent.OrionUnableToDisplayEligibleExperiences unableToDisplay = unableToDisplayExperiencesState.getScreenContent().getUnableToDisplay();
        return new OrionEligibleExperiencesScreenState.UnableToDisplayExperiences(new UnableToDisplayModelConfig(unableToDisplay.getTitle(), unableToDisplay.getDescription(), new OrionCtaWithListener(unableToDisplay.getPrimaryCta(), unableToDisplayExperiencesState.getRetryListener()), new OrionCtaWithListener(unableToDisplay.getSecondaryCta(), unableToDisplayExperiencesState.getCloseCtaListener())));
    }
}
