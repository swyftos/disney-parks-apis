package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.util.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/FloatLabelCleanerDelegate;", "Lcom/disney/wdpro/support/util/d0$b;", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "<init>", "()V", "", "getId", "()I", "floatLabelTextField", "", "cleanView", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FloatLabelCleanerDelegate implements d0.b<AbstractFloatLabelTextField> {
    public int getId() {
        return 1;
    }

    public void cleanView(@NotNull AbstractFloatLabelTextField floatLabelTextField) {
        Intrinsics.checkNotNullParameter(floatLabelTextField, "floatLabelTextField");
        floatLabelTextField.setText((String) null);
        floatLabelTextField.displayValidationStatus();
    }
}
