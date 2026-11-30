package apptentive.com.android.util;

import com.braze.ui.actions.brazeactions.steps.StepData;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StringUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a-\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u0003\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0000\u001a\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"hexToBytes", "", "hex", "", "tryFormat", "format", StepData.ARGS, "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "isNotNullOrEmpty", "", "apptentive-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StringUtilsKt {
    public static final String tryFormat(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            return str;
        } catch (Exception unused) {
            return format;
        }
    }

    public static final boolean isNotNullOrEmpty(String str) {
        return !(str == null || str.length() == 0);
    }

    public static final byte[] hexToBytes(String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        if (hex.length() % 2 != 0) {
            throw new IllegalArgumentException("Hex string length must be even");
        }
        return CollectionsKt.toByteArray(StringsKt.chunked(hex, 2, new Function1<CharSequence, Byte>() { // from class: apptentive.com.android.util.StringUtilsKt.hexToBytes.2
            @Override // kotlin.jvm.functions.Function1
            public final Byte invoke(CharSequence it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Byte.valueOf((byte) Integer.parseInt(it.toString(), CharsKt.checkRadix(16)));
            }
        }));
    }
}
