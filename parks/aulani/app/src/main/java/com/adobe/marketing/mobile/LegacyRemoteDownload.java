package com.adobe.marketing.mobile;

import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.bumptech.glide.load.Key;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyRemoteDownload {
    private static final int DEFAULT_CONNECTION_TIMEOUT = 10000;
    private static final int DEFAULT_READ_TIMEOUT = 10000;

    protected interface RemoteDownloadBlock {
        void call(boolean z, File file);
    }

    LegacyRemoteDownload() {
    }

    protected static boolean stringIsUrl(String str) {
        if (str != null && str.length() > 0) {
            try {
                new URL(str);
                return true;
            } catch (MalformedURLException unused) {
            }
        }
        return false;
    }

    protected static void remoteDownloadAsync(String str, int i, int i2, RemoteDownloadBlock remoteDownloadBlock, String str2) {
        new Thread(new DownloadFileTask(str, remoteDownloadBlock, i, i2, str2)).start();
    }

    protected static void remoteDownloadAsync(String str, int i, int i2, RemoteDownloadBlock remoteDownloadBlock) {
        remoteDownloadAsync(str, i, i2, remoteDownloadBlock, "adbdownloadcache");
    }

    protected static void remoteDownloadAsync(String str, RemoteDownloadBlock remoteDownloadBlock) {
        remoteDownloadAsync(str, 10000, 10000, remoteDownloadBlock, "adbdownloadcache");
    }

    protected static void remoteDownloadAsync(String str, String str2, RemoteDownloadBlock remoteDownloadBlock) {
        remoteDownloadAsync(str, 10000, 10000, remoteDownloadBlock, str2);
    }

    protected static void remoteDownloadSync(String str, int i, int i2, RemoteDownloadBlock remoteDownloadBlock, String str2) {
        new DownloadFileTask(str, remoteDownloadBlock, i, i2, str2).run();
    }

    protected static void remoteDownloadSync(String str, int i, int i2, RemoteDownloadBlock remoteDownloadBlock) {
        remoteDownloadSync(str, i, i2, remoteDownloadBlock, "adbdownloadcache");
    }

    protected static void remoteDownloadSync(String str, RemoteDownloadBlock remoteDownloadBlock) {
        remoteDownloadSync(str, 10000, 10000, remoteDownloadBlock, "adbdownloadcache");
    }

    protected static void remoteDownloadSync(String str, String str2, RemoteDownloadBlock remoteDownloadBlock) {
        remoteDownloadSync(str, 10000, 10000, remoteDownloadBlock, str2);
    }

    protected static File getFileForCachedURL(String str) {
        return getFileForCachedURL(str, "adbdownloadcache");
    }

    protected static File getFileForCachedURL(String str, String str2) {
        File downloadCacheDirectory;
        if (str == null || str.length() < 1 || (downloadCacheDirectory = getDownloadCacheDirectory(str2)) == null) {
            return null;
        }
        String[] list = downloadCacheDirectory.list();
        if (list == null || list.length < 1) {
            LegacyStaticMethods.logDebugFormat("Cached Files - Directory is empty (%s).", downloadCacheDirectory.getAbsolutePath());
            return null;
        }
        String strMd5hash = md5hash(str);
        for (String str3 : list) {
            if (str3.substring(0, str3.lastIndexOf(46)).equals(strMd5hash)) {
                return new File(downloadCacheDirectory, str3);
            }
        }
        LegacyStaticMethods.logDebugFormat("Cached Files - This file has not previously been cached (%s).", str);
        return null;
    }

    protected static void deleteFilesForDirectoryNotInList(String str, List<String> list) {
        File[] fileArrListFiles;
        if (list == null || list.size() <= 0) {
            deleteFilesInDirectory(str);
            return;
        }
        File downloadCacheDirectory = getDownloadCacheDirectory(str);
        if (downloadCacheDirectory == null || (fileArrListFiles = downloadCacheDirectory.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(md5hash(it.next()));
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (!arrayList.contains(name.substring(0, name.indexOf(".")))) {
                if (file.delete()) {
                    LegacyStaticMethods.logDebugFormat("Cached File - Removed unused cache file", new Object[0]);
                } else {
                    LegacyStaticMethods.logWarningFormat("Cached File - Failed to remove unused cache file", new Object[0]);
                }
            }
        }
    }

    protected static void deleteFilesInDirectory(String str) {
        File[] fileArrListFiles;
        File downloadCacheDirectory = getDownloadCacheDirectory(str);
        if (downloadCacheDirectory == null || (fileArrListFiles = downloadCacheDirectory.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.delete()) {
                LegacyStaticMethods.logDebugFormat("Cached File - Removed unused cache file", new Object[0]);
            } else {
                LegacyStaticMethods.logWarningFormat("Cached File - Failed to remove unused cache file", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File getNewCachedFile(String str, Date date, String str2, String str3) {
        String strMd5hash;
        if (str == null || str.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - Invalid url parameter while attempting to create cache file. Could not save data.", new Object[0]);
            return null;
        }
        if (date == null) {
            LegacyStaticMethods.logWarningFormat("Cached File - Invalid lastModified parameter while attempting to create cache file. Could not save data.", new Object[0]);
            return null;
        }
        if (str2 == null || str2.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - Invalid etag parameter while attempting to create cache file. Could not save data.", new Object[0]);
            return null;
        }
        File downloadCacheDirectory = getDownloadCacheDirectory(str3);
        if (downloadCacheDirectory == null || (strMd5hash = md5hash(str)) == null || strMd5hash.length() < 1) {
            return null;
        }
        return new File(downloadCacheDirectory.getPath() + File.separator + md5hash(str) + "." + date.getTime() + "_" + str2);
    }

    protected static File getDownloadCacheDirectory(String str) {
        File file = new File(LegacyStaticMethods.getCacheDirectory(), str);
        if (file.exists() || file.mkdir()) {
            return file;
        }
        LegacyStaticMethods.logWarningFormat("Cached File - unable to open/make download cache directory", new Object[0]);
        return null;
    }

    protected static boolean deleteCachedDataForURL(String str, String str2) {
        if (str == null || str.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - tried to delete cached file, but file path was empty", new Object[0]);
            return false;
        }
        File fileForCachedURL = getFileForCachedURL(str, str2);
        return fileForCachedURL != null && fileForCachedURL.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getLastModifiedOfFile(String str) {
        if (str == null || str.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - Path was null or empty for Cache File. Could not get Last Modified Date.", new Object[0]);
            return 0L;
        }
        String[] strArrSplitPathExtension = splitPathExtension(getPathExtension(str));
        if (strArrSplitPathExtension == null || strArrSplitPathExtension.length < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - No last modified date for file. Extension had no values after split.", new Object[0]);
            return 0L;
        }
        return Long.parseLong(strArrSplitPathExtension[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getEtagOfFile(String str) {
        if (str == null || str.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - Path was null or empty for Cache File", new Object[0]);
            return null;
        }
        String[] strArrSplitPathExtension = splitPathExtension(getPathExtension(str));
        if (strArrSplitPathExtension == null || strArrSplitPathExtension.length < 2) {
            LegacyStaticMethods.logWarningFormat("Cached File - No etag for file. Extension had no second value after split.", new Object[0]);
            return null;
        }
        return strArrSplitPathExtension[1];
    }

    private static String getPathExtension(String str) {
        if (str == null || str.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - Path was null or empty for Cache File", new Object[0]);
            return null;
        }
        return str.substring(str.lastIndexOf(".") + 1);
    }

    private static String[] splitPathExtension(String str) {
        if (str == null || str.length() < 1) {
            LegacyStaticMethods.logWarningFormat("Cached File - Extension was null or empty on Cache File", new Object[0]);
            return null;
        }
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length == 2) {
            return strArrSplit;
        }
        LegacyStaticMethods.logWarningFormat("Cached File - Invalid Extension on Cache File (%s)", str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SimpleDateFormat createRFC2822Formatter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private static String md5hash(String str) {
        if (str != null && str.length() >= 1) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes(Key.STRING_CHARSET_NAME));
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & 255);
                    while (hexString.length() < 2) {
                        hexString = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID + hexString;
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (UnsupportedEncodingException e) {
                LegacyStaticMethods.logErrorFormat("Cached Files - Unsupported Encoding: UTF-8 (%s)", e.getMessage());
            } catch (NoSuchAlgorithmException e2) {
                LegacyStaticMethods.logErrorFormat("Cached Files - unable to get md5 hash (%s)", e2.getMessage());
            }
        }
        return null;
    }

    private static class DownloadFileTask implements Runnable {
        private final RemoteDownloadBlock callback;
        private final int connectionTimeout;
        private final String directory;
        private final int readTimeout;
        private final String url;

        private DownloadFileTask(String str, RemoteDownloadBlock remoteDownloadBlock, int i, int i2, String str2) {
            this.url = str;
            this.callback = remoteDownloadBlock;
            this.connectionTimeout = i;
            this.readTimeout = i2;
            this.directory = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.text.SimpleDateFormat] */
        /* JADX WARN: Type inference failed for: r4v10, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v11, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v12, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v19, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v28 */
        /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v31 */
        /* JADX WARN: Type inference failed for: r4v32 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r4v9, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r6v1, types: [int] */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.String] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            FileOutputStream fileOutputStream;
            String str = this.url;
            ?? r2 = 0;
            r2 = 0;
            if (str == null) {
                LegacyStaticMethods.logDebugFormat("Cached Files - url is null and cannot be cached", new Object[0]);
                RemoteDownloadBlock remoteDownloadBlock = this.callback;
                if (remoteDownloadBlock != null) {
                    remoteDownloadBlock.call(false, null);
                    return;
                }
                return;
            }
            if (!LegacyRemoteDownload.stringIsUrl(str)) {
                LegacyStaticMethods.logDebugFormat("Cached Files - given url is not valid and cannot be cached (\"%s\")", this.url);
                RemoteDownloadBlock remoteDownloadBlock2 = this.callback;
                if (remoteDownloadBlock2 != null) {
                    remoteDownloadBlock2.call(false, null);
                    return;
                }
                return;
            }
            File fileForCachedURL = LegacyRemoteDownload.getFileForCachedURL(this.url, this.directory);
            ?? CreateRFC2822Formatter = LegacyRemoteDownload.createRFC2822Formatter();
            ?? RequestConnect = requestConnect(this.url);
            if (RequestConnect == 0) {
                RemoteDownloadBlock remoteDownloadBlock3 = this.callback;
                if (remoteDownloadBlock3 != null) {
                    remoteDownloadBlock3.call(false, null);
                    return;
                }
                return;
            }
            RequestConnect.setConnectTimeout(this.connectionTimeout);
            ?? HexToString = this.readTimeout;
            RequestConnect.setReadTimeout(HexToString);
            if (fileForCachedURL != null) {
                HexToString = LegacyStaticMethods.hexToString(LegacyRemoteDownload.getEtagOfFile(fileForCachedURL.getPath()));
                Long lValueOf = Long.valueOf(LegacyRemoteDownload.getLastModifiedOfFile(fileForCachedURL.getPath()));
                if (lValueOf.longValue() != 0) {
                    CreateRFC2822Formatter = CreateRFC2822Formatter;
                    String str2 = CreateRFC2822Formatter.format(lValueOf);
                    RequestConnect.setRequestProperty("If-Modified-Since", str2);
                    CreateRFC2822Formatter = str2;
                }
                if (HexToString != 0) {
                    CreateRFC2822Formatter = "If-None-Match";
                    RequestConnect.setRequestProperty("If-None-Match", HexToString);
                }
            }
            try {
                try {
                    RequestConnect.connect();
                    if (RequestConnect.getResponseCode() == 304) {
                        LegacyStaticMethods.logDebugFormat("Cached Files - File has not been modified since last download. (%s)", this.url);
                        RemoteDownloadBlock remoteDownloadBlock4 = this.callback;
                        if (remoteDownloadBlock4 != null) {
                            remoteDownloadBlock4.call(false, fileForCachedURL);
                        }
                        try {
                            RequestConnect.disconnect();
                            return;
                        } catch (IOException e) {
                            LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e.getLocalizedMessage());
                            return;
                        }
                    }
                    if (RequestConnect.getResponseCode() == 404) {
                        LegacyStaticMethods.logDebugFormat("Cached Files - File not found. (%s)", this.url);
                        RemoteDownloadBlock remoteDownloadBlock5 = this.callback;
                        if (remoteDownloadBlock5 != null) {
                            remoteDownloadBlock5.call(false, fileForCachedURL);
                        }
                        try {
                            RequestConnect.disconnect();
                            return;
                        } catch (IOException e2) {
                            LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e2.getLocalizedMessage());
                            return;
                        }
                    }
                    if (RequestConnect.getResponseCode() != 200) {
                        LegacyStaticMethods.logWarningFormat("Cached Files - File could not be downloaded from URL (%s) Response: (%d) Message: (%s)", this.url, Integer.valueOf(RequestConnect.getResponseCode()), RequestConnect.getResponseMessage());
                        RemoteDownloadBlock remoteDownloadBlock6 = this.callback;
                        if (remoteDownloadBlock6 != null) {
                            remoteDownloadBlock6.call(false, fileForCachedURL);
                        }
                        try {
                            RequestConnect.disconnect();
                            return;
                        } catch (IOException e3) {
                            LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e3.getLocalizedMessage());
                            return;
                        }
                    }
                    if (fileForCachedURL != null) {
                        LegacyRemoteDownload.deleteCachedDataForURL(this.url, this.directory);
                    }
                    Date date = new Date(RequestConnect.getLastModified());
                    String headerField = RequestConnect.getHeaderField("ETag");
                    if (headerField != null) {
                        headerField = LegacyStaticMethods.getHexString(headerField);
                    }
                    File newCachedFile = LegacyRemoteDownload.getNewCachedFile(this.url, date, headerField, this.directory);
                    if (newCachedFile == null) {
                        RemoteDownloadBlock remoteDownloadBlock7 = this.callback;
                        if (remoteDownloadBlock7 != null) {
                            remoteDownloadBlock7.call(false, null);
                        }
                        try {
                            RequestConnect.disconnect();
                            return;
                        } catch (IOException e4) {
                            LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e4.getLocalizedMessage());
                            return;
                        }
                    }
                    CreateRFC2822Formatter = RequestConnect.getInputStream();
                    try {
                        fileOutputStream = new FileOutputStream(newCachedFile);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = CreateRFC2822Formatter.read(bArr);
                                if (i == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i);
                                }
                            }
                            LegacyStaticMethods.logDebugFormat("Cached Files - Caching successful (%s)", this.url);
                            RemoteDownloadBlock remoteDownloadBlock8 = this.callback;
                            if (remoteDownloadBlock8 != null) {
                                remoteDownloadBlock8.call(true, newCachedFile);
                            }
                            try {
                                fileOutputStream.close();
                                if (CreateRFC2822Formatter != 0) {
                                    CreateRFC2822Formatter.close();
                                }
                                RequestConnect.disconnect();
                            } catch (IOException e5) {
                                LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e5.getLocalizedMessage());
                            }
                        } catch (Error e6) {
                            e = e6;
                            LegacyStaticMethods.logWarningFormat("Cached Files - Unexpected error while attempting to get remote file (%s)", e.getLocalizedMessage());
                            RemoteDownloadBlock remoteDownloadBlock9 = this.callback;
                            if (remoteDownloadBlock9 != null) {
                                remoteDownloadBlock9.call(false, null);
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e7) {
                                    LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e7.getLocalizedMessage());
                                    return;
                                }
                            }
                            if (CreateRFC2822Formatter != 0) {
                                CreateRFC2822Formatter.close();
                            }
                            RequestConnect.disconnect();
                        } catch (SocketTimeoutException unused) {
                            LegacyStaticMethods.logWarningFormat("Cached Files - Timed out making request (%s)", this.url);
                            RemoteDownloadBlock remoteDownloadBlock10 = this.callback;
                            if (remoteDownloadBlock10 != null) {
                                remoteDownloadBlock10.call(false, null);
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e8) {
                                    LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e8.getLocalizedMessage());
                                    return;
                                }
                            }
                            if (CreateRFC2822Formatter != 0) {
                                CreateRFC2822Formatter.close();
                            }
                            RequestConnect.disconnect();
                        } catch (IOException e9) {
                            e = e9;
                            LegacyStaticMethods.logWarningFormat("Cached Files - IOException while making request (%s)", e.getLocalizedMessage());
                            RemoteDownloadBlock remoteDownloadBlock11 = this.callback;
                            if (remoteDownloadBlock11 != null) {
                                remoteDownloadBlock11.call(false, null);
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e10) {
                                    LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e10.getLocalizedMessage());
                                    return;
                                }
                            }
                            if (CreateRFC2822Formatter != 0) {
                                CreateRFC2822Formatter.close();
                            }
                            RequestConnect.disconnect();
                        } catch (Exception e11) {
                            e = e11;
                            LegacyStaticMethods.logWarningFormat("Cached Files - Unexpected exception while attempting to get remote file (%s)", e.getLocalizedMessage());
                            RemoteDownloadBlock remoteDownloadBlock12 = this.callback;
                            if (remoteDownloadBlock12 != null) {
                                remoteDownloadBlock12.call(false, null);
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e12) {
                                    LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e12.getLocalizedMessage());
                                    return;
                                }
                            }
                            if (CreateRFC2822Formatter != 0) {
                                CreateRFC2822Formatter.close();
                            }
                            RequestConnect.disconnect();
                        }
                    } catch (SocketTimeoutException unused2) {
                        fileOutputStream = null;
                    } catch (IOException e13) {
                        e = e13;
                        fileOutputStream = null;
                    } catch (Error e14) {
                        e = e14;
                        fileOutputStream = null;
                    } catch (Exception e15) {
                        e = e15;
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e16) {
                                LegacyStaticMethods.logWarningFormat("Cached Files - Exception while attempting to close streams (%s)", e16.getLocalizedMessage());
                                throw th;
                            }
                        }
                        if (CreateRFC2822Formatter != 0) {
                            CreateRFC2822Formatter.close();
                        }
                        RequestConnect.disconnect();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r2 = HexToString;
                }
            } catch (SocketTimeoutException unused3) {
                CreateRFC2822Formatter = 0;
                fileOutputStream = null;
            } catch (IOException e17) {
                e = e17;
                CreateRFC2822Formatter = 0;
                fileOutputStream = null;
            } catch (Error e18) {
                e = e18;
                CreateRFC2822Formatter = 0;
                fileOutputStream = null;
            } catch (Exception e19) {
                e = e19;
                CreateRFC2822Formatter = 0;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                CreateRFC2822Formatter = 0;
            }
        }

        protected static HttpURLConnection requestConnect(String str) {
            try {
                return (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
            } catch (Exception e) {
                LegacyStaticMethods.logErrorFormat("Cached Files - Exception opening URL(%s)", e.getLocalizedMessage());
                return null;
            }
        }
    }
}
