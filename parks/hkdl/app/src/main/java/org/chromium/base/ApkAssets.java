package org.chromium.base;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import internal.org.jni_zero.CalledByNative;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ApkAssets {
    private static String a;

    private static String a(String str) {
        if (ll0.a.h == null || Arrays.binarySearch(ll0.a.g, str) < 0) {
            return str;
        }
        return str + ll0.a.h;
    }

    @CalledByNative
    public static long[] open(String str, String str2) {
        String strA = a(str);
        AssetFileDescriptor assetFileDescriptorOpenNonAssetFd = null;
        a = null;
        try {
            try {
                Context contextD = g.d();
                if (!TextUtils.isEmpty(str2) && BundleUtils.f(str2)) {
                    contextD = BundleUtils.b(str2);
                }
                assetFileDescriptorOpenNonAssetFd = contextD.getAssets().openNonAssetFd(strA);
                long[] jArr = {assetFileDescriptorOpenNonAssetFd.getParcelFileDescriptor().detachFd(), assetFileDescriptorOpenNonAssetFd.getStartOffset(), assetFileDescriptorOpenNonAssetFd.getLength()};
                try {
                    assetFileDescriptorOpenNonAssetFd.close();
                    return jArr;
                } catch (IOException e) {
                    n.e("ApkAssets", "Unable to close AssetFileDescriptor", e);
                    return jArr;
                }
            } catch (IOException e2) {
                a = "Error while loading asset " + strA + " from " + str2 + ": " + String.valueOf(e2);
                if (!TextUtils.isEmpty(e2.getMessage()) && !e2.getMessage().equals(strA)) {
                    n.b("ApkAssets", a);
                }
                long[] jArr2 = {-1, -1, -1};
                if (assetFileDescriptorOpenNonAssetFd != null) {
                    try {
                        assetFileDescriptorOpenNonAssetFd.close();
                    } catch (IOException e3) {
                        n.e("ApkAssets", "Unable to close AssetFileDescriptor", e3);
                    }
                }
                return jArr2;
            }
        } catch (Throwable th) {
            if (assetFileDescriptorOpenNonAssetFd != null) {
                try {
                    assetFileDescriptorOpenNonAssetFd.close();
                } catch (IOException e4) {
                    n.e("ApkAssets", "Unable to close AssetFileDescriptor", e4);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    private static String takeLastErrorString() {
        String str = a;
        a = null;
        return str;
    }
}
