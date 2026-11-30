package com.disney.wdpro.dine.mvvm.modify.party.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyViewModel;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyAddGuestDA;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.DiningPartyStickyHeaderDA;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDA;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.UpdatePartyAdapter;
import com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapperImpl;
import com.disney.wdpro.fnb.commons.k;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000b\u001a\u00020\n2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u00042\u0010\b\u0001\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyFragmentModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "stickyHeaderDelegateAdapter", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;", "provideUpdatePartyAdapter", "(Ljava/util/Map;Lcom/disney/wdpro/commons/adapter/c;)Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA;", "delegate", "provideStickyHeaderAdapter", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA;", "provideParticipantDa", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "horizontalGrayLineDA", "provideHorizontalGrayLineDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA;", "provideAddGuestDA", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapperImpl;", "impl", "Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapper;", "provideResourceWrapper", "(Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapperImpl;)Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapper;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyFragmentModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "UpdatePartyDelegateAdapterMap";

    @NotNull
    private static final String UPDATE_PARTY_STICKY_ADAPTER = "UpdatePartyStickyDelegateAdapter";

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyFragmentModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;", "provideParticipantDAListener", "(Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$ActionListener;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$ActionListener;", "provideAddGuestCtaActionListener", "(Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$ActionListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "UPDATE_PARTY_STICKY_ADAPTER", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUpdatePartyFragmentModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePartyFragmentModule.kt\ncom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyFragmentModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,83:1\n13#2,3:84\n16#2:88\n13#2,3:89\n16#2:93\n13#3:87\n13#3:92\n*S KotlinDebug\n*F\n+ 1 UpdatePartyFragmentModule.kt\ncom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyFragmentModule$Companion\n*L\n76#1:84,3\n76#1:88\n81#1:89,3\n81#1:93\n76#1:87\n81#1:92\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DiningPartyAddGuestDA.ActionListener provideAddGuestCtaActionListener(@NotNull UpdatePartyFragment fragment, @NotNull k<UpdatePartyViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(UpdatePartyViewModel.class);
        }

        @NotNull
        public final ParticipantDA.ActionListener provideParticipantDAListener(@NotNull UpdatePartyFragment fragment, @NotNull k<UpdatePartyViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(UpdatePartyViewModel.class);
        }

        private Companion() {
        }
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddGuestDA(@NotNull DiningPartyAddGuestDA delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return delegate;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHorizontalGrayLineDA(@NotNull HorizontalGrayLineDA horizontalGrayLineDA) {
        Intrinsics.checkNotNullParameter(horizontalGrayLineDA, "horizontalGrayLineDA");
        return horizontalGrayLineDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideParticipantDa(@NotNull ParticipantDA delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return delegate;
    }

    @NotNull
    public final UpdatePartyResourceWrapper provideResourceWrapper(@NotNull UpdatePartyResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Named(UPDATE_PARTY_STICKY_ADAPTER)
    @NotNull
    public final c<?, ?> provideStickyHeaderAdapter(@NotNull DiningPartyStickyHeaderDA delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return delegate;
    }

    @NotNull
    public final UpdatePartyAdapter provideUpdatePartyAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map, @Named(UPDATE_PARTY_STICKY_ADAPTER) @NotNull c<?, ?> stickyHeaderDelegateAdapter) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(stickyHeaderDelegateAdapter, "stickyHeaderDelegateAdapter");
        return new UpdatePartyAdapter(map, stickyHeaderDelegateAdapter);
    }
}
