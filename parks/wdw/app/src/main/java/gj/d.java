package gj;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u001a\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0011R\u0011\u0010!\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0011\u0010#\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0015R\u0011\u0010%\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b$\u0010\u0015R\u0017\u0010(\u001a\u00020\u000f8F¢\u0006\f\u0012\u0004\b&\u0010'\u001a\u0004\b\t\u0010\u0011¨\u0006)"}, d2 = {"Lgj/d;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/content/pm/PackageInfo;", "k", "(Landroid/app/Application;)Landroid/content/pm/PackageInfo;", "a", "Landroid/app/Application;", "Lcj/c;", "b", "Lcj/c;", "logger", ResidentOffersDataFactory.EMPTY_STRING, "i", "()Ljava/lang/String;", "sdkVersion", ResidentOffersDataFactory.EMPTY_STRING, "h", "()I", "sdkBuild", "c", "applicationName", "d", "applicationVersion", ResidentOffersDataFactory.EMPTY_STRING, "e", "()J", "applicationVersionCode", "applicationId", "g", "minSdkVersion", "j", "targetSdkVersion", "f", "compileSdkVersion", "getAppKotlinVersion$annotations", "()V", "appKotlinVersion", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Application application;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public d(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.logger = new cj.c("BuildInformation");
    }

    private final PackageInfo k(Application application) {
        try {
            return application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.i(e, "Failed to getPackageInfo from the application");
            return null;
        }
    }

    @NotNull
    public final String a() {
        try {
            return KotlinVersion.CURRENT.toString();
        } catch (Exception unused) {
            return "Kotlin not present";
        }
    }

    @NotNull
    public final String b() {
        String packageName = this.application.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "application.packageName");
        return packageName;
    }

    @NotNull
    public final String c() {
        return this.application.getApplicationInfo().loadLabel(this.application.getPackageManager()).toString();
    }

    @NotNull
    public final String d() {
        String str;
        PackageInfo packageInfoK = k(this.application);
        if (packageInfoK == null || (str = packageInfoK.versionName) == null || str.length() == 0) {
            return "unknown";
        }
        Intrinsics.checkNotNullExpressionValue(str, "versionName");
        return str;
    }

    public final long e() {
        PackageInfo packageInfoK = k(this.application);
        if (packageInfoK == null) {
            return 0L;
        }
        packageInfoK.getLongVersionCode();
        return packageInfoK.getLongVersionCode();
    }

    public final int f() {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoK = k(this.application);
        if (packageInfoK == null || Build.VERSION.SDK_INT < 31 || (applicationInfo = packageInfoK.applicationInfo) == null) {
            return 0;
        }
        return applicationInfo.compileSdkVersion;
    }

    public final int g() {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoK = k(this.application);
        if (packageInfoK == null || (applicationInfo = packageInfoK.applicationInfo) == null) {
            return 0;
        }
        return applicationInfo.minSdkVersion;
    }

    public final int h() {
        return 1044000;
    }

    @NotNull
    public final String i() {
        return "4.40.0";
    }

    public final int j() {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoK = k(this.application);
        if (packageInfoK == null || (applicationInfo = packageInfoK.applicationInfo) == null) {
            return 0;
        }
        return applicationInfo.targetSdkVersion;
    }
}
