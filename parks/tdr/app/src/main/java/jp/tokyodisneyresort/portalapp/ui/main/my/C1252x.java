package jp.tokyodisneyresort.portalapp.ui.main.my;

import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyDiff.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/x;", "", "", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y;", "old", "new", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Landroidx/recyclerview/widget/h$e;", "c", "()Landroidx/recyclerview/widget/h$e;", "a", "Ljava/util/List;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1252x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List<AbstractC1257y> old;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<AbstractC1257y> new;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.x$a */
    /* JADX INFO: compiled from: MyDiff.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/x$a;", "Landroidx/recyclerview/widget/h$b;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/x;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class a extends androidx.recyclerview.widget.h.b {
        public a() {
        }

        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return C1346t.a(C1252x.this.old.get(oldItemPosition), C1252x.this.new.get(newItemPosition));
        }

        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            return C1346t.a(((AbstractC1257y) C1252x.this.old.get(oldItemPosition)).getId(), ((AbstractC1257y) C1252x.this.new.get(newItemPosition)).getId());
        }

        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            AbstractC1257y abstractC1257y = (AbstractC1257y) C1252x.this.old.get(oldItemPosition);
            AbstractC1257y abstractC1257y2 = (AbstractC1257y) C1252x.this.new.get(newItemPosition);
            if ((abstractC1257y instanceof AbstractC1257y.UserInfoItem) && (abstractC1257y2 instanceof AbstractC1257y.UserInfoItem)) {
                AbstractC1257y.UserInfoItem userInfoItem = (AbstractC1257y.UserInfoItem) abstractC1257y2;
                if (((AbstractC1257y.UserInfoItem) abstractC1257y).e(userInfoItem) && userInfoItem.getChangedAvatar()) {
                    return "payload_avatar";
                }
            }
            return ((abstractC1257y instanceof AbstractC1257y.TicketListItem) && (abstractC1257y2 instanceof AbstractC1257y.TicketListItem)) ? "payload_ticket_list" : super.getChangePayload(oldItemPosition, newItemPosition);
        }

        public int getNewListSize() {
            return C1252x.this.new.size();
        }

        public int getOldListSize() {
            return C1252x.this.old.size();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1252x(List<? extends AbstractC1257y> old, List<? extends AbstractC1257y> list) {
        C1346t.f(old, "old");
        C1346t.f(list, "new");
        this.old = old;
        this.new = list;
    }

    public final androidx.recyclerview.widget.h.e c() {
        androidx.recyclerview.widget.h.e eVarB = androidx.recyclerview.widget.h.b(new a());
        C1346t.e(eVarB, "calculateDiff(...)");
        return eVarB;
    }
}
