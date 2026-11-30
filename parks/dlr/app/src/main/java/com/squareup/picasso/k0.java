package com.squareup.picasso;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.BufferedSource;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
final class k0 {
    static final StringBuilder a = new StringBuilder();
    private static final okio.g b = okio.g.f("RIFF");
    private static final okio.g c = okio.g.f("WEBP");

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendMessageDelayed(obtainMessage(), 1000L);
        }
    }

    private static class b extends Thread {
        b(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static class c implements ThreadFactory {
        c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new b(runnable);
        }
    }

    @TargetApi(18)
    static long a(File file) {
        long blockCountLong;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCountLong = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            blockCountLong = 5242880;
        }
        return Math.max(Math.min(blockCountLong, 52428800L), 5242880L);
    }

    static int b(Context context) {
        ActivityManager activityManager = (ActivityManager) o(context, "activity");
        return (int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * 1048576) / 7);
    }

    static void c() {
        if (!r()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static void d() {
        if (r()) {
            throw new IllegalStateException("Method call should not happen from the main thread.");
        }
    }

    static <T> T e(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    static File f(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    static String g(b0 b0Var) {
        StringBuilder sb = a;
        String strH = h(b0Var, sb);
        sb.setLength(0);
        return strH;
    }

    static String h(b0 b0Var, StringBuilder sb) {
        String str = b0Var.f;
        if (str != null) {
            sb.ensureCapacity(str.length() + 50);
            sb.append(b0Var.f);
        } else {
            Uri uri = b0Var.d;
            if (uri != null) {
                String string = uri.toString();
                sb.ensureCapacity(string.length() + 50);
                sb.append(string);
            } else {
                sb.ensureCapacity(50);
                sb.append(b0Var.e);
            }
        }
        sb.append('\n');
        if (b0Var.n != 0.0f) {
            sb.append("rotation:");
            sb.append(b0Var.n);
            if (b0Var.q) {
                sb.append('@');
                sb.append(b0Var.o);
                sb.append('x');
                sb.append(b0Var.p);
            }
            sb.append('\n');
        }
        if (b0Var.c()) {
            sb.append("resize:");
            sb.append(b0Var.h);
            sb.append('x');
            sb.append(b0Var.i);
            sb.append('\n');
        }
        if (b0Var.j) {
            sb.append("centerCrop:");
            sb.append(b0Var.k);
            sb.append('\n');
        } else if (b0Var.l) {
            sb.append("centerInside");
            sb.append('\n');
        }
        List<j0> list = b0Var.g;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(b0Var.g.get(i).key());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    static void i(Looper looper) {
        a aVar = new a(looper);
        aVar.sendMessageDelayed(aVar.obtainMessage(), 1000L);
    }

    static int j(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    static String k(com.squareup.picasso.c cVar) {
        return l(cVar, Utils.Str.EMPTY_STRING);
    }

    static String l(com.squareup.picasso.c cVar, String str) {
        StringBuilder sb = new StringBuilder(str);
        com.squareup.picasso.a aVarH = cVar.h();
        if (aVarH != null) {
            sb.append(aVarH.b.d());
        }
        List<com.squareup.picasso.a> listI = cVar.i();
        if (listI != null) {
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                if (i > 0 || aVarH != null) {
                    sb.append(", ");
                }
                sb.append(listI.get(i).b.d());
            }
        }
        return sb.toString();
    }

    static int m(Resources resources, b0 b0Var) throws FileNotFoundException {
        Uri uri;
        int i = b0Var.e;
        if (i != 0 || (uri = b0Var.d) == null) {
            return i;
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + b0Var.d);
        }
        List<String> pathSegments = b0Var.d.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + b0Var.d);
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + b0Var.d);
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        throw new FileNotFoundException("More than two path segments: " + b0Var.d);
    }

    static Resources n(Context context, b0 b0Var) throws FileNotFoundException {
        Uri uri;
        if (b0Var.e != 0 || (uri = b0Var.d) == null) {
            return context.getResources();
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + b0Var.d);
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + b0Var.d);
        }
    }

    static <T> T o(Context context, String str) {
        return (T) context.getSystemService(str);
    }

    static boolean p(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    static boolean q(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (NullPointerException | SecurityException unused) {
        }
    }

    static boolean r() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    static boolean s(BufferedSource bufferedSource) throws IOException {
        return bufferedSource.A(0L, b) && bufferedSource.A(8L, c);
    }

    static void t(String str, String str2, String str3) {
        u(str, str2, str3, Utils.Str.EMPTY_STRING);
    }

    static void u(String str, String str2, String str3, String str4) {
        LogInstrumentation.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }
}
