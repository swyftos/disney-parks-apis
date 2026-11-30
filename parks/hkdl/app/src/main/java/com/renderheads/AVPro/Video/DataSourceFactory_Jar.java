package com.renderheads.AVPro.Video;

import c6.g;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class DataSourceFactory_Jar implements g.a {
    private long m_FileOffset;
    private String m_Path;

    public DataSourceFactory_Jar(String str, long j) {
        this.m_Path = str;
        this.m_FileOffset = j;
    }

    public g createDataSource() {
        return new DataSource_Jar(this.m_Path, this.m_FileOffset);
    }
}
