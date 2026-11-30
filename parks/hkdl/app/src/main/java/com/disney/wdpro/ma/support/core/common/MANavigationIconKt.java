package com.disney.wdpro.ma.support.core.common;

import android.view.View;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.R;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\b*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "kotlin.jvm.PlatformType", "getHeader", "(Lcom/disney/wdpro/support/activities/f;)Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIcon;", "navigationIcon", "Lkotlin/Function0;", MMEConstants.EMPTY, "onNavigationClick", "setNavigationIconStyle", "(Lcom/disney/wdpro/support/widget/SnowballHeader;Lcom/disney/wdpro/ma/support/core/common/MANavigationIcon;Lkotlin/jvm/functions/Function0;)V", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MANavigationIconKt {
    public static final SnowballHeader getHeader(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return fVar.findViewById(R.id.toolbar);
    }

    public static final void setNavigationIconStyle(SnowballHeader snowballHeader, MANavigationIcon mANavigationIcon, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<this>");
        Intrinsics.checkNotNullParameter(mANavigationIcon, "navigationIcon");
        Intrinsics.checkNotNullParameter(function0, "onNavigationClick");
        snowballHeader.setNavigationIcon(mANavigationIcon.getIcon());
        snowballHeader.setNavigationIconColor(androidx.core.content.a.getColor(snowballHeader.getContext(), mANavigationIcon.getIconColorRes()));
        snowballHeader.getToolbar().setNavigationContentDescription(mANavigationIcon.getContentDescription());
        snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.support.core.common.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        snowballHeader.h();
    }
}
