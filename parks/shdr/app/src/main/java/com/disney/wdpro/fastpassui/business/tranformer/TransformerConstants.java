package com.disney.wdpro.fastpassui.business.tranformer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface TransformerConstants {
    public static final String DB_ID_STRING_FORMATTER = "%s;entityType=%s;destination=shdr";
    public static final String DB_VIEW_AREA_ID_STRING_FORMATTER = "%s;entityType=viewing-area";

    public interface Error {
        public static final String SERVER_INPUT_SHOULD_NOT_BE_NULL = "The server returns null inside a list";
        public static final String WRONG_PARTY_SERVER_RESPONSE = "The server returns inconsistent data on a party";
    }
}
