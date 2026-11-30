package com.disney.wdpro.photopass.services.apiclient.titus.ext;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "", "conversationID", "correlationID", "", "withTitusBaseHeaders", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;Ljava/lang/String;)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class HttpRequestBuilderKt {
    public static final <T> void withTitusBaseHeaders(@NotNull l.d<T> dVar, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "conversationID");
        Intrinsics.checkNotNullParameter(str2, "correlationID");
        dVar.t(PhotoPassConstants.CONVERSATION_ID, str);
        dVar.t(PhotoPassConstants.TITUS_CORRELATION_ID_KEY, str2);
    }

    public static /* synthetic */ void withTitusBaseHeaders$default(l.d dVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = String.valueOf(System.currentTimeMillis());
        }
        withTitusBaseHeaders(dVar, str, str2);
    }
}
