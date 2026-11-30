package com.disney.wdpro.guestphotolib.services;

import com.disney.wdpro.guestphotolib.model.DirtyWordCheck;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface GuestPhotoApiClient {
    DirtyWordCheck checkForNickName(String str) throws IOException;

    @CacheEvict(regions = {"guest_image"})
    void cleanGuestImageCache();

    GuestImageModel getGuestImage(String str) throws Exception;

    Response updateNickName(String str, String str2) throws IOException;
}
