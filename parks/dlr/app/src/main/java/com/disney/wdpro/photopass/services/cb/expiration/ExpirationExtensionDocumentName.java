package com.disney.wdpro.photopass.services.cb.expiration;

import com.disney.wdpro.photopass.services.cb.CBDocumentName;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopass/services/cb/expiration/ExpirationExtensionDocumentName;", "Lcom/disney/wdpro/photopass/services/cb/CBDocumentName;", "", "docName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDocName", "()Ljava/lang/String;", "EXPIRATION_EXTENSION_SCREEN", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public enum ExpirationExtensionDocumentName implements CBDocumentName {
    EXPIRATION_EXTENSION_SCREEN("photopass-expiration-extension-screen");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String docName;

    ExpirationExtensionDocumentName(String str) {
        this.docName = str;
    }

    @NotNull
    public static EnumEntries<ExpirationExtensionDocumentName> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.photopass.services.cb.CBDocumentName
    @NotNull
    public String getDocName() {
        return this.docName;
    }
}
