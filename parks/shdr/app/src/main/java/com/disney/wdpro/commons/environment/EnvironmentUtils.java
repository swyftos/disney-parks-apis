package com.disney.wdpro.commons.environment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commons/environment/EnvironmentUtils;", "", "<init>", "()V", "getEnvironmentByUrl", "LEnvironmentValue;", "url", "", "isProductionEnv", "", "environmentStr", "isSLEnv", "isStageEnv", "isLatestEnv", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnvironmentUtils {
    public static final EnvironmentUtils INSTANCE = new EnvironmentUtils();

    private EnvironmentUtils() {
    }

    public static final EnvironmentValue getEnvironmentByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "https://ddp.apigw.shanghaidisneyresort.com", false, 2, (Object) null)) {
            return EnvironmentValue.DEV;
        }
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "https://sl-app.apigw.shanghaidisneyresort.com", false, 2, (Object) null)) {
            return EnvironmentValue.ALI_SL;
        }
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "https://app.apigw.shanghaidisneyresort.com", false, 2, (Object) null)) {
            return EnvironmentValue.PRODUCTION;
        }
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "https://stage-app.apigw.shanghaidisneyresort.com", false, 2, (Object) null)) {
            return EnvironmentValue.ALI_STAGE;
        }
        return StringsKt.contains$default((CharSequence) url, (CharSequence) "https://latest-app.apigw.shanghaidisneyresort.com", false, 2, (Object) null) ? EnvironmentValue.ALI_LATEST : EnvironmentValue.UNKNOWN;
    }

    public static final boolean isLatestEnv(String environmentStr) {
        Intrinsics.checkNotNullParameter(environmentStr, "environmentStr");
        return StringsKt.equals(environmentStr, EnvironmentValue.ALI_LATEST.getValue(), true);
    }

    public static final boolean isProductionEnv(String environmentStr) {
        Intrinsics.checkNotNullParameter(environmentStr, "environmentStr");
        return StringsKt.equals(environmentStr, EnvironmentValue.PRODUCTION.getValue(), true);
    }

    public static final boolean isSLEnv(String environmentStr) {
        Intrinsics.checkNotNullParameter(environmentStr, "environmentStr");
        return StringsKt.equals(environmentStr, EnvironmentValue.ALI_SL.getValue(), true);
    }

    public static final boolean isStageEnv(String environmentStr) {
        Intrinsics.checkNotNullParameter(environmentStr, "environmentStr");
        return StringsKt.equals(environmentStr, EnvironmentValue.ALI_STAGE.getValue(), true);
    }
}
