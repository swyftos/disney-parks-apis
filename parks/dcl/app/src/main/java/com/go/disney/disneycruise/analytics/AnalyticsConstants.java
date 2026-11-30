package com.go.disney.disneycruise.analytics;

import com.google.common.collect.Maps;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnalyticsConstants.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/analytics/AnalyticsConstants;", "", "<init>", "()V", "", "", "RESET_LINK_CATEGORY_CONTEXT", "Ljava/util/Map$Entry;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsConstants {
    public static final int $stable;
    public static final AnalyticsConstants INSTANCE = new AnalyticsConstants();

    @JvmField
    public static final Map.Entry<String, String> RESET_LINK_CATEGORY_CONTEXT;

    private AnalyticsConstants() {
    }

    static {
        Map.Entry<String, String> entryImmutableEntry = Maps.immutableEntry("link.category=", "Help");
        Intrinsics.checkNotNullExpressionValue(entryImmutableEntry, "immutableEntry(...)");
        RESET_LINK_CATEGORY_CONTEXT = entryImmutableEntry;
        $stable = 8;
    }
}
