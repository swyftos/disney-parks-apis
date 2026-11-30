package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import android.text.SpannableString;
import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexExperienceDetailsDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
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
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\"B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086B¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J<\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0082@¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory;", "", "facilityRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "screenState", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transformToItems", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExperienceDetailsDiffUtilItem", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexExperienceDetailsDelegateAdapter$Model;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "validOn", "Ljava/time/LocalDate;", "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParkAndHeight", "Lkotlin/Pair;", "", "facility", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "ScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsSelectionConfirmedViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsSelectionConfirmedViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n113#2:194\n113#2:195\n113#2:196\n113#2:197\n1573#3:198\n1604#3,4:199\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsSelectionConfirmedViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory\n*L\n94#1:194\n95#1:195\n96#1:196\n97#1:197\n112#1:198\n112#1:199,4\n*E\n"})
public final class OrionFlexModsSelectionConfirmedViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "SelectionConfirmedScreenState", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ScreenState {
        public static final int $stable = 8;

        @NotNull
        private final OrionFlexModsSelectionConfirmedScreenContent screenContent;

        @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013HÆ\u0003Jq\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013HÆ\u0001J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState$SelectionConfirmedScreenState;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory$ScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "date", "Ljava/time/LocalDate;", "arriveBetweenStart", "Ljava/time/LocalTime;", "arriveBetweenEnd", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onPartyContainerState", "Lkotlin/Function1;", "", "", "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getDate", "()Ljava/time/LocalDate;", "getArriveBetweenStart", "()Ljava/time/LocalTime;", "getArriveBetweenEnd", "getParty", "()Ljava/util/Set;", "getOnPartyContainerState", "()Lkotlin/jvm/functions/Function1;", "getOnSeeImportantDetailsClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            private final OrionFlexModsSelectionConfirmedScreenContent screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public SelectionConfirmedScreenState(@NotNull OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull Set<OrionGuestModel> set, @NotNull Function1<? super Boolean, Unit> function1, @NotNull Function0<Unit> function0) {
                super(orionFlexModsSelectionConfirmedScreenContent, null);
                Intrinsics.checkNotNullParameter(orionFlexModsSelectionConfirmedScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(localDate, "date");
                Intrinsics.checkNotNullParameter(localTime, "arriveBetweenStart");
                Intrinsics.checkNotNullParameter(localTime2, "arriveBetweenEnd");
                Intrinsics.checkNotNullParameter(set, "party");
                Intrinsics.checkNotNullParameter(function1, "onPartyContainerState");
                Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
                this.screenContent = orionFlexModsSelectionConfirmedScreenContent;
                this.facilityInfo = orionFacilityInfo;
                this.date = localDate;
                this.arriveBetweenStart = localTime;
                this.arriveBetweenEnd = localTime2;
                this.party = set;
                this.onPartyContainerState = function1;
                this.onSeeImportantDetailsClicked = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectionConfirmedScreenState copy$default(SelectionConfirmedScreenState selectionConfirmedScreenState, OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent, OrionFacilityInfo orionFacilityInfo, LocalDate localDate, LocalTime localTime, LocalTime localTime2, Set set, Function1 function1, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFlexModsSelectionConfirmedScreenContent = selectionConfirmedScreenState.screenContent;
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
                return selectionConfirmedScreenState.copy(orionFlexModsSelectionConfirmedScreenContent, orionFacilityInfo, localDate, localTime, localTime3, set2, function2, function3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFlexModsSelectionConfirmedScreenContent getScreenContent() {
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
            public final SelectionConfirmedScreenState copy(@NotNull OrionFlexModsSelectionConfirmedScreenContent screenContent, @NotNull OrionFacilityInfo facilityInfo, @NotNull LocalDate date, @NotNull LocalTime arriveBetweenStart, @NotNull LocalTime arriveBetweenEnd, @NotNull Set<OrionGuestModel> party, @NotNull Function1<? super Boolean, Unit> onPartyContainerState, @NotNull Function0<Unit> onSeeImportantDetailsClicked) {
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

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory.ScreenState
            @NotNull
            public OrionFlexModsSelectionConfirmedScreenContent getScreenContent() {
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

        public /* synthetic */ ScreenState(OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionFlexModsSelectionConfirmedScreenContent);
        }

        @NotNull
        public OrionFlexModsSelectionConfirmedScreenContent getScreenContent() {
            return this.screenContent;
        }

        private ScreenState(OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent) {
            this.screenContent = orionFlexModsSelectionConfirmedScreenContent;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory$getExperienceDetailsDiffUtilItem$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory", f = "OrionFlexModsSelectionConfirmedViewTypeFactory.kt", i = {0, 0, 0, 0}, l = {160}, m = "getExperienceDetailsDiffUtilItem", n = {"screenContent", "facilityInfo", "validOn", "onSeeImportantDetailsClicked"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsSelectionConfirmedViewTypeFactory.this.getExperienceDetailsDiffUtilItem(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory$invoke$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory", f = "OrionFlexModsSelectionConfirmedViewTypeFactory.kt", i = {0}, l = {63}, m = "invoke", n = {"screenState"}, s = {"L$0"}, v = 1)
    static final class C01091 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01091(Continuation<? super C01091> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsSelectionConfirmedViewTypeFactory.this.invoke(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory$transformToItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewTypeFactory", f = "OrionFlexModsSelectionConfirmedViewTypeFactory.kt", i = {0, 0}, l = {75}, m = "transformToItems", n = {"$this$transformToItems", "recyclerViewItems"}, s = {"L$0", "L$1"}, v = 1)
    static final class C01101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01101(Continuation<? super C01101> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFlexModsSelectionConfirmedViewTypeFactory.this.transformToItems(null, this);
        }
    }

    @Inject
    public OrionFlexModsSelectionConfirmedViewTypeFactory(@NotNull MAFacilityRepository mAFacilityRepository) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        this.facilityRepository = mAFacilityRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getExperienceDetailsDiffUtilItem(OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent, OrionFacilityInfo orionFacilityInfo, LocalDate localDate, Function0<Unit> function0, Continuation<? super OrionFlexExperienceDetailsDelegateAdapter.Model> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFindWithIdSuspend = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdSuspend);
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            String dbId = orionFacilityInfo.getDbId();
            anonymousClass1.L$0 = orionFlexModsSelectionConfirmedScreenContent;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(orionFacilityInfo);
            anonymousClass1.L$2 = localDate;
            anonymousClass1.L$3 = function0;
            anonymousClass1.label = 1;
            objFindWithIdSuspend = mAFacilityRepository.findWithIdSuspend(dbId, anonymousClass1);
            if (objFindWithIdSuspend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) anonymousClass1.L$3;
            localDate = (LocalDate) anonymousClass1.L$2;
            orionFlexModsSelectionConfirmedScreenContent = (OrionFlexModsSelectionConfirmedScreenContent) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objFindWithIdSuspend);
        }
        Function0<Unit> function1 = function0;
        Result.Success success = (Result) objFindWithIdSuspend;
        if (success instanceof Result.Failure) {
            throw ((Result.Failure) success).getException();
        }
        if (!(success instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        MAFacility mAFacility = (MAFacility) success.getData();
        Pair<String, String> parkAndHeight = getParkAndHeight(mAFacility);
        String str = (String) parkAndHeight.component1();
        String str2 = (String) parkAndHeight.component2();
        String name = mAFacility.getName();
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(str2, orionFlexModsSelectionConfirmedScreenContent.getHeightRequirementText(str2));
        TextWithAccessibility header = orionFlexModsSelectionConfirmedScreenContent.getNewEntitlementSection().getHeader();
        String validDateText = orionFlexModsSelectionConfirmedScreenContent.getValidDateText(localDate);
        TextWithAccessibility description = orionFlexModsSelectionConfirmedScreenContent.getNewEntitlementSection().getDescription();
        TextWithAccessibility text = orionFlexModsSelectionConfirmedScreenContent.getNewEntitlementSection().getImportantDetails().getText();
        if (function1 != null) {
            return new OrionFlexExperienceDetailsDelegateAdapter.Model(new OrionFlexExperienceDetailsDelegateAdapter.ExperienceState.Available(header, name, accessibilityText, str, validDateText, description, text, function1, MAAccessibleViewType.Header.INSTANCE));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getExperienceDetailsDiffUtilItem$default(OrionFlexModsSelectionConfirmedViewTypeFactory orionFlexModsSelectionConfirmedViewTypeFactory, OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent, OrionFacilityInfo orionFacilityInfo, LocalDate localDate, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            localDate = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        return orionFlexModsSelectionConfirmedViewTypeFactory.getExperienceDetailsDiffUtilItem(orionFlexModsSelectionConfirmedScreenContent, orionFacilityInfo, localDate, function0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    private final Pair<String, String> getParkAndHeight(MAFacility facility) throws TypeCastException {
        if (facility instanceof MAFacility.MAAttraction) {
            MAFacility.MAAttraction mAAttraction = (MAFacility.MAAttraction) facility;
            return new Pair<>(mAAttraction.getParkName(), mAAttraction.getHeight());
        }
        if (facility instanceof MAFacility.MAEntertainment) {
            return new Pair<>(((MAFacility.MAEntertainment) facility).getParkName(), "");
        }
        throw new TypeCastException("Facility is not an Attraction or Entertainment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object transformToItems(ScreenState.SelectionConfirmedScreenState selectionConfirmedScreenState, Continuation<? super List<? extends MADiffUtilAdapterItem>> continuation) throws Exception {
        C01101 c01101;
        OrionFlexModsSelectionConfirmedViewTypeFactory orionFlexModsSelectionConfirmedViewTypeFactory;
        List list;
        ScreenState.SelectionConfirmedScreenState selectionConfirmedScreenState2;
        List list2;
        if (continuation instanceof C01101) {
            c01101 = (C01101) continuation;
            int i = c01101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01101.label = i - Integer.MIN_VALUE;
                orionFlexModsSelectionConfirmedViewTypeFactory = this;
            } else {
                orionFlexModsSelectionConfirmedViewTypeFactory = this;
                c01101 = orionFlexModsSelectionConfirmedViewTypeFactory.new C01101(continuation);
            }
        } else {
            orionFlexModsSelectionConfirmedViewTypeFactory = this;
            c01101 = orionFlexModsSelectionConfirmedViewTypeFactory.new C01101(continuation);
        }
        C01101 c01102 = c01101;
        Object obj = c01102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01102.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new OrionIntroLandingImageDelegateAdapter.Model(selectionConfirmedScreenState.getScreenContent().getHeroAsset().getAsset()));
            OrionFlexModsSelectionConfirmedScreenContent screenContent = selectionConfirmedScreenState.getScreenContent();
            OrionFacilityInfo facilityInfo = selectionConfirmedScreenState.getFacilityInfo();
            LocalDate date = selectionConfirmedScreenState.getDate();
            Function0<Unit> onSeeImportantDetailsClicked = selectionConfirmedScreenState.getOnSeeImportantDetailsClicked();
            c01102.L$0 = selectionConfirmedScreenState;
            c01102.L$1 = arrayList;
            c01102.L$2 = arrayList;
            c01102.label = 1;
            Object experienceDetailsDiffUtilItem = orionFlexModsSelectionConfirmedViewTypeFactory.getExperienceDetailsDiffUtilItem(screenContent, facilityInfo, date, onSeeImportantDetailsClicked, c01102);
            if (experienceDetailsDiffUtilItem == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            selectionConfirmedScreenState2 = selectionConfirmedScreenState;
            obj = experienceDetailsDiffUtilItem;
            list2 = list;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c01102.L$2;
            list2 = (List) c01102.L$1;
            selectionConfirmedScreenState2 = (ScreenState.SelectionConfirmedScreenState) c01102.L$0;
            ResultKt.throwOnFailure(obj);
        }
        list.add(obj);
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i3 = R.dimen.margin_normal;
        int i4 = R.dimen.zero_dimen;
        MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i3, i4, i3, i4), Boxing.boxInt(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
        list2.add(mAHorzLineViewType);
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = selectionConfirmedScreenState2.getArriveBetweenStart().format(hourMinsAMPMPattern);
        String str2 = selectionConfirmedScreenState2.getArriveBetweenEnd().format(hourMinsAMPMPattern);
        String redeemBetween = selectionConfirmedScreenState2.getScreenContent().getRedeemBetween(str + " – " + str2);
        float f = (float) 16;
        float f2 = (float) 20;
        list2.add(new MARedeemComposableDelegateAdapter.MARedeemComposableType(redeemBetween, p2.h(x3.h.h(f), x3.h.h(f2), x3.h.h(f), x3.h.h(f2))));
        list2.add(mAHorzLineViewType);
        String strReplace$default = StringsKt.replace$default(selectionConfirmedScreenState2.getScreenContent().getPartySectionTitle().getText(), "{partyCount}", String.valueOf(selectionConfirmedScreenState2.getParty().size()), false, 4, (Object) null);
        String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(selectionConfirmedScreenState2.getScreenContent().getPartySectionTitle().getAccessibilityText(), "{partyCount}", String.valueOf(selectionConfirmedScreenState2.getParty().size()), false, 4, (Object) null), "{partyCount}", String.valueOf(selectionConfirmedScreenState2.getParty().size()), false, 4, (Object) null);
        int size = selectionConfirmedScreenState2.getParty().size();
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(strReplace$default, strReplace$default2);
        Set<OrionGuestModel> party = selectionConfirmedScreenState2.getParty();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(party, 10));
        int i5 = 0;
        for (Object obj2 : party) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionGuestModel orionGuestModel = (OrionGuestModel) obj2;
            arrayList2.add(new MAReviewSelectionGuestModel(orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), orionGuestModel.getDisplayedText() + ", " + i6 + " of " + size));
            i5 = i6;
        }
        list2.add(new MAReviewSelectionPartyListDelegateAdapter.MAReviewSelectionPartyListViewType(textWithAccessibility, arrayList2, false, selectionConfirmedScreenState2.getOnPartyContainerState()));
        list2.add(mAHorzLineViewType);
        String text = selectionConfirmedScreenState2.getScreenContent().getCongratulationsMessage().getText();
        Float fBoxFloat = Boxing.boxFloat(16.0f);
        int i7 = R.style.OrionCongratulationsStyle;
        int i8 = R.dimen.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, fBoxFloat, i7, 2, new ViewMargins(i8, R.dimen.margin_large, i8, R.dimen.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), MAAccessibleViewType.Header.INSTANCE, 480, (DefaultConstructorMarker) null);
        String text2 = selectionConfirmedScreenState2.getScreenContent().getBookAnotherMessage().getText();
        Float fBoxFloat2 = Boxing.boxFloat(16.0f);
        int i9 = R.style.OrionBookAnotherMessageStyle;
        int i11 = R.dimen.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType2 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, fBoxFloat2, i9, 2, new ViewMargins(i11, R.dimen.zero_dimen, i11, R.dimen.margin_xxlarge), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_5dp), (MAAccessibleViewType) null, 1504, (DefaultConstructorMarker) null);
        list2.add(displayMessageViewType);
        list2.add(displayMessageViewType2);
        return list2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull ScreenState screenState, @NotNull Continuation<? super Result<? extends List<? extends MADiffUtilAdapterItem>>> continuation) throws NoWhenBranchMatchedException {
        C01091 c01091;
        if (continuation instanceof C01091) {
            c01091 = (C01091) continuation;
            int i = c01091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01091.label = i - Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(continuation);
            }
        } else {
            c01091 = new C01091(continuation);
        }
        Object objTransformToItems = c01091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01091.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objTransformToItems);
                if (!(screenState instanceof ScreenState.SelectionConfirmedScreenState)) {
                    throw new NoWhenBranchMatchedException();
                }
                c01091.L$0 = SpillingKt.nullOutSpilledVariable(screenState);
                c01091.label = 1;
                objTransformToItems = transformToItems((ScreenState.SelectionConfirmedScreenState) screenState, c01091);
                if (objTransformToItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objTransformToItems);
            }
            return new Result.Success((List) objTransformToItems);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
