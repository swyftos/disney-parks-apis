package com.looksery.sdk;

import com.snap.camerakit.R;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class FontResourceMapper {
    private static final String AVENIR_BOLD = "AvenirNext-Bold.ttf";
    private static final String AVENIR_DEMI_BOLD = "AvenirNext-DemiBold.ttf";
    private static final String AVENIR_DEMI_BOLD_ITALIC = "AvenirNext-DemiBoldItalic.ttf";
    private static final String AVENIR_MEDIUM = "AvenirNext-Medium.ttf";
    private static final String AVENIR_REGULAR = "AvenirNext-Regular.ttf";

    private FontResourceMapper() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String getResourceUri(String str) {
        try {
            switch (str) {
                case "AvenirNext-Bold.ttf":
                    return LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_bold;
                case "AvenirNext-Regular.ttf":
                    return LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_regular;
                case "AvenirNext-Medium.ttf":
                    return LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_medium;
                case "AvenirNext-DemiBoldItalic.ttf":
                    return LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_demi_bold_italic;
                case "AvenirNext-DemiBold.ttf":
                    return LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_demi_bold;
                default:
                    if (str.equals(AVENIR_BOLD)) {
                        return LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_bold;
                    }
                    return null;
            }
        } catch (Throwable unused) {
        }
    }
}
