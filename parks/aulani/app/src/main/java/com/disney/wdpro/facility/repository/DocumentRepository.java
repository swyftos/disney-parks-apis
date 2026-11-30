package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DocumentRepository<T> {
    @Nullable
    Result<T> getDocumentFromDb();

    @Nonnull
    String getDocumentMetaId();
}
