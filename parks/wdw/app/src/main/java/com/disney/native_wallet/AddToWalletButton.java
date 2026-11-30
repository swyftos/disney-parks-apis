package com.disney.native_wallet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.ComposeView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import ie0.c;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/native_wallet/AddToWalletButton;", "Lio/flutter/plugin/platform/PlatformView;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "args", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Lio/flutter/plugin/common/MethodChannel;Ljava/lang/Object;)V", "condensed", C4Constants.LogDomain.DEFAULT, "button", "Landroidx/compose/ui/platform/ComposeView;", "getView", "Landroid/view/View;", "dispose", C4Constants.LogDomain.DEFAULT, "onTap", "native_wallet_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAddToWalletButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddToWalletButton.kt\ncom/disney/native_wallet/AddToWalletButton\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,41:1\n1282#2,6:42\n*S KotlinDebug\n*F\n+ 1 AddToWalletButton.kt\ncom/disney/native_wallet/AddToWalletButton\n*L\n24#1:42,6\n*E\n"})
public final class AddToWalletButton implements PlatformView {
    public static final int $stable = 8;

    @NotNull
    private final ComposeView button;
    private final boolean condensed;

    @NotNull
    private final MethodChannel methodChannel;

    public AddToWalletButton(@NotNull Context context, @NotNull MethodChannel methodChannel, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(methodChannel, "methodChannel");
        this.methodChannel = methodChannel;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("size") : null;
        this.condensed = Intrinsics.areEqual(obj2 instanceof String ? (String) obj2 : null, "small");
        ComposeView composeView = new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        this.button = composeView;
        composeView.setContent(v.c(1845180192, true, new Function2() { // from class: com.disney.native_wallet.a
            public final Object invoke(Object obj3, Object obj4) {
                return AddToWalletButton._init_$lambda$0(this.a, (m) obj3, ((Integer) obj4).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AddToWalletButton addToWalletButton, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1845180192, i, -1, "com.disney.native_wallet.AddToWalletButton.<anonymous> (AddToWalletButton.kt:22)");
            }
            boolean zP = mVar.P(addToWalletButton);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new AddToWalletButton$1$1$1(addToWalletButton);
                mVar.G(objN);
            }
            c.a((KFunction) objN, i3.f(e.a, 0.0f, 1, (Object) null), addToWalletButton.condensed ? ie0.a.AddCondensed : ie0.a.Add, mVar, 48, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTap() {
        this.methodChannel.invokeMethod("onTapped", (Object) null);
    }

    public void dispose() {
        this.button.disposeComposition();
    }

    @NotNull
    public View getView() {
        return this.button;
    }
}
