package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public interface UserDataProvider<T> {
    T provideUserData(UserBaseProfile userBaseProfile, String str) throws IOException;

    String refreshJwtToken(String str, String str2, String str3) throws IOException;
}
