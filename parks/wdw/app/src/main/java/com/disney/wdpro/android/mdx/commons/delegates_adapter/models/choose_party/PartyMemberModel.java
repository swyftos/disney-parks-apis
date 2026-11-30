package com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.collect.b0;
import com.google.common.collect.g0;
import com.google.common.collect.g2;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public class PartyMemberModel implements Parcelable, g {
    public static final Parcelable.Creator<PartyMemberModel> CREATOR = new a();
    public static final int VIEW_TYPE = 10008;
    protected String avatarImageUrl;
    private boolean disabled;
    private String firstName;
    private String fullName;
    protected boolean gxpEligible;
    private final String id;
    private String lastName;
    private boolean loggedUser;
    private final int mepSerialNumber;
    private final String suffix;

    class a implements Parcelable.Creator<PartyMemberModel> {
        a() {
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

    public static List<PartyMemberModel> c(List<Profile> list, final String str, final boolean z) {
        return g0.q(list).y(new k() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.a
            public final Object apply(Object obj) {
                return PartyMemberModel.r((Profile) obj, str, z);
            }
        }).u();
    }

    public static <T extends PartyMemberModel> Comparator<T> j() {
        return new Comparator() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                PartyMemberModel partyMemberModel = (PartyMemberModel) obj;
                PartyMemberModel partyMemberModel2 = (PartyMemberModel) obj2;
                return b0.k().i(partyMemberModel.m(), partyMemberModel2.m()).g(Integer.valueOf(partyMemberModel.i()), Integer.valueOf(partyMemberModel2.i()), g2.natural().nullsFirst()).g(PartyMemberModel.q(partyMemberModel.h()), PartyMemberModel.q(partyMemberModel2.h()), g2.natural().nullsFirst()).g(PartyMemberModel.q(partyMemberModel.e()), PartyMemberModel.q(partyMemberModel2.e()), g2.natural().nullsFirst()).g(PartyMemberModel.q(partyMemberModel.k()), PartyMemberModel.q(partyMemberModel2.k()), g2.natural().nullsFirst()).j();
            }
        };
    }

    private void n(Context context) {
        if (m()) {
            this.fullName = context.getResources().getString(vk.k.party_member_full_name_guest_pass, Integer.valueOf(this.mepSerialNumber));
            return;
        }
        if (this.suffix != null) {
            this.fullName = context.getResources().getString(vk.k.party_member_suffix, this.suffix);
        }
        if (!this.loggedUser) {
            this.fullName = l.k(" ").l().g(this.fullName, context.getResources().getString(vk.k.party_member_full_name, this.firstName, this.lastName), new Object[0]);
            return;
        }
        this.fullName = l.k(" ").l().g(this.fullName, context.getResources().getString(vk.k.party_member_full_name, this.firstName, this.lastName), new Object[]{m.a(context.getString(vk.k.party_member_full_name_logged_user))});
    }

    public static String q(String str) {
        return str != null ? str.toLowerCase() : C4Constants.LogDomain.DEFAULT;
    }

    public static PartyMemberModel r(Profile profile, String str, boolean z) {
        boolean z2 = false;
        int iIntValue = (profile.getMepSerialNumber() == null || !TextUtils.isDigitsOnly(profile.getMepSerialNumber())) ? 0 : Integer.valueOf(profile.getMepSerialNumber()).intValue();
        String imageAvatar = profile.getAvatar() != null ? profile.getAvatar().getImageAvatar() : null;
        boolean z3 = profile.getXid() != null && profile.getXid().equals(str);
        PartyMemberModel partyMemberModel = new PartyMemberModel(profile.getXid(), profile.getSuffix(), profile.getFirstName(), profile.getLastName(), iIntValue, imageAvatar, true, z3);
        if (z3 && z) {
            z2 = true;
        }
        partyMemberModel.p(z2);
        return partyMemberModel;
    }

    public String d() {
        return this.avatarImageUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.firstName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PartyMemberModel) {
            return o((PartyMemberModel) obj);
        }
        return false;
    }

    public String f(Context context) {
        if (this.fullName == null) {
            n(context);
        }
        return this.fullName;
    }

    public String g() {
        return this.id;
    }

    public int getViewType() {
        return VIEW_TYPE;
    }

    public String h() {
        return this.lastName;
    }

    public int hashCode() {
        return o.b(new Object[]{this.id, this.firstName, this.lastName, Integer.valueOf(this.mepSerialNumber)});
    }

    public int i() {
        return this.mepSerialNumber;
    }

    public String k() {
        return this.suffix;
    }

    public boolean l() {
        return this.disabled;
    }

    public boolean m() {
        return this.mepSerialNumber != 0;
    }

    protected boolean o(PartyMemberModel partyMemberModel) {
        return o.a(Integer.valueOf(this.mepSerialNumber), Integer.valueOf(partyMemberModel.mepSerialNumber)) && o.a(this.firstName, partyMemberModel.firstName) && o.a(this.lastName, partyMemberModel.lastName) && o.a(this.id, partyMemberModel.id);
    }

    public void p(boolean z) {
        this.disabled = z;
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
        parcel.writeByte(this.disabled ? (byte) 1 : (byte) 0);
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
        this.disabled = parcel.readByte() != 0;
    }
}
