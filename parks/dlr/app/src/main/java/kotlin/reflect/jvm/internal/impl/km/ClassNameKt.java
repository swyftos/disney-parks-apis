package kotlin.reflect.jvm.internal.impl.km;

import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@JvmName(name = "ClassNameKt")
public final class ClassNameKt {
    public static final boolean isLocalClassName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.startsWith$default(str, APCommerceConstants.POINT, false, 2, (Object) null);
    }
}
