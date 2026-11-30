package com.renderheads.AVPro.Video;

import android.content.Context;
import c6.d0;
import c6.g;
import c6.q;
import d6.b;
import d6.c;
import d6.r;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class CacheDataSourceFactory implements g.a {
    private final Context m_Context;
    private final g.a m_DefaultDataSourceFactory;
    private final d0 m_Listener;
    private final long m_MaxCacheFileSize;
    private final r m_SimpleCache;

    public CacheDataSourceFactory(Context context, r rVar, long j, d0 d0Var, g.a aVar) {
        this.m_Context = context;
        this.m_MaxCacheFileSize = j;
        this.m_SimpleCache = rVar;
        this.m_Listener = d0Var;
        this.m_DefaultDataSourceFactory = aVar;
    }

    public void Destroy() {
    }

    public g createDataSource() {
        c cVar = new c(this.m_SimpleCache, this.m_DefaultDataSourceFactory.createDataSource(), new q(), new b(this.m_SimpleCache, this.m_MaxCacheFileSize), 3, (c.b) null);
        d0 d0Var = this.m_Listener;
        if (d0Var != null) {
            cVar.addTransferListener(d0Var);
        }
        return cVar;
    }
}
