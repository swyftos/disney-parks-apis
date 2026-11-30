package com.disney.wdpro.hawkeye.ui.hub.manage.media;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcv/b;", "selectedMedia", "Lix/b;", "a", "(Lcv/b;)Lix/b;", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[cv.b.values().length];
            try {
                iArr[cv.b.MAGIC_BANDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cv.b.MATCHED_ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cv.b.MEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public static final ix.b a(@Nullable cv.b bVar) {
        int i = bVar == null ? -1 : a.$EnumSwitchMapping$0[bVar.ordinal()];
        if (i == 1) {
            return ix.b.MAGIC_BAND;
        }
        if (i == 2) {
            return ix.b.ADMISSION;
        }
        if (i != 3) {
            return null;
        }
        return ix.b.MAIN_ENTRANCE_PASS;
    }
}
