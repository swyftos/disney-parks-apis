package com.disney.wdpro.park.splash;

import android.content.Context;
import com.disney.wdpro.support.AppConfiguration;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class SplashAnimationHelper {
    protected AppConfiguration appConfig;
    private final Context context;
    private final SimpleDateFormat splashDateFormat;

    @Inject
    public SplashAnimationHelper(Context context, AppConfiguration appConfiguration) {
        this.appConfig = appConfiguration;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        this.splashDateFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        this.context = context;
    }
}
