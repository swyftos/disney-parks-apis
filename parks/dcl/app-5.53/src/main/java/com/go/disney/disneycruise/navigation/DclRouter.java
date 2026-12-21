package com.go.disney.disneycruise.navigation;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.common.base.CharMatcher;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DclRouter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b\u0017\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bBG\b\u0007\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00040\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R0\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/navigation/DclRouter;", "", "", "", "Lkotlin/Function1;", "Landroid/net/Uri;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "routeMap", "", "stateRoom", "Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;", "newRelicDeepLinkHandler", "<init>", "(Ljava/util/Map;Ljava/lang/Long;Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;)V", "uri", "", "trackInvalidUrl", "(Landroid/net/Uri;)V", "path", "navigationFunction", "addRoute", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/NavigationEntry;", "Ljava/util/Map;", "Ljava/lang/Long;", "Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class DclRouter {
    private final NewRelicDeepLinkHandler newRelicDeepLinkHandler;
    private final Map<String, Function1<Uri, NavigationEntry<?>>> routeMap;
    private final Long stateRoom;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmOverloads
    public DclRouter() {
        this(null, null, null, 7, null);
    }

    @JvmOverloads
    public DclRouter(Map<String, ? extends Function1<? super Uri, ? extends NavigationEntry<?>>> map, Long l, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        Intrinsics.checkNotNullParameter(map, "routeMap");
        this.routeMap = map;
        this.stateRoom = l;
        this.newRelicDeepLinkHandler = newRelicDeepLinkHandler;
    }

    public /* synthetic */ DclRouter(Map map, Long l, NewRelicDeepLinkHandler newRelicDeepLinkHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : map, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : newRelicDeepLinkHandler);
    }

    public final void addRoute(String path, Function1<? super Uri, ? extends NavigationEntry<?>> navigationFunction) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationFunction, "navigationFunction");
        String strTrimPath = INSTANCE.trimPath(path);
        Map<String, Function1<Uri, NavigationEntry<?>>> map = this.routeMap;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Function1<android.net.Uri, com.disney.wdpro.aligator.NavigationEntry<*>>>");
        ((HashMap) map).put(strTrimPath, navigationFunction);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    public NavigationEntry<?> getNavigationEntry(Uri uri) {
        String str;
        NavigationEntry<?> navigationEntry;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt.startsWith$default(string, "dcl://", false, 2, (Object) null)) {
            trackInvalidUrl(uri);
            return null;
        }
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null) {
            str = host + path;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        Function1<Uri, NavigationEntry<?>> function1 = this.routeMap.get(INSTANCE.trimPath(str));
        if (function1 != null && (navigationEntry = (NavigationEntry) function1.invoke(uri)) != null) {
            return navigationEntry;
        }
        trackInvalidUrl(uri);
        return null;
    }

    private final void trackInvalidUrl(Uri uri) {
        NewRelicDeepLinkHandler newRelicDeepLinkHandler = this.newRelicDeepLinkHandler;
        if (newRelicDeepLinkHandler != null) {
            String simpleName = DclRouter.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            newRelicDeepLinkHandler.trackInvalidDeepLinkError(simpleName, uri.toString(), "items.action.value", this.stateRoom);
        }
    }

    /* JADX INFO: compiled from: DclRouter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b>\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/go/disney/disneycruise/navigation/DclRouter$Companion;", "", "<init>", "()V", "SLASH", "", "DCL_SCHEME", "", "MY_ACCOUNT", "SHIP_TIPS", "DEBARKATION", "HELP", "PRIVACY_LEGAL", "CONNECT_AT_SEA", "FUTURE_CRUISE", "DCL_LANDING", "DINNING_SCHEDULE", "CHAT_INBOX", "ADD_RESERVATION", "ACCOUNT_SETTINGS", "SHOP_ONBOARD_GIFTS", "PREFERENCE_CENTER", "VIRTUAL_QUEUE_LEARN_MORE", "VIRTUAL_QUEUE_VIEW_TICKET", "CREW_MEMBER_HALF_STACK", "MENU_LEARN_MORE", "MUSTER_LANDING", "NATIVE_PLAYER", "MUSTER_MAP", "MUSTER_LEARN_MORE", "CRUISE_FOLIO_DETAILS", "CRUISE_FOLIO_ORDERS", "CRUISE_FOLIO_ERROR", "PAYMENT_METHOD", "CHARGING_PRIVILEGES", "PAY_FOR", "PAYMENT_METHOD_FAQ", "MODIFY_PAYMENT", "CONTENT_PAGE", "ABOUT_APP", "EXPLORE_CATEGORY_PAGE", "READ_MORE_RICH_TEXT", "GALLERY_PAGE", "EXPLORE_BOOKABLES_HYBRID_FLOW", "HYBRID_FLOW", "MAGIC_BANDS_ATHOME_GUIDE_SCREEN", "MAGIC_BANDS_GUIDE_SCREEN", "EXPLORE_VENUE_DETAIL", "MAGIC_BANDS_HALF_STACK", "BUILD_A_BAND", "MOBILE_STREAMING", "UNCHARTED_ADVENTURE_GAME", "DISNEY_UNCHARTED_ADVENTURE_LEARN_MORE", "MAGIC_BAND_DETAILS", "DESTINATION_INFO", "SPOTLIGHT_DETAILS", "EXPLORE_ACTIVITY", "MENU", "FINDER_DETAILS", "MENU_DETAILS", "DESTINATION_INFO_PORT_MAP", "EXPLORE_DECK_PLANS_CONTEXTUAL", "AT_HOME_ADD_RESERVATION", "AT_HOME_SWITCH_RESERVATION", "AT_HOME_DOWNLOAD_YOUR_FOLIO", "AT_HOME_PROHIBITED_ITEMS_DETAILS", "PHOTOPASS_MEDIA_DOWNLOADS", "trimPath", "path", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String trimPath(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            String strTrimFrom = CharMatcher.is('/').trimFrom(path);
            Intrinsics.checkNotNullExpressionValue(strTrimFrom, "trimFrom(...)");
            return strTrimFrom;
        }
    }
}
