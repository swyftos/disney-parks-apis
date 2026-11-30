package com.disney.commerce.hkdlcommercelib.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.databinding.HyperionTextFieldBinding;
import com.disney.hkdlcore.views.components.HyperionTextField;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011BG\u0012\u001e\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001f\u001a\u00020\u001a*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0\u00030\u001c¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c¢\u0006\u0004\b\"\u0010#R/\u0010\b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R/\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010&R6\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u001c2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001c8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010#R\u001e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010+¨\u00062"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter$ViewHolder;", "Lkotlin/Function1;", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onValidInput", "onInvalidInput", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter$ViewHolder;I)V", "validateAll", "()V", "Lcom/disney/hkdlcore/views/components/HyperionTextField;", C4Constants.LogDomain.DEFAULT, "isMandatoryField", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldValidationResult;", "validationFunctionList", "validate", "(Lcom/disney/hkdlcore/views/components/HyperionTextField;ZLjava/util/List;)Z", "newList", "updateList", "(Ljava/util/List;)V", "Lkotlin/jvm/functions/Function1;", "getOnValidInput", "()Lkotlin/jvm/functions/Function1;", "getOnInvalidInput", "Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldDisplayModel;", "value", "itemList", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "setItemList", C4Constants.LogDomain.DEFAULT, "hyperionTextFieldReferenceList", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHyperionTextFieldAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionTextFieldAdapter.kt\ncom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,139:1\n1563#2:140\n1634#2,3:141\n1878#2,3:166\n1803#2,3:169\n1573#2:174\n1604#2,4:175\n48#3,19:144\n84#3,3:163\n257#4,2:172\n*S KotlinDebug\n*F\n+ 1 HyperionTextFieldAdapter.kt\ncom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter\n*L\n22#1:140\n22#1:141,3\n90#1:166,3\n106#1:169,3\n130#1:174\n130#1:175,4\n55#1:144,19\n55#1:163,3\n122#1:172,2\n*E\n"})
public final class HyperionTextFieldAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<HyperionTextField> hyperionTextFieldReferenceList;
    private List<HyperionTextFieldDisplayModel> itemList;
    private final Function1<Pair<Integer, String>, Unit> onInvalidInput;
    private final Function1<Pair<Integer, String>, Unit> onValidInput;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/hkdlcore/views/components/HyperionTextField;", "view", "<init>", "(Lcom/disney/hkdlcore/views/components/HyperionTextField;)V", "Lcom/disney/hkdlcore/views/components/HyperionTextField;", "getView", "()Lcom/disney/hkdlcore/views/components/HyperionTextField;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final HyperionTextField view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(HyperionTextField hyperionTextField) {
            super(hyperionTextField);
            Intrinsics.checkNotNullParameter(hyperionTextField, "view");
            this.view = hyperionTextField;
        }

        public final HyperionTextField getView() {
            return this.view;
        }
    }

    public HyperionTextFieldAdapter(Function1<? super Pair<Integer, String>, Unit> function1, Function1<? super Pair<Integer, String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(function1, "onValidInput");
        Intrinsics.checkNotNullParameter(function2, "onInvalidInput");
        this.onValidInput = function1;
        this.onInvalidInput = function2;
        this.itemList = CollectionsKt.emptyList();
        this.hyperionTextFieldReferenceList = new ArrayList();
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public final List<HyperionTextFieldDisplayModel> getItemList() {
        return this.itemList;
    }

    public final Function1<Pair<Integer, String>, Unit> getOnInvalidInput() {
        return this.onInvalidInput;
    }

    public final Function1<Pair<Integer, String>, Unit> getOnValidInput() {
        return this.onValidInput;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItemList(List<HyperionTextFieldDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        List<HyperionTextFieldDisplayModel> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (HyperionTextFieldDisplayModel hyperionTextFieldDisplayModel : list2) {
            arrayList.add(null);
        }
        this.hyperionTextFieldReferenceList = CollectionsKt.toMutableList(arrayList);
        this.itemList = list;
        notifyDataSetChanged();
    }

    public final void updateList(List<String> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        if (this.itemList.size() < newList.size()) {
            return;
        }
        List<HyperionTextFieldDisplayModel> list = this.itemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HyperionTextFieldDisplayModel hyperionTextFieldDisplayModelCopy$default = (HyperionTextFieldDisplayModel) obj;
            String str = (String) CollectionsKt.getOrNull(newList, i);
            if (str != null && !StringsKt.isBlank(str)) {
                hyperionTextFieldDisplayModelCopy$default = HyperionTextFieldDisplayModel.copy$default(hyperionTextFieldDisplayModelCopy$default, str, null, false, 0, 0, null, null, null, null, null, null, null, 4094, null);
            }
            arrayList.add(hyperionTextFieldDisplayModelCopy$default);
            i = i2;
        }
        setItemList(arrayList);
    }

    public final boolean validate(HyperionTextField hyperionTextField, boolean z, List<? extends Function1<? super String, HyperionTextFieldValidationResult>> list) {
        String string;
        HyperionTextFieldValidationResult hyperionTextFieldValidationResult;
        Intrinsics.checkNotNullParameter(hyperionTextField, "<this>");
        Intrinsics.checkNotNullParameter(list, "validationFunctionList");
        Editable text = hyperionTextField.getBinding().etContent.getText();
        if (text == null || (string = text.toString()) == null) {
            string = C4Constants.LogDomain.DEFAULT;
        }
        if (z || !StringsKt.isBlank(string)) {
            hyperionTextFieldValidationResult = new HyperionTextFieldValidationResult(true, null, 0, 0, 12, null);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                HyperionTextFieldValidationResult hyperionTextFieldValidationResult2 = (HyperionTextFieldValidationResult) ((Function1) it.next()).invoke(string);
                if (!hyperionTextFieldValidationResult2.isValid()) {
                    hyperionTextFieldValidationResult = hyperionTextFieldValidationResult2;
                }
            }
        } else {
            hyperionTextFieldValidationResult = new HyperionTextFieldValidationResult(true, null, 0, 0, 12, null);
        }
        int validColor = hyperionTextFieldValidationResult.isValid() ? hyperionTextFieldValidationResult.getValidColor() : hyperionTextFieldValidationResult.getErrorColor();
        int errorColor = hyperionTextFieldValidationResult.isValid() ? R.color.hyperion_cool_gray_700 : hyperionTextFieldValidationResult.getErrorColor();
        HyperionTextFieldBinding binding = hyperionTextField.getBinding();
        binding.textInputLayoutContent.setDefaultHintTextColor(ColorStateList.valueOf(androidx.core.content.a.getColor(hyperionTextField.getContext(), errorColor)));
        binding.stateIndicator.setBackgroundResource(validColor);
        LinearLayout linearLayout = binding.layoutAlert;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutAlert");
        linearLayout.setVisibility(!hyperionTextFieldValidationResult.isValid() ? 0 : 8);
        binding.tvError.setText(hyperionTextFieldValidationResult.getErrorMessage());
        return hyperionTextFieldValidationResult.isValid();
    }

    public final void validateAll() {
        int i = 0;
        for (Object obj : this.hyperionTextFieldReferenceList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HyperionTextField hyperionTextField = (HyperionTextField) obj;
            if (hyperionTextField != null) {
                validate(hyperionTextField, this.itemList.get(i).isMandatoryField(), this.itemList.get(i).getValidationFunctionList());
            }
            i = i2;
        }
    }

    public void onBindViewHolder(final ViewHolder holder, int position) {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.hyperionTextFieldReferenceList.set(holder.getBindingAdapterPosition(), holder.getView());
        final HyperionTextFieldDisplayModel hyperionTextFieldDisplayModel = this.itemList.get(holder.getBindingAdapterPosition());
        final HyperionTextField view = holder.getView();
        TextInputLayout textInputLayout = view.getBinding().textInputLayoutContent;
        textInputLayout.setContentDescription(hyperionTextFieldDisplayModel.getPlaceHolderContentDescription());
        textInputLayout.setImportantForAccessibility(1);
        CharSequence placeHolder = hyperionTextFieldDisplayModel.getPlaceHolder();
        if (placeHolder == null || (string = placeHolder.toString()) == null) {
            string = C4Constants.LogDomain.DEFAULT;
        }
        view.setHints(string);
        TextInputEditText textInputEditText = view.getBinding().etContent;
        Intrinsics.checkNotNull(textInputEditText);
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.commerce.hkdlcommercelib.view.HyperionTextFieldAdapter$onBindViewHolder$lambda$0$1$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string2;
                if (s == null || (string2 = s.toString()) == null) {
                    string2 = C4Constants.LogDomain.DEFAULT;
                }
                if (this.this$0.validate(view, hyperionTextFieldDisplayModel.isMandatoryField(), hyperionTextFieldDisplayModel.getValidationFunctionList())) {
                    this.this$0.getOnValidInput().invoke(new Pair(Integer.valueOf(holder.getBindingAdapterPosition()), string2));
                } else {
                    this.this$0.getOnInvalidInput().invoke(new Pair(Integer.valueOf(holder.getBindingAdapterPosition()), string2));
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        textInputEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(hyperionTextFieldDisplayModel.getMaxInput())});
        textInputEditText.setInputType(hyperionTextFieldDisplayModel.getInputType());
        textInputEditText.setContentDescription(hyperionTextFieldDisplayModel.getEditTextContentDescription());
        textInputEditText.setImportantForAccessibility(1);
        view.setLayoutType(hyperionTextFieldDisplayModel.getLayoutType());
        String defaultValue = hyperionTextFieldDisplayModel.getDefaultValue();
        if (defaultValue != null) {
            view.getBinding().etContent.setText(Editable.Factory.getInstance().newEditable(defaultValue));
        }
        LinearLayout linearLayout = view.getBinding().layoutAlert;
        linearLayout.setImportantForAccessibility(1);
        linearLayout.setContentDescription(hyperionTextFieldDisplayModel.getErrorContentDescription());
        LinearLayout root = view.getBinding().getRoot();
        root.setImportantForAccessibility(1);
        root.setContentDescription(hyperionTextFieldDisplayModel.getContainerContentDescription());
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HyperionTextField hyperionTextField = new HyperionTextField(context, null, 0, 6, null);
        hyperionTextField.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new ViewHolder(hyperionTextField);
    }
}
