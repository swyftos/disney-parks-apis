package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BasicSecureTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class SecureTextFieldController$passwordInputTransformation$1 extends FunctionReferenceImpl implements Function0<Unit> {
    SecureTextFieldController$passwordInputTransformation$1(Object r8) {
        super(0, r8, SecureTextFieldController.class, "scheduleHide", "scheduleHide()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m1593invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1593invoke() {
        SecureTextFieldController.access$scheduleHide((SecureTextFieldController) this.receiver);
    }
}
