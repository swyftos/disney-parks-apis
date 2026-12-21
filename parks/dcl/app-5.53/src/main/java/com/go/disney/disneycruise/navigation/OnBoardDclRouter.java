package com.go.disney.disneycruise.navigation;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardDclRouter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eBG\b\u0007\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00050\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "routeMap", "", "", "Lkotlin/Function1;", "Landroid/net/Uri;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "stateRoom", "", "newRelicDeepLinkHandler", "Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;", "<init>", "(Ljava/util/Map;Ljava/lang/Long;Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;)V", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class OnBoardDclRouter extends DclRouter {
    @JvmOverloads
    public OnBoardDclRouter() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ OnBoardDclRouter(Map map, Long l, NewRelicDeepLinkHandler newRelicDeepLinkHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : map, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : newRelicDeepLinkHandler);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OnBoardDclRouter(Map<String, ? extends Function1<? super Uri, ? extends NavigationEntry<?>>> map, Long l, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        super(map, l, newRelicDeepLinkHandler);
        Intrinsics.checkNotNullParameter(map, "routeMap");
    }
}
