package com.twobigears.audio360;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public enum PCMType {
    FLOAT(0),
    INT16,
    INT32;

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

    PCMType() {
        this.swigValue = SwigNext.access$008();
    }

    public static PCMType swigToEnum(int i) {
        PCMType[] pCMTypeArr = (PCMType[]) PCMType.class.getEnumConstants();
        if (i < pCMTypeArr.length && i >= 0) {
            PCMType pCMType = pCMTypeArr[i];
            if (pCMType.swigValue == i) {
                return pCMType;
            }
        }
        for (PCMType pCMType2 : pCMTypeArr) {
            if (pCMType2.swigValue == i) {
                return pCMType2;
            }
        }
        throw new IllegalArgumentException("No enum " + PCMType.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    PCMType(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    PCMType(PCMType pCMType) {
        int i = pCMType.swigValue;
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }
}
