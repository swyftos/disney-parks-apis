package org.apache.tika.pipes.fetcher;

import org.apache.tika.config.Field;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class AbstractFetcher implements Fetcher {
    private String name;

    public AbstractFetcher() {
    }

    public AbstractFetcher(String str) {
        this.name = str;
    }

    @Override // org.apache.tika.pipes.fetcher.Fetcher
    public String getName() {
        return this.name;
    }

    @Field
    public void setName(String str) {
        this.name = str;
    }
}
