package com.disney.wdpro.photopasslib.ui.extentions;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"getGravityFromDoc", "", "alignment", "", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UIKt {
    public static final int getGravityFromDoc(@Nullable String str) {
        if (str == null) {
            return 17;
        }
        switch (str.hashCode()) {
            case -1383228885:
                return !str.equals("bottom") ? 17 : 80;
            case -1364013995:
                str.equals("center");
                return 17;
            case 115029:
                return !str.equals("top") ? 17 : 48;
            case 3317767:
                return !str.equals("left") ? 17 : 8388611;
            case 108511772:
                return !str.equals("right") ? 17 : 8388613;
            default:
                return 17;
        }
    }
}
