package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaContext.java */
/* JADX INFO: loaded from: classes2.dex */
enum MediaPlayBackState {
    Init,
    Play,
    Pause,
    Buffer,
    Seek,
    Stall;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.media.internal.MediaPlayBackState$1, reason: invalid class name */
    /* JADX INFO: compiled from: MediaContext.java */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState;

        static {
            int[] iArr = new int[MediaPlayBackState.values().length];
            $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState = iArr;
            try {
                iArr[MediaPlayBackState.Init.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Play.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Pause.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Buffer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Seek.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Stall.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[ordinal()]) {
            case 1:
                return "Init";
            case 2:
                return "Play";
            case 3:
                return "Pause";
            case 4:
                return "Buffer";
            case 5:
                return "Seek";
            case 6:
                return "Stall";
            default:
                return name();
        }
    }
}
