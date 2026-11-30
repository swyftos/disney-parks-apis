package com.disney.wdpro.park.morescreen.linking;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.dashboard.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00062\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/morescreen/linking/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/park/morescreen/linking/b$a;", "Lkotlin/Function2;", "Lcom/disney/wdpro/support/dashboard/CTA;", "", "", "onClick", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "K", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/park/morescreen/linking/b$a;", "getItemCount", "()I", "holder", "position", "J", "(Lcom/disney/wdpro/park/morescreen/linking/b$a;I)V", "Lkotlin/jvm/functions/Function2;", "", "value", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class b extends RecyclerView.h<a> {

    @NotNull
    private List<CTA> items;

    @NotNull
    private final Function2<CTA, Integer, Unit> onClick;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/morescreen/linking/b$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/park/morescreen/linking/b;Landroid/view/View;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "", "d", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Landroid/widget/TextView;", "text", "Landroid/widget/TextView;", "getText", "()Landroid/widget/TextView;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @NotNull
        private final TextView text;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull b bVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = bVar;
            View viewFindViewById = view.findViewById(w6.text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.text = (TextView) viewFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, CTA cta, a aVar, View view) {
            bVar.onClick.invoke(cta, Integer.valueOf(aVar.getAdapterPosition()));
        }

        public final void d(@NotNull final CTA cta) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            this.text.setText(cta.getText().getText());
            this.text.setContentDescription(cta.getText().getAccessibilityText());
            TextView textView = this.text;
            final b bVar = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.morescreen.linking.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a.e(bVar, cta, this, view);
                }
            });
        }
    }

    public b(@NotNull Function2<? super CTA, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "onClick");
        this.onClick = function2;
        this.items = CollectionsKt.emptyList();
        setHasStableIds(true);
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.d(this.items.get(position));
    }

    @NotNull
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(y6.more_linking_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(this, viewInflate);
    }

    public int getItemCount() {
        return this.items.size();
    }

    public final void setItems(@NotNull List<CTA> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.items = list;
        notifyDataSetChanged();
    }
}
