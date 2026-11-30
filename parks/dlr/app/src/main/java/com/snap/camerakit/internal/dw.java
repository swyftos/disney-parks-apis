package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dw implements hx {
    public static final dw a = new dw();

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        if ((iIntValue >= 0 && iIntValue < 11) || (350 <= iIntValue && iIntValue < 361)) {
            i = 0;
        } else if (80 <= iIntValue && iIntValue < 101) {
            i = n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER;
        } else if (170 > iIntValue || iIntValue >= 191) {
            i = (260 > iIntValue || iIntValue >= 281) ? -1 : 90;
        } else {
            i = n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
        }
        return Integer.valueOf(i);
    }
}
