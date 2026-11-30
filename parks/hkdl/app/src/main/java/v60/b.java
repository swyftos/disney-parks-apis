package v60;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.disney.wdpro.commons.adapter.g;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lv60/b;", "Lcom/disney/wdpro/commons/adapter/c;", "Lv60/b$b;", "Lcom/disney/wdpro/commons/adapter/g;", "Lv60/b$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lv60/b$a;)V", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Lv60/b$b;", "holder", "item", "", "d", "(Lv60/b$b;Lcom/disney/wdpro/commons/adapter/g;)V", "Lv60/b$a;", "getListener", "()Lv60/b$a;", "b", "a", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.commons.adapter.c<C0061b, g> {
    private final a listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lv60/b$a;", "", "", "X", "()V", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void X();
    }

    /* JADX INFO: renamed from: v60.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lv60/b$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Lv60/b;Landroid/view/View;)V", "Landroid/widget/Button;", "enableBTN", "Landroid/widget/Button;", "f", "()Landroid/widget/Button;", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class C0061b extends RecyclerView.f0 {
        private final Button enableBTN;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0061b(b bVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = bVar;
            View viewFindViewById = view.findViewById(n60.c.enable_notifications_btn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.enableBTN = (Button) viewFindViewById;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Button getEnableBTN() {
            return this.enableBTN;
        }
    }

    public b(a aVar) {
        this.listener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b bVar, View view) {
        a aVar = bVar.listener;
        if (aVar != null) {
            aVar.X();
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0061b holder, g item) {
        if (holder != null) {
            holder.getEnableBTN().setText(m.a(((RecyclerView.f0) holder).itemView.getContext().getString(n60.e.subscription_list_enable_button)));
            holder.getEnableBTN().setOnClickListener(new View.OnClickListener() { // from class: v60.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.e(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0061b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(n60.d.subscription_lists_notifications_disabled, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C0061b(this, viewInflate);
    }
}
