package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionsView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J4\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubActionsView;", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "layoutResId", "", "setActions", "", "dataModelPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "dataModelSecondary", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "primaryAccessibility", "", "secondaryAccessibility", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HubActionsView extends ActionsView {
    public Map<Integer, View> _$_findViewCache;

    @Override // com.disney.wdpro.support.dashboard.ActionsView
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.disney.wdpro.support.dashboard.ActionsView
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubActionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
    }

    public /* synthetic */ HubActionsView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.disney.wdpro.support.dashboard.ActionsView
    public int layoutResId() {
        return R.layout.template_sub_hub_actions;
    }

    @Override // com.disney.wdpro.support.dashboard.ActionsView
    public void setActions(CTA dataModelPrimary, CTA dataModelSecondary, ActionHandler actionHandler, boolean primaryAccessibility, boolean secondaryAccessibility) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (dataModelPrimary != null) {
            AppCompatButton appCompatButton = (HyperionButton) _$_findCachedViewById(R.id.tmpsubacts_primary);
            Intrinsics.checkNotNullExpressionValue(appCompatButton, "tmpsubacts_primary");
            setupAction((TextView) appCompatButton, dataModelPrimary, actionHandler);
        }
        if (dataModelSecondary != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary);
            Intrinsics.checkNotNullExpressionValue(textView, "tmpsubacts_secondary");
            setupAction(textView, dataModelSecondary, actionHandler);
        }
    }
}
