package org.slf4j;

import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.helpers.Reporter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: loaded from: classes10.dex */
public class MarkerFactory {
    static IMarkerFactory a;

    static {
        SLF4JServiceProvider sLF4JServiceProviderE = LoggerFactory.e();
        if (sLF4JServiceProviderE != null) {
            a = sLF4JServiceProviderE.getMarkerFactory();
            return;
        }
        Reporter.error("Failed to find provider");
        Reporter.error("Defaulting to BasicMarkerFactory.");
        a = new BasicMarkerFactory();
    }

    private MarkerFactory() {
    }

    public static Marker getDetachedMarker(String str) {
        return a.getDetachedMarker(str);
    }

    public static IMarkerFactory getIMarkerFactory() {
        return a;
    }

    public static Marker getMarker(String str) {
        return a.getMarker(str);
    }
}
