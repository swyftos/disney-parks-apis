package com.renderheads.AVPro.Video;

import android.net.Uri;
import c6.d0;
import c6.g;
import c6.k;
import c6.q;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class DataSource_File implements g {
    private long bytesRemaining;
    private k dataSpec;
    private RandomAccessFile file;
    private final d0 listener;
    private long m_FileOffset;
    private boolean opened;
    private Uri uri;

    public DataSource_File() {
        this((d0) null);
    }

    public void addTransferListener(d0 d0Var) {
    }

    public void close() {
        this.uri = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.file;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.file = null;
                if (this.opened) {
                    this.opened = false;
                    d0 d0Var = this.listener;
                    if (d0Var != null) {
                        d0Var.d(this, this.dataSpec, false);
                    }
                }
            } catch (IOException e) {
                throw new q.b(e);
            }
        } catch (Throwable th) {
            this.file = null;
            if (this.opened) {
                this.opened = false;
                d0 d0Var2 = this.listener;
                if (d0Var2 != null) {
                    d0Var2.d(this, this.dataSpec, false);
                }
            }
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    public Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: c6.q$b */
    public long open(k kVar) throws q.b {
        try {
            this.dataSpec = kVar;
            this.uri = kVar.a;
            RandomAccessFile randomAccessFile = new RandomAccessFile(kVar.a.getPath(), "r");
            this.file = randomAccessFile;
            randomAccessFile.seek(kVar.g + this.m_FileOffset);
            long length = kVar.h;
            if (length == -1) {
                length = (this.file.length() - kVar.g) - this.m_FileOffset;
            }
            this.bytesRemaining = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.opened = true;
            d0 d0Var = this.listener;
            if (d0Var != null) {
                d0Var.i(this, kVar, false);
            }
            return this.bytesRemaining;
        } catch (IOException e) {
            throw new q.b(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: c6.q$b */
    public int read(byte[] bArr, int i, int i2) throws q.b {
        if (i2 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        try {
            int i3 = this.file.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.bytesRemaining -= (long) i3;
                d0 d0Var = this.listener;
                if (d0Var != null) {
                    d0Var.e(this, this.dataSpec, false, i3);
                }
            }
            return i3;
        } catch (IOException e) {
            throw new q.b(e);
        }
    }

    public DataSource_File(long j) {
        this((d0) null);
        this.m_FileOffset = j;
    }

    public DataSource_File(d0 d0Var) {
        this.listener = d0Var;
    }
}
