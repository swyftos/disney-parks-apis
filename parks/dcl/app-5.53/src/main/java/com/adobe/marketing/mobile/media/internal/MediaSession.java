package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaSession {
    private static final int HTTP_MULTIPLE_CHOICES = 300;
    private static final int HTTP_OK = 200;
    private static final int HTTP_TIMEOUT_SEC = 5;
    private static final String LOG_TAG = "MediaSession";
    private static final long MAX_ALLOWED_DURATION_BETWEEN_HITS_MS = 60000;
    private static final int RETRY_COUNT = 2;
    private final MediaSessionCreatedDispatcher dispatcher;
    private final MediaState mediaState;
    private final LinkedList<MediaHit> hits = new LinkedList<>();
    private final Object mutex = new Object();
    private String sessionID = null;
    private boolean isSessionActive = true;
    private boolean isSendingHit = false;
    private int sessionStartRetryCount = 0;
    private long lastRefTS = 0;

    MediaSession(MediaState mediaState, MediaSessionCreatedDispatcher mediaSessionCreatedDispatcher) {
        this.mediaState = mediaState;
        this.dispatcher = mediaSessionCreatedDispatcher;
    }

    void queueHit(MediaHit mediaHit) {
        synchronized (this.mutex) {
            try {
                if (!this.isSessionActive) {
                    Log.trace("Media", LOG_TAG, "queueHit - Cannot add hit %s to the queue as the session has ended.", mediaHit.getEventType());
                } else {
                    this.hits.add(mediaHit);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void process() {
        synchronized (this.mutex) {
            trySendHit();
        }
    }

    void end() {
        synchronized (this.mutex) {
            try {
                if (!this.isSessionActive) {
                    Log.trace("Media", LOG_TAG, "end - Session has already ended.", new Object[0]);
                } else {
                    this.isSessionActive = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void abort() {
        synchronized (this.mutex) {
            try {
                if (!this.isSessionActive) {
                    Log.trace("Media", LOG_TAG, "abort - Session is not active.", new Object[0]);
                } else {
                    this.isSessionActive = false;
                    this.hits.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean finishedProcessing() {
        boolean z;
        synchronized (this.mutex) {
            try {
                z = (this.isSessionActive || this.isSendingHit || !this.hits.isEmpty()) ? false : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    private void trySendHit() {
        String trackingUrlForEvents;
        if (this.hits.isEmpty() || this.isSendingHit || !MediaReportHelper.isReadyToSendHit(ServiceProvider.getInstance().getDeviceInfoService(), this.mediaState)) {
            return;
        }
        MediaHit first = this.hits.getFirst();
        final String eventType = first.getEventType();
        final boolean zEquals = eventType.equals("sessionStart");
        if (!zEquals && this.sessionID == null) {
            Log.trace("Media", LOG_TAG, "trySendHit - (%s) Dropping as session id is unavailable.", eventType);
            removeHit();
            return;
        }
        if (zEquals) {
            this.lastRefTS = first.getTimeStamp();
        }
        final String strExtractClientSessionId = MediaReportHelper.extractClientSessionId(first);
        long timeStamp = first.getTimeStamp();
        long j = timeStamp - this.lastRefTS;
        if (j >= MAX_ALLOWED_DURATION_BETWEEN_HITS_MS) {
            Log.warning("Media", LOG_TAG, "trySendHit - (%s) TS difference from previous hit is (%f) greater than 60 seconds.", eventType, Long.valueOf(j));
        }
        this.lastRefTS = timeStamp;
        if (zEquals) {
            trackingUrlForEvents = MediaReportHelper.getTrackingURL(this.mediaState.getMediaCollectionServer());
        } else {
            trackingUrlForEvents = MediaReportHelper.getTrackingUrlForEvents(this.mediaState.getMediaCollectionServer(), this.sessionID);
        }
        String str = trackingUrlForEvents;
        String strGenerateHitReport = MediaReportHelper.generateHitReport(this.mediaState, first);
        Log.debug("Media", LOG_TAG, "trySendHit - (%s) Generated url %s", eventType, str);
        this.isSendingHit = true;
        HashMap map = new HashMap();
        map.put("Content-Type", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION);
        String assuranceIntegrationId = this.mediaState.getAssuranceIntegrationId();
        if (assuranceIntegrationId != null) {
            map.put("X-Adobe-AEP-Validation-Token", assuranceIntegrationId);
        }
        ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(str, HttpMethod.POST, strGenerateHitReport.getBytes(), map, 5, 5), new NetworkCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaSession$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                MediaSession.$r8$lambda$cy6MHQT3LUMuDpbUG0EGfIm8BQw(this.f$0, eventType, zEquals, strExtractClientSessionId, httpConnecting);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:25:0x007c, B:27:0x0082, B:37:0x0097, B:39:0x009b, B:40:0x009e, B:31:0x0089, B:35:0x0092), top: B:44:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:25:0x007c, B:27:0x0082, B:37:0x0097, B:39:0x009b, B:40:0x009e, B:31:0x0089, B:35:0x0092), top: B:44:0x007c }] */
    public static /* synthetic */ void $r8$lambda$cy6MHQT3LUMuDpbUG0EGfIm8BQw(MediaSession mediaSession, String str, boolean z, String str2, HttpConnecting httpConnecting) {
        String strExtractSessionID;
        int i;
        boolean z2;
        mediaSession.getClass();
        if (httpConnecting == null) {
            Log.debug("Media", LOG_TAG, "trySendHit - (%s) Http request error, connection was null", str);
        } else {
            int responseCode = httpConnecting.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                Log.debug("Media", LOG_TAG, "trySendHit - (%s) Http failed with response code %d ", str, Integer.valueOf(responseCode));
            } else {
                if (z) {
                    String responsePropertyValue = httpConnecting.getResponsePropertyValue("Location");
                    if (responsePropertyValue == null) {
                        Log.trace("Media", LOG_TAG, "trySendHit - (%s) Media collection endpoint returned null location header", str);
                    } else {
                        strExtractSessionID = MediaReportHelper.extractSessionID(responsePropertyValue);
                        Log.trace("Media", LOG_TAG, "trySendHit - (%s) Media collection endpoint created internal session : %s", str, strExtractSessionID);
                        mediaSession.dispatcher.dispatchSessionCreatedEvent(str2, strExtractSessionID);
                    }
                }
                if (httpConnecting != null) {
                    httpConnecting.close();
                }
                Log.debug("Media", LOG_TAG, "trySendHit - (%s) Finished http connection", str);
                synchronized (mediaSession.mutex) {
                    if (!z && strExtractSessionID != null) {
                        try {
                            if (strExtractSessionID.length() > 0) {
                                mediaSession.sessionID = strExtractSessionID;
                            } else if (z) {
                                i = mediaSession.sessionStartRetryCount;
                                if (i < 2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                mediaSession.sessionStartRetryCount = i + 1;
                            }
                            z2 = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else if (z) {
                        i = mediaSession.sessionStartRetryCount;
                        if (i < 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mediaSession.sessionStartRetryCount = i + 1;
                    } else {
                        z2 = false;
                    }
                    mediaSession.isSendingHit = false;
                    if (!z2) {
                        mediaSession.removeHit();
                    }
                }
            }
        }
        strExtractSessionID = null;
        if (httpConnecting != null) {
            httpConnecting.close();
        }
        Log.debug("Media", LOG_TAG, "trySendHit - (%s) Finished http connection", str);
        synchronized (mediaSession.mutex) {
            if (!z) {
                if (z) {
                    i = mediaSession.sessionStartRetryCount;
                    if (i < 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mediaSession.sessionStartRetryCount = i + 1;
                } else {
                    z2 = false;
                }
            } else if (z) {
                i = mediaSession.sessionStartRetryCount;
                if (i < 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mediaSession.sessionStartRetryCount = i + 1;
            } else {
                z2 = false;
            }
            mediaSession.isSendingHit = false;
            if (!z2) {
                mediaSession.removeHit();
            }
        }
    }

    private void removeHit() {
        if (this.hits.isEmpty()) {
            return;
        }
        this.hits.removeFirst();
    }

    int getQueueSize() {
        return this.hits.size();
    }

    String getSessionId() {
        return this.sessionID;
    }
}
