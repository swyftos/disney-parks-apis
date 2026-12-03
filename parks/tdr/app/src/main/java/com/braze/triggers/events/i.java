package com.braze.triggers.events;

import android.util.Base64;
import com.braze.models.k;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class i implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15446d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f15449c;

    public i() {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.f15448b = jNowInMilliseconds;
        this.f15447a = jNowInMilliseconds / 1000;
    }

    public static String a(String str) {
        if (StringUtils.isNullOrBlank(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0)).split("_")[0];
        } catch (Exception e5) {
            BrazeLogger.e(f15446d, "Unexpected error decoding Base64 encoded campaign Id " + str, e5);
            return null;
        }
    }

    public final k b() {
        return this.f15449c;
    }
}
