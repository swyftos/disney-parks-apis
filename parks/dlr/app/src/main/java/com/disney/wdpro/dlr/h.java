package com.disney.wdpro.dlr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.park.w;
import com.disney.wdpro.service.business.DestinationCode;
import java.io.IOException;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 &2\u00020\u0001:\u0001'B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJy\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\u001a\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/dlr/h;", "Lcom/disney/wdpro/park/w;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailsNavigationProvider", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/fragments/finder/d;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "e", "(Ljava/lang/String;)Ljava/lang/String;", "Lro/x;", "facility", "", "hideLocationRelatedArea", "Lro/q;", "facilityFilter", "", "locationSource", "facilityName", "withFoundationTransition", "deepLinkContext", "entitlementId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "hideCtaList", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "c", "(Landroid/content/Context;Lro/x;ZLro/q;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Companion", "a", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends w {

    @NotNull
    public static final String RESERVATION_NUMBER = "{reservationNumber}";

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.facilityui.fragments.finder.d facilityDetailsNavigationProvider;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dlr.DLRFinderNavigationEntriesProviderImpl$getReservationNumberOrNull$1", f = "DLRFinderNavigationEntriesProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ Ref.ObjectRef<String> $reservationNumber;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef<String> objectRef, h hVar, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$reservationNumber = objectRef;
            this.this$0 = hVar;
            this.$facilityId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$reservationNumber, this.this$0, this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$reservationNumber.element = this.this$0.itineraryCacheApiClient.retrieveResortReservationFromCacheByFacilityId(DestinationCode.DLR, this.$facilityId);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public h(@NotNull Context context, @Named("defaultFacilityDetailsNavigationProvider") @NotNull com.disney.wdpro.facilityui.fragments.finder.d dVar, @NotNull LiveConfigurations liveConfigurations, @NotNull ItineraryCacheApiClient itineraryCacheApiClient) {
        super(context, dVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailsNavigationProvider");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        this.context = context;
        this.facilityDetailsNavigationProvider = dVar;
        this.liveConfigurations = liveConfigurations;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
    }

    private final String e(String facilityId) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            kotlinx.coroutines.i.e(g1.b(), new b(objectRef, this, facilityId, null));
        } catch (IOException unused) {
        }
        return (String) objectRef.element;
    }

    @NotNull
    public IntentNavigationEntry c(@NotNull Context context, @NotNull x facility, boolean hideLocationRelatedArea, @NotNull ro.q facilityFilter, int locationSource, @Nullable String facilityName, boolean withFoundationTransition, @Nullable String deepLinkContext, @Nullable String entitlementId, @Nullable ArrayList<String> hideCtaList) {
        FinderConfigurationModel.FinderConfig config;
        FinderConfigurationModel.NavigationMapper navigationMapper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(facilityFilter, "facilityFilter");
        ro.w.a type = facility.v1().getType();
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        String resortDeepLink = (finderConfiguration == null || (config = finderConfiguration.getConfig()) == null || (navigationMapper = config.getNavigationMapper()) == null) ? null : navigationMapper.getResortDeepLink();
        if (type == ro.w.a.HOTELS && resortDeepLink != null && resortDeepLink.length() != 0) {
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String strE = e(id);
            if (strE != null) {
                IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(StringsKt.replace$default(resortDeepLink, RESERVATION_NUMBER, strE, false, 4, (Object) null)))).m();
                Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
                return intentNavigationEntryM;
            }
        }
        IntentNavigationEntry intentNavigationEntryC = super.c(context, facility, hideLocationRelatedArea, facilityFilter, locationSource, facilityName, withFoundationTransition, deepLinkContext, entitlementId, hideCtaList);
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryC, "getFacilityDetailsNavigationEntry(...)");
        return intentNavigationEntryC;
    }
}
