package com.looksery.sdk.media;

/* JADX INFO: loaded from: classes3.dex */
public interface SequentialVideoStreamFactory {

    public enum Noop implements SequentialVideoStreamFactory {
        INSTANCE;

        @Override // com.looksery.sdk.media.SequentialVideoStreamFactory
        public SequentialVideoStream createVideoStream(String str) {
            return null;
        }
    }

    SequentialVideoStream createVideoStream(String str);
}
