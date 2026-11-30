package com.snap.camerakit.internal;

import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sn extends dx2 {
    public int c = 0;
    public int d = 0;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public int i = 0;
    public int j = 0;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public int p = 0;
    public int q = 0;
    public long r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public boolean v = false;
    public int w = 0;
    public int x = 0;
    public int y = 0;
    public long z = 0;
    public int A = 0;
    public int B = 0;
    public long C = 0;
    public boolean D = false;
    public int E = 0;
    public long F = 0;
    public long G = 0;
    public long H = 0;
    public long I = 0;
    public long J = 0;
    public int K = 0;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public long O = 0;
    public long P = 0;
    public long Q = 0;
    public long R = 0;
    public long S = 0;
    public long T = 0;
    public long U = 0;
    public long V = 0;
    public int W = 0;
    public boolean X = false;
    public boolean Y = false;

    public sn() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA = s90.a(1, 1, iA);
        }
        if ((this.c & 2) != 0) {
            iA = s90.a(2, 1, iA);
        }
        if ((this.c & 4) != 0) {
            iA = s90.a(3, 1, iA);
        }
        if ((this.c & 8) != 0) {
            iA = s90.a(4, 1, iA);
        }
        if ((this.c & 16) != 0) {
            iA += py4.b(5, this.i);
        }
        if ((this.c & 32) != 0) {
            iA += py4.b(6, this.j);
        }
        if ((this.c & 64) != 0) {
            iA = s90.a(7, 1, iA);
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            iA = s90.a(8, 1, iA);
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            iA = s90.a(9, 1, iA);
        }
        if ((this.c & 512) != 0) {
            iA = s90.a(10, 1, iA);
        }
        if ((this.c & 1024) != 0) {
            iA = s90.a(11, 1, iA);
        }
        if ((this.c & 2048) != 0) {
            iA += py4.b(12, this.p);
        }
        if ((this.c & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            iA += py4.b(13, this.q);
        }
        if ((this.c & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0) {
            iA += py4.e(14, this.r);
        }
        if ((this.c & 16384) != 0) {
            iA += py4.b(15, this.s);
        }
        if ((this.c & 32768) != 0) {
            iA += py4.b(16, this.t);
        }
        if ((this.c & 65536) != 0) {
            iA = s90.a(17, 1, iA);
        }
        if ((this.c & 131072) != 0) {
            iA = s90.a(18, 1, iA);
        }
        if ((this.c & 262144) != 0) {
            iA += py4.b(19, this.w);
        }
        if ((this.c & 524288) != 0) {
            iA += py4.b(20, this.x);
        }
        if ((this.c & 1048576) != 0) {
            iA += py4.b(21, this.y);
        }
        if ((this.c & 2097152) != 0) {
            iA += py4.e(22, this.z);
        }
        if ((this.c & 4194304) != 0) {
            iA += py4.b(23, this.A);
        }
        if ((this.c & 8388608) != 0) {
            iA += py4.b(24, this.B);
        }
        if ((this.c & 16777216) != 0) {
            iA += py4.e(25, this.C);
        }
        if ((this.c & 33554432) != 0) {
            iA = s90.a(26, 1, iA);
        }
        if ((this.c & 67108864) != 0) {
            iA += py4.b(27, this.E);
        }
        if ((this.c & 134217728) != 0) {
            iA += py4.e(28, this.F);
        }
        if ((this.c & 268435456) != 0) {
            iA += py4.e(29, this.G);
        }
        if ((this.c & 536870912) != 0) {
            iA += py4.e(30, this.H);
        }
        if ((this.c & 1073741824) != 0) {
            iA += py4.e(31, this.I);
        }
        if ((this.c & IntCompanionObject.MIN_VALUE) != 0) {
            iA += py4.e(32, this.J);
        }
        if ((this.d & 1) != 0) {
            iA += py4.b(33, this.K);
        }
        if ((this.d & 2) != 0) {
            iA += py4.b(34, this.L);
        }
        if ((this.d & 4) != 0) {
            iA += py4.b(35, this.M);
        }
        if ((this.d & 8) != 0) {
            iA += py4.b(36, this.N);
        }
        if ((this.d & 16) != 0) {
            iA += py4.e(37, this.O);
        }
        if ((this.d & 32) != 0) {
            iA += py4.e(38, this.P);
        }
        if ((this.d & 64) != 0) {
            iA += py4.e(39, this.Q);
        }
        if ((this.d & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            iA += py4.e(40, this.R);
        }
        if ((this.d & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            iA += py4.e(41, this.S);
        }
        if ((this.d & 512) != 0) {
            iA += py4.e(42, this.T);
        }
        if ((this.d & 1024) != 0) {
            iA += py4.e(43, this.U);
        }
        if ((this.d & 2048) != 0) {
            iA += py4.e(44, this.V);
        }
        if ((this.d & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            iA += py4.b(45, this.W);
        }
        if ((this.d & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0) {
            iA = s90.a(46, 1, iA);
        }
        return (this.d & 16384) != 0 ? s90.a(47, 1, iA) : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            switch (iP) {
                case 0:
                    break;
                case 8:
                    this.e = sw2Var.d();
                    this.c |= 1;
                    break;
                case 16:
                    this.f = sw2Var.d();
                    this.c |= 2;
                    break;
                case 24:
                    this.g = sw2Var.d();
                    this.c |= 4;
                    break;
                case 32:
                    this.h = sw2Var.d();
                    this.c |= 8;
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    this.i = sw2Var.m();
                    this.c |= 16;
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    this.j = sw2Var.m();
                    this.c |= 32;
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    this.k = sw2Var.d();
                    this.c |= 64;
                    break;
                case 64:
                    this.l = sw2Var.d();
                    this.c |= n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                    break;
                case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                    this.m = sw2Var.d();
                    this.c |= n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                    break;
                case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                    this.n = sw2Var.d();
                    this.c |= 512;
                    break;
                case 88:
                    this.o = sw2Var.d();
                    this.c |= 1024;
                    break;
                case 96:
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1 || iM == 2 || iM == 3 || iM == 4) {
                        this.p = iM;
                        this.c |= 2048;
                    }
                    break;
                case 104:
                    this.q = sw2Var.m();
                    this.c |= ConstantsKt.DEFAULT_BLOCK_SIZE;
                    break;
                case 112:
                    this.r = sw2Var.n();
                    this.c |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                    break;
                case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                    this.s = sw2Var.m();
                    this.c |= 16384;
                    break;
                case n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER /* 128 */:
                    this.t = sw2Var.m();
                    this.c |= 32768;
                    break;
                case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                    this.u = sw2Var.d();
                    this.c |= 65536;
                    break;
                case n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 144 */:
                    this.v = sw2Var.d();
                    this.c |= 131072;
                    break;
                case n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER /* 152 */:
                    this.w = sw2Var.m();
                    this.c |= 262144;
                    break;
                case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                    this.x = sw2Var.m();
                    this.c |= 524288;
                    break;
                case n36.MERLIN_AUTH_CONNECTION_ERROR_PAGE_VIEW_FIELD_NUMBER /* 168 */:
                    this.y = sw2Var.m();
                    this.c |= 1048576;
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                    this.z = sw2Var.n();
                    this.c |= 2097152;
                    break;
                case n36.BITMOJI_APP_DISK_CACHE_UTILIZATION_FIELD_NUMBER /* 184 */:
                    this.A = sw2Var.m();
                    this.c |= 4194304;
                    break;
                case n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER /* 192 */:
                    this.B = sw2Var.m();
                    this.c |= 8388608;
                    break;
                case n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER /* 200 */:
                    this.C = sw2Var.n();
                    this.c |= 16777216;
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FROM_CREATE_FIELD_NUMBER /* 208 */:
                    this.D = sw2Var.d();
                    this.c |= 33554432;
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_ACTION_FIELD_NUMBER /* 216 */:
                    this.E = sw2Var.m();
                    this.c |= 67108864;
                    break;
                case n36.VERIFY_KIT_EVENT_FIELD_NUMBER /* 224 */:
                    this.F = sw2Var.n();
                    this.c |= 134217728;
                    break;
                case n36.SKATE_EVENT_FIELD_NUMBER /* 232 */:
                    this.G = sw2Var.n();
                    this.c |= 268435456;
                    break;
                case n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER /* 240 */:
                    this.H = sw2Var.n();
                    this.c |= 536870912;
                    break;
                case n36.BITMOJI_APP_SETTINGS_CONTACTS_EVENT_FIELD_NUMBER /* 248 */:
                    this.I = sw2Var.n();
                    this.c |= 1073741824;
                    break;
                case n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER /* 256 */:
                    this.J = sw2Var.n();
                    this.c |= IntCompanionObject.MIN_VALUE;
                    break;
                case n36.MYLENSES_MANAGEMENT_PAGE_ACTION_FIELD_NUMBER /* 264 */:
                    this.K = sw2Var.m();
                    this.d |= 1;
                    break;
                case n36.BITMOJI_APP_INSTALL_ATTRIBUTION_EVENT_FIELD_NUMBER /* 272 */:
                    this.L = sw2Var.m();
                    this.d |= 2;
                    break;
                case n36.PHONE_VERIFY_SERVER_SUCCESS_FIELD_NUMBER /* 280 */:
                    this.M = sw2Var.m();
                    this.d |= 4;
                    break;
                case n36.CANVAS_API_AGE_GATE_QUERY_FIELD_NUMBER /* 288 */:
                    this.N = sw2Var.m();
                    this.d |= 8;
                    break;
                case 296:
                    this.O = sw2Var.n();
                    this.d |= 16;
                    break;
                case n36.SNAP_KIT_DATA_FETCH_EVENT_FIELD_NUMBER /* 304 */:
                    this.P = sw2Var.n();
                    this.d |= 32;
                    break;
                case n36.MINI_PAGEVIEW_EVENT_FIELD_NUMBER /* 312 */:
                    this.Q = sw2Var.n();
                    this.d |= 64;
                    break;
                case n36.CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER /* 320 */:
                    this.R = sw2Var.n();
                    this.d |= n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                    break;
                case n36.AB_WEB_PLATFORM_SERVER_TRIGGER_SHADOW_FIELD_NUMBER /* 328 */:
                    this.S = sw2Var.n();
                    this.d |= n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                    break;
                case n36.COGNAC_FEED_CREATE_FIELD_NUMBER /* 336 */:
                    this.T = sw2Var.n();
                    this.d |= 512;
                    break;
                case n36.COF_ETAG_LOG_EVENT_FIELD_NUMBER /* 344 */:
                    this.U = sw2Var.n();
                    this.d |= 1024;
                    break;
                case n36.CHEERIOS_SUBJECT_LOCK_SUCCESS_FIELD_NUMBER /* 352 */:
                    this.V = sw2Var.n();
                    this.d |= 2048;
                    break;
                case n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER /* 360 */:
                    this.W = sw2Var.m();
                    this.d |= ConstantsKt.DEFAULT_BLOCK_SIZE;
                    break;
                case n36.CHEERIOS_SUBJECT_LOCK_FAILURE_FIELD_NUMBER /* 368 */:
                    this.X = sw2Var.d();
                    this.d |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                    break;
                case n36.CHEERIOS_LANDING_START_FIELD_NUMBER /* 376 */:
                    this.Y = sw2Var.d();
                    this.d |= 16384;
                    break;
                default:
                    if (!d(sw2Var, iP)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            py4Var.k(1, this.e);
        }
        if ((this.c & 2) != 0) {
            py4Var.k(2, this.f);
        }
        if ((this.c & 4) != 0) {
            py4Var.k(3, this.g);
        }
        if ((this.c & 8) != 0) {
            py4Var.k(4, this.h);
        }
        if ((this.c & 16) != 0) {
            int i = this.i;
            py4Var.w(5, 0);
            py4Var.z(i);
        }
        if ((this.c & 32) != 0) {
            int i2 = this.j;
            py4Var.w(6, 0);
            py4Var.z(i2);
        }
        if ((this.c & 64) != 0) {
            py4Var.k(7, this.k);
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            py4Var.k(8, this.l);
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            py4Var.k(9, this.m);
        }
        if ((this.c & 512) != 0) {
            py4Var.k(10, this.n);
        }
        if ((this.c & 1024) != 0) {
            py4Var.k(11, this.o);
        }
        if ((this.c & 2048) != 0) {
            int i3 = this.p;
            py4Var.w(12, 0);
            py4Var.z(i3);
        }
        if ((this.c & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            int i4 = this.q;
            py4Var.w(13, 0);
            py4Var.z(i4);
        }
        if ((this.c & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0) {
            py4Var.x(14, this.r);
        }
        if ((this.c & 16384) != 0) {
            int i5 = this.s;
            py4Var.w(15, 0);
            py4Var.z(i5);
        }
        if ((this.c & 32768) != 0) {
            int i6 = this.t;
            py4Var.w(16, 0);
            py4Var.z(i6);
        }
        if ((this.c & 65536) != 0) {
            py4Var.k(17, this.u);
        }
        if ((this.c & 131072) != 0) {
            py4Var.k(18, this.v);
        }
        if ((this.c & 262144) != 0) {
            int i7 = this.w;
            py4Var.w(19, 0);
            py4Var.z(i7);
        }
        if ((this.c & 524288) != 0) {
            int i8 = this.x;
            py4Var.w(20, 0);
            py4Var.z(i8);
        }
        if ((this.c & 1048576) != 0) {
            int i9 = this.y;
            py4Var.w(21, 0);
            py4Var.z(i9);
        }
        if ((this.c & 2097152) != 0) {
            py4Var.x(22, this.z);
        }
        if ((this.c & 4194304) != 0) {
            int i10 = this.A;
            py4Var.w(23, 0);
            py4Var.z(i10);
        }
        if ((this.c & 8388608) != 0) {
            int i11 = this.B;
            py4Var.w(24, 0);
            py4Var.z(i11);
        }
        if ((this.c & 16777216) != 0) {
            py4Var.x(25, this.C);
        }
        if ((this.c & 33554432) != 0) {
            py4Var.k(26, this.D);
        }
        if ((this.c & 67108864) != 0) {
            int i12 = this.E;
            py4Var.w(27, 0);
            py4Var.z(i12);
        }
        if ((this.c & 134217728) != 0) {
            py4Var.x(28, this.F);
        }
        if ((this.c & 268435456) != 0) {
            py4Var.x(29, this.G);
        }
        if ((this.c & 536870912) != 0) {
            py4Var.x(30, this.H);
        }
        if ((this.c & 1073741824) != 0) {
            py4Var.x(31, this.I);
        }
        if ((this.c & IntCompanionObject.MIN_VALUE) != 0) {
            py4Var.x(32, this.J);
        }
        if ((this.d & 1) != 0) {
            int i13 = this.K;
            py4Var.w(33, 0);
            py4Var.z(i13);
        }
        if ((this.d & 2) != 0) {
            int i14 = this.L;
            py4Var.w(34, 0);
            py4Var.z(i14);
        }
        if ((this.d & 4) != 0) {
            int i15 = this.M;
            py4Var.w(35, 0);
            py4Var.z(i15);
        }
        if ((this.d & 8) != 0) {
            int i16 = this.N;
            py4Var.w(36, 0);
            py4Var.z(i16);
        }
        if ((this.d & 16) != 0) {
            py4Var.x(37, this.O);
        }
        if ((this.d & 32) != 0) {
            py4Var.x(38, this.P);
        }
        if ((this.d & 64) != 0) {
            py4Var.x(39, this.Q);
        }
        if ((this.d & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            py4Var.x(40, this.R);
        }
        if ((this.d & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            py4Var.x(41, this.S);
        }
        if ((this.d & 512) != 0) {
            py4Var.x(42, this.T);
        }
        if ((this.d & 1024) != 0) {
            py4Var.x(43, this.U);
        }
        if ((this.d & 2048) != 0) {
            py4Var.x(44, this.V);
        }
        if ((this.d & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            int i17 = this.W;
            py4Var.w(45, 0);
            py4Var.z(i17);
        }
        if ((this.d & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0) {
            py4Var.k(46, this.X);
        }
        if ((this.d & 16384) != 0) {
            py4Var.k(47, this.Y);
        }
        super.c(py4Var);
    }
}
