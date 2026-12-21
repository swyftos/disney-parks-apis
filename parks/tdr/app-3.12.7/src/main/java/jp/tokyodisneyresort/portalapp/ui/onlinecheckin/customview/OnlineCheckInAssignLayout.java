package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview;

import Ba.a;
import G9.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.M;
import p144kotlin.jvm.internal.N;
import p311xa.R0;

/* JADX INFO: compiled from: OnlineCheckInAssignLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u000e¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/customview/OnlineCheckInAssignLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "Lza/G;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "LG9/a;", "keyAssignMarkType", "paddingStart", "c", "(LG9/a;I)V", "value", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "getOnlineCheckInGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "setOnlineCheckInGroup", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInAssignLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private OnlineCheckinGroup onlineCheckInGroup;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return a.d(((OnlineCheckinAssignedMember) t10).Fn(), ((OnlineCheckinAssignedMember) t11).Fn());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInAssignLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [T, android.widget.FrameLayout$LayoutParams] */
    private final void a(OnlineCheckinGroup onlineCheckInGroup) {
        N n10 = new N();
        N n11 = new N();
        M m10 = new M();
        int i10 = R$dimen.online_check_in_group_icon_move_x;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        int iC = R0.c(i10, context);
        int size = onlineCheckInGroup.Gn().size();
        int i11 = onlineCheckInGroup.Fn() > size ? 4 : 5;
        OnlineCheckinReserver onlineCheckinReserverIn = onlineCheckInGroup.In();
        b(n11, n10, this, m10, iC, onlineCheckinReserverIn != null ? onlineCheckinReserverIn.Fn() : null);
        int i12 = 0;
        for (Object obj : C4423q.T0(onlineCheckInGroup.Gn(), new b())) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C4423q.u();
            }
            OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) obj;
            if (i12 < i11) {
                b(n11, n10, this, m10, iC, onlineCheckinAssignedMember.Gn());
            } else {
                c cVar = (c) n10.f47257a;
                if (cVar != null) {
                    cVar.setOverCount((size - i11) + 1);
                }
            }
            i12 = i13;
        }
        n11.f47257a = new FrameLayout.LayoutParams(-2, -2);
        int i14 = m10.f47256a;
        int i15 = R$dimen.online_check_in_group_mark_move_x;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        int iC2 = i14 + R0.c(i15, context2);
        if (onlineCheckInGroup.Fn() <= size) {
            c(G9.a.EDIT, iC2 - iC);
            return;
        }
        Context context3 = getContext();
        C4448t.e(context3, "getContext(...)");
        c cVar2 = new c(context3, null, 0, 6, null);
        cVar2.a();
        T t10 = n11.f47257a;
        ((FrameLayout.LayoutParams) t10).gravity = 16;
        ((FrameLayout.LayoutParams) t10).setMarginStart(m10.f47256a);
        addView(cVar2, (ViewGroup.LayoutParams) n11.f47257a);
        c(G9.a.ADD, iC2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, android.widget.FrameLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r2v0, types: [G9.c, T] */
    private static final void b(N<FrameLayout.LayoutParams> n10, N<c> n11, OnlineCheckInAssignLayout onlineCheckInAssignLayout, M m10, int i10, String str) {
        n10.f47257a = new FrameLayout.LayoutParams(-2, -2);
        Context context = onlineCheckInAssignLayout.getContext();
        C4448t.e(context, "getContext(...)");
        ?? cVar = new c(context, null, 0, 6, null);
        n11.f47257a = cVar;
        if (str == null) {
            str = "";
        }
        cVar.setAvatarIcon(str);
        FrameLayout.LayoutParams layoutParams = n10.f47257a;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(m10.f47256a);
        onlineCheckInAssignLayout.addView(n11.f47257a, n10.f47257a);
        m10.f47256a += i10;
    }

    private final void c(G9.a keyAssignMarkType, int paddingStart) {
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        G9.b bVar = new G9.b(context, null, 0, 6, null);
        bVar.setMark(keyAssignMarkType);
        int i10 = R$dimen.online_check_in_group_mark_move_y;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        bVar.setPadding(paddingStart, R0.c(i10, context2), 0, 0);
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

    public /* synthetic */ OnlineCheckInAssignLayout(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInAssignLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
    }
}
