package com.adobe.marketing.mobile.launch.rulesengine.download;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringEncoder;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class RulesZipProcessingHelper {
    private static final String TAG = "RulesZipProcessingHelper";
    static final String TEMP_DOWNLOAD_DIR = "aepsdktmp";
    private static final String TEMP_RULES_JSON = "rules.json";
    private static final String TEMP_RULES_ZIP = "rules.zip";

    RulesZipProcessingHelper() {
    }

    boolean createTemporaryRulesDirectory(String str) {
        if (!canProcess(str)) {
            return false;
        }
        File temporaryDirectory = getTemporaryDirectory(str);
        if (temporaryDirectory.exists() || temporaryDirectory.mkdirs()) {
            return true;
        }
        Log.debug(CoreConstants.LOG_TAG, TAG, "Cannot access application cache directory to create temp dir.", new Object[0]);
        return false;
    }

    boolean storeRulesInTemporaryDirectory(String str, InputStream inputStream) {
        if (!canProcess(str)) {
            return false;
        }
        if (FileUtils.readInputStreamIntoFile(getZipFileHandle(str), inputStream, false)) {
            return true;
        }
        Log.debug(CoreConstants.LOG_TAG, TAG, "Cannot read response content into temp dir.", new Object[0]);
        return false;
    }

    String unzipRules(String str) {
        if (!canProcess(str)) {
            return null;
        }
        File temporaryDirectory = getTemporaryDirectory(str);
        if (!FileUtils.extractFromZip(getZipFileHandle(str), temporaryDirectory.getPath())) {
            Log.debug(CoreConstants.LOG_TAG, TAG, "Failed to extract rules response zip into temp dir.", new Object[0]);
            return null;
        }
        File file = new File(temporaryDirectory.getPath() + File.separator + TEMP_RULES_JSON);
        if (!file.exists()) {
            Log.debug(CoreConstants.LOG_TAG, TAG, "Extract rules directory does not contain a rules.json file.", new Object[0]);
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String asString = StreamUtils.readAsString(fileInputStream);
                if (asString != null) {
                    fileInputStream.close();
                    return asString;
                }
                Log.debug(CoreConstants.LOG_TAG, TAG, "Null content from rules.json file.", new Object[0]);
                fileInputStream.close();
                return null;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            Log.debug(CoreConstants.LOG_TAG, TAG, "Exception while processing rules from source %s", str);
            return null;
        }
        Log.debug(CoreConstants.LOG_TAG, TAG, "Exception while processing rules from source %s", str);
        return null;
    }

    void deleteTemporaryDirectory(String str) {
        if (canProcess(str)) {
            FileUtils.deleteFile(getTemporaryDirectory(str), true);
        }
    }

    File getTemporaryDirectory(String str) {
        String strSha2hash = StringEncoder.sha2hash(str);
        StringBuilder sb = new StringBuilder();
        sb.append(ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir().getPath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(TEMP_DOWNLOAD_DIR);
        sb.append(str2);
        sb.append(strSha2hash);
        return new File(sb.toString());
    }

    private File getZipFileHandle(String str) {
        return new File(getTemporaryDirectory(str).getPath() + File.separator + TEMP_RULES_ZIP);
    }

    private boolean canProcess(String str) {
        return !StringUtils.isNullOrEmpty(str);
    }
}
