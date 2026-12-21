package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MediaConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaCollectionHelper {
    static final Map<String, ParamTypeMapping> standardAdMetadataMapping;
    static final Map<String, ParamTypeMapping> standardMediaMetadataMapping;

    MediaCollectionHelper() {
    }

    static {
        HashMap map = new HashMap();
        standardMediaMetadataMapping = map;
        HashMap map2 = new HashMap();
        standardAdMetadataMapping = map2;
        map.put(MediaConstants.VideoMetadataKeys.SHOW, MediaCollectionConstants.StandardMediaMetadata.SHOW);
        map.put(MediaConstants.VideoMetadataKeys.SEASON, MediaCollectionConstants.StandardMediaMetadata.SEASON);
        map.put(MediaConstants.VideoMetadataKeys.EPISODE, MediaCollectionConstants.StandardMediaMetadata.EPISODE);
        map.put(MediaConstants.VideoMetadataKeys.ASSET_ID, MediaCollectionConstants.StandardMediaMetadata.ASSET_ID);
        map.put(MediaConstants.VideoMetadataKeys.GENRE, MediaCollectionConstants.StandardMediaMetadata.GENRE);
        map.put(MediaConstants.VideoMetadataKeys.FIRST_AIR_DATE, MediaCollectionConstants.StandardMediaMetadata.FIRST_AIR_DATE);
        map.put(MediaConstants.VideoMetadataKeys.FIRST_DIGITAL_DATE, MediaCollectionConstants.StandardMediaMetadata.FIRST_DIGITAL_DATE);
        map.put(MediaConstants.VideoMetadataKeys.RATING, MediaCollectionConstants.StandardMediaMetadata.RATING);
        map.put(MediaConstants.VideoMetadataKeys.ORIGINATOR, MediaCollectionConstants.StandardMediaMetadata.ORIGINATOR);
        map.put(MediaConstants.VideoMetadataKeys.NETWORK, MediaCollectionConstants.StandardMediaMetadata.NETWORK);
        map.put(MediaConstants.VideoMetadataKeys.SHOW_TYPE, MediaCollectionConstants.StandardMediaMetadata.SHOW_TYPE);
        map.put(MediaConstants.VideoMetadataKeys.AD_LOAD, MediaCollectionConstants.StandardMediaMetadata.AD_LOAD);
        map.put(MediaConstants.VideoMetadataKeys.MVPD, MediaCollectionConstants.StandardMediaMetadata.MVPD);
        map.put(MediaConstants.VideoMetadataKeys.AUTHORIZED, MediaCollectionConstants.StandardMediaMetadata.AUTH);
        map.put(MediaConstants.VideoMetadataKeys.DAY_PART, MediaCollectionConstants.StandardMediaMetadata.DAY_PART);
        map.put(MediaConstants.VideoMetadataKeys.FEED, MediaCollectionConstants.StandardMediaMetadata.FEED);
        map.put(MediaConstants.VideoMetadataKeys.STREAM_FORMAT, MediaCollectionConstants.StandardMediaMetadata.STREAM_FORMAT);
        map.put(MediaConstants.AudioMetadataKeys.ARTIST, MediaCollectionConstants.StandardMediaMetadata.ARTIST);
        map.put(MediaConstants.AudioMetadataKeys.ALBUM, MediaCollectionConstants.StandardMediaMetadata.ALBUM);
        map.put(MediaConstants.AudioMetadataKeys.LABEL, MediaCollectionConstants.StandardMediaMetadata.LABEL);
        map.put(MediaConstants.AudioMetadataKeys.AUTHOR, MediaCollectionConstants.StandardMediaMetadata.AUTHOR);
        map.put(MediaConstants.AudioMetadataKeys.STATION, MediaCollectionConstants.StandardMediaMetadata.STATION);
        map.put(MediaConstants.AudioMetadataKeys.PUBLISHER, MediaCollectionConstants.StandardMediaMetadata.PUBLISHER);
        map2.put(MediaConstants.AdMetadataKeys.ADVERTISER, MediaCollectionConstants.StandardAdMetadata.ADVERTISER);
        map2.put(MediaConstants.AdMetadataKeys.CAMPAIGN_ID, MediaCollectionConstants.StandardAdMetadata.CAMPAIGN_ID);
        map2.put(MediaConstants.AdMetadataKeys.CREATIVE_ID, MediaCollectionConstants.StandardAdMetadata.CREATIVE_ID);
        map2.put(MediaConstants.AdMetadataKeys.PLACEMENT_ID, MediaCollectionConstants.StandardAdMetadata.PLACEMENT_ID);
        map2.put(MediaConstants.AdMetadataKeys.SITE_ID, MediaCollectionConstants.StandardAdMetadata.SITE_ID);
        map2.put(MediaConstants.AdMetadataKeys.CREATIVE_URL, MediaCollectionConstants.StandardAdMetadata.CREATIVE_URL);
    }

    static boolean isStandardMetadata(Map<String, ParamTypeMapping> map, String str) {
        return map.containsKey(str);
    }

    static String getMediaCollectionKey(Map<String, ParamTypeMapping> map, String str) {
        return map.containsKey(str) ? map.get(str).key : str;
    }

    static Map<String, Object> extractMediaParams(MediaContext mediaContext) {
        HashMap map = new HashMap();
        MediaInfo mediaInfo = mediaContext.getMediaInfo();
        if (mediaInfo != null) {
            map.put(MediaCollectionConstants.Media.ID.key, mediaInfo.getId());
            map.put(MediaCollectionConstants.Media.NAME.key, mediaInfo.getName());
            map.put(MediaCollectionConstants.Media.LENGTH.key, Double.valueOf(mediaInfo.getLength()));
            map.put(MediaCollectionConstants.Media.CONTENT_TYPE.key, mediaInfo.getStreamType());
            map.put(MediaCollectionConstants.Media.STREAM_TYPE.key, mediaInfo.getMediaTypeString());
            map.put(MediaCollectionConstants.Media.RESUME.key, Boolean.valueOf(mediaInfo.isResumed()));
        }
        for (Map.Entry<String, String> entry : mediaContext.getMediaMetadata().entrySet()) {
            Map<String, ParamTypeMapping> map2 = standardMediaMetadataMapping;
            if (isStandardMetadata(map2, entry.getKey())) {
                map.put(getMediaCollectionKey(map2, entry.getKey()), entry.getValue());
            }
        }
        return map;
    }

    static Map<String, String> extractMediaMetadata(MediaContext mediaContext) {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : mediaContext.getMediaMetadata().entrySet()) {
            if (!isStandardMetadata(standardMediaMetadataMapping, entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    static Map<String, Object> extractAdBreakParams(MediaContext mediaContext) {
        HashMap map = new HashMap();
        AdBreakInfo adBreakInfo = mediaContext.getAdBreakInfo();
        if (adBreakInfo != null) {
            map.put(MediaCollectionConstants.AdBreak.POD_FRIENDLY_NAME.key, adBreakInfo.getName());
            map.put(MediaCollectionConstants.AdBreak.POD_INDEX.key, Long.valueOf(adBreakInfo.getPosition()));
            map.put(MediaCollectionConstants.AdBreak.POD_SECOND.key, Double.valueOf(adBreakInfo.getStartTime()));
        }
        return map;
    }

    static Map<String, Object> extractAdParams(MediaContext mediaContext) {
        HashMap map = new HashMap();
        AdInfo adInfo = mediaContext.getAdInfo();
        if (adInfo != null) {
            map.put(MediaCollectionConstants.Ad.NAME.key, adInfo.getName());
            map.put(MediaCollectionConstants.Ad.ID.key, adInfo.getId());
            map.put(MediaCollectionConstants.Ad.LENGTH.key, Double.valueOf(adInfo.getLength()));
            map.put(MediaCollectionConstants.Ad.POD_POSITION.key, Long.valueOf(adInfo.getPosition()));
        }
        for (Map.Entry<String, String> entry : mediaContext.getAdMetadata().entrySet()) {
            Map<String, ParamTypeMapping> map2 = standardAdMetadataMapping;
            if (isStandardMetadata(map2, entry.getKey())) {
                map.put(getMediaCollectionKey(map2, entry.getKey()), entry.getValue());
            }
        }
        return map;
    }

    static Map<String, String> extractAdMetadata(MediaContext mediaContext) {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : mediaContext.getAdMetadata().entrySet()) {
            if (!isStandardMetadata(standardAdMetadataMapping, entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    static Map<String, Object> extractChapterParams(MediaContext mediaContext) {
        HashMap map = new HashMap();
        ChapterInfo chapterInfo = mediaContext.getChapterInfo();
        if (chapterInfo != null) {
            map.put(MediaCollectionConstants.Chapter.FRIENDLY_NAME.key, chapterInfo.getName());
            map.put(MediaCollectionConstants.Chapter.LENGTH.key, Double.valueOf(chapterInfo.getLength()));
            map.put(MediaCollectionConstants.Chapter.OFFSET.key, Double.valueOf(chapterInfo.getStartTime()));
            map.put(MediaCollectionConstants.Chapter.INDEX.key, Long.valueOf(chapterInfo.getPosition()));
        }
        return map;
    }

    static Map<String, String> extractChapterMetadata(MediaContext mediaContext) {
        HashMap map = new HashMap();
        Map<String, String> chapterMetadata = mediaContext.getChapterMetadata();
        if (chapterMetadata != null) {
            map.putAll(chapterMetadata);
        }
        return map;
    }

    static Map<String, Object> extractQoEData(MediaContext mediaContext) {
        HashMap map = new HashMap();
        QoEInfo qoEInfo = mediaContext.getQoEInfo();
        if (qoEInfo != null) {
            map.put(MediaCollectionConstants.QoE.BITRATE.key, Long.valueOf((long) qoEInfo.getBitrate()));
            map.put(MediaCollectionConstants.QoE.DROPPED_FRAMES.key, Long.valueOf((long) qoEInfo.getDroppedFrames()));
            map.put(MediaCollectionConstants.QoE.FPS.key, Long.valueOf((long) qoEInfo.getFPS()));
            map.put(MediaCollectionConstants.QoE.STARTUP_TIME.key, Long.valueOf((long) qoEInfo.getStartupTime()));
        }
        return map;
    }
}
