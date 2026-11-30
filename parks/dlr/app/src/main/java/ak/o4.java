package ak;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSettingsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsViewModel.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SettingsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,575:1\n1855#2,2:576\n13579#3,2:578\n29#4:580\n*S KotlinDebug\n*F\n+ 1 SettingsViewModel.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SettingsViewModel\n*L\n490#1:576,2\n501#1:578,2\n527#1:580\n*E\n"})
public final class o4 {

    @NotNull
    public final ej.c a;

    @NotNull
    public final dj.d b;

    @NotNull
    public final fj.e c;

    @NotNull
    public final gj.d d;

    @NotNull
    public final zi.b e;

    @Nullable
    public final pg f;

    @NotNull
    public final in g;

    @NotNull
    public final com.contentsquare.android.internal.features.sessionreplay.a h;

    @NotNull
    public final kotlinx.coroutines.p0 i;

    @NotNull
    public final List<String> j;

    public o4(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.j = CollectionsKt.sorted(gj.k.a.a());
        ej.c cVarM = wj.b.j(application).m();
        Intrinsics.checkNotNullExpressionValue(cVarM, "getInstance(application).session");
        this.a = cVarM;
        pi.a.Companion companion = pi.a.INSTANCE;
        dj.d preferencesStore = companion.c(application).getPreferencesStore();
        this.b = preferencesStore;
        this.e = companion.c(application).getConfiguration();
        this.c = companion.c(application).e();
        this.d = new gj.d(application);
        pg.k.getClass();
        this.f = pg.l;
        this.h = (com.contentsquare.android.internal.features.sessionreplay.a) com.contentsquare.android.internal.features.sessionreplay.a.f.getValue();
        this.g = new in(application, preferencesStore);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.i = kotlinx.coroutines.q0.a(kotlinx.coroutines.v1.c(executorServiceNewSingleThreadExecutor));
        new cj.c("SettingsViewModel");
    }

    public static final Intent a(o4 o4Var, Context context, File file) {
        zi.b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Intent intent = new Intent("android.intent.action.SEND");
        Intent intent2 = new Intent("android.intent.action.SENDTO");
        Uri uri = Uri.parse("mailto:");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        intent2.setData(uri);
        intent.setSelector(intent2);
        pi.a aVarA = pi.a.INSTANCE.a();
        Integer numValueOf = (aVarA == null || (configuration = aVarA.getConfiguration()) == null || (projectConfigurationB = configuration.b()) == null) ? null : Integer.valueOf(projectConfigurationB.getCsProjectId());
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"mobile-devices@contentsquare.com"});
        intent.putExtra("android.intent.extra.SUBJECT", "Debug Information for " + o4Var.d.c() + ": " + o4Var.d.b() + " - pid " + numValueOf);
        intent.putExtra("android.intent.extra.TEXT", StringsKt.trimMargin$default("Thank you to share logs with the Contentsquare support team, this will help us to investigate your issue.\n                    |\n                    |Details:\n                    |App name: " + o4Var.d.c() + "\n                    |App id: " + o4Var.d.b() + "\n                    |Cs project ID: " + numValueOf + "\n                    |App version name: " + o4Var.d.d() + "\n                    |App version code: " + o4Var.d.e() + "\n                    |App min sdk: " + o4Var.d.g() + "\n                    |App compile sdk: " + o4Var.d.f() + "\n                    |App target sdk: " + o4Var.d.j() + "\n                    |App Kotlin version: " + o4Var.d.a() + "\n                    |Sdk version name: " + o4Var.d.i() + "\n                    |Sdk version code: " + o4Var.d.h() + "\n                ", (String) null, 1, (Object) null));
        intent.addFlags(1);
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append(".provider");
        intent.putExtra("android.intent.extra.STREAM", androidx.core.content.b.getUriForFile(context, sb.toString(), file));
        return intent;
    }

    public static void c(File file, String str, ZipOutputStream zipOutputStream) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = str.length() == 0 ? file2.getName() : str + '/' + file2.getName();
                if (file2.isDirectory()) {
                    zipOutputStream.putNextEntry(new ZipEntry(name + '/'));
                    zipOutputStream.closeEntry();
                    Intrinsics.checkNotNullExpressionValue(file2, "file");
                    Intrinsics.checkNotNullExpressionValue(name, "zipEntryName");
                    c(file2, name, zipOutputStream);
                } else {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(name));
                        byte[] bytes = ByteStreamsKt.readBytes(fileInputStream);
                        zipOutputStream.write(bytes, 0, bytes.length);
                        zipOutputStream.closeEntry();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileInputStream, th2);
                            throw th3;
                        }
                    }
                }
            }
        }
    }

    public final String b() {
        JsonConfig.ProjectConfiguration projectConfigurationB = this.e.b();
        if (projectConfigurationB == null) {
            return com.contentsquare.android.core.features.config.model.a.INSTANCE.a();
        }
        JsonConfig.SessionReplay sessionReplay = projectConfigurationB.getSessionReplay();
        return this.c.c() == fj.d.WIFI ? sessionReplay.getRecordingQualityWifi() : sessionReplay.getRecordingQualityCellular();
    }
}
