package com.newrelic.agent.android.payload;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.n;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class Payload {
    protected boolean isPersistable;
    protected ByteBuffer payload;
    protected long timestamp;
    protected String uuid;

    public Payload() {
        this.uuid = UUID.randomUUID().toString();
        this.timestamp = System.currentTimeMillis();
        this.isPersistable = true;
        this.payload = ByteBuffer.wrap("".getBytes());
    }

    public String asJsonMeta() {
        return asJsonObject().toString();
    }

    public n asJsonObject() {
        n nVar = new n();
        nVar.q(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE, SafeJsonPrimitive.factory(Long.valueOf(this.timestamp)));
        nVar.q(AnalyticsAttribute.UUID_ATTRIBUTE, SafeJsonPrimitive.factory(this.uuid));
        return nVar;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Payload)) {
            return false;
        }
        return this.uuid.equalsIgnoreCase(((Payload) obj).uuid);
    }

    public byte[] getBytes() {
        return this.payload.array();
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isPersisted() {
        return this.isPersistable;
    }

    public boolean isStale(long j) {
        return getTimestamp() + j <= System.currentTimeMillis();
    }

    public void putBytes(byte[] bArr) {
        this.payload = ByteBuffer.wrap(bArr);
    }

    public void setPersisted(boolean z) {
        this.isPersistable = z;
    }

    public long size() {
        return this.payload.array().length;
    }

    public Payload(byte[] bArr) {
        this();
        this.payload = ByteBuffer.wrap(bArr);
    }
}
