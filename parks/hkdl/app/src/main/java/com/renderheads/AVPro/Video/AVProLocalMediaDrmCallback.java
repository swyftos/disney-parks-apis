package com.renderheads.AVPro.Video;

import java.util.UUID;
import l6.a0;
import l6.j0;
import l6.k0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class AVProLocalMediaDrmCallback implements j0 {
    private byte[] keyResponse;

    public AVProLocalMediaDrmCallback(byte[] bArr) {
        this.keyResponse = (byte[]) z5.a.a(bArr);
    }

    public abstract /* synthetic */ j0.b executeKeyRequest(UUID uuid, a0.a aVar) throws k0;

    /* JADX INFO: renamed from: executeKeyRequest, reason: collision with other method in class */
    public byte[] m24executeKeyRequest(UUID uuid, a0.a aVar) {
        aVar.getClass();
        return this.keyResponse;
    }

    public abstract /* synthetic */ j0.b executeProvisionRequest(UUID uuid, a0.d dVar) throws k0;

    /* JADX INFO: renamed from: executeProvisionRequest, reason: collision with other method in class */
    public byte[] m25executeProvisionRequest(UUID uuid, a0.d dVar) {
        dVar.getClass();
        throw new UnsupportedOperationException();
    }
}
