package com.go.disney.disneycruise.dcl_vga.domain;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VirtualAssistantRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;", "", "", "shipName", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationResponse;", "authenticate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCastawayId", "()Ljava/lang/String;", "getShipName", "", "setIsDeeplinkPressed", "()V", "getOverrideShipName", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface VirtualAssistantRepository {
    Object authenticate(String str, Continuation<? super VirtualAssistantAuthenticationResponse> continuation);

    String getCastawayId();

    String getOverrideShipName();

    String getShipName();

    void setIsDeeplinkPressed();

    /* JADX INFO: compiled from: VirtualAssistantRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class DefaultImpls {
        public static /* synthetic */ Object authenticate$default(VirtualAssistantRepository virtualAssistantRepository, String str, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: authenticate");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return virtualAssistantRepository.authenticate(str, continuation);
        }
    }
}
