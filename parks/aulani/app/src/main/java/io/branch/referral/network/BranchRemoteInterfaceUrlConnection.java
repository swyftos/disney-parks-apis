package io.branch.referral.network;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.NetworkOnMainThreadException;
import android.util.Base64;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.android.gms.common.util.Strings;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import io.branch.referral.Branch;
import io.branch.referral.BranchError;
import io.branch.referral.BranchLogger;
import io.branch.referral.Defines;
import io.branch.referral.PrefHelper;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.OutputStreamWriter;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BranchRemoteInterfaceUrlConnection extends BranchRemoteInterface {
    private static final int THREAD_TAG_POST = 102;
    private final Branch branch;
    private PrefHelper prefHelper;
    private int retryLimit;
    private int lastResponseCode = -1;
    private String lastResponseMessage = "";
    private String lastRequestId = "";

    public BranchRemoteInterfaceUrlConnection(Branch branch) {
        this.branch = branch;
        PrefHelper prefHelper = PrefHelper.getInstance(branch.getApplicationContext());
        this.prefHelper = prefHelper;
        this.retryLimit = prefHelper.getRetryCount();
    }

    @Override // io.branch.referral.network.BranchRemoteInterface
    public BranchRemoteInterface.BranchResponse doRestfulGet(String str) throws BranchRemoteInterface.BranchRemoteException {
        return doRestfulGet(str, 0);
    }

    @Override // io.branch.referral.network.BranchRemoteInterface
    public BranchRemoteInterface.BranchResponse doRestfulPost(String str, JSONObject jSONObject) throws BranchRemoteInterface.BranchRemoteException {
        return doRestfulPost(str, jSONObject, 0);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009d A[Catch: FileNotFoundException -> 0x00ab, all -> 0x00c7, IOException -> 0x00cb, InterruptedIOException -> 0x00cf, SocketTimeoutException -> 0x00d3, SocketException -> 0x00d7, TRY_LEAVE, TryCatch #13 {FileNotFoundException -> 0x00ab, blocks: (B:21:0x0089, B:23:0x008f, B:24:0x009d), top: B:87:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x016e  */
    private BranchRemoteInterface.BranchResponse doRestfulGet(String str, int i) throws Throwable {
        BranchRemoteInterface.BranchResponse branchResponse;
        PrefHelper prefHelper = PrefHelper.getInstance(this.branch.getApplicationContext());
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                int timeout = prefHelper.getTimeout();
                int connectTimeout = prefHelper.getConnectTimeout();
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL(str + (str.contains("?") ? "&" : "?") + "retryNumber=" + i).openConnection());
                try {
                    httpsURLConnection2.setConnectTimeout(connectTimeout);
                    httpsURLConnection2.setReadTimeout(timeout);
                    String headerField = httpsURLConnection2.getHeaderField(Defines.HeaderKey.RequestId.getKey());
                    int responseCode = httpsURLConnection2.getResponseCode();
                    if (responseCode >= 500 && i < this.retryLimit) {
                        try {
                            Thread.sleep(prefHelper.getRetryInterval());
                        } catch (InterruptedException e) {
                            BranchLogger.e(getNetworkErrorMessage(e, str, i));
                        }
                        BranchRemoteInterface.BranchResponse branchResponseDoRestfulGet = doRestfulGet(str, i + 1);
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                            resetStats();
                        }
                        return branchResponseDoRestfulGet;
                    }
                    if (responseCode != 200) {
                        try {
                            if (httpsURLConnection2.getErrorStream() != null) {
                                branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection2.getErrorStream()), responseCode);
                            } else {
                                branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection2.getInputStream()), responseCode);
                            }
                        } catch (FileNotFoundException e2) {
                            BranchLogger.e(getNetworkErrorMessage(e2, str, i));
                            branchResponse = new BranchRemoteInterface.BranchResponse(null, responseCode);
                        }
                    } else {
                        branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection2.getInputStream()), responseCode);
                    }
                    branchResponse.requestId = Strings.emptyToNull(headerField);
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                        resetStats();
                    }
                    return branchResponse;
                } catch (SocketException e3) {
                    e = e3;
                    BranchLogger.e(getNetworkErrorMessage(e, str, i));
                    throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_NO_CONNECTIVITY, e.getMessage());
                } catch (SocketTimeoutException e4) {
                    httpsURLConnection = httpsURLConnection2;
                    e = e4;
                    if (i >= this.retryLimit) {
                        throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_REQ_TIMED_OUT, e.getMessage());
                    }
                    try {
                        Thread.sleep(prefHelper.getRetryInterval());
                    } catch (InterruptedException e5) {
                        BranchLogger.e(getNetworkErrorMessage(e5, str, i));
                    }
                    BranchRemoteInterface.BranchResponse branchResponseDoRestfulGet2 = doRestfulGet(str, i + 1);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        resetStats();
                    }
                    return branchResponseDoRestfulGet2;
                } catch (InterruptedIOException e6) {
                    httpsURLConnection = httpsURLConnection2;
                    e = e6;
                    BranchLogger.e(getNetworkErrorMessage(e, str, i));
                    if (i >= this.retryLimit) {
                        throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_TASK_TIMEOUT, e.getMessage());
                    }
                    try {
                        Thread.sleep(prefHelper.getRetryInterval());
                    } catch (InterruptedException e7) {
                        BranchLogger.e(getNetworkErrorMessage(e7, str, i));
                    }
                    BranchRemoteInterface.BranchResponse branchResponseDoRestfulGet3 = doRestfulGet(str, i + 1);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        resetStats();
                    }
                    return branchResponseDoRestfulGet3;
                } catch (IOException e8) {
                    e = e8;
                    BranchLogger.e(getNetworkErrorMessage(e, str, i));
                    throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_NO_CONNECTIVITY, e.getMessage());
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection = httpsURLConnection2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        resetStats();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                    resetStats();
                }
                throw th;
            }
        } catch (SocketTimeoutException e9) {
            e = e9;
        } catch (InterruptedIOException e10) {
            e = e10;
        } catch (SocketException e11) {
            e = e11;
        } catch (IOException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x033a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0178 A[Catch: IOException -> 0x01fc, InterruptedIOException -> 0x0200, SocketTimeoutException -> 0x0204, FileNotFoundException -> 0x0208, all -> 0x0229, Exception -> 0x022d, TryCatch #23 {Exception -> 0x022d, all -> 0x0229, blocks: (B:9:0x006d, B:12:0x0089, B:14:0x009a, B:16:0x00ac, B:18:0x00b8, B:20:0x00ef, B:22:0x00f3, B:26:0x0104, B:25:0x00fd, B:32:0x0121, B:34:0x0127, B:54:0x0218, B:35:0x0178, B:37:0x0184, B:39:0x0197, B:41:0x01b9, B:53:0x020b, B:40:0x01aa, B:17:0x00b1, B:13:0x0094), top: B:146:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0184 A[Catch: IOException -> 0x01fc, InterruptedIOException -> 0x0200, SocketTimeoutException -> 0x0204, FileNotFoundException -> 0x0208, all -> 0x0229, Exception -> 0x022d, TRY_LEAVE, TryCatch #23 {Exception -> 0x022d, all -> 0x0229, blocks: (B:9:0x006d, B:12:0x0089, B:14:0x009a, B:16:0x00ac, B:18:0x00b8, B:20:0x00ef, B:22:0x00f3, B:26:0x0104, B:25:0x00fd, B:32:0x0121, B:34:0x0127, B:54:0x0218, B:35:0x0178, B:37:0x0184, B:39:0x0197, B:41:0x01b9, B:53:0x020b, B:40:0x01aa, B:17:0x00b1, B:13:0x0094), top: B:146:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x01aa A[Catch: FileNotFoundException -> 0x01fa, IOException -> 0x0223, InterruptedIOException -> 0x0225, SocketTimeoutException -> 0x0227, all -> 0x0229, Exception -> 0x022d, TryCatch #13 {FileNotFoundException -> 0x01fa, blocks: (B:39:0x0197, B:41:0x01b9, B:40:0x01aa), top: B:137:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r13v13, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r13v14, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    private BranchRemoteInterface.BranchResponse doRestfulPost(String str, JSONObject jSONObject, int i) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        String string;
        BranchRemoteInterface.BranchResponse branchResponse;
        int i2 = i;
        PrefHelper prefHelper = PrefHelper.getInstance(this.branch.getApplicationContext());
        int timeout = prefHelper.getTimeout();
        int connectTimeout = prefHelper.getConnectTimeout();
        try {
            jSONObject.put(BranchRemoteInterface.RETRY_NUMBER, i2);
        } catch (JSONException e) {
            httpsURLConnection = " stacktrace: ";
            BranchLogger.e("Caught JSONException, retry number: " + i2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getMessage() + " stacktrace: " + BranchLogger.stackTraceToString(e));
        }
        try {
            try {
                TrafficStats.setThreadStatsTag(102);
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
                try {
                    try {
                        httpsURLConnection2.setConnectTimeout(connectTimeout);
                        httpsURLConnection2.setReadTimeout(timeout);
                        httpsURLConnection2.setDoInput(true);
                        httpsURLConnection2.setDoOutput(true);
                        if (str.contains(Defines.Jsonkey.QRCodeTag.getKey())) {
                            httpsURLConnection2.setRequestProperty(RtspHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
                            httpsURLConnection2.setRequestProperty(RtspHeaders.ACCEPT, "image/*");
                        } else {
                            httpsURLConnection2.setRequestProperty(RtspHeaders.CONTENT_TYPE, "application/json");
                            httpsURLConnection2.setRequestProperty(RtspHeaders.ACCEPT, "application/json");
                        }
                        httpsURLConnection2.setRequestMethod("POST");
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection2.getOutputStream());
                        if (jSONObject instanceof JSONObject) {
                            string = JSONObjectInstrumentation.toString(jSONObject);
                        } else {
                            string = jSONObject.toString();
                        }
                        outputStreamWriter.write(string);
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                        String headerField = httpsURLConnection2.getHeaderField(Defines.HeaderKey.RequestId.getKey());
                        this.lastRequestId = headerField;
                        int responseCode = httpsURLConnection2.getResponseCode();
                        this.lastResponseCode = responseCode;
                        this.lastResponseMessage = httpsURLConnection2.getResponseMessage();
                        BranchLogger.d("lastResponseMessage " + this.lastResponseMessage);
                        if (responseCode >= 500 && i2 < this.retryLimit) {
                            try {
                                Thread.sleep(prefHelper.getRetryInterval());
                            } catch (InterruptedException e2) {
                                BranchLogger.e(getNetworkErrorMessage(e2, str, i2));
                            }
                            i2++;
                            BranchRemoteInterface.BranchResponse branchResponseDoRestfulPost = doRestfulPost(str, jSONObject, i2);
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                                resetStats();
                            }
                            return branchResponseDoRestfulPost;
                        }
                        try {
                            if (responseCode != 200) {
                                try {
                                    if (httpsURLConnection2.getErrorStream() != null) {
                                        BranchLogger.e("Branch Networking Error: \nURL: " + str + "\nResponse Code: " + this.lastResponseCode + "\nResponse Message: " + this.lastResponseMessage + "\nRetry number: " + i2 + "\nFinal attempt: true\nrequestId: " + this.lastRequestId + "\nObject: " + this);
                                        branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection2.getErrorStream()), responseCode);
                                        prefHelper = prefHelper;
                                    } else {
                                        try {
                                            if (str.contains(Defines.Jsonkey.QRCodeTag.getKey())) {
                                                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(httpsURLConnection2.getInputStream());
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                branchResponse = new BranchRemoteInterface.BranchResponse(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0), responseCode);
                                            } else {
                                                branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection2.getInputStream()), responseCode);
                                            }
                                            BranchLogger.v("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.lastResponseCode + "\nResponse Message: " + this.lastResponseMessage + "\nRetry number: " + i2 + "\nrequestId: " + this.lastRequestId + "\nObject: " + this);
                                        } catch (FileNotFoundException e3) {
                                            e = e3;
                                            BranchLogger.e(getNetworkErrorMessage(e, str, i2));
                                            branchResponse = new BranchRemoteInterface.BranchResponse(null, responseCode);
                                        }
                                    }
                                } catch (FileNotFoundException e4) {
                                    e = e4;
                                    prefHelper = prefHelper;
                                    BranchLogger.e(getNetworkErrorMessage(e, str, i2));
                                    branchResponse = new BranchRemoteInterface.BranchResponse(null, responseCode);
                                    branchResponse.requestId = headerField;
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                        resetStats();
                                    }
                                    return branchResponse;
                                } catch (SocketTimeoutException e5) {
                                    e = e5;
                                    prefHelper = prefHelper;
                                } catch (InterruptedIOException e6) {
                                    e = e6;
                                    prefHelper = prefHelper;
                                    httpsURLConnection = httpsURLConnection2;
                                    BranchLogger.e(getNetworkErrorMessage(e, str, i2));
                                    if (i2 >= this.retryLimit) {
                                        throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_TASK_TIMEOUT, e.getMessage());
                                    }
                                    try {
                                        Thread.sleep(prefHelper.getRetryInterval());
                                    } catch (InterruptedException e7) {
                                        BranchLogger.e(getNetworkErrorMessage(e7, str, i2));
                                    }
                                    BranchRemoteInterface.BranchResponse branchResponseDoRestfulPost2 = doRestfulPost(str, jSONObject, i2 + 1);
                                    if (httpsURLConnection != 0) {
                                        httpsURLConnection.disconnect();
                                        resetStats();
                                    }
                                    return branchResponseDoRestfulPost2;
                                } catch (IOException e8) {
                                    e = e8;
                                    prefHelper = prefHelper;
                                    httpsURLConnection = httpsURLConnection2;
                                    BranchLogger.e(getNetworkErrorMessage(e, str, i2));
                                    if (i2 >= this.retryLimit) {
                                        throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_NO_CONNECTIVITY, e.getMessage());
                                    }
                                    try {
                                        Thread.sleep(prefHelper.getRetryInterval());
                                    } catch (InterruptedException e9) {
                                        BranchLogger.e(getNetworkErrorMessage(e9, str, i2));
                                    }
                                    BranchRemoteInterface.BranchResponse branchResponseDoRestfulPost3 = doRestfulPost(str, jSONObject, i2 + 1);
                                    if (httpsURLConnection != 0) {
                                        httpsURLConnection.disconnect();
                                        resetStats();
                                    }
                                    return branchResponseDoRestfulPost3;
                                }
                            } else {
                                if (str.contains(Defines.Jsonkey.QRCodeTag.getKey())) {
                                    Bitmap bitmapDecodeStream2 = BitmapFactoryInstrumentation.decodeStream(httpsURLConnection2.getInputStream());
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    bitmapDecodeStream2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                                    branchResponse = new BranchRemoteInterface.BranchResponse(Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0), responseCode);
                                } else {
                                    branchResponse = new BranchRemoteInterface.BranchResponse(getResponseString(httpsURLConnection2.getInputStream()), responseCode);
                                }
                                BranchLogger.v("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.lastResponseCode + "\nResponse Message: " + this.lastResponseMessage + "\nRetry number: " + i2 + "\nrequestId: " + this.lastRequestId + "\nObject: " + this);
                            }
                            branchResponse.requestId = headerField;
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                                resetStats();
                            }
                            return branchResponse;
                        } catch (SocketTimeoutException e10) {
                            e = e10;
                        } catch (InterruptedIOException e11) {
                            e = e11;
                        } catch (IOException e12) {
                            e = e12;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        BranchLogger.e(getNetworkErrorMessage(e, str, i2));
                        if (!(e instanceof NetworkOnMainThreadException)) {
                            throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_OTHER, e.getMessage());
                        }
                        BranchLogger.e("Cannot make network request on main thread.");
                        throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_NETWORK_ON_MAIN, e.getMessage());
                    } catch (Throwable th) {
                        th = th;
                        httpsURLConnection = httpsURLConnection2;
                        if (httpsURLConnection != 0) {
                            httpsURLConnection.disconnect();
                            resetStats();
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e14) {
                    e = e14;
                    prefHelper = prefHelper;
                } catch (InterruptedIOException e15) {
                    e = e15;
                    prefHelper = prefHelper;
                } catch (IOException e16) {
                    e = e16;
                    prefHelper = prefHelper;
                }
                httpsURLConnection = httpsURLConnection2;
            } catch (Throwable th2) {
                th = th2;
                if (httpsURLConnection != 0) {
                    httpsURLConnection.disconnect();
                    resetStats();
                }
                throw th;
            }
        } catch (SocketTimeoutException e17) {
            e = e17;
            prefHelper = prefHelper;
            httpsURLConnection = 0;
        } catch (InterruptedIOException e18) {
            e = e18;
            prefHelper = prefHelper;
            httpsURLConnection = 0;
        } catch (IOException e19) {
            e = e19;
            prefHelper = prefHelper;
            httpsURLConnection = 0;
        } catch (Exception e20) {
            e = e20;
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = 0;
        }
        BranchLogger.e(getNetworkErrorMessage(e, str, i2));
        if (i2 >= this.retryLimit) {
            throw new BranchRemoteInterface.BranchRemoteException(BranchError.ERR_BRANCH_REQ_TIMED_OUT, e.getMessage());
        }
        try {
            Thread.sleep(prefHelper.getRetryInterval());
        } catch (InterruptedException e21) {
            BranchLogger.e(getNetworkErrorMessage(e21, str, i2));
        }
        BranchRemoteInterface.BranchResponse branchResponseDoRestfulPost4 = doRestfulPost(str, jSONObject, i2 + 1);
        if (httpsURLConnection != 0) {
            httpsURLConnection.disconnect();
            resetStats();
        }
        return branchResponseDoRestfulPost4;
    }

    private void resetStats() {
        this.lastRequestId = "";
        this.lastResponseCode = -1;
        this.lastResponseMessage = "";
    }

    private String getResponseString(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } catch (IOException e) {
            BranchLogger.d(e.getMessage());
            return null;
        }
    }

    String getNetworkErrorMessage(Exception exc, String str, int i) {
        return "Branch Networking Error: \nURL: " + str + "\nResponse Code: " + this.lastResponseCode + "\nResponse Message: " + this.lastResponseMessage + "\nCaught exception type: " + exc.getClass().getCanonicalName() + "\nRetry number: " + i + "\nrequestId: " + this.lastRequestId + "\nFinal attempt: " + (i >= this.retryLimit) + "\nObject: " + this + "\nException Message: " + exc.getMessage() + "\nStacktrace: " + BranchLogger.stackTraceToString(exc);
    }
}
