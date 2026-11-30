package com.disney.wdpro.ref_unify_messaging.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0014B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$b;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$a;", "listener", "<init>", "(Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$a;)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$b;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "b", "(Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$b;Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$a;", "getListener", "()Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$a;", "a", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class b implements com.disney.wdpro.commons.adapter.c<C0001b, g> {

    @Nullable
    private final a listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$a;", "", "", "j", "()V", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface a {
        void j();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ref_unify_messaging.ui.adapters.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/b;Landroid/view/View;)V", "Landroid/widget/Button;", "enableBTN", "Landroid/widget/Button;", "c", "()Landroid/widget/Button;", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public final class C0001b extends RecyclerView.g0 {

        @NotNull
        private final Button enableBTN;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0001b(@NotNull b bVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = bVar;
            View viewFindViewById = view.findViewById(z50.e.enable_notifications_btn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.enableBTN = (Button) viewFindViewById;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Button getEnableBTN() {
            return this.enableBTN;
        }
    }

    public b(@Nullable a aVar) {
        this.listener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b bVar, View view) {
        a aVar = bVar.listener;
        if (aVar != null) {
            aVar.j();
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@Nullable C0001b holder, @Nullable g item) {
        if (holder != null) {
            holder.getEnableBTN().setText(m.a(((RecyclerView.g0) holder).itemView.getContext().getString(z50.g.subscription_list_enable_button)));
            holder.getEnableBTN().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ref_unify_messaging.ui.adapters.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.d(this.a, view);
                }
            });
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0001b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(z50.f.subscription_lists_notifications_disabled, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C0001b(this, viewInflate);
    }
}
