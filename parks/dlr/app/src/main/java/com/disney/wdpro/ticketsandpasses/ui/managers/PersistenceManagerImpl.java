package com.disney.wdpro.ticketsandpasses.ui.managers;

import android.content.Context;
import android.os.Environment;
import com.disney.wdpro.commons.m;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;
import javax.inject.Inject;
import okio.BufferedSource;
import okio.a0;
import okio.g0;
import okio.j;
import okio.k;
import okio.o0;
import okio.q0;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Instrumented
public class PersistenceManagerImpl implements PersistenceManager {
    private static final String BIN = ".bin";
    private static final String DISK_CACHE_SUBDIR = "entitlements";
    private static final String FLUTTER_ENTITLEMENTS_DIR = ".tnp_entitlements";
    private static final String FLUTTER_ENTITLEMENTS_FILE_SUFFIX = "_tnp";
    private static final Pattern FLUTTER_GUEST_ID_SANITIZER = Pattern.compile("[^\\w\\-.]");
    private static final String TEMP = ".tmp";
    private final CalendarDataManager calendarDataManager;
    private final Context context;
    private String currentSwid;
    private String currentSwidKey;
    private final g0 path;
    private final Object lock = new Object();
    private final k fileSystem = k.SYSTEM;
    private final Gson gson = new GsonBuilder().registerTypeAdapterFactory(new OptionalTypeAdapterFactory()).create();

    private class InitFileSystem extends m<g0, Void, Void> {
        private InitFileSystem() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public Void doInBackground(g0... g0VarArr) {
            synchronized (PersistenceManagerImpl.this.lock) {
                try {
                    PersistenceManagerImpl.this.fileSystem.createDirectories(g0VarArr[0]);
                } catch (IOException unused) {
                }
            }
            return null;
        }
    }

    class WriteFileCacheTask extends m<Object, Void, Void> {
        WriteFileCacheTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public Void doInBackground(Object... objArr) {
            PersistenceManagerImpl.this.putEntitlementsDataToFileSystem(String.valueOf(objArr[0]), (EntitlementsDataEvent) objArr[1]);
            return null;
        }
    }

    @Inject
    PersistenceManagerImpl(Context context, CalendarDataManager calendarDataManager) {
        this.context = context.getApplicationContext();
        this.calendarDataManager = calendarDataManager;
        g0 g0VarC = g0.c(getDiskCacheDir(context, DISK_CACHE_SUBDIR));
        this.path = g0VarC;
        new InitFileSystem().execute(new g0[]{g0VarC});
    }

    private static String buildFlutterCacheFileName(String str) {
        return sanitizeFlutterGuestId(str == null ? "" : str.trim()) + FLUTTER_ENTITLEMENTS_FILE_SUFFIX;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static File getDiskCacheDir(Context context, String str) {
        String path;
        File externalCacheDir = context.getExternalCacheDir();
        File cacheDir = context.getCacheDir();
        if (isExternalStorageWritable()) {
            if (externalCacheDir != null) {
                path = externalCacheDir.getPath();
            } else {
                path = DISK_CACHE_SUBDIR;
            }
        } else if (cacheDir != null) {
            path = cacheDir.getPath();
        } else {
            path = DISK_CACHE_SUBDIR;
        }
        return new File(path + File.separator + str);
    }

    private EntitlementsDataEvent getEntitlementsDataEventFromFileSystem(String str) {
        synchronized (this.lock) {
            String hashedKey = getHashedKey(str);
            g0 g0VarK = this.path.k(hashedKey + BIN);
            try {
                j jVarMetadata = this.fileSystem.metadata(g0VarK);
                BufferedSource bufferedSourceC = a0.c(this.fileSystem.source(g0VarK));
                if (jVarMetadata.d() != null && jVarMetadata.d().longValue() > 0) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(bufferedSourceC.e2());
                    EntitlementsDataEvent entitlementsDataEvent = (EntitlementsDataEvent) objectInputStream.readObject();
                    objectInputStream.close();
                    return entitlementsDataEvent;
                }
                resetFileSystem();
                return null;
            } catch (IOException e) {
                e.getMessage();
                return null;
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    private g0 getFlutterCachePath(String str) {
        return g0.c(new File(new File(this.context.getFilesDir(), FLUTTER_ENTITLEMENTS_DIR), buildFlutterCacheFileName(str)));
    }

    private String getHashedKey(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str;
        }
    }

    private List<String> getSwidCandidates(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strTrim = str.trim();
        linkedHashSet.add(strTrim);
        String strReplace = strTrim.replace("{", "").replace("}", "");
        linkedHashSet.add(strReplace);
        linkedHashSet.add(strReplace.toLowerCase());
        linkedHashSet.add(strReplace.replace(LocationModel.DELIMITER, "_"));
        return new ArrayList(linkedHashSet);
    }

    private static boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* JADX WARN: Code duplicated, block: B:52:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private ListOfEntitlementsResponse parseFlutterEntitlementsFile(String str) throws Throwable {
        BufferedSource bufferedSourceC;
        q0 flutterCachePath = getFlutterCachePath(str);
        q0 q0Var = null;
        try {
            try {
                if (!this.fileSystem.exists(flutterCachePath)) {
                    return null;
                }
                bufferedSourceC = a0.c(this.fileSystem.source(flutterCachePath));
                try {
                    String strQ0 = bufferedSourceC.q0();
                    if (y.b(strQ0)) {
                        try {
                            bufferedSourceC.close();
                            return null;
                        } catch (IOException e) {
                            e.getMessage();
                            return null;
                        }
                    }
                    Gson gson = this.gson;
                    ListOfEntitlementsResponse listOfEntitlementsResponse = (ListOfEntitlementsResponse) (gson == null ? gson.fromJson(strQ0, ListOfEntitlementsResponse.class) : GsonInstrumentation.fromJson(gson, strQ0, ListOfEntitlementsResponse.class));
                    try {
                        bufferedSourceC.close();
                        return listOfEntitlementsResponse;
                    } catch (IOException e2) {
                        e2.getMessage();
                        return listOfEntitlementsResponse;
                    }
                } catch (IOException | JsonSyntaxException e3) {
                    e = e3;
                }
            } catch (Throwable th) {
                th = th;
                q0Var = flutterCachePath;
                if (q0Var != null) {
                    try {
                        q0Var.close();
                    } catch (IOException e4) {
                        e4.getMessage();
                    }
                }
                throw th;
            }
        } catch (IOException | JsonSyntaxException e5) {
            e = e5;
            bufferedSourceC = null;
        } catch (Throwable th2) {
            th = th2;
            if (q0Var != null) {
                q0Var.close();
            }
            throw th;
        }
        e.getMessage();
        if (bufferedSourceC != null) {
            try {
                bufferedSourceC.close();
            } catch (IOException e6) {
                e6.getMessage();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putEntitlementsDataToFileSystem(String str, EntitlementsDataEvent entitlementsDataEvent) {
        ObjectOutputStream objectOutputStream;
        synchronized (this.lock) {
            String hashedKey = getHashedKey(str);
            g0 g0VarK = this.path.k(hashedKey + BIN);
            g0 g0VarK2 = this.path.k(hashedKey + TEMP);
            o0 o0Var = null;
            try {
                try {
                    this.fileSystem.delete(g0VarK2, false);
                    o0 o0VarB = a0.b(this.fileSystem.sink(g0VarK2, false));
                    try {
                        objectOutputStream = new ObjectOutputStream(o0VarB.d2());
                        try {
                            objectOutputStream.writeObject(entitlementsDataEvent);
                            objectOutputStream.close();
                            o0VarB.close();
                            this.fileSystem.delete(g0VarK);
                            this.fileSystem.atomicMove(g0VarK2, g0VarK);
                            try {
                                o0VarB.close();
                            } catch (IOException unused) {
                            }
                        } catch (IOException e) {
                            e = e;
                            o0Var = o0VarB;
                            e.getMessage();
                            if (o0Var != null) {
                                try {
                                    o0Var.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (objectOutputStream != null) {
                            }
                        } catch (ConcurrentModificationException e2) {
                            e = e2;
                            o0Var = o0VarB;
                            e.getMessage();
                            if (o0Var != null) {
                                try {
                                    o0Var.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (objectOutputStream != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            o0Var = o0VarB;
                            if (o0Var != null) {
                                try {
                                    o0Var.close();
                                } catch (IOException unused4) {
                                }
                            }
                            if (objectOutputStream == null) {
                                throw th;
                            }
                            try {
                                objectOutputStream.close();
                                throw th;
                            } catch (IOException unused5) {
                                throw th;
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        objectOutputStream = null;
                    } catch (ConcurrentModificationException e4) {
                        e = e4;
                        objectOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e5) {
                e = e5;
                objectOutputStream = null;
            } catch (ConcurrentModificationException e6) {
                e = e6;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                objectOutputStream = null;
            }
            try {
                objectOutputStream.close();
            } catch (IOException unused6) {
            }
        }
    }

    private void resetFileSystem() throws IOException {
        synchronized (this.lock) {
            try {
                if (this.fileSystem.exists(this.path)) {
                    this.fileSystem.deleteRecursively(this.path, false);
                }
                this.fileSystem.createDirectories(this.path);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String sanitizeFlutterGuestId(String str) {
        return FLUTTER_GUEST_ID_SANITIZER.matcher(str).replaceAll("_");
    }

    private void updateSwidKey(String str) {
        String str2 = this.currentSwid;
        if (str2 == null || !str.equals(str2)) {
            this.currentSwidKey = str.toLowerCase().replaceAll("[^a-z0-9]", "");
            try {
                resetFileSystem();
            } catch (IOException e) {
                e.getMessage();
            }
        }
        this.currentSwid = str;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManager
    public EntitlementsDataEvent retrieveEntitlementsFromDisk(String str) {
        updateSwidKey(str);
        synchronized (this.lock) {
            try {
                EntitlementsDataEvent entitlementsDataEventFromFileSystem = getEntitlementsDataEventFromFileSystem(this.currentSwidKey);
                if (entitlementsDataEventFromFileSystem == null || entitlementsDataEventFromFileSystem.getListOfEntitlementsResponse() == null) {
                    return null;
                }
                if (entitlementsDataEventFromFileSystem.containsCalendars()) {
                    this.calendarDataManager.calculateBlockoutDateRanges(entitlementsDataEventFromFileSystem.getListOfEntitlementsResponse().getBlockoutDates(), entitlementsDataEventFromFileSystem.getListOfEntitlementsResponse().getBlockoutEndDates());
                    this.calendarDataManager.setStaticCalendarLinks(entitlementsDataEventFromFileSystem.getListOfEntitlementsResponse().getFeatures());
                }
                return new EntitlementsDataEvent.Builder().setEntitlements(entitlementsDataEventFromFileSystem.getEntitlements()).setCalendarData(this.calendarDataManager.getCalendarDataInstance()).setIsContentComplete(entitlementsDataEventFromFileSystem.isContentComplete()).setIsOfflineCopy(entitlementsDataEventFromFileSystem.isOfflineCopy()).setOfflineCopyStamp(entitlementsDataEventFromFileSystem.getOfflineCopyTimeStamp()).setHideErrorBanner(entitlementsDataEventFromFileSystem.isHideErrorBanner()).setListOfEntitlementsResponse(entitlementsDataEventFromFileSystem.getListOfEntitlementsResponse()).build();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManager
    public ListOfEntitlementsResponse retrieveEntitlementsFromFlutterDisk(String str) throws Throwable {
        if (y.b(str)) {
            return null;
        }
        ListOfEntitlementsResponse flutterEntitlementsFile = parseFlutterEntitlementsFile(str);
        if (flutterEntitlementsFile != null) {
            return flutterEntitlementsFile;
        }
        Iterator<String> it = getSwidCandidates(str).iterator();
        while (it.hasNext()) {
            ListOfEntitlementsResponse flutterEntitlementsFile2 = parseFlutterEntitlementsFile(it.next());
            if (flutterEntitlementsFile2 != null) {
                return flutterEntitlementsFile2;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManager
    public void writeEntitlementsToDisk(String str, EntitlementsDataEvent entitlementsDataEvent) {
        updateSwidKey(str);
        new WriteFileCacheTask().execute(new Object[]{this.currentSwidKey, entitlementsDataEvent});
    }
}
