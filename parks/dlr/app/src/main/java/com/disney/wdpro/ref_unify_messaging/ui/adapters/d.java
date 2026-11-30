package com.disney.wdpro.ref_unify_messaging.ui.adapters;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import z50.g;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/d;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$b;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f;", "Lcom/disney/wdpro/ref_unify_messaging/model/d;", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$a;", "listener", "<init>", "(Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$a;)V", "Landroid/content/Context;", "context", "", "textToAnnounce", "", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "b", "(Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$b;Lcom/disney/wdpro/ref_unify_messaging/model/d;)V", "Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$a;", "getListener", "()Lcom/disney/wdpro/ref_unify_messaging/ui/adapters/f$a;", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class d implements com.disney.wdpro.commons.adapter.a<f.b, com.disney.wdpro.ref_unify_messaging.model.d> {

    @Nullable
    private final f.a listener;

    public d(@Nullable f.a aVar) {
        this.listener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(d dVar, com.disney.wdpro.ref_unify_messaging.model.d dVar2, com.disney.wdpro.ref_unify_messaging.model.d dVar3, View view, View view2) {
        f.a aVar = dVar.listener;
        if (aVar != null) {
            aVar.r(dVar2, !dVar3.getIsEnabled());
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = view.getResources().getString(dVar3.getIsEnabled() ? g.subscription_list_accessibility_subscription_list_subscribed : g.subscription_list_accessibility_subscription_list_unsubscribed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dVar.d(context, string);
    }

    private final void d(Context context, String textToAnnounce) {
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolderAccessibility(@Nullable f.b holder, @Nullable final com.disney.wdpro.ref_unify_messaging.model.d item) {
        if (item != null) {
            Intrinsics.checkNotNull(holder);
            View view = ((RecyclerView.g0) holder).itemView;
            String strA = null;
            Context context = view != null ? view.getContext() : null;
            com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext()).m(item.getDisplayName()).m(item.getDescription());
            if (context != null) {
                String string = context.getString(item.getIsEnabled() ? g.subscription_list_accessibility_subscription_list_subscribed : g.subscription_list_accessibility_subscription_list_unsubscribed);
                if (string != null) {
                    strA = m.a(string);
                }
            }
            com.disney.wdpro.support.accessibility.d dVarK = dVarM.m(strA).k(g.accessibility_button_suffix);
            final View view2 = ((RecyclerView.g0) holder).itemView;
            view2.setContentDescription(dVarK.toString());
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ref_unify_messaging.ui.adapters.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    d.c(this.a, item, item, view2, view3);
                }
            });
        }
    }
}
