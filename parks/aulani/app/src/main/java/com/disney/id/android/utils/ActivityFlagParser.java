package com.disney.id.android.utils;

import android.content.Intent;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.logging.Logger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.lang.reflect.Field;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ActivityFlagParser.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/utils/ActivityFlagParser;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "getActivityFlags", "overrideFlags", "", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ActivityFlagParser {
    private final String TAG = "OneID";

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

    public final void setLogger$OneID_release(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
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
