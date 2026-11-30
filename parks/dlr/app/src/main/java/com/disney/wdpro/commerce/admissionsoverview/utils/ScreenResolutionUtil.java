package com.disney.wdpro.commerce.admissionsoverview.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/utils/ScreenResolutionUtil;", "", "<init>", "()V", "XXXHDPI", "", "XXHDPI", "XHDPI", "HDPI", "MDPI", "getScreenResolution", "context", "Landroid/content/Context;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenResolutionUtil {

    @NotNull
    public static final String HDPI = "hdpi";

    @NotNull
    public static final ScreenResolutionUtil INSTANCE = new ScreenResolutionUtil();

    @NotNull
    public static final String MDPI = "mdpi";

    @NotNull
    public static final String XHDPI = "xhdpi";

    @NotNull
    public static final String XXHDPI = "xxhdpi";

    @NotNull
    public static final String XXXHDPI = "xxxhdpi";

    private ScreenResolutionUtil() {
    }

    @NotNull
    public final String getScreenResolution(@Nullable Context context) {
        Intrinsics.checkNotNull(context);
        int i = context.getResources().getDisplayMetrics().densityDpi;
        if (i == 160) {
            return MDPI;
        }
        if (i == 240) {
            return HDPI;
        }
        if (i != 480) {
            return i != 640 ? XHDPI : XXXHDPI;
        }
        return XXHDPI;
    }
}
