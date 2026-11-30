package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/LocalPackageDataSource;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "packageInfo", "Landroid/content/pm/PackageInfo;", "kotlin.jvm.PlatformType", "packageName", C4Constants.LogDomain.DEFAULT, "versionName", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocalPackageDataSource {
    public static final int $stable = 8;
    private final PackageInfo packageInfo;

    @Inject
    public LocalPackageDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
    }

    public final String packageName() {
        String str = this.packageInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(str, "packageName");
        return str;
    }

    public final String versionName() {
        return this.packageInfo.versionName;
    }
}
