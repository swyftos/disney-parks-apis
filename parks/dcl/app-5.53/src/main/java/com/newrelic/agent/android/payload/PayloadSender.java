package com.newrelic.agent.android.payload;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.stats.TicToc;
import com.newrelic.agent.android.util.Streams;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class PayloadSender implements Callable<PayloadSender> {
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    protected final AgentConfiguration agentConfiguration;
    protected Payload payload;
    protected int responseCode;
    protected final TicToc timer;

    public interface CompletionHandler {
        default void onException(PayloadSender payloadSender, Exception exc) {
        }

        default void onResponse(PayloadSender payloadSender) {
        }
    }

    protected abstract HttpURLConnection getConnection() throws IOException;

    protected void onRequestContent(String str) {
    }

    public boolean shouldRetry() {
        return false;
    }

    public PayloadSender(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
        this.timer = new TicToc().tic();
        this.responseCode = 0;
    }

    public PayloadSender(Payload payload, AgentConfiguration agentConfiguration) {
        this(agentConfiguration);
        this.payload = payload;
    }

    public PayloadSender(byte[] bArr, AgentConfiguration agentConfiguration) {
        this(agentConfiguration);
        this.payload = new Payload(bArr);
    }

    public Payload getPayload() {
        return this.payload;
    }

    public int getPayloadSize() {
        return this.payload.getBytes().length;
    }

    public void setPayload(byte[] bArr) {
        this.payload.putBytes(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ae  */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x00ae, please report this as an issue */
    protected void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream;
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            if (httpURLConnection.getDoInput() && (inputStream = httpURLConnection.getInputStream()) != null) {
                onRequestContent(readStream(inputStream, inputStream.available()));
            }
        } else if (responseCode == 403) {
            onFailedUpload("Payload [" + this.payload.getUuid() + "] was rejected and will be deleted - Response code [" + responseCode + "]");
        } else if (responseCode == 408) {
            onFailedUpload("The request to submit the payload [" + this.payload.getUuid() + "] has timed out (will try again later) - Response code [" + responseCode + "]");
        } else if (responseCode == 413) {
            onFailedUpload("The request was rejected due to payload size limits - Response code [" + responseCode + "]");
        } else if (responseCode == 429) {
            onFailedUpload("The request to submit the payload [" + this.payload.getUuid() + "] was throttled (will try again later) - Response code [" + responseCode + "]");
        } else if (responseCode == 500) {
            onFailedUpload("Payload [" + this.payload.getUuid() + "] was rejected and will be deleted - Response code [" + responseCode + "]");
        } else {
            onFailedUpload("Something went wrong while submitting the payload [" + this.payload.getUuid() + "] (will try again later) - Response code [" + responseCode + "]");
        }
        log.debug("Payload [" + this.payload.getUuid() + "] delivery took " + this.timer.duration() + "ms");
    }

    protected void onRequestException(Exception exc) {
        onFailedUpload("Payload [" + this.payload.getUuid() + "] upload failed: " + String.valueOf(exc));
    }

    protected void onFailedUpload(String str) {
        log.error(str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0051: INVOKE (r1 I:java.net.HttpURLConnection) VIRTUAL call: java.net.HttpURLConnection.disconnect():void A[Catch: Exception -> 0x0048, MD:():void (c)], block:B:27:0x0051 */
    @Override // java.util.concurrent.Callable
    public PayloadSender call() throws Exception {
        HttpURLConnection httpURLConnectionDisconnect;
        try {
            try {
                byte[] bytes = getPayload().getBytes();
                HttpURLConnection connection = getConnection();
                try {
                    this.timer.tic();
                    connection.connect();
                    if (connection.getDoOutput()) {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(connection.getOutputStream());
                        try {
                            bufferedOutputStream.write(bytes);
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    this.responseCode = connection.getResponseCode();
                    onRequestResponse(connection);
                    connection.disconnect();
                    return this;
                } catch (Exception e) {
                    onRequestException(e);
                    connection.disconnect();
                    return this;
                }
            } catch (Throwable th3) {
                httpURLConnectionDisconnect.disconnect();
                throw th3;
            }
        } catch (Exception e2) {
            onFailedUpload("Unable to upload payload [" + this.payload.getUuid() + "]  to New Relic, will try again later. " + String.valueOf(e2));
            return this;
        }
    }

    protected String getProtocol() {
        return "https://";
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    protected String readStream(InputStream inputStream, int i) throws IOException {
        String strSlurpString = Streams.slurpString(inputStream, StandardCharsets.UTF_8.toString());
        if (i < strSlurpString.length()) {
            strSlurpString.substring(0, i);
        }
        return strSlurpString;
    }

    public boolean isSuccessfulResponse() {
        int i = this.responseCode;
        return i == 200 || i == 202 || i == 500;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof PayloadSender) && getPayload() == ((PayloadSender) obj).getPayload();
    }

    protected boolean shouldUploadOpportunistically() {
        return Agent.hasReachableNetworkConnection(null);
    }

    protected URI getCollectorURI() {
        return URI.create(getProtocol() + this.agentConfiguration.getCollectorHost());
    }
}
