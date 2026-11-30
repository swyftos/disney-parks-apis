package com.microblink.blinkcard.activity.edit;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import wg0.i;

/* JADX INFO: loaded from: classes3.dex */
public class BlinkCardEditStrings implements Parcelable {
    public static final Parcelable.Creator<BlinkCardEditStrings> CREATOR = new a();
    final String a;
    final String b;
    final String c;
    final String d;
    final String e;
    final String f;
    final String g;
    final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    final String o;
    final String p;

    public class a implements Parcelable.Creator<BlinkCardEditStrings> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlinkCardEditStrings createFromParcel(Parcel parcel) {
            return new BlinkCardEditStrings(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BlinkCardEditStrings[] newArray(int i) {
            return new BlinkCardEditStrings[i];
        }
    }

    public static class b {
        String a;
        String b;
        String c;
        String d;
        String e;
        String f;
        String g;
        String h;
        String i;
        String j;
        String k;
        String l;
        String m;
        String n;
        String o;
        String p;

        public b(Context context) {
            this.a = context.getString(i.mb_edit_results_title);
            this.b = context.getString(i.mb_edit_results_confirm);
            this.c = context.getString(i.mb_edit_default_hint);
            this.d = context.getString(i.mb_edit_results_card_number);
            this.e = context.getString(i.mb_edit_results_expiry);
            this.f = context.getString(i.mb_edit_results_iban);
            this.g = context.getString(i.mb_edit_results_security_code);
            this.h = context.getString(i.mb_edit_results_owner);
            this.i = context.getString(i.mb_edit_error_invalid_card_number);
            this.j = context.getString(i.mb_edit_error_expired);
            this.k = context.getString(i.mb_edit_error_invalid_expiry_date);
            this.l = context.getString(i.mb_edit_error_invalid_iban);
            this.m = context.getString(i.mb_edit_error_invalid_security_code);
            this.n = context.getString(i.mb_edit_error_required_field);
            this.o = context.getString(i.mb_edit_error_dialog_msg);
            this.p = context.getString(R.string.ok);
        }

        public BlinkCardEditStrings a() {
            return new BlinkCardEditStrings(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
        }
    }

    BlinkCardEditStrings(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
        this.o = str15;
        this.p = str16;
    }

    public static BlinkCardEditStrings a(Context context) {
        return new b(context).a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
    }

    BlinkCardEditStrings(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readString();
    }
}
