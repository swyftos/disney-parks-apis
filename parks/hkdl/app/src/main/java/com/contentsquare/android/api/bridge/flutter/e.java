package com.contentsquare.android.api.bridge.flutter;

import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Crash;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$FlutterThreadReport;
import com.google.protobuf.a0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import yj.j5;
import yj.pg;
import yj.wd;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006!"}, d2 = {"Lcom/contentsquare/android/api/bridge/flutter/e;", "", "Lcom/contentsquare/android/api/bridge/flutter/d;", "crashBuilder", "<init>", "(Lcom/contentsquare/android/api/bridge/flutter/d;)V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "crash", "", "timestamp", "", "c", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;J)V", "", "data", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$FlutterThreadReport;", "a", "([B)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$FlutterThreadReport;", "", "reports", "b", "(Ljava/util/List;)V", "Lcom/contentsquare/android/api/bridge/flutter/d;", "Loj/a;", "Loj/a;", "getCrashUtils", "()Loj/a;", "setCrashUtils", "(Loj/a;)V", "crashUtils", "Laj/c;", "Laj/c;", "logger", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlutterCrashProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterCrashProcessor.kt\ncom/contentsquare/android/api/bridge/flutter/FlutterCrashProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1855#2,2:50\n*S KotlinDebug\n*F\n+ 1 FlutterCrashProcessor.kt\ncom/contentsquare/android/api/bridge/flutter/FlutterCrashProcessor\n*L\n20#1:50,2\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d crashBuilder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private oj.a crashUtils;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final aj.c logger;

    public e(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "crashBuilder");
        this.crashBuilder = dVar;
        this.crashUtils = oj.a.a;
        this.logger = new aj.c("FlutterCrashProcessor");
    }

    private final MobileStacktrace$FlutterThreadReport a(byte[] data) {
        try {
            return MobileStacktrace$FlutterThreadReport.c(data);
        } catch (a0 e) {
            wd.a(this.logger, "Failed to build crash report", e);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, yj.vk] */
    private final void c(MobileStacktrace$Crash crash, long timestamp) {
        pg.k.getClass();
        pg pgVar = pg.l;
        if (pgVar != null) {
            long jI = crash.i();
            long j = crash.j();
            String strI = crash.h().i();
            Intrinsics.checkNotNullExpressionValue(strI, "crash.context.errorSource");
            j5 j5Var = new j5(timestamp, jI, j, strI);
            Intrinsics.checkNotNullParameter(j5Var, "event");
            pgVar.j.c(j5Var);
        }
        this.crashUtils.e(crash);
    }

    public final void b(List<byte[]> reports) {
        Intrinsics.checkNotNullParameter(reports, "reports");
        Iterator<T> it = reports.iterator();
        while (it.hasNext()) {
            MobileStacktrace$FlutterThreadReport mobileStacktrace$FlutterThreadReportA = a((byte[]) it.next());
            if (mobileStacktrace$FlutterThreadReportA != null) {
                c(this.crashBuilder.a(mobileStacktrace$FlutterThreadReportA), mobileStacktrace$FlutterThreadReportA.b());
            }
        }
    }
}
