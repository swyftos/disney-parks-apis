package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParkSelectContinueCTAComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.UiState;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailabilityProduct;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.factory.OrionGeniePlusParkSelectViewFactory;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import j3.g3;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001e\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory$ParkSelectInputModel;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/time/LocalDate;", "date", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "screenContent", "", "getProductSelectionFormattedDateLabel", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;)Ljava/lang/String;", "input", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "products", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "mapToParkSelectItems", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory$ParkSelectInputModel;Ljava/util/List;)Ljava/util/List;", "item", "mapToMultiParkItem", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory$ParkSelectInputModel;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "mapToParkItem", "getUIStateFor", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory$ParkSelectInputModel;)Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "Lcom/disney/wdpro/commons/x;", "Companion", "ParkSelectInputModel", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectViewFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectViewFactory.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,192:1\n3301#2,10:193\n1878#2,3:206\n1563#2:209\n1634#2,3:210\n113#3:203\n113#3:204\n113#3:205\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusParkSelectViewFactory.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory\n*L\n38#1:193,10\n81#1:206,3\n122#1:209\n122#1:210,3\n60#1:203\n61#1:204\n62#1:205\n*E\n"})
public final class OrionGeniePlusParkSelectViewFactory implements OrionUIStateFactory<ParkSelectInputModel, UiState> {

    @NotNull
    public static final String MULTI_PARK_CONTENT_ID = "MultipleParks";

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0086\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012<\u0010\r\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J$\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J?\u0010\"\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u0012HÆ\u0003J\u0092\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072>\b\u0002\u0010\r\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R,\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aRG\u0010\r\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/factory/OrionGeniePlusParkSelectViewFactory$ParkSelectInputModel;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "availability", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "parkSelectedListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "parkId", "", "linkPressedListener", "Lkotlin/Function2;", "", "parkIds", "onContinueCTAClicked", "Lkotlin/Function0;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "getAvailability", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "getParkSelectedListener", "()Lkotlin/jvm/functions/Function1;", "getLinkPressedListener", "()Lkotlin/jvm/functions/Function2;", "getOnContinueCTAClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ParkSelectInputModel {
        public static final int $stable = 8;

        @NotNull
        private final OrionGeniePlusAvailability availability;

        @NotNull
        private final Function2<List<String>, String, Unit> linkPressedListener;

        @NotNull
        private final Function0<Unit> onContinueCTAClicked;

        @NotNull
        private final Function1<String, Unit> parkSelectedListener;

        @NotNull
        private final OrionGenieParkSelectV2ScreenContent screenContent;

        /* JADX WARN: Multi-variable type inference failed */
        public ParkSelectInputModel(@NotNull OrionGenieParkSelectV2ScreenContent orionGenieParkSelectV2ScreenContent, @NotNull OrionGeniePlusAvailability orionGeniePlusAvailability, @NotNull Function1<? super String, Unit> function1, @NotNull Function2<? super List<String>, ? super String, Unit> function2, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(orionGenieParkSelectV2ScreenContent, "screenContent");
            Intrinsics.checkNotNullParameter(orionGeniePlusAvailability, "availability");
            Intrinsics.checkNotNullParameter(function1, "parkSelectedListener");
            Intrinsics.checkNotNullParameter(function2, "linkPressedListener");
            Intrinsics.checkNotNullParameter(function0, "onContinueCTAClicked");
            this.screenContent = orionGenieParkSelectV2ScreenContent;
            this.availability = orionGeniePlusAvailability;
            this.parkSelectedListener = function1;
            this.linkPressedListener = function2;
            this.onContinueCTAClicked = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParkSelectInputModel copy$default(ParkSelectInputModel parkSelectInputModel, OrionGenieParkSelectV2ScreenContent orionGenieParkSelectV2ScreenContent, OrionGeniePlusAvailability orionGeniePlusAvailability, Function1 function1, Function2 function2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGenieParkSelectV2ScreenContent = parkSelectInputModel.screenContent;
            }
            if ((i & 2) != 0) {
                orionGeniePlusAvailability = parkSelectInputModel.availability;
            }
            if ((i & 4) != 0) {
                function1 = parkSelectInputModel.parkSelectedListener;
            }
            if ((i & 8) != 0) {
                function2 = parkSelectInputModel.linkPressedListener;
            }
            if ((i & 16) != 0) {
                function0 = parkSelectInputModel.onContinueCTAClicked;
            }
            Function0 function3 = function0;
            Function1 function4 = function1;
            return parkSelectInputModel.copy(orionGenieParkSelectV2ScreenContent, orionGeniePlusAvailability, function4, function2, function3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGenieParkSelectV2ScreenContent getScreenContent() {
            return this.screenContent;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGeniePlusAvailability getAvailability() {
            return this.availability;
        }

        @NotNull
        public final Function1<String, Unit> component3() {
            return this.parkSelectedListener;
        }

        @NotNull
        public final Function2<List<String>, String, Unit> component4() {
            return this.linkPressedListener;
        }

        @NotNull
        public final Function0<Unit> component5() {
            return this.onContinueCTAClicked;
        }

        @NotNull
        public final ParkSelectInputModel copy(@NotNull OrionGenieParkSelectV2ScreenContent screenContent, @NotNull OrionGeniePlusAvailability availability, @NotNull Function1<? super String, Unit> parkSelectedListener, @NotNull Function2<? super List<String>, ? super String, Unit> linkPressedListener, @NotNull Function0<Unit> onContinueCTAClicked) {
            Intrinsics.checkNotNullParameter(screenContent, "screenContent");
            Intrinsics.checkNotNullParameter(availability, "availability");
            Intrinsics.checkNotNullParameter(parkSelectedListener, "parkSelectedListener");
            Intrinsics.checkNotNullParameter(linkPressedListener, "linkPressedListener");
            Intrinsics.checkNotNullParameter(onContinueCTAClicked, "onContinueCTAClicked");
            return new ParkSelectInputModel(screenContent, availability, parkSelectedListener, linkPressedListener, onContinueCTAClicked);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParkSelectInputModel)) {
                return false;
            }
            ParkSelectInputModel parkSelectInputModel = (ParkSelectInputModel) other;
            return Intrinsics.areEqual(this.screenContent, parkSelectInputModel.screenContent) && Intrinsics.areEqual(this.availability, parkSelectInputModel.availability) && Intrinsics.areEqual(this.parkSelectedListener, parkSelectInputModel.parkSelectedListener) && Intrinsics.areEqual(this.linkPressedListener, parkSelectInputModel.linkPressedListener) && Intrinsics.areEqual(this.onContinueCTAClicked, parkSelectInputModel.onContinueCTAClicked);
        }

        @NotNull
        public final OrionGeniePlusAvailability getAvailability() {
            return this.availability;
        }

        @NotNull
        public final Function2<List<String>, String, Unit> getLinkPressedListener() {
            return this.linkPressedListener;
        }

        @NotNull
        public final Function0<Unit> getOnContinueCTAClicked() {
            return this.onContinueCTAClicked;
        }

        @NotNull
        public final Function1<String, Unit> getParkSelectedListener() {
            return this.parkSelectedListener;
        }

        @NotNull
        public final OrionGenieParkSelectV2ScreenContent getScreenContent() {
            return this.screenContent;
        }

        public int hashCode() {
            return (((((((this.screenContent.hashCode() * 31) + this.availability.hashCode()) * 31) + this.parkSelectedListener.hashCode()) * 31) + this.linkPressedListener.hashCode()) * 31) + this.onContinueCTAClicked.hashCode();
        }

        @NotNull
        public String toString() {
            return "ParkSelectInputModel(screenContent=" + this.screenContent + ", availability=" + this.availability + ", parkSelectedListener=" + this.parkSelectedListener + ", linkPressedListener=" + this.linkPressedListener + ", onContinueCTAClicked=" + this.onContinueCTAClicked + ")";
        }
    }

    @Inject
    public OrionGeniePlusParkSelectViewFactory(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    private final String getProductSelectionFormattedDateLabel(LocalDate date, OrionGenieParkSelectV2ScreenContent screenContent) {
        String str;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        if (localDate.isEqual(date)) {
            str = screenContent.getToday().getText() + ", ";
        } else if (localDate.plusDays(1L).equals(date)) {
            str = screenContent.getTomorrow().getText() + ", ";
        } else {
            str = "";
        }
        return str + date.format(DateTimeFormatterPatterns.INSTANCE.getFullMonthDayPattern());
    }

    private final ParkSelectItem mapToMultiParkItem(final ParkSelectInputModel input, final OrionGeniePlusAvailabilityProduct item) {
        MAAssetType asset = input.getScreenContent().getMultipleParks().getAsset();
        TextWithAccessibility text = input.getScreenContent().getMultipleParks().getText();
        return item.getAvailable() ? new ParkSelectItem.AvailablePark(asset, text, input.getScreenContent().getMultipleParks().getDescription(), TextWithAccessibility.copy$default(input.getScreenContent().getSeeExperiences().getText(), (String) null, input.getScreenContent().getSeeExperiencesAccessibilityForProduct(text.getText()), 1, (Object) null), TextWithAccessibility.Companion.toAccessibilityText(item.getDisplayPricePer(), item.getDisplayPricePer()), input.getScreenContent().getPerGuest(), new Function0() { // from class: y10.a
            public final Object invoke() {
                return OrionGeniePlusParkSelectViewFactory.mapToMultiParkItem$lambda$0(input, item);
            }
        }, new Function0() { // from class: y10.b
            public final Object invoke() {
                return OrionGeniePlusParkSelectViewFactory.mapToMultiParkItem$lambda$1(input, item);
            }
        }) : new ParkSelectItem.UnavailablePark(asset, text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapToMultiParkItem$lambda$0(ParkSelectInputModel parkSelectInputModel, OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct) {
        parkSelectInputModel.getParkSelectedListener().invoke(orionGeniePlusAvailabilityProduct.getProductId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapToMultiParkItem$lambda$1(ParkSelectInputModel parkSelectInputModel, OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct) {
        parkSelectInputModel.getLinkPressedListener().invoke(orionGeniePlusAvailabilityProduct.getParkIds(), orionGeniePlusAvailabilityProduct.getProductId());
        return Unit.INSTANCE;
    }

    private final ParkSelectItem mapToParkItem(final ParkSelectInputModel input, final OrionGeniePlusAvailabilityProduct item) {
        MAAssetType placeHolder;
        TextWithAccessibility accessibilityText;
        OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent orionGenieCommonV2ProductOptionScreenContent = (OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) input.getScreenContent().getGeniePlusProductOptions().get(item.getProductContentId());
        if (orionGenieCommonV2ProductOptionScreenContent == null || (placeHolder = orionGenieCommonV2ProductOptionScreenContent.getAsset()) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        MAAssetType mAAssetType = placeHolder;
        if (orionGenieCommonV2ProductOptionScreenContent == null || (accessibilityText = orionGenieCommonV2ProductOptionScreenContent.getName()) == null) {
            accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(item.getProductDisplayName(), item.getProductDisplayName());
        }
        TextWithAccessibility textWithAccessibility = accessibilityText;
        return item.getAvailable() ? new ParkSelectItem.AvailablePark(mAAssetType, textWithAccessibility, orionGenieCommonV2ProductOptionScreenContent != null ? orionGenieCommonV2ProductOptionScreenContent.getDescription() : null, TextWithAccessibility.copy$default(input.getScreenContent().getSeeExperiences().getText(), (String) null, input.getScreenContent().getSeeExperiencesAccessibilityForProduct(textWithAccessibility.getText()), 1, (Object) null), TextWithAccessibility.Companion.toAccessibilityText(item.getDisplayPricePer(), item.getDisplayPricePer()), input.getScreenContent().getPerGuest(), new Function0() { // from class: y10.c
            public final Object invoke() {
                return OrionGeniePlusParkSelectViewFactory.mapToParkItem$lambda$0(input, item);
            }
        }, new Function0() { // from class: y10.d
            public final Object invoke() {
                return OrionGeniePlusParkSelectViewFactory.mapToParkItem$lambda$1(input, item);
            }
        }) : new ParkSelectItem.UnavailablePark(mAAssetType, textWithAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapToParkItem$lambda$0(ParkSelectInputModel parkSelectInputModel, OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct) {
        parkSelectInputModel.getParkSelectedListener().invoke(orionGeniePlusAvailabilityProduct.getProductId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapToParkItem$lambda$1(ParkSelectInputModel parkSelectInputModel, OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct) {
        parkSelectInputModel.getLinkPressedListener().invoke(orionGeniePlusAvailabilityProduct.getParkIds(), orionGeniePlusAvailabilityProduct.getProductId());
        return Unit.INSTANCE;
    }

    private final List<ParkSelectItem> mapToParkSelectItems(ParkSelectInputModel input, List<OrionGeniePlusAvailabilityProduct> products) {
        List<OrionGeniePlusAvailabilityProduct> list = products;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct : list) {
            arrayList.add(Intrinsics.areEqual(orionGeniePlusAvailabilityProduct.getProductContentId(), MULTI_PARK_CONTENT_ID) ? mapToMultiParkItem(input, orionGeniePlusAvailabilityProduct) : mapToParkItem(input, orionGeniePlusAvailabilityProduct));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory
    @NotNull
    public UiState getUIStateFor(@NotNull ParkSelectInputModel input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List products = input.getAvailability().getProducts();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : products) {
            if (((OrionGeniePlusAvailabilityProduct) obj).getAvailable()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List<OrionGeniePlusAvailabilityProduct> list = (List) pair.component1();
        List<OrionGeniePlusAvailabilityProduct> list2 = (List) pair.component2();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        LocalDateTime dateTime = input.getAvailability().getDateTime();
        if (dateTime != null) {
            LocalDate localDate = dateTime.toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            String productSelectionFormattedDateLabel = getProductSelectionFormattedDateLabel(localDate, input.getScreenContent());
            listCreateListBuilder.add(new ParkSelectItem.TopHeader(new TextWithAccessibility(productSelectionFormattedDateLabel, productSelectionFormattedDateLabel), (MAPadding) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), 2, (DefaultConstructorMarker) null));
            listCreateListBuilder.add(ParkSelectItem.Divider.INSTANCE);
        }
        float f = 16;
        listCreateListBuilder.add(new ParkSelectItem.TopHeader(input.getScreenContent().getSelectAParkHeading(), new MAPadding(h.h(20), 0.0f, h.h(f), h.h(f), 2, (DefaultConstructorMarker) null), (g3) null, 4, (DefaultConstructorMarker) null));
        listCreateListBuilder.addAll(mapToParkSelectItems(input, list));
        if (!list2.isEmpty()) {
            listCreateListBuilder.add(new ParkSelectItem.Header(input.getScreenContent().getUnavailableSectionHeading()));
            listCreateListBuilder.addAll(mapToParkSelectItems(input, list2));
        }
        listCreateListBuilder.add(new ParkSelectItem.LegalDisclaimer(input.getScreenContent().getLegalDisclaimer()));
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        List listCreateListBuilder2 = CollectionsKt.createListBuilder();
        Iterator it = listBuild.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                return new UiState.ParksWithCtaState(input.getScreenContent().getScreenTitle(), CollectionsKt.build(listCreateListBuilder2), (ParkSelectItem.AvailablePark) null, new ParkSelectContinueCTAComposableConfig(input.getScreenContent().getContinueBtnCta(), input.getOnContinueCTAClicked()));
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ParkSelectItem parkSelectItem = (ParkSelectItem) next;
            listCreateListBuilder2.add(parkSelectItem);
            ParkSelectItem parkSelectItem2 = i < CollectionsKt.getLastIndex(listBuild) ? (ParkSelectItem) listBuild.get(i2) : null;
            if (((parkSelectItem instanceof ParkSelectItem.AvailablePark) || (parkSelectItem instanceof ParkSelectItem.UnavailablePark)) && ((parkSelectItem2 instanceof ParkSelectItem.AvailablePark) || (parkSelectItem2 instanceof ParkSelectItem.UnavailablePark))) {
                listCreateListBuilder2.add(ParkSelectItem.Divider.INSTANCE);
            }
            i = i2;
        }
    }
}
