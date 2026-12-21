package jp.tokyodisneyresort.portalapp.ui.main.my;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyDiff.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/x;", "", "", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "old", "new", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Landroidx/recyclerview/widget/h$e;", "c", "()Landroidx/recyclerview/widget/h$e;", "a", "Ljava/util/List;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4343x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<AbstractC4348y> old;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<AbstractC4348y> new;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.x$a */
    /* JADX INFO: compiled from: MyDiff.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/x$a;", "Landroidx/recyclerview/widget/h$b;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/x;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a extends androidx.recyclerview.widget.h.b {
        public a() {
        }

        @Override // androidx.recyclerview.widget.h.b
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return C4448t.a(C4343x.this.old.get(oldItemPosition), C4343x.this.new.get(newItemPosition));
        }

        @Override // androidx.recyclerview.widget.h.b
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            return C4448t.a(((AbstractC4348y) C4343x.this.old.get(oldItemPosition)).getId(), ((AbstractC4348y) C4343x.this.new.get(newItemPosition)).getId());
        }

        @Override // androidx.recyclerview.widget.h.b
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            AbstractC4348y abstractC4348y = (AbstractC4348y) C4343x.this.old.get(oldItemPosition);
            AbstractC4348y abstractC4348y2 = (AbstractC4348y) C4343x.this.new.get(newItemPosition);
            if ((abstractC4348y instanceof AbstractC4348y.UserInfoItem) && (abstractC4348y2 instanceof AbstractC4348y.UserInfoItem)) {
                AbstractC4348y.UserInfoItem userInfoItem = (AbstractC4348y.UserInfoItem) abstractC4348y2;
                if (((AbstractC4348y.UserInfoItem) abstractC4348y).e(userInfoItem) && userInfoItem.getChangedAvatar()) {
                    return "payload_avatar";
                }
            }
            return ((abstractC4348y instanceof AbstractC4348y.TicketListItem) && (abstractC4348y2 instanceof AbstractC4348y.TicketListItem)) ? "payload_ticket_list" : super.getChangePayload(oldItemPosition, newItemPosition);
        }

        @Override // androidx.recyclerview.widget.h.b
        public int getNewListSize() {
            return C4343x.this.new.size();
        }

        @Override // androidx.recyclerview.widget.h.b
        public int getOldListSize() {
            return C4343x.this.old.size();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4343x(List<? extends AbstractC4348y> old, List<? extends AbstractC4348y> list) {
        C4448t.f(old, "old");
        C4448t.f(list, "new");
        this.old = old;
        this.new = list;
    }

    public final androidx.recyclerview.widget.h.e c() {
        androidx.recyclerview.widget.h.e eVarB = androidx.recyclerview.widget.h.b(new a());
        C4448t.e(eVarB, "calculateDiff(...)");
        return eVarB;
    }
}
