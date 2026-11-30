package com.disney.commerce.hkdlcommercelib.models.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceBottomButtonsBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceButtonBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.hkdlcore.extensions.GridMarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"bind", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBottomButtonsBinding;", "buttons", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/ButtonConfig;", "spanCount", C4Constants.LogDomain.DEFAULT, "isVertical", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ButtonConfigKt {
    public static final void bind(CommerceBottomButtonsBinding commerceBottomButtonsBinding, List<ButtonConfig> list, int i, boolean z) {
        Intrinsics.checkNotNullParameter(commerceBottomButtonsBinding, "<this>");
        Intrinsics.checkNotNullParameter(list, "buttons");
        LinearLayout root = commerceBottomButtonsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewKt.visibleGone(root, !list.isEmpty());
        final Function2 function2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.c
            public final Object invoke(Object obj, Object obj2) {
                return ButtonConfigKt.bind$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        };
        final Function3 function3 = new Function3() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.d
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ButtonConfigKt.bind$lambda$1((HKDLViewHolder) obj, (ButtonConfig) obj2, ((Integer) obj3).intValue());
            }
        };
        HKDLBaseAdapter<ButtonConfig> hKDLBaseAdapter = new HKDLBaseAdapter<ButtonConfig>(function2, function3) { // from class: com.disney.commerce.hkdlcommercelib.models.ui.ButtonConfigKt$bind$buttonAdapter$1
        };
        RecyclerView recyclerView = commerceBottomButtonsBinding.rvButtons;
        hKDLBaseAdapter.submit(list);
        recyclerView.setAdapter(hKDLBaseAdapter);
        if (i > list.size()) {
            i = 1;
        }
        LinearLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(i, 1);
        if (z) {
            staggeredGridLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        }
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        Intrinsics.checkNotNull(recyclerView);
        ViewKt.replaceItemDecorations(recyclerView, new GridMarginDecoration(recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal)));
    }

    public static /* synthetic */ void bind$default(CommerceBottomButtonsBinding commerceBottomButtonsBinding, List list, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        bind(commerceBottomButtonsBinding, list, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a bind$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceButtonBinding commerceButtonBindingInflate = CommerceButtonBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceButtonBindingInflate, "inflate(...)");
        return commerceButtonBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1(HKDLViewHolder hKDLViewHolder, final ButtonConfig buttonConfig, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(buttonConfig, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceButtonBinding");
        CommerceButtonBinding commerceButtonBinding = (CommerceButtonBinding) binding;
        HyperionButton hyperionButton = commerceButtonBinding.button;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "button");
        ViewXKt.setContentDesc$default(hyperionButton, buttonConfig.getType() == HyperionButton.b.PRIMARY ? AutomationID.DPA_BUTTON_PRIMARY : AutomationID.DPA_BUTTON_SECONDARY, null, 2, null);
        commerceButtonBinding.button.setButtonType(buttonConfig.getType());
        HyperionButton hyperionButton2 = commerceButtonBinding.button;
        Context context = hyperionButton2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hyperionButton2.setText(ViewKt.localize(context, buttonConfig.getTitle()));
        commerceButtonBinding.button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonConfigKt.bind$lambda$1$0$0(buttonConfig, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1$0$0(ButtonConfig buttonConfig, View view) {
        Function1<View, Unit> onClick = buttonConfig.getOnClick();
        Intrinsics.checkNotNull(view);
        onClick.invoke(view);
    }
}
