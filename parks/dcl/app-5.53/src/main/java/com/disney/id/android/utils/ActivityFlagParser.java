package com.disney.id.android.utils;

import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneID;
import com.disney.id.android.logging.Logger;
import java.lang.reflect.Field;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ActivityFlagParser.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/utils/ActivityFlagParser;", "", "<init>", "()V", "", "overrideFlags", "", "getActivityFlags", "(I)Ljava/lang/String;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ActivityFlagParser {
    private final String TAG = OneID.class.getSimpleName();

    @Inject
    public Logger logger;

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final String getActivityFlags(int overrideFlags) {
        Field[] declaredFields = Intent.class.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        StringBuilder sb = new StringBuilder("flagNames(");
        if (overrideFlags == 0) {
            sb.append("NO_FLAG)");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        for (Field field : declaredFields) {
            String name = field.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "FLAG_", false, 2, (Object) null)) {
                try {
                    if ((field.getInt(null) | overrideFlags) == overrideFlags) {
                        sb.append(field.getName());
                        sb.append("|");
                    }
                } catch (Exception e) {
                    Logger logger$OneID_release = getLogger$OneID_release();
                    String str = this.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "TAG");
                    logger$OneID_release.w(str, "Failed to get Activity Flags associated with id " + overrideFlags, e);
                }
            }
        }
        sb.replace(sb.length() - 1, sb.length(), ")");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
