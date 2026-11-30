package v60;

import com.disney.wdpro.commons.adapter.g;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lv60/e;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lv60/f$a;", "toggledListener", "Lv60/b$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lv60/f$a;Lv60/b$a;)V", "", "Ls60/d;", "list", "", "I", "(Ljava/util/List;)V", "item", "K", "(Ls60/d;)V", "J", "()V", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscriptionListsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionListsAdapter.kt\ncom/disney/wdpro/ref_unify_messaging/ui/adapters/SubscriptionListsAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class e extends com.disney.wdpro.commons.adapter.e<g> {
    public e(f.a aVar, b.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "toggledListener");
        Intrinsics.checkNotNullParameter(aVar2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(1, new t80.a(new f(aVar), new d(aVar)));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(2, new b(aVar2));
    }

    public final void I(List<s60.d> list) {
        List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
        list2.clear();
        if (list != null) {
            list2.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void J() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(2));
    }

    public final void K(s60.d item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(item);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf);
        }
    }
}
