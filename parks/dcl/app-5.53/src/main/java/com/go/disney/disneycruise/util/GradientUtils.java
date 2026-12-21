package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GradientUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/util/GradientUtils;", "", "<init>", "()V", "", "gradientId", "", "getGradientBgForCard", "(Ljava/lang/String;)I", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GradientUtils {
    public static final GradientUtils INSTANCE = new GradientUtils();

    private GradientUtils() {
    }

    public final int getGradientBgForCard(String gradientId) {
        Intrinsics.checkNotNullParameter(gradientId, "gradientId");
        int iHashCode = gradientId.hashCode();
        if (iHashCode != 3555932) {
            if (iHashCode != 41387385) {
                if (iHashCode == 98619139 && gradientId.equals("green")) {
                    return R$drawable.bg_green_gradient;
                }
            } else if (gradientId.equals("blueViolet")) {
                return R$drawable.bg_blue_violet_gradient;
            }
        } else if (gradientId.equals("teal")) {
            return R$drawable.bg_teal_gradient;
        }
        return R$drawable.bg_blue_gradient;
    }
}
