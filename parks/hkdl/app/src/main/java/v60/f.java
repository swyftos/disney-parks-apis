package v60;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lv60/f;", "Lcom/disney/wdpro/commons/adapter/c;", "Lv60/f$b;", "Ls60/d;", "Lv60/f$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lv60/f$a;)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lv60/f$b;", "holder", "item", "", "d", "(Lv60/f$b;Ls60/d;)V", "Lv60/f$a;", "c", "()Lv60/f$a;", "b", "a", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements com.disney.wdpro.commons.adapter.c<b, s60.d> {
    private final a listener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lv60/f$a;", "", "Ls60/d;", "item", "", "checked", "", "G1", "(Ls60/d;Z)V", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void G1(s60.d item, boolean checked);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lv60/f$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lv60/f;Landroid/view/ViewGroup;)V", "Ls60/d;", "item", "", "f", "(Ls60/d;)V", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "Ls60/d;", "Landroid/widget/TextView;", "titleTV", "Landroid/widget/TextView;", "descriptionTV", "Landroidx/appcompat/widget/SwitchCompat;", "enabledBTN", "Landroidx/appcompat/widget/SwitchCompat;", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 implements CompoundButton.OnCheckedChangeListener {
        private final TextView descriptionTV;
        private final SwitchCompat enabledBTN;
        private s60.d item;
        final /* synthetic */ f this$0;
        private final TextView titleTV;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(n60.d.subscription_list_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = fVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(n60.c.subscription_list_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.titleTV = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(n60.c.subscription_list_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.descriptionTV = (TextView) viewFindViewById2;
            SwitchCompat switchCompatFindViewById = ((RecyclerView.f0) this).itemView.findViewById(n60.c.subscription_list_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.enabledBTN = switchCompatFindViewById;
        }

        public final void f(s60.d item) {
            if (item != null) {
                this.item = item;
                this.titleTV.setText(item.getDisplayName());
                this.descriptionTV.setText(item.getDescription());
                this.enabledBTN.setOnCheckedChangeListener(null);
                this.enabledBTN.setChecked(item.getIsEnabled());
                this.enabledBTN.setOnCheckedChangeListener(this);
            }
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            Intrinsics.checkNotNullParameter(buttonView, "buttonView");
            a listener = this.this$0.getListener();
            if (listener != null) {
                s60.d dVar = this.item;
                if (dVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("item");
                    dVar = null;
                }
                listener.G1(dVar, isChecked);
            }
        }
    }

    public f(a aVar) {
        this.listener = aVar;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, s60.d item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.f(item);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, parent);
    }
}
