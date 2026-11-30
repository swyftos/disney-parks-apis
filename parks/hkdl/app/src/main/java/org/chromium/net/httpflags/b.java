package org.chromium.net.httpflags;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.chromium.net.impl.v0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public final class b {
    private static c a;
    private static String b;
    private static final Object c = new Object();

    private static File a(ApplicationInfo applicationInfo) {
        return new File(new File(new File(applicationInfo.deviceProtectedDataDir), "app_httpflags"), "flags.binarypb");
    }

    public static c b(Context context, String str, boolean z, boolean z2) {
        Flags flagsD;
        synchronized (c) {
            try {
                String str2 = b;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("getHttpFlags() called multiple times with different versions");
                }
                c cVar = a;
                if (cVar != null) {
                    return cVar;
                }
                b = str;
                go0.c cVarA = go0.c.a("HttpFlagsLoader#getHttpFlags loading flags");
                try {
                    if (v0.c(context)) {
                        flagsD = d(context);
                    } else {
                        LogInstrumentation.d("HttpFlagsLoader", "Not loading HTTP flags because they are disabled in the manifest");
                        flagsD = null;
                    }
                    if (flagsD == null) {
                        flagsD = (Flags) Flags.d().g();
                    }
                    c cVarD = c.d(flagsD, context.getPackageName(), str, z2);
                    a = cVarD;
                    c.b bVar = cVarD.b().get("Cronet_log_me");
                    if (bVar != null) {
                        LogInstrumentation.i("HttpFlagsLoader", String.format("HTTP flags log line (%s): %s", z ? "API" : "Impl", bVar.h()));
                    }
                    c cVar2 = a;
                    if (cVarA != null) {
                        cVarA.close();
                    }
                    return cVar2;
                } catch (Throwable th) {
                    if (cVarA != null) {
                        try {
                            cVarA.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private static ApplicationInfo c(Context context) {
        go0.c cVarA = go0.c.a("HttpFlagsLoader#getProviderApplicationInfo");
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent("android.net.http.FLAGS_FILE_PROVIDER"), 1048576);
            if (resolveInfoResolveService == null) {
                LogInstrumentation.i("HttpFlagsLoader", "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");
                if (cVarA != null) {
                    cVarA.close();
                }
                return null;
            }
            ApplicationInfo applicationInfo = resolveInfoResolveService.serviceInfo.applicationInfo;
            if (cVarA != null) {
                cVarA.close();
            }
            return applicationInfo;
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static Flags d(Context context) {
        try {
            ApplicationInfo applicationInfoC = c(context);
            if (applicationInfoC == null) {
                return null;
            }
            LogInstrumentation.d("HttpFlagsLoader", String.format("Found application exporting HTTP flags: %s", applicationInfoC.packageName));
            File fileA = a(applicationInfoC);
            LogInstrumentation.d("HttpFlagsLoader", String.format("HTTP flags file path: %s", fileA.getAbsolutePath()));
            Flags flagsE = e(fileA);
            if (flagsE == null) {
                return null;
            }
            LogInstrumentation.d("HttpFlagsLoader", String.format("Successfully loaded HTTP flags: %s", flagsE));
            return flagsE;
        } catch (RuntimeException e) {
            LogInstrumentation.i("HttpFlagsLoader", "Unable to load HTTP flags file", e);
            return null;
        }
    }

    private static Flags e(File file) {
        go0.c cVarA = go0.c.a("HttpFlagsLoader#loadFlagsFile");
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    Flags flagsE = Flags.e(fileInputStream);
                    fileInputStream.close();
                    if (cVarA != null) {
                        cVarA.close();
                    }
                    return flagsE;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (FileNotFoundException unused) {
            LogInstrumentation.i("HttpFlagsLoader", String.format("HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", file.getPath()));
            if (cVarA == null) {
                return null;
            }
            cVarA.close();
            return null;
        } catch (IOException e) {
            throw new RuntimeException("Unable to read HTTP flags file", e);
        }
    }
}
