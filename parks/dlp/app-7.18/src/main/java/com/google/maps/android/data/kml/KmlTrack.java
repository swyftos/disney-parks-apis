package com.google.maps.android.data.kml;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class KmlTrack extends KmlLineString {
    private final HashMap mProperties;
    private final ArrayList mTimestamps;

    public KmlTrack(ArrayList<LatLng> arrayList, ArrayList<Double> arrayList2, ArrayList<Long> arrayList3, HashMap<String, String> map) {
        super(arrayList, arrayList2);
        this.mTimestamps = arrayList3;
        this.mProperties = map;
    }

    public ArrayList<Long> getTimestamps() {
        return this.mTimestamps;
    }

    public HashMap<String, String> getProperties() {
        return this.mProperties;
    }
}
