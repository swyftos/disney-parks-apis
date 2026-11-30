package com.disney.wdpro.mmdp.common.ext;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.mmdp.changetheme.MmdpChangeThemeActivity;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aK\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/aligator/c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/Fragment;", "fragment", "", "currentDesignId", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "currentGuest", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "flowType", "currentPassId", "", "navigateToChangeDesignFromFragment", "(Lcom/disney/wdpro/aligator/c;Landroid/content/Context;Landroidx/fragment/app/Fragment;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;Lcom/disney/wdpro/mmdp/common/model/FlowType;Ljava/lang/String;)V", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class NavigationExtensionsKt {
    public static final void navigateToChangeDesignFromFragment(@NotNull com.disney.wdpro.aligator.c cVar, @Nullable Context context, @NotNull Fragment fragment, @Nullable String str, @NotNull MmdpGuest mmdpGuest, @NotNull FlowType flowType, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mmdpGuest, "currentGuest");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        if (context != null) {
            cVar.w(MmdpChangeThemeActivity.INSTANCE.getIntent(context, str, mmdpGuest, flowType, str2)).v(MmdpChangeThemeActivity.LAUNCH_CHANGE_THEME_REQUEST_CODE).r(fragment).navigate();
        }
    }

    public static /* synthetic */ void navigateToChangeDesignFromFragment$default(com.disney.wdpro.aligator.c cVar, Context context, Fragment fragment, String str, MmdpGuest mmdpGuest, FlowType flowType, String str2, int i, Object obj) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        navigateToChangeDesignFromFragment(cVar, context, fragment, str, mmdpGuest, flowType, str2);
    }
}
