package com.disney.wdpro.payments.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public interface PaymentsEnvironment {
    PaymentServiceEnv getPaymentServiceEnvironment();

    public enum PaymentServiceEnv {
        LOCAL("local"),
        LATEST("latest"),
        STAGE("stage"),
        LOAD("load"),
        SHADOW("shadow"),
        TEST("test"),
        PROD("prod");

        private final String name;

        PaymentServiceEnv(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public enum PaymentSheetChannelType {
        CNP_GUEST("CNP_GUEST"),
        CNP_CAST("CNP_CAST"),
        ENT("ENT");

        private final String name;

        PaymentSheetChannelType(String str) {
            this.name = str;
        }
    }

    default PaymentSheetChannelType getPaymentSheetChannelType() {
        return PaymentSheetChannelType.CNP_GUEST;
    }
}
