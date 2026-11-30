package com.twobigears.audio360;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public enum EffectParam {
    FILTER_CENTER_FRQUENCY,
    FILTER_Q,
    FILTER_GAIN;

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

    EffectParam() {
        this.swigValue = SwigNext.access$008();
    }

    public static EffectParam swigToEnum(int i) {
        EffectParam[] effectParamArr = (EffectParam[]) EffectParam.class.getEnumConstants();
        if (i < effectParamArr.length && i >= 0) {
            EffectParam effectParam = effectParamArr[i];
            if (effectParam.swigValue == i) {
                return effectParam;
            }
        }
        for (EffectParam effectParam2 : effectParamArr) {
            if (effectParam2.swigValue == i) {
                return effectParam2;
            }
        }
        throw new IllegalArgumentException("No enum " + EffectParam.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    EffectParam(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    EffectParam(EffectParam effectParam) {
        int i = effectParam.swigValue;
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }
}
