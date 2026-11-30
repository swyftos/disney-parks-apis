package com.disney.wdpro.ma.das.ui.booking.review_confirm;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV3;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmGuest;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.support.views.HyperionButton;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u00014B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0013H\u0002¢\u0006\u0004\b\u0011\u0010\u0014J\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0015H\u0002¢\u0006\u0004\b\u0011\u0010\u0016J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J7\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010!\u001a\u00020 2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u001e\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "dateTimeFormatter", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDynamicData;", "dynamicData", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$PartyContainerStateUpdated;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "toViewTypeList", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$PartyContainerStateUpdated;)Ljava/util/List;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$UnableToLoadAnything;", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$UnableToLoadAnything;)Ljava/util/List;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$WithExperiences;", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$WithExperiences;)Ljava/util/List;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmGuest;", "guests", "Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "mapGuests", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Ljava/time/LocalDate;", "validOnDate", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "screenContent", "Lkotlin/Function0;", _UrlKt.FRAGMENT_ENCODE_SET, "onSeeImportantDetailsClicked", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "getExperienceDetailsViewType", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState;", "screenState", "getViewTypes", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState;)Ljava/util/List;", "existingViewTypes", "onViewMyPlansCtaClicked", "getConfirmStateViewTypes", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "ScreenState", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasReviewConfirmViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasReviewConfirmViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,352:1\n1563#2:353\n1634#2,3:354\n*S KotlinDebug\n*F\n+ 1 DasReviewConfirmViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory\n*L\n252#1:353\n252#1:354,3\n*E\n"})
public final class DasReviewConfirmViewTypeFactory implements MACoreCollectionExtensions {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final DasDisplayDateTimeFormatter dateTimeFormatter;

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> dynamicData;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "WithExperiences", "UnableToLoadAnything", "PartyContainerStateUpdated", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$PartyContainerStateUpdated;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$UnableToLoadAnything;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$WithExperiences;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$PartyContainerStateUpdated;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState;", "items", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "containerState", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "getContainerState", "()Z", "component1", "component2", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyContainerStateUpdated extends ScreenState {
            public static final int $stable = 8;
            private final boolean containerState;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PartyContainerStateUpdated(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                this.items = list;
                this.containerState = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PartyContainerStateUpdated copy$default(PartyContainerStateUpdated partyContainerStateUpdated, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = partyContainerStateUpdated.items;
                }
                if ((i & 2) != 0) {
                    z = partyContainerStateUpdated.containerState;
                }
                return partyContainerStateUpdated.copy(list, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getContainerState() {
                return this.containerState;
            }

            @NotNull
            public final PartyContainerStateUpdated copy(@NotNull List<? extends MADiffUtilAdapterItem> items, boolean containerState) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new PartyContainerStateUpdated(items, containerState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartyContainerStateUpdated)) {
                    return false;
                }
                PartyContainerStateUpdated partyContainerStateUpdated = (PartyContainerStateUpdated) other;
                return Intrinsics.areEqual(this.items, partyContainerStateUpdated.items) && this.containerState == partyContainerStateUpdated.containerState;
            }

            public final boolean getContainerState() {
                return this.containerState;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            public int hashCode() {
                return (this.items.hashCode() * 31) + Boolean.hashCode(this.containerState);
            }

            @NotNull
            public String toString() {
                return "PartyContainerStateUpdated(items=" + this.items + ", containerState=" + this.containerState + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$UnableToLoadAnything;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnableToLoadAnything extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final ReviewConfirmScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToLoadAnything(@NotNull ReviewConfirmScreenContent reviewConfirmScreenContent) {
                super(null);
                Intrinsics.checkNotNullParameter(reviewConfirmScreenContent, "screenContent");
                this.screenContent = reviewConfirmScreenContent;
            }

            public static /* synthetic */ UnableToLoadAnything copy$default(UnableToLoadAnything unableToLoadAnything, ReviewConfirmScreenContent reviewConfirmScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    reviewConfirmScreenContent = unableToLoadAnything.screenContent;
                }
                return unableToLoadAnything.copy(reviewConfirmScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ReviewConfirmScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final UnableToLoadAnything copy(@NotNull ReviewConfirmScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new UnableToLoadAnything(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnableToLoadAnything) && Intrinsics.areEqual(this.screenContent, ((UnableToLoadAnything) other).screenContent);
            }

            @NotNull
            public final ReviewConfirmScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnableToLoadAnything(screenContent=" + this.screenContent + ")";
            }
        }

        @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J¡\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\nHÆ\u0001J\u0013\u0010=\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0018\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState$WithExperiences;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewTypeFactory$ScreenState;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "validOnDate", "Ljava/time/LocalDate;", "startLocalDateTime", "Ljava/time/LocalDateTime;", "endLocalDateTime", "hasTimeChanged", _UrlKt.FRAGMENT_ENCODE_SET, "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmGuest;", "onPartyContainerState", "Lkotlin/Function1;", _UrlKt.FRAGMENT_ENCODE_SET, "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "onContinueCtaClicked", "showTimeSchedule", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "experienceEndsBeforeParkClose", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/time/LocalDate;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;ZLcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;Z)V", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getValidOnDate", "()Ljava/time/LocalDate;", "getStartLocalDateTime", "()Ljava/time/LocalDateTime;", "getEndLocalDateTime", "getHasTimeChanged", "()Z", "getScreenContent", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "getGuests", "()Ljava/util/List;", "getOnPartyContainerState", "()Lkotlin/jvm/functions/Function1;", "getOnSeeImportantDetailsClicked", "()Lkotlin/jvm/functions/Function0;", "getOnContinueCtaClicked", "getShowTimeSchedule", "()Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "getExperienceEndsBeforeParkClose", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WithExperiences extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final LocalDateTime endLocalDateTime;
            private final boolean experienceEndsBeforeParkClose;

            @NotNull
            private final Facility facility;

            @NotNull
            private final List<DasReviewAndConfirmGuest> guests;
            private final boolean hasTimeChanged;

            @NotNull
            private final Function0<Unit> onContinueCtaClicked;

            @NotNull
            private final Function1<Boolean, Unit> onPartyContainerState;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @NotNull
            private final ReviewConfirmScreenContent screenContent;

            @Nullable
            private final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule;

            @NotNull
            private final LocalDateTime startLocalDateTime;

            @NotNull
            private final LocalDate validOnDate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public WithExperiences(@NotNull Facility facility, @NotNull LocalDate localDate, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2, boolean z, @NotNull ReviewConfirmScreenContent reviewConfirmScreenContent, @NotNull List<DasReviewAndConfirmGuest> list, @NotNull Function1<? super Boolean, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function2, @Nullable SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(facility, "facility");
                Intrinsics.checkNotNullParameter(localDate, "validOnDate");
                Intrinsics.checkNotNullParameter(localDateTime, "startLocalDateTime");
                Intrinsics.checkNotNullParameter(localDateTime2, "endLocalDateTime");
                Intrinsics.checkNotNullParameter(reviewConfirmScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(list, "guests");
                Intrinsics.checkNotNullParameter(function1, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(function2, "onContinueCtaClicked");
                this.facility = facility;
                this.validOnDate = localDate;
                this.startLocalDateTime = localDateTime;
                this.endLocalDateTime = localDateTime2;
                this.hasTimeChanged = z;
                this.screenContent = reviewConfirmScreenContent;
                this.guests = list;
                this.onPartyContainerState = function1;
                this.onSeeImportantDetailsClicked = function0;
                this.onContinueCtaClicked = function2;
                this.showTimeSchedule = showTimeSchedule;
                this.experienceEndsBeforeParkClose = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WithExperiences copy$default(WithExperiences withExperiences, Facility facility, LocalDate localDate, LocalDateTime localDateTime, LocalDateTime localDateTime2, boolean z, ReviewConfirmScreenContent reviewConfirmScreenContent, List list, Function1 function1, Function0 function0, Function0 function2, SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    facility = withExperiences.facility;
                }
                if ((i & 2) != 0) {
                    localDate = withExperiences.validOnDate;
                }
                if ((i & 4) != 0) {
                    localDateTime = withExperiences.startLocalDateTime;
                }
                if ((i & 8) != 0) {
                    localDateTime2 = withExperiences.endLocalDateTime;
                }
                if ((i & 16) != 0) {
                    z = withExperiences.hasTimeChanged;
                }
                if ((i & 32) != 0) {
                    reviewConfirmScreenContent = withExperiences.screenContent;
                }
                if ((i & 64) != 0) {
                    list = withExperiences.guests;
                }
                if ((i & 128) != 0) {
                    function1 = withExperiences.onPartyContainerState;
                }
                if ((i & 256) != 0) {
                    function0 = withExperiences.onSeeImportantDetailsClicked;
                }
                if ((i & 512) != 0) {
                    function2 = withExperiences.onContinueCtaClicked;
                }
                if ((i & 1024) != 0) {
                    showTimeSchedule = withExperiences.showTimeSchedule;
                }
                if ((i & 2048) != 0) {
                    z2 = withExperiences.experienceEndsBeforeParkClose;
                }
                SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule2 = showTimeSchedule;
                boolean z3 = z2;
                Function0 function3 = function0;
                Function0 function4 = function2;
                List list2 = list;
                Function1 function5 = function1;
                boolean z4 = z;
                ReviewConfirmScreenContent reviewConfirmScreenContent2 = reviewConfirmScreenContent;
                return withExperiences.copy(facility, localDate, localDateTime, localDateTime2, z4, reviewConfirmScreenContent2, list2, function5, function3, function4, showTimeSchedule2, z3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Facility getFacility() {
                return this.facility;
            }

            @NotNull
            public final Function0<Unit> component10() {
                return this.onContinueCtaClicked;
            }

            @Nullable
            /* JADX INFO: renamed from: component11, reason: from getter */
            public final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule getShowTimeSchedule() {
                return this.showTimeSchedule;
            }

            /* JADX INFO: renamed from: component12, reason: from getter */
            public final boolean getExperienceEndsBeforeParkClose() {
                return this.experienceEndsBeforeParkClose;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LocalDateTime getStartLocalDateTime() {
                return this.startLocalDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final LocalDateTime getEndLocalDateTime() {
                return this.endLocalDateTime;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getHasTimeChanged() {
                return this.hasTimeChanged;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final ReviewConfirmScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<DasReviewAndConfirmGuest> component7() {
                return this.guests;
            }

            @NotNull
            public final Function1<Boolean, Unit> component8() {
                return this.onPartyContainerState;
            }

            @NotNull
            public final Function0<Unit> component9() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            public final WithExperiences copy(@NotNull Facility facility, @NotNull LocalDate validOnDate, @NotNull LocalDateTime startLocalDateTime, @NotNull LocalDateTime endLocalDateTime, boolean hasTimeChanged, @NotNull ReviewConfirmScreenContent screenContent, @NotNull List<DasReviewAndConfirmGuest> guests, @NotNull Function1<? super Boolean, Unit> onPartyContainerState, @NotNull Function0<Unit> onSeeImportantDetailsClicked, @NotNull Function0<Unit> onContinueCtaClicked, @Nullable SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean experienceEndsBeforeParkClose) {
                Intrinsics.checkNotNullParameter(facility, "facility");
                Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
                Intrinsics.checkNotNullParameter(startLocalDateTime, "startLocalDateTime");
                Intrinsics.checkNotNullParameter(endLocalDateTime, "endLocalDateTime");
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(guests, "guests");
                Intrinsics.checkNotNullParameter(onPartyContainerState, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(onContinueCtaClicked, "onContinueCtaClicked");
                return new WithExperiences(facility, validOnDate, startLocalDateTime, endLocalDateTime, hasTimeChanged, screenContent, guests, onPartyContainerState, onSeeImportantDetailsClicked, onContinueCtaClicked, showTimeSchedule, experienceEndsBeforeParkClose);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithExperiences)) {
                    return false;
                }
                WithExperiences withExperiences = (WithExperiences) other;
                return Intrinsics.areEqual(this.facility, withExperiences.facility) && Intrinsics.areEqual(this.validOnDate, withExperiences.validOnDate) && Intrinsics.areEqual(this.startLocalDateTime, withExperiences.startLocalDateTime) && Intrinsics.areEqual(this.endLocalDateTime, withExperiences.endLocalDateTime) && this.hasTimeChanged == withExperiences.hasTimeChanged && Intrinsics.areEqual(this.screenContent, withExperiences.screenContent) && Intrinsics.areEqual(this.guests, withExperiences.guests) && Intrinsics.areEqual(this.onPartyContainerState, withExperiences.onPartyContainerState) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, withExperiences.onSeeImportantDetailsClicked) && Intrinsics.areEqual(this.onContinueCtaClicked, withExperiences.onContinueCtaClicked) && Intrinsics.areEqual(this.showTimeSchedule, withExperiences.showTimeSchedule) && this.experienceEndsBeforeParkClose == withExperiences.experienceEndsBeforeParkClose;
            }

            @NotNull
            public final LocalDateTime getEndLocalDateTime() {
                return this.endLocalDateTime;
            }

            public final boolean getExperienceEndsBeforeParkClose() {
                return this.experienceEndsBeforeParkClose;
            }

            @NotNull
            public final Facility getFacility() {
                return this.facility;
            }

            @NotNull
            public final List<DasReviewAndConfirmGuest> getGuests() {
                return this.guests;
            }

            public final boolean getHasTimeChanged() {
                return this.hasTimeChanged;
            }

            @NotNull
            public final Function0<Unit> getOnContinueCtaClicked() {
                return this.onContinueCtaClicked;
            }

            @NotNull
            public final Function1<Boolean, Unit> getOnPartyContainerState() {
                return this.onPartyContainerState;
            }

            @NotNull
            public final Function0<Unit> getOnSeeImportantDetailsClicked() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            public final ReviewConfirmScreenContent getScreenContent() {
                return this.screenContent;
            }

            @Nullable
            public final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule getShowTimeSchedule() {
                return this.showTimeSchedule;
            }

            @NotNull
            public final LocalDateTime getStartLocalDateTime() {
                return this.startLocalDateTime;
            }

            @NotNull
            public final LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((((((this.facility.hashCode() * 31) + this.validOnDate.hashCode()) * 31) + this.startLocalDateTime.hashCode()) * 31) + this.endLocalDateTime.hashCode()) * 31) + Boolean.hashCode(this.hasTimeChanged)) * 31) + this.screenContent.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.onPartyContainerState.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode()) * 31) + this.onContinueCtaClicked.hashCode()) * 31;
                SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule = this.showTimeSchedule;
                return ((iHashCode + (showTimeSchedule == null ? 0 : showTimeSchedule.hashCode())) * 31) + Boolean.hashCode(this.experienceEndsBeforeParkClose);
            }

            @NotNull
            public String toString() {
                return "WithExperiences(facility=" + this.facility + ", validOnDate=" + this.validOnDate + ", startLocalDateTime=" + this.startLocalDateTime + ", endLocalDateTime=" + this.endLocalDateTime + ", hasTimeChanged=" + this.hasTimeChanged + ", screenContent=" + this.screenContent + ", guests=" + this.guests + ", onPartyContainerState=" + this.onPartyContainerState + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ", onContinueCtaClicked=" + this.onContinueCtaClicked + ", showTimeSchedule=" + this.showTimeSchedule + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ")";
            }
        }

        public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ScreenState() {
        }
    }

    @Inject
    public DasReviewConfirmViewTypeFactory(@NotNull Context context, @NotNull x xVar, @NotNull DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter, @NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(dasDisplayDateTimeFormatter, "dateTimeFormatter");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.context = context;
        this.time = xVar;
        this.dateTimeFormatter = dasDisplayDateTimeFormatter;
        this.dynamicData = magicAccessDynamicData;
    }

    private final MAReviewExperienceDetailsPriceDelegateAdapter.Model getExperienceDetailsViewType(Facility facility, LocalDate validOnDate, ReviewConfirmScreenContent screenContent, Function0<Unit> onSeeImportantDetailsClicked) {
        ReviewConfirmScreenContent reviewConfirmScreenContent;
        TextWithAccessibility accessibilityText;
        String operationalDateToday;
        String strReplace$default;
        CommonContent common;
        String name = facility.getName();
        String ancestorLand = facility.getAncestorLand();
        String heightInInches = FacilityExtensionsKt.getHeightInInches(facility);
        if (heightInInches.length() == 0) {
            accessibilityText = null;
            reviewConfirmScreenContent = screenContent;
        } else {
            reviewConfirmScreenContent = screenContent;
            accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(heightInInches, reviewConfirmScreenContent.getHeightRequirementAccessibilityText(heightInInches));
        }
        String date = this.dateTimeFormatter.formatDate(validOnDate);
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dynamicData.getDocument();
        if (dasCMSDocument == null || (common = dasCMSDocument.getCommon()) == null || (operationalDateToday = common.getOperationalDateToday()) == null) {
            operationalDateToday = "Today";
        }
        if (validOnDate.isEqual(TimeExtensionsKt.toLocalDate(this.time))) {
            strReplace$default = StringsKt.replace$default(reviewConfirmScreenContent.getValidDateText(), "{date}", operationalDateToday + ", " + date, false, 4, (Object) null);
        } else {
            strReplace$default = StringsKt.replace$default(reviewConfirmScreenContent.getValidDateText(), "{date}", date, false, 4, (Object) null);
        }
        String str = strReplace$default;
        Intrinsics.checkNotNull(name);
        Intrinsics.checkNotNull(ancestorLand);
        return new MAReviewExperienceDetailsPriceDelegateAdapter.Model(new MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState.Available(name, ancestorLand, accessibilityText, reviewConfirmScreenContent.getProductType(), str, (String) null, (TextWithAccessibility) null, reviewConfirmScreenContent.getImportantDetailsLink().getText(), onSeeImportantDetailsClicked, (MAAccessibleViewType) null, 608, (DefaultConstructorMarker) null));
    }

    private final List<MAReviewSelectionGuestModel> mapGuests(List<DasReviewAndConfirmGuest> guests) {
        List<DasReviewAndConfirmGuest> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DasReviewAndConfirmGuest dasReviewAndConfirmGuest : list) {
            arrayList.add(new MAReviewSelectionGuestModel(dasReviewAndConfirmGuest.getAvatar(), dasReviewAndConfirmGuest.getName(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    private final List<MADiffUtilAdapterItem> toViewTypeList(ScreenState.PartyContainerStateUpdated partyContainerStateUpdated) {
        List<MADiffUtilAdapterItem> listUpdate;
        MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType mAReviewSelectionPartyListViewType = (MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType) CollectionsKt.firstOrNull(CollectionsKt.filterIsInstance(partyContainerStateUpdated.getItems(), MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType.class));
        final MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType mAReviewSelectionPartyListViewTypeCopy$default = mAReviewSelectionPartyListViewType != null ? MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType.copy$default(mAReviewSelectionPartyListViewType, (TextWithAccessibility) null, (List) null, partyContainerStateUpdated.getContainerState(), (Function1) null, 11, (Object) null) : null;
        return (mAReviewSelectionPartyListViewTypeCopy$default == null || (listUpdate = update(partyContainerStateUpdated.getItems(), new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.review_confirm.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DasReviewConfirmViewTypeFactory.toViewTypeList$lambda$0$0((MADiffUtilAdapterItem) obj));
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.review_confirm.d
            public final Object invoke(Object obj) {
                return DasReviewConfirmViewTypeFactory.toViewTypeList$lambda$0$1(mAReviewSelectionPartyListViewTypeCopy$default, (MADiffUtilAdapterItem) obj);
            }
        })) == null) ? partyContainerStateUpdated.getItems() : listUpdate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toViewTypeList$lambda$0$0(MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mADiffUtilAdapterItem.getViewType() == MAReviewSelectionPartyListDelegateAdapter.Companion.getVIEW_TYPE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MADiffUtilAdapterItem toViewTypeList$lambda$0$1(MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType mAReviewSelectionPartyListViewType, MADiffUtilAdapterItem mADiffUtilAdapterItem) {
        Intrinsics.checkNotNullParameter(mADiffUtilAdapterItem, "it");
        return mAReviewSelectionPartyListViewType;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getConfirmStateViewTypes(@NotNull ReviewConfirmScreenContent screenContent, @NotNull List<? extends MADiffUtilAdapterItem> existingViewTypes, @NotNull Function0<Unit> onViewMyPlansCtaClicked) {
        TextWithAccessibility textWithAccessibilityEmpty;
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(existingViewTypes, "existingViewTypes");
        Intrinsics.checkNotNullParameter(onViewMyPlansCtaClicked, "onViewMyPlansCtaClicked");
        List<MADiffUtilAdapterItem> mutableList = CollectionsKt.toMutableList(existingViewTypes);
        MAHyperionButtonDelegateAdapter.Model model = (MAHyperionButtonDelegateAdapter.Model) CollectionsKt.lastOrNull(CollectionsKt.filterIsInstance(mutableList, MAHyperionButtonDelegateAdapter.Model.class));
        if (model != null) {
            mutableList.remove(model);
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(screenContent.getConfirmationDisclaimer().getTitle().getText(), new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_DarkBlue), 0).append((CharSequence) "\n").append(screenContent.getConfirmationDisclaimer().getMessage().getText(), new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_B2_DarkBlue), 0);
        String str = screenContent.getConfirmationDisclaimer().getTitle().getAccessibilityText() + screenContent.getConfirmationDisclaimer().getMessage().getAccessibilityText();
        Float fValueOf = Float.valueOf(16.0f);
        int i = R.style.TWDCFont_Heavy_B1_Hyperion900;
        int i2 = R.dimen.margin_normal;
        mutableList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(_UrlKt.FRAGMENT_ENCODE_SET, fValueOf, i, 2, new ViewMargins(i2, i2, i2, i2), MADisplayMessageDelegateAdapter.MessageType.SPANNABLE_STRING, str, SpannableString.valueOf(spannableStringBuilderAppend), (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1280, (DefaultConstructorMarker) null));
        ReviewConfirmScreenContent.ReviewStateScreenContent reviewStateScreenContent = (ReviewConfirmScreenContent.ReviewStateScreenContent) screenContent.getState().get("CONFIRMED");
        if (reviewStateScreenContent == null || (textWithAccessibilityEmpty = reviewStateScreenContent.getFooter()) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        TextWithAccessibility textWithAccessibility = textWithAccessibilityEmpty;
        int i3 = R.dimen.ma_review_selection_continue_button_height;
        int i4 = R.dimen.margin_normal;
        mutableList.add(new MAHyperionButtonDelegateAdapter.Model(textWithAccessibility, i3, onViewMyPlansCtaClicked, (HyperionButton.b) null, new ViewMargins(i4, i4, i4, i4), false, 40, (DefaultConstructorMarker) null));
        return mutableList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull ScreenState screenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        if (screenState instanceof ScreenState.WithExperiences) {
            return toViewTypeList((ScreenState.WithExperiences) screenState);
        }
        if (screenState instanceof ScreenState.UnableToLoadAnything) {
            return toViewTypeList((ScreenState.UnableToLoadAnything) screenState);
        }
        if (screenState instanceof ScreenState.PartyContainerStateUpdated) {
            return toViewTypeList((ScreenState.PartyContainerStateUpdated) screenState);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        return super.toArrayList(collection);
    }

    @NotNull
    public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        return super.transformMapValue(map, function1);
    }

    @NotNull
    public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
        return super.update(list, function1, function2);
    }

    private final List<MADiffUtilAdapterItem> toViewTypeList(ScreenState.UnableToLoadAnything unableToLoadAnything) {
        return CollectionsKt.listOf(new MAUnableToDisplayDelegateAdapter.Model(unableToLoadAnything.getScreenContent().getFailedToLoadAnythingError().getErrorMessage().getAssetType(), unableToLoadAnything.getScreenContent().getFailedToLoadAnythingError().getErrorMessage().getText()));
    }

    private final List<MADiffUtilAdapterItem> toViewTypeList(ScreenState.WithExperiences withExperiences) {
        String text;
        TextWithAccessibility textWithAccessibilityEmpty;
        DasTextWithIcon dasTextWithIcon;
        Float fValueOf = Float.valueOf(16.0f);
        ArrayList arrayList = new ArrayList();
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.zero_dimen;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.das_horizontal_line_color), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        arrayList.add(getExperienceDetailsViewType(withExperiences.getFacility(), withExperiences.getValidOnDate(), withExperiences.getScreenContent(), withExperiences.getOnSeeImportantDetailsClicked()));
        arrayList.add(mAHorzLineViewType);
        if (withExperiences.getFacility().getType().getType().equals("Attraction") && !withExperiences.getExperienceEndsBeforeParkClose()) {
            text = withExperiences.getScreenContent().getReturnTimeText(this.dateTimeFormatter.formatTime(withExperiences.getStartLocalDateTime())).getText();
        } else {
            text = withExperiences.getScreenContent().getReturnBetweenTimeText(this.dateTimeFormatter.formatTime(withExperiences.getStartLocalDateTime()), this.dateTimeFormatter.formatTime(withExperiences.getEndLocalDateTime())).getText();
        }
        int i3 = R.style.TWDCFont_Heavy_B1_Hyperion900;
        int i4 = R.dimen.margin_normal;
        arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, fValueOf, i3, 2, new ViewMargins(i4, R.dimen.margin_large, i4, R.dimen.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, text, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 1952, (DefaultConstructorMarker) null));
        if (withExperiences.getShowTimeSchedule() != null) {
            String text2 = withExperiences.getScreenContent().getReturnShowtimeText(this.dateTimeFormatter.formatTime(withExperiences.getShowTimeSchedule().getStartDateTime())).getText();
            int i5 = R.style.TWDCFont_Heavy_B1_Hyperion900;
            int i6 = R.dimen.margin_normal;
            arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, fValueOf, i5, 2, new ViewMargins(i6, i6, i6, R.dimen.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, text2, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 1952, (DefaultConstructorMarker) null));
        }
        if (withExperiences.getHasTimeChanged() && (dasTextWithIcon = (DasTextWithIcon) withExperiences.getScreenContent().getOfferTime().getState().get("CHANGED")) != null) {
            MAAssetType assetType = dasTextWithIcon.getAssetType();
            TextWithAccessibility text3 = dasTextWithIcon.getText();
            int i7 = R.color.hyperion_violet_900;
            int i8 = R.color.hyperion_violet_200;
            int i9 = R.dimen.margin_normal;
            int i10 = R.dimen.ma_margin_10;
            int i11 = R.dimen.zero_dimen;
            arrayList.add(new MAWarningDelegateAdapter.Model(assetType, text3, i7, i8, new ViewMargins(i9, i10, i11, i11), true));
        }
        int i12 = R.dimen.margin_normal;
        arrayList.add(MAHorzLineDelegateAdapter.MAHorzLineViewType.copy$default(mAHorzLineViewType, (MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i12, R.dimen.margin_large, i12, R.dimen.margin_xsmall), (Integer) null, (MADimensionSpec) null, 13, (Object) null));
        arrayList.add(new MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType(withExperiences.getScreenContent().getPartySectionTitleTextWithAccessibility(withExperiences.getGuests().size()), mapGuests(withExperiences.getGuests()), true, withExperiences.getOnPartyContainerState()));
        int i13 = R.dimen.margin_normal;
        int i14 = R.dimen.zero_dimen;
        arrayList.add(MAHorzLineDelegateAdapter.MAHorzLineViewType.copy$default(mAHorzLineViewType, (MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i13, i14, i13, i14), (Integer) null, (MADimensionSpec) null, 13, (Object) null));
        ReviewConfirmScreenContent.ReviewStateScreenContent reviewStateScreenContent = (ReviewConfirmScreenContent.ReviewStateScreenContent) withExperiences.getScreenContent().getState().get("AVAILABLE");
        if (reviewStateScreenContent == null || (textWithAccessibilityEmpty = reviewStateScreenContent.getFooter()) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        TextWithAccessibility textWithAccessibility = textWithAccessibilityEmpty;
        int i15 = R.dimen.ma_review_selection_continue_button_height;
        Function0<Unit> onContinueCtaClicked = withExperiences.getOnContinueCtaClicked();
        int i16 = R.dimen.margin_normal;
        arrayList.add(new MAHyperionButtonDelegateAdapter.Model(textWithAccessibility, i15, onContinueCtaClicked, (HyperionButton.b) null, new ViewMargins(i16, R.dimen.margin_large, i16, i16), false, 40, (DefaultConstructorMarker) null));
        return arrayList;
    }
}
