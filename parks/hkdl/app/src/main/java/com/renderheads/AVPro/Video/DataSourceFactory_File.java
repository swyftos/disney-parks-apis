package com.renderheads.AVPro.Video;

import c6.g;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class DataSourceFactory_File implements g.a {
    private long m_FileOffset;

    public DataSourceFactory_File(long j) {
        this.m_FileOffset = j;
    }

    public g createDataSource() {
        return new DataSource_File(this.m_FileOffset);
    }
}
