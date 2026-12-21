package com.allegion.accesshub.interfaces;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/allegion/accesshub/interfaces/IAlMAHEnvironment;", "", "baseAccessHubUrl", "", "getBaseAccessHubUrl", "()Ljava/lang/String;", "baseApiManagementUrl", "getBaseApiManagementUrl", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface IAlMAHEnvironment {
    @NotNull
    String getBaseAccessHubUrl();

    @NotNull
    String getBaseApiManagementUrl();
}
