package p062e8;

import L7.PhotoOrderCheckoutBillingAddress;
import L7.U;
import R9.G;
import Ua.p;
import Ua.s;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.e1;

/* JADX INFO: renamed from: e8.i, reason: from toString */
/* JADX INFO: compiled from: PhotoAddressInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010*\u001a\u0004\b+\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b,\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b5\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b9\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b;\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u0010\"R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00140>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b/\u0010AR\u0014\u0010E\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0014\u0010I\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010DR\u0014\u0010K\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010DR\u0014\u0010M\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010DR\u0014\u0010O\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010DR\u0014\u0010Q\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010DR\u0014\u0010S\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010DR\u0011\u0010T\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b?\u0010DR\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00140>8F¢\u0006\u0006\u001a\u0004\b-\u0010AR\u0011\u0010X\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\b<\u0010W¨\u0006Y"}, d2 = {"Le8/i;", "", "", "userName", "firstName", "lastName", "kana", "genderValue", "Ljava/util/Date;", "dateOfBirth", "Le8/t;", "postalCode", "stateProvinceName", "line1", "line2", "phoneNumber", "email", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Le8/t;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "LR9/G;", "errorTypes", "Lza/G;", "a", "(Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "v", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "LL7/U;", "photoCategory", "LL7/Y;", "w", "(LL7/U;)LL7/Y;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserName", "b", "c", "f", "d", "e", "getGenderValue", "Ljava/util/Date;", "getDateOfBirth", "()Ljava/util/Date;", "g", "Le8/t;", "j", "()Le8/t;", "h", "k", "i", "l", "getEmail", "", "m", "Ljava/util/List;", "()Ljava/util/List;", "inputErrorsRequired", "u", "()Z", "isValidPostalCodeLength", "t", "isValidPostalCodeCharacters", "o", "isValidLine1Length", "n", "isValidLine1Characters", "q", "isValidLine2Length", "p", "isValidLine2Characters", "s", "isValidPhoneNumberLength", "r", "isValidPhoneNumberCharacters", "isFilled", "inputErrors", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "toPhotoShippingAddress", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoAddressInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String userName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String firstName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String kana;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String genderValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date dateOfBirth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final PostalCode postalCode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String stateProvinceName;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String line1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String line2;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String phoneNumber;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final String email;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<G> inputErrorsRequired;

    /* JADX INFO: renamed from: e8.i$a */
    /* JADX INFO: compiled from: PhotoAddressInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33091a;

        static {
            int[] iArr = new int[U.values().length];
            try {
                iArr[U.CD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U.DL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33091a = iArr;
        }
    }

    public PhotoAddressInfo(String str, String firstName, String lastName, String kana, String str2, Date date, PostalCode postalCode, String stateProvinceName, String line1, String line2, String phoneNumber, String str3) {
        C4448t.f(firstName, "firstName");
        C4448t.f(lastName, "lastName");
        C4448t.f(kana, "kana");
        C4448t.f(postalCode, "postalCode");
        C4448t.f(stateProvinceName, "stateProvinceName");
        C4448t.f(line1, "line1");
        C4448t.f(line2, "line2");
        C4448t.f(phoneNumber, "phoneNumber");
        this.userName = str;
        this.firstName = firstName;
        this.lastName = lastName;
        this.kana = kana;
        this.genderValue = str2;
        this.dateOfBirth = date;
        this.postalCode = postalCode;
        this.stateProvinceName = stateProvinceName;
        this.line1 = line1;
        this.line2 = line2;
        this.phoneNumber = phoneNumber;
        this.email = str3;
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        this.inputErrorsRequired = C4423q.c1(arrayList);
    }

    private final void a(List<G> errorTypes) {
        if (s.i0(this.lastName)) {
            errorTypes.add(G.LAST_NAME_INPUT);
        } else if (e1.g(this.lastName)) {
            errorTypes.add(G.LAST_NAME_MIXTURE_OF_FULL_AND_HALF);
        } else if (e1.h(this.lastName)) {
            errorTypes.add(G.LAST_NAME_CHARACTER_LIMIT);
        }
        if (s.i0(this.firstName)) {
            errorTypes.add(G.FIRST_NAME_INPUT);
        } else if (e1.g(this.firstName)) {
            errorTypes.add(G.FIRST_NAME_MIXTURE_OF_FULL_AND_HALF);
        } else if (e1.h(this.firstName)) {
            errorTypes.add(G.FIRST_NAME_CHARACTER_LIMIT);
        }
    }

    private final boolean n() {
        return !s.T(this.line1, ":", false, 2, null);
    }

    private final boolean o() {
        return this.line1.length() < 22;
    }

    private final boolean p() {
        return !s.T(this.line2, ":", false, 2, null);
    }

    private final boolean q() {
        return this.line2.length() < 26;
    }

    private final boolean r() {
        return !new p("[^0-9]").b(this.phoneNumber);
    }

    private final boolean s() {
        return this.phoneNumber.length() < 12;
    }

    private final boolean t() {
        return !new p("[^0-9]").b(this.postalCode.getPostalCode());
    }

    private final boolean u() {
        return this.postalCode.getPostalCode().length() == 7;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public final List<G> c() {
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        if (s.i0(this.kana)) {
            arrayList.add(G.NAME_KANA_INPUT);
        } else {
            if (this.kana.length() >= 17) {
                arrayList.add(G.NAME_KANA_CHARACTER_LIMIT);
            }
            if (new p("[^\\u3040-\\u309F\\u30A0-\\u30FF\\u30FC\\u3000]").b(this.kana)) {
                arrayList.add(G.NAME_KANA_CONTAIN_EXCEPT_DOUBLE_BYTE_KANA_CHARACTER);
            }
        }
        if (s.i0(this.postalCode.getPostalCode())) {
            arrayList.add(G.POSTAL_CODE_INPUT);
        } else {
            if (!u()) {
                arrayList.add(G.POSTAL_CODE_CHARACTER_COUNT);
            }
            if (!t()) {
                arrayList.add(G.POSTAL_CODE_CONTAIN_EXCEPT_SINGLE_BYTE_NUM_CHARACTER);
            }
        }
        if (s.i0(this.line1)) {
            arrayList.add(G.CITY_INPUT);
        }
        if (!o()) {
            arrayList.add(G.CITY_CHARACTER_LIMIT);
        }
        if (!n()) {
            arrayList.add(G.CITY_CONTAIN_SINGLE_BYTE_COLON_CHARACTER);
        }
        if (s.i0(this.line2)) {
            arrayList.add(G.ADDRESS_AND_BUILDING_NAME_INPUT);
        }
        if (!q()) {
            arrayList.add(G.ADDRESS_AND_BUILDING_NAME_CHARACTER_LIMIT);
        }
        if (!p()) {
            arrayList.add(G.ADDRESS_AND_BUILDING_NAME_CONTAIN_SINGLE_BYTE_COLON_CHARACTER);
        }
        if (s.i0(this.phoneNumber)) {
            arrayList.add(G.PHONE_NUMBER_INPUT);
            return arrayList;
        }
        if (!s()) {
            arrayList.add(G.PHONE_NUMBER_CHARACTER_LIMIT);
        }
        if (!r()) {
            arrayList.add(G.PHONE_NUMBER_CONTAIN_EXCEPT_SINGLE_BYTE_NUM_CHARACTER);
        }
        return arrayList;
    }

    public final List<G> d() {
        return this.inputErrorsRequired;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getKana() {
        return this.kana;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAddressInfo)) {
            return false;
        }
        PhotoAddressInfo photoAddressInfo = (PhotoAddressInfo) other;
        return C4448t.a(this.userName, photoAddressInfo.userName) && C4448t.a(this.firstName, photoAddressInfo.firstName) && C4448t.a(this.lastName, photoAddressInfo.lastName) && C4448t.a(this.kana, photoAddressInfo.kana) && C4448t.a(this.genderValue, photoAddressInfo.genderValue) && C4448t.a(this.dateOfBirth, photoAddressInfo.dateOfBirth) && C4448t.a(this.postalCode, photoAddressInfo.postalCode) && C4448t.a(this.stateProvinceName, photoAddressInfo.stateProvinceName) && C4448t.a(this.line1, photoAddressInfo.line1) && C4448t.a(this.line2, photoAddressInfo.line2) && C4448t.a(this.phoneNumber, photoAddressInfo.phoneNumber) && C4448t.a(this.email, photoAddressInfo.email);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLine2() {
        return this.line2;
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.kana.hashCode()) * 31;
        String str2 = this.genderValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Date date = this.dateOfBirth;
        int iHashCode3 = (((((((((((iHashCode2 + (date == null ? 0 : date.hashCode())) * 31) + this.postalCode.hashCode()) * 31) + this.stateProvinceName.hashCode()) * 31) + this.line1.hashCode()) * 31) + this.line2.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31;
        String str3 = this.email;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final PostalCode getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getStateProvinceName() {
        return this.stateProvinceName;
    }

    public final PhotoShippingAddress l() {
        return new PhotoShippingAddress(this.lastName, this.firstName, this.kana, this.postalCode.getPostalCode(), this.stateProvinceName, this.line1, this.line2, this.phoneNumber);
    }

    public final boolean m() {
        String str;
        String str2;
        String str3 = this.userName;
        return (str3 == null || !(s.i0(str3) ^ true) || (str = this.genderValue) == null || !(s.i0(str) ^ true) || this.dateOfBirth == null || (str2 = this.email) == null || !(s.i0(str2) ^ true)) ? false : true;
    }

    public String toString() {
        return "PhotoAddressInfo(userName=" + this.userName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", kana=" + this.kana + ", genderValue=" + this.genderValue + ", dateOfBirth=" + this.dateOfBirth + ", postalCode=" + this.postalCode + ", stateProvinceName=" + this.stateProvinceName + ", line1=" + this.line1 + ", line2=" + this.line2 + ", phoneNumber=" + this.phoneNumber + ", email=" + this.email + ")";
    }

    public final PhotoBillingAddress v() {
        String str = this.lastName;
        String str2 = this.firstName;
        String str3 = this.kana;
        String postalCode = this.postalCode.getPostalCode();
        String str4 = this.stateProvinceName;
        String str5 = this.line1;
        String str6 = this.line2;
        String str7 = this.phoneNumber;
        String str8 = this.email;
        if (str8 == null) {
            str8 = "";
        }
        return new PhotoBillingAddress(str, str2, str3, postalCode, str4, str5, str6, str7, str8);
    }

    public final PhotoOrderCheckoutBillingAddress w(U photoCategory) {
        C4448t.f(photoCategory, "photoCategory");
        int i10 = a.f33091a[photoCategory.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String str = this.lastName;
            String str2 = this.firstName;
            String str3 = this.email;
            return new PhotoOrderCheckoutBillingAddress(str, str2, null, null, null, null, null, null, str3 == null ? "" : str3);
        }
        String str4 = this.lastName;
        String str5 = this.firstName;
        String str6 = this.kana;
        String postalCode = this.postalCode.getPostalCode();
        String str7 = this.stateProvinceName;
        String str8 = this.line1;
        String str9 = this.line2;
        String str10 = this.phoneNumber;
        String str11 = this.email;
        return new PhotoOrderCheckoutBillingAddress(str4, str5, str6, postalCode, str7, str8, str9, str10, str11 == null ? "" : str11);
    }
}
