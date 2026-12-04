package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface zzek extends IInterface {
    void C2(Bundle bundle, y4 y4Var) throws RemoteException;

    void E1(y4 y4Var) throws RemoteException;

    List E2(String str, String str2, String str3, boolean z) throws RemoteException;

    List G3(String str, String str2, y4 y4Var) throws RemoteException;

    List I1(String str, String str2, boolean z, y4 y4Var) throws RemoteException;

    void L1(p4 p4Var, y4 y4Var) throws RemoteException;

    void M3(C1423v c1423v, String str, String str2) throws RemoteException;

    void P1(y4 y4Var) throws RemoteException;

    byte[] R2(C1423v c1423v, String str) throws RemoteException;

    String V2(y4 y4Var) throws RemoteException;

    void c1(C1423v c1423v, y4 y4Var) throws RemoteException;

    List d3(String str, String str2, String str3) throws RemoteException;

    void d4(C1331d c1331d, y4 y4Var) throws RemoteException;

    void f1(y4 y4Var) throws RemoteException;

    void n1(long j, String str, String str2, String str3) throws RemoteException;

    void p0(C1331d c1331d) throws RemoteException;

    List r0(y4 y4Var, boolean z) throws RemoteException;

    void u2(y4 y4Var) throws RemoteException;
}
