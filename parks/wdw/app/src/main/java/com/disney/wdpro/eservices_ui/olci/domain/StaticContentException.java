package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/StaticContentException;", "Lcom/disney/wdpro/httpclient/i0;", "", "statusCode", "", CallDialogFragment.MESSAGE_ARGS, "", ResortConfigurationModel.ERROR_KEY, "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "<init>", "(ILjava/lang/String;Ljava/lang/Object;Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StaticContentException extends i0 {
    public static final int $stable = 8;

    @Nullable
    private final ResortItem resortItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticContentException(int i, @NotNull String str, @NotNull Object obj, @Nullable ResortItem resortItem) {
        super(i, str, obj);
        Intrinsics.checkNotNullParameter(str, CallDialogFragment.MESSAGE_ARGS);
        Intrinsics.checkNotNullParameter(obj, ResortConfigurationModel.ERROR_KEY);
        this.resortItem = resortItem;
    }

    @Nullable
    public final ResortItem getResortItem() {
        return this.resortItem;
    }
}
