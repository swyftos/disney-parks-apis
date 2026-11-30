package com.looksery.sdk.media;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
