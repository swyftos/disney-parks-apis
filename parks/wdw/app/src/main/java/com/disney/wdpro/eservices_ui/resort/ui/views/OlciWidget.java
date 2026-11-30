package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciActiveBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciAvailableInBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciErrorBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciLoadingBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciModifyBinding;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.OlciWidgetExternalPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J&\u0010!\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010 H\u0016J&\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010 H\u0016R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget;", "Landroid/widget/LinearLayout;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/OlciWidgetView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "presenter", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;)V", "inflater", "Landroid/view/LayoutInflater;", "setResortIsDisneyOwned", "", "resortIsDisneyOwned", "", "setResortItem", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "showLoading", "hideLoading", "showError", "onRetry", "Lkotlin/Function0;", "showPending", "daysPendingUntilOLCI", "", "showActive", "guestIncentive", "ctaText", "ctaAnalyticsAction", "showCompleted", "headLine", "OlciWidgetListener", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOlciWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciWidget.kt\ncom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,172:1\n45#2:173\n45#2:174\n45#2:175\n*S KotlinDebug\n*F\n+ 1 OlciWidget.kt\ncom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget\n*L\n62#1:173\n85#1:174\n92#1:175\n*E\n"})
public class OlciWidget extends LinearLayout implements OlciWidgetView {

    @NotNull
    private final LayoutInflater inflater;

    @Inject
    public OlciWidgetExternalPresenter presenter;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget$OlciWidgetListener;", "", "onOlciButtonClicked", "", "olciNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OlciWidgetListener {
        void onOlciButtonClicked(@NotNull IntentNavigationEntry olciNavigationEntry);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlciWidget(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActive$lambda$0$0$0(OlciWidget olciWidget, Button button, String str, View view) {
        OlciWidgetExternalPresenter presenter = olciWidget.getPresenter();
        Object context = button.getContext();
        presenter.setOlciWidgetListener(context instanceof OlciWidgetListener ? (OlciWidgetListener) context : null);
        OlciWidgetExternalPresenter presenter2 = olciWidget.getPresenter();
        Context context2 = button.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        presenter2.olciButtonClick(context2, "ResortDetail", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCompleted$lambda$0$0$0(OlciWidget olciWidget, Button button, String str, View view) {
        OlciWidgetExternalPresenter presenter = olciWidget.getPresenter();
        Object context = button.getContext();
        presenter.setOlciWidgetListener(context instanceof OlciWidgetListener ? (OlciWidgetListener) context : null);
        OlciWidgetExternalPresenter presenter2 = olciWidget.getPresenter();
        Context context2 = button.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        presenter2.olciUpdateButtonClick(context2, "ResortDetail", str);
    }

    @NotNull
    public final OlciWidgetExternalPresenter getPresenter() {
        OlciWidgetExternalPresenter olciWidgetExternalPresenter = this.presenter;
        if (olciWidgetExternalPresenter != null) {
            return olciWidgetExternalPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void hideLoading() {
        if (getChildCount() > 0) {
            VistaRadialLoader vistaRadialLoaderFindViewById = getChildAt(0).findViewById(R.id.olci_card_loader);
            if (vistaRadialLoaderFindViewById != null) {
                vistaRadialLoaderFindViewById.stop();
            }
            removeViewAt(0);
        }
    }

    public final void setPresenter(@NotNull OlciWidgetExternalPresenter olciWidgetExternalPresenter) {
        Intrinsics.checkNotNullParameter(olciWidgetExternalPresenter, "<set-?>");
        this.presenter = olciWidgetExternalPresenter;
    }

    public final void setResortIsDisneyOwned(boolean resortIsDisneyOwned) {
        getPresenter().setResortIsDisneyOwned(resortIsDisneyOwned);
    }

    public void setResortItem(@Nullable ResortItem resortItem) {
        getPresenter().setResortItem(resortItem);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showActive(@Nullable String guestIncentive, @Nullable String ctaText, @Nullable final String ctaAnalyticsAction) {
        FinderitemRowOlciActiveBinding finderitemRowOlciActiveBindingInflate = FinderitemRowOlciActiveBinding.inflate(this.inflater, this, true);
        finderitemRowOlciActiveBindingInflate.finderDetailStartOlciGuestIncentive.setText(guestIncentive);
        final Button button = finderitemRowOlciActiveBindingInflate.finderDetailStartOlciButton;
        button.setText(ctaText);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OlciWidget.showActive$lambda$0$0$0(this.a, button, ctaAnalyticsAction, view);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showCompleted(@Nullable String headLine, @Nullable String ctaText, @Nullable final String ctaAnalyticsAction) {
        FinderitemRowOlciModifyBinding finderitemRowOlciModifyBindingInflate = FinderitemRowOlciModifyBinding.inflate(this.inflater, this, true);
        final Button button = finderitemRowOlciModifyBindingInflate.finderDetailModifyOlciButton;
        button.setText(ctaText);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OlciWidget.showCompleted$lambda$0$0$0(this.a, button, ctaAnalyticsAction, view);
            }
        });
        finderitemRowOlciModifyBindingInflate.finderDetailModifyOlciHeadline.setText(headLine);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showError(@NotNull final Function0<Unit> onRetry) {
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        if (getChildCount() > 0) {
            VistaRadialLoader vistaRadialLoaderFindViewById = getChildAt(0).findViewById(R.id.olci_card_loader);
            if (vistaRadialLoaderFindViewById != null) {
                vistaRadialLoaderFindViewById.stop();
            }
            removeViewAt(0);
        }
        FinderitemRowOlciErrorBinding.inflate(this.inflater, this, true).finderDetailOlciErrorView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onRetry.invoke();
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showLoading() {
        if (getChildCount() > 0) {
            removeViewAt(0);
        }
        VistaRadialLoader vistaRadialLoader = FinderitemRowOlciLoadingBinding.inflate(this.inflater, this, true).olciCardLoader;
        vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(vistaRadialLoader.getContext().getString(R.string.retrieving_reservation)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortOlciCardLoad", OlciWidget.class.getName(), t.c.ESERVICES, t.b.PARTIAL, MapsKt.emptyMap()));
        vistaRadialLoader.u();
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showPending(@Nullable String daysPendingUntilOLCI) {
        FinderitemRowOlciAvailableInBinding.inflate(this.inflater, this, true).finderDetailCheckinDaysPending.setText(daysPendingUntilOLCI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlciWidget(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) applicationContext).getResortUiComponent().inject(this);
        getPresenter().setView(this);
    }
}
