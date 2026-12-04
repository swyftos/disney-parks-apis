package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f12798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f12799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f12801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f12802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12805k;

    a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new S.a(), new S.a(), new S.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f12799e.writeInt(-1);
        } else {
            this.f12799e.writeInt(bArr.length);
            this.f12799e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f12799e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i5) {
        this.f12799e.writeInt(i5);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f12799e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f12799e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i5 = this.f12803i;
        if (i5 >= 0) {
            int i6 = this.f12798d.get(i5);
            int iDataPosition = this.f12799e.dataPosition();
            this.f12799e.setDataPosition(i6);
            this.f12799e.writeInt(iDataPosition - i6);
            this.f12799e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f12799e;
        int iDataPosition = parcel.dataPosition();
        int i5 = this.f12804j;
        if (i5 == this.f12800f) {
            i5 = this.f12801g;
        }
        return new a(parcel, iDataPosition, i5, this.f12802h + "  ", this.f12795a, this.f12796b, this.f12797c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        return this.f12799e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int i5 = this.f12799e.readInt();
        if (i5 < 0) {
            return null;
        }
        byte[] bArr = new byte[i5];
        this.f12799e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f12799e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i5) {
        while (this.f12804j < this.f12801g) {
            int i6 = this.f12805k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            this.f12799e.setDataPosition(this.f12804j);
            int i7 = this.f12799e.readInt();
            this.f12805k = this.f12799e.readInt();
            this.f12804j += i7;
        }
        return this.f12805k == i5;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f12799e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T q() {
        return (T) this.f12799e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f12799e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i5) {
        a();
        this.f12803i = i5;
        this.f12798d.put(i5, this.f12799e.dataPosition());
        E(0);
        E(i5);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z4) {
        this.f12799e.writeInt(z4 ? 1 : 0);
    }

    private a(Parcel parcel, int i5, int i6, String str, S.a<String, Method> aVar, S.a<String, Method> aVar2, S.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f12798d = new SparseIntArray();
        this.f12803i = -1;
        this.f12805k = -1;
        this.f12799e = parcel;
        this.f12800f = i5;
        this.f12801g = i6;
        this.f12804j = i5;
        this.f12802h = str;
    }
}
