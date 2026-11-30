package ut;

import android.nfc.Tag;
import android.nfc.tech.MifareUltralight;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rt.NfcDecodedReadResult;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lut/b;", "Lqt/b;", "<init>", "()V", StringUtils.EMPTY, "block", "Landroid/nfc/tech/MifareUltralight;", "mifare", StringUtils.EMPTY, "f", "(ILandroid/nfc/tech/MifareUltralight;)[B", "data", "d", "([B)I", "Landroid/nfc/Tag;", "tag", "Lrt/a;", "e", "(Landroid/nfc/Tag;)Lrt/a;", "Companion", "a", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMifareUltraLightCReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MifareUltraLightCReader.kt\ncom/disney/wdpro/hawkeye/headless/nfc/readers/mifare/MifareUltraLightCReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class b implements qt.b {
    private static final int MULC_UID_PAGE = 16;

    private final int d(byte[] data) {
        byte[] bArrCopyOf = Arrays.copyOf(data, 8);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        try {
            ArraysKt.reverse(bArrCopyOf);
            return (int) Long.parseLong(c(bArrCopyOf), CharsKt.checkRadix(16));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    private final byte[] f(int block, MifareUltralight mifare) throws IOException {
        byte[] pages = mifare.readPages(block);
        Intrinsics.checkNotNullExpressionValue(pages, "readPages(...)");
        return pages;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    @Nullable
    public final NfcDecodedReadResult e(@NotNull Tag tag) {
        Object obj;
        Throwable th;
        Intrinsics.checkNotNullParameter(tag, "tag");
        MifareUltralight mifareUltralight = MifareUltralight.get(tag);
        try {
            Result.Companion companion = Result.Companion;
            try {
                mifareUltralight.connect();
                a aVar = new a();
                aVar.a(16);
                aVar.g(16);
                int pageIndex1 = aVar.getPageIndex1();
                Intrinsics.checkNotNull(mifareUltralight);
                aVar.e(f(pageIndex1, mifareUltralight));
                byte[] pageByteValue1 = aVar.getPageByteValue1();
                if (pageByteValue1 == null) {
                    CloseableKt.closeFinally(mifareUltralight, (Throwable) null);
                    return null;
                }
                aVar.f(Integer.valueOf(d(pageByteValue1)).intValue());
                NfcDecodedReadResult nfcDecodedReadResult = new NfcDecodedReadResult(String.valueOf(aVar.getPageConversion1()));
                CloseableKt.closeFinally(mifareUltralight, (Throwable) null);
                obj = Result.constructor-impl(nfcDecodedReadResult);
                if (Result.isSuccess-impl(obj)) {
                    return (NfcDecodedReadResult) obj;
                }
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    th.printStackTrace();
                }
                return null;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(mifareUltralight, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        Result.Companion companion3 = Result.Companion;
        obj = Result.constructor-impl(ResultKt.createFailure(th4));
        if (Result.isSuccess-impl(obj)) {
            return (NfcDecodedReadResult) obj;
        }
        th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            th.printStackTrace();
        }
        return null;
    }
}
