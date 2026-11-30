package org.chromium.base;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class IAndroidInfo implements Parcelable {
    public static final Parcelable.Creator<IAndroidInfo> CREATOR = new a();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String k;
    public String l;
    public String n;
    public String o;
    public String p;
    public boolean j = false;
    public int m = 0;

    class a implements Parcelable.Creator<IAndroidInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IAndroidInfo createFromParcel(Parcel parcel) {
            IAndroidInfo iAndroidInfo = new IAndroidInfo();
            iAndroidInfo.a(parcel);
            return iAndroidInfo;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IAndroidInfo[] newArray(int i) {
            return new IAndroidInfo[i];
        }
    }

    public final void a(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int i = parcel.readInt();
        try {
            if (i < 4) {
                throw new BadParcelableException("Parcelable too small");
            }
            if (parcel.dataPosition() - iDataPosition < i) {
                this.a = parcel.readString();
                if (parcel.dataPosition() - iDataPosition < i) {
                    this.b = parcel.readString();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        this.c = parcel.readString();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            this.d = parcel.readString();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                this.e = parcel.readString();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    this.f = parcel.readString();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        this.g = parcel.readString();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            this.h = parcel.readString();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                this.i = parcel.readString();
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    this.j = parcel.readInt() != 0;
                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                        this.k = parcel.readString();
                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                            this.l = parcel.readString();
                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                this.m = parcel.readInt();
                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                    this.n = parcel.readString();
                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                        this.o = parcel.readString();
                                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                                            this.p = parcel.readString();
                                                                            if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                                                throw new BadParcelableException("Overflow in the size of parcelable");
                                                                            }
                                                                        } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                                            throw new BadParcelableException("Overflow in the size of parcelable");
                                                                        }
                                                                    } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                                        throw new BadParcelableException("Overflow in the size of parcelable");
                                                                    }
                                                                } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                                                }
                                                            } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                                throw new BadParcelableException("Overflow in the size of parcelable");
                                                            }
                                                        } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                            throw new BadParcelableException("Overflow in the size of parcelable");
                                                        }
                                                    } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                        throw new BadParcelableException("Overflow in the size of parcelable");
                                                    }
                                                } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                                }
                                            } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                                throw new BadParcelableException("Overflow in the size of parcelable");
                                            }
                                        } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                            throw new BadParcelableException("Overflow in the size of parcelable");
                                        }
                                    } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                        throw new BadParcelableException("Overflow in the size of parcelable");
                                    }
                                } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                    throw new BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
            } else if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                throw new BadParcelableException("Overflow in the size of parcelable");
            }
            parcel.setDataPosition(iDataPosition + i);
        } catch (Throwable th) {
            if (iDataPosition > IntCompanionObject.MAX_VALUE - i) {
                throw new BadParcelableException("Overflow in the size of parcelable");
            }
            parcel.setDataPosition(iDataPosition + i);
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
