package org.apache.tika.pipes.fetcher;

import org.apache.tika.config.Field;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class AbstractFetcher implements Fetcher {
    private String name;

    public AbstractFetcher() {
    }

    @Override // org.apache.tika.pipes.fetcher.Fetcher
    public String getName() {
        return this.name;
    }

    @Field
    public void setName(String str) {
        this.name = str;
    }

    public AbstractFetcher(String str) {
        this.name = str;
    }
}
