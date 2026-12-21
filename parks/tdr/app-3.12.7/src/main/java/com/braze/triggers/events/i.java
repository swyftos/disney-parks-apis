package com.braze.triggers.events;

import android.util.Base64;
import com.braze.models.k;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class i implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f24924d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f24927c;

    public i() {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.f24926b = jNowInMilliseconds;
        this.f24925a = jNowInMilliseconds / 1000;
    }

    public static String a(String str) {
        if (StringUtils.isNullOrBlank(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0)).split("_")[0];
        } catch (Exception e10) {
            BrazeLogger.e(f24924d, "Unexpected error decoding Base64 encoded campaign Id " + str, e10);
            return null;
        }
    }

    public final k b() {
        return this.f24927c;
    }
}
