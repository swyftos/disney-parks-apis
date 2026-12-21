package com.ReactNativeBlobUtil.Utils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class FileDescription {
    public String mimeType;
    public String name;
    public String partentFolder;

    public FileDescription(String str, String str2, String str3) {
        this.name = str;
        this.partentFolder = str3 == null ? "" : str3;
        this.mimeType = str2;
    }

    public String getFullPath() {
        return this.partentFolder + "/" + MimeType.getFullFileName(this.name, this.mimeType);
    }
}
