package com.disney.wdpro.dine.mvvm.common.model;

import android.telephony.PhoneNumberUtils;
import android.widget.EditText;
import com.disney.wdpro.dine.util.Constants;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.view.HyperionFloatLabelTextField;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Regex;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aA\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0004\u0018\u0001H\u00022\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00032\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\u0007\u001aT\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0004\u0018\u0001H\u00022\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00032(\u0010\u0005\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0086@¢\u0006\u0002\u0010\f\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u000e\u001a\n\u0010\u000f\u001a\u00020\u0001*\u00020\u0010¨\u0006\u0011"}, d2 = {"and", "", "A", "B", "that", "block", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "coAnd", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatMobileNumber", "Landroid/widget/EditText;", "validateWithErrorMessage", "Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOtherExts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherExts.kt\ncom/disney/wdpro/dine/mvvm/common/ext/OtherExtsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class OtherExtsKt {

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.common.ext.OtherExtsKt$coAnd$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dine.mvvm.common.ext.OtherExtsKt", f = "OtherExts.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {AbstractJsonLexerKt.asciiCaseMask}, m = "coAnd", n = {"$this$coAnd", "that", "block", "a", "b", "$i$a$-let-OtherExtsKt$coAnd$2", "$i$a$-let-OtherExtsKt$coAnd$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1<A, B> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OtherExtsKt.coAnd(null, null, null, this);
        }
    }

    public static final <A, B> void and(@Nullable A a, @Nullable B b, @NotNull Function2<? super A, ? super B, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "block");
        if (a == null || b == null) {
            return;
        }
        function2.invoke(a, b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <A, B> Object coAnd(@Nullable A a, @Nullable B b, @NotNull Function3<? super A, ? super B, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (a != null && b != null) {
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(a);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(b);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(a);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(b);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                if (function3.invoke(a, b, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public static final void formatMobileNumber(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        String string = editText.getText().toString();
        if (new Regex(Constants.REGEX_TEN_DIGIT_PHONE_NUMBER).matches(string)) {
            editText.setText(DineUtils.formatPhoneNumber(string));
        } else {
            editText.setText(PhoneNumberUtils.stripSeparators(string));
        }
    }

    public static final void validateWithErrorMessage(@NotNull HyperionFloatLabelTextField hyperionFloatLabelTextField) {
        Intrinsics.checkNotNullParameter(hyperionFloatLabelTextField, "<this>");
        if (hyperionFloatLabelTextField.validate()) {
            return;
        }
        hyperionFloatLabelTextField.showNotValid(true);
    }
}
