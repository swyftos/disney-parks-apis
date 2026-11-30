package com.disney.wdpro.ma.services.di;

import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.google.ar.core.ImageMetadata;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/services/di/MAServicesModule;", "", "<init>", "()V", "provideDeviceTime", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "timeZone", "Ljava/util/TimeZone;", "locale", "Ljava/util/Locale;", "ma-services_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class MAServicesModule {
    @Singleton
    public final DeviceTime provideDeviceTime(TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new DeviceTime(locale, timeZone);
    }
}
