package com.disney.wdpro.facialpass.service.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OneOneCheckResponse extends BaseResponse {
    PhotoCompareResponse data;

    public class PhotoCompareResponse {
        String comparePhoto;
        boolean compareResult;
        String firstCompareData;
        String secondCompareData;

        public PhotoCompareResponse() {
        }

        public String getComparePhotoType() {
            return this.comparePhoto;
        }

        public String getFirstCompareData() {
            return this.firstCompareData;
        }

        public String getSecondCompareData() {
            return this.secondCompareData;
        }

        public boolean isCheckPassed() {
            return this.compareResult;
        }
    }

    public PhotoCompareResponse getData() {
        return this.data;
    }
}
