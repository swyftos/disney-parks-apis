package androidx.compose.foundation.text;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.os.HandlerCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: BasicSecureTextField.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\r\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\b\u0010\u0010\u001a\u00020\u0011H\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"0\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"TAG", "", "platformAllowsRevealLastTyped", "", "(Landroidx/compose/runtime/Composer;I)Z", "DefaultContentResolverForSecureTextField", "Lkotlin/Function1;", "Landroid/content/Context;", "Landroidx/compose/foundation/text/ContentResolverForSecureTextField;", "contentResolverForSecureTextField", "getContentResolverForSecureTextField$annotations", "()V", "getContentResolverForSecureTextField", "()Lkotlin/jvm/functions/Function1;", "setContentResolverForSecureTextField", "(Lkotlin/jvm/functions/Function1;)V", "resetContentResolverForSecureTextField", "", "foundation_release", "state"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicSecureTextField_androidKt {
    private static final Function1<Context, ContentResolverForSecureTextField> DefaultContentResolverForSecureTextField = null;
    private static final String TAG = "BasicSecureTextField";
    private static Function1<? super Context, ? extends ContentResolverForSecureTextField> contentResolverForSecureTextField;

    public static /* synthetic */ BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 $r8$lambda$cpOR8B1QX8Pl1AFUhsIo1H_QAlc(Context r0) {
        return DefaultContentResolverForSecureTextField$lambda$8(r0);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$jL8k68I_4mpGPG388rNyJYXIlgU(ContentResolverForSecureTextField r0, BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 r1, DisposableEffectScope r2) {
        return platformAllowsRevealLastTyped$lambda$7$lambda$6(r0, r1, r2);
    }

    public static final /* synthetic */ void access$platformAllowsRevealLastTyped$lambda$3(MutableState r0, boolean r1) {
        platformAllowsRevealLastTyped$lambda$3(r0, r1);
    }

    public static /* synthetic */ void getContentResolverForSecureTextField$annotations() {
    }

    public static final boolean platformAllowsRevealLastTyped(Composer r4, int r5) {
        ComposerKt.sourceInformationMarkerStart(r4, -1015272320, "C(platformAllowsRevealLastTyped)39@1443L7,41@1478L119,44@1615L60,46@1711L263,53@2024L242,53@1979L287:BasicSecureTextField.android.kt#423gt5");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1015272320, r5, -1, "androidx.compose.foundation.text.platformAllowsRevealLastTyped (BasicSecureTextField.android.kt:38)");
    L5:
        CompositionLocal r6 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r7 = r4.consume(r6);
        ComposerKt.sourceInformationMarkerEnd(r4);
        Context r8 = (Context) r7;
        Function1<? super Context, ? extends ContentResolverForSecureTextField> r0 = contentResolverForSecureTextField;
        ComposerKt.sourceInformationMarkerStart(r4, -719118697, "CC(remember):BasicSecureTextField.android.kt#9igjgp");
        boolean r1 = r4.changed(r8);
        boolean r2 = r4.changed(r0) | r1;
        Object r3 = r4.rememberedValue();
        if (r2 == false) goto L8;
    L9:
        r3 = (ContentResolverForSecureTextField) contentResolverForSecureTextField.invoke(r8);
        r4.updateRememberedValue(r3);
    L10:
        final ContentResolverForSecureTextField r9 = (ContentResolverForSecureTextField) r3;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -719114372, "CC(remember):BasicSecureTextField.android.kt#9igjgp");
        boolean r10 = r4.changed(r9);
        Object r11 = r4.rememberedValue();
        if (r10 == false) goto L13;
    L14:
        r11 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(r9.getShowPassword()), null, 2, null);
        r4.updateRememberedValue(r11);
    L15:
        final MutableState r12 = (MutableState) r11;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -719111097, "CC(remember):BasicSecureTextField.android.kt#9igjgp");
        boolean r13 = r4.changed(r9);
        Object r14 = r4.rememberedValue();
        if (r13 == false) goto L18;
    L19:
        final Handler r15 = HandlerCompat.createAsync(Looper.getMainLooper());
        r14 = new BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1(r9, r12, r15);
        r4.updateRememberedValue(r14);
    L20:
        final BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 r16 = (BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1) r14;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -719101102, "CC(remember):BasicSecureTextField.android.kt#9igjgp");
        boolean r17 = r4.changedInstance(r9) | r4.changedInstance(r16);
        Object r18 = r4.rememberedValue();
        if (r17 == false) goto L23;
    L24:
        r18 = new BasicSecureTextField_androidKt$$ExternalSyntheticLambda0(r9, r16);
        r4.updateRememberedValue(r18);
    L25:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.DisposableEffect(r9, r16, (Function1) r18, r4, 0);
        boolean r19 = platformAllowsRevealLastTyped$lambda$2(r12);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
    L28:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r19;
    L23:
        if (r18 != Composer.Companion.getEmpty()) goto L25;
    L18:
        if (r14 != Composer.Companion.getEmpty()) goto L20;
    L13:
        if (r11 != Composer.Companion.getEmpty()) goto L15;
    L8:
        if (r3 != Composer.Companion.getEmpty()) goto L10;
        goto L9
    }

    private static final boolean platformAllowsRevealLastTyped$lambda$2(MutableState<Boolean> r0) {
        return ((Boolean) ((State) r0).getValue()).booleanValue();
    }

    private static final void platformAllowsRevealLastTyped$lambda$3(MutableState<Boolean> r0, boolean r1) {
        r0.setValue(Boolean.valueOf(r1));
    }

    private static final DisposableEffectResult platformAllowsRevealLastTyped$lambda$7$lambda$6(final ContentResolverForSecureTextField r2, final BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 r3, DisposableEffectScope r4) {
        r2.registerContentObserver(Settings.System.getUriFor("show_password"), false, r3);
        return new BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$7$lambda$6$$inlined$onDispose$1(r2, r3);
    }

    static {
        Function1<Context, ContentResolverForSecureTextField> r0 = new BasicSecureTextField_androidKt$$ExternalSyntheticLambda1();
        DefaultContentResolverForSecureTextField = r0;
        contentResolverForSecureTextField = r0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.foundation.text.BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1] */
    private static final BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 DefaultContentResolverForSecureTextField$lambda$8(Context r1) {
        final ContentResolver r2 = r1.getContentResolver();
        return new BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1(r2);
    }

    public static final Function1<Context, ContentResolverForSecureTextField> getContentResolverForSecureTextField() {
        return contentResolverForSecureTextField;
    }

    public static final void setContentResolverForSecureTextField(Function1<? super Context, ? extends ContentResolverForSecureTextField> r0) {
        contentResolverForSecureTextField = r0;
    }

    public static final void resetContentResolverForSecureTextField() {
        contentResolverForSecureTextField = DefaultContentResolverForSecureTextField;
    }
}
