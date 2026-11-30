package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciActiveExternalBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciAvailableInExternalBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowOlciModifyBinding;
import com.disney.wdpro.eservices_ui.databinding.FinderitemRowUnlockDoorBinding;
import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.OlciWidgetExternalPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetExternalView;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001b\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b \u0010\u001cJ\u0019\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001c\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&R\"\u0010(\u001a\u00020'8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidgetExternal;", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/OlciWidgetExternalView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbn/b;", "navigationExecutor", "", "setNavigationExecutor", "(Lbn/b;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "cancelNavigationEntry", "setCancelNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "setResortItem", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "", "guestIncentive", "ctaText", "ctaAnalyticsAction", "showActive", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showUnlockDoorWidget", "(Ljava/lang/String;Ljava/lang/String;)V", "headLine", "showCompleted", "daysPendingUntilOLCI", "showPending", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "Lbn/b;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;", "externalPresenter", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;", "getExternalPresenter", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;", "setExternalPresenter", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/OlciWidgetExternalPresenter;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OlciWidgetExternal extends OlciWidget implements OlciWidgetExternalView {

    @Nullable
    private NavigationEntry<?> cancelNavigationEntry;

    @Inject
    public OlciWidgetExternalPresenter externalPresenter;

    @NotNull
    private final LayoutInflater inflater;

    @Nullable
    private bn.b navigationExecutor;

    @Nullable
    private ResortItem resortItem;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlciWidgetExternal(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActive$lambda$0$0$0(OlciWidgetExternal olciWidgetExternal, String str, Button button, View view) {
        if (olciWidgetExternal.resortItem == null || olciWidgetExternal.navigationExecutor == null) {
            return;
        }
        olciWidgetExternal.getExternalPresenter().trackOlciCtaAnalytics(olciWidgetExternal.resortItem, "Dashboard", str);
        ResortCheckInActivity.Companion companion = ResortCheckInActivity.INSTANCE;
        Context context = button.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ResortItem resortItem = olciWidgetExternal.resortItem;
        Intrinsics.checkNotNull(resortItem);
        String reservationNumber = resortItem.getReservationNumber();
        Intrinsics.checkNotNullExpressionValue(reservationNumber, "getReservationNumber(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.createIntentForCheckIn(context, reservationNumber, "Dashboard")).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        bn.b bVar = olciWidgetExternal.navigationExecutor;
        if (bVar != null) {
            bVar.navigate("", intentNavigationEntryM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCompleted$lambda$0$0$0(OlciWidgetExternal olciWidgetExternal, String str, Button button, View view) {
        if (olciWidgetExternal.resortItem == null || olciWidgetExternal.navigationExecutor == null) {
            return;
        }
        olciWidgetExternal.getExternalPresenter().trackOlciCtaAnalytics(olciWidgetExternal.resortItem, "Dashboard", str);
        ResortCheckInActivity.Companion companion = ResortCheckInActivity.INSTANCE;
        Context context = button.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ResortItem resortItem = olciWidgetExternal.resortItem;
        Intrinsics.checkNotNull(resortItem);
        String reservationNumber = resortItem.getReservationNumber();
        Intrinsics.checkNotNullExpressionValue(reservationNumber, "getReservationNumber(...)");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.createIntentToUpdateCheckIn(context, reservationNumber, "Dashboard")).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        bn.b bVar = olciWidgetExternal.navigationExecutor;
        if (bVar != null) {
            bVar.navigate("", intentNavigationEntryM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnlockDoorWidget$lambda$0$0$0(OlciWidgetExternal olciWidgetExternal, String str, Button button, View view) {
        if (olciWidgetExternal.navigationExecutor != null) {
            olciWidgetExternal.getExternalPresenter().trackDoorUnlockButton(olciWidgetExternal.resortItem, "Dashboard", str);
            Context context = button.getContext();
            ResortItem resortItem = olciWidgetExternal.resortItem;
            String reservationNumber = null;
            if (resortItem != null && resortItem != null) {
                reservationNumber = resortItem.getReservationNumber();
            }
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(BaseUnlockActivity.createIntentForDigitalKey(context, reservationNumber)).withAnimations(new com.disney.wdpro.support.anim.f()).m();
            bn.b bVar = olciWidgetExternal.navigationExecutor;
            if (bVar != null) {
                bVar.navigate("", intentNavigationEntryM);
            }
        }
    }

    @NotNull
    public OlciWidgetExternalPresenter getExternalPresenter() {
        OlciWidgetExternalPresenter olciWidgetExternalPresenter = this.externalPresenter;
        if (olciWidgetExternalPresenter != null) {
            return olciWidgetExternalPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("externalPresenter");
        return null;
    }

    public void setCancelNavigationEntry(@Nullable NavigationEntry<?> cancelNavigationEntry) {
        this.cancelNavigationEntry = cancelNavigationEntry;
    }

    public void setExternalPresenter(@NotNull OlciWidgetExternalPresenter olciWidgetExternalPresenter) {
        Intrinsics.checkNotNullParameter(olciWidgetExternalPresenter, "<set-?>");
        this.externalPresenter = olciWidgetExternalPresenter;
    }

    public void setNavigationExecutor(@Nullable bn.b navigationExecutor) {
        this.navigationExecutor = navigationExecutor;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget
    public void setResortItem(@Nullable ResortItem resortItem) {
        this.resortItem = resortItem;
        removeAllViews();
        getExternalPresenter().setResortItem(resortItem);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget, com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showActive(@Nullable String guestIncentive, @Nullable String ctaText, @Nullable final String ctaAnalyticsAction) {
        FinderitemRowOlciActiveExternalBinding finderitemRowOlciActiveExternalBindingInflate = FinderitemRowOlciActiveExternalBinding.inflate(this.inflater, this, true);
        final Button button = finderitemRowOlciActiveExternalBindingInflate.finderDetailStartOlciButton;
        button.setText(ctaText);
        button.setTypeface(com.disney.wdpro.support.font.a.d(button.getContext()));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OlciWidgetExternal.showActive$lambda$0$0$0(this.a, ctaAnalyticsAction, button, view);
            }
        });
        finderitemRowOlciActiveExternalBindingInflate.finderDetailStartOlciGuestIncentive.setText(guestIncentive);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget, com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showCompleted(@Nullable String headLine, @Nullable String ctaText, @Nullable final String ctaAnalyticsAction) {
        FinderitemRowOlciModifyBinding finderitemRowOlciModifyBindingInflate = FinderitemRowOlciModifyBinding.inflate(this.inflater, this, true);
        final Button button = finderitemRowOlciModifyBindingInflate.finderDetailModifyOlciButton;
        button.setText(ctaText);
        button.setTypeface(com.disney.wdpro.support.font.a.d(button.getContext()));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OlciWidgetExternal.showCompleted$lambda$0$0$0(this.a, ctaAnalyticsAction, button, view);
            }
        });
        finderitemRowOlciModifyBindingInflate.finderDetailModifyOlciHeadline.setText(headLine);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget, com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetView
    public void showPending(@Nullable String daysPendingUntilOLCI) {
        FinderitemRowOlciAvailableInExternalBinding.inflate(this.inflater, this, true).finderDetailCheckinDaysPending.setText(daysPendingUntilOLCI);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.OlciWidgetExternalView
    public void showUnlockDoorWidget(@Nullable String ctaText, @Nullable final String ctaAnalyticsAction) {
        final Button button = FinderitemRowUnlockDoorBinding.inflate(this.inflater, this, true).eservicesUnlockDoorButton;
        button.setText(ctaText);
        button.setTypeface(com.disney.wdpro.support.font.a.d(button.getContext()));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OlciWidgetExternal.showUnlockDoorWidget$lambda$0$0$0(this.a, ctaAnalyticsAction, button, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlciWidgetExternal(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) applicationContext).getResortUiComponent().inject(this);
        getExternalPresenter().setExternalView(this);
        setOrientation(1);
    }
}
