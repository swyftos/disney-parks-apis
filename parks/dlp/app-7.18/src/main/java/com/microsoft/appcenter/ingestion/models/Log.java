package com.microsoft.appcenter.ingestion.models;

import java.util.Date;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public interface Log extends Model {
    void addTransmissionTarget(String str);

    Device getDevice();

    String getDistributionGroupId();

    UUID getSid();

    Object getTag();

    Date getTimestamp();

    Set<String> getTransmissionTargetTokens();

    String getType();

    String getUserId();

    void setDevice(Device device);

    void setDistributionGroupId(String str);

    void setSid(UUID uuid);

    void setTag(Object obj);

    void setTimestamp(Date date);

    void setUserId(String str);
}
