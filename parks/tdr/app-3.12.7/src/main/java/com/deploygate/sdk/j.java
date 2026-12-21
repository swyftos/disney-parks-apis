package com.deploygate.sdk;

import com.deploygate.service.IDeployGateSdkService;

/* JADX INFO: compiled from: ILogcatInstructionSerializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f25593a = new a();

    void a();

    void b(IDeployGateSdkService iDeployGateSdkService);

    void c();

    boolean d(String str);

    boolean e();

    void setEnabled(boolean z10);

    /* JADX INFO: compiled from: ILogcatInstructionSerializer.java */
    class a implements j {
        a() {
        }

        @Override // com.deploygate.sdk.j
        public boolean d(String str) {
            return false;
        }

        @Override // com.deploygate.sdk.j
        public boolean e() {
            return false;
        }

        @Override // com.deploygate.sdk.j
        public void setEnabled(boolean z10) {
            String.valueOf(z10);
        }

        @Override // com.deploygate.sdk.j
        public void a() {
        }

        @Override // com.deploygate.sdk.j
        public void c() {
        }

        @Override // com.deploygate.sdk.j
        public void b(IDeployGateSdkService iDeployGateSdkService) {
        }
    }
}
