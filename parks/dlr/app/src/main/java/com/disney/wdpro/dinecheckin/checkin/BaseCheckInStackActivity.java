package com.disney.wdpro.dinecheckin.checkin;

import android.os.Bundle;
import com.disney.wdpro.commons.monitor.ActivityExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInStackActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "sendAccessibilityFocusToHeader", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "headerViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getHeaderViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setHeaderViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "setCopyProvider", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "toolbar", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setToolbar", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BaseCheckInStackActivity extends com.disney.wdpro.support.activities.f {
    public static final int $stable = 8;

    @Inject
    public DineCheckInCopyProvider copyProvider;

    @Inject
    public k<HeaderViewModel> headerViewModelFactory;
    public SnowballHeader toolbar;

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_bottom);
    }

    @NotNull
    public final DineCheckInCopyProvider getCopyProvider() {
        DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
        if (dineCheckInCopyProvider != null) {
            return dineCheckInCopyProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("copyProvider");
        return null;
    }

    @NotNull
    public final k<HeaderViewModel> getHeaderViewModelFactory() {
        k<HeaderViewModel> kVar = this.headerViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerViewModelFactory");
        return null;
    }

    @NotNull
    public final SnowballHeader getToolbar() {
        SnowballHeader snowballHeader = this.toolbar;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        return null;
    }

    @NotNull
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.STACK;
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setToolbar(getStackComponent().getToolbar());
        ActivityExtKt.linkHeaderViewModel(this, getHeaderViewModelFactory(), getToolbar());
    }

    public final void sendAccessibilityFocusToHeader() {
        getToolbar().focusTitleInAccessibilityMode();
    }

    public final void setCopyProvider(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "<set-?>");
        this.copyProvider = dineCheckInCopyProvider;
    }

    public final void setHeaderViewModelFactory(@NotNull k<HeaderViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.headerViewModelFactory = kVar;
    }

    public final void setToolbar(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.toolbar = snowballHeader;
    }
}
