package com.disney.wdpro.facility.dto;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ThemeableHeaderMediaDTO {
    public static final String GIF_NAME = "gifName";
    public static final String GIF_URL = "gifUrl";
    public static final String IMAGE_NAME = "imageName";
    public static final String IMAGE_URL = "imageUrl";
    public static final String LOTTIE_NAME = "lottieName";
    public static final String LOTTIE_URL = "lottieUrl";
    public static final String PEPTASIA_ICON = "peptasiaIcon";
    private String accessibility;
    private String src;
    private String type;
    private String url;

    @Nullable
    public String getUrl() {
        return this.url;
    }

    @Nullable
    public String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    @Nullable
    public String getSrc() {
        return this.src;
    }
}
