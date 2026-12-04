package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
interface MapWithDefault extends Map, KMappedMarker {
    Map getMap();

    Object getOrImplicitDefault(Object obj);
}
