package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public interface UserDataProvider<T> {
    T provideUserData(UserBaseProfile userBaseProfile, String str) throws IOException;

    String refreshJwtToken(String str, String str2, String str3) throws IOException;
}
