package com.disney.ix.asset.ext;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.File;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0002H\u0000¨\u0006\u0006"}, d2 = {"verifySHA256Digest", "", "Ljava/io/File;", "digest", "", "sha256", "assets_release"}, k = 2, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FileKt {
    public static final boolean verifySHA256Digest(File file, String str) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(str, "digest");
        return StringsKt.equals(sha256(file), str, true);
    }

    public static final String sha256(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(FilesKt.readBytes(file));
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ByteArrayKt.toHex(bArrDigest);
    }
}
