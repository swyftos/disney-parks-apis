package com.disney.wdpro.opp.dine.mvvm.product.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.activity.OppDineAnim;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.databinding.OppDineProductFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.DinePlanBalanceNavigationListener;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.OptionalModifiersDA;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductCustomizationsHeaderDA;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductDetailsAdapter;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductDisplayDA;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductInlineDisclaimerDA;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductQuantityDA;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.RequiredModifiersDA;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.SingleRequiredModifiersDA;
import com.disney.wdpro.opp.dine.mvvm.product.di.MobileOrderProductSubComponent;
import com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.AddUpdateOrderButtonKt;
import com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.AddUpdateOrderButtonModel;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModelsWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductDetailsRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductInlineDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.OppBannerView;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppErrorBannerData;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Ê\u00012\u00020\u00012\u00020\u0002:\u0004Ë\u0001Ê\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020+H\u0002¢\u0006\u0004\b0\u0010.J\u001f\u00103\u001a\u00020\n2\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020+H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\u0004J#\u0010=\u001a\u00020\n2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010+2\u0006\u0010<\u001a\u000205H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u0002052\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ!\u0010N\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020LH\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010U\u001a\u00020\n2\u0006\u0010S\u001a\u00020L2\u0006\u0010T\u001a\u00020LH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Z\u001a\u00020Y2\u0006\u0010W\u001a\u00020L2\u0006\u0010X\u001a\u00020LH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010\u0004J\u001f\u0010`\u001a\u00020\n2\u0006\u0010]\u001a\u00020+2\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\n2\u0006\u0010b\u001a\u00020+H\u0002¢\u0006\u0004\bc\u0010.J\u000f\u0010d\u001a\u00020\nH\u0002¢\u0006\u0004\bd\u0010\u0004J\u000f\u0010e\u001a\u00020\nH\u0002¢\u0006\u0004\be\u0010\u0004J\u0019\u0010h\u001a\u00020\n2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u000205H\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\nH\u0002¢\u0006\u0004\bl\u0010\u0004J\u0017\u0010n\u001a\u00020\n2\u0006\u0010m\u001a\u00020+H\u0002¢\u0006\u0004\bn\u0010.J\u0017\u0010q\u001a\u00020\n2\u0006\u0010p\u001a\u00020oH\u0016¢\u0006\u0004\bq\u0010rJ\u0019\u0010s\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bs\u0010\fJ+\u0010y\u001a\u00020x2\u0006\u0010u\u001a\u00020t2\b\u0010w\u001a\u0004\u0018\u00010v2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\by\u0010zJ!\u0010|\u001a\u00020\n2\u0006\u0010{\u001a\u00020x2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b|\u0010}J\u0017\u0010\u007f\u001a\u00020\n2\u0006\u0010~\u001a\u00020\bH\u0016¢\u0006\u0004\b\u007f\u0010\fJ\u0011\u0010\u0080\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0004R\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0092\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R1\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R1\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u0097\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b \u0001\u0010\u009a\u0001\u001a\u0006\b¡\u0001\u0010\u009c\u0001\"\u0006\b¢\u0001\u0010\u009e\u0001R\u001f\u0010¦\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0005\b¥\u0001\u0010\u0007R\u001a\u0010¨\u0001\u001a\u00030§\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0018\u0010±\u0001\u001a\u00030®\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010µ\u0001\u001a\u00030²\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010½\u0001\u001a\u00030º\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Å\u0001\u001a\u00030Â\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u0018\u0010É\u0001\u001a\u00030Æ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001¨\u0006Ì\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBuyFlowFragment;", "Lcom/disney/wdpro/opp/dine/ui/widget/OppBannerView$OnLinkClickListener;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel;", "getViewModelProduct", "()Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel;", "Landroid/os/Bundle;", "savedInstanceState", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setupArgs", "(Landroid/os/Bundle;)V", "setupUI", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState;", "state", "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState$InitUI;", "initUI", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsState$InitUI;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifySingleRequiredModifierSelected;", "notifySingleRequiredModifierSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifySingleRequiredModifierSelected;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyUpsellModifierSelected;", "notifyUpsellModifierSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyUpsellModifierSelected;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyOptionalModifierSelected;", "notifyOptionalModifierSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyOptionalModifierSelected;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyRequiredModifierSelected;", "notifyRequiredModifierSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBaseProductViewModel$MobileOrderProductDetailsEvent$NotifyRequiredModifierSelected;)V", "setupRecyclerViewAccessibility", "Landroidx/recyclerview/widget/RecyclerView$g0;", "viewHolder", "sendAccessibilityFocusedEvent", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "sendRequiredModifierAccessibilityFocusedEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateButtonAccessibility", "onUpdateProductFinished", "(Ljava/lang/String;)V", "header", "setScreenHeader", "message", "title", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isUpsell", "addCartHeaderButton", "(Z)V", "navigateOneStepBack", "navigateToCart", "buttonText", "enabled", "setUpdateButton", "(Ljava/lang/String;Z)V", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "optionalModifiersWrapper", "updateCustomizationsSection", "(Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;)V", "isExpanded", "openCloseCustomizationsSection", "(ZLcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "newRecyclerModel", "updateComboMealSection", "(Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "productDetailsRecyclerModelWrapper", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "priceSum", "displayProduct", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;I)V", "position", "notifyChangesToPosition", "(I)V", "start", "end", "notifyChangesToRangeOfPositions", "(II)V", "offset", "max", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getScrollPercentage", "(II)F", "performAddItemAnimationEndTask", "productName", "Ljava/lang/Runnable;", "animationEndRunnable", "performAddToCartAnimation", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "loaderText", "disableScreenNavigationActions", "notifyUpsellSelected", "updateUpsellSelection", "Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "error", "displayErrorBanner", "(Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;)V", "isAccessibilityEnabled", "()Z", "navigateToDinePlanBalanceScreen", "alcoholWarningMessage", "displayAlcoholWarning", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onLinkClick", "Landroidx/compose/ui/platform/ComposeView;", "composeButtonPlus", "Landroidx/compose/ui/platform/ComposeView;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mainViewLoaderContainer", "Landroid/view/View;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDetailsAdapter;", "productDetailsAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDetailsAdapter;", "buttonPlusIsEnabled", "Z", "Lcom/disney/wdpro/opp/dine/mvvm/product/di/MobileOrderProductSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/product/di/MobileOrderProductSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductViewModel;", "viewModelFactoryProduct", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactoryProduct", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactoryProduct", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderBeverageProductViewModel;", "viewModelFactoryBeverage", "getViewModelFactoryBeverage", "setViewModelFactoryBeverage", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "viewModel", "Lcom/disney/wdpro/opp/dine/databinding/OppDineProductFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineProductFragmentBinding;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "getCustomizationsHeaderListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "customizationsHeaderListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", "getRequiredModifiersListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", "requiredModifiersListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;", "getSingleRequiredModifiersListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;", "singleRequiredModifiersListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "getOptionalModifiersListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "optionalModifiersListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "getUpsellModifierListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "upsellModifierListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;", "getQuantityActionListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;", "quantityActionListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", "getInlineDisclaimerActionListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", "inlineDisclaimerActionListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;", "getProductDisplayActionListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;", "productDisplayActionListener", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderProductFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderProductFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,870:1\n1#2:871\n34#3,3:872\n37#3:876\n34#3,3:877\n37#3:881\n65#3,2:882\n50#3:884\n67#3:885\n65#3,2:886\n50#3:888\n67#3:889\n34#4:875\n34#4:880\n1282#5,6:890\n*S KotlinDebug\n*F\n+ 1 MobileOrderProductFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment\n*L\n154#1:872,3\n154#1:876\n158#1:877,3\n158#1:881\n189#1:882,2\n189#1:884\n189#1:885\n190#1:886,2\n190#1:888\n190#1:889\n154#1:875\n158#1:880\n641#1:890,6\n*E\n"})
public final class MobileOrderProductFragment extends MobileOrderBuyFlowFragment implements OppBannerView.OnLinkClickListener {
    private static final float ALPHA_OPAQUE = 1.0f;

    @NotNull
    private static final String ARG_CART_ENTRY = "product.cart.id.arg";

    @NotNull
    private static final String ARG_PRODUCT = "product.arg";

    @NotNull
    private static final String ARG_UUIDS_CART = "product.uuids.id.arg";

    @NotNull
    private static final String BANNER_TAG = "MobileOrderProductFragmentErrorBannerTag";
    private static final int INLINE_UPSELL_POSITION = 1;
    private OppDineProductFragmentBinding binding;
    private boolean buttonPlusIsEnabled;

    @Nullable
    private MobileOrderProductSubComponent component;

    @Nullable
    private ComposeView composeButtonPlus;

    @Nullable
    private LinearLayoutManager linearLayoutManager;

    @Nullable
    private Listener listener;

    @Nullable
    private View mainViewLoaderContainer;

    @Nullable
    private ProductDetailsAdapter productDetailsAdapter;

    @Nullable
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.k
        public final Object invoke() {
            return this.a.getViewModelProduct();
        }
    });

    @Inject
    public com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel> viewModelFactoryBeverage;

    @Inject
    public com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel> viewModelFactoryProduct;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J$\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0016H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "BANNER_TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ARG_PRODUCT", "ARG_CART_ENTRY", "ARG_UUIDS_CART", "ALPHA_OPAQUE", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "INLINE_UPSELL_POSITION", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "menuProductWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "createNavigationEntryForEditProduct", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "createNavigationEntryToModifyProduct", "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@Nullable MenuProductWrapper menuProductWrapper) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(MobileOrderProductFragment.ARG_PRODUCT, menuProductWrapper);
            MobileOrderProductFragment mobileOrderProductFragment = new MobileOrderProductFragment();
            mobileOrderProductFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderProductFragment).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createNavigationEntryForEditProduct(@Nullable CartEntry cartEntry) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(MobileOrderProductFragment.ARG_CART_ENTRY, cartEntry);
            MobileOrderProductFragment mobileOrderProductFragment = new MobileOrderProductFragment();
            mobileOrderProductFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderProductFragment).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createNavigationEntryToModifyProduct(@Nullable CartEntry cartEntry, @Nullable List<String> uuids) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(MobileOrderProductFragment.ARG_CART_ENTRY, cartEntry);
            bundle.putSerializable(MobileOrderProductFragment.ARG_UUIDS_CART, (Serializable) uuids);
            MobileOrderProductFragment mobileOrderProductFragment = new MobileOrderProductFragment();
            mobileOrderProductFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderProductFragment).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/DinePlanBalanceNavigationListener;", "mobileOrderProductSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/product/di/MobileOrderProductSubComponent;", "getMobileOrderProductSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/product/di/MobileOrderProductSubComponent;", "navigateOneStepBack", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigateToAlcoholWarningScreen", "alcoholWarningMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener extends DinePlanBalanceNavigationListener {
        @NotNull
        MobileOrderProductSubComponent getMobileOrderProductSubComponent();

        void navigateOneStepBack();

        void navigateToAlcoholWarningScreen(@Nullable String alcoholWarningMessage);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$setupRecyclerViewAccessibility$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/opp/dine/mvvm/product/presentation/MobileOrderProductFragment$setupRecyclerViewAccessibility$2", "Landroidx/recyclerview/widget/g;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oldItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onChangeFinished", "(Landroidx/recyclerview/widget/RecyclerView$g0;Z)V", "onRemoveFinished", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass2 extends androidx.recyclerview.widget.g {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onRemoveFinished$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, int i) {
            RecyclerView recyclerView = mobileOrderProductFragment.recyclerView;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(i);
            }
        }

        public void onChangeFinished(RecyclerView.g0 item, boolean oldItem) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(item, "item");
            super/*androidx.recyclerview.widget.y*/.onChangeFinished(item, oldItem);
            boolean z = item instanceof OptionalModifiersDA.ViewHolder;
            if (z && ((OptionalModifiersDA.ViewHolder) item).getIsSelected()) {
                LinearLayoutManager linearLayoutManager = MobileOrderProductFragment.this.linearLayoutManager;
                if (item.getAdapterPosition() > (linearLayoutManager != null ? linearLayoutManager.findLastCompletelyVisibleItemPosition() : -1)) {
                    int[] iArr = new int[2];
                    item.itemView.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    RecyclerView recyclerView2 = MobileOrderProductFragment.this.recyclerView;
                    if (recyclerView2 != null) {
                        recyclerView2.getLocationInWindow(iArr2);
                    }
                    int height = (iArr[1] + item.itemView.getHeight()) - iArr2[1];
                    RecyclerView recyclerView3 = MobileOrderProductFragment.this.recyclerView;
                    int height2 = height - (recyclerView3 != null ? recyclerView3.getHeight() : 0);
                    if (height2 > 0 && (recyclerView = MobileOrderProductFragment.this.recyclerView) != null) {
                        recyclerView.smoothScrollBy(0, height2);
                    }
                }
            }
            if (MobileOrderProductFragment.this.isAccessibilityEnabled()) {
                if (item instanceof ProductCustomizationsHeaderDA.ViewHolder) {
                    MobileOrderProductFragment.this.sendAccessibilityFocusedEvent(item);
                    return;
                }
                if (z) {
                    if (((OptionalModifiersDA.ViewHolder) item).getIsSelected()) {
                        MobileOrderProductFragment.this.sendAccessibilityFocusedEvent(item);
                    }
                } else if (item instanceof ProductModifierViewHolder) {
                    MobileOrderProductFragment.this.sendRequiredModifierAccessibilityFocusedEvent(item);
                }
            }
        }

        public void onRemoveFinished(RecyclerView.g0 item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super/*androidx.recyclerview.widget.y*/.onRemoveFinished(item);
            if (MobileOrderProductFragment.this.isAccessibilityEnabled() && (item instanceof ProductCustomizationsHeaderDA.ViewHolder)) {
                final int adapterPosition = item.getAdapterPosition();
                RecyclerView recyclerView = MobileOrderProductFragment.this.recyclerView;
                if (recyclerView != null) {
                    final MobileOrderProductFragment mobileOrderProductFragment = MobileOrderProductFragment.this;
                    recyclerView.post(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            MobileOrderProductFragment.AnonymousClass2.onRemoveFinished$lambda$0(mobileOrderProductFragment, adapterPosition);
                        }
                    });
                }
                AccessibilityUtil.sendAccessibilityFocusedEventDelayed(item.itemView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_customizationsHeaderListener_$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel) {
        Intrinsics.checkNotNullParameter(productCustomizationsHeaderRecyclerModel, "recyclerModel");
        mobileOrderProductFragment.getViewModel().onCustomizationsHeaderClicked(productCustomizationsHeaderRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_quantityActionListener_$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, int i) {
        mobileOrderProductFragment.getViewModel().onQuantityChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_singleRequiredModifiersListener_$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, int i, ProductModifierRecyclerModel productModifierRecyclerModel, ProductModifierItemRecyclerModel productModifierItemRecyclerModel) {
        mobileOrderProductFragment.getViewModel().onSingleRequiredModifierSelected(i, productModifierRecyclerModel, productModifierItemRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_upsellModifierListener_$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, int i, ProductModifierRecyclerModel productModifierRecyclerModel, ProductModifierItemRecyclerModel productModifierItemRecyclerModel) {
        mobileOrderProductFragment.getViewModel().onUpsellModifierSelected(productModifierRecyclerModel, productModifierItemRecyclerModel);
    }

    private final void addCartHeaderButton(final boolean isUpsell) {
        getBuyFlowActions().addCartHeaderButton(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobileOrderProductFragment.addCartHeaderButton$lambda$0(this.a, isUpsell, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addCartHeaderButton$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, boolean z, View view) {
        mobileOrderProductFragment.getViewModel().onCartButtonClicked(z);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntry(@Nullable MenuProductWrapper menuProductWrapper) {
        return INSTANCE.createNavigationEntry(menuProductWrapper);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntryForEditProduct(@Nullable CartEntry cartEntry) {
        return INSTANCE.createNavigationEntryForEditProduct(cartEntry);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntryToModifyProduct(@Nullable CartEntry cartEntry, @Nullable List<String> list) {
        return INSTANCE.createNavigationEntryToModifyProduct(cartEntry, list);
    }

    private final void disableScreenNavigationActions(String loaderText) {
        View view = this.mainViewLoaderContainer;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.product_loading_text) : null;
        if (textView != null) {
            textView.setText(loaderText);
        }
        View view2 = this.mainViewLoaderContainer;
        if (view2 != null) {
            ViewExtKt.j(view2);
        }
        super.disableScreenNavigationActions();
        getBuyFlowActions().disableCartHeaderButton();
    }

    private final void displayAlcoholWarning(String alcoholWarningMessage) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateToAlcoholWarningScreen(alcoholWarningMessage);
        }
    }

    private final void displayErrorBanner(VNErrorWrapper error) {
        String message;
        OppErrorBannerData errorTitleAndMessageForCartOperation = OppDineUtils.getErrorTitleAndMessageForCartOperation(error, getResources(), getBuyFlowActions().getSession().getFacility().getFacilityMenu());
        Intrinsics.checkNotNullExpressionValue(errorTitleAndMessageForCartOperation, "getErrorTitleAndMessageForCartOperation(...)");
        String title = errorTitleAndMessageForCartOperation.getTitle();
        if ((title == null || title.length() == 0) && ((message = errorTitleAndMessageForCartOperation.getMessage()) == null || message.length() == 0)) {
            return;
        }
        String message2 = errorTitleAndMessageForCartOperation.getMessage();
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (message2 == null) {
            message2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String title2 = errorTitleAndMessageForCartOperation.getTitle();
        if (title2 != null) {
            str = title2;
        }
        showErrorBanner(message2, str);
        getViewModel().recordAddItemFailureEvent(errorTitleAndMessageForCartOperation.getMessage());
    }

    private final void displayProduct(ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, int priceSum) {
        ProductDetailsAdapter productDetailsAdapter;
        if (productDetailsRecyclerModelWrapper != null && (productDetailsAdapter = this.productDetailsAdapter) != null) {
            productDetailsAdapter.setProductDetails(productDetailsRecyclerModelWrapper, priceSum);
        }
        getViewModel().analyticsTrackStateItemDetail(productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.shouldDisplayUpsell() : false);
    }

    private final ProductCustomizationsHeaderDA.ActionsListener getCustomizationsHeaderListener() {
        return new ProductCustomizationsHeaderDA.ActionsListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.d
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductCustomizationsHeaderDA.ActionsListener
            public final void onCustomizationsClick(ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel) {
                MobileOrderProductFragment._get_customizationsHeaderListener_$lambda$0(this.a, productCustomizationsHeaderRecyclerModel);
            }
        };
    }

    private final ProductInlineDisclaimerDA.ActionListener getInlineDisclaimerActionListener() {
        return new ProductInlineDisclaimerDA.ActionListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$inlineDisclaimerActionListener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductInlineDisclaimerDA.ActionListener
            public void onExpand(int position, ProductInlineDisclaimerRecyclerModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.this$0.getViewModel().onExpandInlineDisclaimer(position, item);
            }
        };
    }

    private final OptionalModifiersDA.ActionsListener getOptionalModifiersListener() {
        return new OptionalModifiersDA.ActionsListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$optionalModifiersListener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder.ActionsListener
            public void onButtonClick(int position, ProductModifierRecyclerModel modifier, ProductModifierItemRecyclerModel selectedModifierItem) {
                this.this$0.getViewModel().onOptionalModifierSelected(position, modifier, selectedModifierItem);
            }

            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.OptionalModifiersDA.ActionsListener
            public void onItemClick(OptionalModifierRecyclerModel item) {
                this.this$0.getViewModel().onOptionalModifierContainerSelected(item);
            }
        };
    }

    private final ProductDisplayDA.ActionListener getProductDisplayActionListener() {
        return new ProductDisplayDA.ActionListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$productDisplayActionListener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductDisplayDA.ActionListener
            public void onErrorLoadImage(Exception error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.getViewModel().recordLoadImageFailureEvent(error);
            }
        };
    }

    private final ProductQuantityDA.ActionListener getQuantityActionListener() {
        return new ProductQuantityDA.ActionListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.l
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductQuantityDA.ActionListener
            public final void onQuantityChanged(int i) {
                MobileOrderProductFragment._get_quantityActionListener_$lambda$0(this.a, i);
            }
        };
    }

    private final RequiredModifiersDA.RequiredModifierActionsListener getRequiredModifiersListener() {
        return new RequiredModifiersDA.RequiredModifierActionsListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$requiredModifiersListener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder.ActionsListener
            public void onButtonClick(int position, ProductModifierRecyclerModel modifier, ProductModifierItemRecyclerModel selectedModifierItem) {
                this.this$0.getViewModel().onRequiredModifierSelected(position, modifier, selectedModifierItem);
            }

            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.RequiredModifiersDA.RequiredModifierActionsListener
            public void onViewMoreOptionsClicked(int position, RequiredModifierRecyclerModel modifier) {
                this.this$0.getViewModel().onViewMoreOptionsClicked(position, modifier);
            }
        };
    }

    private final float getScrollPercentage(int offset, int max) {
        return (offset + max) / max;
    }

    private final SingleRequiredModifiersDA.ActionsListener getSingleRequiredModifiersListener() {
        return new SingleRequiredModifiersDA.ActionsListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.b
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.SingleRequiredModifiersDA.ActionsListener
            public final void onButtonClick(int i, ProductModifierRecyclerModel productModifierRecyclerModel, ProductModifierItemRecyclerModel productModifierItemRecyclerModel) {
                MobileOrderProductFragment._get_singleRequiredModifiersListener_$lambda$0(this.a, i, productModifierRecyclerModel, productModifierItemRecyclerModel);
            }
        };
    }

    private final ProductModifierViewHolder.ActionsListener getUpsellModifierListener() {
        return new ProductModifierViewHolder.ActionsListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.i
            @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder.ActionsListener
            public final void onButtonClick(int i, ProductModifierRecyclerModel productModifierRecyclerModel, ProductModifierItemRecyclerModel productModifierItemRecyclerModel) {
                MobileOrderProductFragment._get_upsellModifierListener_$lambda$0(this.a, i, productModifierRecyclerModel, productModifierItemRecyclerModel);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileOrderBaseProductViewModel getViewModel() {
        return (MobileOrderBaseProductViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    public final MobileOrderBaseProductViewModel getViewModelProduct() {
        MenuProductWrapper menuProductWrapper;
        int categoryType;
        Bundle arguments = getArguments();
        if (arguments == null) {
            throw new IllegalArgumentException("Fragment created without proper arguments.");
        }
        if (arguments.containsKey(ARG_PRODUCT)) {
            MenuProductWrapper serializable = arguments.getSerializable(ARG_PRODUCT);
            menuProductWrapper = serializable instanceof MenuProductWrapper ? serializable : null;
            if (menuProductWrapper != null) {
                categoryType = menuProductWrapper.getMenuProduct().getCategoryType();
            } else {
                categoryType = 1;
            }
        } else {
            if (!arguments.containsKey(ARG_CART_ENTRY)) {
                throw new IllegalArgumentException("Fragment created without proper arguments.");
            }
            MenuProductWrapper serializable2 = arguments.getSerializable(ARG_CART_ENTRY);
            menuProductWrapper = serializable2 instanceof CartEntry ? (CartEntry) serializable2 : null;
            if (menuProductWrapper != null) {
                categoryType = menuProductWrapper.getProduct().getCategoryType();
            } else {
                categoryType = 1;
            }
        }
        return categoryType == 2 ? (MobileOrderBaseProductViewModel) v1.d(this, getViewModelFactoryBeverage()).a(MobileOrderBeverageProductViewModel.class) : (MobileOrderBaseProductViewModel) v1.d(this, getViewModelFactoryProduct()).a(MobileOrderProductViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent event) {
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.ShowVNErrorBanner) {
            View view = this.mainViewLoaderContainer;
            if (view != null) {
                ViewExtKt.i(view);
            }
            super.enableScreenNavigationActions();
            getBuyFlowActions().enableCartHeaderButton();
            displayErrorBanner(((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.ShowVNErrorBanner) event).getError());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.DisableScreenNavigationActions) {
            disableScreenNavigationActions(((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.DisableScreenNavigationActions) event).getText());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.AddToCartAnimation) {
            MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.AddToCartAnimation addToCartAnimation = (MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.AddToCartAnimation) event;
            performAddToCartAnimation(addToCartAnimation.getProductName(), addToCartAnimation.getAnimationEndRunnable());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.AddItemAnimationEndTask) {
            performAddItemAnimationEndTask();
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyProductFinished) {
            onUpdateProductFinished(((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyProductFinished) event).getContentDescription());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyCustomizationsSection) {
            updateCustomizationsSection(((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyCustomizationsSection) event).getOptionalModifierRecyclerModelsWrapper());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyOpenCloseCustomizationsSection) {
            MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyOpenCloseCustomizationsSection notifyOpenCloseCustomizationsSection = (MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyOpenCloseCustomizationsSection) event;
            openCloseCustomizationsSection(notifyOpenCloseCustomizationsSection.getIsExpanded(), notifyOpenCloseCustomizationsSection.getOptionalModifiersWrapper());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NavigateOneStepBack) {
            navigateOneStepBack();
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NavigateToCart) {
            navigateToCart();
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NavigateToDinePlanBalanceScreen) {
            navigateToDinePlanBalanceScreen();
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.ShowErrorBanner) {
            MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.ShowErrorBanner showErrorBanner = (MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.ShowErrorBanner) event;
            showErrorBanner(showErrorBanner.getMessage(), showErrorBanner.getTitle());
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyRequiredModifierSelected) {
            notifyRequiredModifierSelected((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyRequiredModifierSelected) event);
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyOptionalModifierSelected) {
            notifyOptionalModifierSelected((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyOptionalModifierSelected) event);
            return;
        }
        if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyUpsellModifierSelected) {
            notifyUpsellModifierSelected((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyUpsellModifierSelected) event);
        } else if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyChangesToPosition) {
            notifyChangesToPosition(((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyChangesToPosition) event).getPosition());
        } else if (event instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifySingleRequiredModifierSelected) {
            notifySingleRequiredModifierSelected((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifySingleRequiredModifierSelected) event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderBaseProductViewModel.MobileOrderProductDetailsState state) {
        if (state instanceof MobileOrderBaseProductViewModel.MobileOrderProductDetailsState.InitUI) {
            initUI((MobileOrderBaseProductViewModel.MobileOrderProductDetailsState.InitUI) state);
        }
    }

    private final void initUI(MobileOrderBaseProductViewModel.MobileOrderProductDetailsState.InitUI state) {
        displayProduct(state.getRecyclerModelsWrapper(), state.getPriceSum());
        setUpdateButton(state.getTextButton(), state.getEnabledPlusButton());
        String alcoholWarningMessage = state.getAlcoholWarningMessage();
        if (alcoholWarningMessage != null) {
            displayAlcoholWarning(alcoholWarningMessage);
        }
        if (state.getIsAddAnimInProgress()) {
            performAddItemAnimationEndTask();
        }
        addCartHeaderButton(state.getAddCartHeaderButton());
        setScreenHeader(state.getScreenHeader());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAccessibilityEnabled() {
        return AccessibilityUtil.isAccessibilityManagerEnabled(getContext());
    }

    private final void navigateOneStepBack() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateOneStepBack();
        }
    }

    private final void navigateToCart() {
        getBuyFlowActions().showCart();
    }

    private final void navigateToDinePlanBalanceScreen() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToDinePlanBalanceScreen();
        }
    }

    private final void notifyChangesToPosition(int position) {
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.notifyItemChanged(position);
        }
    }

    private final void notifyChangesToRangeOfPositions(int start, int end) {
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.notifyItemRangeChanged(start, end);
        }
    }

    private final void notifyOptionalModifierSelected(MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyOptionalModifierSelected event) {
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.updatePriceAndSubtitleCustom(event.getPrice(), event.getProductSubtitleCustomized());
        }
        notifyChangesToPosition(event.getPosition());
        if (event.getUpdateUpsellSelection()) {
            updateUpsellSelection();
        }
    }

    private final void notifyRequiredModifierSelected(MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyRequiredModifierSelected event) {
        ComboModifierRecyclerModel comboModifier = event.getComboModifier();
        if (comboModifier != null) {
            updateComboMealSection(comboModifier);
        }
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.updatePriceAndSubtitleCustom(event.getPrice(), event.getProductSubtitleCustomized());
        }
        setUpdateButton$default(this, null, event.getEnabledPlusButton(), 1, null);
        notifyChangesToPosition(event.getPosition());
    }

    private final void notifySingleRequiredModifierSelected(MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifySingleRequiredModifierSelected event) {
        ProductDetailsAdapter productDetailsAdapter;
        setUpdateButton$default(this, null, event.getEnablePlusButton(), 1, null);
        if (!event.getHideProductSubtitle() || (productDetailsAdapter = this.productDetailsAdapter) == null) {
            return;
        }
        productDetailsAdapter.hideSubtitleCustom();
    }

    private final void notifyUpsellModifierSelected(MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent.NotifyUpsellModifierSelected event) {
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.updatePriceAndSubtitleCustom(event.getPrice(), event.getProductSubtitleCustomized());
        }
        ProductDetailsAdapter productDetailsAdapter2 = this.productDetailsAdapter;
        if (productDetailsAdapter2 != null) {
            productDetailsAdapter2.updatePriceAndSubtitleCustom(event.getPrice(), event.getProductSubtitleCustomized());
        }
        notifyUpsellSelected();
    }

    private final void notifyUpsellSelected() {
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.notifyItemRangeChanged(1, productDetailsAdapter != null ? productDetailsAdapter.getItemCount() : 0);
        }
    }

    private final void onUpdateProductFinished(String updateButtonAccessibility) {
        ComposeView composeView;
        performAddItemAnimationEndTask();
        if (!AccessibilityUtil.isAccessibilityManagerEnabled(getContext()) || (composeView = this.composeButtonPlus) == null) {
            return;
        }
        composeView.announceForAccessibility(updateButtonAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$2(View view, MotionEvent motionEvent) {
        return true;
    }

    private final void openCloseCustomizationsSection(boolean isExpanded, OptionalModifierRecyclerModelsWrapper optionalModifiersWrapper) {
        RecyclerView recyclerView;
        if (!isExpanded) {
            ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
            if (productDetailsAdapter != null) {
                productDetailsAdapter.closeCustomizationsSection(optionalModifiersWrapper);
                return;
            }
            return;
        }
        ProductDetailsAdapter productDetailsAdapter2 = this.productDetailsAdapter;
        int itemCount = productDetailsAdapter2 != null ? productDetailsAdapter2.getItemCount() : 0;
        ProductDetailsAdapter productDetailsAdapter3 = this.productDetailsAdapter;
        int iOpenCustomizationsSection = productDetailsAdapter3 != null ? productDetailsAdapter3.openCustomizationsSection(optionalModifiersWrapper) : -1;
        if (iOpenCustomizationsSection == -1 || iOpenCustomizationsSection != itemCount - 1 || (recyclerView = this.recyclerView) == null) {
            return;
        }
        ProductDetailsAdapter productDetailsAdapter4 = this.productDetailsAdapter;
        recyclerView.scrollToPosition((productDetailsAdapter4 != null ? productDetailsAdapter4.getItemCount() : 0) - 1);
    }

    private final void performAddItemAnimationEndTask() {
        View view = this.mainViewLoaderContainer;
        if (view != null) {
            ViewExtKt.i(view);
        }
        super.enableScreenNavigationActions();
        getBuyFlowActions().enableCartHeaderButton();
        navigateOneStepBack();
    }

    private final void performAddToCartAnimation(String productName, Runnable animationEndRunnable) {
        ComposeView composeView;
        ComposeView composeView2 = this.composeButtonPlus;
        OppDineAnim.animateAddButton(composeView2, composeView2, new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.j
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderProductFragment.performAddToCartAnimation$lambda$0(this.a);
            }
        }, animationEndRunnable);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.enableConfirmPanel();
        }
        if (!AccessibilityUtil.isAccessibilityManagerEnabled(getContext()) || (composeView = this.composeButtonPlus) == null) {
            return;
        }
        composeView.announceForAccessibility(getString(R.string.opp_dine_accessibility_button_add_after_tap_hint, new Object[]{productName}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performAddToCartAnimation$lambda$0(MobileOrderProductFragment mobileOrderProductFragment) {
        mobileOrderProductFragment.getBuyFlowActions().updateHeaderCartCounter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAccessibilityFocusedEvent(RecyclerView.g0 viewHolder) {
        viewHolder.itemView.sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendRequiredModifierAccessibilityFocusedEvent(RecyclerView.g0 viewHolder) {
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder");
        ViewGroup containerModifiers = ((ProductModifierViewHolder) viewHolder).getContainerModifiers();
        int childCount = containerModifiers.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = containerModifiers.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt.isSelected()) {
                childAt.sendAccessibilityEvent(8);
                return;
            }
        }
    }

    private final void setScreenHeader(String header) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(header);
        }
    }

    private final void setUpdateButton(final String buttonText, final boolean enabled) {
        ComposeView composeView = this.composeButtonPlus;
        if (composeView != null) {
            composeView.setContent(v.c(111771128, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.f
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderProductFragment.setUpdateButton$lambda$0(buttonText, enabled, this, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    static /* synthetic */ void setUpdateButton$default(MobileOrderProductFragment mobileOrderProductFragment, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        mobileOrderProductFragment.setUpdateButton(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpdateButton$lambda$0(String str, final boolean z, final MobileOrderProductFragment mobileOrderProductFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(111771128, i, -1, "com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment.setUpdateButton.<anonymous> (MobileOrderProductFragment.kt:636)");
            }
            boolean zT = mVar.t(z) | mVar.P(mobileOrderProductFragment);
            Object objN = mVar.N();
            if (zT || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.h
                    public final Object invoke() {
                        return MobileOrderProductFragment.setUpdateButton$lambda$0$0$0(z, mobileOrderProductFragment);
                    }
                };
                mVar.G(objN);
            }
            AddUpdateOrderButtonKt.AddUpdateOrderButton(new AddUpdateOrderButtonModel(str, z, (Function0) objN), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpdateButton$lambda$0$0$0(boolean z, MobileOrderProductFragment mobileOrderProductFragment) {
        if (z) {
            mobileOrderProductFragment.getViewModel().onAddOrUpdateButtonClicked();
        } else {
            mobileOrderProductFragment.getViewModel().showRequiredModifiersErrorBanner();
        }
        return Unit.INSTANCE;
    }

    private final void setupArgs(Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (savedInstanceState != null || arguments == null) {
            return;
        }
        CartEntry cartEntry = (CartEntry) arguments.getSerializable(ARG_CART_ENTRY);
        if (cartEntry != null) {
            MenuProductWrapper stringArrayList = arguments.getStringArrayList(ARG_UUIDS_CART);
            getViewModel().createProductDetailsForEditMode(cartEntry, stringArrayList != null ? stringArrayList : null);
            return;
        }
        MenuProductWrapper serializable = arguments.getSerializable(ARG_PRODUCT);
        MenuProductWrapper menuProductWrapper = serializable instanceof MenuProductWrapper ? serializable : null;
        if (menuProductWrapper != null) {
            getViewModel().createProductDetails(menuProductWrapper);
        }
    }

    private final void setupRecyclerViewAccessibility() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setAccessibilityDelegateCompat(new androidx.recyclerview.widget.w(recyclerView) { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment.setupRecyclerViewAccessibility.1
                public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.a(8192);
                    info.a(4096);
                    info.U0(true);
                }
            });
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(new AnonymousClass2());
        }
    }

    private final void setupUI() {
        ProductDetailsAdapter productDetailsAdapter = new ProductDetailsAdapter(getCustomizationsHeaderListener(), getRequiredModifiersListener(), getSingleRequiredModifiersListener(), getOptionalModifiersListener(), getUpsellModifierListener(), getQuantityActionListener(), getInlineDisclaimerActionListener(), getProductDisplayActionListener());
        this.productDetailsAdapter = productDetailsAdapter;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(productDetailsAdapter);
        }
        setupRecyclerViewAccessibility();
        registerToBackPressedEvents(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.e
            public final Object invoke() {
                return MobileOrderProductFragment.setupUI$lambda$0(this.a);
            }
        });
        setUpdateButton$default(this, null, true, 1, null);
        getViewModel().onAttachView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupUI$lambda$0(MobileOrderProductFragment mobileOrderProductFragment) {
        mobileOrderProductFragment.getViewModel().navigateBack();
        return Unit.INSTANCE;
    }

    private final void showErrorBanner(String message, String title) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showErrorBanner(message, title, BANNER_TAG, com.disney.wdpro.support.dialog.c.c.VALIDATION_ALERT, false, (ErrorBannerFragment.d) null);
        }
    }

    private final void updateComboMealSection(ComboModifierRecyclerModel newRecyclerModel) {
        RecyclerView recyclerView;
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        final int iUpdateComboModifiers = productDetailsAdapter != null ? productDetailsAdapter.updateComboModifiers(newRecyclerModel) : -1;
        if (iUpdateComboModifiers == -1 || (recyclerView = this.recyclerView) == null) {
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.m
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderProductFragment.updateComboMealSection$lambda$0(this.a, iUpdateComboModifiers);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateComboMealSection$lambda$0(MobileOrderProductFragment mobileOrderProductFragment, int i) {
        LinearLayoutManager linearLayoutManager;
        View childAt;
        RecyclerView recyclerView;
        LinearLayoutManager linearLayoutManager2 = mobileOrderProductFragment.linearLayoutManager;
        int iFindFirstVisibleItemPosition = linearLayoutManager2 != null ? linearLayoutManager2.findFirstVisibleItemPosition() : 0;
        if (i < iFindFirstVisibleItemPosition || (linearLayoutManager = mobileOrderProductFragment.linearLayoutManager) == null || (childAt = linearLayoutManager.getChildAt(i - iFindFirstVisibleItemPosition)) == null) {
            return;
        }
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        int i2 = iArr[1];
        if (i2 <= 0 || (recyclerView = mobileOrderProductFragment.recyclerView) == null) {
            return;
        }
        recyclerView.scrollBy(0, i2);
    }

    private final void updateCustomizationsSection(OptionalModifierRecyclerModelsWrapper optionalModifiersWrapper) {
        ProductDetailsAdapter productDetailsAdapter;
        if (optionalModifiersWrapper == null || (productDetailsAdapter = this.productDetailsAdapter) == null) {
            return;
        }
        productDetailsAdapter.updateCustomizationsSection(optionalModifiersWrapper);
    }

    private final void updateUpsellSelection() {
        ProductDetailsAdapter productDetailsAdapter = this.productDetailsAdapter;
        if (productDetailsAdapter != null) {
            productDetailsAdapter.updateUpsellSelectedModifier();
        }
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel> getViewModelFactoryBeverage() {
        com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel> kVar = this.viewModelFactoryBeverage;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactoryBeverage");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel> getViewModelFactoryProduct() {
        com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel> kVar = this.viewModelFactoryProduct;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactoryProduct");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement MobileOrderProductFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderProductSubComponent mobileOrderProductSubComponent = listener != null ? listener.getMobileOrderProductSubComponent() : null;
        this.component = mobileOrderProductSubComponent;
        if (mobileOrderProductSubComponent != null) {
            mobileOrderProductSubComponent.inject(this);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDineProductFragmentBinding oppDineProductFragmentBindingInflate = OppDineProductFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(oppDineProductFragmentBindingInflate, "inflate(...)");
        this.binding = oppDineProductFragmentBindingInflate;
        if (oppDineProductFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineProductFragmentBindingInflate = null;
        }
        ConstraintLayout root = oppDineProductFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onLinkClick() {
        getViewModel().onDinePlanBalanceClick();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getViewModel().onSaveInstanceState(outState);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getLifecycle().a(getViewModel());
        m0<MobileOrderBaseProductViewModel.MobileOrderProductDetailsState> productDetailsState = getViewModel().getProductDetailsState();
        ViewModelExtKt.a(this, productDetailsState);
        productDetailsState.observe(this, new MobileOrderProductFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderBaseProductViewModel.MobileOrderProductDetailsState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m279invoke((MobileOrderBaseProductViewModel.MobileOrderProductDetailsState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m279invoke(MobileOrderBaseProductViewModel.MobileOrderProductDetailsState mobileOrderProductDetailsState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderProductDetailsState);
            }
        }));
        m0<MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent> productDetailsEvent = getViewModel().getProductDetailsEvent();
        ViewModelExtKt.a(this, productDetailsEvent);
        productDetailsEvent.observe(this, new MobileOrderProductFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.MobileOrderProductFragment$onViewCreated$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m280invoke((MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m280invoke(MobileOrderBaseProductViewModel.MobileOrderProductDetailsEvent mobileOrderProductDetailsEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderProductDetailsEvent);
            }
        }));
        if (savedInstanceState != null) {
            getViewModel().onRestore(savedInstanceState);
        }
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        OppDineProductFragmentBinding oppDineProductFragmentBinding = this.binding;
        OppDineProductFragmentBinding oppDineProductFragmentBinding2 = null;
        if (oppDineProductFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineProductFragmentBinding = null;
        }
        LinearLayout linearLayout = oppDineProductFragmentBinding.oppDineProductFragmentLoadingView.oppLoadingView;
        this.mainViewLoaderContainer = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.g
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return MobileOrderProductFragment.onViewCreated$lambda$2(view2, motionEvent);
                }
            });
        }
        OppDineProductFragmentBinding oppDineProductFragmentBinding3 = this.binding;
        if (oppDineProductFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineProductFragmentBinding3 = null;
        }
        this.composeButtonPlus = oppDineProductFragmentBinding3.buttonAddToCart;
        OppDineProductFragmentBinding oppDineProductFragmentBinding4 = this.binding;
        if (oppDineProductFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineProductFragmentBinding2 = oppDineProductFragmentBinding4;
        }
        this.recyclerView = oppDineProductFragmentBinding2.recyclerModifiers;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.linearLayoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        setupArgs(savedInstanceState);
        setupUI();
    }

    public final void setViewModelFactoryBeverage(@NotNull com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactoryBeverage = kVar;
    }

    public final void setViewModelFactoryProduct(@NotNull com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactoryProduct = kVar;
    }
}
