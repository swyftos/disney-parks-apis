package com.allegion.alsecurity;

import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/allegion/alsecurity/AlRootProtection;", "", "()V", "Companion", "AlSecurity_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlRootProtection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/allegion/alsecurity/AlRootProtection$Companion;", "", "()V", "checkForTestKeys", "", "checkSuExists", "checkSuperUserPaths", "isDeviceRooted", "AlSecurity_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlRootProtection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlRootProtection.kt\ncom/allegion/alsecurity/AlRootProtection$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,73:1\n12474#2,2:74\n*S KotlinDebug\n*F\n+ 1 AlRootProtection.kt\ncom/allegion/alsecurity/AlRootProtection$Companion\n*L\n41#1:74,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean checkForTestKeys() {
            String str = Build.TAGS;
            return str != null && StringsKt.contains$default(str, "test-keys", false, 2, (Object) null);
        }

        public final boolean checkSuperUserPaths() {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
            for (int i = 0; i < 10; i++) {
                if (new File(strArr[i]).exists()) {
                    return true;
                }
            }
            return false;
        }

        private static final boolean checkSuExists$canExecuteCommand(String str) {
            boolean z = false;
            Process processExec = null;
            try {
                processExec = Runtime.getRuntime().exec(str);
                if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null) {
                    z = true;
                }
            } catch (Throwable unused) {
                if (processExec != null) {
                }
                return z;
            }
            processExec.destroy();
            return z;
        }

        public final boolean checkSuExists() {
            return checkSuExists$canExecuteCommand("su") || checkSuExists$canExecuteCommand("/system/xbin/which") || checkSuExists$canExecuteCommand("which su");
        }

        public final boolean isDeviceRooted() {
            return checkForTestKeys() || checkSuperUserPaths() || checkSuExists();
        }
    }
}
