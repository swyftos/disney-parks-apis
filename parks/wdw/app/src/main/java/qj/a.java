package qj;

import ak.wd;
import android.app.Application;
import android.content.Context;
import cj.c;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Crash;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.h;
import gj.i;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wj.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, d2 = {"Lqj/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "crashEvent", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;)[B", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "b", "()Ljava/util/List;", "crashData", ResidentOffersDataFactory.EMPTY_STRING, "d", "([B)V", "crash", "e", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;)V", "Lcj/c;", "Lcj/c;", "logger", "Lgj/h;", "c", "Lgj/h;", "storageUtil", "()Ljava/lang/String;", "storagePath", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrashUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashUtils.kt\ncom/contentsquare/android/error/analysis/internal/crash/CrashUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1549#2:71\n1620#2,3:72\n*S KotlinDebug\n*F\n+ 1 CrashUtils.kt\ncom/contentsquare/android/error/analysis/internal/crash/CrashUtils\n*L\n26#1:71\n26#1:72,3\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final c logger = new c("CrashEventWriterReader");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final h storageUtil = new h();

    private a() {
    }

    private final byte[] a(MobileStacktrace$Crash crashEvent) {
        i iVar = i.a;
        byte[] byteArray = crashEvent.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "crashEvent.toByteArray()");
        return i.b(iVar, byteArray, null, 2, null);
    }

    private final String c() {
        Application applicationB;
        Context applicationContext;
        File filesDir;
        StringBuilder sb = new StringBuilder();
        b bVarI = b.i();
        sb.append((bVarI == null || (applicationB = bVarI.b()) == null || (applicationContext = applicationB.getApplicationContext()) == null || (filesDir = applicationContext.getFilesDir()) == null) ? null : filesDir.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("cs");
        sb.append(str);
        sb.append("crashes");
        return sb.toString();
    }

    @NotNull
    public final List<String> b() {
        ArrayList arrayList;
        List listAsList;
        String[] strArrN = storageUtil.n(c());
        if (strArrN == null || (listAsList = ArraysKt.asList(strArrN)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsList, 10));
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                arrayList.add(a.c() + File.separator + ((String) it.next()));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public final void d(@NotNull byte[] crashData) {
        Intrinsics.checkNotNullParameter(crashData, "crashData");
        try {
            MobileStacktrace$Crash mobileStacktrace$CrashK = MobileStacktrace$Crash.k(i.a.c(crashData));
            String str = Intrinsics.areEqual(mobileStacktrace$CrashK.g().h(), "reactNative") ? "ReactNative " : ResidentOffersDataFactory.EMPTY_STRING;
            logger.j(str + "Crash event detected and sent for userID: \"" + mobileStacktrace$CrashK.g().getUserId() + "\" session: [" + mobileStacktrace$CrashK.g().i() + "] on screen: [" + mobileStacktrace$CrashK.g().j() + "] crashID: [" + mobileStacktrace$CrashK.h() + ']');
        } catch (IOException e) {
            wd.a(logger, "Failed to read crash file", e);
        }
    }

    public final void e(@NotNull MobileStacktrace$Crash crash) {
        Intrinsics.checkNotNullParameter(crash, "crash");
        try {
            byte[] bArrA = a(crash);
            String str = c() + File.separator + crash.h();
            logger.f("Saving crash to event to file: " + str);
            h hVar = storageUtil;
            hVar.o(c());
            hVar.s(str, bArrA, true);
        } catch (IOException e) {
            wd.a(logger, "Failed to write crash event to file", e);
        }
    }
}
