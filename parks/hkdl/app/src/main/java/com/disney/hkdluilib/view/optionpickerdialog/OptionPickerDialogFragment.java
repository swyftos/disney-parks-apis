package com.disney.hkdluilib.view.optionpickerdialog;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.n;
import androidx.fragment.app.r;
import com.disney.hkdluilib.databinding.FragmentOptionPickerDialogBinding;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R)\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogFragment;", "Landroidx/appcompat/app/n;", "Lcom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogDisplayModel;", "displayModel", "Lkotlin/Function1;", "", "", "", "onClickConfirm", "<init>", "(Lcom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogDisplayModel;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogDisplayModel;", "getDisplayModel", "()Lcom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogDisplayModel;", "Lkotlin/jvm/functions/Function1;", "getOnClickConfirm", "()Lkotlin/jvm/functions/Function1;", "Lcom/disney/hkdluilib/databinding/FragmentOptionPickerDialogBinding;", "binding", "Lcom/disney/hkdluilib/databinding/FragmentOptionPickerDialogBinding;", "", "currentSelectedSet", "Ljava/util/Set;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOptionPickerDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerDialogFragment.kt\ncom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1573#2:80\n1604#2,3:81\n295#2,2:84\n1607#2:86\n*S KotlinDebug\n*F\n+ 1 OptionPickerDialogFragment.kt\ncom/disney/hkdluilib/view/optionpickerdialog/OptionPickerDialogFragment\n*L\n28#1:80\n28#1:81,3\n33#1:84,2\n28#1:86\n*E\n"})
public final class OptionPickerDialogFragment extends n implements TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;
    private FragmentOptionPickerDialogBinding binding;
    private final Set<Integer> currentSelectedSet;
    private final OptionPickerDialogDisplayModel displayModel;
    private final Function1<List<Integer>, Unit> onClickConfirm;

    /* JADX WARN: Multi-variable type inference failed */
    public OptionPickerDialogFragment(OptionPickerDialogDisplayModel optionPickerDialogDisplayModel, Function1<? super List<Integer>, Unit> function1) {
        Intrinsics.checkNotNullParameter(optionPickerDialogDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function1, "onClickConfirm");
        this.displayModel = optionPickerDialogDisplayModel;
        this.onClickConfirm = function1;
        this.currentSelectedSet = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateDialog$lambda$0$0$0$2(OptionPickerDialogFragment optionPickerDialogFragment, OptionItemView optionItemView, int i) {
        if (optionPickerDialogFragment.currentSelectedSet.size() < optionPickerDialogFragment.displayModel.getMaxSelection() && !optionItemView.getIsSelectedOption()) {
            optionPickerDialogFragment.currentSelectedSet.add(Integer.valueOf(i));
        } else if (optionPickerDialogFragment.currentSelectedSet.size() < optionPickerDialogFragment.displayModel.getMaxSelection() || optionItemView.getIsSelectedOption()) {
            optionPickerDialogFragment.currentSelectedSet.remove(Integer.valueOf(i));
        } else {
            Integer num = (Integer) CollectionsKt.firstOrNull(optionPickerDialogFragment.currentSelectedSet);
            if (num != null) {
                int iIntValue = num.intValue();
                optionPickerDialogFragment.currentSelectedSet.remove(Integer.valueOf(iIntValue));
                FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding = optionPickerDialogFragment.binding;
                if (fragmentOptionPickerDialogBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentOptionPickerDialogBinding = null;
                }
                Object childAt = fragmentOptionPickerDialogBinding.optionContainer.getChildAt(iIntValue);
                OptionItemView optionItemView2 = childAt instanceof OptionItemView ? (OptionItemView) childAt : null;
                if (optionItemView2 != null) {
                    optionItemView2.setSelectedOption(false);
                }
            }
            optionPickerDialogFragment.currentSelectedSet.add(Integer.valueOf(i));
        }
        optionItemView.setSelectedOption(!optionItemView.getIsSelectedOption());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0$1$0(OptionPickerDialogFragment optionPickerDialogFragment, View view) {
        if (optionPickerDialogFragment.currentSelectedSet.size() >= optionPickerDialogFragment.displayModel.getMinSelection()) {
            optionPickerDialogFragment.onClickConfirm.invoke(CollectionsKt.sorted(CollectionsKt.toList(optionPickerDialogFragment.currentSelectedSet)));
            optionPickerDialogFragment.dismiss();
        }
    }

    public final OptionPickerDialogDisplayModel getDisplayModel() {
        return this.displayModel;
    }

    public final Function1<List<Integer>, Unit> getOnClickConfirm() {
        return this.onClickConfirm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [android.view.View, com.disney.hkdluilib.view.optionpickerdialog.OptionItemView] */
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Object next;
        r activity = getActivity();
        if (activity == null) {
            throw new IllegalStateException("Activity cannot be null");
        }
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBindingInflate = FragmentOptionPickerDialogBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentOptionPickerDialogBindingInflate, "inflate(...)");
        this.binding = fragmentOptionPickerDialogBindingInflate;
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding = this.binding;
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding2 = null;
        if (fragmentOptionPickerDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentOptionPickerDialogBinding = null;
        }
        builder.setView((View) fragmentOptionPickerDialogBinding.getRoot());
        AlertDialog alertDialogCreate = builder.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding3 = this.binding;
        if (fragmentOptionPickerDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentOptionPickerDialogBinding3 = null;
        }
        fragmentOptionPickerDialogBinding3.container.setContentDescription(this.displayModel.getContainerContentDescriptionValue());
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding4 = this.binding;
        if (fragmentOptionPickerDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentOptionPickerDialogBinding4 = null;
        }
        fragmentOptionPickerDialogBinding4.title.setText(this.displayModel.getTitle());
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding5 = this.binding;
        if (fragmentOptionPickerDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentOptionPickerDialogBinding5 = null;
        }
        fragmentOptionPickerDialogBinding5.title.setContentDescription(this.displayModel.getTitleContentDescriptionValue());
        List<CharSequence> list = this.displayModel.getList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        final int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CharSequence charSequence = (CharSequence) obj;
            FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding6 = this.binding;
            if (fragmentOptionPickerDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentOptionPickerDialogBinding6 = null;
            }
            LinearLayout linearLayout = fragmentOptionPickerDialogBinding6.optionContainer;
            final ?? optionItemView = new OptionItemView(activity, null, 0, 6, null);
            List<String> optionItemContentDescriptionValueList = this.displayModel.getOptionItemContentDescriptionValueList();
            if (optionItemContentDescriptionValueList != null) {
                optionItemView.setContentDescription((CharSequence) CollectionsKt.getOrNull(optionItemContentDescriptionValueList, i));
            }
            Iterator<T> it = this.displayModel.getDefaultSelectedIndexList().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) next).intValue() != i);
            if (next != null) {
                optionItemView.setSelectedOption(true);
                this.currentSelectedSet.add(Integer.valueOf(i));
            }
            optionItemView.bind(new OptionItemDisplayModel(null, null, i, charSequence, 3, null), new Function0() { // from class: com.disney.hkdluilib.view.optionpickerdialog.b
                public final Object invoke() {
                    return OptionPickerDialogFragment.onCreateDialog$lambda$0$0$0$2(this.a, optionItemView, i);
                }
            });
            linearLayout.addView(optionItemView);
            arrayList.add(Unit.INSTANCE);
            i = i2;
        }
        FragmentOptionPickerDialogBinding fragmentOptionPickerDialogBinding7 = this.binding;
        if (fragmentOptionPickerDialogBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentOptionPickerDialogBinding2 = fragmentOptionPickerDialogBinding7;
        }
        TextView textView = fragmentOptionPickerDialogBinding2.done;
        textView.setContentDescription(this.displayModel.getDoneButtonContentDescriptionValue());
        textView.setText(this.displayModel.getDoneText());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.optionpickerdialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OptionPickerDialogFragment.onCreateDialog$lambda$0$1$0(this.a, view);
            }
        });
        return alertDialogCreate;
    }

    protected void onStart() {
        super/*androidx.fragment.app.l*/.onStart();
    }

    protected void onStop() {
        super/*androidx.fragment.app.l*/.onStop();
    }
}
