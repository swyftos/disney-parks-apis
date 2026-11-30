package com.disney.hkdlcore.utilities;

import android.os.Bundle;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¨\u0006\u0005"}, d2 = {"toBundle", "Landroid/os/Bundle;", "Landroid/os/Parcelable;", "property", "Lkotlin/reflect/KProperty;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ParcelableBundleKt {
    public static final Bundle toBundle(Parcelable parcelable, KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(parcelable, "<this>");
        Intrinsics.checkNotNullParameter(kProperty, "property");
        Bundle bundle = new Bundle();
        bundle.putParcelable(kProperty.getName(), parcelable);
        return bundle;
    }
}
