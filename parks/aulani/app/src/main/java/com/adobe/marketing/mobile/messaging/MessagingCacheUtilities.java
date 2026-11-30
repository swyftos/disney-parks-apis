package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class MessagingCacheUtilities {
    private static final String SELF_TAG = "MessagingCacheUtilities";
    private final String METADATA_KEY_PATH_TO_FILE = "pathToFile";
    private final Map<String, String> assetMap = new HashMap();
    private final CacheService cacheService = ServiceProvider.getInstance().getCacheService();
    private final String assetCacheLocation = InternalMessagingUtils.getAssetCacheLocation();

    boolean arePropositionsCached() {
        return this.cacheService.get("messaging", "propositions") != null;
    }

    void clearCachedData() {
        this.cacheService.remove("messaging", "propositions");
        this.cacheService.remove("messaging", "images");
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "In-app messaging %s and %s caches have been deleted.", "propositions", "images");
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    Map<Surface, List<Proposition>> getCachedPropositions() throws Throwable {
        ?? r7;
        ObjectInputStream objectInputStream;
        boolean zIsEmpty;
        CacheResult cacheResult = this.cacheService.get("messaging", "propositions");
        ?? r3 = 0;
        if (cacheResult == null) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to find a cached proposition.", new Object[0]);
            return null;
        }
        Map<String, String> metadata = cacheResult.getMetadata();
        if (metadata != null && !(zIsEmpty = metadata.isEmpty())) {
            r7 = zIsEmpty;
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Loading cached proposition from (%s)", metadata.get("pathToFile"));
            r7 = "Loading cached proposition from (%s)";
        }
        r7 = zIsEmpty;
        Map<Surface, List<Proposition>> map = new HashMap<>();
        try {
            try {
                objectInputStream = new ObjectInputStream(cacheResult.getData());
                try {
                    Object object = objectInputStream.readObject();
                    if (object == null) {
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to read cached data into an object.", new Object[0]);
                        try {
                            objectInputStream.close();
                            return null;
                        } catch (IOException e) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e.getMessage());
                            return null;
                        }
                    }
                    try {
                        Object obj = ((List) ((Map.Entry) ((Map) object).entrySet().iterator().next()).getValue()).get(0);
                        if (obj instanceof Proposition) {
                            map = (Map) object;
                        } else if (obj instanceof PropositionPayload) {
                            for (Map.Entry entry : ((Map) object).entrySet()) {
                                map.put((Surface) entry.getKey(), convertToPropositions((List) entry.getValue()));
                            }
                        }
                        try {
                            objectInputStream.close();
                            return map;
                        } catch (IOException e2) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e2.getMessage());
                            return map;
                        }
                    } catch (NoSuchElementException unused) {
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to retrieve first element of cached data list.", new Object[0]);
                        try {
                            objectInputStream.close();
                        } catch (IOException e3) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e3.getMessage());
                        }
                        return null;
                    }
                } catch (IOException e4) {
                    e = e4;
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when reading from the cached file: %s", e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e5) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e5.getMessage());
                        }
                    }
                    return null;
                } catch (ClassNotFoundException e6) {
                    e = e6;
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Class not found: %s", e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e7) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e7.getMessage());
                        }
                    }
                    return null;
                } catch (NullPointerException e8) {
                    e = e8;
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when retrieving the cached proposition file: %s", e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e9) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e9.getMessage());
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r3 = r7;
                if (r3 != 0) {
                    try {
                        r3.close();
                    } catch (IOException e10) {
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing the FileInputStream: %s", e10.getMessage());
                    }
                }
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            objectInputStream = null;
        } catch (ClassNotFoundException e12) {
            e = e12;
            objectInputStream = null;
        } catch (NullPointerException e13) {
            e = e13;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe A[Catch: IOException -> 0x00fa, TryCatch #0 {IOException -> 0x00fa, blocks: (B:61:0x00f6, B:65:0x00fe, B:67:0x0103), top: B:71:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103 A[Catch: IOException -> 0x00fa, TRY_LEAVE, TryCatch #0 {IOException -> 0x00fa, blocks: (B:61:0x00f6, B:65:0x00fe, B:67:0x0103), top: B:71:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    void cachePropositions(Map<Surface, List<Proposition>> map, List<Surface> list) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Map<Surface, List<Proposition>> cachedPropositions = getCachedPropositions();
        if (cachedPropositions == null) {
            cachedPropositions = new HashMap<>();
        }
        cachedPropositions.putAll(map);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Surface, List<Proposition>> entry : cachedPropositions.entrySet()) {
            if (list.contains(entry.getKey())) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            cachedPropositions.remove((Surface) it.next());
        }
        HashMap map2 = new HashMap(cachedPropositions);
        if (MapUtils.isNullOrEmpty(map2)) {
            this.cacheService.remove("messaging", "propositions");
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "In-app messaging cache has been deleted.", new Object[0]);
            return;
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Creating new cached propositions", new Object[0]);
        ObjectOutputStream objectOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeObject(map2);
                    objectOutputStream2.flush();
                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    try {
                        this.cacheService.set("messaging", "propositions", new CacheEntry(byteArrayInputStream, CacheExpiry.never(), null));
                        try {
                            objectOutputStream2.close();
                            byteArrayOutputStream.close();
                            byteArrayInputStream.close();
                        } catch (IOException e) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to close the ObjectOutputStream (%s) ", e);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        objectOutputStream = objectOutputStream2;
                        try {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException while attempting to write remote file (%s)", e);
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (IOException e3) {
                                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to close the ObjectOutputStream (%s) ", e3);
                                    return;
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    if (byteArrayInputStream != null) {
                                        byteArrayInputStream.close();
                                    }
                                } catch (IOException e4) {
                                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to close the ObjectOutputStream (%s) ", e4);
                                    throw th;
                                }
                            } else {
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = objectOutputStream2;
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } else {
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    byteArrayInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayInputStream = null;
                }
            } catch (IOException e6) {
                e = e6;
                byteArrayInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (IOException e7) {
            e = e7;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        }
    }

    private List<Proposition> convertToPropositions(List<PropositionPayload> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (PropositionPayload propositionPayload : list) {
                for (PayloadItem payloadItem : propositionPayload.items) {
                    arrayList2.add(new PropositionItem(payloadItem.id, SchemaType.fromString(payloadItem.schema), payloadItem.data));
                }
                arrayList.add(new Proposition(propositionPayload.propositionInfo.id, propositionPayload.propositionInfo.scope, propositionPayload.propositionInfo.scopeDetails, arrayList2));
            }
            return arrayList;
        } catch (MessageRequiredFieldMissingException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred creating Proposition: %s", e.getLocalizedMessage());
            return arrayList;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<Surface, List<Proposition>> getCachedPropositionsForKey(String str, String str2) throws Throwable {
        ObjectInputStream objectInputStream;
        CacheResult cacheResult = this.cacheService.get("messaging", str);
        ObjectInputStream objectInputStream2 = 0;
        try {
            if (cacheResult == null) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, str2, new Object[0]);
                return null;
            }
            try {
                objectInputStream = new ObjectInputStream(cacheResult.getData());
                try {
                    Object object = objectInputStream.readObject();
                    if (object == null) {
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to read cached data into an object for key: %s", str);
                        try {
                            objectInputStream.close();
                            return null;
                        } catch (IOException e) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing ObjectInputStream for key %s: %s", str, e.getMessage());
                            return null;
                        }
                    }
                    if (object instanceof Map) {
                        Map<Surface, List<Proposition>> map = (Map) object;
                        try {
                            objectInputStream.close();
                            return map;
                        } catch (IOException e2) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing ObjectInputStream for key %s: %s", str, e2.getMessage());
                            return map;
                        }
                    }
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Cached data for key %s is not in the expected format.", str);
                    try {
                        objectInputStream.close();
                        return null;
                    } catch (IOException e3) {
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing ObjectInputStream for key %s: %s", str, e3.getMessage());
                        return null;
                    }
                } catch (IOException e4) {
                    e = e4;
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when reading cached data for key %s: %s", str, e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e5) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing ObjectInputStream for key %s: %s", str, e5.getMessage());
                        }
                    }
                    return null;
                } catch (ClassNotFoundException e6) {
                    e = e6;
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Class not found when reading cached data for key %s: %s", str, e.getMessage());
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e7) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing ObjectInputStream for key %s: %s", str, e7.getMessage());
                        }
                    }
                    return null;
                }
            } catch (IOException e8) {
                e = e8;
                objectInputStream = null;
            } catch (ClassNotFoundException e9) {
                e = e9;
                objectInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (objectInputStream2 != 0) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException e10) {
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception occurred when closing ObjectInputStream for key %s: %s", str, e10.getMessage());
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            objectInputStream2 = str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ea A[Catch: IOException -> 0x00e6, TryCatch #6 {IOException -> 0x00e6, blocks: (B:57:0x00e2, B:61:0x00ea, B:63:0x00ef), top: B:71:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ef A[Catch: IOException -> 0x00e6, TRY_LEAVE, TryCatch #6 {IOException -> 0x00e6, blocks: (B:57:0x00e2, B:61:0x00ea, B:63:0x00ef), top: B:71:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void cachePropositionsForKey(String str, Map<Surface, List<Proposition>> map, List<Surface> list, String str2) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Map<Surface, List<Proposition>> cachedPropositionsForKey = getCachedPropositionsForKey(str, str2 + " - no existing cache found.");
        if (cachedPropositionsForKey == null) {
            cachedPropositionsForKey = new HashMap<>();
        }
        cachedPropositionsForKey.putAll(map);
        if (!MessagingUtils.isNullOrEmpty(list)) {
            Iterator<Surface> it = list.iterator();
            while (it.hasNext()) {
                cachedPropositionsForKey.remove(it.next());
            }
        }
        HashMap map2 = new HashMap(cachedPropositionsForKey);
        if (MapUtils.isNullOrEmpty(map2)) {
            this.cacheService.remove("messaging", str);
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "%s cache has been deleted.", str2);
            return;
        }
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Creating new cached %s propositions", str2);
        ObjectOutputStream objectOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeObject(map2);
                    objectOutputStream2.flush();
                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    try {
                        this.cacheService.set("messaging", str, new CacheEntry(byteArrayInputStream, CacheExpiry.never(), null));
                        try {
                            objectOutputStream2.close();
                            byteArrayOutputStream.close();
                            byteArrayInputStream.close();
                        } catch (IOException e) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to close streams for %s cache (%s)", str2, e);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        objectOutputStream = objectOutputStream2;
                        try {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException while attempting to write %s cache (%s)", str2, e);
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (IOException e3) {
                                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to close streams for %s cache (%s)", str2, e3);
                                    return;
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    if (byteArrayInputStream != null) {
                                        byteArrayInputStream.close();
                                    }
                                } catch (IOException e4) {
                                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to close streams for %s cache (%s)", str2, e4);
                                    throw th;
                                }
                            } else {
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = objectOutputStream2;
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        } else {
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    byteArrayInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayInputStream = null;
                }
            } catch (IOException e6) {
                e = e6;
                byteArrayInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (IOException e7) {
            e = e7;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        }
    }

    Map<Surface, List<Proposition>> getCachedContentCardPropositions() {
        return getCachedPropositionsForKey("contentCardPropositions", "Unable to find cached content card propositions.");
    }

    void cacheContentCardPropositions(Map<Surface, List<Proposition>> map, List<Surface> list) throws Throwable {
        cachePropositionsForKey("contentCardPropositions", map, list, "Content card");
    }

    void clearPersistedContentCardCache() {
        this.cacheService.remove("messaging", "contentCardPropositions");
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Content card proposition cache has been deleted.", new Object[0]);
    }

    void cacheImageAssets(List<String> list) {
        if (StringUtils.isNullOrEmpty(this.assetCacheLocation)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to cache asset, the asset cache location is not available.", new Object[0]);
            return;
        }
        if (this.cacheService == null) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to cache asset, the cache manager is not available.", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!MessagingUtils.isNullOrEmpty(list)) {
            for (String str : list) {
                if (assetIsDownloadable(str) && !arrayList.contains(str)) {
                    arrayList.add(str);
                    this.assetMap.put(str, this.assetCacheLocation);
                }
            }
        }
        new MessageAssetDownloader(arrayList).downloadAssetCollection();
    }

    private boolean assetIsDownloadable(String str) {
        if (UrlUtils.isValidUrl(str)) {
            return str.startsWith("http") || str.startsWith("https");
        }
        return false;
    }

    Map<String, String> getAssetsMap() {
        return this.assetMap;
    }
}
