package com.disney.hkdlcore.networks;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/hkdlcore/networks/ErrorMessageHelper;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "localizeErrorMessage", C4Constants.LogDomain.DEFAULT, "statusCode", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ErrorMessageHelper {
    public static final int $stable = 8;
    private final Context applicationContext;

    @Inject
    public ErrorMessageHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
    }

    public final String localizeErrorMessage(int statusCode) {
        if (statusCode == 302) {
            return ViewKt.localize(this.applicationContext, "MAINTENANCE_MODE");
        }
        if (statusCode == 401) {
            return ViewKt.localize(this.applicationContext, "AUTHENTICATION_FAILED");
        }
        if (statusCode == 500) {
            return ViewKt.localize(this.applicationContext, "RUNTIME_EXCEPTION");
        }
        if (statusCode != 404) {
            return statusCode != 405 ? ViewKt.localize(this.applicationContext, "RUNTIME_EXCEPTION") : ViewKt.localize(this.applicationContext, "METHOD_NOT_ALLOWED");
        }
        return ViewKt.localize(this.applicationContext, "RESOURCE_NOT_FOUND");
    }
}
