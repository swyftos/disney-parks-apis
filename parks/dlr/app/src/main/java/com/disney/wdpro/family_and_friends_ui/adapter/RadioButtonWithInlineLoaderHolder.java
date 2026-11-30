package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonHolder;", "parent", "Landroid/view/ViewGroup;", "optionSelectedListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;)V", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getLoader", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RadioButtonWithInlineLoaderHolder<T extends RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType> extends RadioButtonHolder<T> {

    @NotNull
    private final VistaRadialLoader loader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioButtonWithInlineLoaderHolder(@NotNull ViewGroup viewGroup, @Nullable RadioButtonAdapter.OptionSelectedListener<T> optionSelectedListener) {
        super(viewGroup, R.layout.item_two_options_with_loading_generic, optionSelectedListener);
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        VistaRadialLoader vistaRadialLoaderFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.options_loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.loader = vistaRadialLoaderFindViewById;
    }

    @NotNull
    public final VistaRadialLoader getLoader() {
        return this.loader;
    }
}
