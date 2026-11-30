package com.disney.wdpro.itinerary_cache.model.util;

import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
public abstract class c {
    protected static final SimpleDateFormat SIMPLE_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    protected static final uw.a encryptionHelper = uw.a.b();
}
