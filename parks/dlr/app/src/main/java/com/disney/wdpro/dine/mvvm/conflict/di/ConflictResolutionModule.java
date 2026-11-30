package com.disney.wdpro.dine.mvvm.conflict.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.AccessibilityFocusDelegateAdapterDecorator;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionViewModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictHeaderDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictResolutionAdapter;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemAccessibilityDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.DoubleConflictItemDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.OrSeparatorDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemDA;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/di/ConflictResolutionModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;", "provideDineConfirmAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemDA;", "delegateAdapter", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemAccessibilityDA;", "accessibilityDelegateAdapter", "provideCurrentConflictItemDA", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemDA;Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA;", "singleConflictItemDA", "provideSingleConflictItemDA", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA;", "doubleConflictItemDA", "provideDoubleConflictItemDA", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/OrSeparatorDA;", "provideOrSeparatorDA", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/OrSeparatorDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictHeaderDA;", "provideConflictHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictHeaderDA;)Lcom/disney/wdpro/commons/adapter/c;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictResolutionModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "ConflictResolutionDelegateAdapterMap";

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/di/ConflictResolutionModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemDA$ActionsListener;", "provideCurrentConflictActionsListener", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "provideSingleConflictActionsListener", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;", "provideDoubleConflictActionsListener", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConflictResolutionModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictResolutionModule.kt\ncom/disney/wdpro/dine/mvvm/conflict/di/ConflictResolutionModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,91:1\n13#2,3:92\n16#2:96\n13#2,3:97\n16#2:101\n13#2,3:102\n16#2:106\n13#3:95\n13#3:100\n13#3:105\n*S KotlinDebug\n*F\n+ 1 ConflictResolutionModule.kt\ncom/disney/wdpro/dine/mvvm/conflict/di/ConflictResolutionModule$Companion\n*L\n34#1:92,3\n34#1:96\n39#1:97,3\n39#1:101\n44#1:102,3\n44#1:106\n34#1:95\n39#1:100\n44#1:105\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CurrentConflictItemDA.ActionsListener provideCurrentConflictActionsListener(@NotNull ConflictResolutionFragment fragment, @NotNull k<ConflictResolutionViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ConflictResolutionViewModel.class);
        }

        @NotNull
        public final DoubleConflictItemDA.ActionsListener provideDoubleConflictActionsListener(@NotNull ConflictResolutionFragment fragment, @NotNull k<ConflictResolutionViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ConflictResolutionViewModel.class);
        }

        @NotNull
        public final SingleConflictItemDA.ActionsListener provideSingleConflictActionsListener(@NotNull ConflictResolutionFragment fragment, @NotNull k<ConflictResolutionViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ConflictResolutionViewModel.class);
        }

        private Companion() {
        }
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideConflictHeaderDA(@NotNull ConflictHeaderDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return new AccessibilityFocusDelegateAdapterDecorator(delegateAdapter, null, 2, null);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCurrentConflictItemDA(@NotNull CurrentConflictItemDA delegateAdapter, @NotNull CurrentConflictItemAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @NotNull
    public final ConflictResolutionAdapter provideDineConfirmAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new ConflictResolutionAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDoubleConflictItemDA(@NotNull DoubleConflictItemDA doubleConflictItemDA) {
        Intrinsics.checkNotNullParameter(doubleConflictItemDA, "doubleConflictItemDA");
        return doubleConflictItemDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideOrSeparatorDA(@NotNull OrSeparatorDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return new AccessibilityFocusDelegateAdapterDecorator(delegateAdapter, null, 2, null);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSingleConflictItemDA(@NotNull SingleConflictItemDA singleConflictItemDA) {
        Intrinsics.checkNotNullParameter(singleConflictItemDA, "singleConflictItemDA");
        return singleConflictItemDA;
    }
}
