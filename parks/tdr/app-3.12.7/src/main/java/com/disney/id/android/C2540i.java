package com.disney.id.android;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: com.disney.id.android.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateISO8601.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljava/util/Date;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Date;)Ljava/lang/String;", "OneID_release"}, k = 2, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2540i {
    public static final String a(Date date) {
        C4448t.f(date, "<this>");
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZ", Locale.US).format(date);
    }
}
