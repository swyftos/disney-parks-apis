package com.disney.wdpro.dinecheckin.checkin;

import android.os.Bundle;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import dq.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pu.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/a;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "T1", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "toolbar", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setToolbar", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Lpu/i;", "Ldq/c;", "headerViewModelFactory", "Lpu/i;", "S1", "()Lpu/i;", "setHeaderViewModelFactory", "(Lpu/i;)V", "Lvp/a;", "copyProvider", "Lvp/a;", "P1", "()Lvp/a;", "setCopyProvider", "(Lvp/a;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a extends f {
    public SnowballHeader toolbar;

    public final vp.a P1() {
        Intrinsics.throwUninitializedPropertyAccessException("copyProvider");
        return null;
    }

    public final i<c> S1() {
        Intrinsics.throwUninitializedPropertyAccessException("headerViewModelFactory");
        return null;
    }

    public final void T1() {
        getToolbar().i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(op.a.do_nothing, op.a.slide_out_bottom);
    }

    public final SnowballHeader getToolbar() {
        SnowballHeader snowballHeader = this.toolbar;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        return null;
    }

    public d getType() {
        return d.STACK;
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setToolbar(getStackComponent().getToolbar());
        S1();
        gq.a.b(this, null, getToolbar());
    }

    public final void setToolbar(SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.toolbar = snowballHeader;
    }
}
