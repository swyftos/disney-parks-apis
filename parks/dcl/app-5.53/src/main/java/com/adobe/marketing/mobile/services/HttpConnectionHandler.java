package com.adobe.marketing.mobile.services;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class HttpConnectionHandler {
    private static final String TAG = "HttpConnectionHandler";
    protected Command command = Command.GET;
    protected final HttpsURLConnection httpsUrlConnection;

    protected enum Command {
        GET(false),
        POST(true);

        private final boolean doOutputSetting;

        Command(boolean z) {
            this.doOutputSetting = z;
        }

        public boolean isDoOutput() {
            return this.doOutputSetting;
        }
    }

    HttpConnectionHandler(URL url) throws IOException {
        this.httpsUrlConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
    }

    boolean setCommand(HttpMethod httpMethod) {
        if (httpMethod == null) {
            return false;
        }
        try {
            Command commandValueOf = Command.valueOf(httpMethod.name());
            this.httpsUrlConnection.setRequestMethod(commandValueOf.name());
            this.httpsUrlConnection.setDoOutput(commandValueOf.isDoOutput());
            this.httpsUrlConnection.setUseCaches(false);
            this.command = commandValueOf;
            return true;
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Failed to set http command (%s)!", e), new Object[0]);
            return false;
        } catch (IllegalArgumentException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("%s command is not supported (%s)!", httpMethod, e2), new Object[0]);
            return false;
        } catch (IllegalStateException e3) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Cannot set command after connect (%s)!", e3), new Object[0]);
            return false;
        } catch (ProtocolException e4) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("%s is not a valid HTTP command (%s)!", httpMethod, e4), new Object[0]);
            return false;
        }
    }

    void setRequestProperty(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                this.httpsUrlConnection.setRequestProperty(entry.getKey(), entry.getValue());
            } catch (Error | Exception e) {
                Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Failed to set request property (%s)!", e), new Object[0]);
            } catch (IllegalStateException e2) {
                Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Cannot set header field after connect (%s)!", e2), new Object[0]);
                return;
            }
        }
    }

    void setConnectTimeout(int i) {
        try {
            this.httpsUrlConnection.setConnectTimeout(i);
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Failed to set connection timeout (%s)!", e), new Object[0]);
        } catch (IllegalArgumentException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format(i + " is not valid timeout value (%s)", e2), new Object[0]);
        }
    }

    void setReadTimeout(int i) {
        try {
            this.httpsUrlConnection.setReadTimeout(i);
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Failed to set read timeout (%s)!", e), new Object[0]);
        } catch (IllegalArgumentException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format(i + " is not valid timeout value (%s)", e2), new Object[0]);
        }
    }

    HttpConnecting connect(byte[] bArr) {
        String string;
        String message;
        String str = TAG;
        if (this.httpsUrlConnection.getURL() == null) {
            string = "";
        } else {
            string = this.httpsUrlConnection.getURL().toString();
        }
        Log.debug(ServiceConstants.LOG_TAG, str, String.format("Connecting to URL %s (%s)", string, this.command.toString()), new Object[0]);
        Command command = this.command;
        Command command2 = Command.POST;
        if (command == command2 && bArr != null) {
            this.httpsUrlConnection.setFixedLengthStreamingMode(bArr.length);
        }
        try {
            this.httpsUrlConnection.connect();
            if (this.command == command2 && bArr != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.httpsUrlConnection.getOutputStream());
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            }
        } catch (Error | Exception e) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Connection failure (%s)", e), new Object[0]);
        } catch (SocketTimeoutException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Connection failure, socket timeout (%s)", e2), new Object[0]);
        } catch (IOException e3) {
            String str2 = TAG;
            if (e3.getLocalizedMessage() != null) {
                message = e3.getLocalizedMessage();
            } else {
                message = e3.getMessage();
            }
            Log.warning(ServiceConstants.LOG_TAG, str2, String.format("Connection failure (%s)", message), new Object[0]);
        }
        return new HttpConnection(this.httpsUrlConnection);
    }
}
