package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.d0;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.menu_list.ui.activities.MenuListDiningActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterActivity;
import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity;
import com.google.common.base.y;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.q;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\nJ'\u0010\u001f\u001a\n \u001e*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\nJ\u0017\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010(\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010&J\u001f\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/OppDineDeepLinkModule;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getFinderDetailDeepLinkNavigation", "(Landroid/net/Uri;Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "autoSelect", "getMobileOrderMenuDeepLinkNavigation", "(Landroid/net/Uri;Landroid/content/Context;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "getMobileOrderMenuListDeeplinkNavigation", "(Landroid/net/Uri;Landroid/content/Context;Lyn/l;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Landroid/content/Intent;", "navigateToDiningMenu", "(Landroid/content/Context;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;)Landroid/content/Intent;", "getMobileOrderRestaurantDetailDeepLinkNavigation", "isQrCode", "kotlin.jvm.PlatformType", "getRestaurantListNavigationEntry", "(Landroid/content/Context;Z)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "getFacilityIdFromUri", "(Landroid/net/Uri;)Ljava/lang/String;", "handleOppOrderDetailAction", "getMyOrdersDeepLinkNavigation", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getMyOrdersTargetDeepLinkNavigation", "getMapViewDeepLinkNavigation", "getMobileOrderRouterDeepLinkNavigation", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideMobileOrderDeepLinkNavigationProvider", "(Landroid/content/Context;Lyn/l;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;)Lcom/disney/wdpro/commons/deeplink/a0;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppDineDeepLinkModule {
    public static final int $stable = 0;

    @NotNull
    private static final String IM_HERE_TAP_PARAM_VALUE = "true";

    private final String getFacilityIdFromUri(Uri uri) {
        return uri.getQueryParameter("facilityId");
    }

    private final IntentNavigationEntry getFinderDetailDeepLinkNavigation(Uri uri, Context context) {
        String facilityIdFromUri = getFacilityIdFromUri(uri);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(y.b(facilityIdFromUri) ? MobileOrderHomeActivity.Companion.createIntent$default(MobileOrderHomeActivity.Companion, context, false, false, 6, (Object) null) : FinderDetailsActivity.a.n(FinderDetailsActivity.Companion, context, (x) null, false, (q) null, -1, facilityIdFromUri, (String) null, com.disney.wdpro.aligator.d.STACK, (String) null, (ArrayList) null, (String) null, (String) null, (ArrayList) null, 7936, (Object) null)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMapViewDeepLinkNavigation(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MobileOrderHomeActivity.Companion.createMapViewIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMobileOrderMenuDeepLinkNavigation(Uri uri, Context context, boolean autoSelect) {
        String facilityIdFromUri = getFacilityIdFromUri(uri);
        String queryParameter = uri.getQueryParameter(ServicesConstants.OFFER_ID);
        String queryParameter2 = uri.getQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("isQRCode", false);
        if (facilityIdFromUri == null || facilityIdFromUri.length() == 0) {
            IntentNavigationEntry restaurantListNavigationEntry = getRestaurantListNavigationEntry(context, booleanQueryParameter);
            Intrinsics.checkNotNull(restaurantListNavigationEntry);
            return restaurantListNavigationEntry;
        }
        IntentNavigationEntry intentNavigationEntryCreateIntentNavigationToMenuList = OppDineActivity.createIntentNavigationToMenuList(context, facilityIdFromUri, queryParameter, queryParameter2, null, booleanQueryParameter, true, autoSelect);
        Intrinsics.checkNotNull(intentNavigationEntryCreateIntentNavigationToMenuList);
        return intentNavigationEntryCreateIntentNavigationToMenuList;
    }

    static /* synthetic */ IntentNavigationEntry getMobileOrderMenuDeepLinkNavigation$default(OppDineDeepLinkModule oppDineDeepLinkModule, Uri uri, Context context, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return oppDineDeepLinkModule.getMobileOrderMenuDeepLinkNavigation(uri, context, z);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014 A[PHI: r0
  0x0014: PHI (r0v2 boolean) = (r0v0 boolean), (r0v3 boolean) binds: [B:5:0x000b, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    private final IntentNavigationEntry getMobileOrderMenuListDeeplinkNavigation(Uri uri, Context context, yn.l facilityRepository, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppConfiguration oppConfiguration) {
        Intent intentCreateIntent$default;
        Facility facilityFindWithId;
        String facilityIdFromUri = getFacilityIdFromUri(uri);
        boolean z = false;
        if (facilityIdFromUri == null || (facilityFindWithId = facilityRepository.findWithId(facilityIdFromUri)) == null) {
            intentCreateIntent$default = MobileOrderHomeActivity.Companion.createIntent$default(MobileOrderHomeActivity.Companion, context, false, false, 6, (Object) null);
        } else {
            intentCreateIntent$default = navigateToDiningMenu(context, facilityFindWithId, mobileOrderLiveConfigurations, oppConfiguration);
            z = true;
            if (intentCreateIntent$default == null) {
                intentCreateIntent$default = MobileOrderHomeActivity.Companion.createIntent$default(MobileOrderHomeActivity.Companion, context, false, false, 6, (Object) null);
            }
        }
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(intentCreateIntent$default).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.e());
        if (z) {
            IntentNavigationEntry intentNavigationEntryM = bVarWithAnimations.m();
            Intrinsics.checkNotNull(intentNavigationEntryM);
            return intentNavigationEntryM;
        }
        IntentNavigationEntry intentNavigationEntryM2 = bVarWithAnimations.withLoginCheck().m();
        Intrinsics.checkNotNull(intentNavigationEntryM2);
        return intentNavigationEntryM2;
    }

    private final IntentNavigationEntry getMobileOrderRestaurantDetailDeepLinkNavigation(Uri uri, Context context) {
        String facilityIdFromUri = getFacilityIdFromUri(uri);
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("isQRCode", false);
        if (y.b(facilityIdFromUri)) {
            IntentNavigationEntry restaurantListNavigationEntry = getRestaurantListNavigationEntry(context, booleanQueryParameter);
            Intrinsics.checkNotNull(restaurantListNavigationEntry);
            return restaurantListNavigationEntry;
        }
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MobileOrderFinderDetailsActivity.Companion.createNavigationEntryForFacilityId(context, facilityIdFromUri, true, booleanQueryParameter)).withLoginCheck().m();
        Intrinsics.checkNotNull(intentNavigationEntryM);
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMobileOrderRouterDeepLinkNavigation(Context context, Uri uri) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MobileOrderRouterActivity.Companion.createIntentNavigation(context, true, uri.getBooleanQueryParameter("isQRCode", false))).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMyOrdersDeepLinkNavigation(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MyOrdersActivity.createIntentToMyOrders(context, null, MyOrdersActivity.MyOrdersNavigationEntry.DEEP_LINK)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMyOrdersTargetDeepLinkNavigation(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b((Intent) MyOrdersActivity.createIntentNavigationToMyOrders(context, MyOrdersActivity.MyOrdersNavigationEntry.DEEP_LINK).getTarget()).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getRestaurantListNavigationEntry(Context context, boolean isQrCode) {
        return new IntentNavigationEntry.b(MobileOrderHomeActivity.Companion.createIntent(context, true, isQrCode)).withLoginCheck().m();
    }

    private final IntentNavigationEntry handleOppOrderDetailAction(Uri uri, Context context) {
        IntentNavigationEntry.b bVar;
        String queryParameter = uri.getQueryParameter("orderUUID");
        String queryParameter2 = uri.getQueryParameter("imHereTap");
        String queryParameter3 = uri.getQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY);
        if (queryParameter == null || queryParameter.length() == 0) {
            bVar = null;
        } else {
            bVar = (queryParameter2 == null || !Intrinsics.areEqual(queryParameter2, IM_HERE_TAP_PARAM_VALUE)) ? new IntentNavigationEntry.b(MyOrdersActivity.createIntentNavigationToOrderDetail(context, queryParameter, MyOrdersActivity.MyOrdersNavigationEntry.DEEP_LINK, queryParameter3)) : new IntentNavigationEntry.b(MyOrdersActivity.createIntentNavigationToOrderDetailTransitionPrepareOrder(context, queryParameter, MyOrdersActivity.MyOrdersNavigationEntry.DEEP_LINK, queryParameter3));
        }
        if (bVar == null) {
            return getMyOrdersDeepLinkNavigation(context);
        }
        IntentNavigationEntry intentNavigationEntryM = bVar.withLoginCheck().m();
        Intrinsics.checkNotNull(intentNavigationEntryM);
        return intentNavigationEntryM;
    }

    private final Intent navigateToDiningMenu(Context context, Facility facility, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppConfiguration oppConfiguration) {
        if (mobileOrderLiveConfigurations.isHybridMenuEnabled(oppConfiguration.getHybridMenuMinAppVersionOverride())) {
            MobileOrderDiningMenuHybridActivity.Companion companion = MobileOrderDiningMenuHybridActivity.Companion;
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            return MobileOrderDiningMenuHybridActivity.Companion.newInstance$default(companion, context, id, facility.getName(), false, 8, (Object) null);
        }
        MenuListDiningActivity.Companion companion2 = MenuListDiningActivity.INSTANCE;
        String id2 = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return companion2.newInstance(context, id2, facility.getName(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$0(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return oppDineDeepLinkModule.getMobileOrderMenuDeepLinkNavigation(uri, context, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$1(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return oppDineDeepLinkModule.getFinderDetailDeepLinkNavigation(uri, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$10(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, yn.l lVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppConfiguration oppConfiguration, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return oppDineDeepLinkModule.getMobileOrderMenuListDeeplinkNavigation(uri, context, lVar, mobileOrderLiveConfigurations, oppConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$2(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return getMobileOrderMenuDeepLinkNavigation$default(oppDineDeepLinkModule, uri, context, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$3(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return oppDineDeepLinkModule.getMobileOrderRestaurantDetailDeepLinkNavigation(uri, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$4(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return oppDineDeepLinkModule.handleOppOrderDetailAction(uri, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$5(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return oppDineDeepLinkModule.getMyOrdersDeepLinkNavigation(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$6(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return oppDineDeepLinkModule.getMyOrdersTargetDeepLinkNavigation(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$7(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        return oppDineDeepLinkModule.getMapViewDeepLinkNavigation(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$8(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return oppDineDeepLinkModule.getMobileOrderRouterDeepLinkNavigation(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideMobileOrderDeepLinkNavigationProvider$lambda$0$9(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return getMobileOrderMenuDeepLinkNavigation$default(oppDineDeepLinkModule, uri, context, false, 4, null);
    }

    @NotNull
    public final a0 provideMobileOrderDeepLinkNavigationProvider(@NotNull final Context context, @NotNull final yn.l facilityRepository, @NotNull final MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull final OppConfiguration oppConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(d0.OPP_MENU.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.a
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$0(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_FINDER_RESTAURANT_DETAIL.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.d
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$1(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_RESTAURANT_ATW.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.e
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$2(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_MOBILE_RESTAURANT_DETAIL.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.f
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$3(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_ORDER_DETAIL.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.g
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$4(this.a, context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.l.MOBILE_FOOD_ORDERS.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.h
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$5(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_MOBILE_FOOD_ORDERS.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.i
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$6(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_MAP_VIEW.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.j
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$7(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_RESTAURANT_LIST.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.k
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$8(this.a, context, (Uri) obj);
            }
        });
        bVar.register(d0.OPP_FREEZE_ATW.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.b
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$9(this.a, context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.l.RESTAURANT_MENU.getLink(), new Function1() { // from class: com.disney.wdpro.opp.dine.di.c
            public final Object invoke(Object obj) {
                return OppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider$lambda$0$10(this.a, context, facilityRepository, mobileOrderLiveConfigurations, oppConfiguration, (Uri) obj);
            }
        });
        return bVar;
    }
}
