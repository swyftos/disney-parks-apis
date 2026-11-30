package com.disney.wdpro.ma.support.core.common;

import android.content.Context;
import com.coroutines.InMobileRootLogCallback;
import com.disney.wdpro.ma.support.core.R;
import j70.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/DefaultMANavigationIconFactory;", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "<init>", "()V", "getNavigationIcon", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIcon;", "context", "Landroid/content/Context;", "style", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory$MANavigationIconStyle;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class DefaultMANavigationIconFactory implements MANavigationIconFactory {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MANavigationIconFactory.MANavigationIconStyle.values().length];
            try {
                iArr[MANavigationIconFactory.MANavigationIconStyle.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.support.core.common.MANavigationIconFactory
    public MANavigationIcon getNavigationIcon(Context context, MANavigationIconFactory.MANavigationIconStyle style) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        if (WhenMappings.$EnumSwitchMapping$0[style.ordinal()] == 1) {
            return new MANavigationIcon(new c80.a(context, R.font.peptasia, l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null), 17.0f, R.color.disney_blue, "Close");
        }
        throw new NoWhenBranchMatchedException();
    }
}
