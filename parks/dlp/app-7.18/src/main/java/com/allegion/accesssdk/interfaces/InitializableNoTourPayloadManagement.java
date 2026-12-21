package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.models.NoTourPayload;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "Lcom/allegion/accesssdk/interfaces/PayloadManagement;", "Lcom/allegion/accesssdk/interfaces/Initializable;", "deleteNoTourPayload", "", "noTourPayload", "Lcom/allegion/accesssdk/models/NoTourPayload;", "retrieveNoTourPayloads", "", "accessRightID", "Ljava/util/UUID;", "deviceID", "", "(Ljava/util/UUID;Ljava/lang/String;)[Lcom/allegion/accesssdk/models/NoTourPayload;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface InitializableNoTourPayloadManagement extends PayloadManagement, Initializable {
    void deleteNoTourPayload(@NotNull NoTourPayload noTourPayload);

    @NotNull
    NoTourPayload[] retrieveNoTourPayloads(@NotNull UUID accessRightID, @NotNull String deviceID);
}
