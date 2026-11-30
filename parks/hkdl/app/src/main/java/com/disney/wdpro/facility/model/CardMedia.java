package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class CardMedia {
    public static final String GIF_NAME = "gifName";
    public static final String GIF_URL = "gifUrl";
    public static final String IMAGE_NAME = "imageName";
    public static final String IMAGE_URL = "imageUrl";
    public static final String LOTTIE_NAME = "lottieName";
    public static final String LOTTIE_URL = "lottieUrl";
    public static final String PEPTASIA_ICON = "peptasiaIcon";
    public static final String VIDEO_URL = "videoUrl";
    private final String accessibility;
    private final String type;
    private final String url;

    public CardMedia(String str, String str2, String str3) {
        this.url = str;
        this.accessibility = str2;
        this.type = str3;
    }

    public String getAccessibility() {
        return this.accessibility;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
