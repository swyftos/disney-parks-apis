package com.disney.wdpro.ticketsandpasses.utils;

import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TicketsAndPassesDeepLinkUtils {
    private static final String TICKETS_AND_PASSES_DEEPLINK_HOST = "tickets_and_passes";

    private TicketsAndPassesDeepLinkUtils() {
    }

    public static IntentNavigationEntry applyVisualIdToNavigationEntry(IntentNavigationEntry intentNavigationEntry, Uri uri) {
        if (intentNavigationEntry == null) {
            return intentNavigationEntry;
        }
        String strExtractVisualIdFromUri = extractVisualIdFromUri(uri);
        if (!y.b(strExtractVisualIdFromUri)) {
            Object target = intentNavigationEntry.getTarget();
            if (target instanceof Intent) {
                ((Intent) target).putExtra("deeplinkVisualId", strExtractVisualIdFromUri);
            }
        }
        return intentNavigationEntry;
    }

    public static String extractVisualIdFromIntent(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("deeplinkVisualId");
        return !y.b(stringExtra) ? TicketsAndPassesStringUtils.normalizeVisualId(stringExtra) : extractVisualIdFromUri(intent.getData());
    }

    private static String extractVisualIdFromPath(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (y.b(lastPathSegment) || lastPathSegment.equalsIgnoreCase(uri.getHost()) || TICKETS_AND_PASSES_DEEPLINK_HOST.equalsIgnoreCase(lastPathSegment) || "visualId".equalsIgnoreCase(lastPathSegment)) {
            return null;
        }
        return lastPathSegment;
    }

    public static String extractVisualIdFromUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("visualId");
        if (y.b(queryParameter)) {
            queryParameter = extractVisualIdFromPath(uri);
        }
        return TicketsAndPassesStringUtils.normalizeVisualId(queryParameter);
    }
}
