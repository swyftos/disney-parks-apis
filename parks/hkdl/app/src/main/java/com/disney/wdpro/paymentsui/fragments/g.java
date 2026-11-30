package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.method.PasswordTransformationMethod;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.v;
import t30.w;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001CB/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J-\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00102R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/g;", "Lcom/disney/wdpro/paymentsui/fragments/i;", "", "", "displaySecCode", "", "iconUrl", "Lr30/b;", "cardToEdit", "Lcom/disney/wdpro/paymentsui/fragments/i$a;", "flow", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lr30/b;Lcom/disney/wdpro/paymentsui/fragments/i$a;)V", "", "inject", "()V", "t3", "n3", "h3", "G3", "j3", "rewardsCard", "F3", "(Lr30/b;)V", "message", "Landroid/text/SpannableString;", "i3", "(Ljava/lang/String;)Landroid/text/SpannableString;", "m3", "l3", "()Z", "r3", "s3", "token", "k3", "(Ljava/lang/String;)Z", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Ljava/lang/String;", "Lr30/b;", "Lcom/disney/wdpro/paymentsui/fragments/i$a;", "Lcom/disney/wdpro/paymentsui/fragments/g$a;", "rewardsCardEventListener", "Lcom/disney/wdpro/paymentsui/fragments/g$a;", "Lv30/f;", "rewardsCardEntryViewModel", "Lv30/f;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "", "originalAmountOnCard", "D", "Lnp/j;", "currentView", "Lnp/j;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddEditRewardsCardCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditRewardsCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,569:1\n25#2,11:570\n59#2:581\n52#2:582\n1#3:583\n*S KotlinDebug\n*F\n+ 1 AddEditRewardsCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment\n*L\n56#1:570,11\n76#1:581\n77#1:582\n*E\n"})
public final class g extends i {
    private final DisplayCard cardToEdit;
    private np.j currentView;
    private final i.a flow;
    private final String iconUrl;
    private double originalAmountOnCard;
    private v30.c paymentViewModel;
    private v30.f rewardsCardEntryViewModel;
    private a rewardsCardEventListener;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001cH&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/g$a;", "Lt30/v;", "Lr30/b;", "card", "", "h", "(Lr30/b;)V", "navigateBack", "()V", "", "paymentHeader", "b", "(Ljava/lang/String;)V", "pendingNewRewardsCard", "title", "I", "(Lr30/b;Ljava/lang/String;)V", "pendingNewStoredValueCard", "walletHeader", "l0", "(Lr30/b;Ljava/lang/String;Ljava/lang/String;)V", "h1", "", "loading", "i", "(Z)V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a extends v {
        void I(DisplayCard pendingNewRewardsCard, String title);

        void a(n30.c event, Map<String, String> contextMap);

        void b(String paymentHeader);

        void h(DisplayCard card);

        void h1();

        default void i(boolean loading) {
        }

        void l0(DisplayCard pendingNewStoredValueCard, String title, String walletHeader);

        void navigateBack();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i.a.values().length];
            try {
                iArr[i.a.EDIT_FROM_PAYMENT_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.a.EDIT_FROM_WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.a.ADD_NEW_CARD_TO_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i.a.ADD_SAVED_CARD_TO_ORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"com/disney/wdpro/paymentsui/fragments/g$c", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "Lr30/b;", "card", "", "b", "(Lr30/b;)V", "", "message", "c", "(Lr30/b;Ljava/lang/String;)V", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements StoredValueTileView.a {
        c() {
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.a
        public void a(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar = g.this.paymentViewModel;
            v30.f fVar = null;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            v30.c.E1(cVar, card, false, 2, null);
            v30.f fVar2 = g.this.rewardsCardEntryViewModel;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            } else {
                fVar = fVar2;
            }
            fVar.o0();
            g.this.h3();
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.a
        public void b(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            g.this.j3();
            a aVar = g.this.rewardsCardEventListener;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                aVar = null;
            }
            aVar.h(card);
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.a
        public void c(DisplayCard card, String message) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(message, "message");
            g.this.F3(card);
            v30.f fVar = g.this.rewardsCardEntryViewModel;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar = null;
            }
            fVar.G();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Boolean bool, String str, DisplayCard displayCard, i.a aVar) {
        super(bool);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        Intrinsics.checkNotNullParameter(aVar, "flow");
        this.iconUrl = str;
        this.cardToEdit = displayCard;
        this.flow = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A3(g gVar, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        a aVar = gVar.rewardsCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            aVar = null;
        }
        aVar.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B3(g gVar, Boolean bool) {
        a aVar = gVar.rewardsCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            aVar = null;
        }
        Intrinsics.checkNotNull(bool);
        aVar.i(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C3(g gVar, Double d) {
        v30.c cVar = gVar.paymentViewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            v30.c cVar3 = gVar.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar2 = cVar3;
            }
            if (cVar2.y0().getValue() != null) {
                gVar.h3();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(g gVar, np.j jVar, Throwable th) {
        if (th != null) {
            v30.f fVar = gVar.rewardsCardEntryViewModel;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar = null;
            }
            if (!Intrinsics.areEqual(fVar.getErrorCodeFromBackend(), "400")) {
                a aVar = gVar.rewardsCardEventListener;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    aVar = null;
                }
                aVar.j0("", "", th);
            }
            Map<String, String> mapV2 = gVar.v2();
            Context context = gVar.getContext();
            String strD = context != null ? f0.d(context, "payment_card_num_error") : null;
            qm.j jVar2 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(jVar2, "analyticsHelper");
            g0.z(mapV2, "RC", strD, "GiftRewardCard", "400", jVar2);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Context context2 = gVar.getContext();
            shopDisneyContentAwareTextField.setHelperText(context2 != null ? f0.d(context2, "payment_card_num_error") : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) gVar).crashHelper.recordCustomEvent("Failed to Tokenize RC", "Tokenize failure", linkedHashMap);
            jVar.svCardNumberField.M(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E3(g gVar, np.j jVar, Throwable th) {
        if (th != null) {
            v30.f fVar = gVar.rewardsCardEntryViewModel;
            String strD = null;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar = null;
            }
            Map.Entry<String, com.disney.wdpro.payments.models.o> entryL = fVar.L();
            if (entryL == null) {
                Map<String, String> mapV2 = gVar.v2();
                String strF = f0.f(gVar, "payment_balance_lookup_error");
                v30.f fVar2 = gVar.rewardsCardEntryViewModel;
                if (fVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    fVar2 = null;
                }
                String errorCodeFromBackend = fVar2.getErrorCodeFromBackend();
                qm.j jVar2 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(jVar2, "analyticsHelper");
                g0.z(mapV2, "RC", strF, "GiftRewardCard", errorCodeFromBackend, jVar2);
                Context context = gVar.getContext();
                if (context != null) {
                    strD = f0.d(context, "payment_balance_lookup_error");
                }
            } else if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                Map<String, String> mapV3 = gVar.v2();
                Context context2 = gVar.getContext();
                String strD2 = context2 != null ? f0.d(context2, "payment_balance_lookup_error") : null;
                qm.j jVar3 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(jVar3, "analyticsHelper");
                g0.z(mapV3, "RC", strD2, "GiftRewardCard", "602", jVar3);
                Context context3 = gVar.getContext();
                if (context3 != null) {
                    strD = f0.d(context3, "payment_balance_lookup_error");
                }
            } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                Map<String, String> mapV4 = gVar.v2();
                String strF2 = f0.f(gVar, "payment_invalid_card_balance");
                qm.j jVar4 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(jVar4, "analyticsHelper");
                g0.z(mapV4, "RC", strF2, "GiftRewardCard", "603", jVar4);
                Context context4 = gVar.getContext();
                if (context4 != null) {
                    strD = f0.d(context4, "payment_invalid_card_balance");
                }
            } else if (entryL.getValue().a() != null && t30.k.b(entryL.getValue().a())) {
                Map<String, String> mapV5 = gVar.v2();
                String strF3 = f0.f(gVar, "payment_zero_dollar_error");
                qm.j jVar5 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(jVar5, "analyticsHelper");
                g0.z(mapV5, "RC", strF3, "GiftRewardCard", "601", jVar5);
                Context context5 = gVar.getContext();
                if (context5 != null) {
                    strD = f0.d(context5, "payment_zero_dollar_error");
                }
            } else if (Intrinsics.areEqual(th.getMessage(), "system-failure")) {
                Map<String, String> mapV6 = gVar.v2();
                String strF4 = f0.f(gVar, "payment_balance_lookup_error");
                v30.f fVar3 = gVar.rewardsCardEntryViewModel;
                if (fVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    fVar3 = null;
                }
                String errorCodeFromBackend2 = fVar3.getErrorCodeFromBackend();
                qm.j jVar6 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(jVar6, "analyticsHelper");
                g0.z(mapV6, "RC", strF4, "GiftRewardCard", errorCodeFromBackend2, jVar6);
                Context context6 = gVar.getContext();
                if (context6 != null) {
                    strD = f0.d(context6, "payment_balance_lookup_error");
                }
            } else {
                Map<String, String> mapV7 = gVar.v2();
                String strF5 = f0.f(gVar, "payment_balance_lookup_error");
                v30.f fVar4 = gVar.rewardsCardEntryViewModel;
                if (fVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    fVar4 = null;
                }
                String errorCodeFromBackend3 = fVar4.getErrorCodeFromBackend();
                qm.j jVar7 = ((com.disney.wdpro.commons.f) gVar).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(jVar7, "analyticsHelper");
                g0.z(mapV7, "RC", strF5, "GiftRewardCard", errorCodeFromBackend3, jVar7);
                Context context7 = gVar.getContext();
                if (context7 != null) {
                    strD = f0.d(context7, "payment_balance_lookup_error");
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) gVar).crashHelper.recordCustomEvent("Failed to get RC Balance", "Balance Inquiry failure", linkedHashMap);
            jVar.svCardNumberField.N(true, strD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F3(DisplayCard rewardsCard) {
        String str;
        TextView textView;
        TextView textView2;
        TextView textView3;
        t30.e eVar = t30.e.INSTANCE;
        if (eVar.S(rewardsCard)) {
            str = "payment_rewards_value_applied_overage_error";
        } else {
            str = eVar.Q(rewardsCard) ? "payment_rewards_value_applied_balance_error" : "payment_rewards_value_applied_invalid_error";
        }
        v30.f fVar = this.rewardsCardEntryViewModel;
        v30.c cVar = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        DisplayCard displayCard = (DisplayCard) fVar.H().getValue();
        double balance = displayCard != null ? displayCard.getBalance() : 0.0d;
        v30.c cVar2 = this.paymentViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
        } else {
            cVar = cVar2;
        }
        Double d = (Double) cVar.h1().getValue();
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        if (dDoubleValue <= balance) {
            balance = dDoubleValue;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strE = f0.e(contextRequireContext, str, Double.valueOf(balance));
        np.j jVar = this.currentView;
        if (jVar != null && (textView3 = jVar.appliedBalanceStatusLabel) != null) {
            textView3.setText(i3(strE));
        }
        np.j jVar2 = this.currentView;
        if (jVar2 != null && (textView2 = jVar2.appliedBalanceStatusLabel) != null) {
            textView2.setTextColor(androidx.core.content.a.getColor(requireContext(), pm.b.payment_error));
        }
        np.j jVar3 = this.currentView;
        if (jVar3 == null || (textView = jVar3.appliedBalanceStatusLabel) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    private final void G3() {
        TextView textView;
        TextView textView2;
        np.j jVar = this.currentView;
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(0);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView2.setText(f0.j(contextRequireContext, "payment_remove_credit_card_button", new Object[0]), TextView.BufferType.SPANNABLE);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: p30.q4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.g.H3(this.a, view);
                }
            });
        }
        np.j jVar2 = this.currentView;
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        Context context = textView.getContext();
        textView.setText(context != null ? f0.d(context, "payment_remove_credit_card_label_sv") : null);
        textView.setTextColor(textView.getResources().getColor(pm.b.payment_dark_label));
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(g gVar, View view) {
        v30.c cVar = gVar.paymentViewModel;
        v30.f fVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        cVar.j1();
        v30.f fVar2 = gVar.rewardsCardEntryViewModel;
        if (fVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
        } else {
            fVar = fVar2;
        }
        fVar.o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h3() {
        v30.c cVar = this.paymentViewModel;
        v30.f fVar = null;
        v30.c cVar2 = null;
        v30.f fVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        List<DisplayCard> listT0 = cVar.t0();
        g30.b bVar = g30.b.SV;
        if (t30.j.f(listT0, bVar) == 0) {
            z2();
            return;
        }
        v30.c cVar3 = this.paymentViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar3 = null;
        }
        if (!t30.k.b((Double) cVar3.h1().getValue())) {
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar2 = cVar4;
            }
            J2((Double) cVar2.h1().getValue());
            return;
        }
        v30.c cVar5 = this.paymentViewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar5 = null;
        }
        Collection collection = (Collection) cVar5.h0().getValue();
        if (collection == null || collection.isEmpty() || t30.e.INSTANCE.x().p()) {
            I2(bVar);
            v30.f fVar3 = this.rewardsCardEntryViewModel;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            } else {
                fVar = fVar3;
            }
            fVar.o0();
            return;
        }
        G3();
        v30.f fVar4 = this.rewardsCardEntryViewModel;
        if (fVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
        } else {
            fVar2 = fVar4;
        }
        fVar2.G();
    }

    private final SpannableString i3(String message) {
        int iIndexOf$default = StringsKt.indexOf$default(message, "\n", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = 0;
        }
        SpannableString spannableString = new SpannableString(message);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, message.length(), 18);
        return spannableString;
    }

    private final void inject() {
        this.rewardsCardEntryViewModel = (v30.f) v1.c(this, getViewModelFactory()).a(v30.f.class);
        y2();
        v30.f fVar = null;
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
        DisplayCard displayCard = this.cardToEdit;
        if (displayCard != null) {
            this.originalAmountOnCard = displayCard.getAppliedAmount();
            v30.f fVar2 = this.rewardsCardEntryViewModel;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            } else {
                fVar = fVar2;
            }
            fVar.f0(displayCard, getDisplaySecCode());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j3() {
        TextView textView;
        np.j jVar = this.currentView;
        if (jVar == null || (textView = jVar.appliedBalanceStatusLabel) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    private final boolean k3(String token) {
        List mutableList;
        List mutableList2;
        v30.c cVar = this.paymentViewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        List list = (List) cVar.i0().getValue();
        if (list == null || (mutableList2 = CollectionsKt.toMutableList(list)) == null || !t30.d.t(mutableList2, token)) {
            v30.c cVar3 = this.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar2 = cVar3;
            }
            List list2 = (List) cVar2.I0().getValue();
            if (list2 == null || (mutableList = CollectionsKt.toMutableList(list2)) == null || !t30.d.t(mutableList, token)) {
                return false;
            }
        }
        return true;
    }

    private final boolean l3() {
        return this.cardToEdit != null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    private final void m3(DisplayCard rewardsCard) {
        v30.c cVar;
        v30.c cVar2;
        v30.c cVar3;
        a aVar;
        a aVar2 = null;
        if (l3()) {
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            if (!cVar4.P0(rewardsCard)) {
                cVar = this.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                if (t30.k.b((Double) cVar.h1().getValue())) {
                    cVar2 = this.paymentViewModel;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar2 = null;
                    }
                    if (!cVar2.J0()) {
                    }
                    cVar3 = this.paymentViewModel;
                    if (cVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar3 = null;
                    }
                    cVar3.N(rewardsCard);
                    aVar = this.rewardsCardEventListener;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    } else {
                        aVar2 = aVar;
                    }
                    aVar2.h1();
                    return;
                }
            }
        } else {
            cVar = this.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            if (t30.k.b((Double) cVar.h1().getValue())) {
                cVar2 = this.paymentViewModel;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar2 = null;
                }
                if (!cVar2.J0() || !t30.e.INSTANCE.x().p()) {
                    cVar3 = this.paymentViewModel;
                    if (cVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar3 = null;
                    }
                    cVar3.N(rewardsCard);
                    aVar = this.rewardsCardEventListener;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    } else {
                        aVar2 = aVar;
                    }
                    aVar2.h1();
                    return;
                }
                v30.c cVar5 = this.paymentViewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar5 = null;
                }
                if (cVar5.w1()) {
                    a aVar3 = this.rewardsCardEventListener;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    } else {
                        aVar2 = aVar3;
                    }
                    aVar2.l0(rewardsCard, f0.f(this, "payment_add_backup_payment"), f0.f(this, "payment_select_one_of_your_saved_payment_methods"));
                    return;
                }
                a aVar4 = this.rewardsCardEventListener;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                } else {
                    aVar2 = aVar4;
                }
                aVar2.I(rewardsCard, f0.f(this, "payment_enter_backup_payment"));
                return;
            }
        }
        rewardsCard.A(true);
        rewardsCard.z(true);
        v30.c cVar6 = this.paymentViewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar6 = null;
        }
        cVar6.N(rewardsCard);
        a aVar5 = this.rewardsCardEventListener;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
        } else {
            aVar2 = aVar5;
        }
        aVar2.navigateBack();
    }

    private final void n3() {
        final np.j jVar = this.currentView;
        if (jVar != null) {
            v30.f fVar = this.rewardsCardEntryViewModel;
            a aVar = null;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar = null;
            }
            String strT = fVar.T();
            if (strT != null) {
                jVar.svSecurityCodeField.setText(strT);
            }
            jVar.svCardNumberField.i(new View.OnFocusChangeListener() { // from class: p30.n4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.g.o3(jVar, this, view, z);
                }
            });
            jVar.svSecurityCodeField.i(new View.OnFocusChangeListener() { // from class: p30.o4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.g.p3(jVar, this, view, z);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            w.a(editText, new Function1() { // from class: p30.p4
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.g.q3(this.a, (String) obj);
                }
            });
            v30.f fVar2 = this.rewardsCardEntryViewModel;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar2 = null;
            }
            if (fVar2.getIsEditMode()) {
                a aVar2 = this.rewardsCardEventListener;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                } else {
                    aVar = aVar2;
                }
                aVar.a(n30.c.editredemptioncard, MapsKt.emptyMap());
                return;
            }
            a aVar3 = this.rewardsCardEventListener;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            } else {
                aVar = aVar3;
            }
            aVar.a(n30.c.checkoutpaymentaddredemptioncard, MapsKt.emptyMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(np.j jVar, g gVar, View view, boolean z) {
        v30.f fVar;
        TextView textView;
        CharSequence text;
        Editable text2 = jVar.svCardNumberField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String strReplace = new Regex("\\s").replace(text2, "");
        if (z) {
            v80.s.i(jVar.svCardNumberField.getEditText());
            jVar.svCardNumberField.p();
            jVar.svSecurityCodeField.p();
            return;
        }
        if (!t30.e.INSTANCE.I0(strReplace)) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Context context = gVar.getContext();
            shopDisneyContentAwareTextField.setHelperText(context != null ? f0.d(context, "payment_card_num_error") : null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        n30.c cVar = n30.c.SaveAddedDRCCard;
        a aVar = gVar.rewardsCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            aVar = null;
        }
        np.j jVar2 = gVar.get_binding();
        g0.e(linkedHashMap, cVar, aVar, (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null || (text = textView.getText()) == null) ? null : text.toString());
        v30.f fVar2 = gVar.rewardsCardEntryViewModel;
        if (fVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        } else {
            fVar = fVar2;
        }
        g30.a aVar2 = g30.a.REWARDS_CARD;
        Boolean displaySecCode = gVar.getDisplaySecCode();
        v30.f.u0(fVar, strReplace, aVar2, displaySecCode != null && displaySecCode.booleanValue(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(np.j jVar, g gVar, View view, boolean z) {
        if (z) {
            v80.s.i(jVar.svSecurityCodeField.getEditText());
            jVar.svSecurityCodeField.p();
            return;
        }
        v30.f fVar = gVar.rewardsCardEntryViewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        fVar.q0(jVar.svSecurityCodeField.getEditText().getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q3(g gVar, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        v30.f fVar = gVar.rewardsCardEntryViewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        fVar.p0(str);
        return Unit.INSTANCE;
    }

    private final void r3() {
        a aVar = this.rewardsCardEventListener;
        a aVar2 = null;
        v30.c cVar = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            aVar = null;
        }
        aVar.a(n30.c.RemoveRedemptionCard, MapsKt.emptyMap());
        if (this.flow == i.a.EDIT_FROM_WALLET) {
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar = cVar2;
            }
            cVar.e1();
            return;
        }
        v30.c cVar3 = this.paymentViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar3 = null;
        }
        v30.f fVar = this.rewardsCardEntryViewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        String strV = fVar.V();
        if (strV == null) {
            strV = "";
        }
        cVar3.k1(strV);
        a aVar3 = this.rewardsCardEventListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.navigateBack();
    }

    private final void s3() {
        v30.f fVar = this.rewardsCardEntryViewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        fVar.e0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void t3() throws NoWhenBranchMatchedException {
        final np.j jVar = this.currentView;
        if (jVar != null) {
            List<com.disney.wdpro.support.input.validation.e> validators = jVar.svCardNumberField.getValidators();
            v30.f fVar = this.rewardsCardEntryViewModel;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar = null;
            }
            validators.add(fVar.getRewardsCardValidator());
            List<com.disney.wdpro.support.input.validation.e> validators2 = jVar.svSecurityCodeField.getValidators();
            v30.f fVar2 = this.rewardsCardEntryViewModel;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar2 = null;
            }
            validators2.add(fVar2.getSecurityCodeValidator());
            int i = b.$EnumSwitchMapping$0[this.flow.ordinal()];
            if (i == 1) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(f0.f(this, "payment_remove_redemption_card"));
                a aVar = this.rewardsCardEventListener;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    aVar = null;
                }
                aVar.b(f0.f(this, "payment_edit_rewards_redemption_card"));
            } else if (i == 2) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(f0.f(this, "payment_remove_card_from_wallet_label"));
                a aVar2 = this.rewardsCardEventListener;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    aVar2 = null;
                }
                aVar2.b(f0.f(this, "payment_edit_rewards_redemption_card"));
            } else if (i == 3) {
                jVar.removeCardButton.setVisibility(8);
                a aVar3 = this.rewardsCardEventListener;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    aVar3 = null;
                }
                aVar3.b(f0.f(this, "payment_add_rewards_redemption_card"));
                v30.c cVar = this.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                if (cVar.b1()) {
                    v30.c cVar2 = this.paymentViewModel;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar2 = null;
                    }
                    if (cVar2.S0()) {
                        jVar.storedValueCardSaveToProfile.setText(f0.f(this, "payment_replace_existing_drrc"));
                    }
                    TextView textView = jVar.creditSaveCardToProfileHint;
                    t30.e eVar = t30.e.INSTANCE;
                    String strC = eVar.C();
                    if (strC == null) {
                        strC = f0.f(this, "payment_save_card_info");
                    }
                    textView.setText(strC);
                    textView.setVisibility(0);
                    TextView textView2 = jVar.creditSaveCardToProfileDisclaimer;
                    String strA = eVar.A();
                    if (strA == null) {
                        strA = "";
                    }
                    textView2.setText(strA);
                    textView2.setVisibility(0);
                    jVar.storedValueCardSaveToProfile.setVisibility(0);
                }
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                jVar.removeCardButton.setVisibility(8);
                a aVar4 = this.rewardsCardEventListener;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    aVar4 = null;
                }
                aVar4.b(f0.f(this, "payment_add_rewards_redemption_card"));
            }
            jVar.removeCardButton.setOnClickListener(new View.OnClickListener() { // from class: p30.l4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.g.x3(this.a, view);
                }
            });
            v30.f fVar3 = this.rewardsCardEntryViewModel;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar3 = null;
            }
            fVar3.S().observe(getViewLifecycleOwner(), new s0() { // from class: p30.s4
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.g.y3(jVar, (Boolean) obj);
                }
            });
            v30.f fVar4 = this.rewardsCardEntryViewModel;
            if (fVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar4 = null;
            }
            fVar4.J().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.t4
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.g.z3(jVar, this, (DisplayCard) obj);
                }
            }));
            v30.c cVar3 = this.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            cVar3.m0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.u4
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.g.A3(this.a, (Unit) obj);
                }
            }));
            v30.f fVar5 = this.rewardsCardEntryViewModel;
            if (fVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar5 = null;
            }
            fVar5.b0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.v4
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.g.B3(this.a, (Boolean) obj);
                }
            });
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            cVar4.h1().observe(getViewLifecycleOwner(), new s0() { // from class: p30.w4
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.g.C3(this.a, (Double) obj);
                }
            });
            v30.f fVar6 = this.rewardsCardEntryViewModel;
            if (fVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar6 = null;
            }
            fVar6.W().observe(getViewLifecycleOwner(), new s0() { // from class: p30.x4
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.g.D3(this.a, jVar, (Throwable) obj);
                }
            });
            v30.f fVar7 = this.rewardsCardEntryViewModel;
            if (fVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar7 = null;
            }
            fVar7.I().observe(getViewLifecycleOwner(), new s0() { // from class: p30.y4
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.g.E3(this.a, jVar, (Throwable) obj);
                }
            });
            v30.f fVar8 = this.rewardsCardEntryViewModel;
            if (fVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar8 = null;
            }
            fVar8.K().observe(getViewLifecycleOwner(), new s0() { // from class: p30.z4
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.g.u3(jVar, (String) obj);
                }
            });
            v30.f fVar9 = this.rewardsCardEntryViewModel;
            if (fVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                fVar9 = null;
            }
            fVar9.H().observe(getViewLifecycleOwner(), new s0() { // from class: p30.m4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException, IOException {
                    com.disney.wdpro.paymentsui.fragments.g.v3(this.a, jVar, (DisplayCard) obj);
                }
            });
            jVar.svSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: p30.r4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.g.w3(this.a, view);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            editText.setTypeface(Typeface.DEFAULT);
            editText.setTransformationMethod(new PasswordTransformationMethod());
            editText.setInputType(2);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
            t30.e eVar2 = t30.e.INSTANCE;
            if (eVar2.x().u() && eVar2.x().r() == 0) {
                jVar.storedValueCardSaveToProfileLayout.setVisibility(8);
                return;
            }
            LinearLayout linearLayout = jVar.storedValueCardSaveToProfileLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "storedValueCardSaveToProfileLayout");
            t30.u.e(linearLayout, true, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u3(np.j jVar, String str) {
        jVar.svCardNumberField.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void v3(g gVar, np.j jVar, DisplayCard displayCard) throws NoWhenBranchMatchedException, IOException {
        v30.f fVar = gVar.rewardsCardEntryViewModel;
        v30.c cVar = null;
        v30.f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        if (!fVar.getIsEditMode()) {
            String strO = displayCard.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
            if (gVar.k3(strO)) {
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
                Context context = gVar.getContext();
                shopDisneyContentAwareTextField.setErrorMessage(context != null ? f0.d(context, "payment_duplicate_error") : null);
                v30.f fVar3 = gVar.rewardsCardEntryViewModel;
                if (fVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    fVar3 = null;
                }
                fVar3.g0(true);
                jVar.svCardNumberField.M(true);
                v30.f fVar4 = gVar.rewardsCardEntryViewModel;
                if (fVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                } else {
                    fVar2 = fVar4;
                }
                fVar2.G();
                return;
            }
        }
        v30.f fVar5 = gVar.rewardsCardEntryViewModel;
        if (fVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar5 = null;
        }
        fVar5.g0(false);
        jVar.svCardNumberField.setHelperText(null);
        if (t30.k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
            v30.c cVar2 = gVar.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            Double d = (Double) cVar2.h1().getValue();
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                if (dDoubleValue >= displayCard.getBalance()) {
                    dDoubleValue = displayCard.getBalance();
                }
                displayCard.t(dDoubleValue);
            }
        }
        List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
        v30.f fVar6 = gVar.rewardsCardEntryViewModel;
        if (fVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar6 = null;
        }
        String strM = fVar6.M();
        c cVar3 = gVar.new c();
        v30.c cVar4 = gVar.paymentViewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
        } else {
            cVar = cVar4;
        }
        gVar.A2(listListOfNotNull, strM, cVar3, !v30.e.c(cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(g gVar, View view) {
        a aVar = gVar.rewardsCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            aVar = null;
        }
        aVar.a(n30.c.SaveAddedCard, MapsKt.emptyMap());
        gVar.s3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x3(g gVar, View view) {
        gVar.r3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y3(np.j jVar, Boolean bool) {
        Button button = jVar.svSavePaymentCard;
        Intrinsics.checkNotNull(bool);
        button.setEnabled(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z3(np.j jVar, g gVar, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        if (jVar.storedValueCardSaveToProfile.isChecked()) {
            com.disney.wdpro.payments.models.c details = displayCard.getDetails();
            details.g0(false);
            details.j(true);
            details.i(displayCard.getIssuer());
            details.J(displayCard.getDisplayNumber());
            details.b0(t30.e.INSTANCE.q());
        }
        gVar.m3(displayCard);
        return Unit.INSTANCE;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onActivityCreated(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof a)) {
                throw new RuntimeException("Parent fragment must implement " + a.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof a)) {
                throw new RuntimeException(getContext() + " must implement " + a.class.getSimpleName());
            }
            a aVarRequireActivity = requireActivity();
            if (aVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener");
            }
            parentFragment = aVarRequireActivity;
        }
        this.rewardsCardEventListener = parentFragment;
        v30.f fVar = this.rewardsCardEntryViewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            fVar = null;
        }
        fVar.i0(this.iconUrl);
        t3();
        n3();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.i
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        np.j jVar = get_binding();
        this.currentView = jVar;
        if (jVar != null) {
            return jVar.b();
        }
        return null;
    }

    public /* synthetic */ g(Boolean bool, String str, DisplayCard displayCard, i.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i & 4) != 0 ? null : displayCard, (i & 8) != 0 ? i.a.ADD_NEW_CARD_TO_ORDER : aVar);
    }
}
