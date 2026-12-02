package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview;

import Ba.a;
import H9.c;
import U7.P0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.M;
import p032kotlin.jvm.internal.N;

/* JADX INFO: compiled from: OnlineCheckInAssignLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u000e¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/customview/OnlineCheckInAssignLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "LH9/a;", "keyAssignMarkType", "paddingStart", "c", "(LH9/a;I)V", "value", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "getOnlineCheckInGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "setOnlineCheckInGroup", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInAssignLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private OnlineCheckinGroup onlineCheckInGroup;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return a.d(((OnlineCheckinAssignedMember) t).Zm(), ((OnlineCheckinAssignedMember) t2).Zm());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInAssignLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [T, android.widget.FrameLayout$LayoutParams] */
    private final void a(OnlineCheckinGroup onlineCheckInGroup) {
        N n = new N();
        N n2 = new N();
        M m = new M();
        int i = R.dimen.online_check_in_group_icon_move_x;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        int iC = P0.c(i, context);
        int size = onlineCheckInGroup.an().size();
        int i2 = onlineCheckInGroup.Zm() > size ? 4 : 5;
        OnlineCheckinReserver onlineCheckinReserverCn = onlineCheckInGroup.cn();
        b(n2, n, this, m, iC, onlineCheckinReserverCn != null ? onlineCheckinReserverCn.Zm() : null);
        int i3 = 0;
        for (Object obj : C1321q.T0(onlineCheckInGroup.an(), new b())) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                C1321q.u();
            }
            OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) obj;
            if (i3 < i2) {
                b(n2, n, this, m, iC, onlineCheckinAssignedMember.an());
            } else {
                c cVar = (c) n.a;
                if (cVar != null) {
                    cVar.setOverCount((size - i2) + 1);
                }
            }
            i3 = i4;
        }
        n2.a = new FrameLayout.LayoutParams(-2, -2);
        int i5 = m.a;
        int i6 = R.dimen.online_check_in_group_mark_move_x;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        int iC2 = i5 + P0.c(i6, context2);
        if (onlineCheckInGroup.Zm() <= size) {
            c(H9.a.EDIT, iC2 - iC);
            return;
        }
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        c cVar2 = new c(context3, null, 0, 6, null);
        cVar2.a();
        T t = n2.a;
        ((FrameLayout.LayoutParams) t).gravity = 16;
        ((FrameLayout.LayoutParams) t).setMarginStart(m.a);
        addView(cVar2, (ViewGroup.LayoutParams) n2.a);
        c(H9.a.ADD, iC2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, android.widget.FrameLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r2v0, types: [H9.c, T] */
    private static final void b(N<FrameLayout.LayoutParams> n, N<c> n2, OnlineCheckInAssignLayout onlineCheckInAssignLayout, M m, int i, String str) {
        n.a = new FrameLayout.LayoutParams(-2, -2);
        Context context = onlineCheckInAssignLayout.getContext();
        C1346t.e(context, "getContext(...)");
        ?? cVar = new c(context, null, 0, 6, null);
        n2.a = cVar;
        if (str == null) {
            str = "";
        }
        cVar.setAvatarIcon(str);
        FrameLayout.LayoutParams layoutParams = n.a;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(m.a);
        onlineCheckInAssignLayout.addView(n2.a, n.a);
        m.a += i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [H9.b, android.view.View] */
    private final void c(H9.a keyAssignMarkType, int paddingStart) {
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        ?? bVar = new H9.b(context, null, 0, 6, null);
        bVar.setMark(keyAssignMarkType);
        int i = R.dimen.online_check_in_group_mark_move_y;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        bVar.setPadding(paddingStart, P0.c(i, context2), 0, 0);
        addView(bVar);
    }

    public final OnlineCheckinGroup getOnlineCheckInGroup() {
        return this.onlineCheckInGroup;
    }

    public final void setOnlineCheckInGroup(OnlineCheckinGroup onlineCheckinGroup) {
        if (onlineCheckinGroup != null) {
            this.onlineCheckInGroup = onlineCheckinGroup;
            removeAllViews();
            a(onlineCheckinGroup);
        }
    }

    public /* synthetic */ OnlineCheckInAssignLayout(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInAssignLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
    }
}
