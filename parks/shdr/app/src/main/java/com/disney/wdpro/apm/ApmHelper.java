package com.disney.wdpro.apm;

import android.content.Context;
import com.networkbench.agent.impl.NBSAppAgent;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ApmHelper {
    public static final ApmHelper INSTANCE = new ApmHelper();

    private ApmHelper() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:9:0x0030 A[DONT_INVERT] */
    public static final void initSDK(Context context, String str, String str2) {
        String string;
        String string2;
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 != null && StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "production", false, 2, (Object) null)) {
                string = context.getString(R$string.app_key_prod);
                string2 = context.getString(R$string.host_prod);
            } else if (str2 != null) {
                lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null && StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "stage", false, 2, (Object) null)) {
                    string = context.getString(R$string.app_key_stage);
                    string2 = context.getString(R$string.host_stage);
                } else {
                    string = context.getString(R$string.app_key_latest);
                    string2 = context.getString(R$string.host_latest);
                }
            } else {
                string = context.getString(R$string.app_key_latest);
                string2 = context.getString(R$string.host_latest);
            }
        } else if (str2 != null) {
            lowerCase = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                string = context.getString(R$string.app_key_latest);
                string2 = context.getString(R$string.host_latest);
            } else {
                string = context.getString(R$string.app_key_latest);
                string2 = context.getString(R$string.host_latest);
            }
        } else {
            string = context.getString(R$string.app_key_latest);
            string2 = context.getString(R$string.host_latest);
        }
        NBSAppAgent.setCellCollectEnabled(false);
        NBSAppAgent.setLicenseKey(string).setRedirectHost(string2).encryptionRequired(true).isHookWebChromeClient(true).setStartOption(16383).start(context);
        NBSAppAgent.setUserIdentifier(str);
    }

    public static final void reportError(String str, Exception e, Map map) {
        Intrinsics.checkNotNullParameter(e, "e");
        NBSAppAgent.reportError(str, e, map);
    }
}
