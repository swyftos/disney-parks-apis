package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.media.internal.MediaExtension;
import com.adobe.marketing.mobile.media.internal.MediaObject;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Media {
    public static final Class<? extends Extension> EXTENSION = MediaExtension.class;
    private static final String EXTENSION_VERSION = "3.0.0";

    public enum Event {
        AdBreakStart,
        AdBreakComplete,
        AdStart,
        AdComplete,
        AdSkip,
        ChapterStart,
        ChapterComplete,
        ChapterSkip,
        SeekStart,
        SeekComplete,
        BufferStart,
        BufferComplete,
        BitrateChange,
        StateStart,
        StateEnd
    }

    public enum MediaType {
        Video,
        Audio
    }

    private Media() {
    }

    @Deprecated
    public static void registerExtension() {
        MobileCore.registerExtension(MediaExtension.class, null);
    }

    public static MediaTracker createTracker() {
        return createTracker((Map<String, Object>) null);
    }

    public static MediaTracker createTracker(Map<String, Object> map) {
        return MediaTrackerEventGenerator.create(map, new AdobeCallback() { // from class: com.adobe.marketing.mobile.Media$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                MobileCore.dispatchEvent((Event) obj);
            }
        });
    }

    @Deprecated
    public static void createTracker(AdobeCallback<MediaTracker> adobeCallback) {
        adobeCallback.call(createTracker((Map<String, Object>) null));
    }

    @Deprecated
    public static void createTracker(Map<String, Object> map, AdobeCallback<MediaTracker> adobeCallback) {
        adobeCallback.call(createTracker(map));
    }

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }

    public static HashMap<String, Object> createMediaObject(String str, String str2, double d, String str3, MediaType mediaType) {
        return MediaObject.createMediaInfo(str2, str, str3, mediaType, d);
    }

    public static HashMap<String, Object> createAdBreakObject(String str, long j, double d) {
        return MediaObject.createAdBreakInfo(str, j, d);
    }

    public static HashMap<String, Object> createAdObject(String str, String str2, long j, double d) {
        return MediaObject.createAdInfo(str, str2, j, d);
    }

    public static HashMap<String, Object> createChapterObject(String str, long j, double d, double d2) {
        return MediaObject.createChapterInfo(str, j, d2, d);
    }

    public static HashMap<String, Object> createQoEObject(long j, double d, double d2, long j2) {
        return MediaObject.createQoEInfo(j, j2, d2, d);
    }

    public static HashMap<String, Object> createStateObject(String str) {
        return MediaObject.createStateInfo(str);
    }
}
