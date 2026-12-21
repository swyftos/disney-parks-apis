package org.minidns.edns;

import com.couchbase.lite.URLEndpointListenerConfiguration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.minidns.dnsname.DnsName;
import org.minidns.record.Data;
import org.minidns.record.OPT;
import org.minidns.record.Record;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Edns {
    public final boolean dnssecOk;
    public final int extendedRcode;
    public final int flags;
    private Record<OPT> optRecord;
    private String terminalOutputCache;
    public final int udpPayloadSize;
    public final List<EdnsOption> variablePart;
    public final int version;

    public enum OptionCode {
        UNKNOWN(-1, UnknownEdnsOption.class),
        NSID(3, Nsid.class);

        private static Map<Integer, OptionCode> INVERSE_LUT = new HashMap(values().length);
        public final int asInt;
        public final Class<? extends EdnsOption> clazz;

        static {
            for (OptionCode optionCode : values()) {
                INVERSE_LUT.put(Integer.valueOf(optionCode.asInt), optionCode);
            }
        }

        OptionCode(int i, Class cls) {
            this.asInt = i;
            this.clazz = cls;
        }

        public static OptionCode from(int i) {
            OptionCode optionCode = INVERSE_LUT.get(Integer.valueOf(i));
            return optionCode == null ? UNKNOWN : optionCode;
        }
    }

    public Edns(Record<OPT> record) {
        this.udpPayloadSize = record.clazzValue;
        long j = record.ttl;
        this.extendedRcode = (int) ((j >> 8) & 255);
        this.version = (int) ((j >> 16) & 255);
        this.flags = ((int) j) & URLEndpointListenerConfiguration.MAX_PORT;
        this.dnssecOk = (j & 32768) > 0;
        this.variablePart = ((OPT) record.payloadData).variablePart;
        this.optRecord = record;
    }

    public Edns(Builder builder) {
        this.udpPayloadSize = builder.udpPayloadSize;
        this.extendedRcode = builder.extendedRcode;
        this.version = builder.version;
        int i = builder.dnssecOk ? 32768 : 0;
        this.dnssecOk = builder.dnssecOk;
        this.flags = i;
        if (builder.variablePart == null) {
            this.variablePart = Collections.EMPTY_LIST;
        } else {
            this.variablePart = builder.variablePart;
        }
    }

    public Record<OPT> asRecord() {
        if (this.optRecord == null) {
            this.optRecord = new Record<>(DnsName.ROOT, Record.TYPE.OPT, this.udpPayloadSize, ((long) this.flags) | ((long) (this.extendedRcode << 8)) | ((long) (this.version << 16)), new OPT(this.variablePart));
        }
        return this.optRecord;
    }

    public String asTerminalOutput() {
        if (this.terminalOutputCache == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("EDNS: version: ");
            sb.append(this.version);
            sb.append(", flags:");
            if (this.dnssecOk) {
                sb.append(" do");
            }
            sb.append("; udp: ");
            sb.append(this.udpPayloadSize);
            if (!this.variablePart.isEmpty()) {
                sb.append('\n');
                Iterator<EdnsOption> it = this.variablePart.iterator();
                while (it.hasNext()) {
                    EdnsOption next = it.next();
                    sb.append(next.getOptionCode());
                    sb.append(": ");
                    sb.append(next.asTerminalOutput());
                    if (it.hasNext()) {
                        sb.append('\n');
                    }
                }
            }
            this.terminalOutputCache = sb.toString();
        }
        return this.terminalOutputCache;
    }

    public String toString() {
        return asTerminalOutput();
    }

    public static Edns fromRecord(Record<? extends Data> record) {
        if (record.type != Record.TYPE.OPT) {
            return null;
        }
        return new Edns((Record<OPT>) record);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private boolean dnssecOk;
        private int extendedRcode;
        private int udpPayloadSize;
        private List<EdnsOption> variablePart;
        private int version;

        private Builder() {
        }

        public Builder setUdpPayloadSize(int i) {
            if (i > 65535) {
                throw new IllegalArgumentException("UDP payload size must not be greater than 65536, was " + i);
            }
            this.udpPayloadSize = i;
            return this;
        }

        public Builder setDnssecOk(boolean z) {
            this.dnssecOk = z;
            return this;
        }

        public Builder setDnssecOk() {
            this.dnssecOk = true;
            return this;
        }

        public Edns build() {
            return new Edns(this);
        }
    }
}
