package com.disney.wdpro.mblecore.data;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleTokenManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "", "fetchAndStoreToken", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "swid", "", "fetchAndStoreTokenSynchronously", "FetchAndStoreTokenEvent", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleTokenManager {
    @UIEvent
    FetchAndStoreTokenEvent fetchAndStoreToken(String swid);

    FetchAndStoreTokenEvent fetchAndStoreTokenSynchronously(String swid);

    /* JADX INFO: compiled from: MbleTokenManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "()V", "errorType", "", "getErrorType", "()Ljava/lang/Integer;", "setErrorType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchAndStoreTokenEvent extends ResponseEvent<HashMap<String, String>> {
        private Integer errorType;

        public final Integer getErrorType() {
            return this.errorType;
        }

        public final void setErrorType(Integer num) {
            this.errorType = num;
        }
    }
}
