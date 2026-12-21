package com.adobe.marketing.mobile.assurance.internal;

import android.net.Uri;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssuranceBlob {
    private static final String LOG_TAG = "AssuranceBlob";

    interface BlobUploadCallback {
        void onFailure(String str);

        void onSuccess(String str);
    }

    AssuranceBlob() {
    }

    static void upload(final byte[] bArr, final String str, final AssuranceSession assuranceSession, final BlobUploadCallback blobUploadCallback) {
        if (bArr == null) {
            uploadFailure(blobUploadCallback, "Sending Blob failed, blobData is null");
        } else if (assuranceSession == null) {
            uploadFailure(blobUploadCallback, "Unable to upload blob, assurance session instance unavailable");
            uploadFailure(blobUploadCallback, "Unable to upload blob, assurance session instance unavailable");
        } else {
            new Thread(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.AssuranceBlob.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String uRLFormatForEnvironment = AssuranceUtil.getURLFormatForEnvironment(assuranceSession.getAssuranceEnvironment());
                        String sessionId = assuranceSession.getSessionId();
                        Uri.Builder builderAppendPath = new Uri.Builder().encodedPath(String.format(AssuranceConstants.BlobKeys.UPLOAD_ENDPOINT_FORMAT, uRLFormatForEnvironment)).appendPath(AssuranceConstants.BlobKeys.UPLOAD_PATH_API).appendPath(AssuranceConstants.BlobKeys.UPLOAD_PATH_FILEUPLOAD);
                        if (sessionId == null || sessionId.isEmpty()) {
                            sessionId = "";
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(builderAppendPath.appendQueryParameter(AssuranceConstants.BlobKeys.UPLOAD_QUERY_KEY, sessionId).build().toString()).openConnection());
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setRequestMethod(AssuranceConstants.BlobKeys.UPLOAD_HTTP_METHOD);
                        httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
                        httpURLConnection.setRequestProperty(AssuranceConstants.BlobKeys.UPLOAD_HEADER_KEY_FILE_CONTENT_TYPE, str);
                        httpURLConnection.setRequestProperty(AssuranceConstants.BlobKeys.UPLOAD_HEADER_KEY_CONTENT_LENGTH, "" + bArr.length);
                        httpURLConnection.setRequestProperty("Accept", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION);
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        dataOutputStream.write(bArr);
                        httpURLConnection.getResponseCode();
                        httpURLConnection.getResponseMessage();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                sb.append(line);
                            }
                        }
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        JSONObject jSONObject = new JSONObject(sb.toString());
                        if (jSONObject.has(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR)) {
                            String string = jSONObject.getString(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
                            if (!string.isEmpty()) {
                                blobUploadCallback.onFailure("Error occurred when posting blob, error - " + string);
                                return;
                            }
                        }
                        if (jSONObject.has("id")) {
                            String string2 = jSONObject.getString("id");
                            if (string2.isEmpty()) {
                                AssuranceBlob.uploadFailure(blobUploadCallback, "Uploading Blob failed, Invalid BlobId returned from the fileStorage server");
                            } else {
                                AssuranceBlob.uploadSuccess(blobUploadCallback, string2);
                            }
                        }
                    } catch (MalformedURLException e) {
                        AssuranceBlob.uploadFailure(blobUploadCallback, String.format("Uploading Blob failed, MalformedURLException %s", e));
                    } catch (IOException e2) {
                        AssuranceBlob.uploadFailure(blobUploadCallback, String.format("Uploading Blob failed, IOException %s", e2));
                    } catch (JSONException e3) {
                        AssuranceBlob.uploadFailure(blobUploadCallback, "Uploading Blob failed, Json exception while parsing response, Error - " + e3);
                    } catch (Exception e4) {
                        AssuranceBlob.uploadFailure(blobUploadCallback, String.format("Uploading Blob failed with Exception : %s", e4));
                    }
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void uploadFailure(BlobUploadCallback blobUploadCallback, String str) {
        Log.error("Assurance", LOG_TAG, str, new Object[0]);
        if (blobUploadCallback != null) {
            blobUploadCallback.onFailure(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void uploadSuccess(BlobUploadCallback blobUploadCallback, String str) {
        Log.debug("Assurance", LOG_TAG, "Blob upload successfull for id:" + str, new Object[0]);
        if (blobUploadCallback != null) {
            blobUploadCallback.onSuccess(str);
        }
    }
}
