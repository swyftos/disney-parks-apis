package com.disney.dpep_core.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDSCALPController;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/dpep_core/utils/CoreUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "retrieveEnvironmentName", C4Constants.LogDomain.DEFAULT, "envName", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CoreUtils {

    @NotNull
    public static final CoreUtils INSTANCE = new CoreUtils();

    private CoreUtils() {
    }

    @NotNull
    public final String retrieveEnvironmentName(@NotNull String envName) {
        Intrinsics.checkNotNullParameter(envName, "envName");
        String lowerCase = envName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default(lowerCase, "prod", false, 2, (Object) null)) {
            return OneIDSCALPController.USE_VERSION_DEFAULT;
        }
        if (StringsKt.contains$default(lowerCase, "stage.ma-internal-vas", false, 2, (Object) null)) {
            return "stage.ma-internal-vas";
        }
        if (StringsKt.contains$default(lowerCase, "stage", false, 2, (Object) null)) {
            return "stage";
        }
        if (StringsKt.contains$default(lowerCase, "latest", false, 2, (Object) null)) {
            return "latest";
        }
        return StringsKt.contains$default(lowerCase, "load", false, 2, (Object) null) ? "load" : envName;
    }
}
