package com.disney.wdpro.dine.mvvm.common.viewmodel;

import android.os.Bundle;
import androidx.lifecycle.d0;
import androidx.lifecycle.r1;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\b&\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001&B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\fJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u001c\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Landroidx/lifecycle/d0;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;)V", "", "onResume", "()V", "onPause", "", "getStickyListenerId", "()Ljava/lang/String;", "Landroid/os/Bundle;", "bundle", "onSaveInstance$dine_ui_release", "(Landroid/os/Bundle;)V", "onSaveInstance", "onRestore$dine_ui_release", "onRestore", "Lkotlin/Function0;", "block", "onUserIdleMaxReached$dine_ui_release", "(Lkotlin/jvm/functions/Function0;)V", "onUserIdleMaxReached", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "stickyListenerIdentifier", "Ljava/lang/String;", "", "lastUserInteractionMillis", "Ljava/lang/Long;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseViewModel extends r1 implements StickyEventListener, d0 {

    @NotNull
    private static final String KEY_LAST_USER_INTERACTION_TIME = "KEY_LAST_USER_INTERACTION_TIME";

    @NotNull
    private static final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";

    @NotNull
    private final StickyEventBus bus;

    @Nullable
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @Nullable
    private Long lastUserInteractionMillis;

    @Nullable
    private String stickyListenerIdentifier;
    private static final long MAX_IDLE_DURATION_IN_MILLIS = x.N(30);

    public BaseViewModel(@NotNull StickyEventBus stickyEventBus, @Nullable DineDateTimeResourceWrapper dineDateTimeResourceWrapper) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        this.bus = stickyEventBus;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s:%s", Arrays.copyOf(new Object[]{getClass().getSimpleName(), UUID.randomUUID().toString()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.stickyListenerIdentifier = str;
        this.lastUserInteractionMillis = dineDateTimeResourceWrapper != null ? Long.valueOf(dineDateTimeResourceWrapper.getSystemCurrentTimeMillis()) : null;
    }

    @NotNull
    protected final StickyEventBus getBus() {
        return this.bus;
    }

    @Nullable
    /* JADX INFO: renamed from: getStickyListenerId, reason: from getter */
    public String getStickyListenerIdentifier() {
        return this.stickyListenerIdentifier;
    }

    @t0(u.a.ON_PAUSE)
    public void onPause() {
        this.bus.unregister(this);
    }

    public void onRestore$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString(STICKY_LISTENER_ID, this.stickyListenerIdentifier);
        if (this.dateTimeResourceWrapper != null) {
            this.lastUserInteractionMillis = Long.valueOf(bundle.getLong(KEY_LAST_USER_INTERACTION_TIME));
        }
    }

    @t0(u.a.ON_RESUME)
    public void onResume() {
        this.bus.register(this);
    }

    public void onSaveInstance$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.stickyListenerIdentifier = bundle.getString(STICKY_LISTENER_ID);
        Long l = this.lastUserInteractionMillis;
        if (l != null) {
            bundle.putLong(KEY_LAST_USER_INTERACTION_TIME, l.longValue());
        }
    }

    public final void onUserIdleMaxReached$dine_ui_release(@NotNull Function0<Unit> block) {
        Long l;
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.dateTimeResourceWrapper == null || (l = this.lastUserInteractionMillis) == null) {
            return;
        }
        long jLongValue = l.longValue();
        long systemCurrentTimeMillis = this.dateTimeResourceWrapper.getSystemCurrentTimeMillis();
        if (systemCurrentTimeMillis - jLongValue >= MAX_IDLE_DURATION_IN_MILLIS) {
            block.invoke();
        } else {
            this.lastUserInteractionMillis = Long.valueOf(systemCurrentTimeMillis);
        }
    }

    public /* synthetic */ BaseViewModel(StickyEventBus stickyEventBus, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(stickyEventBus, (i & 2) != 0 ? null : dineDateTimeResourceWrapper);
    }
}
