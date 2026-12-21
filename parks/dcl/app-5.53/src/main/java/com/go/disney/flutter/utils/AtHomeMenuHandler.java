package com.go.disney.flutter.utils;

import android.view.MenuItem;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeMenuHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B9\u00120\b\u0002\u0010\u0007\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0010\u0010\u0011RJ\u0010\u0007\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/go/disney/flutter/utils/AtHomeMenuHandler;", "", "Ljava/util/HashMap;", "", "Lkotlin/Function0;", "", "Lkotlin/collections/HashMap;", "menuActions", "<init>", "(Ljava/util/HashMap;)V", "Landroid/view/MenuItem;", "item", "handleMenuItem", "(Landroid/view/MenuItem;)V", "title", OnBoardMetricsAnalyticsConstants.ACTION, "addMenuAction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/HashMap;", "getMenuActions", "()Ljava/util/HashMap;", "setMenuActions", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeMenuHandler {
    private HashMap<String, Function0<Unit>> menuActions;

    /* JADX WARN: Illegal instructions before constructor call */
    public AtHomeMenuHandler() {
        HashMap map = null;
        this(map, 1, map);
    }

    public AtHomeMenuHandler(HashMap<String, Function0<Unit>> map) {
        Intrinsics.checkNotNullParameter(map, "menuActions");
        this.menuActions = map;
    }

    public /* synthetic */ AtHomeMenuHandler(HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : map);
    }

    public final void handleMenuItem(MenuItem item) {
        HashMap<String, Function0<Unit>> map = this.menuActions;
        String strValueOf = String.valueOf(item != null ? item.getTitle() : null);
        Locale locale = Locale.ROOT;
        String lowerCase = strValueOf.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (map.containsKey(lowerCase)) {
            HashMap<String, Function0<Unit>> map2 = this.menuActions;
            String lowerCase2 = String.valueOf(item != null ? item.getTitle() : null).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            Function0<Unit> function0 = map2.get(lowerCase2);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        HashMap<String, Function0<Unit>> map3 = this.menuActions;
        String lowerCase3 = "default".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        Function0<Unit> function1 = map3.get(lowerCase3);
        if (function1 != null) {
            function1.invoke();
        }
    }

    public final void addMenuAction(String title, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        HashMap<String, Function0<Unit>> map = this.menuActions;
        String lowerCase = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, action);
    }
}
