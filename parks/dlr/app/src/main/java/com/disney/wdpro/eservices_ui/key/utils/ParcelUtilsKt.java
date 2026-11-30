package com.disney.wdpro.eservices_ui.key.utils;

import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b¨\u0006\u0004"}, d2 = {"getParcelableCreator", "Landroid/os/Parcelable$Creator;", "R", "Landroid/os/Parcelable;", "resort-key_keyRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ParcelUtilsKt {
    public static final /* synthetic */ <R extends Parcelable> Parcelable.Creator<R> getParcelableCreator() throws IllegalAccessException {
        Intrinsics.reifiedOperationMarker(4, "R");
        Object obj = Parcelable.class.getField("CREATOR").get(null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable.Creator<R of com.disney.wdpro.eservices_ui.key.utils.ParcelUtilsKt.getParcelableCreator>");
        return (Parcelable.Creator) obj;
    }
}
