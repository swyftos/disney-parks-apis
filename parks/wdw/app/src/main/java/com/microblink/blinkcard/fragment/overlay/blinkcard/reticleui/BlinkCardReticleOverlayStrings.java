package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class BlinkCardReticleOverlayStrings implements Parcelable {
    public static final Parcelable.Creator<BlinkCardReticleOverlayStrings> CREATOR = new a();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String[] p;
    public final String[] q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;

    public class a implements Parcelable.Creator<BlinkCardReticleOverlayStrings> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlinkCardReticleOverlayStrings createFromParcel(Parcel parcel) {
            return new BlinkCardReticleOverlayStrings(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BlinkCardReticleOverlayStrings[] newArray(int i) {
            return new BlinkCardReticleOverlayStrings[i];
        }
    }

    public static class b extends gg0.f<b, a> {
        private String[] c;
        private String[] d;

        public enum a {
            RECOGNITION_TIMEOUT_TITLE,
            RECOGNITION_TIMEOUT_MESSAGE,
            RETRY_BUTTON,
            FRONT_SIDE_INSTRUCTIONS,
            FLIP_CARD_INSTRUCTIONS,
            BACK_SIDE_INSTRUCTIONS,
            ERROR_MOVE_CLOSER,
            ERROR_MOVE_FARTHER,
            ERROR_CARD_TOO_CLOSE_TO_EDGE,
            ERROR_CARD_NOT_FULLY_VISIBLE,
            ERROR_SCANNING_WRONG_SIDE,
            FLASHLIGHT_WARNING_MESSAGE,
            DIALOG_INTRODUCTION_TITLE,
            DIALOG_INTRODUCTION_MESSAGE,
            DIALOG_INTRODUCTION_DONE_BUTTON,
            HELP_TOOLTIP,
            ONBOARDING_BTN_SKIP,
            ONBOARDING_BTN_DONE,
            ONBOARDING_BTN_NEXT,
            ONBOARDING_BTN_BACK,
            ONBOARDING_TITLES,
            ONBOARDING_MESSAGES,
            MANUAL_ENTRY,
            GLARE_MESSAGE
        }

        public b(Context context) {
            super(context);
            a(a.RETRY_BUTTON, b(wg0.i.mb_blinkcard_recognition_timeout_dialog_retry_button));
            a(a.FRONT_SIDE_INSTRUCTIONS, b(wg0.i.mb_instructions_scan_front_side));
            a(a.FLIP_CARD_INSTRUCTIONS, b(wg0.i.mb_instructions_flip_card));
            a(a.BACK_SIDE_INSTRUCTIONS, b(wg0.i.mb_blinkcard_other_side_instructions));
            a(a.ERROR_MOVE_CLOSER, b(wg0.i.mb_error_camera_high));
            a(a.ERROR_MOVE_FARTHER, b(wg0.i.mb_error_camera_near));
            a(a.ERROR_CARD_TOO_CLOSE_TO_EDGE, b(wg0.i.mb_blinkcard_card_too_close_to_edge));
            a(a.ERROR_CARD_NOT_FULLY_VISIBLE, b(wg0.i.mb_blinkcard_card_not_fully_visible));
            a(a.ERROR_SCANNING_WRONG_SIDE, b(wg0.i.mb_instructions_flip_card));
            a(a.RECOGNITION_TIMEOUT_TITLE, b(wg0.i.mb_blinkcard_recognition_timeout_dialog_title));
            a(a.RECOGNITION_TIMEOUT_MESSAGE, b(wg0.i.mb_blinkcard_recognition_timeout_dialog_message));
            a(a.FLASHLIGHT_WARNING_MESSAGE, b(wg0.i.mb_blinkcard_flashlight_warning_message));
            a(a.HELP_TOOLTIP, b(wg0.i.mb_onboarding_tooltip));
            a(a.DIALOG_INTRODUCTION_TITLE, b(wg0.i.mb_blinkcard_introduction_dialog_title));
            a(a.DIALOG_INTRODUCTION_MESSAGE, b(wg0.i.mb_blinkcard_introduction_dialog_message));
            a(a.DIALOG_INTRODUCTION_DONE_BUTTON, b(wg0.i.mb_btn_done));
            a(a.ONBOARDING_BTN_SKIP, b(wg0.i.mb_btn_skip));
            a(a.ONBOARDING_BTN_NEXT, b(wg0.i.mb_btn_next));
            a(a.ONBOARDING_BTN_BACK, b(wg0.i.mb_btn_back));
            a(a.ONBOARDING_BTN_DONE, b(wg0.i.mb_btn_done));
            this.c = new String[]{b(wg0.i.mb_blinkcard_onboarding_title1), b(wg0.i.mb_blinkcard_onboarding_title2), b(wg0.i.mb_blinkcard_onboarding_title3), b(wg0.i.mb_blinkcard_onboarding_title4)};
            this.d = new String[]{b(wg0.i.mb_blinkcard_onboarding_msg1), b(wg0.i.mb_blinkcard_onboarding_msg2), b(wg0.i.mb_blinkcard_onboarding_msg3), b(wg0.i.mb_blinkcard_onboarding_msg4)};
            a(a.MANUAL_ENTRY, b(wg0.i.mb_manual_entry));
            a(a.GLARE_MESSAGE, b(wg0.i.mb_blink_card_glare));
        }

        public BlinkCardReticleOverlayStrings d() {
            return new BlinkCardReticleOverlayStrings(c(a.RECOGNITION_TIMEOUT_TITLE), c(a.RECOGNITION_TIMEOUT_MESSAGE), c(a.RETRY_BUTTON), c(a.FRONT_SIDE_INSTRUCTIONS), c(a.FLIP_CARD_INSTRUCTIONS), c(a.BACK_SIDE_INSTRUCTIONS), c(a.ERROR_MOVE_CLOSER), c(a.ERROR_MOVE_FARTHER), c(a.ERROR_CARD_TOO_CLOSE_TO_EDGE), c(a.ERROR_CARD_NOT_FULLY_VISIBLE), c(a.ERROR_SCANNING_WRONG_SIDE), c(a.FLASHLIGHT_WARNING_MESSAGE), c(a.DIALOG_INTRODUCTION_TITLE), c(a.DIALOG_INTRODUCTION_MESSAGE), c(a.DIALOG_INTRODUCTION_DONE_BUTTON), c(a.HELP_TOOLTIP), c(a.ONBOARDING_BTN_SKIP), c(a.ONBOARDING_BTN_BACK), c(a.ONBOARDING_BTN_NEXT), c(a.ONBOARDING_BTN_DONE), this.c, this.d, c(a.MANUAL_ENTRY), c(a.GLARE_MESSAGE));
        }
    }

    BlinkCardReticleOverlayStrings(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String[] strArr, String[] strArr2, String str21, String str22) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.u = str4;
        this.v = str5;
        this.d = str6;
        this.e = str7;
        this.f = str8;
        this.g = str9;
        this.h = str10;
        this.i = str11;
        this.j = str12;
        this.r = str13;
        this.s = str14;
        this.t = str15;
        this.k = str16;
        this.l = str17;
        this.m = str18;
        this.n = str19;
        this.o = str20;
        this.p = strArr;
        this.q = strArr2;
        this.x = str21;
        this.w = str22;
    }

    static BlinkCardReticleOverlayStrings a(Activity activity) {
        return new b(activity).d();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.j);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeInt(this.p.length);
        parcel.writeStringArray(this.p);
        parcel.writeInt(this.q.length);
        parcel.writeStringArray(this.q);
        parcel.writeString(this.x);
        parcel.writeString(this.w);
    }

    BlinkCardReticleOverlayStrings(Parcel parcel) {
        this.c = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.j = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.r = parcel.readString();
        this.s = parcel.readString();
        this.t = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.n = parcel.readString();
        this.o = parcel.readString();
        String[] strArr = new String[parcel.readInt()];
        this.p = strArr;
        parcel.readStringArray(strArr);
        String[] strArr2 = new String[parcel.readInt()];
        this.q = strArr2;
        parcel.readStringArray(strArr2);
        this.x = parcel.readString();
        this.w = parcel.readString();
    }
}
