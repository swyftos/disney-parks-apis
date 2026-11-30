package com.renderheads.AVPro.Video;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import c6.d0;
import c6.g;
import c6.k;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class DataSource_Asset implements g {
    private long bytesRemaining;
    private InputStream inputStream;
    private final AssetManager m_AssetManager;
    private long m_FileOffset;
    private boolean opened;
    private Uri uri;

    public DataSource_Asset(long j, Context context) {
        this.m_AssetManager = context.getAssets();
        this.m_FileOffset = j;
    }

    public void addTransferListener(d0 d0Var) {
    }

    public void close() {
        this.uri = null;
        try {
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        } finally {
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
            }
        }
    }

    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    public Uri getUri() {
        return this.uri;
    }

    public long open(k kVar) {
        try {
            Uri uri = kVar.a;
            this.uri = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.m_AssetManager.open(path, 1);
            this.inputStream = inputStreamOpen;
            long j = kVar.g + this.m_FileOffset;
            if (inputStreamOpen.skip(j) < j) {
                throw new EOFException();
            }
            long j2 = kVar.h;
            if (j2 != -1) {
                this.bytesRemaining = j2;
            } else {
                long jAvailable = this.inputStream.available();
                this.bytesRemaining = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.bytesRemaining = -1L;
                }
            }
            this.opened = true;
            return this.bytesRemaining;
        } catch (IOException unused) {
        }
    }

    public int read(byte[] bArr, int i, int i2) throws EOFException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException unused) {
                i3 = -1;
            }
        }
        i3 = this.inputStream.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.bytesRemaining == -1) {
                return -1;
            }
            throw new EOFException();
        }
        long j2 = this.bytesRemaining;
        if (j2 != -1) {
            this.bytesRemaining = j2 - ((long) i3);
        }
        return i3;
    }
}
