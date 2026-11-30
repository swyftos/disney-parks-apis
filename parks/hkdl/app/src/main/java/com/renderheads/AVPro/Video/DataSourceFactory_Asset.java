package com.renderheads.AVPro.Video;

import android.content.Context;
import c6.g;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class DataSourceFactory_Asset implements g.a {
    private Context m_Context;
    private long m_FileOffset;
    private String m_FilePath;

    public DataSourceFactory_Asset(long j, Context context) {
        this.m_FileOffset = j;
        this.m_Context = context;
    }

    public g createDataSource() {
        return new DataSource_Asset(this.m_FileOffset, this.m_Context);
    }
}
