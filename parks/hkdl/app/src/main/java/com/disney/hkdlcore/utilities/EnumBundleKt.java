package com.disney.hkdlcore.utilities;

import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u0002H\u00022\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"toBundle", "Landroid/os/Bundle;", "T", C4Constants.LogDomain.DEFAULT, "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Enum;Lkotlin/reflect/KProperty;)Landroid/os/Bundle;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EnumBundleKt {
    public static final <T extends Enum<T>> Bundle toBundle(T t, KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(kProperty, "property");
        Bundle bundle = new Bundle();
        bundle.putSerializable(kProperty.getName(), t);
        return bundle;
    }
}
