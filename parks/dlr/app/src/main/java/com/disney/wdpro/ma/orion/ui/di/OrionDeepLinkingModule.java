package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.hub.ShouldEnableLLTogglePreset;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowActivity;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkCommonUtilsKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules.OrionDeepLinkReporter;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.deeplink.TripsTabDeepLinkNavigationFactory;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowConfig;
import com.disney.wdpro.ma.orion.ui.legal.OrionLegalDetailsActivity;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterTripsActivity;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.purchase.individual.OrionIndividualPurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.tipboard.OrionTipboardActivity;
import com.disney.wdpro.ma.orion.ui.tipboard.OrionTipboardConfig;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JU\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JO\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00172\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJY\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010&\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020.2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104JW\u0010;\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u00106\u001a\u0004\u0018\u00010\u001c2\u0006\u00107\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010<JW\u0010M\u001a\u0004\u0018\u00010\u00102\u0006\u0010=\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010:\u001a\u00020\n2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\b:\u0010OJ7\u0010S\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060P2\b\b\u0002\u0010R\u001a\u00020\u0006H\u0002¢\u0006\u0004\bS\u0010TJe\u0010Z\u001a\u00020W2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u0010H\u001a\u00020G2\u0006\u0010-\u001a\u00020,2\u0006\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020I2\u0006\u0010V\u001a\u00020U2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0DH\u0001¢\u0006\u0004\bX\u0010Y¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkingModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "facilityId", "productId", OrionDeepLinkConstants.AVAIL_TIME_KEY, "", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "finishScreen", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getExpeditedAccessSelectionNavigationEntry", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", OrionDeepLinkConstants.PLAN_ID_KEY, OrionDeepLinkConstants.GUEST_IDS_KEY, "getFlexModsNavigationEntry", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Ljava/time/LocalTime;", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "getFlexBookingNavigationEntry", "(Landroid/content/Context;Ljava/lang/String;Ljava/time/LocalTime;Ljava/util/List;ZZLjava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", OrionDeepLinkConstants.COLLAPSE_INFO_SECTION_KEY, "Ljava/time/LocalDate;", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "getGeniePlusPurchaseNavigationEntry", "(Landroid/content/Context;Ljava/util/List;ZLjava/lang/String;ZZZLjava/time/LocalDate;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/aligator/d;", OrionDeepLinkConstants.SCREEN_TYPE_KEY, OrionDeepLinkConstants.POLICY_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", ServicesConstants.PRODUCT_TYPE, "parkId", "getLegalNavigationEntry", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/d;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "getCancelNavigationEntry", "(Landroid/content/Context;Ljava/lang/String;I)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "parkPreselectionChannel", "", "storeParkIdPreselection", "(Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "facilityConsumableDataSource", "storeFacilityConsumable", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;)V", OrionDeepLinkConstants.TAB_KEY, OrionDeepLinkConstants.DISPLAY_DATE_KEY, OrionDeepLinkConstants.REFRESH_PLANS_KEY, "Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE, "isTripsEnabled", "getMyDayNavigationEntry", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", ServicesConstants.URL_PARAM_DESTINATION, "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Ljava/util/Optional;", "Lcom/disney/wdpro/ma/orion/ui/deeplink/TripsTabDeepLinkNavigationFactory;", "tripsTabDeepLinkNavigationFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;", "newRelicDeeplinkReporter", "Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkHelper;", "orionDeepLinkHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "createTripsTabDeepLinkEntry", "(Ljava/lang/String;Landroid/net/Uri;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Ljava/util/Optional;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkHelper;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)Z", "", "params", OrionBaseFlutterFragmentActivity.ROUTE_KEY, "getTripsNavigationEntry", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideOrionDeepLinks$orion_ui_release", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Ljava/util/Optional;)Lcom/disney/wdpro/commons/deeplink/a0;", "provideOrionDeepLinks", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDeepLinkingModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDeepLinkingModule.kt\ncom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkingModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,714:1\n1#2:715\n504#3,7:716\n216#4,2:723\n*S KotlinDebug\n*F\n+ 1 OrionDeepLinkingModule.kt\ncom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkingModule\n*L\n692#1:716,7\n693#1:723,2\n*E\n"})
public final class OrionDeepLinkingModule {
    public static final int $stable = 0;

    @NotNull
    private static final String KEY_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR = "minAppVersionOmnibusTripExploreNavBar";

    @NotNull
    private static final String MDX = "mdx";

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.di.OrionDeepLinkingModule$storeParkIdPreselection$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.di.OrionDeepLinkingModule$storeParkIdPreselection$1", f = "OrionDeepLinkingModule.kt", i = {}, l = {571}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $parkId;
        final /* synthetic */ OrionParkPreselectionChannel $parkPreselectionChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionParkPreselectionChannel orionParkPreselectionChannel, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$parkPreselectionChannel = orionParkPreselectionChannel;
            this.$parkId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$parkPreselectionChannel, this.$parkId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionParkPreselectionChannel orionParkPreselectionChannel = this.$parkPreselectionChannel;
                String str = this.$parkId;
                this.label = 1;
                if (orionParkPreselectionChannel.put(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final IntentNavigationEntry createTripsTabDeepLinkEntry(final String destination, final Uri uri, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a appVersionUtils, Optional<TripsTabDeepLinkNavigationFactory> tripsTabDeepLinkNavigationFactory, OrionDeepLinkReporter newRelicDeeplinkReporter, OrionDeepLinkHelper orionDeepLinkHelper, com.disney.wdpro.analytics.o crashHelper) {
        final TripsTabDeepLinkNavigationFactory tripsTabDeepLinkNavigationFactoryOrElse;
        if (isTripsEnabled(remoteConfiguration, appVersionUtils) && (tripsTabDeepLinkNavigationFactoryOrElse = tripsTabDeepLinkNavigationFactory.orElse(null)) != null) {
            return orionDeepLinkHelper.parseAndRegisterWithReporting(newRelicDeeplinkReporter, uri, destination, crashHelper, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.d
                public final Object invoke() {
                    return OrionDeepLinkingModule.createTripsTabDeepLinkEntry$lambda$0(destination, uri, tripsTabDeepLinkNavigationFactoryOrElse);
                }
            });
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry createTripsTabDeepLinkEntry$lambda$0(String str, Uri uri, TripsTabDeepLinkNavigationFactory tripsTabDeepLinkNavigationFactory) {
        Objects.toString(uri);
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IntentNavigationEntry intentNavigationEntryForTripsTab = tripsTabDeepLinkNavigationFactory.forTripsTab(string);
        if (intentNavigationEntryForTripsTab != null) {
            return intentNavigationEntryForTripsTab;
        }
        throw new IllegalStateException("TripsTabDeepLinkNavigationFactory returned null for " + uri);
    }

    private final IntentNavigationEntry getCancelNavigationEntry(Context context, String planId, int requestCode) {
        String string = k0.s("mdx://magicaccess/cancel").a().c(OrionDeepLinkConstants.ID_KEY, planId).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionFlutterPamModifySinglePassActivity.INSTANCE.newIntent(context, new OrionFlutterActivityConfig(string, null, null, 6, null))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().v(requestCode).o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getExpeditedAccessSelectionNavigationEntry(Context context, String facilityId, String productId, String availTime, boolean showCloseIcon, List<String> onboardedGuestIds, String completionDeepLink, boolean finishScreen) {
        List listSplit$default = StringsKt.split$default(facilityId, new String[]{";entityType="}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            throw new IllegalArgumentException("Passed in id must contain both the facilityId and its type.");
        }
        OrionIndividualPurchaseFlowActivity.Companion companion = OrionIndividualPurchaseFlowActivity.INSTANCE;
        OrionFacilityInfo orionFacilityInfo = new OrionFacilityInfo((String) listSplit$default.get(0), (String) listSplit$default.get(1), null, 4, null);
        LocalTime localTime = LocalTime.parse(availTime);
        Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.createIntent(context, new OrionIndividualPurchaseFlowActivity.OrionSelectionConfig(orionFacilityInfo, productId, localTime, onboardedGuestIds, completionDeepLink, showCloseIcon, finishScreen))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getFlexBookingNavigationEntry(Context context, String facilityId, LocalTime availTime, List<String> onboardedGuestIds, boolean showCloseIcon, boolean hasSeenIntro, String completionDeepLink) {
        List listSplit$default = StringsKt.split$default(facilityId, new String[]{";entityType="}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            throw new IllegalArgumentException("Passed in id must contain both the facilityId and its type.");
        }
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionFlexBookingFlowActivity.INSTANCE.createIntent(context, new OrionFlexBookingFlowConfig(new OrionFacilityInfo((String) listSplit$default.get(0), (String) listSplit$default.get(1), null, 4, null), availTime, hasSeenIntro, onboardedGuestIds, completionDeepLink, showCloseIcon, null, 64, null))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getFlexModsNavigationEntry(Context context, String planId, List<String> guestIds, String facilityId, boolean showCloseIcon, List<String> onboardedGuestIds, String completionDeepLink) throws IllegalArgumentException {
        List listSplit$default = StringsKt.split$default(facilityId, new String[]{";entityType="}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionFlexModsFlowActivity.INSTANCE.createIntent(context, new OrionFlexModsFlowConfig(planId, guestIds, new OrionFacilityInfo((String) listSplit$default.get(0), (String) listSplit$default.get(1), null, 4, null), onboardedGuestIds, completionDeepLink, showCloseIcon, null, null, 192, null))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().o().q().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }
        throw new IllegalArgumentException(("Passed in id (" + facilityId + ") must contain both the facilityId and its type.").toString());
    }

    private final IntentNavigationEntry getGeniePlusPurchaseNavigationEntry(Context context, List<String> onboardedGuestIds, boolean showCloseIcon, String completionDeepLink, boolean hasSeenIntro, boolean finishScreen, boolean collapseInfoSection, LocalDate dateToSelect) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionGeniePlusV2PurchaseFlowActivity.INSTANCE.createIntent(context, new OrionGeniePlusV2PurchaseFlowActivity.OrionGeniePlusV2PurchaseFlowConfig(onboardedGuestIds, hasSeenIntro, showCloseIcon, dateToSelect, completionDeepLink, finishScreen, null, collapseInfoSection, 64, null))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getLegalNavigationEntry(Context context, com.disney.wdpro.aligator.d screenType, String policyType, OrionAnalyticsProductType productType, String parkId) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionLegalDetailsActivity.INSTANCE.createIntent(context, policyType, productType, parkId)).w(screenType).withLoginCheck().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMyDayNavigationEntry(Context context, String tab, String parkId, String facilityId, LocalDate displayDate, boolean refreshPlans, ShouldEnableLLTogglePreset shouldEnableLLToggle, boolean isTripsEnabled) {
        if (!Intrinsics.areEqual(tab, OrionHubTabType.DAY_VIEW.getKey())) {
            if (!Intrinsics.areEqual(tab, OrionHubTabType.TIP_BOARD.getKey())) {
                return getTripsNavigationEntry$default(this, context, null, null, 6, null);
            }
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionTipboardActivity.INSTANCE.createIntent(context, new OrionTipboardConfig(parkId, facilityId, displayDate, refreshPlans, shouldEnableLLToggle))).w(com.disney.wdpro.aligator.d.FOUNDATION).withLoginCheck().m();
            Intrinsics.checkNotNull(intentNavigationEntryM);
            return intentNavigationEntryM;
        }
        String str = isTripsEnabled ? OrionDeepLinkConstants.TRIPS : OrionDeepLinkConstants.MY_TRIPS;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        if (displayDate != null) {
            String string = displayDate.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mapCreateMapBuilder.put(OrionDeepLinkConstants.DISPLAY_DATE_KEY, string);
        }
        Unit unit = Unit.INSTANCE;
        return getTripsNavigationEntry(context, MapsKt.build(mapCreateMapBuilder), str);
    }

    private final IntentNavigationEntry getTripsNavigationEntry(Context context, Map<String, String> params, String route) {
        k0.c cVarA = k0.s("mdx://" + route).a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (entry.getValue().length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            cVarA.c((String) entry2.getKey(), (String) entry2.getValue());
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionFlutterTripsActivity.INSTANCE.newIntent(context, new OrionFlutterActivityConfig(string, null, null, 6, null))).w(com.disney.wdpro.aligator.d.FOUNDATION).withAnimations(new com.disney.wdpro.support.anim.c()).o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ IntentNavigationEntry getTripsNavigationEntry$default(OrionDeepLinkingModule orionDeepLinkingModule, Context context, Map map, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 4) != 0) {
            str = OrionDeepLinkConstants.MY_TRIPS;
        }
        return orionDeepLinkingModule.getTripsNavigationEntry(context, map, str);
    }

    private final boolean isTripsEnabled(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a appVersionUtils) {
        String str = (String) remoteConfiguration.getAsType(KEY_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR, String.class);
        return (str == null || str.length() == 0 || !appVersionUtils.b(str, false)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$0(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final OrionFacilityConsumableDataSource orionFacilityConsumableDataSource, final OrionParkPreselectionChannel orionParkPreselectionChannel, final MAParkAppConfiguration mAParkAppConfiguration, final Context context, final RemoteConfiguration remoteConfiguration, final com.disney.wdpro.commons.utils.a aVar, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.MY_GENIE_DAY, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.e
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$0$0(uri, orionDeepLinkingModule, orionFacilityConsumableDataSource, orionParkPreselectionChannel, mAParkAppConfiguration, context, remoteConfiguration, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$0$0(Uri uri, OrionDeepLinkingModule orionDeepLinkingModule, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource, OrionParkPreselectionChannel orionParkPreselectionChannel, MAParkAppConfiguration mAParkAppConfiguration, Context context, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) throws NoWhenBranchMatchedException {
        ShouldEnableLLTogglePreset shouldEnableLLTogglePreset;
        Objects.toString(uri);
        String queryParameter = uri.getQueryParameter(OrionDeepLinkConstants.TAB_KEY);
        if (queryParameter == null) {
            queryParameter = OrionHubTabType.DAY_VIEW.getKey();
        }
        String queryParameter2 = uri.getQueryParameter("facilityId");
        String queryParameter3 = uri.getQueryParameter("parkId");
        String queryParameter4 = uri.getQueryParameter(OrionDeepLinkConstants.DISPLAY_DATE_KEY);
        LocalDate localDate = queryParameter4 != null ? LocalDate.parse(queryParameter4) : null;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter(OrionDeepLinkConstants.REFRESH_PLANS_KEY, false);
        String queryParameter5 = uri.getQueryParameter(OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE);
        Boolean booleanStrictOrNull = queryParameter5 != null ? StringsKt.toBooleanStrictOrNull(queryParameter5) : null;
        if (Intrinsics.areEqual(booleanStrictOrNull, Boolean.TRUE)) {
            shouldEnableLLTogglePreset = ShouldEnableLLTogglePreset.Enabled;
        } else if (Intrinsics.areEqual(booleanStrictOrNull, Boolean.FALSE)) {
            shouldEnableLLTogglePreset = ShouldEnableLLTogglePreset.Disabled;
        } else {
            if (booleanStrictOrNull != null) {
                throw new NoWhenBranchMatchedException();
            }
            shouldEnableLLTogglePreset = ShouldEnableLLTogglePreset.NotSet;
        }
        orionDeepLinkingModule.storeFacilityConsumable(queryParameter2, orionFacilityConsumableDataSource);
        orionDeepLinkingModule.storeParkIdPreselection(orionParkPreselectionChannel, queryParameter3);
        MAParkAppDestination destinationCode = mAParkAppConfiguration.getDestinationCode();
        Objects.toString(localDate);
        Objects.toString(destinationCode);
        return orionDeepLinkingModule.getMyDayNavigationEntry(context, queryParameter, queryParameter3, queryParameter2, localDate, booleanQueryParameter, shouldEnableLLTogglePreset, orionDeepLinkingModule.isTripsEnabled(remoteConfiguration, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$1(OrionDeepLinkHelper orionDeepLinkHelper, final OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.EXPEDITED_ACCESS_SELECTION, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.i
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$1$0(uri, orionDeepLinkReporter, orionDeepLinkingModule, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$1$0(Uri uri, OrionDeepLinkReporter orionDeepLinkReporter, OrionDeepLinkingModule orionDeepLinkingModule, Context context) {
        List<String> listEmptyList;
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null) {
            throw new IllegalStateException("facilityId is a required query param.");
        }
        String queryParameter2 = uri.getQueryParameter("productId");
        if (queryParameter2 == null) {
            throw new IllegalStateException("productId is a required query param");
        }
        String queryParameter3 = uri.getQueryParameter(OrionDeepLinkConstants.AVAIL_TIME_KEY);
        if (queryParameter3 == null) {
            throw new IllegalStateException("availTime is a required query param");
        }
        String queryParameter4 = uri.getQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        if (queryParameter4 == null || (listEmptyList = StringsKt.split$default(queryParameter4, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> list = listEmptyList;
        String queryParameter5 = uri.getQueryParameter(OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY);
        boolean z = queryParameter5 != null ? Boolean.parseBoolean(queryParameter5) : false;
        String queryParameter6 = uri.getQueryParameter(OrionDeepLinkConstants.FINISH_KEY);
        boolean z2 = queryParameter6 != null ? Boolean.parseBoolean(queryParameter6) : false;
        String queryParameter7 = uri.getQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
        orionDeepLinkReporter.reportIncomingDeepLink(uri, OrionDeepLinkConstants.EXPEDITED_ACCESS_SELECTION);
        return orionDeepLinkingModule.getExpeditedAccessSelectionNavigationEntry(context, queryParameter, queryParameter2, queryParameter3, z, list, queryParameter7, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$2(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.EXPEDITED_ACCESS_LEGAL, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.g
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$2$0(uri, orionDeepLinkingModule, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$2$0(Uri uri, OrionDeepLinkingModule orionDeepLinkingModule, Context context) {
        com.disney.wdpro.aligator.d dVarValueOf;
        OrionAnalyticsProductType orionAnalyticsProductType;
        String queryParameter = uri.getQueryParameter(OrionDeepLinkConstants.SCREEN_TYPE_KEY);
        if (queryParameter != null) {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String upperCase = queryParameter.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            dVarValueOf = com.disney.wdpro.aligator.d.valueOf(upperCase);
            if (dVarValueOf == null) {
                dVarValueOf = com.disney.wdpro.aligator.d.STACK;
            }
        } else {
            dVarValueOf = com.disney.wdpro.aligator.d.STACK;
        }
        com.disney.wdpro.aligator.d dVar = dVarValueOf;
        String queryParameter2 = uri.getQueryParameter(OrionDeepLinkConstants.POLICY_TYPE_KEY);
        if (queryParameter2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String queryParameter3 = uri.getQueryParameter("parkId");
        int iHashCode = queryParameter2.hashCode();
        if (iHashCode != -298746451) {
            if (iHashCode != 2160633) {
                if (iHashCode == 438800025 && queryParameter2.equals("INDIVIDUAL")) {
                    orionAnalyticsProductType = OrionAnalyticsProductType.INDIVIDUAL;
                } else {
                    orionAnalyticsProductType = OrionAnalyticsProductType.NONE;
                }
            } else if (queryParameter2.equals("FLEX")) {
                orionAnalyticsProductType = OrionAnalyticsProductType.FLEX;
            } else {
                orionAnalyticsProductType = OrionAnalyticsProductType.NONE;
            }
        } else if (queryParameter2.equals("GENIE_PLUS")) {
            orionAnalyticsProductType = OrionAnalyticsProductType.GENIE_PLUS;
        } else {
            orionAnalyticsProductType = OrionAnalyticsProductType.NONE;
        }
        return orionDeepLinkingModule.getLegalNavigationEntry(context, dVar, queryParameter2, orionAnalyticsProductType, queryParameter3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$3(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.FLEX_SELECTION, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.j
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$3$0(uri, orionDeepLinkingModule, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$3$0(Uri uri, OrionDeepLinkingModule orionDeepLinkingModule, Context context) {
        List<String> listEmptyList;
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null) {
            throw new IllegalStateException("facilityId is a required query param.");
        }
        String queryParameter2 = uri.getQueryParameter(OrionDeepLinkConstants.AVAIL_TIME_KEY);
        if (queryParameter2 == null) {
            throw new IllegalStateException("availTime is a required query param");
        }
        try {
            LocalTime localTime = LocalTime.parse(queryParameter2);
            String queryParameter3 = uri.getQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
            if (queryParameter3 == null || (listEmptyList = StringsKt.split$default(queryParameter3, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<String> list = listEmptyList;
            String queryParameter4 = uri.getQueryParameter(OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY);
            boolean z = queryParameter4 != null ? Boolean.parseBoolean(queryParameter4) : false;
            String queryParameter5 = uri.getQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
            String queryParameter6 = uri.getQueryParameter(OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY);
            boolean z2 = queryParameter6 != null ? Boolean.parseBoolean(queryParameter6) : false;
            Intrinsics.checkNotNull(localTime);
            return orionDeepLinkingModule.getFlexBookingNavigationEntry(context, queryParameter, localTime, list, z, z2, queryParameter5);
        } catch (DateTimeParseException e) {
            throw new IllegalStateException("availTime was not able to be parsed: " + queryParameter2 + ": " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$4(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, final com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.GENIE_PLUS_PURCHASE, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.h
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$4$0(uri, orionDeepLinkingModule, context, oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$4$0(Uri uri, OrionDeepLinkingModule orionDeepLinkingModule, Context context, com.disney.wdpro.analytics.o oVar) {
        List<String> listEmptyList;
        String queryParameter = uri.getQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
        if (queryParameter == null || (listEmptyList = StringsKt.split$default(queryParameter, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> list = listEmptyList;
        String queryParameter2 = uri.getQueryParameter(OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY);
        boolean z = queryParameter2 != null ? Boolean.parseBoolean(queryParameter2) : false;
        String queryParameter3 = uri.getQueryParameter(OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY);
        boolean z2 = queryParameter3 != null ? Boolean.parseBoolean(queryParameter3) : false;
        String queryParameter4 = uri.getQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
        String queryParameter5 = uri.getQueryParameter(OrionDeepLinkConstants.FINISH_KEY);
        boolean z3 = queryParameter5 != null ? Boolean.parseBoolean(queryParameter5) : false;
        String queryParameter6 = uri.getQueryParameter(OrionDeepLinkConstants.COLLAPSE_INFO_SECTION_KEY);
        boolean z4 = queryParameter6 != null ? Boolean.parseBoolean(queryParameter6) : false;
        String queryParameter7 = uri.getQueryParameter(OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
        LocalDate localDate = null;
        if (queryParameter7 != null) {
            try {
                localDate = LocalDate.parse(queryParameter7);
            } catch (DateTimeParseException e) {
                oVar.recordHandledException(e);
            }
        }
        return orionDeepLinkingModule.getGeniePlusPurchaseNavigationEntry(context, list, z, queryParameter4, z2, z3, z4, localDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$5(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.CANCEL, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.f
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$5$0(uri, orionDeepLinkingModule, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$5$0(Uri uri, OrionDeepLinkingModule orionDeepLinkingModule, Context context) {
        Integer intOrNull;
        String queryParameter = uri.getQueryParameter(OrionDeepLinkConstants.ID_KEY);
        if (queryParameter == null) {
            throw new IllegalArgumentException("id is a required query param.");
        }
        String queryParameter2 = uri.getQueryParameter(OrionDeepLinkConstants.REQUEST_CODE_KEY);
        return orionDeepLinkingModule.getCancelNavigationEntry(context, queryParameter, (queryParameter2 == null || (intOrNull = StringsKt.toIntOrNull(queryParameter2)) == null) ? 1002 : intOrNull.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$6(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final OrionDeepLinkingModule orionDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, OrionDeepLinkConstants.FLEX_MODS, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.a
            public final Object invoke() {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$6$0(uri, orionDeepLinkingModule, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$6$0(Uri uri, OrionDeepLinkingModule orionDeepLinkingModule, Context context) {
        String queryParameter = uri.getQueryParameter(OrionDeepLinkConstants.PLAN_ID_KEY);
        if (queryParameter == null) {
            throw new IllegalArgumentException("planId is a required query param.");
        }
        List<String> listFromCSV = OrionDeepLinkCommonUtilsKt.toListFromCSV(uri.getQueryParameter(OrionDeepLinkConstants.GUEST_IDS_KEY));
        String queryParameter2 = uri.getQueryParameter(OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY);
        boolean z = queryParameter2 != null ? Boolean.parseBoolean(queryParameter2) : false;
        List<String> listFromCSV2 = OrionDeepLinkCommonUtilsKt.toListFromCSV(uri.getQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY));
        String queryParameter3 = uri.getQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
        String queryParameter4 = uri.getQueryParameter("facilityId");
        if (queryParameter4 != null) {
            return orionDeepLinkingModule.getFlexModsNavigationEntry(context, queryParameter, listFromCSV, queryParameter4, z, listFromCSV2, queryParameter3);
        }
        throw new IllegalStateException("Incoming facility ID was null.\nuri = " + uri + "\nplanId = " + queryParameter + "\nonboardedGuestIds = " + listFromCSV2 + "\n", MAStackTraceAtCurrentLocation.Companion.getThrowable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$7(OrionDeepLinkingModule orionDeepLinkingModule, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, Optional optional, OrionDeepLinkReporter orionDeepLinkReporter, OrionDeepLinkHelper orionDeepLinkHelper, com.disney.wdpro.analytics.o oVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkingModule.createTripsTabDeepLinkEntry(OrionDeepLinkConstants.TRIPS, uri, remoteConfiguration, aVar, optional, orionDeepLinkReporter, orionDeepLinkHelper, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionDeepLinks$lambda$0$8(OrionDeepLinkingModule orionDeepLinkingModule, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, Optional optional, OrionDeepLinkReporter orionDeepLinkReporter, OrionDeepLinkHelper orionDeepLinkHelper, com.disney.wdpro.analytics.o oVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return orionDeepLinkingModule.createTripsTabDeepLinkEntry(OrionDeepLinkConstants.TRIPS_DETAILS_PATH, uri, remoteConfiguration, aVar, optional, orionDeepLinkReporter, orionDeepLinkHelper, oVar);
    }

    private final void storeFacilityConsumable(String facilityId, OrionFacilityConsumableDataSource facilityConsumableDataSource) {
        if (facilityId != null) {
            List listSplit$default = StringsKt.split$default(facilityId, new String[]{";entityType="}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                facilityConsumableDataSource.put(new OrionFacilityInfo((String) listSplit$default.get(0), (String) listSplit$default.get(1), null, 4, null));
            }
        }
    }

    private final void storeParkIdPreselection(OrionParkPreselectionChannel parkPreselectionChannel, String parkId) {
        kotlinx.coroutines.i.d(q0.b(), (CoroutineContext) null, (r0) null, new AnonymousClass1(parkPreselectionChannel, parkId, null), 3, (Object) null);
    }

    @Singleton
    @NotNull
    public final a0 provideOrionDeepLinks$orion_ui_release(@NotNull final Context context, @NotNull final OrionFacilityConsumableDataSource facilityConsumableDataSource, @NotNull final OrionDeepLinkReporter newRelicDeeplinkReporter, @NotNull final OrionParkPreselectionChannel parkPreselectionChannel, @NotNull final com.disney.wdpro.analytics.o crashHelper, @NotNull final OrionDeepLinkHelper orionDeepLinkHelper, @NotNull final MAParkAppConfiguration parkAppConfiguration, @NotNull final RemoteConfiguration remoteConfiguration, @NotNull final com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull final Optional<TripsTabDeepLinkNavigationFactory> tripsTabDeepLinkNavigationFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityConsumableDataSource, "facilityConsumableDataSource");
        Intrinsics.checkNotNullParameter(newRelicDeeplinkReporter, "newRelicDeeplinkReporter");
        Intrinsics.checkNotNullParameter(parkPreselectionChannel, "parkPreselectionChannel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(orionDeepLinkHelper, "orionDeepLinkHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(tripsTabDeepLinkNavigationFactory, "tripsTabDeepLinkNavigationFactory");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(OrionDeepLinkConstants.MY_GENIE_DAY, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.k
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$0(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, facilityConsumableDataSource, parkPreselectionChannel, parkAppConfiguration, context, remoteConfiguration, appVersionUtils, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.EXPEDITED_ACCESS_SELECTION, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.l
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$1(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, context, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.EXPEDITED_ACCESS_LEGAL, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.m
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$2(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, context, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.FLEX_SELECTION, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.n
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$3(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, context, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.GENIE_PLUS_PURCHASE, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.o
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$4(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, context, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.CANCEL, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.p
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$5(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, context, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.FLEX_MODS, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.q
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$6(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, this, context, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.TRIPS, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.b
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$7(this.a, remoteConfiguration, appVersionUtils, tripsTabDeepLinkNavigationFactory, newRelicDeeplinkReporter, orionDeepLinkHelper, crashHelper, (Uri) obj);
            }
        });
        bVar.register(OrionDeepLinkConstants.TRIPS_DETAILS_PATH, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.c
            public final Object invoke(Object obj) {
                return OrionDeepLinkingModule.provideOrionDeepLinks$lambda$0$8(this.a, remoteConfiguration, appVersionUtils, tripsTabDeepLinkNavigationFactory, newRelicDeeplinkReporter, orionDeepLinkHelper, crashHelper, (Uri) obj);
            }
        });
        return bVar;
    }
}
