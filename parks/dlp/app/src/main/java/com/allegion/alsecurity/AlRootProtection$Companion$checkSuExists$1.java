package com.allegion.alsecurity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"canExecuteCommand", "", "command", "", "invoke"}, k = 3, mv = {1, 1, 15})
final class AlRootProtection$Companion$checkSuExists$1 extends Lambda implements Function1<String, Boolean> {
    public static final AlRootProtection$Companion$checkSuExists$1 INSTANCE = new AlRootProtection$Companion$checkSuExists$1();

    AlRootProtection$Companion$checkSuExists$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(invoke((String) obj));
    }

    public final boolean invoke(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "command");
        boolean z = false;
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(str);
            Intrinsics.checkExpressionValueIsNotNull(processExec, "process");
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
}
