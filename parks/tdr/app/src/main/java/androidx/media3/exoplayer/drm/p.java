package androidx.media3.exoplayer.drm;

import java.util.UUID;

/* JADX INFO: compiled from: MediaDrmCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface p {
    byte[] a(UUID uuid, m.a aVar) throws MediaDrmCallbackException;

    byte[] b(UUID uuid, m.d dVar) throws MediaDrmCallbackException;
}
