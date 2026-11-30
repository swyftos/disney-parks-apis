package com.disney.wdpro.ma.orion.ui.di;

import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules.OrionDeepLinkReporter;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkHelper;", "", "<init>", "()V", "Landroid/net/Uri;", "", "getDestination", "(Landroid/net/Uri;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;", "reporter", "uri", ServicesConstants.URL_PARAM_DESTINATION, "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlin/Function0;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "block", "parseAndRegisterWithReporting", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;Landroid/net/Uri;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDeepLinkHelper {
    public static final int $stable = 0;

    @Inject
    public OrionDeepLinkHelper() {
    }

    public static /* synthetic */ IntentNavigationEntry parseAndRegisterWithReporting$default(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, Uri uri, String str, com.disney.wdpro.analytics.o oVar, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            str = orionDeepLinkHelper.getDestination(uri);
        }
        return orionDeepLinkHelper.parseAndRegisterWithReporting(orionDeepLinkReporter, uri, str, oVar, function0);
    }

    @NotNull
    public final String getDestination(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return uri.getHost() + "/" + uri.getPath();
    }

    @Nullable
    public final IntentNavigationEntry parseAndRegisterWithReporting(@NotNull OrionDeepLinkReporter reporter, @NotNull Uri uri, @NotNull String destination, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull Function0<? extends IntentNavigationEntry> block) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, ServicesConstants.URL_PARAM_DESTINATION);
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(block, "block");
        Objects.toString(uri);
        reporter.reportIncomingDeepLink(uri, destination);
        try {
            IntentNavigationEntry intentNavigationEntry = (IntentNavigationEntry) block.invoke();
            reporter.reportOutgoingIntentNavigationEntry(uri, destination, intentNavigationEntry);
            return intentNavigationEntry;
        } catch (Exception e) {
            reporter.reportDeepLinkError(uri, destination, e);
            crashHelper.recordHandledException(e);
            return null;
        }
    }
}
