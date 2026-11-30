package com.disney.wdpro.profile_ui.ui.validation;

import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.validation.a;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/FieldMatchValidator;", "Lcom/disney/wdpro/support/input/validation/a;", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "field", "<init>", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "", "input", "", "validate", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FieldMatchValidator extends a {

    @NotNull
    public static final String ASTERISK_REGEX = "\\*";

    @NotNull
    private final AbstractFloatLabelTextField field;

    /* JADX WARN: Illegal instructions before constructor call */
    public FieldMatchValidator(@NotNull AbstractFloatLabelTextField abstractFloatLabelTextField) {
        Intrinsics.checkNotNullParameter(abstractFloatLabelTextField, "field");
        String label = abstractFloatLabelTextField.getLabel();
        Intrinsics.checkNotNullExpressionValue(label, "getLabel(...)");
        String str = String.format("Must match %s", Arrays.copyOf(new Object[]{new Regex(ASTERISK_REGEX).replace(label, "")}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        super(str);
        this.field = abstractFloatLabelTextField;
    }

    public boolean validate(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return Intrinsics.areEqual(this.field.getText(), input);
    }
}
