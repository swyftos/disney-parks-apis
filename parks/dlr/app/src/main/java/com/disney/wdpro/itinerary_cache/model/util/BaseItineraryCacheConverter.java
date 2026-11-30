package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.itinerary_cache.security.EncryptionHelper;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public abstract class BaseItineraryCacheConverter {
    protected static final String EMPTY_LIST_STRING = "[]";
    protected static final String EMPTY_STRING = "";
    protected static final String TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    protected static final SimpleDateFormat SIMPLE_DATE_FORMAT = new SimpleDateFormat(TIME_FORMAT, Locale.US);
    protected static final EncryptionHelper encryptionHelper = EncryptionHelper.getInstance();

    BaseItineraryCacheConverter() {
    }
}
