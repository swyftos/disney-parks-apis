package co.ujet.android.libs.logger;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import co.ujet.android.api.lib.a;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/libs/logger/LoggerPrinter;", "Lco/ujet/android/libs/logger/Printer;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nLoggerPrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoggerPrinter.kt\nco/ujet/android/libs/logger/LoggerPrinter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n108#2:219\n80#2,22:220\n108#2:243\n80#2,22:244\n1#3:242\n*S KotlinDebug\n*F\n+ 1 LoggerPrinter.kt\nco/ujet/android/libs/logger/LoggerPrinter\n*L\n39#1:219\n39#1:220,22\n96#1:243\n96#1:244,22\n*E\n"})
public final class LoggerPrinter implements Printer {
    public String a;
    public final ThreadLocal b = new ThreadLocal();
    public final Settings c = new Settings();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lco/ujet/android/libs/logger/LoggerPrinter$Companion;", "", "", "ASSERT", "I", "DEBUG", "ERROR", "INFO", "JSON_INDENT", "VERBOSE", "WARN", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public final String a(String str) {
        if (str == null || str.length() == 0 || Intrinsics.areEqual(this.a, str)) {
            String str2 = this.a;
            return str2 == null ? "" : str2;
        }
        return this.a + "-" + str;
    }

    public final Settings a() {
        int i = 3;
        int i2 = 0;
        boolean z = false;
        while (i2 <= i) {
            boolean z2 = Intrinsics.compare("UJET".charAt(!z ? i2 : i), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                i--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        if ("UJET".subSequence(i2, i + 1).toString().length() <= 0) {
            throw new IllegalStateException("tag may not be empty");
        }
        this.a = "UJET";
        return this.c;
    }

    public final void a(int i, String str, String str2, Throwable th) {
        Settings settings;
        if (this.c.getB() == LogLevel.NONE) {
            return;
        }
        if (th != null && str2 != null) {
            str2 = str2 + " : " + Helper.a(th);
        }
        if (th != null && str2 == null) {
            str2 = Helper.a(th);
        }
        if (str2 == null) {
            str2 = "No message/exception is set";
        }
        String strA = a(str);
        switch (i) {
            case 2:
                this.c.a.getClass();
                Intrinsics.checkNotNullParameter(strA, "tag");
                Intrinsics.checkNotNullParameter(str2, "message");
                LogInstrumentation.v(strA, str2);
                return;
            case 3:
                settings = this.c;
                break;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                this.c.a.getClass();
                Intrinsics.checkNotNullParameter(strA, "tag");
                Intrinsics.checkNotNullParameter(str2, "message");
                LogInstrumentation.i(strA, str2);
                return;
            case 5:
                this.c.a.getClass();
                Intrinsics.checkNotNullParameter(strA, "tag");
                Intrinsics.checkNotNullParameter(str2, "message");
                LogInstrumentation.w(strA, str2);
                return;
            case 6:
                this.c.a.getClass();
                Intrinsics.checkNotNullParameter(strA, "tag");
                Intrinsics.checkNotNullParameter(str2, "message");
                LogInstrumentation.e(strA, str2);
                return;
            case 7:
                this.c.a.getClass();
                AndroidLogAdapter.b(strA, str2);
                return;
            default:
                settings = this.c;
                break;
        }
        settings.a.getClass();
        AndroidLogAdapter.a(strA, str2);
    }

    public final synchronized void a(int i, Throwable th, String str, Object... objArr) {
        String str2;
        try {
            if (this.c.b == LogLevel.NONE) {
                return;
            }
            if (((String) this.b.get()) != null) {
                this.b.remove();
                str2 = this.a;
                if (str2 == null) {
                    str2 = this.a;
                }
            } else {
                str2 = this.a;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            if (objArrCopyOf.length != 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                if (str == null) {
                    str = "";
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
                str = a.a(objArrCopyOf2, objArrCopyOf2.length, str, "format(...)");
            }
            a(i, str2, str, th);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
