package com.disney.wdpro.reservations_linking_ui.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.o;
import com.google.common.collect.b0;
import com.google.common.collect.g0;
import com.google.common.collect.g2;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class PartyMemberModel implements Parcelable, com.disney.wdpro.commons.adapter.g {
    public static final Parcelable.Creator<PartyMemberModel> CREATOR = new b();
    private final String avatarImageUrl;
    private boolean disable;
    private String firstName;
    private String fullName;
    protected boolean gxpEligible;
    private final String id;
    private String lastName;
    private boolean loggedUser;
    private final int mepSerialNumber;
    private final String suffix;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements Comparator<T> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(PartyMemberModel partyMemberModel, PartyMemberModel partyMemberModel2) {
            return b0.k().i(partyMemberModel.k(), partyMemberModel2.k()).g(Integer.valueOf(partyMemberModel.g()), Integer.valueOf(partyMemberModel2.g()), g2.natural().nullsFirst()).g(PartyMemberModel.o(partyMemberModel.f()), PartyMemberModel.o(partyMemberModel2.f()), g2.natural().nullsFirst()).g(PartyMemberModel.o(partyMemberModel.c()), PartyMemberModel.o(partyMemberModel2.c()), g2.natural().nullsFirst()).g(PartyMemberModel.o(partyMemberModel.i()), PartyMemberModel.o(partyMemberModel2.i()), g2.natural().nullsFirst()).j();
        }
    }

    class b implements Parcelable.Creator<PartyMemberModel> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PartyMemberModel createFromParcel(Parcel parcel) {
            return new PartyMemberModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PartyMemberModel[] newArray(int i) {
            return new PartyMemberModel[i];
        }
    }

    class c implements com.google.common.base.k<Profile, PartyMemberModel> {
        final /* synthetic */ String val$loggedXid;

        c(String str) {
            this.val$loggedXid = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PartyMemberModel apply(Profile profile) {
            return PartyMemberModel.p(profile, this.val$loggedXid);
        }
    }

    protected PartyMemberModel(String str, String str2, String str3, String str4, int i, String str5, boolean z, boolean z2) {
        this.id = str;
        this.suffix = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.mepSerialNumber = i;
        this.avatarImageUrl = str5;
        this.gxpEligible = z;
        this.loggedUser = z2;
    }

    public static List<PartyMemberModel> a(List<Profile> list, String str) {
        return g0.q(list).y(new c(str)).u();
    }

    public static <T extends PartyMemberModel> Comparator<T> h() {
        return new a();
    }

    private void l(Context context) {
        if (k()) {
            this.fullName = com.disney.wdpro.commons.utils.m.a(context.getResources().getString(s60.h.party_member_full_name_guest_pass, Integer.valueOf(this.mepSerialNumber)));
            return;
        }
        if (this.suffix != null) {
            this.fullName = context.getResources().getString(s60.h.party_member_suffix, this.suffix);
        }
        if (!this.loggedUser) {
            this.fullName = com.google.common.base.l.k(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF).l().g(this.fullName, context.getResources().getString(s60.h.party_member_full_name, this.firstName, this.lastName), new Object[0]);
            return;
        }
        this.fullName = com.google.common.base.l.k(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF).l().g(this.fullName, context.getResources().getString(s60.h.party_member_full_name, this.firstName, this.lastName), new Object[]{com.disney.wdpro.commons.utils.m.a(context.getString(s60.h.party_member_full_name_logged_user))});
    }

    public static String o(String str) {
        return str != null ? str.toLowerCase() : "";
    }

    public static PartyMemberModel p(Profile profile, String str) {
        int iIntValue = (profile.getMepSerialNumber() == null || !TextUtils.isDigitsOnly(profile.getMepSerialNumber())) ? 0 : Integer.valueOf(profile.getMepSerialNumber()).intValue();
        String imageAvatar = profile.getAvatar() != null ? profile.getAvatar().getImageAvatar() : null;
        boolean zEquals = profile.getXid() != null ? profile.getXid().equals(str) : false;
        PartyMemberModel partyMemberModel = new PartyMemberModel(profile.getXid(), profile.getSuffix(), profile.getFirstName(), profile.getLastName(), iIntValue, imageAvatar, true, zEquals);
        partyMemberModel.n(zEquals);
        return partyMemberModel;
    }

    public String b() {
        return this.avatarImageUrl;
    }

    public String c() {
        return this.firstName;
    }

    public String d(Context context) {
        if (this.fullName == null) {
            l(context);
        }
        return this.fullName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PartyMemberModel) {
            return m((PartyMemberModel) obj);
        }
        return false;
    }

    public String f() {
        return this.lastName;
    }

    public int g() {
        return this.mepSerialNumber;
    }

    public int getViewType() {
        return 1;
    }

    public int hashCode() {
        return o.b(new Object[]{this.id, this.firstName, this.lastName, Integer.valueOf(this.mepSerialNumber)});
    }

    public String i() {
        return this.suffix;
    }

    public boolean j() {
        return this.disable;
    }

    public boolean k() {
        return this.mepSerialNumber != 0;
    }

    protected boolean m(PartyMemberModel partyMemberModel) {
        return o.a(Integer.valueOf(this.mepSerialNumber), Integer.valueOf(partyMemberModel.mepSerialNumber)) && o.a(this.firstName, partyMemberModel.firstName) && o.a(this.lastName, partyMemberModel.lastName) && o.a(this.id, partyMemberModel.id);
    }

    public void n(boolean z) {
        this.disable = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.suffix);
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.fullName);
        parcel.writeInt(this.mepSerialNumber);
        parcel.writeString(this.avatarImageUrl);
        parcel.writeByte(this.gxpEligible ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.loggedUser ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disable ? (byte) 1 : (byte) 0);
    }

    protected PartyMemberModel(Parcel parcel) {
        this.id = parcel.readString();
        this.suffix = parcel.readString();
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.fullName = parcel.readString();
        this.mepSerialNumber = parcel.readInt();
        this.avatarImageUrl = parcel.readString();
        this.gxpEligible = parcel.readByte() != 0;
        this.loggedUser = parcel.readByte() != 0;
        this.disable = parcel.readByte() != 0;
    }
}
