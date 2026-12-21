package com.urbanairship.iam.adapter;

import android.content.Context;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.automation.utils.NetworkMonitor;
import com.urbanairship.iam.InAppMessage;
import com.urbanairship.iam.InAppMessageContentExtender;
import com.urbanairship.iam.actions.InAppActionRunner;
import com.urbanairship.iam.adapter.banner.BannerDisplayDelegate;
import com.urbanairship.iam.adapter.fullscreen.FullscreenDisplayDelegate;
import com.urbanairship.iam.adapter.html.HtmlDisplayDelegate;
import com.urbanairship.iam.adapter.layout.AirshipLayoutDisplayDelegate;
import com.urbanairship.iam.adapter.modal.ModalDisplayDelegate;
import com.urbanairship.iam.assets.AirshipCachedAssets;
import com.urbanairship.iam.content.InAppMessageDisplayContent;
import com.urbanairship.messagecenter.MessageCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0002J9\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\"\u0010#\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J*\u0010$\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J4\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000b2$\u0010(\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\t\u001a,\u0012\u0004\u0012\u00020\u000b\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u00100\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Lcom/urbanairship/iam/adapter/DisplayAdapterFactory;", "", "context", "Landroid/content/Context;", "networkMonitor", "Lcom/urbanairship/automation/utils/NetworkMonitor;", "activityMonitor", "Lcom/urbanairship/app/ActivityMonitor;", "(Landroid/content/Context;Lcom/urbanairship/automation/utils/NetworkMonitor;Lcom/urbanairship/app/ActivityMonitor;)V", "customAdapters", "", "Lcom/urbanairship/iam/adapter/CustomDisplayAdapterType;", "Lkotlin/Function3;", "Lcom/urbanairship/iam/InAppMessage;", "Lcom/urbanairship/iam/assets/AirshipCachedAssets;", "Lcom/urbanairship/iam/adapter/CustomDisplayAdapter;", "Lcom/urbanairship/iam/adapter/AdapterBuilder;", "messageContentExtender", "Lcom/urbanairship/iam/InAppMessageContentExtender;", "getMessageContentExtender", "()Lcom/urbanairship/iam/InAppMessageContentExtender;", "setMessageContentExtender", "(Lcom/urbanairship/iam/InAppMessageContentExtender;)V", "extendMessage", MessageCenter.MESSAGE_DATA_SCHEME, "makeAdapter", "Lkotlin/Result;", "Lcom/urbanairship/iam/adapter/DisplayAdapter;", "priority", "", "assets", "actionRunner", "Lcom/urbanairship/iam/actions/InAppActionRunner;", "makeAdapter-BWLJW6A", "(Lcom/urbanairship/iam/InAppMessage;ILcom/urbanairship/iam/assets/AirshipCachedAssets;Lcom/urbanairship/iam/actions/InAppActionRunner;)Ljava/lang/Object;", "makeCustomAdapter", "makeDefaultAdapter", "setAdapterFactoryBlock", "", ThomasState.TYPE, "factoryBlock", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DisplayAdapterFactory {
    private final ActivityMonitor activityMonitor;
    private final Context context;
    private final Map customAdapters;
    private InAppMessageContentExtender messageContentExtender;
    private final NetworkMonitor networkMonitor;

    public DisplayAdapterFactory(@NotNull Context context, @NotNull NetworkMonitor networkMonitor, @NotNull ActivityMonitor activityMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(activityMonitor, "activityMonitor");
        this.context = context;
        this.networkMonitor = networkMonitor;
        this.activityMonitor = activityMonitor;
        this.customAdapters = new LinkedHashMap();
    }

    @Nullable
    public final InAppMessageContentExtender getMessageContentExtender() {
        return this.messageContentExtender;
    }

    public final void setMessageContentExtender(@Nullable InAppMessageContentExtender inAppMessageContentExtender) {
        this.messageContentExtender = inAppMessageContentExtender;
    }

    private final DisplayAdapter makeCustomAdapter(Context context, InAppMessage message, AirshipCachedAssets assets) {
        CustomDisplayAdapterType customDisplayAdapterType;
        Function3 function3;
        CustomDisplayAdapter customDisplayAdapter;
        InAppMessageDisplayContent displayContent = message.getDisplayContent();
        if (displayContent instanceof InAppMessageDisplayContent.BannerContent) {
            customDisplayAdapterType = CustomDisplayAdapterType.BANNER;
        } else if (displayContent instanceof InAppMessageDisplayContent.FullscreenContent) {
            customDisplayAdapterType = CustomDisplayAdapterType.FULLSCREEN;
        } else if (displayContent instanceof InAppMessageDisplayContent.HTMLContent) {
            customDisplayAdapterType = CustomDisplayAdapterType.HTML;
        } else if (displayContent instanceof InAppMessageDisplayContent.ModalContent) {
            customDisplayAdapterType = CustomDisplayAdapterType.MODAL;
        } else if (displayContent instanceof InAppMessageDisplayContent.CustomContent) {
            customDisplayAdapterType = CustomDisplayAdapterType.CUSTOM;
        } else {
            if (!(displayContent instanceof InAppMessageDisplayContent.AirshipLayoutContent)) {
                throw new NoWhenBranchMatchedException();
            }
            customDisplayAdapterType = null;
        }
        if (customDisplayAdapterType == null) {
            return null;
        }
        synchronized (this.customAdapters) {
            function3 = (Function3) this.customAdapters.get(customDisplayAdapterType);
        }
        if (function3 == null || (customDisplayAdapter = (CustomDisplayAdapter) function3.invoke(context, message, assets)) == null) {
            return null;
        }
        return new CustomDisplayAdapterWrapper(customDisplayAdapter);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    private final DisplayAdapter makeDefaultAdapter(InAppMessage message, int priority, AirshipCachedAssets assets, InAppActionRunner actionRunner) {
        DelegatingDisplayAdapter.Delegate airshipLayoutDisplayDelegate;
        DelegatingDisplayAdapter.Delegate modalDisplayDelegate;
        InAppMessage inAppMessageExtendMessage = extendMessage(message);
        InAppMessageDisplayContent displayContent = inAppMessageExtendMessage.getDisplayContent();
        if (displayContent instanceof InAppMessageDisplayContent.BannerContent) {
            modalDisplayDelegate = new BannerDisplayDelegate((InAppMessageDisplayContent.BannerContent) displayContent, assets, this.activityMonitor, actionRunner);
        } else if (displayContent instanceof InAppMessageDisplayContent.FullscreenContent) {
            modalDisplayDelegate = new FullscreenDisplayDelegate((InAppMessageDisplayContent.FullscreenContent) displayContent, assets, this.activityMonitor, actionRunner);
        } else {
            if (displayContent instanceof InAppMessageDisplayContent.HTMLContent) {
                airshipLayoutDisplayDelegate = new HtmlDisplayDelegate((InAppMessageDisplayContent.HTMLContent) displayContent, assets, inAppMessageExtendMessage.getExtras(), this.activityMonitor, actionRunner);
            } else if (displayContent instanceof InAppMessageDisplayContent.ModalContent) {
                modalDisplayDelegate = new ModalDisplayDelegate((InAppMessageDisplayContent.ModalContent) displayContent, assets, this.activityMonitor, actionRunner);
            } else {
                airshipLayoutDisplayDelegate = displayContent instanceof InAppMessageDisplayContent.AirshipLayoutContent ? new AirshipLayoutDisplayDelegate((InAppMessageDisplayContent.AirshipLayoutContent) displayContent, assets, priority, inAppMessageExtendMessage.getExtras(), this.activityMonitor, actionRunner) : null;
            }
            if (airshipLayoutDisplayDelegate == null) {
                return null;
            }
            return new DelegatingDisplayAdapter(inAppMessageExtendMessage, assets, airshipLayoutDisplayDelegate, this.networkMonitor, this.activityMonitor);
        }
        airshipLayoutDisplayDelegate = modalDisplayDelegate;
        if (airshipLayoutDisplayDelegate == null) {
            return null;
        }
        return new DelegatingDisplayAdapter(inAppMessageExtendMessage, assets, airshipLayoutDisplayDelegate, this.networkMonitor, this.activityMonitor);
    }

    public final void setAdapterFactoryBlock(@NotNull CustomDisplayAdapterType type, @NotNull Function3<? super Context, ? super InAppMessage, ? super AirshipCachedAssets, ? extends CustomDisplayAdapter> factoryBlock) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(factoryBlock, "factoryBlock");
        synchronized (this.customAdapters) {
            this.customAdapters.put(type, factoryBlock);
            Unit unit = Unit.INSTANCE;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: makeAdapter-BWLJW6A, reason: not valid java name */
    public final Object m170makeAdapterBWLJW6A(@NotNull InAppMessage message, int priority, @NotNull AirshipCachedAssets assets, @NotNull InAppActionRunner actionRunner) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(actionRunner, "actionRunner");
        DisplayAdapter displayAdapterMakeCustomAdapter = makeCustomAdapter(this.context, message, assets);
        if (displayAdapterMakeCustomAdapter == null) {
            displayAdapterMakeCustomAdapter = makeDefaultAdapter(message, priority, assets, actionRunner);
        }
        if (displayAdapterMakeCustomAdapter != null) {
            return Result.m337constructorimpl(displayAdapterMakeCustomAdapter);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m337constructorimpl(ResultKt.createFailure(new IllegalArgumentException("No display adapter for message " + message)));
    }

    private final InAppMessage extendMessage(InAppMessage message) {
        InAppMessageDisplayContent displayContent;
        InAppMessageContentExtender inAppMessageContentExtender = this.messageContentExtender;
        if (inAppMessageContentExtender == null || (displayContent = inAppMessageContentExtender.extend(message)) == null) {
            displayContent = message.getDisplayContent();
        }
        return message.newBuilder().setDisplayContent(displayContent).build();
    }
}
