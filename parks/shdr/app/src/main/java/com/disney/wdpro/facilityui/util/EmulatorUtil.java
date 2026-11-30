package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.hardware.SensorManager;
import com.disney.wdpro.hybrid_framework.hybridactions.utils.ProgressAlertAction;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/util/EmulatorUtil;", "", "<init>", "()V", "isEmulatorDevice", "", "context", "Landroid/content/Context;", "notHasLightSensor", "checkIsNotRealPhone", "readCpuInfo", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EmulatorUtil {
    public static final EmulatorUtil INSTANCE = new EmulatorUtil();

    private EmulatorUtil() {
    }

    private final boolean checkIsNotRealPhone() {
        return StringsKt.contains$default((CharSequence) readCpuInfo(), (CharSequence) "intel", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) readCpuInfo(), (CharSequence) "amd", false, 2, (Object) null);
    }

    private final boolean notHasLightSensor(Context context) {
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        return ((SensorManager) systemService).getDefaultSensor(5) == null;
    }

    private final String readCpuInfo() {
        try {
            Process processStart = new ProcessBuilder((String[]) Arrays.copyOf(new String[]{"/system/bin/cat", "/proc/cpuinfo"}, 2)).start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), ProgressAlertAction.ENCODING));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    String string = stringBuffer.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String lowerCase = string.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    return lowerCase;
                }
                stringBuffer.append(line);
            }
        } catch (IOException e) {
            e.fillInStackTrace();
            return "";
        }
    }

    public final boolean isEmulatorDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return notHasLightSensor(context) || checkIsNotRealPhone();
    }
}
