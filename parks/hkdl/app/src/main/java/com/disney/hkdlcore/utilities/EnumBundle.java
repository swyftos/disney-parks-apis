package com.disney.hkdlcore.utilities;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00042\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/hkdlcore/utilities/EnumBundle;", "T", C4Constants.LogDomain.DEFAULT, "Lkotlin/properties/ReadOnlyProperty;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Enum;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EnumBundle<T extends Enum<?>> implements ReadOnlyProperty<Object, T> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m333getValue(Object obj, KProperty kProperty) {
        return getValue(obj, (KProperty<?>) kProperty);
    }

    public T getValue(Object thisRef, KProperty<?> property) throws Exception {
        Bundle extras;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (thisRef instanceof Fragment) {
            extras = ((Fragment) thisRef).requireArguments();
        } else {
            extras = thisRef instanceof Activity ? ((Activity) thisRef).getIntent().getExtras() : null;
        }
        if (extras != null) {
            Serializable serializable = extras.getSerializable(property.getName());
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type T of com.disney.hkdlcore.utilities.EnumBundle");
            return (T) serializable;
        }
        throw new Exception("Cannot find bundle in " + thisRef);
    }
}
