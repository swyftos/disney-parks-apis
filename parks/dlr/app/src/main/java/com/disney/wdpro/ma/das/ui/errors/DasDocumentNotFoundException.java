package com.disney.wdpro.ma.das.ui.errors;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasDocumentNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "documentId", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasDocumentNotFoundException extends Exception {
    public static final int $stable = 8;

    @NotNull
    private final String documentId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DasDocumentNotFoundException(@NotNull String str, @NotNull String str2) {
        super(str2);
        Intrinsics.checkNotNullParameter(str, "documentId");
        Intrinsics.checkNotNullParameter(str2, "message");
        this.documentId = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DasDocumentNotFoundException(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            str2 = "Document: " + str + " not found";
        }
        this(str, str2);
    }
}
