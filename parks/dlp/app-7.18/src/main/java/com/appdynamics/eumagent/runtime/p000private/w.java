package com.appdynamics.eumagent.runtime.p000private;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.appdynamics.eumagent.runtime.CrashReportCallback;
import com.appdynamics.eumagent.runtime.CrashReportSummary;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import com.appdynamics.repacked.gson.stream.JsonWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class w {
    final Thread.UncaughtExceptionHandler a;
    final am c;
    final CrashReportCallback d;
    public af e;
    public f f;
    public q h;
    private final Context i;
    private x j;
    public final a g = new a();
    public final cn<p> b = new cn<>();

    public w(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, am amVar, x xVar, CrashReportCallback crashReportCallback, q qVar) {
        this.i = context;
        this.a = uncaughtExceptionHandler;
        this.j = xVar;
        this.c = amVar;
        this.d = crashReportCallback;
        this.h = qVar;
    }

    public class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            w wVar = w.this;
            q qVar = wVar.h;
            if (qVar == null || qVar.b.crashReportingEnabled) {
                try {
                    try {
                        wVar.a(thread, th);
                    } catch (Throwable th2) {
                        ADLog.logAgentError("Exception trying to save exception", th2);
                    }
                    try {
                        am amVar = w.this.c;
                        cq cqVar = new cq();
                        if (amVar.f) {
                            ADLog.logVerbose("EventBus is shutdown; event ignored");
                        } else {
                            if (ADLog.isVerboseLoggingEnabled()) {
                                ADLog.logInfo(String.format("EventBus.postBlocking(%s, %d)", cqVar, 1000L));
                            }
                            if (!amVar.c.offer(cqVar)) {
                                ADLog.log(2, "EventBus dropped event: %s", cqVar);
                            } else {
                                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = amVar.d;
                                if (scheduledThreadPoolExecutor == null) {
                                    ADLog.logInfo("EventBus.postBlocking() called before initialization complete, not posting now");
                                    amVar.a(cqVar);
                                } else {
                                    try {
                                        scheduledThreadPoolExecutor.schedule(amVar.b, 0L, TimeUnit.NANOSECONDS).get(1000L, TimeUnit.MILLISECONDS);
                                    } catch (Throwable th3) {
                                        ADLog.logAgentError("Caught exception while trying to post event", th3);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        ADLog.logAgentError("Exception trying to notify agent of crash...", th4);
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = w.this.a;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                        return;
                    }
                    return;
                } catch (Throwable th5) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = w.this.a;
                    if (uncaughtExceptionHandler2 != null) {
                        uncaughtExceptionHandler2.uncaughtException(thread, th);
                    }
                    throw th5;
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = wVar.a;
            if (uncaughtExceptionHandler3 != null) {
                uncaughtExceptionHandler3.uncaughtException(thread, th);
            }
        }
    }

    public final j a(j jVar) {
        af afVar = this.e;
        if (afVar != null) {
            jVar.b = afVar.b.getAndIncrement();
        }
        f fVar = this.f;
        if (fVar != null) {
            jVar.c = fVar.a();
        }
        return jVar;
    }

    public final File a(Thread thread, Throwable th) {
        cs csVar = new cs();
        ADLog.log(2, "Writing crash report to disk from thread: [%s]", Thread.currentThread().getName());
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = (((runtime.totalMemory() - runtime.freeMemory()) >> 19) + 1) >> 1;
        ADLog.log(1, "usedMemory: %d MB", Long.valueOf(jFreeMemory));
        return b(new v(th, thread, csVar, this.b, jFreeMemory));
    }

    public final File b(j jVar) {
        File fileA = a(this.i);
        if (!fileA.exists()) {
            if (!fileA.mkdirs()) {
                ADLog.log(2, "Unable to create output directory %s. Crash reports not written", fileA);
                throw new IOException("Could not create output directory.");
            }
            ADLog.log(2, "Created output directory: %s", fileA);
        }
        String str = fileA + "/crash-" + System.currentTimeMillis();
        FileWriter fileWriter = null;
        try {
            File file = new File(str);
            FileWriter fileWriter2 = new FileWriter(file);
            try {
                a(jVar).b(new JsonWriter(fileWriter2));
                fileWriter2.flush();
                ADLog.log(2, "Completed writing contents to file %s", str);
                ct.a(fileWriter2);
                return file;
            } catch (Throwable th) {
                th = th;
                fileWriter = fileWriter2;
                ct.a(fileWriter);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void a() throws Throwable {
        File fileA = a(this.i);
        if (!fileA.isDirectory()) {
            ADLog.log(1, "Crash Directory (%s) is not a directory, aborting read", fileA);
            return;
        }
        if (ADLog.isVerboseLoggingEnabled()) {
            ADLog.log(1, "Contents of folder %s is = %s", fileA, Arrays.toString(fileA.list()));
        }
        File[] fileArrListFiles = fileA.listFiles(new FilenameFilter() { // from class: com.appdynamics.eumagent.runtime.private.w.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.startsWith("crash-");
            }
        });
        if (fileArrListFiles == null) {
            ADLog.log(1, "IO error while reading crash files from crash directory (%s), aborting read", fileA);
            return;
        }
        Arrays.sort(fileArrListFiles, ct.a);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[4096];
        for (File file : fileArrListFiles) {
            if (arrayList.size() >= 4) {
                int length = fileArrListFiles.length - 4;
                if (length <= 0) {
                    break;
                }
                ADLog.log(2, "Skipping %d crash reports", length);
                break;
            }
            ADLog.log(2, "Read contents of file %s", file);
            String strA = a(file, sb, cArr);
            if (strA == null || strA.isEmpty()) {
                ADLog.log(2, "Failure reading contents of file %s. Deleting it immediately", file);
                file.delete();
            } else {
                arrayList.add(strA);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ADLog.log(2, "Deleting contents of crash reports folder %s", fileA);
        for (File file2 : fileA.listFiles()) {
            file2.delete();
        }
        a(arrayList);
    }

    public final void a(List<String> list) {
        LinkedList<x.a> linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(this.j.a(it.next()));
        }
        b(linkedList);
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            this.c.a(new ad(System.currentTimeMillis(), ((x.a) it2.next()).a));
        }
        ADLog.log(2, "Total number of reports sent = %d", linkedList.size());
        if (this.d != null) {
            final LinkedList linkedList2 = new LinkedList();
            for (x.a aVar : linkedList) {
                linkedList2.add(new CrashReportSummary(aVar.b, aVar.g, aVar.h));
            }
            if (linkedList2.isEmpty()) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appdynamics.eumagent.runtime.private.w.2
                @Override // java.lang.Runnable
                public final void run() {
                    ADLog.log(2, "Notifying CrashReportCallback with %d crashes", linkedList2.size());
                    w.this.d.onCrashesReported(linkedList2);
                }
            });
        }
    }

    private static void b(List<x.a> list) {
        Integer num;
        String str;
        ArrayList<x.a> arrayList = new ArrayList();
        for (x.a aVar : list) {
            Integer num2 = aVar.e;
            if (num2 != null && num2.intValue() == 0 && "android.runtime.JavaProxyThrowable".equals(aVar.g) && (str = aVar.d) != null && str.startsWith("Thread[main") && aVar.f != null) {
                arrayList.add(aVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (x.a aVar2 : arrayList) {
            for (x.a aVar3 : list) {
                Integer num3 = aVar3.e;
                if (num3 != null && 1 == num3.intValue() && (num = aVar3.c) != null && num.intValue() == 1 && aVar3.f != null && aVar2.f.longValue() >= aVar3.f.longValue() && aVar2.f.longValue() - 1000 <= aVar3.f.longValue()) {
                    arrayList2.add(aVar2);
                    break;
                }
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            list.remove((x.a) it.next());
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0013: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:8:0x0013 */
    private static String a(File file, StringBuilder sb, char[] cArr) throws Throwable {
        FileReader fileReader;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                fileReader = new FileReader(file);
                while (true) {
                    try {
                        int i = fileReader.read(cArr);
                        if (i != -1) {
                            sb.append(cArr, 0, i);
                        } else {
                            String string = sb.toString();
                            sb.setLength(0);
                            ct.a(fileReader);
                            return string;
                        }
                    } catch (Exception e) {
                        e = e;
                        ADLog.logAgentError("Caught exception while trying to read a crash file", e);
                        sb.setLength(0);
                        ct.a(fileReader);
                        return null;
                    }
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                sb.setLength(0);
                ct.a(closeable2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            sb.setLength(0);
            ct.a(closeable2);
            throw th;
        }
    }

    private static File a(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + "/appdynamics/crash-reports");
    }
}
