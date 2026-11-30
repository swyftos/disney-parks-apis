package com.twobigears.audio360;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public enum PlayState {
    PLAYING,
    PAUSED,
    STOPPED,
    INVALID;

    private final int swigValue;

    private static class SwigNext {
        private static int next;

        private SwigNext() {
        }

        static /* synthetic */ int access$008() {
            int i = next;
            next = i + 1;
            return i;
        }
    }

    PlayState() {
        this.swigValue = SwigNext.access$008();
    }

    public static PlayState swigToEnum(int i) {
        PlayState[] playStateArr = (PlayState[]) PlayState.class.getEnumConstants();
        if (i < playStateArr.length && i >= 0) {
            PlayState playState = playStateArr[i];
            if (playState.swigValue == i) {
                return playState;
            }
        }
        for (PlayState playState2 : playStateArr) {
            if (playState2.swigValue == i) {
                return playState2;
            }
        }
        throw new IllegalArgumentException("No enum " + PlayState.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    PlayState(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    PlayState(PlayState playState) {
        int i = playState.swigValue;
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }
}
