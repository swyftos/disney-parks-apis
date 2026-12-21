package org.altbeacon.beacon.distance;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Instrumented
public class DistanceConfigFetcher {
    protected Exception mException;
    protected String mResponse;
    private int mResponseCode = -1;
    private String mUrlString;
    private String mUserAgentString;

    public DistanceConfigFetcher(String str, String str2) {
        this.mUrlString = str;
        this.mUserAgentString = str2;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public String getResponseString() {
        return this.mResponse;
    }

    public Exception getException() {
        return this.mException;
    }

    public void request() {
        URL url;
        HttpURLConnection httpURLConnection;
        SecurityException e;
        IOException e2;
        FileNotFoundException e3;
        int i;
        this.mResponse = null;
        String headerField = this.mUrlString;
        StringBuilder sb = new StringBuilder();
        HttpURLConnection httpURLConnection2 = null;
        int i2 = 0;
        while (true) {
            if (i2 != 0) {
                LogManager.d("DistanceConfigFetcher", "Following redirect from %s to %s", this.mUrlString, httpURLConnection2.getHeaderField("Location"));
                headerField = httpURLConnection2.getHeaderField("Location");
            }
            i2++;
            this.mResponseCode = -1;
            try {
                url = new URL(headerField);
            } catch (Exception e4) {
                LogManager.e("DistanceConfigFetcher", "Can't construct URL from: %s", this.mUrlString);
                this.mException = e4;
                url = null;
            }
            if (url == null) {
                LogManager.d("DistanceConfigFetcher", "URL is null.  Cannot make request", new Object[0]);
            } else {
                try {
                    httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                    try {
                        httpURLConnection.addRequestProperty("User-Agent", this.mUserAgentString);
                        this.mResponseCode = httpURLConnection.getResponseCode();
                        LogManager.d("DistanceConfigFetcher", "response code is %s", Integer.valueOf(httpURLConnection.getResponseCode()));
                    } catch (FileNotFoundException e5) {
                        e3 = e5;
                        LogManager.w(e3, "DistanceConfigFetcher", "No data exists at \"+urlString", new Object[0]);
                        this.mException = e3;
                    } catch (IOException e6) {
                        e2 = e6;
                        LogManager.w(e2, "DistanceConfigFetcher", "Can't reach server", new Object[0]);
                        this.mException = e2;
                    } catch (SecurityException e7) {
                        e = e7;
                        LogManager.w(e, "DistanceConfigFetcher", "Can't reach sever.  Have you added android.permission.INTERNET to your manifest?", new Object[0]);
                        this.mException = e;
                    }
                } catch (FileNotFoundException e8) {
                    httpURLConnection = httpURLConnection2;
                    e3 = e8;
                } catch (IOException e9) {
                    httpURLConnection = httpURLConnection2;
                    e2 = e9;
                } catch (SecurityException e10) {
                    httpURLConnection = httpURLConnection2;
                    e = e10;
                }
                httpURLConnection2 = httpURLConnection;
            }
            if (i2 >= 10 || ((i = this.mResponseCode) != 302 && i != 301 && i != 303)) {
                break;
            }
        }
        if (this.mException != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    bufferedReader.close();
                    this.mResponse = sb.toString();
                    return;
                }
            }
        } catch (Exception e11) {
            this.mException = e11;
            LogManager.w(e11, "DistanceConfigFetcher", "error reading beacon data", new Object[0]);
        }
    }
}
