package com.disney.wdpro.opp.dine.common;

import android.content.Intent;
import android.os.Parcelable;
import com.disney.wdpro.aligator.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u001a\n\u0010\b\u001a\u00020\u0002*\u00020\u0002¨\u0006\t"}, d2 = {"putParcelableArrayList", OppStringUtils.EMPTY_STRING, "Landroid/content/Intent;", "key", OppStringUtils.EMPTY_STRING, "args", OppStringUtils.EMPTY_STRING, "Landroid/os/Parcelable;", "putExtraScreenTypeStack", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class IntentExtKt {
    @NotNull
    public static final Intent putExtraScreenTypeStack(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intent intentPutExtra = intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public static final void putParcelableArrayList(@NotNull Intent intent, @NotNull String str, @NotNull List<? extends Parcelable> list) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, "args");
        intent.putParcelableArrayListExtra(str, (ArrayList) list);
    }
}
