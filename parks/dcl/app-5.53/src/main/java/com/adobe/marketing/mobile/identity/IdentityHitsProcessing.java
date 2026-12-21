package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.HitProcessing;
import com.adobe.marketing.mobile.services.HitProcessingResult;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StreamUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class IdentityHitsProcessing implements HitProcessing {
    private static final String LOG_SOURCE = "IdentityHitsProcessing";
    private final int RETRY_INTERVAL = 30;
    private final IdentityExtension identityExtension;

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public int retryInterval(DataEntity dataEntity) {
        return 30;
    }

    IdentityHitsProcessing(IdentityExtension identityExtension) {
        this.identityExtension = identityExtension;
    }

    public void processHit(DataEntity dataEntity, int i, final HitProcessingResult hitProcessingResult) {
        final IdentityHit identityHitFromDataEntity = IdentityHit.fromDataEntity(dataEntity);
        if (identityHitFromDataEntity == null) {
            hitProcessingResult.complete(true);
            return;
        }
        if (identityHitFromDataEntity.getUrl() == null || identityHitFromDataEntity.getEvent() == null) {
            Log.debug("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : Unable to process IdentityExtension hit because it does not contain a url or the trigger event.", new Object[0]);
            hitProcessingResult.complete(true);
        } else {
            Log.debug("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : Sending request: (%s).", identityHitFromDataEntity.getUrl());
            ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(identityHitFromDataEntity.getUrl(), HttpMethod.GET, null, NetworkConnectionUtil.getHeaders(true), i, i), new NetworkCallback() { // from class: com.adobe.marketing.mobile.identity.IdentityHitsProcessing$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    IdentityHitsProcessing.$r8$lambda$wrvyQFZB4fUFdzKFFTq7GNWRGBI(this.f$0, hitProcessingResult, identityHitFromDataEntity, httpConnecting);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$wrvyQFZB4fUFdzKFFTq7GNWRGBI(IdentityHitsProcessing identityHitsProcessing, HitProcessingResult hitProcessingResult, IdentityHit identityHit, HttpConnecting httpConnecting) {
        identityHitsProcessing.getClass();
        if (httpConnecting == null) {
            Log.debug("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : network connection is null. Will retry later.", new Object[0]);
            hitProcessingResult.complete(false);
            return;
        }
        if (httpConnecting.getResponseCode() == 200) {
            try {
                IdentityResponseObject identityResponseObjectCreateIdentityObjectFromResponseJsonObject = identityHitsProcessing.createIdentityObjectFromResponseJsonObject(new JSONObject(StreamUtils.readAsString(httpConnecting.getInputStream())));
                Log.trace("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : ECID Service response data was parsed successfully.", new Object[0]);
                identityHitsProcessing.identityExtension.networkResponseLoaded(identityResponseObjectCreateIdentityObjectFromResponseJsonObject, identityHit.getEvent());
                hitProcessingResult.complete(true);
            } catch (JSONException e) {
                Log.debug("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : An unknown exception occurred while trying to process the response from the ECID Service: (%s).", e);
                hitProcessingResult.complete(false);
            }
        } else if (!NetworkConnectionUtil.recoverableNetworkErrorCodes.contains(Integer.valueOf(httpConnecting.getResponseCode()))) {
            Log.debug("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : Discarding ECID Service request because of an un-recoverable network error with response code %d occurred while processing it.", Integer.valueOf(httpConnecting.getResponseCode()));
            identityHitsProcessing.identityExtension.networkResponseLoaded(null, identityHit.getEvent());
            hitProcessingResult.complete(true);
        } else {
            Log.debug("Identity", LOG_SOURCE, "IdentityHitsDatabase.process : A recoverable network error occurred with response code %d while processing ECID Service requests.  Will retry in 30 seconds.", Integer.valueOf(httpConnecting.getResponseCode()));
            hitProcessingResult.complete(false);
        }
        httpConnecting.close();
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public void processHit(DataEntity dataEntity, HitProcessingResult hitProcessingResult) {
        processHit(dataEntity, 2, hitProcessingResult);
    }

    IdentityResponseObject createIdentityObjectFromResponseJsonObject(JSONObject jSONObject) {
        if (jSONObject == null) {
            Log.debug("Identity", LOG_SOURCE, "createIdentityObjectFromResponseJsonObject: Unable to parse identity network response because the JSON object created was null.", new Object[0]);
            return null;
        }
        IdentityResponseObject identityResponseObject = new IdentityResponseObject();
        identityResponseObject.blob = jSONObject.optString("d_blob", null);
        identityResponseObject.error = jSONObject.optString("error_msg", null);
        identityResponseObject.mid = jSONObject.optString("d_mid", null);
        int iOptInt = jSONObject.optInt("dcs_region", -1);
        identityResponseObject.hint = iOptInt != -1 ? Integer.toString(iOptInt) : null;
        identityResponseObject.ttl = jSONObject.optLong("id_sync_ttl", 600L);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("d_optout");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                } catch (JSONException e) {
                    Log.debug("Identity", LOG_SOURCE, "createIdentityObjectFromResponseJsonObject : Unable to read opt-out JSON array due to an exception: (%s).", e);
                }
            }
            identityResponseObject.optOutList = arrayList;
        }
        return identityResponseObject;
    }
}
