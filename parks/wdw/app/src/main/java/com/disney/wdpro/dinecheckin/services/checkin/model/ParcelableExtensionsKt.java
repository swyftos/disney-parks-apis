package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"parcelableCreator", "Landroid/os/Parcelable$Creator;", "T", "create", "Lkotlin/Function1;", "Landroid/os/Parcel;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ParcelableExtensionsKt {
    public static final /* synthetic */ <T> Parcelable.Creator<T> parcelableCreator(final Function1<? super Parcel, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(function1, "create");
        Intrinsics.needClassReification();
        return new Parcelable.Creator<T>() { // from class: com.disney.wdpro.dine.mvvm.common.ext.ParcelableExtensionsKt.parcelableCreator.1
            @Override // android.os.Parcelable.Creator
            public T createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return (T) function1.invoke(source);
            }

            @Override // android.os.Parcelable.Creator
            public T[] newArray(int size) {
                Intrinsics.reifiedOperationMarker(0, "T?");
                return (T[]) new Object[size];
            }
        };
    }
}
