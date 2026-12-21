package org.jivesoftware.smackx.httpfileupload;

import org.jivesoftware.smack.util.Objects;
import org.jxmpp.jid.DomainBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class UploadService {
    private final DomainBareJid address;
    private final Long maxFileSize;
    private final Version version;

    public enum Version {
        v0_2,
        v0_3
    }

    UploadService(DomainBareJid domainBareJid, Version version) {
        this(domainBareJid, version, null);
    }

    UploadService(DomainBareJid domainBareJid, Version version, Long l) {
        this.address = (DomainBareJid) Objects.requireNonNull(domainBareJid);
        this.version = version;
        this.maxFileSize = l;
    }

    public DomainBareJid getAddress() {
        return this.address;
    }

    public Version getVersion() {
        return this.version;
    }

    public boolean hasMaxFileSizeLimit() {
        return this.maxFileSize != null;
    }

    public Long getMaxFileSize() {
        return this.maxFileSize;
    }

    public boolean acceptsFileOfSize(long j) {
        return !hasMaxFileSizeLimit() || j <= this.maxFileSize.longValue();
    }
}
