package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
interface MutableMapWithDefault extends Map, MapWithDefault, KMutableMap {
    @Override // kotlin.collections.MapWithDefault
    Map getMap();
}
