package vt;

import android.net.Uri;
import android.nfc.NdefRecord;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.b;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lvt/a;", "Lqt/b;", "<init>", "()V", "Landroid/nfc/Tag;", "tag", StringUtils.EMPTY, "d", "(Landroid/nfc/Tag;)Ljava/lang/String;", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {
    @Nullable
    public final String d(@NotNull Tag tag) {
        Object obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Ndef ndef = Ndef.get(tag);
        if (ndef == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            NdefRecord[] records = ndef.getCachedNdefMessage().getRecords();
            Intrinsics.checkNotNull(records);
            byte[] payload = ((NdefRecord) ArraysKt.first(records)).getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            obj = Result.constructor-impl(Uri.parse(new String(payload, Charsets.UTF_8)).getQueryParameter("vid"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            return (String) obj;
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        return null;
    }
}
