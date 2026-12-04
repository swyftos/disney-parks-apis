package com.deploygate.sdk;

import com.deploygate.service.IDeployGateSdkService;

/* JADX INFO: compiled from: ILogcatInstructionSerializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f16115a = new a();

    void a();

    void b(IDeployGateSdkService iDeployGateSdkService);

    void c();

    boolean d(String str);

    boolean e();

    void setEnabled(boolean z4);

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
        public void setEnabled(boolean z4) {
            String.valueOf(z4);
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
