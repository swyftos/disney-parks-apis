package v60;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lv60/d;", "Lcom/disney/wdpro/commons/adapter/a;", "Lv60/f$b;", "Lv60/f;", "Ls60/d;", "Lv60/f$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lv60/f$a;)V", "Landroid/content/Context;", "context", "", "textToAnnounce", "", "e", "(Landroid/content/Context;Ljava/lang/String;)V", "holder", "item", "c", "(Lv60/f$b;Ls60/d;)V", "Lv60/f$a;", "getListener", "()Lv60/f$a;", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements com.disney.wdpro.commons.adapter.a<f.b, s60.d> {
    private final f.a listener;

    public d(f.a aVar) {
        this.listener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, s60.d dVar2, s60.d dVar3, View view, View view2) {
        f.a aVar = dVar.listener;
        if (aVar != null) {
            aVar.G1(dVar2, !dVar3.getIsEnabled());
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = view.getResources().getString(dVar3.getIsEnabled() ? n60.e.subscription_list_accessibility_subscription_list_subscribed : n60.e.subscription_list_accessibility_subscription_list_unsubscribed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dVar.e(context, string);
    }

    private final void e(Context context, String textToAnnounce) {
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(accessibilityEventObtain.getClass().getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(f.b holder, final s60.d item) {
        if (item != null) {
            Intrinsics.checkNotNull(holder);
            View view = ((RecyclerView.f0) holder).itemView;
            String strA = null;
            Context context = view != null ? view.getContext() : null;
            k70.d dVarL = new k70.d(((RecyclerView.f0) holder).itemView.getContext()).l(item.getDisplayName()).l(item.getDescription());
            if (context != null) {
                String string = context.getString(item.getIsEnabled() ? n60.e.subscription_list_accessibility_subscription_list_subscribed : n60.e.subscription_list_accessibility_subscription_list_unsubscribed);
                if (string != null) {
                    strA = m.a(string);
                }
            }
            k70.d dVarJ = dVarL.l(strA).j(n60.e.accessibility_button_suffix);
            final View view2 = ((RecyclerView.f0) holder).itemView;
            view2.setContentDescription(dVarJ.toString());
            view2.setOnClickListener(new View.OnClickListener() { // from class: v60.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    d.d(this.a, item, item, view2, view3);
                }
            });
        }
    }
}
