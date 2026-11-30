package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import android.os.AsyncTask;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.manager.ProgressDialogListener;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class DownloadAtolPDFFile {
    private static final String TAG = "Download Atol PDF Task";
    private AtHomeAnalytics atHomeAnalytics;
    private String autToken;
    private AuthenticationManager authenticationManager;
    private Context context;
    private String downloadPDFUrl;
    private boolean isSuccess = true;
    private ResponseListener<String> listener;
    private ProgressDialogListener progressDialogListener;

    public DownloadAtolPDFFile(Context context, String downloadPDFUrl, AuthenticationManager authenticationManager, ResponseListener<String> listener, ProgressDialogListener progressDialogListener, AtHomeAnalytics atHomeAnalytics) {
        this.context = context;
        this.downloadPDFUrl = downloadPDFUrl;
        this.authenticationManager = authenticationManager;
        this.listener = listener;
        this.progressDialogListener = progressDialogListener;
        this.atHomeAnalytics = atHomeAnalytics;
        AsyncTaskInstrumentation.execute(new DownloadingTask(), new Void[0]);
    }

    @Instrumented
    private class DownloadingTask extends AsyncTask implements TraceFieldInterface {
        public Trace _nr_trace;

        @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
        public void _nr_setTrace(Trace trace) {
            try {
                this._nr_trace = trace;
            } catch (Exception unused) {
            }
        }

        private DownloadingTask() {
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Object doInBackground(Object[] arg0) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "DownloadAtolPDFFile$DownloadingTask#doInBackground", null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod(null, "DownloadAtolPDFFile$DownloadingTask#doInBackground", null);
            }
            Void voidDoInBackground = doInBackground((Void[]) arg0);
            TraceMachine.exitMethod();
            return voidDoInBackground;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Object result) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "DownloadAtolPDFFile$DownloadingTask#onPostExecute", null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod(null, "DownloadAtolPDFFile$DownloadingTask#onPostExecute", null);
            }
            onPostExecute((Void) result);
            TraceMachine.exitMethod();
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            DownloadAtolPDFFile.this.progressDialogListener.showProgressDialog(R$color.snowball_loader_background, R$color.lux_lite_blue);
        }

        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            DownloadAtolPDFFile.this.progressDialogListener.hideProgressDialog();
            if (DownloadAtolPDFFile.this.isSuccess) {
                DownloadAtolPDFFile.this.listener.onSuccess("");
            } else {
                DownloadAtolPDFFile.this.listener.onError("");
            }
        }

        protected Void doInBackground(Void... arg0) {
            try {
                HttpURLConnection httpURLConnectionDownloadPDFFile = DownloadAtolPDFFile.this.downloadPDFFile();
                if (httpURLConnectionDownloadPDFFile.getResponseCode() != 200) {
                    DownloadAtolPDFFile.this.isSuccess = false;
                    LogInstrumentation.e(DownloadAtolPDFFile.TAG, "Server returned HTTP " + httpURLConnectionDownloadPDFFile.getResponseCode() + " " + httpURLConnectionDownloadPDFFile.getResponseMessage());
                } else {
                    DownloadAtolPDFFile.this.savePDFFileToDirectory(httpURLConnectionDownloadPDFFile);
                }
                return null;
            } catch (Exception e) {
                DownloadAtolPDFFile.this.atHomeAnalytics.recordHandledException(e);
                return null;
            }
        }
    }

    public HttpURLConnection downloadPDFFile() {
        try {
            AuthenticationManager authenticationManager = this.authenticationManager;
            this.autToken = authenticationManager.getAuthToken("com.disney.android.guest", authenticationManager.getUserSwid(), false);
            HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(this.downloadPDFUrl).openConnection());
            httpURLConnection.setRequestMethod(HybridContentServer.WebRequestMethodType.GET);
            httpURLConnection.setRequestProperty(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + this.autToken);
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Exception e) {
            this.atHomeAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public void savePDFFileToDirectory(HttpURLConnection httpURLConnection) {
        try {
            File file = new File(this.context.getExternalFilesDir(null), "atol.pdf");
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            InputStream inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.close();
                    inputStream.close();
                    this.isSuccess = true;
                    return;
                }
            }
        } catch (Exception e) {
            this.atHomeAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }
}
