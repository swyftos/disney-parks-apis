package com.renderheads.AVPro.Video;

import android.net.Uri;
import c6.d0;
import c6.g;
import c6.k;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class DataSource_Jar implements g {
    private static final String[] extensions = {"obb!/", "apk!/"};
    private long m_FileOffset;
    private String m_Path;
    private Uri m_Uri;
    private InputStream m_File = null;
    private ZipFile m_ZipFile = null;

    public DataSource_Jar(String str, long j) {
        this.m_Path = str;
        this.m_FileOffset = j;
        this.m_Uri = Uri.parse(str);
    }

    public void addTransferListener(d0 d0Var) {
    }

    public void close() {
        InputStream inputStream = this.m_File;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
        ZipFile zipFile = this.m_ZipFile;
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException e2) {
                System.err.println(e2.getMessage());
            }
        }
        this.m_ZipFile = null;
        this.m_File = null;
    }

    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    public Uri getUri() {
        return this.m_Uri;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: c6.a$a */
    public long open(k kVar) throws c6.a.a {
        if (this.m_Uri == null) {
            return 0L;
        }
        int i = 0;
        while (true) {
            String[] strArr = extensions;
            if (i >= strArr.length) {
                return 0L;
            }
            String str = strArr[i];
            int iLastIndexOf = this.m_Path.lastIndexOf(str);
            if (iLastIndexOf >= 0) {
                String strSubstring = this.m_Path.substring(11, (str.length() + iLastIndexOf) - 2);
                String strSubstring2 = this.m_Path.substring(str.length() + iLastIndexOf);
                try {
                    ZipFile zipFile = new ZipFile(strSubstring);
                    this.m_ZipFile = zipFile;
                    ZipEntry entry = zipFile.getEntry(strSubstring2);
                    if (entry == null) {
                        throw new c6.a.a(new IOException("Unable to locate file " + strSubstring2 + " in zip " + strSubstring));
                    }
                    this.m_File = this.m_ZipFile.getInputStream(entry);
                    long size = entry.getSize();
                    long j = this.m_FileOffset;
                    long j2 = size - j;
                    long j3 = kVar.g + j;
                    if (this.m_File.skip(j3) < j3) {
                        throw new c6.a.a(new IOException("End of file reached"));
                    }
                    if (this.m_File != null) {
                        long j4 = kVar.h;
                        return j4 == -1 ? j2 : j4;
                    }
                } catch (IOException e) {
                    throw new c6.a.a(e);
                }
            }
            i++;
        }
    }

    public int read(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.m_File;
        if (inputStream == null) {
            return 0;
        }
        return this.m_File.read(bArr, i, Math.min(i2, inputStream.available()));
    }
}
