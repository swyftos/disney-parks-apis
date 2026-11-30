package com.disney.wdpro.ma.orion.ui.confirm;

import android.text.SpannableString;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.FacilityExtensionsKt;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexExperienceDetailsDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u001b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0019j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory;", "", "Lyn/l;", "facilityRepository", "<init>", "(Lyn/l;)V", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "transformToItems", "(Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "Ljava/time/LocalDate;", "validOn", "Lkotlin/Function0;", "", "onSeeImportantDetailsClicked", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexExperienceDetailsDelegateAdapter$Model;", "getExperienceDetailsDiffUtilItem", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexExperienceDetailsDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyn/l;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectionConfirmedViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionConfirmedViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n1573#2:181\n1604#2,4:182\n*S KotlinDebug\n*F\n+ 1 OrionSelectionConfirmedViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory\n*L\n109#1:181\n109#1:182,4\n*E\n"})
public final class OrionSelectionConfirmedViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final l facilityRepository;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "SelectionConfirmedScreenState", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionSelectionConfirmedScreenContent screenContent;

        @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013HÆ\u0003Jq\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013HÆ\u0001J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "date", "Ljava/time/LocalDate;", "arriveBetweenStart", "Ljava/time/LocalTime;", "arriveBetweenEnd", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onPartyContainerState", "Lkotlin/Function1;", "", "", "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getDate", "()Ljava/time/LocalDate;", "getArriveBetweenStart", "()Ljava/time/LocalTime;", "getArriveBetweenEnd", "getParty", "()Ljava/util/Set;", "getOnPartyContainerState", "()Lkotlin/jvm/functions/Function1;", "getOnSeeImportantDetailsClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectionConfirmedScreenState extends ScreenState {
            public static final int $stable = 8;

            @NotNull
            private final LocalTime arriveBetweenEnd;

            @NotNull
            private final LocalTime arriveBetweenStart;

            @NotNull
            private final LocalDate date;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @NotNull
            private final Function1<Boolean, Unit> onPartyContainerState;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @NotNull
            private final Set<OrionGuestModel> party;

            @NotNull
            private final OrionSelectionConfirmedScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public SelectionConfirmedScreenState(@NotNull OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull Set<OrionGuestModel> set, @NotNull Function1<? super Boolean, Unit> function1, @NotNull Function0<Unit> function0) {
                super(orionSelectionConfirmedScreenContent, null);
                Intrinsics.checkNotNullParameter(orionSelectionConfirmedScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(localDate, "date");
                Intrinsics.checkNotNullParameter(localTime, "arriveBetweenStart");
                Intrinsics.checkNotNullParameter(localTime2, "arriveBetweenEnd");
                Intrinsics.checkNotNullParameter(set, "party");
                Intrinsics.checkNotNullParameter(function1, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
                this.screenContent = orionSelectionConfirmedScreenContent;
                this.facilityInfo = orionFacilityInfo;
                this.date = localDate;
                this.arriveBetweenStart = localTime;
                this.arriveBetweenEnd = localTime2;
                this.party = set;
                this.onPartyContainerState = function1;
                this.onSeeImportantDetailsClicked = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectionConfirmedScreenState copy$default(SelectionConfirmedScreenState selectionConfirmedScreenState, OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent, OrionFacilityInfo orionFacilityInfo, LocalDate localDate, LocalTime localTime, LocalTime localTime2, Set set, Function1 function1, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionSelectionConfirmedScreenContent = selectionConfirmedScreenState.screenContent;
                }
                if ((i & 2) != 0) {
                    orionFacilityInfo = selectionConfirmedScreenState.facilityInfo;
                }
                if ((i & 4) != 0) {
                    localDate = selectionConfirmedScreenState.date;
                }
                if ((i & 8) != 0) {
                    localTime = selectionConfirmedScreenState.arriveBetweenStart;
                }
                if ((i & 16) != 0) {
                    localTime2 = selectionConfirmedScreenState.arriveBetweenEnd;
                }
                if ((i & 32) != 0) {
                    set = selectionConfirmedScreenState.party;
                }
                if ((i & 64) != 0) {
                    function1 = selectionConfirmedScreenState.onPartyContainerState;
                }
                if ((i & 128) != 0) {
                    function0 = selectionConfirmedScreenState.onSeeImportantDetailsClicked;
                }
                Function1 function2 = function1;
                Function0 function3 = function0;
                LocalTime localTime3 = localTime2;
                Set set2 = set;
                return selectionConfirmedScreenState.copy(orionSelectionConfirmedScreenContent, orionFacilityInfo, localDate, localTime, localTime3, set2, function2, function3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionSelectionConfirmedScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LocalDate getDate() {
                return this.date;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final LocalTime getArriveBetweenStart() {
                return this.arriveBetweenStart;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final LocalTime getArriveBetweenEnd() {
                return this.arriveBetweenEnd;
            }

            @NotNull
            public final Set<OrionGuestModel> component6() {
                return this.party;
            }

            @NotNull
            public final Function1<Boolean, Unit> component7() {
                return this.onPartyContainerState;
            }

            @NotNull
            public final Function0<Unit> component8() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            public final SelectionConfirmedScreenState copy(@NotNull OrionSelectionConfirmedScreenContent screenContent, @NotNull OrionFacilityInfo facilityInfo, @NotNull LocalDate date, @NotNull LocalTime arriveBetweenStart, @NotNull LocalTime arriveBetweenEnd, @NotNull Set<OrionGuestModel> party, @NotNull Function1<? super Boolean, Unit> onPartyContainerState, @NotNull Function0<Unit> onSeeImportantDetailsClicked) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(date, "date");
                Intrinsics.checkNotNullParameter(arriveBetweenStart, "arriveBetweenStart");
                Intrinsics.checkNotNullParameter(arriveBetweenEnd, "arriveBetweenEnd");
                Intrinsics.checkNotNullParameter(party, "party");
                Intrinsics.checkNotNullParameter(onPartyContainerState, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                return new SelectionConfirmedScreenState(screenContent, facilityInfo, date, arriveBetweenStart, arriveBetweenEnd, party, onPartyContainerState, onSeeImportantDetailsClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectionConfirmedScreenState)) {
                    return false;
                }
                SelectionConfirmedScreenState selectionConfirmedScreenState = (SelectionConfirmedScreenState) other;
                return Intrinsics.areEqual(this.screenContent, selectionConfirmedScreenState.screenContent) && Intrinsics.areEqual(this.facilityInfo, selectionConfirmedScreenState.facilityInfo) && Intrinsics.areEqual(this.date, selectionConfirmedScreenState.date) && Intrinsics.areEqual(this.arriveBetweenStart, selectionConfirmedScreenState.arriveBetweenStart) && Intrinsics.areEqual(this.arriveBetweenEnd, selectionConfirmedScreenState.arriveBetweenEnd) && Intrinsics.areEqual(this.party, selectionConfirmedScreenState.party) && Intrinsics.areEqual(this.onPartyContainerState, selectionConfirmedScreenState.onPartyContainerState) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, selectionConfirmedScreenState.onSeeImportantDetailsClicked);
            }

            @NotNull
            public final LocalTime getArriveBetweenEnd() {
                return this.arriveBetweenEnd;
            }

            @NotNull
            public final LocalTime getArriveBetweenStart() {
                return this.arriveBetweenStart;
            }

            @NotNull
            public final LocalDate getDate() {
                return this.date;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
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
            public final Set<OrionGuestModel> getParty() {
                return this.party;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirm.OrionSelectionConfirmedViewTypeFactory.ScreenState
            @NotNull
            public OrionSelectionConfirmedScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((((((((((this.screenContent.hashCode() * 31) + this.facilityInfo.hashCode()) * 31) + this.date.hashCode()) * 31) + this.arriveBetweenStart.hashCode()) * 31) + this.arriveBetweenEnd.hashCode()) * 31) + this.party.hashCode()) * 31) + this.onPartyContainerState.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelectionConfirmedScreenState(screenContent=" + this.screenContent + ", facilityInfo=" + this.facilityInfo + ", date=" + this.date + ", arriveBetweenStart=" + this.arriveBetweenStart + ", arriveBetweenEnd=" + this.arriveBetweenEnd + ", party=" + this.party + ", onPartyContainerState=" + this.onPartyContainerState + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ")";
            }
        }

        public /* synthetic */ ScreenState(OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionSelectionConfirmedScreenContent);
        }

        @NotNull
        public OrionSelectionConfirmedScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent) {
            this.screenContent = orionSelectionConfirmedScreenContent;
        }
    }

    @Inject
    public OrionSelectionConfirmedViewTypeFactory(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        this.facilityRepository = lVar;
    }

    private final OrionFlexExperienceDetailsDelegateAdapter.Model getExperienceDetailsDiffUtilItem(OrionSelectionConfirmedScreenContent screenContent, OrionFacilityInfo facilityInfo, LocalDate validOn, Function0<Unit> onSeeImportantDetailsClicked) {
        Facility facilityFindWithId = this.facilityRepository.findWithId(facilityInfo.getDbId());
        String name = facilityFindWithId.getName();
        String ancestorThemePark = facilityFindWithId.getAncestorThemePark();
        Intrinsics.checkNotNull(facilityFindWithId);
        String heightInInches = FacilityExtensionsKt.getHeightInInches(facilityFindWithId);
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(heightInInches, StringsKt.replace$default(screenContent.getHeightRequirementAccessibility(), "{height}", heightInInches, false, 4, (Object) null));
        TextWithAccessibility productType = screenContent.getProductType();
        Intrinsics.checkNotNull(name);
        Intrinsics.checkNotNull(ancestorThemePark);
        String validDateText = screenContent.getValidDateText(validOn);
        TextWithAccessibility includedWithGenie = screenContent.getIncludedWithGenie();
        TextWithAccessibility text = screenContent.getImportantDetailsLink().getText();
        if (onSeeImportantDetailsClicked != null) {
            return new OrionFlexExperienceDetailsDelegateAdapter.Model(new OrionFlexExperienceDetailsDelegateAdapter.ExperienceState.Available(productType, name, accessibilityText, ancestorThemePark, validDateText, includedWithGenie, text, onSeeImportantDetailsClicked, MAAccessibleViewType.Header.INSTANCE));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ OrionFlexExperienceDetailsDelegateAdapter.Model getExperienceDetailsDiffUtilItem$default(OrionSelectionConfirmedViewTypeFactory orionSelectionConfirmedViewTypeFactory, OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent, OrionFacilityInfo orionFacilityInfo, LocalDate localDate, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            localDate = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        return orionSelectionConfirmedViewTypeFactory.getExperienceDetailsDiffUtilItem(orionSelectionConfirmedScreenContent, orionFacilityInfo, localDate, function0);
    }

    private final List<MADiffUtilAdapterItem> transformToItems(ScreenState.SelectionConfirmedScreenState selectionConfirmedScreenState) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new OrionIntroLandingImageDelegateAdapter.Model(selectionConfirmedScreenState.getScreenContent().getHeroAsset().getAsset()));
        arrayList.add(getExperienceDetailsDiffUtilItem(selectionConfirmedScreenState.getScreenContent(), selectionConfirmedScreenState.getFacilityInfo(), selectionConfirmedScreenState.getDate(), selectionConfirmedScreenState.getOnSeeImportantDetailsClicked()));
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.zero_dimen;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        arrayList.add(mAHorzLineViewType);
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = selectionConfirmedScreenState.getArriveBetweenStart().format(hourMinsAMPMPattern);
        String str2 = selectionConfirmedScreenState.getArriveBetweenEnd().format(hourMinsAMPMPattern);
        String redeemBetween = selectionConfirmedScreenState.getScreenContent().getRedeemBetween(str + " – " + str2);
        Float fValueOf = Float.valueOf(16.0f);
        int i3 = R.style.TWDCFont_Heavy_B1_Hyperion900;
        int i4 = R.dimen.margin_normal;
        int i5 = R.dimen.margin_large;
        arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(redeemBetween, fValueOf, i3, 2, new ViewMargins(i4, i5, i4, i5), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null));
        arrayList.add(mAHorzLineViewType);
        String strReplace$default = StringsKt.replace$default(selectionConfirmedScreenState.getScreenContent().getPartySectionTitle().getText(), "{party}", String.valueOf(selectionConfirmedScreenState.getParty().size()), false, 4, (Object) null);
        String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(selectionConfirmedScreenState.getScreenContent().getPartySectionTitle().getAccessibilityText(), "{party}", String.valueOf(selectionConfirmedScreenState.getParty().size()), false, 4, (Object) null), "{party}", String.valueOf(selectionConfirmedScreenState.getParty().size()), false, 4, (Object) null);
        int size = selectionConfirmedScreenState.getParty().size();
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(strReplace$default, strReplace$default2);
        Set<OrionGuestModel> party = selectionConfirmedScreenState.getParty();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(party, 10));
        int i6 = 0;
        for (Object obj : party) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
            arrayList2.add(new MAReviewSelectionGuestModel(orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), orionGuestModel.getDisplayedText() + ", " + i7 + " of " + size));
            i6 = i7;
        }
        arrayList.add(new MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType(textWithAccessibility, arrayList2, false, selectionConfirmedScreenState.getOnPartyContainerState()));
        arrayList.add(mAHorzLineViewType);
        String text = selectionConfirmedScreenState.getScreenContent().getCongratulationsMessage().getText();
        int i8 = R.style.OrionCongratulationsStyle;
        int i9 = R.dimen.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, fValueOf, i8, 2, new ViewMargins(i9, R.dimen.margin_large, i9, R.dimen.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), MAAccessibleViewType.Header.INSTANCE, 480, (DefaultConstructorMarker) null);
        String text2 = selectionConfirmedScreenState.getScreenContent().getBookAnotherMessage().getText();
        int i11 = R.style.OrionBookAnotherMessageStyle;
        int i12 = R.dimen.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType2 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, fValueOf, i11, 2, new ViewMargins(i12, R.dimen.zero_dimen, i12, R.dimen.margin_xxlarge), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        arrayList.add(displayMessageViewType);
        arrayList.add(displayMessageViewType2);
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<MADiffUtilAdapterItem>> invoke(@NotNull ScreenState screenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof ScreenState.SelectionConfirmedScreenState) {
                return new Result.Success(transformToItems((ScreenState.SelectionConfirmedScreenState) screenState));
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
