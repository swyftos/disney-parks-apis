package com.google.android.gms.dynamic;

import J4.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface IFragmentWrapper extends IInterface {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 2:
                    IObjectWrapper iObjectWrapperH = h();
                    parcel2.writeNoException();
                    a.e(parcel2, iObjectWrapperH);
                    return true;
                case 3:
                    Bundle bundleD = d();
                    parcel2.writeNoException();
                    a.d(parcel2, bundleD);
                    return true;
                case 4:
                    int iZzb = zzb();
                    parcel2.writeNoException();
                    parcel2.writeInt(iZzb);
                    return true;
                case 5:
                    IFragmentWrapper iFragmentWrapperE = e();
                    parcel2.writeNoException();
                    a.e(parcel2, iFragmentWrapperE);
                    return true;
                case 6:
                    IObjectWrapper iObjectWrapperB = b();
                    parcel2.writeNoException();
                    a.e(parcel2, iObjectWrapperB);
                    return true;
                case 7:
                    boolean zX = X();
                    parcel2.writeNoException();
                    int i3 = a.b;
                    parcel2.writeInt(zX ? 1 : 0);
                    return true;
                case 8:
                    String strI = i();
                    parcel2.writeNoException();
                    parcel2.writeString(strI);
                    return true;
                case 9:
                    IFragmentWrapper iFragmentWrapperF = f();
                    parcel2.writeNoException();
                    a.e(parcel2, iFragmentWrapperF);
                    return true;
                case 10:
                    int iC = c();
                    parcel2.writeNoException();
                    parcel2.writeInt(iC);
                    return true;
                case 11:
                    boolean Z = Z();
                    parcel2.writeNoException();
                    int i4 = a.b;
                    parcel2.writeInt(Z ? 1 : 0);
                    return true;
                case 12:
                    IObjectWrapper iObjectWrapperA = a();
                    parcel2.writeNoException();
                    a.e(parcel2, iObjectWrapperA);
                    return true;
                case 13:
                    boolean zR = R();
                    parcel2.writeNoException();
                    int i9 = a.b;
                    parcel2.writeInt(zR ? 1 : 0);
                    return true;
                case 14:
                    boolean zX2 = x();
                    parcel2.writeNoException();
                    int i10 = a.b;
                    parcel2.writeInt(zX2 ? 1 : 0);
                    return true;
                case 15:
                    boolean zQ = q();
                    parcel2.writeNoException();
                    int i11 = a.b;
                    parcel2.writeInt(zQ ? 1 : 0);
                    return true;
                case 16:
                    boolean zD = D();
                    parcel2.writeNoException();
                    int i12 = a.b;
                    parcel2.writeInt(zD ? 1 : 0);
                    return true;
                case 17:
                    boolean zA = A();
                    parcel2.writeNoException();
                    int i13 = a.b;
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 18:
                    boolean zB = B();
                    parcel2.writeNoException();
                    int i14 = a.b;
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case 19:
                    boolean zY = Y();
                    parcel2.writeNoException();
                    int i15 = a.b;
                    parcel2.writeInt(zY ? 1 : 0);
                    return true;
                case 20:
                    IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                    a.b(parcel);
                    P3(iObjectWrapperS);
                    parcel2.writeNoException();
                    return true;
                case 21:
                    boolean zF = a.f(parcel);
                    a.b(parcel);
                    s2(zF);
                    parcel2.writeNoException();
                    return true;
                case 22:
                    boolean zF2 = a.f(parcel);
                    a.b(parcel);
                    F2(zF2);
                    parcel2.writeNoException();
                    return true;
                case 23:
                    boolean zF3 = a.f(parcel);
                    a.b(parcel);
                    b3(zF3);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    boolean zF4 = a.f(parcel);
                    a.b(parcel);
                    j4(zF4);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    Intent intent = (Intent) a.a(parcel, Intent.CREATOR);
                    a.b(parcel);
                    o3(intent);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    Intent intent2 = (Intent) a.a(parcel, Intent.CREATOR);
                    int i16 = parcel.readInt();
                    a.b(parcel);
                    r3(intent2, i16);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    IObjectWrapper iObjectWrapperS2 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                    a.b(parcel);
                    C1(iObjectWrapperS2);
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    boolean A() throws RemoteException;

    boolean B() throws RemoteException;

    void C1(IObjectWrapper iObjectWrapper) throws RemoteException;

    boolean D() throws RemoteException;

    void F2(boolean z) throws RemoteException;

    void P3(IObjectWrapper iObjectWrapper) throws RemoteException;

    boolean R() throws RemoteException;

    boolean X() throws RemoteException;

    boolean Y() throws RemoteException;

    boolean Z() throws RemoteException;

    IObjectWrapper a() throws RemoteException;

    IObjectWrapper b() throws RemoteException;

    void b3(boolean z) throws RemoteException;

    int c() throws RemoteException;

    Bundle d() throws RemoteException;

    IFragmentWrapper e() throws RemoteException;

    IFragmentWrapper f() throws RemoteException;

    IObjectWrapper h() throws RemoteException;

    String i() throws RemoteException;

    void j4(boolean z) throws RemoteException;

    void o3(Intent intent) throws RemoteException;

    boolean q() throws RemoteException;

    void r3(Intent intent, int i) throws RemoteException;

    void s2(boolean z) throws RemoteException;

    boolean x() throws RemoteException;

    int zzb() throws RemoteException;
}
