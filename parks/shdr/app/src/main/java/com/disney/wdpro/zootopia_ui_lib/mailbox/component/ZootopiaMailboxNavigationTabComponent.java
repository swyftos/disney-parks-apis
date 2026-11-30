package com.disney.wdpro.zootopia_ui_lib.mailbox.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaComponentMailboxNavigationTabBinding;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000bJ\u001a\u0010\u0018\u001a\u00020\u00132\b\b\u0001\u0010\u0019\u001a\u00020\u000e2\b\b\u0001\u0010\u001a\u001a\u00020\u000eJ\u001a\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u001c\u001a\u00020\u000e2\b\b\u0001\u0010\u001d\u001a\u00020\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/component/ZootopiaMailboxNavigationTabComponent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mBindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaComponentMailboxNavigationTabBinding;", "mIsSelected", "", "mTabBackgroundAry", "", "", "[Ljava/lang/Integer;", "mTabIconAry", "mCallback", "Lkotlin/Function0;", "", "setOnSelectedCallBack", "callback", "setSelectedStatus", "isSelected", "setTabBackground", "normalBgRes", "selectedBgRes", "setTabIcon", "normalIconRes", "selectedIconRes", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaMailboxNavigationTabComponent extends FrameLayout {
    private final ZootopiaComponentMailboxNavigationTabBinding mBindingView;
    private Function0 mCallback;
    private boolean mIsSelected;
    private Integer[] mTabBackgroundAry;
    private Integer[] mTabIconAry;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ZootopiaMailboxNavigationTabComponent(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZootopiaMailboxNavigationTabComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ZootopiaComponentMailboxNavigationTabBinding zootopiaComponentMailboxNavigationTabBindingInflate = ZootopiaComponentMailboxNavigationTabBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(zootopiaComponentMailboxNavigationTabBindingInflate, "inflate(...)");
        this.mBindingView = zootopiaComponentMailboxNavigationTabBindingInflate;
        zootopiaComponentMailboxNavigationTabBindingInflate.clRootContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.component.ZootopiaMailboxNavigationTabComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZootopiaMailboxNavigationTabComponent._init_$lambda$0(this.f$0, view);
            }
        });
    }

    public /* synthetic */ ZootopiaMailboxNavigationTabComponent(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void _init_$lambda$0(ZootopiaMailboxNavigationTabComponent zootopiaMailboxNavigationTabComponent, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!zootopiaMailboxNavigationTabComponent.mIsSelected) {
            zootopiaMailboxNavigationTabComponent.setSelectedStatus(true);
            Function0 function0 = zootopiaMailboxNavigationTabComponent.mCallback;
            if (function0 != null) {
                function0.mo3339invoke();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void setOnSelectedCallBack(Function0 callback) {
        this.mCallback = callback;
    }

    public final void setSelectedStatus(boolean isSelected) {
        this.mIsSelected = isSelected;
        Integer[] numArr = this.mTabIconAry;
        if (numArr != null) {
            this.mBindingView.ivIcon.setImageResource((isSelected ? numArr[1] : numArr[0]).intValue());
        }
        Integer[] numArr2 = this.mTabBackgroundAry;
        if (numArr2 != null) {
            this.mBindingView.clRootContainer.setBackgroundResource((isSelected ? numArr2[1] : numArr2[0]).intValue());
        }
    }

    public final void setTabBackground(int normalBgRes, int selectedBgRes) {
        Integer[] numArr = this.mTabBackgroundAry;
        if (numArr == null) {
            this.mTabBackgroundAry = new Integer[]{Integer.valueOf(normalBgRes), Integer.valueOf(selectedBgRes)};
        } else {
            numArr[0] = Integer.valueOf(normalBgRes);
            numArr[1] = Integer.valueOf(selectedBgRes);
        }
    }

    public final void setTabIcon(int normalIconRes, int selectedIconRes) {
        Integer[] numArr = this.mTabIconAry;
        if (numArr == null) {
            this.mTabIconAry = new Integer[]{Integer.valueOf(normalIconRes), Integer.valueOf(selectedIconRes)};
        } else {
            numArr[0] = Integer.valueOf(normalIconRes);
            numArr[1] = Integer.valueOf(selectedIconRes);
        }
    }
}
