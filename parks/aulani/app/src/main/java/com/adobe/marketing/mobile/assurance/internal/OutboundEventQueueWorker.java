package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.services.Log;
import com.bumptech.glide.load.Key;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class OutboundEventQueueWorker extends EventQueueWorker<AssuranceEvent> {
    private static final String LOG_TAG = "OutboundEventQueueWorker";
    static final int MAX_EVENT_SIZE = (int) Math.floor(24576.0d);
    static final int MAX_PAYLOAD_CHUNK_SIZE = (int) Math.floor(11520.0d);
    private volatile boolean canStartForwarding;
    private final AssuranceClientInfo clientInfo;
    private final OutboundEventChunker outboundEventChunker;
    private final AssuranceWebViewSocket socket;

    OutboundEventQueueWorker(ExecutorService executorService, AssuranceWebViewSocket assuranceWebViewSocket, AssuranceClientInfo assuranceClientInfo) {
        this(executorService, assuranceWebViewSocket, assuranceClientInfo, new LinkedBlockingQueue(), new OutboundEventChunker(MAX_PAYLOAD_CHUNK_SIZE));
    }

    OutboundEventQueueWorker(ExecutorService executorService, AssuranceWebViewSocket assuranceWebViewSocket, AssuranceClientInfo assuranceClientInfo, LinkedBlockingQueue<AssuranceEvent> linkedBlockingQueue, OutboundEventChunker outboundEventChunker) {
        super(executorService, linkedBlockingQueue);
        this.socket = assuranceWebViewSocket;
        this.clientInfo = assuranceClientInfo;
        this.outboundEventChunker = outboundEventChunker;
        this.canStartForwarding = false;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.EventQueueWorker
    protected void prepare() {
        sendClientInfoEvent();
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.EventQueueWorker
    protected boolean canWork() {
        AssuranceWebViewSocket assuranceWebViewSocket;
        return this.canStartForwarding && (assuranceWebViewSocket = this.socket) != null && assuranceWebViewSocket.getState() == AssuranceWebViewSocket.SocketReadyState.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.adobe.marketing.mobile.assurance.internal.EventQueueWorker
    public void doWork(AssuranceEvent assuranceEvent) {
        sendEventToSocket(assuranceEvent);
    }

    void block() {
        this.canStartForwarding = false;
    }

    void unblock() {
        this.canStartForwarding = true;
        resume();
    }

    void sendClientInfoEvent() {
        if (this.canStartForwarding) {
            return;
        }
        Log.debug("Assurance", LOG_TAG, "Sending client info event to Assurance", new Object[0]);
        sendEventToSocket(new AssuranceEvent(AssuranceConstants.AssuranceEventType.CLIENT, this.clientInfo.getData()));
    }

    private void sendEventToSocket(AssuranceEvent assuranceEvent) {
        if (assuranceEvent != null) {
            try {
                byte[] bytes = assuranceEvent.getJSONRepresentation().getBytes(Charset.forName(Key.STRING_CHARSET_NAME));
                if (bytes.length < MAX_EVENT_SIZE) {
                    this.socket.sendData(bytes);
                    return;
                }
                if (assuranceEvent.getPayload() == null) {
                    Log.warning("Assurance", LOG_TAG, "Cannot send eventId: %s that exceeds permitted limitbut has an empty payload!", assuranceEvent.eventID);
                    return;
                }
                Iterator<AssuranceEvent> it = this.outboundEventChunker.chunk(assuranceEvent).iterator();
                while (it.hasNext()) {
                    this.socket.sendData(it.next().getJSONRepresentation().getBytes(Charset.forName(Key.STRING_CHARSET_NAME)));
                }
                return;
            } catch (UnsupportedCharsetException e) {
                Log.error("Assurance", LOG_TAG, String.format("UnsupportedCharsetException while converting Assurance event object to bytes representation: %s", e.getLocalizedMessage()), new Object[0]);
                return;
            }
        }
        Log.error("Assurance", LOG_TAG, "Cannot send null event.", new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.EventQueueWorker
    void stop() {
        super.stop();
        this.canStartForwarding = false;
    }

    static class OutboundEventChunker implements EventQueueWorker.EventChunker<AssuranceEvent, AssuranceEvent> {
        private final int maxChunkSize;

        OutboundEventChunker(int i) {
            this.maxChunkSize = i;
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.EventQueueWorker.EventChunker
        public List<AssuranceEvent> chunk(AssuranceEvent assuranceEvent) {
            if (assuranceEvent == null) {
                return Collections.EMPTY_LIST;
            }
            if (assuranceEvent.getPayload() == null) {
                Log.warning("Assurance", OutboundEventQueueWorker.LOG_TAG, "Cannot chunk event: %s with an empty payload!", assuranceEvent.eventID);
                return Collections.singletonList(assuranceEvent);
            }
            JSONObject jSONObject = new JSONObject(assuranceEvent.getPayload());
            String string = !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
            String str = Key.STRING_CHARSET_NAME;
            byte[] bytes = string.getBytes(Charset.forName(Key.STRING_CHARSET_NAME));
            if (bytes.length < this.maxChunkSize) {
                return Collections.singletonList(assuranceEvent);
            }
            ArrayList arrayList = new ArrayList();
            double dCeil = Math.ceil(((double) bytes.length) / ((double) this.maxChunkSize));
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            byte[] bArr = new byte[this.maxChunkSize];
            try {
                String string2 = UUID.randomUUID().toString();
                int i = 0;
                int i2 = 0;
                while (true) {
                    int i3 = byteArrayInputStream.read(bArr);
                    if (i3 == -1) {
                        return arrayList;
                    }
                    HashMap map = new HashMap();
                    String str2 = str;
                    map.put(AssuranceConstants.AssuranceEventKeys.CHUNK_DATA, new String(bArr, i, i3, Charset.forName(str2)));
                    HashMap map2 = new HashMap();
                    map2.put(AssuranceConstants.AssuranceEventKeys.CHUNK_ID, string2);
                    map2.put(AssuranceConstants.AssuranceEventKeys.CHUNK_TOTAL, Integer.valueOf((int) dCeil));
                    int i4 = i2 + 1;
                    map2.put(AssuranceConstants.AssuranceEventKeys.CHUNK_SEQUENCE_NUMBER, Integer.valueOf(i2));
                    arrayList.add(new AssuranceEvent(assuranceEvent.vendor, assuranceEvent.type, map2, map, assuranceEvent.timestamp));
                    str = str2;
                    i2 = i4;
                    i = 0;
                }
            } catch (IOException e) {
                Log.warning("Assurance", OutboundEventQueueWorker.LOG_TAG, "Failed to chunk event with ID: %s. Exception: %s", assuranceEvent.eventID, e.getMessage());
                return Collections.EMPTY_LIST;
            }
        }
    }
}
