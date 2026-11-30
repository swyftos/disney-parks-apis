package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInException;", "", CallDialogFragment.MESSAGE_ARGS, "", "<init>", "(Ljava/lang/String;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CheckInException extends Throwable {
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckInException() {
        String str = null;
        this(str, 1, str);
    }

    public CheckInException(@Nullable String str) {
        super(str);
    }

    public /* synthetic */ CheckInException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
