package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/ProfileAgeRangeInterface;", "", "getProfileAgeRange", "", "profileId", "", "callback", "Lcom/onetrust/otpublishers/headless/Public/DataModel/ProfileAgeRangeCallback;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ProfileAgeRangeInterface {
    @Keep
    void getProfileAgeRange(String profileId, ProfileAgeRangeCallback callback);
}
