package kl0;

import android.content.Context;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import nk0.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "Landroid/content/Context;", "context", "", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Landroid/content/Context;)Ljava/lang/String;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: kl0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class C0032a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[Input.InputValidationError.values().length];
            try {
                iArr[Input.InputValidationError.Required.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[Input.SelectInput.SelectInputValidationError.values().length];
            try {
                iArr2[Input.SelectInput.SelectInputValidationError.RequiredOneOrMore.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            b = iArr2;
            int[] iArr3 = new int[Input.TextInput.TextInputValidationError.values().length];
            try {
                iArr3[Input.TextInput.TextInputValidationError.EmailAddress.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr3[Input.TextInput.TextInputValidationError.URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr3[Input.TextInput.TextInputValidationError.MaxCharacters.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final String a(@Nullable Input.ValidationError validationError, @NotNull Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (validationError instanceof Input.InputValidationError) {
            if (C0032a.a[((Input.InputValidationError) validationError).ordinal()] == 1) {
                return context.getString(h.smi_form_message_text_input_required_message);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (validationError instanceof Input.SelectInput.SelectInputValidationError) {
            if (C0032a.b[((Input.SelectInput.SelectInputValidationError) validationError).ordinal()] == 1) {
                return context.getString(h.smi_form_message_option_required_message);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(validationError instanceof Input.TextInput.TextInputValidationError)) {
            return null;
        }
        int i = C0032a.c[((Input.TextInput.TextInputValidationError) validationError).ordinal()];
        if (i == 1) {
            return context.getString(h.smi_form_message_text_invalid_email);
        }
        if (i == 2) {
            return context.getString(h.smi_form_message_text_invalid_url);
        }
        if (i == 3) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }
}
