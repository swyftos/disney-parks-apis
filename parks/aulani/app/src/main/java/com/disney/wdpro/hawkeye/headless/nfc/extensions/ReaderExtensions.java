package com.disney.wdpro.hawkeye.headless.nfc.extensions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ReaderExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/extensions/ReaderExtensions;", "", "bytesToHex", "", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface ReaderExtensions {
    String bytesToHex(byte[] bArr);

    /* JADX INFO: compiled from: ReaderExtensions.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
        public static String bytesToHex(ReaderExtensions readerExtensions, byte[] bArr) {
            Intrinsics.checkNotNullParameter(readerExtensions, "this");
            Intrinsics.checkNotNullParameter(bArr, "receiver");
            return ArraysKt.joinToString$default(bArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Byte, CharSequence>() { // from class: com.disney.wdpro.hawkeye.headless.nfc.extensions.ReaderExtensions.bytesToHex.1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).byteValue());
                }

                public final CharSequence invoke(byte b) {
                    String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                    return StringsKt.padStart(string, 2, '0');
                }
            }, 30, (Object) null);
        }
    }
}
