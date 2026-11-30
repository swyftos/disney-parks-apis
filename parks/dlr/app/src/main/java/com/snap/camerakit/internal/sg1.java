package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sg1 extends dx2 {
    public int c = 0;
    public int d = 0;
    public int e = 0;

    public sg1() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 2) != 0) {
            iA += py4.b(1, this.e);
        }
        return (this.c & 1) != 0 ? py4.b(2, this.d) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 8) {
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1 || iM == 2 || iM == 3 || iM == 4) {
                        this.e = iM;
                        this.c |= 2;
                    }
                } else if (iP == 16) {
                    int iM2 = sw2Var.m();
                    switch (iM2) {
                        case 0:
                        case pf4.EVENT_DATA_FIELD_NUMBER /* 100 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER /* 200 */:
                        case n36.BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER /* 210 */:
                        case n36.BITMOJI_APP_STICKER_SEARCH_SEQUENCE_FIELD_NUMBER /* 220 */:
                        case n36.TALK_STREAMER_SESSION_FIELD_NUMBER /* 250 */:
                        case n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER /* 270 */:
                        case n36.BITMOJI_APP_REGISTRATION_EVENT_FIELD_NUMBER /* 300 */:
                        case n36.CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER /* 320 */:
                        case n36.CHEERIOS_LANDING_FAILURE_FIELD_NUMBER /* 350 */:
                        case n36.CAMERA_KIT_CONNECTED_LENSES_JOIN_FIELD_NUMBER /* 400 */:
                        case n36.CAMERA_KIT_CONNECTED_LENSES_MODAL_RESULT_FIELD_NUMBER /* 450 */:
                        case n36.ARES_TRY_ON_CAPTURE_FIELD_NUMBER /* 500 */:
                        case n36.VERIFY_COMMUNICATION_CHANNEL_SERVER_CODE_SENT_FIELD_NUMBER /* 600 */:
                        case 650:
                        case 700:
                        case 5000:
                            this.d = iM2;
                            this.c |= 1;
                            break;
                    }
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 2) != 0) {
            int i = this.e;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        if ((this.c & 1) != 0) {
            int i2 = this.d;
            py4Var.w(2, 0);
            py4Var.z(i2);
        }
        super.c(py4Var);
    }
}
