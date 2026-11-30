package com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules;

import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.OrionNewRelicAttributeNameConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.OrionNewRelicReporter;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007J\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;", "", "reporter", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/OrionNewRelicReporter;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/OrionNewRelicReporter;)V", "moduleName", "", "reportIncomingDeepLink", "", "uri", "Landroid/net/Uri;", ServicesConstants.URL_PARAM_DESTINATION, "reportOutgoingIntentNavigationEntry", "intentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "reportDeepLinkError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDeepLinkReporter {

    @NotNull
    private static final String DEEP_LINK_EVENT_TYPE = "Deep Link Event";

    @NotNull
    private static final String DEEP_LINK_MESSAGE_ERROR = "Error";

    @NotNull
    private static final String DEEP_LINK_MESSAGE_INCOMING = "Incoming";

    @NotNull
    private static final String DEEP_LINK_MESSAGE_OUTGOING = "Outgoing";

    @NotNull
    private final String moduleName;

    @NotNull
    private final OrionNewRelicReporter reporter;
    public static final int $stable = 8;

    @Inject
    public OrionDeepLinkReporter(@NotNull OrionNewRelicReporter orionNewRelicReporter) {
        Intrinsics.checkNotNullParameter(orionNewRelicReporter, "reporter");
        this.reporter = orionNewRelicReporter;
        this.moduleName = "DEEP_LINK";
    }

    public final void reportDeepLinkError(@NotNull Uri uri, @NotNull String destination, @NotNull Exception e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, ServicesConstants.URL_PARAM_DESTINATION);
        Intrinsics.checkNotNullParameter(e, "e");
        this.reporter.reportCustomEvent(this.moduleName, DEEP_LINK_EVENT_TYPE, "Error", MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_URI, uri.toString()), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_DESTINATION, destination), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_EXCEPTION_TYPE, e.getClass().toString()), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_EXCEPTION_MESSAGE, String.valueOf(e.getMessage()))}));
    }

    public final void reportIncomingDeepLink(@NotNull Uri uri, @NotNull String destination) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, ServicesConstants.URL_PARAM_DESTINATION);
        this.reporter.reportCustomEvent(this.moduleName, DEEP_LINK_EVENT_TYPE, DEEP_LINK_MESSAGE_INCOMING, MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_URI, uri.toString()), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_DESTINATION, destination)}));
    }

    public final void reportOutgoingIntentNavigationEntry(@NotNull Uri uri, @NotNull String destination, @NotNull IntentNavigationEntry intentNavigationEntry) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, ServicesConstants.URL_PARAM_DESTINATION);
        Intrinsics.checkNotNullParameter(intentNavigationEntry, "intentNavigationEntry");
        this.reporter.reportCustomEvent(this.moduleName, DEEP_LINK_EVENT_TYPE, DEEP_LINK_MESSAGE_OUTGOING, MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_URI, uri.toString()), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_DESTINATION, destination), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_INTENT_NAVIGATION_ENTRY_TARGET, ((Intent) intentNavigationEntry.getTarget()).toString()), TuplesKt.to(OrionNewRelicAttributeNameConstants.ATTRIBUTE_INTENT_NAVIGATION_ENTRY_EXTRAS, String.valueOf(((Intent) intentNavigationEntry.getTarget()).getExtras()))}));
    }
}
