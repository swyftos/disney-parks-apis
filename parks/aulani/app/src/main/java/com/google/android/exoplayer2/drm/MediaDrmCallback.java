package com.google.android.exoplayer2.drm;

import java.util.UUID;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface MediaDrmCallback {
    byte[] executeKeyRequest(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException;

    byte[] executeProvisionRequest(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) throws MediaDrmCallbackException;
}
