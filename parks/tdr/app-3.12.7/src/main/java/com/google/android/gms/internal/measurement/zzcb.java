package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zzcb extends zzbn implements zzcc {
    public zzcb() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static zzcc asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof zzcc ? (zzcc) iInterfaceQueryLocalInterface : new zzca(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.zzbn
    protected final boolean G(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        zzcf zzcdVar = null;
        zzcf zzcdVar2 = null;
        zzcf zzcdVar3 = null;
        zzci zzcgVar = null;
        zzci zzcgVar2 = null;
        zzci zzcgVar3 = null;
        zzcf zzcdVar4 = null;
        zzcf zzcdVar5 = null;
        zzcf zzcdVar6 = null;
        zzcf zzcdVar7 = null;
        zzcf zzcdVar8 = null;
        zzcf zzcdVar9 = null;
        zzck zzcjVar = null;
        zzcf zzcdVar10 = null;
        zzcf zzcdVar11 = null;
        zzcf zzcdVar12 = null;
        zzcf zzcdVar13 = null;
        zzcf zzcdVar14 = null;
        switch (i10) {
            case 1:
                IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                Y y10 = (Y) O.a(parcel, Y.CREATOR);
                long j10 = parcel.readLong();
                O.c(parcel);
                initialize(iObjectWrapperS, y10, j10);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) O.a(parcel, Bundle.CREATOR);
                boolean zG = O.g(parcel);
                boolean zG2 = O.g(parcel);
                long j11 = parcel.readLong();
                O.c(parcel);
                logEvent(string, string2, bundle, zG, zG2, j11);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) O.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar = iInterfaceQueryLocalInterface instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface : new zzcd(strongBinder);
                }
                long j12 = parcel.readLong();
                O.c(parcel);
                logEventAndBundle(string3, string4, bundle2, zzcdVar, j12);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IObjectWrapper iObjectWrapperS2 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                boolean zG3 = O.g(parcel);
                long j13 = parcel.readLong();
                O.c(parcel);
                setUserProperty(string5, string6, iObjectWrapperS2, zG3, j13);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG4 = O.g(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar14 = iInterfaceQueryLocalInterface2 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface2 : new zzcd(strongBinder2);
                }
                O.c(parcel);
                getUserProperties(string7, string8, zG4, zzcdVar14);
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar13 = iInterfaceQueryLocalInterface3 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface3 : new zzcd(strongBinder3);
                }
                O.c(parcel);
                getMaxUserProperties(string9, zzcdVar13);
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                String string10 = parcel.readString();
                long j14 = parcel.readLong();
                O.c(parcel);
                setUserId(string10, j14);
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                Bundle bundle3 = (Bundle) O.a(parcel, Bundle.CREATOR);
                long j15 = parcel.readLong();
                O.c(parcel);
                setConditionalUserProperty(bundle3, j15);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) O.a(parcel, Bundle.CREATOR);
                O.c(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar12 = iInterfaceQueryLocalInterface4 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface4 : new zzcd(strongBinder4);
                }
                O.c(parcel);
                getConditionalUserProperties(string13, string14, zzcdVar12);
                break;
            case 11:
                boolean zG5 = O.g(parcel);
                long j16 = parcel.readLong();
                O.c(parcel);
                setMeasurementEnabled(zG5, j16);
                break;
            case 12:
                long j17 = parcel.readLong();
                O.c(parcel);
                resetAnalyticsData(j17);
                break;
            case 13:
                long j18 = parcel.readLong();
                O.c(parcel);
                setMinimumSessionDuration(j18);
                break;
            case 14:
                long j19 = parcel.readLong();
                O.c(parcel);
                setSessionTimeoutDuration(j19);
                break;
            case 15:
                IObjectWrapper iObjectWrapperS3 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j20 = parcel.readLong();
                O.c(parcel);
                setCurrentScreen(iObjectWrapperS3, string15, string16, j20);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar11 = iInterfaceQueryLocalInterface5 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface5 : new zzcd(strongBinder5);
                }
                O.c(parcel);
                getCurrentScreenName(zzcdVar11);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar10 = iInterfaceQueryLocalInterface6 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface6 : new zzcd(strongBinder6);
                }
                O.c(parcel);
                getCurrentScreenClass(zzcdVar10);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    zzcjVar = iInterfaceQueryLocalInterface7 instanceof zzck ? (zzck) iInterfaceQueryLocalInterface7 : new zzcj(strongBinder7);
                }
                O.c(parcel);
                setInstanceIdProvider(zzcjVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar9 = iInterfaceQueryLocalInterface8 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface8 : new zzcd(strongBinder8);
                }
                O.c(parcel);
                getCachedAppInstanceId(zzcdVar9);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar8 = iInterfaceQueryLocalInterface9 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface9 : new zzcd(strongBinder9);
                }
                O.c(parcel);
                getAppInstanceId(zzcdVar8);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar7 = iInterfaceQueryLocalInterface10 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface10 : new zzcd(strongBinder10);
                }
                O.c(parcel);
                getGmpAppId(zzcdVar7);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar6 = iInterfaceQueryLocalInterface11 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface11 : new zzcd(strongBinder11);
                }
                O.c(parcel);
                generateEventId(zzcdVar6);
                break;
            case 23:
                String string17 = parcel.readString();
                long j21 = parcel.readLong();
                O.c(parcel);
                beginAdUnitExposure(string17, j21);
                break;
            case 24:
                String string18 = parcel.readString();
                long j22 = parcel.readLong();
                O.c(parcel);
                endAdUnitExposure(string18, j22);
                break;
            case 25:
                IObjectWrapper iObjectWrapperS4 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                O.c(parcel);
                onActivityStarted(iObjectWrapperS4, j23);
                break;
            case 26:
                IObjectWrapper iObjectWrapperS5 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                O.c(parcel);
                onActivityStopped(iObjectWrapperS5, j24);
                break;
            case 27:
                IObjectWrapper iObjectWrapperS6 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) O.a(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                O.c(parcel);
                onActivityCreated(iObjectWrapperS6, bundle5, j25);
                break;
            case 28:
                IObjectWrapper iObjectWrapperS7 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                O.c(parcel);
                onActivityDestroyed(iObjectWrapperS7, j26);
                break;
            case 29:
                IObjectWrapper iObjectWrapperS8 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                O.c(parcel);
                onActivityPaused(iObjectWrapperS8, j27);
                break;
            case 30:
                IObjectWrapper iObjectWrapperS9 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                O.c(parcel);
                onActivityResumed(iObjectWrapperS9, j28);
                break;
            case 31:
                IObjectWrapper iObjectWrapperS10 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar5 = iInterfaceQueryLocalInterface12 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface12 : new zzcd(strongBinder12);
                }
                long j29 = parcel.readLong();
                O.c(parcel);
                onActivitySaveInstanceState(iObjectWrapperS10, zzcdVar5, j29);
                break;
            case 32:
                Bundle bundle6 = (Bundle) O.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar4 = iInterfaceQueryLocalInterface13 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface13 : new zzcd(strongBinder13);
                }
                long j30 = parcel.readLong();
                O.c(parcel);
                performAction(bundle6, zzcdVar4, j30);
                break;
            case 33:
                int i12 = parcel.readInt();
                String string19 = parcel.readString();
                IObjectWrapper iObjectWrapperS11 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperS12 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperS13 = IObjectWrapper.Stub.S(parcel.readStrongBinder());
                O.c(parcel);
                logHealthData(i12, string19, iObjectWrapperS11, iObjectWrapperS12, iObjectWrapperS13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzcgVar3 = iInterfaceQueryLocalInterface14 instanceof zzci ? (zzci) iInterfaceQueryLocalInterface14 : new zzcg(strongBinder14);
                }
                O.c(parcel);
                setEventInterceptor(zzcgVar3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzcgVar2 = iInterfaceQueryLocalInterface15 instanceof zzci ? (zzci) iInterfaceQueryLocalInterface15 : new zzcg(strongBinder15);
                }
                O.c(parcel);
                registerOnMeasurementEventListener(zzcgVar2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzcgVar = iInterfaceQueryLocalInterface16 instanceof zzci ? (zzci) iInterfaceQueryLocalInterface16 : new zzcg(strongBinder16);
                }
                O.c(parcel);
                unregisterOnMeasurementEventListener(zzcgVar);
                break;
            case 37:
                HashMap mapB = O.b(parcel);
                O.c(parcel);
                initForTests(mapB);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar3 = iInterfaceQueryLocalInterface17 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface17 : new zzcd(strongBinder17);
                }
                int i13 = parcel.readInt();
                O.c(parcel);
                getTestFlag(zzcdVar3, i13);
                break;
            case 39:
                boolean zG6 = O.g(parcel);
                O.c(parcel);
                setDataCollectionEnabled(zG6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzcdVar2 = iInterfaceQueryLocalInterface18 instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface18 : new zzcd(strongBinder18);
                }
                O.c(parcel);
                isDataCollectionEnabled(zzcdVar2);
                break;
            case 41:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) O.a(parcel, Bundle.CREATOR);
                O.c(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j31 = parcel.readLong();
                O.c(parcel);
                clearMeasurementEnabled(j31);
                break;
            case 44:
                Bundle bundle8 = (Bundle) O.a(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                O.c(parcel);
                setConsent(bundle8, j32);
                break;
            case 45:
                Bundle bundle9 = (Bundle) O.a(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                O.c(parcel);
                setConsentThirdParty(bundle9, j33);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
