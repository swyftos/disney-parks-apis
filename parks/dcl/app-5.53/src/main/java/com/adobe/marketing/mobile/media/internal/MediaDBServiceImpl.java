package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.adobe.marketing.mobile.util.SQLiteUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class MediaDBServiceImpl implements MediaDBService {
    private static final String DEPRECATED_2X_DB_FILE_NAME = "ADBMobileMedia.sqlite";
    private static final String KEY_EVENT_TYPE = "eventtype";
    private static final String KEY_METADATA = "metadata";
    private static final String KEY_PARAMS = "params";
    private static final String KEY_PLAYHEAD = "playhead";
    private static final String KEY_QOE_DATA = "qoedata";
    private static final String KEY_TIMESTAMP = "timestamp";
    private static final String LOG_TAG = "MediaDBService";
    private static final String MEDIA_DB_FILE_NAME = "com.adobe.module.media";
    private MediaDatabase database;

    MediaDBServiceImpl() {
        try {
            if (SQLiteUtils.deleteDBFromCacheDir(DEPRECATED_2X_DB_FILE_NAME)) {
                Log.debug("Media", LOG_TAG, "Media 2.x database file (%s) deleted.", DEPRECATED_2X_DB_FILE_NAME);
            }
            this.database = new MediaDatabase(MEDIA_DB_FILE_NAME);
        } catch (Exception e) {
            Log.trace("Media", LOG_TAG, "Error opening media database (%s)", e.getLocalizedMessage());
            this.database = null;
        }
    }

    private String serializeHit(MediaHit mediaHit) {
        if (mediaHit == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(KEY_EVENT_TYPE, mediaHit.getEventType());
        map.put(KEY_PARAMS, mediaHit.getParams());
        map.put("metadata", mediaHit.getCustomMetadata());
        map.put(KEY_QOE_DATA, mediaHit.getQoEData());
        map.put(KEY_PLAYHEAD, Double.valueOf(mediaHit.getPlayhead()));
        map.put("timestamp", Long.valueOf(mediaHit.getTimeStamp()));
        return JSONObjectInstrumentation.toString(new JSONObject(map));
    }

    private MediaHit deserializeHit(String str) {
        try {
            Map map = JSONUtils.toMap(new JSONObject(str));
            String strOptString = DataReader.optString(map, KEY_EVENT_TYPE, (String) null);
            if (strOptString == null) {
                return null;
            }
            return new MediaHit(strOptString, DataReader.optTypedMap(Object.class, map, KEY_PARAMS, (Map) null), DataReader.optStringMap(map, "metadata", (Map) null), DataReader.optTypedMap(Object.class, map, KEY_QOE_DATA, (Map) null), DataReader.optDouble(map, KEY_PLAYHEAD, 0.0d), DataReader.optLong(map, "timestamp", 0L));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaDBService
    public Set<String> getSessionIDs() {
        MediaDatabase mediaDatabase = this.database;
        if (mediaDatabase == null) {
            return new HashSet();
        }
        return mediaDatabase.getSessionIDs();
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaDBService
    public List<MediaHit> getHits(String str) {
        List<String> hits;
        ArrayList arrayList = new ArrayList();
        MediaDatabase mediaDatabase = this.database;
        if (mediaDatabase != null && (hits = mediaDatabase.getHits(str)) != null && hits.size() != 0) {
            Iterator<String> it = hits.iterator();
            while (it.hasNext()) {
                MediaHit mediaHitDeserializeHit = deserializeHit(it.next());
                if (mediaHitDeserializeHit != null) {
                    arrayList.add(mediaHitDeserializeHit);
                }
            }
        }
        return arrayList;
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaDBService
    public boolean persistHit(String str, MediaHit mediaHit) {
        String strSerializeHit;
        if (this.database == null || (strSerializeHit = serializeHit(mediaHit)) == null) {
            return false;
        }
        return this.database.persistHit(str, strSerializeHit);
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaDBService
    public boolean deleteHits(String str) {
        MediaDatabase mediaDatabase = this.database;
        if (mediaDatabase == null) {
            return false;
        }
        return mediaDatabase.deleteHits(str);
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaDBService
    public void deleteAllHits() {
        MediaDatabase mediaDatabase = this.database;
        if (mediaDatabase != null) {
            mediaDatabase.deleteAllHits();
        }
    }
}
