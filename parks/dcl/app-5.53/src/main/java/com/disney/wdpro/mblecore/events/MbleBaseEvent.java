package com.disney.wdpro.mblecore.events;

import com.disney.wdpro.commons.ResponseEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleBaseEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "<init>", "()V", "", "requestCode", "Ljava/lang/Integer;", "getRequestCode", "()Ljava/lang/Integer;", "setRequestCode", "(Ljava/lang/Integer;)V", "errorCode", "getErrorCode", "setErrorCode", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MbleBaseEvent extends ResponseEvent<Object> {
    private Integer errorCode;
    private Integer requestCode;

    public final void setRequestCode(Integer num) {
        this.requestCode = num;
    }

    public final void setErrorCode(Integer num) {
        this.errorCode = num;
    }
}
