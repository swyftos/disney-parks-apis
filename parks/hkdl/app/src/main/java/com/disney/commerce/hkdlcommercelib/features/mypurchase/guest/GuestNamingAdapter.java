package com.disney.commerce.hkdlcommercelib.features.mypurchase.guest;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import androidx.lifecycle.r0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceTextFieldBinding;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", C4Constants.LogDomain.DEFAULT, "Landroidx/lifecycle/r0;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "inputs", "<init>", "(Landroidx/lifecycle/r0;)V", "Landroidx/lifecycle/r0;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuestNamingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestNamingAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingAdapter\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,23:1\n48#2,19:24\n84#2,3:43\n*S KotlinDebug\n*F\n+ 1 GuestNamingAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingAdapter\n*L\n15#1:24,19\n15#1:43,3\n*E\n"})
public final class GuestNamingAdapter extends HKDLBaseAdapter<String> {
    public static final int $stable = 8;
    private final r0<Map<Integer, String>> inputs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuestNamingAdapter(final r0<Map<Integer, String>> r0Var) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.a
            public final Object invoke(Object obj, Object obj2) {
                return GuestNamingAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.b
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return GuestNamingAdapter._init_$lambda$1(r0Var, (HKDLViewHolder) obj, (String) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        Intrinsics.checkNotNullParameter(r0Var, "inputs");
        this.inputs = r0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceTextFieldBinding commerceTextFieldBindingInflate = CommerceTextFieldBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceTextFieldBindingInflate, "inflate(...)");
        return commerceTextFieldBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(final r0 r0Var, HKDLViewHolder hKDLViewHolder, String str, final int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(str, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceTextFieldBinding");
        CommerceTextFieldBinding commerceTextFieldBinding = (CommerceTextFieldBinding) binding;
        commerceTextFieldBinding.tvInput.setHints(str);
        TextInputEditText textInputEditText = commerceTextFieldBinding.tvInput.getBinding().etContent;
        Intrinsics.checkNotNullExpressionValue(textInputEditText, "etContent");
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.GuestNamingAdapter$_init_$lambda$1$0$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                r0 r0Var2 = r0Var;
                Map map = (Map) r0Var2.getValue();
                if (map != null) {
                    map.put(Integer.valueOf(i), String.valueOf(s));
                } else {
                    map = null;
                }
                r0Var2.setValue(map);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        return Unit.INSTANCE;
    }
}
