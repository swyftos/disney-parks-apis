package com.disney.wdpro.eservices_ui.commons.utils;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u0002H\u0001H\u0086\b¢\u0006\u0002\u0010\u0003\u001a\"\u0010\u0004\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u0002H\u0001H\u0086\b¢\u0006\u0002\u0010\u0007\u001a\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n\u001a\"\u0010\u000b\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\r\u001a\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0005\u001a+\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u0011*\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u00110\u0013H\u0002¢\u0006\u0002\u0010\u0014\u001a\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0016\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0086\b¨\u0006\u0017"}, d2 = {"testParcel", "R", "Landroid/os/Parcelable;", "(Landroid/os/Parcelable;)Landroid/os/Parcelable;", "marshallParcelable", "", "parcelable", "(Landroid/os/Parcelable;)[B", "marshall", "bundle", "Landroid/os/Bundle;", "unmarshallParcelable", "bytes", "([B)Landroid/os/Parcelable;", "unmarshall", "Landroid/os/Parcel;", "use", "T", "block", "Lkotlin/Function1;", "(Landroid/os/Parcel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getParcelableCreator", "Landroid/os/Parcelable$Creator;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParcelUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParcelUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/ParcelUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n14#1:47\n15#1:49\n24#1,6:50\n1#2:48\n1#2:56\n*S KotlinDebug\n*F\n+ 1 ParcelUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/ParcelUtilsKt\n*L\n9#1:47\n9#1:49\n10#1:50,6\n9#1:48\n*E\n"})
public final class ParcelUtilsKt {
    public static final /* synthetic */ <R extends Parcelable> Parcelable.Creator<R> getParcelableCreator() throws IllegalAccessException {
        Intrinsics.reifiedOperationMarker(4, "R");
        Object obj = Parcelable.class.getField("CREATOR").get(null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable.Creator<R of com.disney.wdpro.eservices_ui.commons.utils.ParcelUtilsKt.getParcelableCreator>");
        return (Parcelable.Creator) obj;
    }

    @NotNull
    public static final byte[] marshall(@NotNull final Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        Object objUse = use(parcelObtain, new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.utils.b
            public final Object invoke(Object obj) {
                return ParcelUtilsKt.marshall$lambda$0(bundle, (Parcel) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objUse, "use(...)");
        return (byte[]) objUse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] marshall$lambda$0(Bundle bundle, Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "it");
        parcel.writeBundle(bundle);
        return parcel.marshall();
    }

    public static final /* synthetic */ <R extends Parcelable> byte[] marshallParcelable(R r) {
        Intrinsics.checkNotNullParameter(r, "parcelable");
        Bundle bundle = new Bundle();
        Intrinsics.reifiedOperationMarker(4, "R");
        bundle.putParcelable(Parcelable.class.getName(), r);
        return marshall(bundle);
    }

    public static final /* synthetic */ <R extends Parcelable> R testParcel(R r) {
        Intrinsics.checkNotNullParameter(r, "<this>");
        Bundle bundle = new Bundle();
        Intrinsics.reifiedOperationMarker(4, "R");
        bundle.putParcelable(Parcelable.class.getName(), r);
        Bundle bundle2 = unmarshall(marshall(bundle)).readBundle(ClassLoader.getSystemClassLoader());
        Intrinsics.checkNotNull(bundle2);
        Intrinsics.reifiedOperationMarker(4, "R");
        bundle2.setClassLoader(Parcelable.class.getClassLoader());
        Intrinsics.reifiedOperationMarker(4, "R");
        R r2 = (R) bundle2.getParcelable(Parcelable.class.getName());
        Intrinsics.checkNotNull(r2);
        return r2;
    }

    @NotNull
    public static final Parcel unmarshall(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        return parcelObtain;
    }

    public static final /* synthetic */ <R extends Parcelable> R unmarshallParcelable(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Bundle bundle = unmarshall(bArr).readBundle(ClassLoader.getSystemClassLoader());
        Intrinsics.checkNotNull(bundle);
        Intrinsics.reifiedOperationMarker(4, "R");
        bundle.setClassLoader(Parcelable.class.getClassLoader());
        Intrinsics.reifiedOperationMarker(4, "R");
        R r = (R) bundle.getParcelable(Parcelable.class.getName());
        Intrinsics.checkNotNull(r);
        return r;
    }

    private static final <T> T use(Parcel parcel, Function1<? super Parcel, ? extends T> function1) {
        try {
            return (T) function1.invoke(parcel);
        } finally {
            parcel.recycle();
        }
    }
}
