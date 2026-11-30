package com.disney.wdpro.opp.dine.mvvm.wasabi.data.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/PickupMaterialErrorResponse;", "Lcom/disney/wdpro/httpclient/g0;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/httpclient/g0$a;", "getErrors", "()Ljava/util/List;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getErrorMessage", "()Ljava/lang/String;", "type", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "status", "Ljava/lang/Integer;", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "detail", "getDetail", "setDetail", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PickupMaterialErrorResponse implements g0 {
    public static final int $stable = 8;

    @Nullable
    private String detail;

    @Nullable
    private Integer status;

    @Nullable
    private String title;

    @Nullable
    private String type;

    @Nullable
    public final String getDetail() {
        return this.detail;
    }

    @NotNull
    public String getErrorMessage() {
        String str = this.detail;
        return str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str;
    }

    @NotNull
    public List<g0.a> getErrors() {
        return CollectionsKt.emptyList();
    }

    @Nullable
    public final Integer getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final void setDetail(@Nullable String str) {
        this.detail = str;
    }

    public final void setStatus(@Nullable Integer num) {
        this.status = num;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }
}
