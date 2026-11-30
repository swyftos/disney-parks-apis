package com.disney.wdpro.locationservices.location_regions.log;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLoggerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "eventHandlers", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "<init>", "(Ljava/util/Set;)V", "logEvent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "event", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyLocationLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyLocationLogger.kt\ncom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLoggerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1869#2,2:140\n*S KotlinDebug\n*F\n+ 1 DisneyLocationLogger.kt\ncom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLoggerImpl\n*L\n130#1:140,2\n*E\n"})
public final class DisneyLocationEventLoggerImpl implements DisneyLocationEventLogger {

    @NotNull
    private final Set<DisneyLocationEventHandler> eventHandlers;

    /* JADX WARN: Multi-variable type inference failed */
    public DisneyLocationEventLoggerImpl(@NotNull Set<? extends DisneyLocationEventHandler> set) {
        Intrinsics.checkNotNullParameter(set, "eventHandlers");
        this.eventHandlers = set;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger
    public void logEvent(@NotNull DisneyLocationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.eventHandlers.iterator();
        while (it.hasNext()) {
            try {
                ((DisneyLocationEventHandler) it.next()).logEvent(event);
            } catch (Exception unused) {
            }
        }
    }
}
