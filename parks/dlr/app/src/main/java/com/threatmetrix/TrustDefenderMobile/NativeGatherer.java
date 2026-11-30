package com.threatmetrix.TrustDefenderMobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.camerakit.internal.n36;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
enum NativeGatherer {
    INSTANCE;

    private final String TAG = NativeGatherer.class.getName();
    private final NativeGathererHelper m_gatherer = new NativeGathererHelper();

    @Instrumented
    private class NativeGathererHelper {
        boolean m_available;
        int m_packagesFound;
        private final String TAG = NativeGathererHelper.class.getName();
        int m_packageLimit = n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER;
        int m_packageTotalLimit = n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER;
        String m_systemPath = "/system/app";

        NativeGathererHelper() {
            boolean zInit;
            Throwable th;
            boolean z = false;
            this.m_packagesFound = 0;
            try {
                try {
                    System.loadLibrary("trustdefender-jni");
                    zInit = init(TrustDefenderMobileVersion.numeric.intValue());
                    if (zInit) {
                        try {
                            this.m_packagesFound = findPackages(this.m_packageLimit, this.m_systemPath);
                        } catch (Throwable th2) {
                            th = th2;
                            LogInstrumentation.e(this.TAG, "Native code:", th);
                        }
                    }
                } catch (UnsatisfiedLinkError unused) {
                }
            } catch (Throwable th3) {
                zInit = false;
                th = th3;
            }
            z = zInit;
            this.m_available = z;
        }

        native String[] checkURLs(String[] strArr);

        protected void finalize() throws Throwable {
            super.finalize();
            finit();
        }

        native int findPackages(int i, String str);

        native String[] findRunningProcs();

        native void finit();

        native String[] getFontList(String str);

        native String getRandomString(int i);

        native String hashFile(String str);

        native boolean init(int i);

        native String md5(String str);

        native String sha1(String str);

        native String urlEncode(String str);

        native String xor(String str, String str2);
    }

    NativeGatherer() {
    }

    private String[] findRunningProcs() {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.findRunningProcs();
        }
        return null;
    }

    public final String[] checkURLs(String[] strArr) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        boolean z = nativeGathererHelper.m_available;
        int i = nativeGathererHelper.m_packagesFound;
        int i2 = nativeGathererHelper.m_packageTotalLimit;
        if (!z) {
            return null;
        }
        if (i == nativeGathererHelper.m_packageLimit) {
            NativeGathererHelper nativeGathererHelper2 = this.m_gatherer;
            int i3 = nativeGathererHelper2.m_packagesFound;
            nativeGathererHelper2.m_packageTotalLimit += nativeGathererHelper2.findPackages(nativeGathererHelper2.m_packageLimit, nativeGathererHelper2.m_systemPath);
        }
        return this.m_gatherer.checkURLs(strArr);
    }

    public final List<String> getFontList(String str) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (!nativeGathererHelper.m_available) {
            return null;
        }
        String[] fontList = nativeGathererHelper.getFontList(str);
        return fontList != null ? Arrays.asList(fontList) : new ArrayList();
    }

    public final String getRandomString(int i) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.getRandomString(32);
        }
        return null;
    }

    public final String hashFile(String str) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.hashFile(str);
        }
        return null;
    }

    public final boolean isAvailable() {
        return this.m_gatherer.m_available;
    }

    public final String md5(String str) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.md5(str);
        }
        return null;
    }

    public final String sha1(String str) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.sha1(str);
        }
        return null;
    }

    public final String urlEncode(String str) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.urlEncode(str);
        }
        return null;
    }

    public final String xor(String str, String str2) {
        NativeGathererHelper nativeGathererHelper = this.m_gatherer;
        if (nativeGathererHelper.m_available) {
            return nativeGathererHelper.xor(str, str2);
        }
        return null;
    }
}
