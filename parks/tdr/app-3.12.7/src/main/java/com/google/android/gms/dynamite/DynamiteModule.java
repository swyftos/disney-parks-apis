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
import android.util.Log;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f26860h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f26861i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f26862j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f26863k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Boolean f26864l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static zzq f26869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static zzr f26870r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26871a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ThreadLocal f26865m = new ThreadLocal();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadLocal f26866n = new com.google.android.gms.dynamite.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a.InterfaceC0289a f26867o = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f26854b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f26855c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26856d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f26857e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f26858f = new g();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26859g = new h();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f26868p = new i();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, E4.d dVar) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, E4.d dVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        public interface InterfaceC0289a {
            int a(Context context, String str, boolean z10) throws LoadingException;

            int b(Context context, String str);
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26872a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26873b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f26874c = 0;
        }

        b a(Context context, String str, InterfaceC0289a interfaceC0289a) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        C2608m.l(context);
        this.f26871a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (C2607l.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    public static int c(Context context, String str) {
        return f(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0244  */
    /* JADX WARN: Code duplicated, block: B:118:0x024a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x0265 A[Catch: all -> 0x007d, TryCatch #7 {all -> 0x007d, blocks: (B:7:0x0040, B:11:0x0077, B:18:0x0083, B:21:0x0089, B:24:0x0091, B:103:0x01f7, B:104:0x0202, B:107:0x0205, B:108:0x0206, B:109:0x020e, B:126:0x0265, B:127:0x027c, B:110:0x020f, B:112:0x022d, B:114:0x023c, B:124:0x025c, B:125:0x0264, B:128:0x027d, B:129:0x02ad), top: B:149:0x0040, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0089 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #7 {all -> 0x007d, blocks: (B:7:0x0040, B:11:0x0077, B:18:0x0083, B:21:0x0089, B:24:0x0091, B:103:0x01f7, B:104:0x0202, B:107:0x0205, B:108:0x0206, B:109:0x020e, B:126:0x0265, B:127:0x027c, B:110:0x020f, B:112:0x022d, B:114:0x023c, B:124:0x025c, B:125:0x0264, B:128:0x027d, B:129:0x02ad), top: B:149:0x0040, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x009c A[Catch: all -> 0x01ea, TryCatch #3 {, blocks: (B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4), top: B:145:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TRY_ENTER, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TRY_ENTER, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0154 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0178 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x017f A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0187 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0196 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b1 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c6 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d8 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e1 A[Catch: all -> 0x0106, LoadingException -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, LoadingException -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6), top: B:152:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ec A[Catch: all -> 0x01ea, TRY_ENTER, TryCatch #3 {, blocks: (B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4), top: B:145:0x0096 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x0265, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00a8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0154, please report this as an issue */
    @ResultIgnorabilityUnspecified
    public static DynamiteModule e(Context context, a aVar, String str) throws Throwable {
        long j10;
        DynamiteModule dynamiteModuleH;
        int i10;
        Boolean bool;
        zzq zzqVarL;
        int iV;
        IObjectWrapper iObjectWrapperT4;
        Object objV;
        DynamiteModule dynamiteModule;
        j jVar;
        zzr zzrVar;
        j jVar2;
        boolean z10;
        IObjectWrapper iObjectWrapperV;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        E4.d dVar = null;
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = f26865m;
        j jVar3 = (j) threadLocal.get();
        j jVar4 = new j(null);
        threadLocal.set(jVar4);
        ThreadLocal threadLocal2 = f26866n;
        Long l10 = (Long) threadLocal2.get();
        long jLongValue = l10.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            a.b bVarA = aVar.a(context, str, f26867o);
            int i11 = bVarA.f26872a;
            j10 = 0;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + i11 + " and remote module " + str + ":" + bVarA.f26873b);
                int i12 = bVarA.f26874c;
                if (i12 != 0) {
                    if (i12 != -1) {
                        if (i12 == 1 || bVarA.f26873b != 0) {
                            if (i12 == -1) {
                                dynamiteModuleH = h(applicationContext, str);
                            } else {
                                if (i12 == 1) {
                                    throw new LoadingException("VersionPolicy returned invalid code:" + i12, null);
                                }
                                try {
                                    i10 = bVarA.f26873b;
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (k(context)) {
                                                throw new LoadingException("Remote loading disabled", null);
                                            }
                                            bool = f26860h;
                                        }
                                        if (bool != null) {
                                            throw new LoadingException("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                            synchronized (DynamiteModule.class) {
                                                zzrVar = f26870r;
                                            }
                                            if (zzrVar != null) {
                                                throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            jVar2 = (j) threadLocal.get();
                                            if (jVar2 != null || jVar2.f26875a == null) {
                                                throw new LoadingException("No result cursor", null);
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = jVar2.f26875a;
                                            ObjectWrapper.r4(null);
                                            synchronized (DynamiteModule.class) {
                                                z10 = f26863k >= 2;
                                            }
                                            if (z10) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                iObjectWrapperV = zzrVar.r4(ObjectWrapper.r4(applicationContext2), str, i10, ObjectWrapper.r4(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                iObjectWrapperV = zzrVar.V(ObjectWrapper.r4(applicationContext2), str, i10, ObjectWrapper.r4(cursor2));
                                            }
                                            Context context2 = (Context) ObjectWrapper.V(iObjectWrapperV);
                                            if (context2 == null) {
                                                throw new LoadingException("Failed to get module context", dVar);
                                            }
                                            dynamiteModule = new DynamiteModule(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                            zzqVarL = l(context);
                                            if (zzqVarL != null) {
                                                throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                            }
                                            iV = zzqVarL.V();
                                            if (iV >= 3) {
                                                jVar = (j) threadLocal.get();
                                                if (jVar != null) {
                                                    throw new LoadingException("No cached result cursor holder", null);
                                                }
                                                iObjectWrapperT4 = zzqVarL.u4(ObjectWrapper.r4(context), str, i10, ObjectWrapper.r4(jVar.f26875a));
                                            } else if (iV == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                iObjectWrapperT4 = zzqVarL.v4(ObjectWrapper.r4(context), str, i10);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                iObjectWrapperT4 = zzqVarL.t4(ObjectWrapper.r4(context), str, i10);
                                            }
                                            objV = ObjectWrapper.V(iObjectWrapperT4);
                                            if (objV != null) {
                                                throw new LoadingException("Failed to load remote module.", null);
                                            }
                                            dynamiteModule = new DynamiteModule((Context) objV);
                                        }
                                        dynamiteModuleH = dynamiteModule;
                                    } catch (RemoteException e10) {
                                        throw new LoadingException("Failed to load remote module.", e10, null);
                                    } catch (LoadingException e11) {
                                        throw e11;
                                    } catch (Throwable th) {
                                        A4.f.a(context, th);
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (LoadingException e12) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e12.getMessage());
                                    int i13 = bVarA.f26872a;
                                    if (i13 == 0 || aVar.a(context, str, new k(i13, 0)).f26874c != -1) {
                                        throw new LoadingException("Remote load failed. No local fallback found.", e12, null);
                                    }
                                    dynamiteModuleH = h(applicationContext, str);
                                }
                            }
                            if (jLongValue == 0) {
                                f26866n.remove();
                            } else {
                                f26866n.set(l10);
                            }
                            cursor = jVar4.f26875a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f26865m.set(jVar3);
                            return dynamiteModuleH;
                        }
                    } else if (bVarA.f26872a != 0) {
                        i12 = -1;
                        if (i12 == 1) {
                        }
                        if (i12 == -1) {
                            dynamiteModuleH = h(applicationContext, str);
                        } else {
                            if (i12 == 1) {
                                throw new LoadingException("VersionPolicy returned invalid code:" + i12, null);
                            }
                            i10 = bVarA.f26873b;
                            synchronized (DynamiteModule.class) {
                                if (k(context)) {
                                    throw new LoadingException("Remote loading disabled", null);
                                }
                                bool = f26860h;
                                if (bool != null) {
                                    throw new LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                    synchronized (DynamiteModule.class) {
                                        zzrVar = f26870r;
                                        if (zzrVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        jVar2 = (j) threadLocal.get();
                                        if (jVar2 != null) {
                                        }
                                        throw new LoadingException("No result cursor", null);
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                zzqVarL = l(context);
                                if (zzqVarL != null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                }
                                iV = zzqVarL.V();
                                if (iV >= 3) {
                                    jVar = (j) threadLocal.get();
                                    if (jVar != null) {
                                        throw new LoadingException("No cached result cursor holder", null);
                                    }
                                    iObjectWrapperT4 = zzqVarL.u4(ObjectWrapper.r4(context), str, i10, ObjectWrapper.r4(jVar.f26875a));
                                } else if (iV == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    iObjectWrapperT4 = zzqVarL.v4(ObjectWrapper.r4(context), str, i10);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    iObjectWrapperT4 = zzqVarL.t4(ObjectWrapper.r4(context), str, i10);
                                }
                                objV = ObjectWrapper.V(iObjectWrapperT4);
                                if (objV != null) {
                                    throw new LoadingException("Failed to load remote module.", null);
                                }
                                dynamiteModule = new DynamiteModule((Context) objV);
                                dynamiteModuleH = dynamiteModule;
                            }
                        }
                        if (jLongValue == 0) {
                            f26866n.remove();
                        } else {
                            f26866n.set(l10);
                        }
                        cursor = jVar4.f26875a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f26865m.set(jVar3);
                        return dynamiteModuleH;
                    }
                }
                throw new LoadingException("No acceptable module " + str + " found. Local version is " + bVarA.f26872a + " and remote version is " + bVarA.f26873b + ".", null);
            } catch (Throwable th2) {
                th = th2;
                if (jLongValue == j10) {
                    f26866n.remove();
                } else {
                    f26866n.set(l10);
                }
                Cursor cursor3 = jVar4.f26875a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f26865m.set(jVar3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j10 = 0;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:136:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[Catch: all -> 0x0036, TryCatch #5 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:49:0x00a1, B:16:0x003b, B:18:0x0041, B:20:0x0047, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:40:0x0080, B:41:0x0088, B:39:0x0072, B:44:0x008b, B:47:0x008e, B:48:0x0098, B:17:0x003e), top: B:132:0x0026, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0161 A[Catch: all -> 0x00d0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:3:0x0002, B:57:0x00c5, B:59:0x00cb, B:67:0x00f1, B:95:0x0153, B:99:0x0161, B:117:0x01b6, B:118:0x01b9, B:112:0x01ad, B:65:0x00d6, B:120:0x01bb, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:55:0x00c2, B:21:0x0048, B:42:0x0089, B:45:0x008c, B:52:0x00a4, B:56:0x00c4, B:54:0x00a6), top: B:124:0x0002, inners: #7, #8 }] */
    public static int f(Context context, String str, boolean z10) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f26860h;
                Cursor cursor2 = null;
                int iR4 = 0;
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
                                        i(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!k(context)) {
                                        return 0;
                                    }
                                    if (f26862j) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iG = g(context, str, z10, true);
                                                String str2 = f26861i;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderA = E4.b.a();
                                                    if (classLoaderA == null) {
                                                        String str3 = f26861i;
                                                        C2608m.l(str3);
                                                        classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    i(classLoaderA);
                                                    declaredField.set(null, classLoaderA);
                                                    f26860h = bool2;
                                                    return iG;
                                                }
                                                return iG;
                                            } catch (LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f26860h = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e10.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return g(context, str, z10, false);
                    } catch (LoadingException e11) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e11.getMessage());
                        return 0;
                    }
                }
                zzq zzqVarL = l(context);
                try {
                    if (zzqVarL != null) {
                        try {
                            int iV = zzqVarL.V();
                            if (iV >= 3) {
                                j jVar = (j) f26865m.get();
                                if (jVar == null || (cursor = jVar.f26875a) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.V(zzqVarL.w4(ObjectWrapper.r4(context), str, z10, ((Long) f26866n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i10 = cursor3.getInt(0);
                                                cursor2 = (i10 <= 0 || !j(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iR4 = i10;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e12) {
                                            remoteException = e12;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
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
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iR4 = cursor.getInt(0);
                                }
                            } else if (iV == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iR4 = zzqVarL.s4(ObjectWrapper.r4(context), str, z10);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iR4 = zzqVarL.r4(ObjectWrapper.r4(context), str, z10);
                            }
                        } catch (RemoteException e13) {
                            remoteException = e13;
                        }
                    }
                    return iR4;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            A4.f.a(context, th5);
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
    private static int g(Context context, String str, boolean z10, boolean z11) throws Throwable {
        Throwable th;
        Exception exc;
        ?? r10 = 0;
        ?? r11 = 0;
        ?? r12 = 0;
        ?? r13 = 0;
        try {
            try {
                boolean z12 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f26866n.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z13 = false;
                            int i10 = cursorQuery.getInt(0);
                            if (i10 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f26861i = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f26863k = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z12 = false;
                                            }
                                            f26862j = z12;
                                            z13 = z12;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (j(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z11 && z13) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r12 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i10;
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        if (exc instanceof LoadingException) {
                            throw exc;
                        }
                        throw new LoadingException("V2 version check failed: " + exc.getMessage(), exc, r11 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r13 == true ? 1 : 0);
            } catch (Throwable th3) {
                th = th3;
                r10 = context;
                if (r10 != 0) {
                    throw th;
                }
                r10.close();
                throw th;
            }
        } catch (Exception e11) {
            exc = e11;
        } catch (Throwable th4) {
            th = th4;
            if (r10 != 0) {
                throw th;
            }
            r10.close();
            throw th;
        }
    }

    private static DynamiteModule h(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void i(ClassLoader classLoader) throws LoadingException {
        zzr zzrVar;
        E4.d dVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zzrVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzrVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzr(iBinder);
            }
            f26870r = zzrVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new LoadingException("Failed to instantiate dynamite loader", e10, dVar);
        }
    }

    private static boolean j(Cursor cursor) {
        j jVar = (j) f26865m.get();
        if (jVar == null || jVar.f26875a != null) {
            return false;
        }
        jVar.f26875a = cursor;
        return true;
    }

    private static boolean k(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f26864l)) {
            return true;
        }
        boolean z10 = false;
        if (f26864l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (com.google.android.gms.common.e.f().h(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            f26864l = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f26862j = true;
            }
        }
        if (!z10) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z10;
    }

    private static zzq l(Context context) {
        zzq zzqVar;
        synchronized (DynamiteModule.class) {
            zzq zzqVar2 = f26869q;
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
                    f26869q = zzqVar;
                    return zzqVar;
                }
            } catch (Exception e10) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e10.getMessage());
            }
            return null;
        }
    }

    @ResultIgnorabilityUnspecified
    public Context b() {
        return this.f26871a;
    }

    public IBinder d(String str) throws LoadingException {
        try {
            return (IBinder) this.f26871a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e10, null);
        }
    }
}
