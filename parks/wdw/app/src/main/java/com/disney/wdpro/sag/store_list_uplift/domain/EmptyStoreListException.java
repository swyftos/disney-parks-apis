package com.disney.wdpro.sag.store_list_uplift.domain;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/EmptyStoreListException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyStoreListException extends Exception {
    public static final int $stable = 8;

    public EmptyStoreListException() {
        super("No stores found");
    }
}
