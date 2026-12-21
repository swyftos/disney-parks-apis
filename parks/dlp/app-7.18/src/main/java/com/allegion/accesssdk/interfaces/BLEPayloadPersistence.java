package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.models.AccessPayload;
import com.allegion.accesssdk.models.NoTourPayload;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH&J\u0018\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\fH&J \u0010\u000f\u001a\u00020\u00032\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH&J \u0010\u0011\u001a\u00020\u00032\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\fH&¨\u0006\u0013"}, d2 = {"Lcom/allegion/accesssdk/interfaces/BLEPayloadPersistence;", "", "clear", "", "readAccessPayloadsFromPersistentStorage", "readNoTourPayloadsFromPersistentStorage", "removeAccessPayloads", "removeLegacyData", "removeNoTourPayloads", "retrieveAccessPayloads", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/models/AccessPayload;", "Lkotlin/collections/ArrayList;", "retrieveNoTourPayloads", "Lcom/allegion/accesssdk/models/NoTourPayload;", "storeAccessPayloads", "accessPayloads", "storeNoTourPayloads", "newNoTourPayloads", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface BLEPayloadPersistence {
    void clear();

    void readAccessPayloadsFromPersistentStorage();

    void readNoTourPayloadsFromPersistentStorage();

    void removeAccessPayloads();

    void removeLegacyData();

    void removeNoTourPayloads();

    @NotNull
    ArrayList<AccessPayload> retrieveAccessPayloads();

    @NotNull
    ArrayList<NoTourPayload> retrieveNoTourPayloads();

    void storeAccessPayloads(@NotNull ArrayList<AccessPayload> accessPayloads);

    void storeNoTourPayloads(@NotNull ArrayList<NoTourPayload> newNoTourPayloads);
}
