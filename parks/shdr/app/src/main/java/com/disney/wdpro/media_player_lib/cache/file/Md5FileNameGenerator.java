package com.disney.wdpro.media_player_lib.cache.file;

import android.text.TextUtils;
import com.disney.wdpro.media_player_lib.cache.http.ProxyCacheUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Md5FileNameGenerator implements FileNameGenerator {
    private String getExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || iLastIndexOf + 6 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
    }

    @Override // com.disney.wdpro.media_player_lib.cache.file.FileNameGenerator
    public String generate(String str) {
        String extension = getExtension(str);
        String strComputeHash = ProxyCacheUtils.computeHash(str);
        if (TextUtils.isEmpty(extension)) {
            return strComputeHash;
        }
        return strComputeHash + "." + extension;
    }
}
