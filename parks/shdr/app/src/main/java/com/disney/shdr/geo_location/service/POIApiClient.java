package com.disney.shdr.geo_location.service;

import com.disney.shdr.geo_location.model.POIList;
import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface POIApiClient {
    POIList downloadPOIList(String str) throws JsonParseException, IOException;

    void enterPOIGeoFence(String str, String str2, String str3) throws JsonParseException, IOException;
}
