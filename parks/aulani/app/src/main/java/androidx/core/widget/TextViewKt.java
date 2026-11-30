package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: TextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001as\u0010\u0000\u001a\u00020\u0001*\u00020\u00022d\b\u0004\u0010\u0003\u001a^\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0004H\u0086\b\u001as\u0010\u000e\u001a\u00020\u0001*\u00020\u00022d\b\u0004\u0010\u0003\u001a^\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\r0\u0004H\u0086\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00022%\b\u0004\u0010\u0003\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\r0\u0011H\u0086\b\u001a\u0080\u0002\u0010\u0013\u001a\u00020\u0001*\u00020\u00022d\b\u0006\u0010\u0014\u001a^\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00042d\b\u0006\u0010\u0015\u001a^\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\r0\u00042%\b\u0006\u0010\u0016\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\r0\u0011H\u0086\b¨\u0006\u0017"}, d2 = {"doBeforeTextChanged", "Landroid/text/TextWatcher;", "Landroid/widget/TextView;", "action", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "text", "", "start", "count", "after", "", "doOnTextChanged", "before", "doAfterTextChanged", "Lkotlin/Function1;", "Landroid/text/Editable;", "addTextChangedListener", "beforeTextChanged", "onTextChanged", "afterTextChanged", "core-ktx_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextViewKt {
    public static /* synthetic */ TextWatcher addTextChangedListener$default(TextView r0, AnonymousClass1 r1, AnonymousClass2 r2, AnonymousClass3 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = AnonymousClass1.INSTANCE;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = AnonymousClass2.INSTANCE;
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = AnonymousClass3.INSTANCE;
    L11:
        TextViewKt$addTextChangedListener$textWatcher$1 r6 = new TextViewKt$addTextChangedListener$textWatcher$1(r3, r1, r2);
        r0.addTextChangedListener(r6);
        return r6;
    }

    public static final TextWatcher addTextChangedListener(TextView r1, Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> r2, Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> r3, Function1<? super Editable, Unit> r4) {
        TextViewKt$addTextChangedListener$textWatcher$1 r0 = new TextViewKt$addTextChangedListener$textWatcher$1(r4, r2, r3);
        r1.addTextChangedListener(r0);
        return r0;
    }

    public static final TextWatcher doBeforeTextChanged(TextView r1, final Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> r2) {
        TextWatcher r0 = new TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1(r2);
        r1.addTextChangedListener(r0);
        return r0;
    }

    public static final TextWatcher doOnTextChanged(TextView r1, final Function4<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, Unit> r2) {
        TextWatcher r0 = new TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1(r2);
        r1.addTextChangedListener(r0);
        return r0;
    }

    public static final TextWatcher doAfterTextChanged(TextView r1, final Function1<? super Editable, Unit> r2) {
        TextWatcher r0 = new TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1(r2);
        r1.addTextChangedListener(r0);
        return r0;
    }
}
