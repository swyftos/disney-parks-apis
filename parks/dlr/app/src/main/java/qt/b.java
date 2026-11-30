package qt;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lqt/b;", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "c", "([B)Ljava/lang/String;", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    /* JADX INFO: Access modifiers changed from: private */
    static CharSequence b(byte b) {
        String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.padStart(string, 2, '0');
    }

    @NotNull
    default String c(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return ArraysKt.joinToString$default(bArr, StringUtils.EMPTY, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: qt.a
            public final Object invoke(Object obj) {
                return b.b(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }
}
