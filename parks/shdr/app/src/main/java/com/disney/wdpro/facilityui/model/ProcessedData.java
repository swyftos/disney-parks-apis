package com.disney.wdpro.facilityui.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ProcessedData {
    private Object data;
    private ProcessedDataType dataType;

    public enum ProcessedDataType {
        DPAHeader,
        DPAContent,
        DPAFooter,
        ThemeParkHeader,
        DCSHeader,
        DCSContent,
        VipTourHeader,
        VipTourContent,
        ThemeParkContent
    }

    public ProcessedData(ProcessedDataType processedDataType, Object obj) {
        this.dataType = processedDataType;
        this.data = obj;
    }

    public Object getData() {
        return this.data;
    }

    public ProcessedDataType getDataType() {
        return this.dataType;
    }
}
