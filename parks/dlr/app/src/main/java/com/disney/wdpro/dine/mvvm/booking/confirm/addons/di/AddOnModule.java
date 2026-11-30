package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import android.content.Context;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnNavigatorImpl;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnAdapter;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnFooterViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnHeaderViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionMultiOptionAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionMultiOptionViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionSingleOptionViewBinder;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.AccessibilityFocusDelegateAdapterDecorator;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2!\b\u0001\u0010\u000f\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r¢\u0006\u0002\b\u000e0\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0013H\u0007¢\u0006\u0004\b\"\u0010\u0018J+\u0010%\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u0013H\u0007¢\u0006\u0004\b%\u0010\u0018J8\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2!\b\u0001\u0010\u000f\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r¢\u0006\u0002\b\u000e0\u000bH\u0007¢\u0006\u0004\b(\u0010)J%\u0010-\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0007¢\u0006\u0004\b-\u0010.J%\u00100\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020/0*H\u0007¢\u0006\u0004\b0\u0010.J'\u00104\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u00102\u001a\u0002012\u0006\u0010\u001c\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J'\u00109\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u00107\u001a\u0002062\u0006\u0010\u001c\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010BJ+\u0010C\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u0013H\u0007¢\u0006\u0004\bC\u0010\u0018¨\u0006E"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/di/AddOnModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigatorImpl;", "impl", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigator;", "provideAddOnNavigator", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigatorImpl;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigator;", "Landroid/content/Context;", "context", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;", "provideAddOnAdapter", "(Landroid/content/Context;Ljava/util/Map;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder$Model;", "addOnHeaderViewBinder", "provideAddOnHeaderDa", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA;", "addOnItemDA", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemAccessibilityDA;", "accessibilityDA", "provideAddOnItemDa", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder$Model;", "delegateAdapter", "provideAddOnFooterDa", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder$Model;", "provideEmptyViewBinderForAddonsMap", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "provideAddOnSelectionAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/commons/adapter/e;", "Lsk0/a;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionMultiOptionViewBinder;", "lazyBinder", "provideAddOnSelectionMultiOptionViewBinder", "(Lsk0/a;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionSingleOptionViewBinder;", "provideAddOnSelectionSingleOptionViewBinder", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "addOnSummaryProductHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;", "provideAddOnSummaryItemHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;", "addOnSummaryProductDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;", "provideAddOnSummaryItemDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;", "addOnSummaryProductQuantityDA", "provideAddOnSummaryQuantityDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "horizontalGrayLineDA", "provideHorizontalGrayLineDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideEmptyViewBinder", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnModule {

    @NotNull
    public static final String BOTTOM_SHEET_ADD_ON_ADAPTER = "AddOnSelectionAdapter";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP = "AddOnSelectionDelegateAdapterMap";

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "AddOnDelegateAdapterMap";

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/di/AddOnModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;", "provideAddOnItemActions", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Listener;", "provideAddOnSummaryItemHeaderDAListener", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Listener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;", "provideAddOnSelectionOptionListener", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "BOTTOM_SHEET_ADD_ON_ADAPTER", "DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddOnModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnModule.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/di/AddOnModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,172:1\n13#2,3:173\n16#2:177\n13#2,3:178\n16#2:182\n13#2,3:183\n16#2:187\n13#3:176\n13#3:181\n13#3:186\n*S KotlinDebug\n*F\n+ 1 AddOnModule.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/di/AddOnModule$Companion\n*L\n48#1:173,3\n48#1:177\n53#1:178,3\n53#1:182\n58#1:183,3\n58#1:187\n48#1:176\n53#1:181\n58#1:186\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AddOnItemDA.ActionsListener provideAddOnItemActions(@NotNull AddOnFragment fragment, @NotNull k<AddOnViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(AddOnViewModel.class);
        }

        @NotNull
        public final AddOnSelectionViewBinder.AddOnSelectionOptionListener provideAddOnSelectionOptionListener(@NotNull AddOnFragment fragment, @NotNull k<AddOnViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(AddOnViewModel.class);
        }

        @NotNull
        public final AddOnSummaryProductHeaderDA.Listener provideAddOnSummaryItemHeaderDAListener(@NotNull AddOnFragment fragment, @NotNull k<AddOnViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(AddOnViewModel.class);
        }

        private Companion() {
        }
    }

    @NotNull
    public final AddOnAdapter provideAddOnAdapter(@NotNull Context context, @Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        return new AddOnAdapter(map, context);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnFooterDa(@NotNull WiredDelegateAdapter<AddOnFooterViewBinder, AddOnFooterViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return new AccessibilityFocusDelegateAdapterDecorator(delegateAdapter, null, 2, null);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnHeaderDa(@NotNull WiredDelegateAdapter<AddOnHeaderViewBinder, AddOnHeaderViewBinder.Model> addOnHeaderViewBinder) {
        Intrinsics.checkNotNullParameter(addOnHeaderViewBinder, "addOnHeaderViewBinder");
        return new AccessibilityFocusDelegateAdapterDecorator(addOnHeaderViewBinder, null, 2, null);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnItemDa(@NotNull AddOnItemDA addOnItemDA, @NotNull AddOnItemAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnItemDA, "addOnItemDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnItemDA, accessibilityDA);
    }

    @NotNull
    public final AddOnNavigator provideAddOnNavigator(@NotNull AddOnNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(BOTTOM_SHEET_ADD_ON_ADAPTER)
    @NotNull
    public final e<g> provideAddOnSelectionAdapter(@Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new e<>(map);
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSelectionMultiOptionViewBinder(@NotNull sk0.a<AddOnSelectionMultiOptionViewBinder> lazyBinder) {
        Intrinsics.checkNotNullParameter(lazyBinder, "lazyBinder");
        return new a(new WiredDelegateAdapter(lazyBinder), new AddOnSelectionMultiOptionAccessibilityViewBinder());
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSelectionSingleOptionViewBinder(@NotNull sk0.a<AddOnSelectionSingleOptionViewBinder> lazyBinder) {
        Intrinsics.checkNotNullParameter(lazyBinder, "lazyBinder");
        return new WiredDelegateAdapter(lazyBinder);
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemDA(@NotNull AddOnSummaryProductDA addOnSummaryProductDA, @NotNull AddOnSummaryProductAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDA, "addOnSummaryProductDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemHeaderDA(@NotNull AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, @NotNull AddOnSummaryProductHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductHeaderDA, "addOnSummaryProductHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryQuantityDA(@NotNull AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductQuantityDA, "addOnSummaryProductQuantityDA");
        return addOnSummaryProductQuantityDA;
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideEmptyViewBinder(@NotNull WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideEmptyViewBinderForAddonsMap(@NotNull WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_BOTTOM_SHEET_ADD_ON_MAP)
    @NotNull
    public final c<?, ?> provideHorizontalGrayLineDA(@NotNull HorizontalGrayLineDA horizontalGrayLineDA) {
        Intrinsics.checkNotNullParameter(horizontalGrayLineDA, "horizontalGrayLineDA");
        return horizontalGrayLineDA;
    }
}
