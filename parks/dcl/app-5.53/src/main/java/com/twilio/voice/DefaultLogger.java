package com.twilio.voice;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
class DefaultLogger implements LoggerInterface {
    DefaultLogger() {
    }

    @Override // com.twilio.voice.LoggerInterface
    public void log(LogParameters logParameters) {
        String str;
        Preconditions.checkNotNull(logParameters, "LogParameters object must not be null");
        String str2 = "[" + convertModuleToString(logParameters.module) + "] ";
        if (logParameters.tag.isEmpty()) {
            str = "Twilio";
        } else {
            str = "Twilio:" + logParameters.tag;
        }
        String str3 = str2 + logParameters.message;
        if (logParameters.tr != null) {
            str3 = str3 + "\n" + Log.getStackTraceString(logParameters.tr);
        }
        switch (AnonymousClass1.$SwitchMap$com$twilio$voice$LogLevel[logParameters.level.ordinal()]) {
            case 1:
            case 2:
                LogInstrumentation.e(str, str3);
                break;
            case 3:
                LogInstrumentation.w(str, str3);
                break;
            case 4:
                LogInstrumentation.i(str, str3);
                break;
            case 5:
                LogInstrumentation.d(str, str3);
                break;
            case 6:
            case 7:
                LogInstrumentation.v(str, str3);
                break;
        }
    }

    /* JADX INFO: renamed from: com.twilio.voice.DefaultLogger$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$twilio$voice$LogLevel;
        static final /* synthetic */ int[] $SwitchMap$com$twilio$voice$LogModule;

        static {
            int[] iArr = new int[LogModule.values().length];
            $SwitchMap$com$twilio$voice$LogModule = iArr;
            try {
                iArr[LogModule.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogModule[LogModule.SIGNALING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogModule[LogModule.WEBRTC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogModule[LogModule.PLATFORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[LogLevel.values().length];
            $SwitchMap$com$twilio$voice$LogLevel = iArr2;
            try {
                iArr2[LogLevel.FATAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.TRACE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.ALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$twilio$voice$LogLevel[LogLevel.OFF.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private String convertModuleToString(LogModule logModule) {
        String str = new String();
        int i = AnonymousClass1.$SwitchMap$com$twilio$voice$LogModule[logModule.ordinal()];
        if (i == 1) {
            return "Core";
        }
        if (i == 2) {
            return "Signaling";
        }
        if (i != 3) {
            return i != 4 ? str : "Platform";
        }
        return "WebRTC";
    }
}
