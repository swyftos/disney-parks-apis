package com.adobe.marketing.mobile.assurance.internal;

import android.net.Uri;
import com.newrelic.agent.android.instrumentation.Instrumented;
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

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class b {

    @Instrumented
    class a implements Runnable {
        final /* synthetic */ x a;
        final /* synthetic */ String b;
        final /* synthetic */ byte[] c;
        final /* synthetic */ InterfaceC0030b d;

        a(x xVar, String str, byte[] bArr, InterfaceC0030b interfaceC0030b) {
            this.a = xVar;
            this.b = str;
            this.c = bArr;
            this.d = interfaceC0030b;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strC = e0.c(this.a.l());
                String strN = this.a.n();
                Uri.Builder builderAppendPath = new Uri.Builder().encodedPath(String.format("https://blob%s.griffon.adobe.com", strC)).appendPath("api").appendPath("FileUpload");
                if (strN == null || strN.isEmpty()) {
                    strN = "";
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(builderAppendPath.appendQueryParameter("validationSessionId", strN).build().toString()).openConnection());
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
                httpURLConnection.setRequestProperty("File-Content-Type", this.b);
                httpURLConnection.setRequestProperty("Content-Length", "" + this.c.length);
                httpURLConnection.setRequestProperty("Accept", "application/json");
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.write(this.c);
                httpURLConnection.getResponseCode();
                httpURLConnection.getResponseMessage();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb2.append(line);
                    }
                }
                dataOutputStream.flush();
                dataOutputStream.close();
                JSONObject jSONObject = new JSONObject(sb2.toString());
                if (jSONObject.has("error")) {
                    String string = jSONObject.getString("error");
                    if (!string.isEmpty()) {
                        this.d.onFailure("Error occurred when posting blob, error - " + string);
                        return;
                    }
                }
                if (jSONObject.has("id")) {
                    String string2 = jSONObject.getString("id");
                    if (string2.isEmpty()) {
                        b.d(this.d, "Uploading Blob failed, Invalid BlobId returned from the fileStorage server");
                    } else {
                        b.e(this.d, string2);
                    }
                }
            } catch (MalformedURLException e) {
                b.d(this.d, String.format("Uploading Blob failed, MalformedURLException %s", e));
            } catch (IOException e2) {
                b.d(this.d, String.format("Uploading Blob failed, IOException %s", e2));
            } catch (JSONException e3) {
                b.d(this.d, "Uploading Blob failed, Json exception while parsing response, Error - " + e3);
            } catch (Exception e4) {
                b.d(this.d, String.format("Uploading Blob failed with Exception : %s", e4));
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.b$b, reason: collision with other inner class name */
    interface InterfaceC0030b {
        void onFailure(String str);

        void onSuccess(String str);
    }

    static void c(byte[] bArr, String str, x xVar, InterfaceC0030b interfaceC0030b) {
        if (bArr == null) {
            d(interfaceC0030b, "Sending Blob failed, blobData is null");
        } else if (xVar != null) {
            new Thread(new a(xVar, str, bArr, interfaceC0030b)).start();
        } else {
            d(interfaceC0030b, "Unable to upload blob, assurance session instance unavailable");
            d(interfaceC0030b, "Unable to upload blob, assurance session instance unavailable");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(InterfaceC0030b interfaceC0030b, String str) {
        ed.t.b("Assurance", "AssuranceBlob", str, new Object[0]);
        if (interfaceC0030b != null) {
            interfaceC0030b.onFailure(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(InterfaceC0030b interfaceC0030b, String str) {
        ed.t.a("Assurance", "AssuranceBlob", "Blob upload successfull for id:" + str, new Object[0]);
        if (interfaceC0030b != null) {
            interfaceC0030b.onSuccess(str);
        }
    }
}
