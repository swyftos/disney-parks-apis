package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.VisitorID;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.URLBuilder;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Instrumented
class MediaReportHelper {
    static final String LOG_TAG = "MediaReportHelper";

    MediaReportHelper() {
    }

    static boolean isReadyToSendHit(DeviceInforming deviceInforming, MediaState mediaState) {
        if (mediaState.getPrivacyStatus() != MobilePrivacyStatus.OPT_IN) {
            Log.trace("Media", LOG_TAG, "isReadyToSendHit - Exiting as privacy status is not optin.", new Object[0]);
            return false;
        }
        if (!hasNetworkConnection(deviceInforming)) {
            Log.trace("Media", LOG_TAG, "isReadyToSendHit - Exiting as we have no network connection..", new Object[0]);
            return false;
        }
        ReturnTuple returnTupleHasTrackingParams = hasTrackingParams(mediaState);
        if (returnTupleHasTrackingParams.isSuccess()) {
            return true;
        }
        Log.trace("Media", LOG_TAG, "isReadyToSendHit - Exiting as we have not yet received required tracking configuration - missing config for \"%s\" .", returnTupleHasTrackingParams.getError());
        return false;
    }

    static Map<String, Object> mediaHitToEventData(MediaState mediaState, MediaHit mediaHit) {
        HashMap map = new HashMap();
        String eventType = mediaHit.getEventType();
        map.put(MediaCollectionConstants.Report.EVENT_TYPE.key, eventType);
        Map<String, String> customMetadata = mediaHit.getCustomMetadata();
        if (customMetadata.size() > 0) {
            map.put(MediaCollectionConstants.Report.CUSTOM_METADATA.key, customMetadata);
        }
        Map<String, Object> qoEData = mediaHit.getQoEData();
        if (qoEData.size() > 0) {
            map.put(MediaCollectionConstants.Report.QoE.key, qoEData);
        }
        HashMap map2 = new HashMap();
        map2.put(MediaCollectionConstants.PlayerTime.TS.key, Long.valueOf(mediaHit.getTimeStamp()));
        map2.put(MediaCollectionConstants.PlayerTime.PLAYHEAD.key, Double.valueOf(mediaHit.getPlayhead()));
        map.put(MediaCollectionConstants.Report.PLAYER_TIME.key, map2);
        Map<String, Object> params = mediaHit.getParams();
        if (eventType.equals("sessionStart")) {
            params.put(MediaCollectionConstants.Session.ANALYTICS_TRACKING_SERVER.key, mediaState.getAnalyticsTrackingServer());
            params.put(MediaCollectionConstants.Session.ANALYTICS_SSL.key, Boolean.valueOf(mediaState.isSsl()));
            if (mediaState.getAnalyticsRsid() != null) {
                params.put(MediaCollectionConstants.Session.ANALYTICS_RSID.key, mediaState.getAnalyticsRsid());
            }
            if (mediaState.getVid() != null) {
                params.put(MediaCollectionConstants.Session.ANALYTICS_VISITOR_ID.key, mediaState.getVid());
            }
            if (mediaState.getAid() != null) {
                params.put(MediaCollectionConstants.Session.ANALYTICS_AID.key, mediaState.getAid());
            }
            if (mediaState.getMcOrgId() != null) {
                params.put(MediaCollectionConstants.Session.VISITOR_MCORG_ID.key, mediaState.getMcOrgId());
            }
            if (mediaState.getMcid() != null) {
                params.put(MediaCollectionConstants.Session.VISITOR_MCUSER_ID.key, mediaState.getMcid());
            }
            Integer locHint = mediaState.getLocHint();
            if (locHint != null) {
                params.put(MediaCollectionConstants.Session.VISITOR_AAM_LOC_HINT.key, locHint);
            }
            List<VisitorID> visitorCustomerIDs = mediaState.getVisitorCustomerIDs();
            if (visitorCustomerIDs != null && visitorCustomerIDs.size() > 0) {
                params.put(MediaCollectionConstants.Session.VISITOR_CUSTOMER_IDS.key, serializeCustomerIDs(visitorCustomerIDs));
            }
            ParamTypeMapping paramTypeMapping = MediaCollectionConstants.Session.MEDIA_CHANNEL;
            if (!params.containsKey(paramTypeMapping.key)) {
                params.put(paramTypeMapping.key, mediaState.getMediaChannel());
            }
            params.put(MediaCollectionConstants.Session.MEDIA_PLAYER_NAME.key, mediaState.getMediaPlayerName());
            String mediaAppVersion = mediaState.getMediaAppVersion();
            if (mediaAppVersion != null && mediaAppVersion.length() > 0) {
                params.put(MediaCollectionConstants.Session.SDK_VERSION.key, mediaAppVersion);
            }
            params.put(MediaCollectionConstants.Session.MEDIA_VERSION.key, MediaCollectionConstants.MEDIA_LIBRARY_VERSION);
            params.remove("sessionid");
        } else if (eventType.equals("adStart")) {
            params.put(MediaCollectionConstants.Ad.PLAYER_NAME.key, mediaState.getMediaPlayerName());
        }
        if (params.size() > 0) {
            map.put(MediaCollectionConstants.Report.PARAMS.key, params);
        }
        return map;
    }

    static String generateHitReport(MediaState mediaState, MediaHit mediaHit) {
        if (mediaHit == null) {
            Log.debug("Media", LOG_TAG, "generateHitReport - hit null or empty", new Object[0]);
            return "";
        }
        if (mediaState == null) {
            Log.debug("Media", LOG_TAG, "generateHitReport - MediaState not available", new Object[0]);
            return "";
        }
        return JSONObjectInstrumentation.toString(new JSONObject((Map<?, ?>) mediaHitToEventData(mediaState, mediaHit)));
    }

    static String generateDownloadReport(MediaState mediaState, List<MediaHit> list) {
        if (list == null || list.isEmpty()) {
            Log.error("Media", LOG_TAG, "generateDownloadReport - hits list null or empty", new Object[0]);
            return "";
        }
        if (mediaState == null) {
            Log.error("Media", LOG_TAG, "generateDownloadReport - MediaState not available", new Object[0]);
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        double playhead = FolioConstants.AMOUNT_ZERO;
        long timeStamp = 0;
        boolean zEquals = false;
        boolean z = false;
        for (MediaHit mediaHit : list) {
            if (mediaHit != null) {
                if (!zEquals) {
                    zEquals = "sessionStart".equals(mediaHit.getEventType());
                }
                if (!zEquals) {
                    Log.trace("Media", LOG_TAG, "generateDownloadReport - Dropping event %s as we have not yet gotten session_start.", mediaHit.getEventType());
                } else {
                    if (!z) {
                        z = "sessionComplete".equals(mediaHit.getEventType()) || "sessionEnd".equals(mediaHit.getEventType());
                    }
                    jSONArray.put(new JSONObject((Map<?, ?>) mediaHitToEventData(mediaState, mediaHit)));
                    playhead = mediaHit.getPlayhead();
                    timeStamp = mediaHit.getTimeStamp();
                    if (z) {
                        Log.trace("Media", LOG_TAG, "generateDownloadReport - Dropping all remaining events as we have completed the session.", new Object[0]);
                        break;
                    }
                }
            }
        }
        double d = playhead;
        long j = timeStamp;
        if (!zEquals) {
            return "";
        }
        if (zEquals && !z) {
            jSONArray.put(new JSONObject((Map<?, ?>) mediaHitToEventData(mediaState, new MediaHit("sessionEnd", new HashMap(), new HashMap(), new HashMap(), d, j))));
        }
        return JSONArrayInstrumentation.toString(jSONArray);
    }

    static boolean hasNetworkConnection(DeviceInforming deviceInforming) {
        return deviceInforming.getNetworkConnectionStatus() == DeviceInforming.ConnectionStatus.CONNECTED;
    }

    static ReturnTuple hasTrackingParams(MediaState mediaState) {
        String mediaCollectionServer = mediaState.getMediaCollectionServer();
        if (mediaCollectionServer == null || mediaCollectionServer.length() == 0) {
            return new ReturnTuple(false, "media.collectionServer");
        }
        String analyticsTrackingServer = mediaState.getAnalyticsTrackingServer();
        if (analyticsTrackingServer == null || analyticsTrackingServer.length() == 0) {
            return new ReturnTuple(false, AnalyticsConstants.EventDataKeys.Configuration.ANALYTICS_CONFIG_SERVER);
        }
        String analyticsRsid = mediaState.getAnalyticsRsid();
        if (analyticsRsid == null || analyticsRsid.length() == 0) {
            return new ReturnTuple(false, AnalyticsConstants.EventDataKeys.Configuration.ANALYTICS_CONFIG_REPORT_SUITES);
        }
        String mcOrgId = mediaState.getMcOrgId();
        if (mcOrgId == null || mcOrgId.length() == 0) {
            return new ReturnTuple(false, "experienceCloud.org");
        }
        String mcid = mediaState.getMcid();
        if (mcid == null || mcid.length() == 0) {
            return new ReturnTuple(false, "mid");
        }
        return new ReturnTuple(true, null);
    }

    static String extractSessionID(String str) {
        Matcher matcher = Pattern.compile("^/api/(.*)/sessions/(.*)").matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(2);
            Log.trace("Media", LOG_TAG, "extractSessionID - Extracted session ID :%s successfully.", strGroup);
            return strGroup;
        }
        Log.trace("Media", LOG_TAG, "extractSessionID - Failed to extract session ID from response: %s", str);
        return null;
    }

    static String getTrackingURL(String str) {
        URLBuilder uRLBuilder = new URLBuilder();
        uRLBuilder.enableSSL(true).setServer(str).addPath(AssuranceConstants.BlobKeys.UPLOAD_PATH_API).addPath("v1").addPath("sessions");
        return uRLBuilder.build();
    }

    static String getTrackingUrlForEvents(String str, String str2) {
        URLBuilder uRLBuilder = new URLBuilder();
        uRLBuilder.enableSSL(true).setServer(str).addPath(AssuranceConstants.BlobKeys.UPLOAD_PATH_API).addPath("v1").addPath("sessions").addPath(str2).addPath("events");
        return uRLBuilder.build();
    }

    static Map<String, Object> serializeCustomerIDs(List<VisitorID> list) {
        HashMap map = new HashMap();
        for (VisitorID visitorID : list) {
            HashMap map2 = new HashMap();
            map2.put(MediaCollectionConstants.Session.VISITOR_CUSTOMER_KEY_ID.key, visitorID.getId());
            map2.put(MediaCollectionConstants.Session.VISITOR_CUSTOMER_KEY_AUTHSTATE.key, Integer.valueOf(visitorID.getAuthenticationState().getValue()));
            map.put(visitorID.getIdType(), map2);
        }
        return map;
    }

    static String extractClientSessionId(MediaHit mediaHit) {
        if ("sessionStart".equals(mediaHit.getEventType())) {
            return DataReader.optString(mediaHit.getParams(), "sessionid", "");
        }
        return null;
    }
}
