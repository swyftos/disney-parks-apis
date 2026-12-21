package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f22150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f22151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f22152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f22153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f22154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22157k;

    a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new S.a(), new S.a(), new S.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f22151e.writeInt(-1);
        } else {
            this.f22151e.writeInt(bArr.length);
            this.f22151e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f22151e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i10) {
        this.f22151e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f22151e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f22151e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i10 = this.f22155i;
        if (i10 >= 0) {
            int i11 = this.f22150d.get(i10);
            int iDataPosition = this.f22151e.dataPosition();
            this.f22151e.setDataPosition(i11);
            this.f22151e.writeInt(iDataPosition - i11);
            this.f22151e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f22151e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f22156j;
        if (i10 == this.f22152f) {
            i10 = this.f22153g;
        }
        return new a(parcel, iDataPosition, i10, this.f22154h + "  ", this.f22147a, this.f22148b, this.f22149c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        return this.f22151e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int i10 = this.f22151e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f22151e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f22151e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i10) {
        while (this.f22156j < this.f22153g) {
            int i11 = this.f22157k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f22151e.setDataPosition(this.f22156j);
            int i12 = this.f22151e.readInt();
            this.f22157k = this.f22151e.readInt();
            this.f22156j += i12;
        }
        return this.f22157k == i10;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f22151e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T q() {
        return (T) this.f22151e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f22151e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i10) {
        a();
        this.f22155i = i10;
        this.f22150d.put(i10, this.f22151e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z10) {
        this.f22151e.writeInt(z10 ? 1 : 0);
    }

    private a(Parcel parcel, int i10, int i11, String str, S.a<String, Method> aVar, S.a<String, Method> aVar2, S.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f22150d = new SparseIntArray();
        this.f22155i = -1;
        this.f22157k = -1;
        this.f22151e = parcel;
        this.f22152f = i10;
        this.f22153g = i11;
        this.f22156j = i10;
        this.f22154h = str;
    }
}
