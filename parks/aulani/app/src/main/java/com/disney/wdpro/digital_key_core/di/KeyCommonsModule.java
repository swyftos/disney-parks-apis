package com.disney.wdpro.digital_key_core.di;

import android.os.Handler;
import android.os.Looper;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import com.disney.wdpro.midichlorian.StickyEventPoster;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.Module;
import dagger.Provides;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyCommonsModule.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/digital_key_core/di/KeyCommonsModule;", "", "()V", "provideBus", "Lcom/squareup/otto/Bus;", "provideInvocationCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "provideInvocationCallableFactory", "Lcom/disney/wdpro/midichlorian/InvocationCallableFactory;", "bus", "Lcom/squareup/otto/StickyEventBus;", "invocationCache", "provideStickyBus", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@Module
public final class KeyCommonsModule {
    @Provides
    @Singleton
    public final Bus provideBus() {
        return new StickyEventBus();
    }

    @Provides
    @Singleton
    public final StickyEventBus provideStickyBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        return (StickyEventBus) bus;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.digital_key_core.di.KeyCommonsModule$provideInvocationCallableFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: KeyCommonsModule.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016J \u0010\u000b\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"com/disney/wdpro/digital_key_core/di/KeyCommonsModule$provideInvocationCallableFactory$1", "Lcom/disney/wdpro/midichlorian/StickyEventPoster;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "getStickyListenerIds", "", "", "event", "Ljava/lang/Class;", "postEvent", "", "", "idsSet", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class AnonymousClass1 implements StickyEventPoster {
        final /* synthetic */ StickyEventBus $bus;
        private final Handler handler = new Handler(Looper.getMainLooper());

        AnonymousClass1(StickyEventBus stickyEventBus) {
            this.$bus = stickyEventBus;
        }

        public final Handler getHandler() {
            return this.handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void postEvent$lambda$0(StickyEventBus stickyEventBus, Object obj, Set set) {
            Intrinsics.checkNotNullParameter(stickyEventBus, "$bus");
            Intrinsics.checkNotNullParameter(set, "$idsSet");
            stickyEventBus.postSticky(obj, set);
        }

        @Override // com.disney.wdpro.midichlorian.StickyEventPoster
        public void postEvent(final Object event, final Set<String> idsSet) {
            Intrinsics.checkNotNullParameter(idsSet, "idsSet");
            Handler handler = this.handler;
            final StickyEventBus stickyEventBus = this.$bus;
            handler.post(new Runnable() { // from class: com.disney.wdpro.digital_key_core.di.KeyCommonsModule$provideInvocationCallableFactory$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    KeyCommonsModule.AnonymousClass1.postEvent$lambda$0(stickyEventBus, event, idsSet);
                }
            });
        }

        @Override // com.disney.wdpro.midichlorian.StickyEventPoster
        public Set<String> getStickyListenerIds(Class<?> event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Set<String> instanceEventListerIds = this.$bus.getInstanceEventListerIds(event);
            Intrinsics.checkNotNullExpressionValue(instanceEventListerIds, "bus.getInstanceEventListerIds(event)");
            return instanceEventListerIds;
        }
    }

    @Provides
    @Singleton
    public final InvocationCallableFactory provideInvocationCallableFactory(StickyEventBus bus, InvocationCache invocationCache) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(invocationCache, "invocationCache");
        return new InvocationCallableFactory(invocationCache, new AnonymousClass1(bus));
    }

    @Provides
    @Singleton
    public final InvocationCache provideInvocationCache() {
        return new InvocationCache(new SimpleInvocationCacheLoader(), new CacheSpec("maximumSize=0,expireAfterWrite=0m"));
    }
}
