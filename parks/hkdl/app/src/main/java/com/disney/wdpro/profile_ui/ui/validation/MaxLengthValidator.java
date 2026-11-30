package com.disney.wdpro.profile_ui.ui.validation;

import com.disney.wdpro.support.input.validation.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/MaxLengthValidator;", "Lcom/disney/wdpro/support/input/validation/a;", "", "length", "<init>", "(I)V", "", "input", "", "validate", "(Ljava/lang/String;)Z", "I", "getLength", "()I", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MaxLengthValidator extends a {
    private final int length;

    public MaxLengthValidator(int i) {
        this.length = i;
    }

    public final int getLength() {
        return this.length;
    }

    @Override // com.disney.wdpro.support.input.validation.e
    public boolean validate(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return input.length() < this.length;
    }
}
