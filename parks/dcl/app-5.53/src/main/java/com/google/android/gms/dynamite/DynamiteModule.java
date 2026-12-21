package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@KeepForSdk
@Instrumented
public final class DynamiteModule {

    @KeepForSdk
    public static final int LOCAL = -1;

    @KeepForSdk
    public static final int NONE = 0;

    @KeepForSdk
    public static final int NO_SELECTION = 0;

    @KeepForSdk
    public static final int REMOTE = 1;
    private static Boolean zzb = null;
    private static String zzc = null;
    private static boolean zzd = false;
    private static int zze = -1;
    private static Boolean zzf;
    private static zzq zzk;
    private static zzr zzl;
    private final Context zzj;
    private static final ThreadLocal zzg = new ThreadLocal();
    private static final ThreadLocal zzh = new zzd();
    private static final VersionPolicy.IVersions zzi = new zze();

    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = new zzf();

    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = new zzg();

    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();

    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();

    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();

    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
    public static final VersionPolicy zza = new zzl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    @KeepForSdk
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, zzp zzpVar) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, zzp zzpVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
        @KeepForSdk
        public interface IVersions {
            int zza(Context context, String str);

            int zzb(Context context, String str, boolean z) throws LoadingException;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
        @KeepForSdk
        public static class SelectionResult {

            @KeepForSdk
            public int localVersion = 0;

            @KeepForSdk
            public int remoteVersion = 0;

            @KeepForSdk
            public int selection = 0;
        }

        @KeepForSdk
        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzj = context;
    }

    @KeepForSdk
    public static int getLocalVersion(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            LogInstrumentation.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            LogInstrumentation.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e) {
            LogInstrumentation.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    @KeepForSdk
    public static int getRemoteVersion(Context context, String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f8 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0201 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:112:0x020a A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0215 A[Catch: all -> 0x0213, TRY_ENTER, TryCatch #1 {, blocks: (B:37:0x00ac, B:39:0x00b2, B:40:0x00b4, B:116:0x0215, B:117:0x021d), top: B:164:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:143:0x028e A[Catch: all -> 0x007f, TryCatch #9 {all -> 0x007f, blocks: (B:9:0x004b, B:13:0x0079, B:20:0x0085, B:23:0x008b, B:34:0x00a7, B:120:0x0220, B:121:0x022b, B:124:0x022e, B:125:0x022f, B:126:0x0237, B:143:0x028e, B:144:0x02a5, B:127:0x0238, B:129:0x0256, B:131:0x0265, B:141:0x0285, B:142:0x028d, B:145:0x02a6, B:146:0x02d6), top: B:172:0x004b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x008b A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #9 {all -> 0x007f, blocks: (B:9:0x004b, B:13:0x0079, B:20:0x0085, B:23:0x008b, B:34:0x00a7, B:120:0x0220, B:121:0x022b, B:124:0x022e, B:125:0x022f, B:126:0x0237, B:143:0x028e, B:144:0x02a5, B:127:0x0238, B:129:0x0256, B:131:0x0265, B:141:0x0285, B:142:0x028d, B:145:0x02a6, B:146:0x02d6), top: B:172:0x004b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[Catch: all -> 0x0213, TryCatch #1 {, blocks: (B:37:0x00ac, B:39:0x00b2, B:40:0x00b4, B:116:0x0215, B:117:0x021d), top: B:164:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00be A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:79:0x015d A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0169 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:86:0x018d A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0194 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:90:0x019c A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01ab A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b6 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01c6 A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01db A[Catch: all -> 0x011c, LoadingException -> 0x011f, RemoteException -> 0x0122, TRY_LEAVE, TryCatch #9 {RemoteException -> 0x0122, LoadingException -> 0x011f, all -> 0x011c, blocks: (B:36:0x00ab, B:42:0x00b7, B:44:0x00be, B:45:0x00de, B:49:0x00e4, B:51:0x00ec, B:53:0x00f0, B:54:0x00fb, B:61:0x0108, B:69:0x0138, B:71:0x0140, B:72:0x0147, B:73:0x0150, B:68:0x0125, B:76:0x0153, B:77:0x0154, B:78:0x015c, B:79:0x015d, B:80:0x0165, B:83:0x0168, B:84:0x0169, B:86:0x018d, B:88:0x0194, B:90:0x019c, B:96:0x01d5, B:98:0x01db, B:108:0x01f8, B:109:0x0200, B:91:0x01ab, B:92:0x01b3, B:94:0x01b6, B:95:0x01c6, B:110:0x0201, B:111:0x0209, B:112:0x020a, B:113:0x0212, B:119:0x021f), top: B:173:0x00ab }] */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x028e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0169, please report this as an issue */
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static DynamiteModule load(Context context, VersionPolicy versionPolicy, String str) throws Throwable {
        long j;
        long j2;
        int i;
        Boolean bool;
        zzq zzqVarZzg;
        int iZze;
        IObjectWrapper iObjectWrapperZzh;
        Object objUnwrap;
        DynamiteModule dynamiteModule;
        zzn zznVar;
        Cursor cursor;
        zzr zzrVar;
        zzn zznVar2;
        boolean z;
        IObjectWrapper iObjectWrapperZze;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        zzp zzpVar = null;
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = zzg;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzh;
        Long l = (Long) threadLocal2.get();
        long jLongValue = l.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzi);
            j2 = 0;
            try {
                int i2 = selectionResultSelectModule.localVersion;
                int i3 = selectionResultSelectModule.remoteVersion;
                StringBuilder sb = new StringBuilder();
                j = jLongValue;
                try {
                    sb.append("Considering local module ");
                    sb.append(str);
                    sb.append(":");
                    sb.append(i2);
                    sb.append(" and remote module ");
                    sb.append(str);
                    sb.append(":");
                    sb.append(i3);
                    LogInstrumentation.i("DynamiteModule", sb.toString());
                    int i4 = selectionResultSelectModule.selection;
                    if (i4 != 0) {
                        if (i4 != -1) {
                            if (i4 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                                if (i4 == -1) {
                                    DynamiteModule dynamiteModuleZzc = zzc(applicationContext, str);
                                    if (j == 0) {
                                        threadLocal2.remove();
                                    } else {
                                        threadLocal2.set(l);
                                    }
                                    cursor2 = zznVar4.zza;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    threadLocal.set(zznVar3);
                                    return dynamiteModuleZzc;
                                }
                                if (i4 == 1) {
                                    throw new LoadingException("VersionPolicy returned invalid code:" + i4, null);
                                }
                                try {
                                    i = selectionResultSelectModule.remoteVersion;
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (zzf(context)) {
                                                throw new LoadingException("Remote loading disabled", null);
                                            }
                                            bool = zzb;
                                        }
                                        if (bool != null) {
                                            throw new LoadingException("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            LogInstrumentation.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                            synchronized (DynamiteModule.class) {
                                                zzrVar = zzl;
                                            }
                                            if (zzrVar != null) {
                                                throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            zznVar2 = (zzn) threadLocal.get();
                                            if (zznVar2 != null || zznVar2.zza == null) {
                                                throw new LoadingException("No result cursor", null);
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor3 = zznVar2.zza;
                                            ObjectWrapper.wrap(null);
                                            synchronized (DynamiteModule.class) {
                                                z = zze >= 2;
                                            }
                                            if (z) {
                                                LogInstrumentation.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                iObjectWrapperZze = zzrVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i, ObjectWrapper.wrap(cursor3));
                                            } else {
                                                LogInstrumentation.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                iObjectWrapperZze = zzrVar.zze(ObjectWrapper.wrap(applicationContext2), str, i, ObjectWrapper.wrap(cursor3));
                                            }
                                            Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze);
                                            if (context2 == null) {
                                                throw new LoadingException("Failed to get module context", zzpVar);
                                            }
                                            dynamiteModule = new DynamiteModule(context2);
                                        } else {
                                            LogInstrumentation.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                            zzqVarZzg = zzg(context);
                                            if (zzqVarZzg != null) {
                                                throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                            }
                                            iZze = zzqVarZzg.zze();
                                            if (iZze >= 3) {
                                                zznVar = (zzn) threadLocal.get();
                                                if (zznVar != null) {
                                                    throw new LoadingException("No cached result cursor holder", null);
                                                }
                                                iObjectWrapperZzh = zzqVarZzg.zzi(ObjectWrapper.wrap(context), str, i, ObjectWrapper.wrap(zznVar.zza));
                                            } else if (iZze == 2) {
                                                LogInstrumentation.w("DynamiteModule", "IDynamite loader version = 2");
                                                iObjectWrapperZzh = zzqVarZzg.zzj(ObjectWrapper.wrap(context), str, i);
                                            } else {
                                                LogInstrumentation.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                iObjectWrapperZzh = zzqVarZzg.zzh(ObjectWrapper.wrap(context), str, i);
                                            }
                                            objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                            if (objUnwrap != null) {
                                                throw new LoadingException("Failed to load remote module.", null);
                                            }
                                            dynamiteModule = new DynamiteModule((Context) objUnwrap);
                                        }
                                        if (j == 0) {
                                            threadLocal2.remove();
                                        } else {
                                            threadLocal2.set(l);
                                        }
                                        cursor = zznVar4.zza;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        threadLocal.set(zznVar3);
                                        return dynamiteModule;
                                    } catch (RemoteException e) {
                                        throw new LoadingException("Failed to load remote module.", e, null);
                                    } catch (LoadingException e2) {
                                        throw e2;
                                    } catch (Throwable th) {
                                        CrashUtils.addDynamiteErrorToDropBox(context, th);
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (LoadingException e3) {
                                    LogInstrumentation.w("DynamiteModule", "Failed to load remote module: " + e3.getMessage());
                                    int i5 = selectionResultSelectModule.localVersion;
                                    if (i5 == 0 || versionPolicy.selectModule(context, str, new zzo(i5, 0)).selection != -1) {
                                        throw new LoadingException("Remote load failed. No local fallback found.", e3, null);
                                    }
                                    DynamiteModule dynamiteModuleZzc2 = zzc(applicationContext, str);
                                    if (j == 0) {
                                        zzh.remove();
                                    } else {
                                        zzh.set(l);
                                    }
                                    Cursor cursor4 = zznVar4.zza;
                                    if (cursor4 != null) {
                                        cursor4.close();
                                    }
                                    zzg.set(zznVar3);
                                    return dynamiteModuleZzc2;
                                }
                            }
                        } else if (selectionResultSelectModule.localVersion != 0) {
                            i4 = -1;
                            if (i4 == 1) {
                            }
                            if (i4 == -1) {
                                DynamiteModule dynamiteModuleZzc3 = zzc(applicationContext, str);
                                if (j == 0) {
                                    threadLocal2.remove();
                                } else {
                                    threadLocal2.set(l);
                                }
                                cursor2 = zznVar4.zza;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(zznVar3);
                                return dynamiteModuleZzc3;
                            }
                            if (i4 == 1) {
                                throw new LoadingException("VersionPolicy returned invalid code:" + i4, null);
                            }
                            i = selectionResultSelectModule.remoteVersion;
                            synchronized (DynamiteModule.class) {
                                if (zzf(context)) {
                                    throw new LoadingException("Remote loading disabled", null);
                                }
                                bool = zzb;
                                if (bool != null) {
                                    throw new LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    LogInstrumentation.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                    synchronized (DynamiteModule.class) {
                                        zzrVar = zzl;
                                        if (zzrVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null) {
                                        }
                                        throw new LoadingException("No result cursor", null);
                                    }
                                }
                                LogInstrumentation.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                zzqVarZzg = zzg(context);
                                if (zzqVarZzg != null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                }
                                iZze = zzqVarZzg.zze();
                                if (iZze >= 3) {
                                    zznVar = (zzn) threadLocal.get();
                                    if (zznVar != null) {
                                        throw new LoadingException("No cached result cursor holder", null);
                                    }
                                    iObjectWrapperZzh = zzqVarZzg.zzi(ObjectWrapper.wrap(context), str, i, ObjectWrapper.wrap(zznVar.zza));
                                } else if (iZze == 2) {
                                    LogInstrumentation.w("DynamiteModule", "IDynamite loader version = 2");
                                    iObjectWrapperZzh = zzqVarZzg.zzj(ObjectWrapper.wrap(context), str, i);
                                } else {
                                    LogInstrumentation.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    iObjectWrapperZzh = zzqVarZzg.zzh(ObjectWrapper.wrap(context), str, i);
                                }
                                objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                if (objUnwrap != null) {
                                    throw new LoadingException("Failed to load remote module.", null);
                                }
                                dynamiteModule = new DynamiteModule((Context) objUnwrap);
                                if (j == 0) {
                                    threadLocal2.remove();
                                } else {
                                    threadLocal2.set(l);
                                }
                                cursor = zznVar4.zza;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                threadLocal.set(zznVar3);
                                return dynamiteModule;
                            }
                        }
                    }
                    throw new LoadingException("No acceptable module " + str + " found. Local version is " + selectionResultSelectModule.localVersion + " and remote version is " + selectionResultSelectModule.remoteVersion + ".", null);
                } catch (Throwable th2) {
                    th = th2;
                    if (j == j2) {
                        zzh.remove();
                    } else {
                        zzh.set(l);
                    }
                    Cursor cursor5 = zznVar4.zza;
                    if (cursor5 != null) {
                        cursor5.close();
                    }
                    zzg.set(zznVar3);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                j = jLongValue;
            }
        } catch (Throwable th4) {
            th = th4;
            j = jLongValue;
            j2 = 0;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:136:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[Catch: all -> 0x0036, TryCatch #5 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:49:0x00a1, B:16:0x003b, B:18:0x0041, B:20:0x0047, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:40:0x0080, B:41:0x0088, B:39:0x0072, B:44:0x008b, B:47:0x008e, B:48:0x0098, B:17:0x003e), top: B:132:0x0026, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0161 A[Catch: all -> 0x00d0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:3:0x0002, B:57:0x00c5, B:59:0x00cb, B:67:0x00f1, B:95:0x0153, B:99:0x0161, B:117:0x01b6, B:118:0x01b9, B:112:0x01ad, B:65:0x00d6, B:120:0x01bb, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:55:0x00c2, B:21:0x0048, B:42:0x0089, B:45:0x008c, B:52:0x00a4, B:56:0x00c4, B:54:0x00a6), top: B:124:0x0002, inners: #7, #8 }] */
    public static int zza(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzb;
                Cursor cursor2 = null;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        zzd(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!zzf(context)) {
                                        return 0;
                                    }
                                    if (zzd) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iZzb = zzb(context, str, z, true);
                                                String str2 = zzc;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderZza = zzb.zza();
                                                    if (classLoaderZza == null) {
                                                        String str3 = zzc;
                                                        Preconditions.checkNotNull(str3);
                                                        classLoaderZza = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    zzd(classLoaderZza);
                                                    declaredField.set(null, classLoaderZza);
                                                    zzb = bool2;
                                                    return iZzb;
                                                }
                                                return iZzb;
                                            } catch (LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                zzb = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        LogInstrumentation.w("DynamiteModule", "Failed to load module via V2: " + e.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzb(context, str, z, false);
                    } catch (LoadingException e2) {
                        LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version: " + e2.getMessage());
                        return 0;
                    }
                }
                zzq zzqVarZzg = zzg(context);
                try {
                    if (zzqVarZzg != null) {
                        try {
                            int iZze = zzqVarZzg.zze();
                            if (iZze >= 3) {
                                zzn zznVar = (zzn) zzg.get();
                                if (zznVar == null || (cursor = zznVar.zza) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzqVarZzg.zzk(ObjectWrapper.wrap(context), str, z, ((Long) zzh.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i = cursor3.getInt(0);
                                                cursor2 = (i <= 0 || !zze(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iZzf = i;
                                            } else {
                                                LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e3) {
                                            remoteException = e3;
                                            cursor2 = cursor3;
                                            LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iZzf = cursor.getInt(0);
                                }
                            } else if (iZze == 2) {
                                LogInstrumentation.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZzf = zzqVarZzg.zzg(ObjectWrapper.wrap(context), str, z);
                            } else {
                                LogInstrumentation.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZzf = zzqVarZzg.zzf(ObjectWrapper.wrap(context), str, z);
                            }
                        } catch (RemoteException e4) {
                            remoteException = e4;
                        }
                    }
                    return iZzf;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            CrashUtils.addDynamiteErrorToDropBox(context, th5);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    private static int zzb(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        ?? r4 = 0;
        try {
            try {
                boolean z3 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) zzh.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z4 = false;
                            int i = cursorQuery.getInt(0);
                            if (i > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        zzc = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            zze = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z3 = false;
                                            }
                                            zzd = z3;
                                            z4 = z3;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (zze(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r3 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i;
                        }
                    } catch (Exception e) {
                        exc = e;
                        if (exc instanceof LoadingException) {
                            throw exc;
                        }
                        throw new LoadingException("V2 version check failed: " + exc.getMessage(), exc, r2 == true ? 1 : 0);
                    }
                }
                LogInstrumentation.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r4 == true ? 1 : 0);
            } catch (Throwable th3) {
                th = th3;
                r1 = context;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
        } catch (Throwable th4) {
            th = th4;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
    }

    private static DynamiteModule zzc(Context context, String str) {
        LogInstrumentation.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzd(ClassLoader classLoader) throws LoadingException {
        zzr zzrVar;
        zzp zzpVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                zzrVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzrVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzr(iBinder);
            }
            zzl = zzrVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, zzpVar);
        }
    }

    private static boolean zze(Cursor cursor) {
        zzn zznVar = (zzn) zzg.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static boolean zzf(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(zzf)) {
            return true;
        }
        boolean z = false;
        if (zzf == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            zzf = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                LogInstrumentation.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zzd = true;
            }
        }
        if (!z) {
            LogInstrumentation.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    private static zzq zzg(Context context) {
        zzq zzqVar;
        synchronized (DynamiteModule.class) {
            zzq zzqVar2 = zzk;
            if (zzqVar2 != null) {
                return zzqVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
                }
                if (zzqVar != null) {
                    zzk = zzqVar;
                    return zzqVar;
                }
            } catch (Exception e) {
                LogInstrumentation.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e.getMessage());
            }
            return null;
        }
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public Context getModuleContext() {
        return this.zzj;
    }

    @KeepForSdk
    public IBinder instantiate(String str) throws LoadingException {
        try {
            return (IBinder) this.zzj.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, null);
        }
    }
}
