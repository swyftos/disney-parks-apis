package com.renderheads.AVPro.Video;

import androidx.media3.exoplayer.upstream.o;
import o6.f;
import o6.h;
import o6.i;
import o6.k;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class AESHlsPlaylistParserFactory implements k {
    private final String m_Key;

    public AESHlsPlaylistParserFactory(String str) {
        this.m_Key = str;
    }

    public o.a<i> createPlaylistParser() {
        AVPLog.Debug("AESHlsPlaylistParserFactory.createPlaylistParser - m_Key: {0}", this.m_Key);
        return new AESHlsPlaylistParser(this.m_Key);
    }

    public o.a<i> createPlaylistParser(h hVar, f fVar) {
        AVPLog.Debug("AESHlsPlaylistParserFactory.createPlaylistParser({0}, {1}), m_Key: {2}", hVar, fVar);
        return new AESHlsPlaylistParser(this.m_Key);
    }
}
