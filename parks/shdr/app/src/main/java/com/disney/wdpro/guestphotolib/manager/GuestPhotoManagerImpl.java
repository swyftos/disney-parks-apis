package com.disney.wdpro.guestphotolib.manager;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.guestphotolib.model.DirtyWordCheck;
import com.disney.wdpro.guestphotolib.model.GuestEditNickNameEvent;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManagerImpl;", "Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager;", "apiClient", "Lcom/disney/wdpro/guestphotolib/services/GuestPhotoApiClient;", "<init>", "(Lcom/disney/wdpro/guestphotolib/services/GuestPhotoApiClient;)V", "getGuestImage", "Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager$GuestImageDatesEvent;", FacialPassConstants.KEY_REQUEST_VISUAL_ID, "", "updateNickName", "Lcom/disney/wdpro/guestphotolib/model/GuestEditNickNameEvent;", "id", "nickName", "guest-photo-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GuestPhotoManagerImpl implements GuestPhotoManager {
    private final GuestPhotoApiClient apiClient;

    @Inject
    public GuestPhotoManagerImpl(GuestPhotoApiClient apiClient) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        this.apiClient = apiClient;
    }

    @Override // com.disney.wdpro.guestphotolib.manager.GuestPhotoManager
    public GuestPhotoManager.GuestImageDatesEvent getGuestImage(String visualId) {
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        GuestPhotoManager.GuestImageDatesEvent guestImageDatesEvent = new GuestPhotoManager.GuestImageDatesEvent();
        try {
            guestImageDatesEvent.setResult(this.apiClient.getGuestImage(visualId));
            return guestImageDatesEvent;
        } catch (Exception e) {
            guestImageDatesEvent.setException(e);
            ExceptionHandler.normal(e).handleException();
            return guestImageDatesEvent;
        }
    }

    @Override // com.disney.wdpro.guestphotolib.manager.GuestPhotoManager
    public GuestEditNickNameEvent updateNickName(String id, String nickName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        GuestEditNickNameEvent guestEditNickNameEvent = new GuestEditNickNameEvent(false);
        try {
            DirtyWordCheck dirtyWordCheckCheckForNickName = this.apiClient.checkForNickName(nickName);
            Intrinsics.checkNotNull(dirtyWordCheckCheckForNickName);
            if (dirtyWordCheckCheckForNickName.isDirtyWordFound()) {
                return new GuestEditNickNameEvent(true);
            }
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
        }
        try {
            this.apiClient.updateNickName(id, nickName);
            guestEditNickNameEvent.setResult(true);
        } catch (IOException e2) {
            guestEditNickNameEvent.setResult(false);
            guestEditNickNameEvent.setException(e2);
        }
        return guestEditNickNameEvent;
    }
}
