package org.jivesoftware.smackx.bob;

import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BoBInfo {
    private final BoBData data;
    private final Set<ContentId> hashes;

    BoBInfo(Set<ContentId> set, BoBData boBData) {
        this.hashes = set;
        this.data = boBData;
    }

    public Set<ContentId> getHashes() {
        return this.hashes;
    }

    public BoBData getData() {
        return this.data;
    }
}
