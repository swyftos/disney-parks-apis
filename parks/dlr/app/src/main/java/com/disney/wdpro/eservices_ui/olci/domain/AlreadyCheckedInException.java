package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckedInContent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/AlreadyCheckedInException;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInException;", "checkedInContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;)V", "getCheckedInContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AlreadyCheckedInException extends CheckInException {
    public static final int $stable = 8;

    @Nullable
    private final CheckedInContent checkedInContent;

    public AlreadyCheckedInException(@Nullable CheckedInContent checkedInContent) {
        super(null, 1, null);
        this.checkedInContent = checkedInContent;
    }

    @Nullable
    public final CheckedInContent getCheckedInContent() {
        return this.checkedInContent;
    }
}
